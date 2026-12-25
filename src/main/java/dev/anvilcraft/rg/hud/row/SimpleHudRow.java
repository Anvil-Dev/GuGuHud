package dev.anvilcraft.rg.hud.row;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * Lightweight {@link HudRow} implementation backed by visibility and line suppliers.
 */
public class SimpleHudRow extends HudRow {
    private final BooleanSupplier visibility;
    private final Supplier<List<Component>> linesSupplier;

    public SimpleHudRow(BooleanSupplier visibility, Supplier<List<Component>> linesSupplier) {
        this.visibility = visibility;
        this.linesSupplier = linesSupplier;
    }

    public static SimpleHudRow single(BooleanSupplier visibility, Supplier<@Nullable Component> lineSupplier) {
        return new SimpleHudRow(visibility, () -> {
            Component line = lineSupplier.get();
            return line != null ? List.of(line) : List.of();
        });
    }

    public static SimpleHudRow multi(BooleanSupplier visibility, Supplier<List<Component>> linesSupplier) {
        return new SimpleHudRow(visibility, linesSupplier);
    }

    @Override
    public boolean isVisible() {
        return this.visibility.getAsBoolean();
    }

    @Override
    public List<Component> collectLines() {
        return this.linesSupplier.get();
    }

    @Override
    public int render(GuiGraphicsExtractor guiGraphics, DeltaTracker partialTick) {
        List<Component> lines = this.collectLines();
        if (lines.isEmpty()) return 0;
        int height = 0;
        for (Component line : lines) {
            if (height > 0) {
                guiGraphics.pose().translate(0, this.font().lineHeight);
            }
            height += this.drawString(line);
        }
        return height;
    }
}
