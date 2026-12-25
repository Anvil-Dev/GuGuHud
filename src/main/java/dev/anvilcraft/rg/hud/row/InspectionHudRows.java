package dev.anvilcraft.rg.hud.row;

import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.dolphin.Dolphin;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.panda.Panda;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.entity.monster.zombie.ZombieVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * MiniHUD-equivalent Crosshair Target Inspection HUD info rows.
 */
@SuppressWarnings("resource")
public final class InspectionHudRows {
    private InspectionHudRows() {
    }

    private static @Nullable BlockPos targetBlockPos() {
        HitResult hit = Minecraft.getInstance().hitResult;
        if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
            return blockHit.getBlockPos();
        }
        return null;
    }

    private static @Nullable Entity targetEntity() {
        HitResult hit = Minecraft.getInstance().hitResult;
        if (hit instanceof EntityHitResult entityHit && hit.getType() == HitResult.Type.ENTITY) {
            return entityHit.getEntity();
        }
        return null;
    }

    private static @Nullable Level resolveServerOrClientLevel(Minecraft mc) {
        ClientLevel clientLevel = mc.level;
        if (clientLevel == null) return null;
        MinecraftServer server = mc.getSingleplayerServer();
        if (server != null) {
            ServerLevel serverLevel = server.getLevel(clientLevel.dimension());
            if (serverLevel != null) return serverLevel;
        }
        return clientLevel;
    }

    private static @Nullable Entity resolveServerOrClientEntity(Minecraft mc, Entity clientEntity) {
        Level level = resolveServerOrClientLevel(mc);
        if (level instanceof ServerLevel serverLevel) {
            Entity serverEntity = serverLevel.getEntity(clientEntity.getUUID());
            if (serverEntity != null) return serverEntity;
        }
        return clientEntity;
    }

    public static HudRow lookingAtBlock() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLookingAtBlock, () -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            BlockState state = level.getBlockState(pos);
            String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
            return Component.translatable(
                "gugu_hud.looking_at_block_hud.format",
                state.getBlock().getName(),
                id,
                pos.getX(),
                pos.getY(),
                pos.getZ()
            );
        });
    }

    public static HudRow lookingAtBlockChunk() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLookingAtBlockChunk, () -> {
            BlockPos pos = targetBlockPos();
            if (pos == null) return null;
            return Component.translatable(
                "gugu_hud.looking_at_block_chunk_hud.format",
                pos.getX() >> 4,
                pos.getY() >> 4,
                pos.getZ() >> 4,
                pos.getX() & 15,
                pos.getY() & 15,
                pos.getZ() & 15
            );
        });
    }

    public static HudRow blockProps() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBlockProps, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            BlockState state = level.getBlockState(pos);
            String props = state.getValues()
                .map(v -> v.property().getName() + "=" + v.value())
                .collect(java.util.stream.Collectors.joining(", "));
            if (props.isEmpty()) return null;
            return Component.translatable("gugu_hud.block_props_hud.format", props);
        });
    }

    public static HudRow comparatorOutput() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showComparatorOutput, () -> {
            Minecraft mc = Minecraft.getInstance();
            Level level = resolveServerOrClientLevel(mc);
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            BlockState state = level.getBlockState(pos);
            if (!state.hasAnalogOutputSignal()) return null;
            int signal = state.getAnalogOutputSignal(level, pos, net.minecraft.core.Direction.UP);
            return Component.translatable("gugu_hud.comparator_output_hud.format", signal);
        });
    }

    public static HudRow honeyLevel() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showHoneyLevel, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            BlockState state = level.getBlockState(pos);
            if (!state.hasProperty(BlockStateProperties.LEVEL_HONEY)) return null;
            return Component.translatable("gugu_hud.honey_level_hud.format", state.getValue(BlockStateProperties.LEVEL_HONEY));
        });
    }

    public static HudRow beeCount() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showBeeCount, () -> {
            Minecraft mc = Minecraft.getInstance();
            Level level = resolveServerOrClientLevel(mc);
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof BeehiveBlockEntity beehive) {
                return Component.translatable("gugu_hud.bee_count_hud.format", beehive.getOccupantCount());
            }
            return null;
        });
    }

    public static HudRow furnaceXp() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showFurnaceXp, () -> {
            Minecraft mc = Minecraft.getInstance();
            Level level = resolveServerOrClientLevel(mc);
            BlockPos pos = targetBlockPos();
            if (!(level instanceof ServerLevel serverLevel) || pos == null) return null;
            BlockEntity be = serverLevel.getBlockEntity(pos);
            if (be instanceof AbstractFurnaceBlockEntity furnace) {
                var tag = furnace.saveWithoutMetadata(serverLevel.registryAccess());
                int storedItems = 0;
                if (tag.contains("RecipesUsed")) {
                    var recipes = tag.getCompoundOrEmpty("RecipesUsed");
                    for (String key : recipes.keySet()) {
                        storedItems += recipes.getIntOr(key, 0);
                    }
                }
                return Component.translatable("gugu_hud.furnace_xp_hud.format", storedItems);
            }
            return null;
        });
    }

    public static HudRow lookingAtEntity() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLookingAtEntity, () -> {
            Entity entity = targetEntity();
            if (entity == null) return null;
            if (entity instanceof LivingEntity living) {
                return Component.translatable(
                    "gugu_hud.looking_at_entity_hud.living",
                    entity.getDisplayName(),
                    "%.1f".formatted(living.getHealth()),
                    "%.1f".formatted(living.getMaxHealth())
                );
            }
            return Component.translatable("gugu_hud.looking_at_entity_hud.format", entity.getDisplayName());
        });
    }

    public static HudRow entityRegName() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showEntityRegName, () -> {
            Entity entity = targetEntity();
            if (entity == null) return null;
            String id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString();
            return Component.translatable("gugu_hud.entity_reg_name_hud.format", id);
        });
    }

    public static HudRow lookingAtEffects() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLookingAtEffects, () -> {
            Minecraft mc = Minecraft.getInstance();
            Entity entity = targetEntity();
            if (entity == null) return null;
            Entity resolved = resolveServerOrClientEntity(mc, entity);
            if (!(resolved instanceof LivingEntity living)) return null;
            Collection<MobEffectInstance> effects = living.getActiveEffects();
            if (effects.isEmpty()) return null;
            List<String> parts = new ArrayList<>();
            for (MobEffectInstance inst : effects) {
                String name = inst.getEffect().value().getDisplayName().getString();
                int amp = inst.getAmplifier() + 1;
                int secs = inst.getDuration() / 20;
                parts.add(name + " " + amp + " (" + secs + "s)");
            }
            return Component.translatable("gugu_hud.looking_at_effects_hud.format", String.join(", ", parts));
        });
    }

    public static HudRow lookingAtPlayerExp() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showLookingAtPlayerExp, () -> {
            Minecraft mc = Minecraft.getInstance();
            Entity entity = targetEntity();
            if (entity == null) return null;
            Entity resolved = resolveServerOrClientEntity(mc, entity);
            if (!(resolved instanceof Player player)) return null;
            return Component.translatable(
                "gugu_hud.looking_at_player_exp_hud.format",
                player.experienceLevel,
                "%.0f".formatted(player.experienceProgress * 100f),
                player.totalExperience
            );
        });
    }

    public static HudRow zombieConversion() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showZombieConversion, () -> {
            Minecraft mc = Minecraft.getInstance();
            Entity entity = targetEntity();
            if (entity == null) return null;
            Entity resolved = resolveServerOrClientEntity(mc, entity);
            if (resolved instanceof ZombieVillager zv && zv.isConverting()) {
                return Component.translatable("gugu_hud.zombie_conversion_hud.converting");
            }
            return null;
        });
    }

    public static HudRow horseSpeed() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showHorseSpeed, () -> {
            Entity entity = targetEntity();
            if (!(entity instanceof AbstractHorse horse)) return null;
            double speed = horse.getAttributeValue(Attributes.MOVEMENT_SPEED) * 43.17;
            return Component.translatable("gugu_hud.horse_speed_hud.format", "%.2f".formatted(speed));
        });
    }

    public static HudRow horseJump() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showHorseJump, () -> {
            Entity entity = targetEntity();
            if (!(entity instanceof AbstractHorse horse)) return null;
            double s = horse.getAttributeValue(Attributes.JUMP_STRENGTH);
            double blocks = -0.1817584952 * s * s * s + 3.689713992 * s * s + 2.128599134 * s - 0.343930367;
            return Component.translatable("gugu_hud.horse_jump_hud.format", "%.2f".formatted(blocks));
        });
    }

    public static HudRow horseMaxHealth() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showHorseMaxHealth, () -> {
            Entity entity = targetEntity();
            if (!(entity instanceof AbstractHorse horse)) return null;
            return Component.translatable("gugu_hud.horse_max_health_hud.format", "%.1f".formatted(horse.getMaxHealth()));
        });
    }

    public static HudRow pandaGene() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showPandaGene, () -> {
            Entity entity = targetEntity();
            if (!(entity instanceof Panda panda)) return null;
            return Component.translatable(
                "gugu_hud.panda_gene_hud.format",
                panda.getMainGene().getSerializedName(),
                panda.getHiddenGene().getSerializedName()
            );
        });
    }

    public static HudRow dolphinTreasure() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showDolphinTreasure, () -> {
            Minecraft mc = Minecraft.getInstance();
            Entity entity = targetEntity();
            if (entity == null) return null;
            Entity resolved = resolveServerOrClientEntity(mc, entity);
            if (resolved instanceof Dolphin dolphin) {
                BlockPos pos = dolphin.getNavigation().getTargetPos();
                if (pos != null) {
                    return Component.translatable("gugu_hud.dolphin_treasure_hud.format", pos.getX(), pos.getY(), pos.getZ());
                }
            }
            return null;
        });
    }

    public static HudRow entityVariant() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showEntityVariant, () -> {
            Entity entity = targetEntity();
            if (entity == null) return null;
            String variant = describeVariant(entity);
            if (variant == null) return null;
            return Component.translatable("gugu_hud.entity_variant_hud.format", variant);
        });
    }

    public static HudRow entityHomePos() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showEntityHomePos, () -> {
            Minecraft mc = Minecraft.getInstance();
            Entity entity = targetEntity();
            if (entity == null) return null;
            Entity resolved = resolveServerOrClientEntity(mc, entity);
            if (resolved instanceof Mob mob && mob.hasHome()) {
                BlockPos home = mob.getHomePosition();
                return Component.translatable(
                    "gugu_hud.entity_home_pos_hud.format",
                    home.getX(),
                    home.getY(),
                    home.getZ(),
                    mob.getHomeRadius()
                );
            }
            return null;
        });
    }

    public static HudRow copperAging() {
        return SimpleHudRow.single(() -> GuGuHudRgRules.showCopperAging, () -> {
            ClientLevel level = Minecraft.getInstance().level;
            BlockPos pos = targetBlockPos();
            if (level == null || pos == null) return null;
            Block block = level.getBlockState(pos).getBlock();
            if (block instanceof WeatheringCopper copper) {
                String stage = copper.getAge().getSerializedName();
                Optional<Block> next = WeatheringCopper.getNext(block);
                String nextName = next.map(b -> b.getName().getString()).orElse("-");
                return Component.translatable("gugu_hud.copper_aging_hud.format", stage, nextName);
            }
            return null;
        });
    }

    private static @Nullable String describeVariant(Entity entity) {
        if (entity instanceof Cat cat) {
            return cat.getVariant().unwrapKey().map(k -> k.identifier().getPath()).orElse(null);
        }
        if (entity instanceof Wolf wolf) {
            var variant = wolf.get(DataComponents.WOLF_VARIANT);
            return variant != null ? variant.unwrapKey().map(k -> k.identifier().getPath()).orElse(null) : null;
        }
        if (entity instanceof Frog frog) {
            return frog.getVariant().unwrapKey().map(k -> k.identifier().getPath()).orElse(null);
        }
        if (entity instanceof Axolotl axolotl) {
            return axolotl.getVariant().getName();
        }
        if (entity instanceof Fox fox) {
            return fox.getVariant().getSerializedName();
        }
        if (entity instanceof Rabbit rabbit) {
            return rabbit.getVariant().getSerializedName();
        }
        if (entity instanceof Parrot parrot) {
            return parrot.getVariant().getSerializedName();
        }
        if (entity instanceof Villager villager) {
            var data = villager.getVillagerData();
            String type = data.type().unwrapKey().map(k -> k.identifier().getPath()).orElse("?");
            String prof = data.profession().unwrapKey().map(k -> k.identifier().getPath()).orElse("?");
            return type + " / " + prof + " (Lv." + data.level() + ")";
        }
        if (entity instanceof Slime slime) {
            return "size=" + slime.getSize();
        }
        return null;
    }
}
