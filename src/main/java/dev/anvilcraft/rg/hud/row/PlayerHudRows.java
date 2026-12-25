package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import dev.anvilcraft.rg.hud.client.GuGuHudTracker;
import dev.anvilcraft.rg.hud.client.HudLayoutProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.warden.WardenSpawnTracker;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

/**
 * MiniHUD-equivalent Player & Movement HUD info rows.
 */
@SuppressWarnings("resource")
public final class PlayerHudRows {
    private PlayerHudRows() {
    }

    public static HudRow speed() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSpeed, () -> {
            if (Minecraft.getInstance().getCameraEntity() == null) return null;
            return Component.translatable("gugu_hud.speed_hud.total", "%.3f".formatted(GuGuHudTracker.getSpeedTotal()));
        });
    }

    public static HudRow speedAxis() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSpeedAxis, () -> {
            if (Minecraft.getInstance().getCameraEntity() == null) return null;
            return Component.translatable(
                "gugu_hud.speed_hud.axis",
                "%.3f".formatted(GuGuHudTracker.getSpeedX()),
                "%.3f".formatted(GuGuHudTracker.getSpeedY()),
                "%.3f".formatted(GuGuHudTracker.getSpeedZ())
            );
        });
    }

    public static HudRow speedHV() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSpeedHV, () -> {
            if (Minecraft.getInstance().getCameraEntity() == null) return null;
            return Component.translatable(
                "gugu_hud.speed_hud.hv",
                "%.3f".formatted(GuGuHudTracker.getSpeedHorizontal()),
                "%.3f".formatted(GuGuHudTracker.getSpeedY())
            );
        });
    }

    public static HudRow sneaking() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSneaking, () -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) return null;
            return Component.translatable(
                "gugu_hud.sneaking_hud.format",
                Component.translatable(player.isCrouching() ? "gugu_hud.common.yes" : "gugu_hud.common.no")
            );
        });
    }

    public static HudRow sprinting() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSprinting, () -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) return null;
            return Component.translatable(
                "gugu_hud.sprinting_hud.format",
                Component.translatable(player.isSprinting() ? "gugu_hud.common.yes" : "gugu_hud.common.no")
            );
        });
    }

    public static HudRow blockBreakSpeed() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBlockBreakSpeed, () -> {
            if (Minecraft.getInstance().player == null) return null;
            return Component.translatable(
                "gugu_hud.block_break_speed_hud.format",
                "%.2f".formatted(GuGuHudTracker.getBlocksBrokenPerSecond())
            );
        });
    }

    public static HudRow sculkWarningLevel() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSculkWarningLevel, () -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return null;
            MinecraftServer server = mc.getSingleplayerServer();
            if (server != null) {
                ServerPlayer serverPlayer = server.getPlayerList().getPlayer(mc.player.getUUID());
                if (serverPlayer != null) {
                    WardenSpawnTracker tracker = serverPlayer.getWardenSpawnTracker();
                    return Component.translatable(
                        "gugu_hud.sculk_warning_hud.format",
                        tracker.getWarningLevel(),
                        0
                    );
                }
            }
            return Component.translatable("gugu_hud.sculk_warning_hud.unavailable");
        });
    }

    public static HudRow distance() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showDistance, () -> {
            Entity entity = Minecraft.getInstance().getCameraEntity();
            if (entity == null) return null;
            HudLayoutProfile profile = GuGuHudTracker.getProfile();
            if (!profile.hasReferencePoint) {
                return Component.translatable("gugu_hud.distance_hud.unset");
            }
            Vec3 pos = entity.position();
            double dx = pos.x - profile.refX;
            double dy = pos.y - profile.refY;
            double dz = pos.z - profile.refZ;
            double dist3d = Math.sqrt(dx * dx + dy * dy + dz * dz);
            double dist2d = Math.hypot(dx, dz);
            return Component.translatable(
                "gugu_hud.distance_hud.format",
                "%.2f".formatted(dist3d),
                "%.2f".formatted(dist2d),
                "%.1f".formatted(dx),
                "%.1f".formatted(dy),
                "%.1f".formatted(dz)
            );
        });
    }
}
