package dev.anvilcraft.rg.hud.client;

import java.util.ArrayList;
import java.util.List;

/**
 * JSON-persisted client layout and distance reference point profile stored via {@code RGClientProfileStore}.
 */
public class HudLayoutProfile {
    public List<String> rowOrder = new ArrayList<>();
    public boolean hasReferencePoint = false;
    public double refX = 0.0;
    public double refY = 0.0;
    public double refZ = 0.0;
    public String refDimension = "minecraft:overworld";
}
