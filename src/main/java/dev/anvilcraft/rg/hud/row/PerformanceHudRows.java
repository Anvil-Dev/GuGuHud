package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.ServerLevelData;

/**
 * MiniHUD-equivalent Performance & Time HUD info rows.
 */
@SuppressWarnings("resource")
public final class PerformanceHudRows {
    private PerformanceHudRows() {
    }

    public static HudRow ping() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showPing, () -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return null;
            ClientPacketListener connection = mc.getConnection();
            if (connection == null) return null;
            PlayerInfo info = connection.getPlayerInfo(mc.player.getUUID());
            int latency = info != null ? info.getLatency() : 0;
            return Component.translatable("gugu_hud.ping_hud.format", latency);
        });
    }

    public static HudRow timeTotalModulo() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showTimeTotalModulo, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level == null) return null;
            int divisor = Math.max(1, GuGuHudRgRules.timeTotalModuloDivisor);
            long mod = Math.floorMod(level.getGameTime(), divisor);
            return Component.translatable("gugu_hud.time_total_modulo_hud.format", mod, divisor);
        });
    }

    public static HudRow timeDayModulo() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showTimeDayModulo, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level == null) return null;
            int divisor = Math.max(1, GuGuHudRgRules.timeDayModuloDivisor);
            long mod = Math.floorMod(level.getOverworldClockTime(), divisor);
            return Component.translatable("gugu_hud.time_day_modulo_hud.format", mod, divisor);
        });
    }

    public static HudRow weather() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showWeather, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) return null;
            String stateKey;
            if (level.isThundering()) {
                stateKey = "gugu_hud.weather_hud.thunder";
            } else if (level.isRaining()) {
                stateKey = "gugu_hud.weather_hud.rain";
            } else {
                stateKey = "gugu_hud.weather_hud.clear";
            }
            Component state = Component.translatable(stateKey);
            MinecraftServer server = mc.getSingleplayerServer();
            if (server != null) {
                ServerLevel overworld = server.overworld();
                var data = overworld.getWeatherData();
                int remainingTicks = level.isThundering()
                    ? data.getThunderTime()
                    : (level.isRaining() ? data.getRainTime() : data.getClearWeatherTime());
                if (remainingTicks > 0) {
                    int seconds = remainingTicks / 20;
                    String duration = String.format("%d:%02d", seconds / 60, seconds % 60);
                    return Component.translatable("gugu_hud.weather_hud.format_time", state, duration);
                }
            }
            return Component.translatable("gugu_hud.weather_hud.format", state);
        });
    }

    public static HudRow difficulty() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showDifficulty, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            MinecraftServer server = mc.getSingleplayerServer();
            if (server != null) {
                ServerLevel serverLevel = server.getLevel(level.dimension());
                if (serverLevel != null) {
                    BlockPos pos = entity.blockPosition();
                    DifficultyInstance diff = serverLevel.getCurrentDifficultyAt(pos);
                    return Component.translatable(
                        "gugu_hud.difficulty_hud.format",
                        level.getDifficulty().getDisplayName(),
                        "%.2f".formatted(diff.getEffectiveDifficulty()),
                        "%.2f".formatted(diff.getSpecialMultiplier())
                    );
                }
            }
            return Component.translatable(
                "gugu_hud.difficulty_hud.format",
                level.getDifficulty().getDisplayName(),
                "-",
                "-"
            );
        });
    }
}
