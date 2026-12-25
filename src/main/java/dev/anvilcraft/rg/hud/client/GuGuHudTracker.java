package dev.anvilcraft.rg.hud.client;

import dev.anvilcraft.rg.api.client.RGClientProfileStore;
import dev.anvilcraft.rg.api.client.hud.RGClientNotifier;
import dev.anvilcraft.rg.hud.GuGuHud;
import dev.anvilcraft.rg.hud.row.HudRow;
import dev.anvilcraft.rg.hud.row.HudRowManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Tracks per-tick client telemetry (speed, block-break rate) and manages persisted
 * {@link HudLayoutProfile} data (distance reference point and custom HUD line order).
 */
@EventBusSubscriber(modid = GuGuHud.MODID, value = Dist.CLIENT)
public final class GuGuHudTracker {
    private static final String PROFILE_NAME = "layout";
    private static final long BREAK_WINDOW_MS = 2000L;

    private static HudLayoutProfile profile = new HudLayoutProfile();
    private static boolean orderSynced = false;

    private static @Nullable Vec3 lastPos;
    private static double speedX;
    private static double speedY;
    private static double speedZ;
    private static double speedTotal;
    private static double speedHorizontal;

    private static final Deque<Long> blockBreakTimestamps = new ArrayDeque<>();

    private GuGuHudTracker() {
    }

    public static void loadProfile() {
        profile = RGClientProfileStore.load(GuGuHud.MODID, PROFILE_NAME, HudLayoutProfile.class, HudLayoutProfile::new);
        if (profile.rowOrder == null) {
            profile.rowOrder = new ArrayList<>();
        }
        orderSynced = false;
    }

    public static void saveProfile() {
        RGClientProfileStore.save(GuGuHud.MODID, PROFILE_NAME, profile);
    }

    public static @NotNull HudLayoutProfile getProfile() {
        return profile;
    }

    /**
     * Returns all registered {@link HudRow}s in the user's custom order (when enabled),
     * appending any newly added rows automatically and persisting the initial template once.
     */
    public static @NotNull List<HudRow> getOrderedRows(boolean useCustomOrder) {
        List<HudRow> result = new ArrayList<>();
        if (!useCustomOrder) {
            for (HudRow row : HudRowManager.HUD_ROW_REGISTRY) {
                result.add(row);
            }
            return result;
        }

        if (!orderSynced) {
            boolean dirty = false;
            Set<String> existing = new LinkedHashSet<>(profile.rowOrder);
            for (Identifier id : HudRowManager.HUD_ROW_REGISTRY.keySet()) {
                if (existing.add(id.toString())) {
                    profile.rowOrder.add(id.toString());
                    dirty = true;
                }
            }
            orderSynced = true;
            if (dirty) {
                saveProfile();
            }
        }

        Set<HudRow> added = new LinkedHashSet<>();
        for (String idStr : profile.rowOrder) {
            Identifier id = Identifier.tryParse(idStr);
            if (id == null) continue;
            HudRow row = HudRowManager.HUD_ROW_REGISTRY.getValue(id);
            if (row != null && added.add(row)) {
                result.add(row);
            }
        }
        for (HudRow row : HudRowManager.HUD_ROW_REGISTRY) {
            if (added.add(row)) {
                result.add(row);
            }
        }
        return result;
    }

    public static void setReferencePointHere() {
        Minecraft mc = Minecraft.getInstance();
        Entity entity = mc.getCameraEntity();
        if (entity == null) return;
        Vec3 pos = entity.position();
        profile.hasReferencePoint = true;
        profile.refX = pos.x;
        profile.refY = pos.y;
        profile.refZ = pos.z;
        profile.refDimension = entity.level().dimension().identifier().toString();
        saveProfile();

        Component msg = Component.translatable(
            "gugu_hud.distance_hud.reference_set",
            "%.2f".formatted(pos.x),
            "%.2f".formatted(pos.y),
            "%.2f".formatted(pos.z)
        );
        RGClientNotifier.actionBar(msg);
        RGClientNotifier.toast(msg, RGClientNotifier.COLOR_INFO);
    }

    public static double getSpeedX() {
        return speedX;
    }

    public static double getSpeedY() {
        return speedY;
    }

    public static double getSpeedZ() {
        return speedZ;
    }

    public static double getSpeedTotal() {
        return speedTotal;
    }

    public static double getSpeedHorizontal() {
        return speedHorizontal;
    }

    public static double getBlocksBrokenPerSecond() {
        long cutoff = System.currentTimeMillis() - BREAK_WINDOW_MS;
        synchronized (blockBreakTimestamps) {
            while (!blockBreakTimestamps.isEmpty() && blockBreakTimestamps.peekFirst() < cutoff) {
                blockBreakTimestamps.removeFirst();
            }
            return blockBreakTimestamps.size() / (BREAK_WINDOW_MS / 1000.0);
        }
    }

    @SubscribeEvent
    public static void onClientTick(@NotNull ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Entity entity = mc.getCameraEntity();
        if (entity == null || mc.level == null) {
            lastPos = null;
            speedX = speedY = speedZ = speedTotal = speedHorizontal = 0.0;
            return;
        }
        Vec3 current = entity.position();
        if (lastPos != null) {
            double dx = (current.x - lastPos.x) * 20.0;
            double dy = (current.y - lastPos.y) * 20.0;
            double dz = (current.z - lastPos.z) * 20.0;
            speedX = dx;
            speedY = dy;
            speedZ = dz;
            speedHorizontal = Math.hypot(dx, dz);
            speedTotal = Math.sqrt(dx * dx + dy * dy + dz * dz);
        }
        lastPos = current;
    }

    @SubscribeEvent
    public static void onBlockBreak(@NotNull BreakBlockEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && event.getPlayer() != null
            && event.getPlayer().getUUID().equals(mc.player.getUUID())) {
            synchronized (blockBreakTimestamps) {
                blockBreakTimestamps.addLast(System.currentTimeMillis());
            }
        }
    }

    @SubscribeEvent
    public static void onLogout(@NotNull ClientPlayerNetworkEvent.LoggingOut event) {
        lastPos = null;
        speedX = speedY = speedZ = speedTotal = speedHorizontal = 0.0;
        synchronized (blockBreakTimestamps) {
            blockBreakTimestamps.clear();
        }
    }
}
