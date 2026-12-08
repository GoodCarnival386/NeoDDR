package com.local.neodd.gametest;

import com.local.neodd.NeoDDR;
import com.local.neodd.ModEntities;
import com.local.neodd.ModBlocks;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(NeoDDR.MOD_ID)
@PrefixGameTestTemplate(false)
public final class WorldgenTests {
    @GameTest(template = "state_test")
    public static void restoredDecorationsPlaceOnTheirSubstrates(GameTestHelper helper) {
        var level = helper.getLevel();
        var pos = new BlockPos(1, 2, 1);
        var origin = helper.absolutePos(pos);
        var configs = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE);
        var generator = level.getChunkSource().getGenerator();
        var random = RandomSource.create(42);
        for (String name : List.of("galmium", "galm_traps_spawner", "sculk_traps_spawner", "large_ancient_vase_spawner")) {
            var configured = configs.getHolderOrThrow(ResourceKey.create(Registries.CONFIGURED_FEATURE, id(name))).value();
            var patch = (net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration) configured.config();
            var inner = patch.feature().value();
            helper.setBlock(pos, Blocks.CAVE_AIR);
            helper.setBlock(pos.above(), Blocks.CAVE_AIR);
            helper.setBlock(pos.below(), Blocks.DIRT);
            helper.assertTrue(!inner.place(level, generator, random, origin), "Accepted dirt: " + name);
            helper.setBlock(pos.below(), name.startsWith("galm") ? ModBlocks.GALM.get() : Blocks.SCULK);
            if (name.equals("large_ancient_vase_spawner")) {
                helper.setBlock(pos.above(), Blocks.STONE);
                helper.assertTrue(!inner.place(level, generator, random, origin), "Vase overwrote a solid ceiling");
                helper.assertTrue(helper.getBlockState(pos).isAir(), "Placement left half a vase");
                helper.setBlock(pos.above(), Blocks.CAVE_AIR);
            }
            helper.assertTrue(inner.place(level, generator, random, origin), "Placement failed: " + name);
        }
        helper.assertBlockPresent(ModBlocks.LARGE_ANCIENT_VASE.get(), pos);
        helper.assertBlockPresent(ModBlocks.LARGE_ANCIENT_VASE_TOP.get(), pos.above());
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void additionalTemplatesAreAttachedToBiomes(GameTestHelper helper) {
        var biomes = helper.getLevel().registryAccess().registryOrThrow(Registries.BIOME);
        boolean includeLegacy = Boolean.getBoolean("neoddr.testLegacyResources");
        for (var biome : List.of(Biomes.PLAINS, ResourceKey.create(Registries.BIOME, id("deep_light")),
                ResourceKey.create(Registries.BIOME, id("rotten_caverns")))) {
            var steps = biomes.getHolderOrThrow(biome).value().getGenerationSettings().features();
            int step = GenerationStep.Decoration.UNDERGROUND_STRUCTURES.ordinal();
            for (String name : List.of("creeper_structure_remnants", "illager_structure_remnants", "warden_structure_remnants",
                    "wither_structure_remnants", "time_capsule_chamber", "galmium_cloud", "galmium_cloud_2", "moonstone_crystal_1")) {
                boolean expected = includeLegacy && (!name.startsWith("galmium_cloud") || biome.location().equals(id("rotten_caverns")))
                        && (!name.equals("moonstone_crystal_1") || biome.location().equals(id("deep_light")));
                var placed = ResourceKey.create(Registries.PLACED_FEATURE, id(name));
                boolean present = steps.size() > step && steps.get(step).stream().anyMatch(feature -> feature.is(placed));
                helper.assertTrue(present == expected, "Unexpected availability of " + name + " in " + biome.location());
            }
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void deepLightPlantsPlaceOnGrimstone(GameTestHelper helper) {
        var level = helper.getLevel();
        var registries = level.registryAccess();
        var key = ResourceKey.create(Registries.BIOME, id("deep_light"));
        var biome = registries.registryOrThrow(Registries.BIOME).getHolderOrThrow(key).value();
        var features = biome.getGenerationSettings().features().get(GenerationStep.Decoration.VEGETAL_DECORATION.ordinal());
        var pos = new BlockPos(1, 2, 1);
        for (String name : List.of("ghost_flowers", "moonstone_crystal", "phantasmal_flower", "phantasmal_sprouts")) {
            var placed = ResourceKey.create(Registries.PLACED_FEATURE, id(name));
            helper.assertTrue(features.stream().anyMatch(feature -> feature.is(placed)), "Deep Light is missing " + placed.location());
            var configuration = registries.registryOrThrow(Registries.CONFIGURED_FEATURE)
                    .getHolderOrThrow(ResourceKey.create(Registries.CONFIGURED_FEATURE, id(name))).value().config();
            var patch = (net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration) configuration;
            var inner = patch.feature().value();
            var generator = level.getChunkSource().getGenerator();
            var origin = helper.absolutePos(pos);
            helper.setBlock(pos.below(), Blocks.DIRT);
            helper.setBlock(pos, Blocks.CAVE_AIR);
            helper.assertTrue(!inner.place(level, generator, RandomSource.create(0), origin), "Plant accepted dirt: " + name);
            helper.setBlock(pos.below(), com.local.neodd.ModBlocks.GRIMSTONE.get());
            helper.assertTrue(inner.place(level, generator, RandomSource.create(0), origin), "Plant rejected Grimstone: " + name);
            helper.assertTrue(helper.getBlockState(pos).getLightEmission() == 7, "Wrong light level: " + name);
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void undergroundTemplatesPlaceInDeepDark(GameTestHelper helper) {
        var level = helper.getLevel();
        var registries = level.registryAccess();
        var biome = registries.registryOrThrow(Registries.BIOME).getHolderOrThrow(Biomes.DEEP_DARK).value();
        var features = biome.getGenerationSettings().features().get(GenerationStep.Decoration.UNDERGROUND_STRUCTURES.ordinal());
        boolean includeLegacy = Boolean.getBoolean("neoddr.testLegacyResources");
        var origin = helper.absolutePos(new BlockPos(1, 1, 1));
        origin = origin.atY(level.getMinBuildHeight() + 8);
        level.setBlockAndUpdate(origin, Blocks.DEEPSLATE.defaultBlockState());

        for (String name : List.of("ancient_fossil", "the_sculk_heart", "subterranean_vault")) {
            var key = ResourceKey.create(Registries.PLACED_FEATURE, id(name));
            helper.assertTrue(features.stream().anyMatch(feature -> feature.is(key)) == includeLegacy,
                    "Unexpected Deep Dark template availability: " + name);
            if (!includeLegacy) {
                continue;
            }
            var configured = registries.registryOrThrow(Registries.CONFIGURED_FEATURE)
                    .getHolderOrThrow(ResourceKey.create(Registries.CONFIGURED_FEATURE, id(name))).value();
            var random = new LegacyRandomSource(0) {
                @Override
                public int nextInt(int bound) {
                    return 0;
                }
            };
            level.setBlockAndUpdate(origin, Blocks.DEEPSLATE.defaultBlockState());
            helper.assertTrue(configured.place(level, level.getChunkSource().getGenerator(), random, origin),
                    "Could not place template " + name);
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void deepDarkDecorationsAndSpawns(GameTestHelper helper) {
        var registries = helper.getLevel().registryAccess();
        var biome = registries.registryOrThrow(Registries.BIOME).getHolderOrThrow(Biomes.DEEP_DARK).value();
        var features = biome.getGenerationSettings().features().get(GenerationStep.Decoration.VEGETAL_DECORATION.ordinal());
        var plantPos = new BlockPos(1, 2, 1);
        for (String name : List.of("sculk_moss", "sculk_moss_2", "sculk_moss_3", "sculk_moss_4", "sculk_sprouts",
                "sculk_tendril", "long_sculk_tendril", "pulse_flower", "soul_crystal")) {
            var key = ResourceKey.create(Registries.PLACED_FEATURE, id(name));
            helper.assertTrue(features.stream().anyMatch(feature -> feature.is(key)), "Deep Dark is missing " + key.location());
            var config = registries.registryOrThrow(Registries.CONFIGURED_FEATURE)
                    .getHolderOrThrow(ResourceKey.create(Registries.CONFIGURED_FEATURE, id(name))).value();
            helper.setBlock(plantPos.below(), Blocks.DIRT);
            helper.setBlock(plantPos, Blocks.CAVE_AIR);
            var patch = (net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration) config.config();
            var inner = patch.feature().value();
            var level = helper.getLevel();
            var generator = level.getChunkSource().getGenerator();
            var position = helper.absolutePos(plantPos);
            helper.assertTrue(!inner.place(level, generator, RandomSource.create(0), position), "Plant accepted dirt: " + name);
            helper.setBlock(plantPos.below(), name.startsWith("sculk_moss") ? Blocks.DEEPSLATE_TILES : Blocks.SCULK);
            helper.assertTrue(inner.place(level, generator, RandomSource.create(0), position), "Plant failed to place: " + name);
            helper.assertTrue(helper.getBlockState(plantPos).is(net.minecraft.core.registries.BuiltInRegistries.BLOCK.get(id(name))),
                    "Wrong plant placed: " + name);
        }
        var spawns = biome.getMobSettings().getMobs(MobCategory.MONSTER).unwrap();
        for (var mob : List.of(ModEntities.CORRUPTED_SKELETON_DEAD, ModEntities.SPREADER, ModEntities.STALKER_STATUE, ModEntities.TENTACLE_LAMP)) {
            var type = mob.type().get();
            helper.assertTrue(spawns.stream().anyMatch(spawn -> spawn.type == type), "Deep Dark cannot select " + mob.type().getId());
            helper.assertTrue(SpawnPlacements.getPlacementType(type) == SpawnPlacementTypes.ON_GROUND,
                    "Missing ground placement rules for " + mob.type().getId());
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void caveBiomesAreLocatable(GameTestHelper helper) {
        // GameTest itself uses a flat world, so exercise the normal Overworld sampler explicitly.
        var registries = helper.getLevel().registryAccess();
        var preset = registries.registryOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
                .getHolderOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
        var source = MultiNoiseBiomeSource.createFromPreset(preset);
        var sampler = RandomState.create(registries.registryOrThrow(Registries.NOISE_SETTINGS)
                .getHolderOrThrow(NoiseGeneratorSettings.OVERWORLD).value(), registries.registryOrThrow(Registries.NOISE).asLookup(), 0L).sampler();
        for (String name : List.of("deep_light", "rotten_caverns")) {
            var key = ResourceKey.create(Registries.BIOME, id(name));
            var found = source.findClosestBiome3d(new BlockPos(0, 0, 0), 6400, 32, 64,
                    biome -> biome.is(key), sampler, helper.getLevel());
            helper.assertTrue(found != null && found.getSecond().is(key), "Overworld locate could not find " + key.location());
            NeoDDR.LOGGER.info("Seed 0 Overworld locate: {} at {}", key.location(), found.getFirst());
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void grimstoneOreRegistration(GameTestHelper helper) {
        assertUndergroundFeatures(helper, "deep_light", List.of("grimstone_diamond_ore", "grimstone_emerald_ore",
                "grimstone_gold_ore", "grimstone_iron_ore", "grimstone_lapislazuli_ore", "grimstone_redstone_ore",
                "grimstone", "grimstone_2", "grimstone_3", "grimstone_4", "grimstone_5", "grimstone_6", "grimstone_7",
                "grimstone_8", "grimstone_9"));
        assertUndergroundFeatures(helper, "rotten_caverns", List.of("galm", "corrupted_stone", "mossy_galm",
                "consuming_galm", "spectating_galm_closed", "petronium", "rough_petronium", "combusted_soul_crystal_block"));
        assertUndergroundFeatures(helper, ResourceLocation.withDefaultNamespace("deep_dark"), List.of("overloaded_sculk",
                "sculk_biter", "fake_sculk_sensor", "sculk_ribs", "enlightened_deepslate", "fluorescent_moss",
                "sculk_soil", "sculk_ribs_small", "sculk_ribs_medium", "corrupted_deepslate", "galm_hole",
                "corrupted_combusted_soul_crystal_block"));
        helper.succeed();
    }

    private static void assertUndergroundFeatures(GameTestHelper helper, String biome, List<String> featureIds) {
        assertUndergroundFeatures(helper, id(biome), featureIds);
    }

    private static void assertUndergroundFeatures(GameTestHelper helper, ResourceLocation biome, List<String> featureIds) {
        var registries = helper.getLevel().registryAccess();
        var biomeHolder = registries.registryOrThrow(Registries.BIOME)
                .getHolder(ResourceKey.create(Registries.BIOME, biome));
        var placedFeatures = registries.registryOrThrow(Registries.PLACED_FEATURE);
        boolean includeLegacy = Boolean.getBoolean("neoddr.testLegacyResources");
        helper.assertTrue(biomeHolder.isPresent(), "Missing biome: " + biome);

        for (String featureId : featureIds) {
            var key = ResourceKey.create(Registries.PLACED_FEATURE, id(featureId));
            helper.assertTrue(placedFeatures.getHolder(key).isPresent() == includeLegacy,
                    "Unexpected availability for " + key.location());
            if (includeLegacy) {
                var features = biomeHolder.orElseThrow().value().getGenerationSettings().features();
                helper.assertTrue(features.size() > GenerationStep.Decoration.UNDERGROUND_ORES.ordinal()
                                && features.get(GenerationStep.Decoration.UNDERGROUND_ORES.ordinal()).stream()
                                        .anyMatch(holder -> holder.is(key)),
                        biome + " is missing underground feature " + key.location());
            }
        }
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(NeoDDR.MOD_ID, path);
    }

    private WorldgenTests() {}
}