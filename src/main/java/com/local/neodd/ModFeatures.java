package com.local.neodd;

import com.local.neodd.worldgen.UndergroundTemplateFeature;
import java.util.function.Predicate;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.RandomPatchFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, NeoDDR.MOD_ID);
    private static final TagKey<Block> GALMIUM_CLOUD_SITES = TagKey.create(Registries.BLOCK, NeoDDR.id("galmium_cloud_sites"));
    private static final TagKey<Block> VASE_SITES = TagKey.create(Registries.BLOCK, NeoDDR.id("ancient_vase_sites"));
    private static final TagKey<Block> SCULK_TRAP_SITES = TagKey.create(Registries.BLOCK, NeoDDR.id("sculk_plant_substrates"));
    private static final TagKey<Block> GALM_TRAP_SITES = TagKey.create(Registries.BLOCK, NeoDDR.id("galm_trap_sites"));

    static {
        FEATURES.register("ancient_fossil", () -> new UndergroundTemplateFeature("ancient_fossil", 100_000, BlockIgnoreProcessor.AIR));
        FEATURES.register("the_sculk_heart", () -> new UndergroundTemplateFeature("sculk_heart", 100_000, BlockIgnoreProcessor.AIR));
        FEATURES.register("subterranean_vault", () -> new UndergroundTemplateFeature("subterranean_vault", 60_000, BlockIgnoreProcessor.STRUCTURE_BLOCK));
        registerRemnant("creeper_structure_remnants", "creeper_pillar_structure");
        registerRemnant("illager_structure_remnants", "illager_pillar_structure");
        registerRemnant("warden_structure_remnants", "warden_pillar_structure");
        registerRemnant("wither_structure_remnants", "wither_pillar_structure");
        registerRemnant("time_capsule_chamber", "capsule_chamber");
        registerGalmiumCloud("galmium_cloud", "galmium_cloud");
        registerGalmiumCloud("galmium_cloud_2", "galmium_cloud2");
        registerVase("ancient_vase", false);
        registerVase("large_ancient_vase", true);
        registerTrap("sculk_trap", SCULK_TRAP_SITES, true);
        registerTrap("galm_trap", GALM_TRAP_SITES, false);
        FEATURES.register("moonstone_crystal_1", () -> new UndergroundTemplateFeature("moonstone_crystal", 1_000_000,
                5, 8, BlockIgnoreProcessor.STRUCTURE_BLOCK, (level, pos) -> pos.getY() < 30
                        && level.getBiome(pos).is(ResourceKey.create(Registries.BIOME, NeoDDR.id("deep_light")))));
        FEATURES.register("overworld_patch", () -> new RandomPatchFeature(RandomPatchConfiguration.CODEC) {
            @Override
            public boolean place(FeaturePlaceContext<RandomPatchConfiguration> context) {
                return context.level().getLevel().dimension().equals(Level.OVERWORLD) && super.place(context);
            }
        });
        registerOre("overworld_ore", context -> true);
        registerOre("corrupted_deepslate", context -> touches(context, ModBlocks.GALM.get(), ModBlocks.SPECTATING_GALM.get()));
        registerOre("corrupted_combusted_soul_crystal_block", context -> touches(context, ModBlocks.COMBUSTED_SOUL_CRYSTAL_BLOCK.get()));
        registerOre("galm_hole", context -> !context.level().getBlockState(context.origin().above()).isAir());
    }

    private static void registerRemnant(String id, String template) {
        FEATURES.register(id, () -> new UndergroundTemplateFeature(template, 15_000, 1, 1,
                BlockIgnoreProcessor.STRUCTURE_AND_AIR, (level, pos) -> pos.getY() < -15
                        && level.getBlockState(pos).is(Blocks.DEEPSLATE)));
    }

    private static void registerVase(String id, boolean large) {
        FEATURES.register(id, () -> new Feature<NoneFeatureConfiguration>(NoneFeatureConfiguration.CODEC) {
            @Override
            public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
                var level = context.level();
                var pos = context.origin();
                if (!level.getBlockState(pos.below()).is(VASE_SITES)) {
                    return false;
                }
                var vase = large ? ModBlocks.LARGE_ANCIENT_VASE.get() : ModBlocks.ANCIENT_VASE.get();
                return placeDecoration(context, vase, large ? ModBlocks.LARGE_ANCIENT_VASE_TOP.get() : null);
            }
        });
    }

    private static void registerTrap(String id, TagKey<Block> substrate, boolean sculk) {
        FEATURES.register(id, () -> new Feature<NoneFeatureConfiguration>(NoneFeatureConfiguration.CODEC) {
            @Override
            public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
                if (!context.level().getBlockState(context.origin().below()).is(substrate)) {
                    return false;
                }
                var random = context.random();
                if (!sculk) {
                    return placeDecoration(context, random.nextFloat() < 0.3f
                            ? ModBlocks.GALM_DEBILITATOR.get() : ModBlocks.SOUL_BURNER.get(), null);
                }
                if (random.nextFloat() < 0.25f) {
                    return placeDecoration(context, ModBlocks.SCULK_EXHALER.get(), null);
                }
                if (random.nextFloat() < 0.92f) {
                    return placeDecoration(context, ModBlocks.FAKE_SCULK_SENSOR.get(), null);
                }
                return placeDecoration(context, ModBlocks.SLEEPING_ANNIHILATOR.get(), ModBlocks.SLEEPING_ANNIHILATOR_TOP.get());
            }
        });
    }

    private static boolean placeDecoration(FeaturePlaceContext<NoneFeatureConfiguration> context, Block base, Block top) {
        var level = context.level();
        var pos = context.origin();
        var above = pos.above();
        if (level.isOutsideBuildHeight(pos) || !level.getBlockState(pos).isAir() || !level.ensureCanWrite(pos)
                || (top != null && (level.isOutsideBuildHeight(above) || !level.getBlockState(above).isAir()
                        || !level.ensureCanWrite(above)))) {
            return false;
        }
        if (!level.setBlock(pos, base.defaultBlockState(), Block.UPDATE_CLIENTS)) {
            return false;
        }
        if (com.local.neodd.block.RegrowthTrapBlock.isGenerationMarker(base)) {
            level.scheduleTick(pos, base, 1);
        }
        if (top != null) {
            level.setBlock(above, top.defaultBlockState(), Block.UPDATE_CLIENTS);
        }
        return true;
    }

    private static void registerGalmiumCloud(String id, String template) {
        FEATURES.register(id, () -> new UndergroundTemplateFeature(template, 1_000_000, 2, 5,
                BlockIgnoreProcessor.STRUCTURE_BLOCK, (level, pos) -> level.getBlockState(pos).is(GALMIUM_CLOUD_SITES)));
    }

    private static void registerOre(String name, Predicate<FeaturePlaceContext<OreConfiguration>> condition) {
        FEATURES.register(name, () -> new OreFeature(OreConfiguration.CODEC) {
            @Override
            public boolean place(FeaturePlaceContext<OreConfiguration> context) {
                return context.level().getLevel().dimension().equals(Level.OVERWORLD)
                        && condition.test(context) && super.place(context);
            }
        });
    }

    private static boolean touches(FeaturePlaceContext<OreConfiguration> context, Block... neighbors) {
        for (Direction direction : Direction.values()) {
            var state = context.level().getBlockState(context.origin().relative(direction));
            for (Block neighbor : neighbors) {
                if (state.is(neighbor)) {
                    return true;
                }
            }
        }
        return false;
    }

    private ModFeatures() {}
}