package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.WorldgenRandom;

import java.util.OptionalLong;

/**
 * MiniHUD-equivalent World & Chunks HUD info rows.
 */
@SuppressWarnings("resource")
public final class WorldHudRows {
    private WorldHudRows() {
    }

    public static HudRow lightLevel() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLightLevel, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            BlockPos pos = entity.blockPosition();
            int block = level.getBrightness(LightLayer.BLOCK, pos);
            int sky = level.getBrightness(LightLayer.SKY, pos);
            int raw = level.getRawBrightness(pos, 0);
            return Component.translatable("gugu_hud.light_level_hud.format", raw, block, sky);
        });
    }

    public static HudRow biome() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBiome, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            Holder<Biome> holder = level.getBiome(entity.blockPosition());
            String name = holder.unwrapKey()
                .map(key -> Component.translatable(key.identifier().toLanguageKey("biome")).getString())
                .orElse("unknown");
            return Component.translatable("gugu_hud.biome_hud.format", name);
        });
    }

    public static HudRow biomeRegName() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBiomeRegName, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            Holder<Biome> holder = level.getBiome(entity.blockPosition());
            String id = holder.unwrapKey().map(key -> key.identifier().toString()).orElse("unknown");
            return Component.translatable("gugu_hud.biome_reg_name_hud.format", id);
        });
    }

    public static HudRow slimeChunk() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showSlimeChunk, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            OptionalLong seed = resolveWorldSeed(mc);
            if (seed.isEmpty()) {
                return Component.translatable("gugu_hud.slime_chunk_hud.no_seed");
            }
            ChunkPos chunkPos = entity.chunkPosition();
            boolean isSlime = WorldgenRandom.seedSlimeChunk(chunkPos.x(), chunkPos.z(), seed.getAsLong(), 987234911L)
                .nextInt(10) == 0;
            return Component.translatable(
                "gugu_hud.slime_chunk_hud.format",
                Component.translatable(isSlime ? "gugu_hud.common.yes" : "gugu_hud.common.no")
            );
        });
    }

    public static HudRow regionFile() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showRegionFile, () -> {
            Entity entity = Minecraft.getInstance().getCameraEntity();
            if (entity == null) return null;
            ChunkPos chunkPos = entity.chunkPosition();
            int rx = chunkPos.getRegionX();
            int rz = chunkPos.getRegionZ();
            return Component.translatable("gugu_hud.region_file_hud.format", "r." + rx + "." + rz + ".mca");
        });
    }

    public static HudRow loadedChunksCount() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLoadedChunksCount, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) return null;
            int clientChunks = level.getChunkSource().getLoadedChunksCount();
            MinecraftServer server = mc.getSingleplayerServer();
            if (server != null) {
                ServerLevel serverLevel = server.getLevel(level.dimension());
                if (serverLevel != null) {
                    int serverChunks = serverLevel.getChunkSource().getLoadedChunksCount();
                    return Component.translatable("gugu_hud.loaded_chunks_hud.format_both", clientChunks, serverChunks);
                }
            }
            return Component.translatable("gugu_hud.loaded_chunks_hud.format", clientChunks);
        });
    }

    public static HudRow chunkSections() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showChunkSections, () -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return null;
            int visible = mc.levelRenderer.visibleSections().size();
            int nearby = mc.levelRenderer.nearbyVisibleSections().size();
            return Component.translatable("gugu_hud.chunk_sections_hud.format", visible + " (nearby: " + nearby + ")");
        });
    }

    public static HudRow entities() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showEntities, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) return null;
            int total = level.getEntityCount();
            int loaded = 0;
            for (Entity ignored : level.entitiesForRendering()) {
                loaded++;
            }
            return Component.translatable("gugu_hud.entities_hud.format", loaded + " / " + total);
        });
    }

    public static HudRow clientEntities() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showClientEntities, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level == null) return null;
            return Component.translatable("gugu_hud.client_entities_hud.format", level.getEntityCount());
        });
    }

    public static HudRow blockEntities() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBlockEntities, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            Entity entity = mc.getCameraEntity();
            if (level == null || entity == null) return null;
            ChunkPos center = entity.chunkPosition();
            int radius = Math.min(mc.options.getEffectiveRenderDistance(), 16);
            int count = 0;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    LevelChunk chunk = level.getChunkSource().getChunkNow(center.x() + dx, center.z() + dz);
                    if (chunk != null) {
                        count += chunk.getBlockEntities().size();
                    }
                }
            }
            return Component.translatable("gugu_hud.block_entities_hud.format", count);
        });
    }

    public static HudRow particleCount() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showParticleCount, () -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return null;
            return Component.translatable("gugu_hud.particle_count_hud.format", mc.particleEngine.countParticles());
        });
    }

    public static HudRow mobCaps() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showMobCaps, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) return null;
            MinecraftServer server = mc.getSingleplayerServer();
            if (server != null) {
                ServerLevel serverLevel = server.getLevel(level.dimension());
                if (serverLevel != null) {
                    NaturalSpawner.SpawnState state = serverLevel.getChunkSource().getLastSpawnState();
                    if (state != null) {
                        int chunks = Math.max(1, state.getSpawnableChunkCount());
                        StringBuilder sb = new StringBuilder();
                        for (MobCategory cat : MobCategory.values()) {
                            if (cat == MobCategory.MISC) continue;
                            if (!sb.isEmpty()) sb.append(" | ");
                            int current = state.getMobCategoryCounts().getInt(cat);
                            int cap = cat.getMaxInstancesPerChunk() * chunks / 289;
                            sb.append(shortCategory(cat)).append(":").append(current).append("/").append(cap);
                        }
                        return Component.translatable("gugu_hud.mob_caps_hud.format", sb.toString());
                    }
                }
            }
            return Component.translatable("gugu_hud.mob_caps_hud.unavailable");
        });
    }

    private static String shortCategory(MobCategory category) {
        return switch (category) {
            case MONSTER -> "HO";
            case CREATURE -> "PA";
            case AMBIENT -> "AM";
            case AXOLOTLS -> "AX";
            case UNDERGROUND_WATER_CREATURE -> "UW";
            case WATER_CREATURE -> "WA";
            case WATER_AMBIENT -> "WF";
            case MISC -> "MI";
        };
    }

    private static OptionalLong resolveWorldSeed(Minecraft mc) {
        MinecraftServer server = mc.getSingleplayerServer();
        if (server != null) {
            return OptionalLong.of(server.overworld().getSeed());
        }
        String raw = GuGuHudRgRules.worldSeed;
        if (raw != null && !raw.isBlank()) {
            String trimmed = raw.trim();
            try {
                return OptionalLong.of(Long.parseLong(trimmed));
            } catch (NumberFormatException e) {
                return OptionalLong.of(trimmed.hashCode());
            }
        }
        return OptionalLong.empty();
    }
}
