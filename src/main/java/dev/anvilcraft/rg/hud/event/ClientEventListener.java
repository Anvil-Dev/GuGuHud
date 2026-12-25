package dev.anvilcraft.rg.hud.event;

import dev.anvilcraft.rg.hud.GuGuHud;
import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import dev.anvilcraft.rg.hud.client.GuGuHudTracker;
import dev.anvilcraft.rg.hud.row.HudRow;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = GuGuHud.MODID, value = Dist.CLIENT)
public class ClientEventListener {
    @SubscribeEvent
    public static void onGuiLayerRender(@NotNull RenderHudLayerEvent.Post event) {
        if (event.getName().compareTo(Identifier.withDefaultNamespace("hotbar")) != 0) return;
        if (!GuGuHudRgRules.showHud) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.hud.isHidden() && !GuGuHudRgRules.alwaysShow) return;

        GuiGraphicsExtractor graphics = event.getGuiGraphics();
        DeltaTracker partialTick = mc.getDeltaTracker();
        float scale = Math.max(0.1f, GuGuHudRgRules.fontSize / 10f);

        String alignment = GuGuHudRgRules.hudAlignment != null ? GuGuHudRgRules.hudAlignment : "TOP_LEFT";
        boolean rightAligned = alignment.endsWith("RIGHT");
        boolean bottomAligned = alignment.startsWith("BOTTOM");

        List<HudRow> rows = GuGuHudTracker.getOrderedRows(GuGuHudRgRules.useCustomLineOrder);
        List<HudRow> visibleRows = new ArrayList<>();
        for (HudRow row : rows) {
            if (row.isVisible()) {
                visibleRows.add(row);
            }
        }
        if (visibleRows.isEmpty()) return;

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();
        int lineHeight = mc.font.lineHeight;

        int estimatedTotalHeight = 0;
        if (bottomAligned) {
            for (HudRow row : visibleRows) {
                int lines = row.collectLines().size();
                estimatedTotalHeight += Math.max(1, lines) * lineHeight;
            }
        }

        float baseX = rightAligned
            ? (screenWidth - GuGuHudRgRules.hudOffsetX) / scale
            : GuGuHudRgRules.hudOffsetX / scale;
        float baseY = bottomAligned
            ? (screenHeight - GuGuHudRgRules.hudOffsetY) / scale - estimatedTotalHeight
            : GuGuHudRgRules.hudOffsetY / scale;

        Matrix3x2fStack pose = graphics.pose();
        int yOffset = 0;
        for (HudRow row : visibleRows) {
            row.setGuiGraphics(graphics);
            row.setDeltaTracker(partialTick);
            row.setRightAligned(rightAligned);
            pose.pushMatrix();
            pose.scale(scale, scale);
            pose.translate(baseX, baseY + yOffset);
            yOffset += row.render(graphics, partialTick);
            pose.popMatrix();
        }
    }
}
