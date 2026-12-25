package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.api.client.RGColorUtil;
import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

import java.util.List;

@SuppressWarnings("resource")
public abstract class HudRow {
    protected GuiGraphicsExtractor guiGraphics;
    protected DeltaTracker deltaTracker;
    private boolean rightAligned = false;

    public abstract boolean isVisible();

    public abstract int render(GuiGraphicsExtractor guiGraphics, DeltaTracker partialTick);

    /**
     * Optional line collection for layout-aware rendering (alignment and height measurement).
     * Rows returning a non-empty list are rendered with full corner-alignment support.
     */
    public List<Component> collectLines() {
        return List.of();
    }

    protected Font font() {
        return this.mc().font;
    }

    protected Minecraft mc() {
        return Minecraft.getInstance();
    }

    public final void setGuiGraphics(GuiGraphicsExtractor guiGraphics) {
        this.guiGraphics = guiGraphics;
    }

    public final void setDeltaTracker(DeltaTracker partialTick) {
        this.deltaTracker = partialTick;
    }

    public final void setRightAligned(boolean rightAligned) {
        this.rightAligned = rightAligned;
    }

    protected final int defaultTextColor() {
        return RGColorUtil.parseArgb(GuGuHudRgRules.textColor, 0xFFFFFFFF);
    }

    protected final int defaultBackgroundColor() {
        return RGColorUtil.parseArgb(GuGuHudRgRules.backgroundColor, 0x88333333);
    }

    public final int drawString(String text) {
        return this.drawString(text, this.defaultTextColor());
    }

    public final int drawString(Component text) {
        return this.drawString(text, this.defaultTextColor());
    }

    public final int drawString(String text, int color) {
        int width = this.font().width(text);
        int height = this.font().lineHeight;
        int x = this.rightAligned ? -width : 0;
        if (GuGuHudRgRules.showBackground) {
            this.guiGraphics.fill(x - 1, 0, x + width + 1, height, this.defaultBackgroundColor());
        }
        this.guiGraphics.text(this.font(), text, x, 0, color, GuGuHudRgRules.textShadow);
        return height;
    }

    public int drawString(Component text, int color) {
        int width = this.font().width(text);
        int height = this.font().lineHeight;
        int x = this.rightAligned ? -width : 0;
        if (GuGuHudRgRules.showBackground) {
            this.guiGraphics.fill(x - 1, 0, x + width + 1, height, this.defaultBackgroundColor());
        }
        this.guiGraphics.text(this.font(), text, x, 0, color, GuGuHudRgRules.textShadow);
        return height;
    }

    public void drawBackground(int width, int height, int color) {
        if (!GuGuHudRgRules.showBackground) return;
        int x = this.rightAligned ? -width : 0;
        this.guiGraphics.fill(x - 1, 0, x + width + 1, height, color);
    }
}
