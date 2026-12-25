package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.hud.GuGuHud;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = GuGuHud.MODID, value = Dist.CLIENT)
public class HudRowManager {
    public static final ResourceKey<Registry<HudRow>> HUD_ROWS = ResourceKey.createRegistryKey(GuGuHud.of("hud_rows"));
    public static final Registry<HudRow> HUD_ROW_REGISTRY = new RegistryBuilder<>(HUD_ROWS)
        .sync(false)
        .maxId(256)
        .create();

    public static final DeferredRegister<HudRow> HUD_ROW_DEFERRED_REGISTER = DeferredRegister.create(HUD_ROWS, GuGuHud.MODID);

    // Performance & Time (12 rows)
    public static final Supplier<HudRow> FPS_HUD_ROW = HUD_ROW_DEFERRED_REGISTER.register("fps", FPSHudRow::new);
    public static final Supplier<HudRow> MEMORY_HUD_ROW = HUD_ROW_DEFERRED_REGISTER.register("memory", MemoryHudRow::new);
    public static final Supplier<HudRow> TPS_HUD_ROW = HUD_ROW_DEFERRED_REGISTER.register("tps", TPSHudRow::new);
    public static final Supplier<HudRow> PING_HUD_ROW = HUD_ROW_DEFERRED_REGISTER.register("ping", PerformanceHudRows::ping);
    public static final Supplier<HudRow> REAL_TIME_ROW = HUD_ROW_DEFERRED_REGISTER.register("real_time", RealTimeHudRow::new);
    public static final Supplier<HudRow> GAME_TIME_ROW = HUD_ROW_DEFERRED_REGISTER.register("game_time", GameTimeHudRow::new);
    public static final Supplier<HudRow> GAME_DAY_TIME_HUD_ROW = HUD_ROW_DEFERRED_REGISTER.register("game_day_time", GameDayTimeHudRow::new);
    public static final Supplier<HudRow> TIME_TOTAL_MODULO_ROW = HUD_ROW_DEFERRED_REGISTER.register("time_total_modulo", PerformanceHudRows::timeTotalModulo);
    public static final Supplier<HudRow> TIME_DAY_MODULO_ROW = HUD_ROW_DEFERRED_REGISTER.register("time_day_modulo", PerformanceHudRows::timeDayModulo);
    public static final Supplier<HudRow> WEATHER_ROW = HUD_ROW_DEFERRED_REGISTER.register("weather", PerformanceHudRows::weather);
    public static final Supplier<HudRow> DIFFICULTY_ROW = HUD_ROW_DEFERRED_REGISTER.register("difficulty", PerformanceHudRows::difficulty);
    public static final Supplier<HudRow> MOON_PHASE_ROW = HUD_ROW_DEFERRED_REGISTER.register("moon_phase", MoonPhaseHudRow::new);

    // Player & Movement (14 rows, covering 18 toggles)
    public static final Supplier<HudRow> PLAYER_POSITION_ROW = HUD_ROW_DEFERRED_REGISTER.register("player_position", PlayerPositionHudRow::new);
    public static final Supplier<HudRow> BLOCK_POSITION_ROW = HUD_ROW_DEFERRED_REGISTER.register("block_position", BlockPositionHudRow::new);
    public static final Supplier<HudRow> DIMENSION_ID_ROW = HUD_ROW_DEFERRED_REGISTER.register("dimension_id", DimensionIDHudRow::new);
    public static final Supplier<HudRow> PLAYER_FACING_ROW = HUD_ROW_DEFERRED_REGISTER.register("player_facing", PlayerFacingHudRow::new);
    public static final Supplier<HudRow> ROTATION_ROW = HUD_ROW_DEFERRED_REGISTER.register("rotation", RotationHudRow::new);
    public static final Supplier<HudRow> SPEED_ROW = HUD_ROW_DEFERRED_REGISTER.register("speed", PlayerHudRows::speed);
    public static final Supplier<HudRow> SPEED_AXIS_ROW = HUD_ROW_DEFERRED_REGISTER.register("speed_axis", PlayerHudRows::speedAxis);
    public static final Supplier<HudRow> SPEED_HV_ROW = HUD_ROW_DEFERRED_REGISTER.register("speed_hv", PlayerHudRows::speedHV);
    public static final Supplier<HudRow> SNEAKING_ROW = HUD_ROW_DEFERRED_REGISTER.register("sneaking", PlayerHudRows::sneaking);
    public static final Supplier<HudRow> SPRINTING_ROW = HUD_ROW_DEFERRED_REGISTER.register("sprinting", PlayerHudRows::sprinting);
    public static final Supplier<HudRow> PLAYER_EXPERIENCE_ROW = HUD_ROW_DEFERRED_REGISTER.register("player_experience", PlayerExperienceHudRow::new);
    public static final Supplier<HudRow> BLOCK_BREAK_SPEED_ROW = HUD_ROW_DEFERRED_REGISTER.register("block_break_speed", PlayerHudRows::blockBreakSpeed);
    public static final Supplier<HudRow> SCULK_WARNING_LEVEL_ROW = HUD_ROW_DEFERRED_REGISTER.register("sculk_warning_level", PlayerHudRows::sculkWarningLevel);
    public static final Supplier<HudRow> DISTANCE_ROW = HUD_ROW_DEFERRED_REGISTER.register("distance", PlayerHudRows::distance);

    // World & Chunks (12 rows)
    public static final Supplier<HudRow> LIGHT_LEVEL_ROW = HUD_ROW_DEFERRED_REGISTER.register("light_level", WorldHudRows::lightLevel);
    public static final Supplier<HudRow> BIOME_ROW = HUD_ROW_DEFERRED_REGISTER.register("biome", WorldHudRows::biome);
    public static final Supplier<HudRow> BIOME_REG_NAME_ROW = HUD_ROW_DEFERRED_REGISTER.register("biome_reg_name", WorldHudRows::biomeRegName);
    public static final Supplier<HudRow> SLIME_CHUNK_ROW = HUD_ROW_DEFERRED_REGISTER.register("slime_chunk", WorldHudRows::slimeChunk);
    public static final Supplier<HudRow> REGION_FILE_ROW = HUD_ROW_DEFERRED_REGISTER.register("region_file", WorldHudRows::regionFile);
    public static final Supplier<HudRow> LOADED_CHUNKS_ROW = HUD_ROW_DEFERRED_REGISTER.register("loaded_chunks_count", WorldHudRows::loadedChunksCount);
    public static final Supplier<HudRow> CHUNK_SECTIONS_ROW = HUD_ROW_DEFERRED_REGISTER.register("chunk_sections", WorldHudRows::chunkSections);
    public static final Supplier<HudRow> ENTITIES_ROW = HUD_ROW_DEFERRED_REGISTER.register("entities", WorldHudRows::entities);
    public static final Supplier<HudRow> CLIENT_ENTITIES_ROW = HUD_ROW_DEFERRED_REGISTER.register("entities_client_world", WorldHudRows::clientEntities);
    public static final Supplier<HudRow> BLOCK_ENTITIES_ROW = HUD_ROW_DEFERRED_REGISTER.register("tile_entities", WorldHudRows::blockEntities);
    public static final Supplier<HudRow> PARTICLE_COUNT_ROW = HUD_ROW_DEFERRED_REGISTER.register("particle_count", WorldHudRows::particleCount);
    public static final Supplier<HudRow> MOB_CAPS_ROW = HUD_ROW_DEFERRED_REGISTER.register("mob_caps", WorldHudRows::mobCaps);

    // Crosshair Target Inspection (20 rows)
    public static final Supplier<HudRow> LOOKING_AT_BLOCK_ROW = HUD_ROW_DEFERRED_REGISTER.register("looking_at_block", InspectionHudRows::lookingAtBlock);
    public static final Supplier<HudRow> LOOKING_AT_BLOCK_CHUNK_ROW = HUD_ROW_DEFERRED_REGISTER.register("looking_at_block_chunk", InspectionHudRows::lookingAtBlockChunk);
    public static final Supplier<HudRow> BLOCK_PROPS_ROW = HUD_ROW_DEFERRED_REGISTER.register("block_props", InspectionHudRows::blockProps);
    public static final Supplier<HudRow> COMPARATOR_OUTPUT_ROW = HUD_ROW_DEFERRED_REGISTER.register("comparator_output", InspectionHudRows::comparatorOutput);
    public static final Supplier<HudRow> HONEY_LEVEL_ROW = HUD_ROW_DEFERRED_REGISTER.register("honey_level", InspectionHudRows::honeyLevel);
    public static final Supplier<HudRow> BEE_COUNT_ROW = HUD_ROW_DEFERRED_REGISTER.register("bee_count", InspectionHudRows::beeCount);
    public static final Supplier<HudRow> FURNACE_XP_ROW = HUD_ROW_DEFERRED_REGISTER.register("furnace_xp", InspectionHudRows::furnaceXp);
    public static final Supplier<HudRow> LOOKING_AT_ENTITY_ROW = HUD_ROW_DEFERRED_REGISTER.register("looking_at_entity", InspectionHudRows::lookingAtEntity);
    public static final Supplier<HudRow> ENTITY_REG_NAME_ROW = HUD_ROW_DEFERRED_REGISTER.register("entity_reg_name", InspectionHudRows::entityRegName);
    public static final Supplier<HudRow> LOOKING_AT_EFFECTS_ROW = HUD_ROW_DEFERRED_REGISTER.register("looking_at_effects", InspectionHudRows::lookingAtEffects);
    public static final Supplier<HudRow> LOOKING_AT_PLAYER_EXP_ROW = HUD_ROW_DEFERRED_REGISTER.register("looking_at_player_exp", InspectionHudRows::lookingAtPlayerExp);
    public static final Supplier<HudRow> ZOMBIE_CONVERSION_ROW = HUD_ROW_DEFERRED_REGISTER.register("zombie_conversion", InspectionHudRows::zombieConversion);
    public static final Supplier<HudRow> HORSE_SPEED_ROW = HUD_ROW_DEFERRED_REGISTER.register("horse_speed", InspectionHudRows::horseSpeed);
    public static final Supplier<HudRow> HORSE_JUMP_ROW = HUD_ROW_DEFERRED_REGISTER.register("horse_jump", InspectionHudRows::horseJump);
    public static final Supplier<HudRow> HORSE_MAX_HEALTH_ROW = HUD_ROW_DEFERRED_REGISTER.register("horse_max_health", InspectionHudRows::horseMaxHealth);
    public static final Supplier<HudRow> PANDA_GENE_ROW = HUD_ROW_DEFERRED_REGISTER.register("panda_gene", InspectionHudRows::pandaGene);
    public static final Supplier<HudRow> DOLPHIN_TREASURE_ROW = HUD_ROW_DEFERRED_REGISTER.register("dolphin_treasure", InspectionHudRows::dolphinTreasure);
    public static final Supplier<HudRow> ENTITY_VARIANT_ROW = HUD_ROW_DEFERRED_REGISTER.register("entity_variant", InspectionHudRows::entityVariant);
    public static final Supplier<HudRow> ENTITY_HOME_POS_ROW = HUD_ROW_DEFERRED_REGISTER.register("entity_home_pos", InspectionHudRows::entityHomePos);
    public static final Supplier<HudRow> COPPER_AGING_ROW = HUD_ROW_DEFERRED_REGISTER.register("copper_aging", InspectionHudRows::copperAging);

    @SubscribeEvent
    public static void registerRegistries(@NotNull NewRegistryEvent event) {
        event.register(HUD_ROW_REGISTRY);
    }

    public static void register(IEventBus bus) {
        HUD_ROW_DEFERRED_REGISTER.register(bus);
    }
}
