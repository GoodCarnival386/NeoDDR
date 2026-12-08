package com.local.neodd;

import com.local.neodd.block.CaveDoublePlantBlock;
import com.local.neodd.block.CavePlantBlock;
import com.local.neodd.block.RegrowthTrapBlock;
import com.local.neodd.block.HorizontalFacingBlock;
import com.local.neodd.block.RotatableBlock;
import com.local.neodd.block.TimeCapsuleBlock;
import com.local.neodd.block.OpenTimeCapsuleBlock;
import com.local.neodd.block.WaterloggedFacingBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NeoDDR.MOD_ID);
    public static final DeferredBlock<Block> REINFORCED_GLASS = BLOCKS.registerSimpleBlock("reinforced_glass", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<RotatedPillarBlock> SCULK_BONE_BLOCK = BLOCKS.register("sculk_bone_block", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(35, 1200).sound(SoundType.BONE_BLOCK).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> REINFORCED_LAMP = BLOCKS.registerSimpleBlock("reinforced_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> REINFORCED_LAMP_ON = BLOCKS.registerSimpleBlock("reinforced_lamp_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> OVERLOADED_SCULK = BLOCKS.registerSimpleBlock("overloaded_sculk", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_HEART = BLOCKS.registerSimpleBlock("sculk_heart", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_CARAPACE = BLOCKS.registerSimpleBlock("sculk_carapace", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> DEAD_SCULK = BLOCKS.registerSimpleBlock("dead_sculk", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ANCIENT_VASE = BLOCKS.registerSimpleBlock("ancient_vase", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ANCIENT_VASE_SPAWNER = BLOCKS.registerSimpleBlock("ancient_vase_spawner", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SMOOTH_DEEPSLATE = BLOCKS.registerSimpleBlock("smooth_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<WaterloggedFacingBlock> LARGE_ANCIENT_VASE = BLOCKS.register("large_ancient_vase", () -> new WaterloggedFacingBlock(true, BlockBehaviour.Properties.of().strength(15, 10).requiresCorrectToolForDrops().noCollission().noOcclusion()));
    public static final DeferredBlock<Block> LARGE_ANCIENT_VASE_TOP = BLOCKS.registerSimpleBlock("large_ancient_vase_top", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LARGE_ANCIENT_VASE_TOP_WEST = BLOCKS.registerSimpleBlock("large_ancient_vase_top_west", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_BITER = BLOCKS.registerSimpleBlock("sculk_biter", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_BITER_ON = BLOCKS.registerSimpleBlock("sculk_biter_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_BITER_CHARGE = BLOCKS.registerSimpleBlock("sculk_biter_charge", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_EXHALER = registerTrap("sculk_exhaler", RegrowthTrapBlock.Kind.EXHALER);
    public static final DeferredBlock<Block> EXHALER = BLOCKS.registerSimpleBlock("exhaler", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> EXHALER_ON = BLOCKS.registerSimpleBlock("exhaler_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_YAW = BLOCKS.registerSimpleBlock("mechanical_yaw", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_YAW_ACTIVATED = BLOCKS.registerSimpleBlock("mechanical_yaw_activated", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_YAW_ACTIVATED_ON = BLOCKS.registerSimpleBlock("mechanical_yaw_activated_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_YAW_ACTIVATED_CHARGE = BLOCKS.registerSimpleBlock("mechanical_yaw_activated_charge", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_CRUSHER = BLOCKS.registerSimpleBlock("mechanical_crusher", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_CRUSHER_ACTIVATED = BLOCKS.registerSimpleBlock("mechanical_crusher_activated", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_CRUSHER_ACTIVATED_ON = BLOCKS.registerSimpleBlock("mechanical_crusher_activated_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MECHANICAL_CRUSHER_ACTIVATED_CHARGE = BLOCKS.registerSimpleBlock("mechanical_crusher_activated_charge", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PLASMA_BLOCK = BLOCKS.registerSimpleBlock("plasma_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ROUGH_DEEPSLATE = BLOCKS.registerSimpleBlock("rough_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> STONE_TILES = BLOCKS.registerSimpleBlock("stone_tiles", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> TRAPPED_STONE_TILES = registerTrap("trapped_stone_tiles", RegrowthTrapBlock.Kind.TILE);
    public static final DeferredBlock<Block> TRAPPED_STONE_TILES_FALL = registerTrap("trapped_stone_tiles_fall", RegrowthTrapBlock.Kind.FALLING_TILE);
    public static final DeferredBlock<Block> TRAPPED_STONE_TILES_PRE_FALL = registerTrap("trapped_stone_tiles_pre_fall", RegrowthTrapBlock.Kind.WARNING_TILE);
    public static final DeferredBlock<HorizontalFacingBlock> UNBREAKABLE_DOOR_KEYFRAME = registerUnbreakableDoor("unbreakable_door_keyframe");
    public static final DeferredBlock<HorizontalFacingBlock> UNBREAKABLE_DOOR = registerUnbreakableDoor("unbreakable_door");
    public static final DeferredBlock<HorizontalFacingBlock> UNBREAKABLE_DOOR_UPDATE = registerUnbreakableDoor("unbreakable_door_update");
    public static final DeferredBlock<Block> UNBREAKABLE_DEEPSLATE_BRICKS = BLOCKS.registerSimpleBlock("unbreakable_deepslate_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<StairBlock> UNBREAKABLE_DEEPSLATE_BRICKS_STAIRS = BLOCKS.register("unbreakable_deepslate_bricks_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> UNBREAKABLE_DEEPSLATE_BRICKS_SLAB = BLOCKS.register("unbreakable_deepslate_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> UNBREAKABLE_DEEPSLATE_TILES = BLOCKS.registerSimpleBlock("unbreakable_deepslate_tiles", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<StairBlock> UNBREAKABLE_DEEPSLATE_TILES_STAIRS = BLOCKS.register("unbreakable_deepslate_tiles_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> UNBREAKABLE_DEEPSLATE_TILES_SLAB = BLOCKS.register("unbreakable_deepslate_tiles_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> UNBREAKABLE_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("unbreakable_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<StairBlock> UNBREAKABLE_POLISHED_DEEPSLATE_STAIRS = BLOCKS.register("unbreakable_polished_deepslate_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> UNBREAKABLE_POLISHED_DEEPSLATE_SLAB = BLOCKS.register("unbreakable_polished_deepslate_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> STONE_TILES_STAIRS = BLOCKS.register("stone_tiles_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> STONE_TILES_SLAB = BLOCKS.register("stone_tiles_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> UNBREAKABLE_STONE_TILES = BLOCKS.registerSimpleBlock("unbreakable_stone_tiles", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<StairBlock> UNBREAKABLE_STONE_TILES_STAIRS = BLOCKS.register("unbreakable_stone_tiles_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> UNBREAKABLE_STONE_TILES_SLAB = BLOCKS.register("unbreakable_stone_tiles_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> UNBREAKABLE_CHISELED_DEEPSLATE = BLOCKS.registerSimpleBlock("unbreakable_chiseled_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> UNBREAKABLE_SMOOTH_DEEPSLATE = BLOCKS.registerSimpleBlock("unbreakable_smooth_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> UNBREAKABLE_ROUGH_DEEPSLATE = BLOCKS.registerSimpleBlock("unbreakable_rough_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<PressurePlateBlock> UNBREAKABLE_DEEPSLATE_PRESSURE_PLATE = BLOCKS.register("unbreakable_deepslate_pressure_plate", () -> new PressurePlateBlock(BlockSetType.STONE, unbreakableProperties().sound(SoundType.DEEPSLATE).noCollission().pushReaction(PushReaction.BLOCK)));
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER = registerTrap("sculk_traps_spawner", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER_2 = registerTrap("sculk_traps_spawner_2", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER_3 = registerTrap("sculk_traps_spawner_3", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER_4 = registerTrap("sculk_traps_spawner_4", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER_5 = registerTrap("sculk_traps_spawner_5", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<Block> SCULK_TRAPS_SPAWNER_6 = registerTrap("sculk_traps_spawner_6", RegrowthTrapBlock.Kind.SCULK_MARKER);
    public static final DeferredBlock<WaterloggedFacingBlock> FAKE_SCULK_SENSOR = BLOCKS.register("fake_sculk_sensor", () -> new WaterloggedFacingBlock(false, BlockBehaviour.Properties.of().strength(0.4F, 0.2F).sound(SoundType.SCULK_SENSOR).noCollission().noOcclusion()));
    public static final DeferredBlock<Block> SCULK_NEST = BLOCKS.registerSimpleBlock("sculk_nest", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> INFECTED_MUSHROOM = registerCavePlant("infected_mushroom", "sculk_plant_substrates", 10);
    public static final DeferredBlock<Block> SOUL_CRYSTAL = registerCavePlant("soul_crystal", "sculk_plant_substrates", 7);
    public static final DeferredBlock<Block> SCULK_RIBS = BLOCKS.registerSimpleBlock("sculk_ribs", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ENLIGHTENED_DEEPSLATE = BLOCKS.registerSimpleBlock("enlightened_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WEAKENED_BEDROCK = BLOCKS.registerSimpleBlock("weakened_bedrock", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> FERNUS = registerCavePlant("fernus", "sculk_plant_substrates", 12);
    public static final DeferredBlock<CaveDoublePlantBlock> LARGE_FERNUS = registerCavePlant("large_fernus");
    // Keep moss growth disabled. The legacy global delayed update could reload an unloaded chunk.
    public static final DeferredBlock<Block> SCULK_MOSS = registerCavePlant("sculk_moss", "sculk_moss_substrates", 1);
    public static final DeferredBlock<Block> PULSE_FLOWER = registerCavePlant("pulse_flower", "pulse_flower_substrates", 10);
    public static final DeferredBlock<Block> SCULK_MOSS_2 = registerCavePlant("sculk_moss_2", "sculk_moss_substrates", 1);
    public static final DeferredBlock<Block> SCULK_MOSS_3 = registerCavePlant("sculk_moss_3", "sculk_moss_substrates", 1);
    public static final DeferredBlock<Block> SCULK_MOSS_4 = registerCavePlant("sculk_moss_4", "sculk_moss_substrates", 1);
    public static final DeferredBlock<Block> SCULK_SPROUTS = registerCavePlant("sculk_sprouts", "sculk_sprouts_substrates", 2);
    public static final DeferredBlock<Block> LARGE_ANCIENT_VASE_SPAWNER = BLOCKS.registerSimpleBlock("large_ancient_vase_spawner", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_TENDRIL = registerCavePlant("sculk_tendril", "sculk_plant_substrates", 10);
    public static final DeferredBlock<Block> SCULK_TENDRIL_ACTIVE = registerTrap("sculk_tendril_active", RegrowthTrapBlock.Kind.TENDRIL);
    public static final DeferredBlock<Block> PULSE_FLOWER_ACTIVATED = BLOCKS.registerSimpleBlock("pulse_flower_activated", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<CaveDoublePlantBlock> APATINE_PLANT = registerCavePlant("apatine_plant");
    public static final DeferredBlock<Block> EXXO_GROWTH = registerCavePlant("exxo_growth", "sculk_plant_substrates", 8);
    public static final DeferredBlock<Block> WHITE_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("white_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WHITE_NEON_LAMP = BLOCKS.registerSimpleBlock("white_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> BLUE_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("blue_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> BLUE_NEON_LAMP = BLOCKS.registerSimpleBlock("blue_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> BROWN_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("brown_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> BROWN_NEON_LAMP = BLOCKS.registerSimpleBlock("brown_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CYAN_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("cyan_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CYAN_NEON_LAMP = BLOCKS.registerSimpleBlock("cyan_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GREEN_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("green_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GREEN_NEON_LAMP = BLOCKS.registerSimpleBlock("green_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LIGHT_BLUE_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("light_blue_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LIGHT_BLUE_NEON_LAMP = BLOCKS.registerSimpleBlock("light_blue_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LIME_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("lime_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LIME_NEON_LAMP = BLOCKS.registerSimpleBlock("lime_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MAGENTA_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("magenta_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MAGENTA_NEON_LAMP = BLOCKS.registerSimpleBlock("magenta_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ORANGE_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("orange_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ORANGE_NEON_LAMP = BLOCKS.registerSimpleBlock("orange_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PINK_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("pink_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PINK_NEON_LAMP = BLOCKS.registerSimpleBlock("pink_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PURPLE_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("purple_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PURPLE_NEON_LAMP = BLOCKS.registerSimpleBlock("purple_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> RED_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("red_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> RED_NEON_LAMP = BLOCKS.registerSimpleBlock("red_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> YELLOW_NEON_LAMP_OFF = BLOCKS.registerSimpleBlock("yellow_neon_lamp_off", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> YELLOW_NEON_LAMP = BLOCKS.registerSimpleBlock("yellow_neon_lamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> FLUORESCENT_MOSS = BLOCKS.registerSimpleBlock("fluorescent_moss", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CREEPER_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("creeper_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GEAR_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("gear_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MOJANG_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("mojang_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PIGLIN_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("piglin_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ILLAGER_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("illager_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PLANET_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("planet_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SKELETON_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("skeleton_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WARDEN_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("warden_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WITHER_POLISHED_DEEPSLATE = BLOCKS.registerSimpleBlock("wither_polished_deepslate", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_SOIL = BLOCKS.registerSimpleBlock("sculk_soil", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> APATINE_SEEDS = BLOCKS.registerSimpleBlock("apatine_seeds", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> APATINE_STAGE_1 = BLOCKS.registerSimpleBlock("apatine_stage_1", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CREEPER_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("creeper_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GEAR_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("gear_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MOJANG_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("mojang_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PIGLIN_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("piglin_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> ILLAGER_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("illager_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> PLANET_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("planet_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SKELETON_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("skeleton_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WARDEN_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("warden_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> WITHER_CHISELED_STONE_BRICKS = BLOCKS.registerSimpleBlock("wither_chiseled_stone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_RIBS_SMALL = BLOCKS.registerSimpleBlock("sculk_ribs_small", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_RIBS_MEDIUM = BLOCKS.registerSimpleBlock("sculk_ribs_medium", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SHORT_INFECTED_MUSHROOM = registerCavePlant("short_infected_mushroom", "sculk_plant_substrates", 6);
    public static final DeferredBlock<Block> LARGE_INFECTED_MUSHROOM = registerCavePlant("large_infected_mushroom", "sculk_plant_substrates", 16);
    public static final DeferredBlock<Block> VILETHORN = registerCavePlant("vilethorn", "sculk_sprouts_substrates", 10);
    public static final DeferredBlock<HorizontalFacingBlock> INFESTED_SCULK = registerInfectedSculk("infested_sculk");
    public static final DeferredBlock<HorizontalFacingBlock> INFECTED_SCULK_VERY_SMALL = registerInfectedSculk("infected_sculk_very_small");
    public static final DeferredBlock<HorizontalFacingBlock> INFECTED_SCULK_SMALL = registerInfectedSculk("infected_sculk_small");
    public static final DeferredBlock<HorizontalFacingBlock> INFECTED_SCULK_BIG = registerInfectedSculk("infected_sculk_big");
    public static final DeferredBlock<TimeCapsuleBlock> TIME_CAPSULE = BLOCKS.register("time_capsule", () -> new TimeCapsuleBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).sound(SoundType.METAL).strength(-1.0F, 3_600_000.0F)
                    .requiresCorrectToolForDrops().noOcclusion().noLootTable()));
    public static final DeferredBlock<OpenTimeCapsuleBlock> TIME_CAPSULE_OPEN = BLOCKS.register("time_capsule_open",
            () -> new OpenTimeCapsuleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).sound(SoundType.METAL)
                    .strength(3.0F, 10_000.0F).requiresCorrectToolForDrops().noOcclusion()));
    public static final DeferredBlock<Block> IMPULSE_PLATFORM = BLOCKS.registerSimpleBlock("impulse_platform", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> IMPULSE_PLATFORM_ACTIVE = BLOCKS.registerSimpleBlock("impulse_platform_active", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> IMPULSE_PLATFORM_ON = BLOCKS.registerSimpleBlock("impulse_platform_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<RotatableBlock> GALM = BLOCKS.register("galm", () -> new RotatableBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.3F, 3).sound(SoundType.SCULK)));
    public static final DeferredBlock<HorizontalFacingBlock> SPECTATING_GALM = registerHorizontalGalm("spectating_galm");
    public static final DeferredBlock<HorizontalFacingBlock> CORRUPTED_DEEPSLATE = BLOCKS.register("corrupted_deepslate", () -> new HorizontalFacingBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)));
    public static final DeferredBlock<RotatableBlock> CORRUPTED_STONE = BLOCKS.register("corrupted_stone", () -> new RotatableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(3, 6)));
    public static final DeferredBlock<HorizontalFacingBlock> GALM_HOLE = registerHorizontalGalm("galm_hole");
    public static final DeferredBlock<Block> GALMIUM_SPROUTS = registerCavePlant("galmium_sprouts", "galmium_plant_substrates", 4);
    public static final DeferredBlock<Block> GALMIUM_SPROUTS_2 = registerCavePlant("galmium_sprouts_2", "galmium_plant_substrates", 4);
    public static final DeferredBlock<Block> GALMIUM = registerCavePlant("galmium", "galmium_plant_substrates", 12);
    public static final DeferredBlock<Block> SPECTATING_GALMIUM = registerCavePlant("spectating_galmium", "large_galm_fang_substrates", 12);
    public static final DeferredBlock<Block> GALM_DEBILITATOR = BLOCKS.registerSimpleBlock("galm_debilitator", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_DEBILITATOR_UNACTIVE = registerTrap("galm_debilitator_unactive", RegrowthTrapBlock.Kind.USED_DEBILITATOR);
    public static final DeferredBlock<Block> SPIKY_GALMIUM = registerCavePlant("spiky_galmium", "large_galm_fang_substrates", 12);
    public static final DeferredBlock<Block> MOSSY_GALM = BLOCKS.registerSimpleBlock("mossy_galm", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CONSUMING_GALM = BLOCKS.registerSimpleBlock("consuming_galm", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SPECTATING_GALM_CLOSED = BLOCKS.registerSimpleBlock("spectating_galm_closed", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SOUL_BURNER = BLOCKS.registerSimpleBlock("soul_burner", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SLEEPING_ANNIHILATOR = BLOCKS.registerSimpleBlock("sleeping_annihilator", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SLEEPING_ANNIHILATOR_TOP = BLOCKS.registerSimpleBlock("sleeping_annihilator_top", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_STARLAMP = BLOCKS.registerSimpleBlock("sculk_starlamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_STARLAMP_ON = BLOCKS.registerSimpleBlock("sculk_starlamp_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_STARLAMP_2 = BLOCKS.registerSimpleBlock("sculk_starlamp_2", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> SCULK_STARLAMP_2_ON = BLOCKS.registerSimpleBlock("sculk_starlamp_2_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_STARLAMP = BLOCKS.registerSimpleBlock("galm_starlamp", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_STARLAMP_ON = BLOCKS.registerSimpleBlock("galm_starlamp_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_STARLAMP_2 = BLOCKS.registerSimpleBlock("galm_starlamp_2", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_STARLAMP_2_ON = BLOCKS.registerSimpleBlock("galm_starlamp_2_on", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_FANG = registerCavePlant("galm_fang", "large_galm_fang_substrates", 12);
    public static final DeferredBlock<CaveDoublePlantBlock> LARGE_GALM_FANG = registerCavePlant("large_galm_fang");
    public static final DeferredBlock<Block> ETHERIUM_BLOCK = BLOCKS.registerSimpleBlock("etherium_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALMIUM_BUSH = registerCavePlant("galmium_bush", "large_galm_fang_substrates", 12);
    public static final DeferredBlock<Block> GALMIUM_LEAVES = BLOCKS.registerSimpleBlock("galmium_leaves", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<RotatableBlock> PETRONIUM = registerPetronium("petronium");
    public static final DeferredBlock<RotatableBlock> ROUGH_PETRONIUM = registerPetronium("rough_petronium");
    public static final DeferredBlock<RotatableBlock> PETRONIUM_BRICKS = registerPetronium("petronium_bricks");
    public static final DeferredBlock<RotatableBlock> POLISHED_PETRONIUM = registerPetronium("polished_petronium");
    public static final DeferredBlock<RotatableBlock> POLISHED_PETRONIUM_TILES = registerPetronium("polished_petronium_tiles");
    public static final DeferredBlock<RotatableBlock> CUT_PETRONIUM = registerPetronium("cut_petronium");
    public static final DeferredBlock<RotatableBlock> CUT_PETRONIUM_TILES = registerPetronium("cut_petronium_tiles");
    public static final DeferredBlock<SlabBlock> PETRONIUM_SLAB = BLOCKS.register("petronium_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> PETRONIUM_STAIRS = BLOCKS.register("petronium_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> ROUGH_PETRONIUM_SLAB = BLOCKS.register("rough_petronium_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> ROUGH_PETRONIUM_STAIRS = BLOCKS.register("rough_petronium_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> PETRONIUM_BRICK_SLAB = BLOCKS.register("petronium_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> PETRONIUM_BRICK_STAIRS = BLOCKS.register("petronium_brick_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> POLISHED_PETRONIUM_TILES_SLAB = BLOCKS.register("polished_petronium_tiles_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> POLISHED_PETRONIUM_TILES_STAIRS = BLOCKS.register("polished_petronium_tiles_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> CUT_PETRONIUM_TILES_SLAB = BLOCKS.register("cut_petronium_tiles_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> CUT_PETRONIUM_TILES_STAIRS = BLOCKS.register("cut_petronium_tiles_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> COMBUSTED_SOUL_CRYSTAL = registerDeepLightPlant("combusted_soul_crystal", "combusted_soul_crystal_substrates", 10);
    public static final DeferredBlock<Block> COMBUSTED_SOUL_CRYSTAL_BLOCK = BLOCKS.registerSimpleBlock("combusted_soul_crystal_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<RotatableBlock> CORRUPTED_COMBUSTED_SOUL_CRYSTAL_BLOCK = BLOCKS.register("corrupted_combusted_soul_crystal_block", () -> new RotatableBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> COMBUSTED_SOUL_CRYSTAL_BLOCK_NORMAL = BLOCKS.registerSimpleBlock("combusted_soul_crystal_block_normal", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER = registerTrap("galm_traps_spawner", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER_2 = registerTrap("galm_traps_spawner_2", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER_3 = registerTrap("galm_traps_spawner_3", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER_4 = registerTrap("galm_traps_spawner_4", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER_5 = registerTrap("galm_traps_spawner_5", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALM_TRAPS_SPAWNER_6 = registerTrap("galm_traps_spawner_6", RegrowthTrapBlock.Kind.GALM_MARKER);
    public static final DeferredBlock<Block> GALMIUM_CLAWS = registerCavePlant("galmium_claws", "large_galm_fang_substrates", 12);
    public static final DeferredBlock<Block> MOONSTONE_CRYSTAL = registerDeepLightPlant("moonstone_crystal", "moonstone_crystal_substrates", 7);
    public static final DeferredBlock<Block> PHANTASMAL_SPROUTS = registerDeepLightPlant("phantasmal_sprouts", "deep_light_plant_substrates", 3);
    public static final DeferredBlock<Block> PHANTASMAL_FLOWER = registerDeepLightPlant("phantasmal_flower", "deep_light_plant_substrates", 10);
    public static final DeferredBlock<Block> GHOST_FLOWERS = registerDeepLightPlant("ghost_flowers", "deep_light_plant_substrates", 10);
    public static final DeferredBlock<Block> MOONSTONE_CRYSTAL_BLOCK = BLOCKS.registerSimpleBlock("moonstone_crystal_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE = BLOCKS.registerSimpleBlock("grimstone", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> COBBLED_GRIMSTONE = BLOCKS.registerSimpleBlock("cobbled_grimstone", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_2 = BLOCKS.registerSimpleBlock("grimstone_2", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_3 = BLOCKS.registerSimpleBlock("grimstone_3", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_4 = BLOCKS.registerSimpleBlock("grimstone_4", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_5 = BLOCKS.registerSimpleBlock("grimstone_5", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_6 = BLOCKS.registerSimpleBlock("grimstone_6", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> POLISHED_GRIMSTONE = BLOCKS.registerSimpleBlock("polished_grimstone", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_BRICKS = BLOCKS.registerSimpleBlock("grimstone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CRACKED_GRIMSTONE_BRICKS = BLOCKS.registerSimpleBlock("cracked_grimstone_bricks", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_TILES = BLOCKS.registerSimpleBlock("grimstone_tiles", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CRACKED_GRIMSTONE_TILES = BLOCKS.registerSimpleBlock("cracked_grimstone_tiles", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> CHISELED_GRIMSTONE = BLOCKS.registerSimpleBlock("chiseled_grimstone", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<StairBlock> COBBLED_GRIMSTONE_STAIRS = BLOCKS.register("cobbled_grimstone_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> COBBLED_GRIMSTONE_SLAB = BLOCKS.register("cobbled_grimstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<WallBlock> COBBLED_GRIMSTONE_WALL = BLOCKS.register("cobbled_grimstone_wall", () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> POLISHED_GRIMSTONE_STAIRS = BLOCKS.register("polished_grimstone_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> POLISHED_GRIMSTONE_SLAB = BLOCKS.register("polished_grimstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<WallBlock> POLISHED_GRIMSTONE_WALL = BLOCKS.register("polished_grimstone_wall", () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> GRIMSTONE_BRICK_STAIRS = BLOCKS.register("grimstone_brick_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> GRIMSTONE_BRICK_SLAB = BLOCKS.register("grimstone_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<WallBlock> GRIMSTONE_BRICK_WALL = BLOCKS.register("grimstone_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> GRIMSTONE_TILE_STAIRS = BLOCKS.register("grimstone_tile_stairs", () -> new StairBlock(Blocks.STONE.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> GRIMSTONE_TILE_SLAB = BLOCKS.register("grimstone_tile_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<WallBlock> GRIMSTONE_TILE_WALL = BLOCKS.register("grimstone_tile_wall", () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> GRIMSTONE_7 = BLOCKS.registerSimpleBlock("grimstone_7", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GHOST_STONE_PLANT = registerDeepLightPlant("ghost_stone_plant", "ghost_stone_plant_substrates", 16);
    public static final DeferredBlock<Block> GRIMSTONE_8 = BLOCKS.registerSimpleBlock("grimstone_8", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_9 = BLOCKS.registerSimpleBlock("grimstone_9", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_IRON_ORE = BLOCKS.registerSimpleBlock("grimstone_iron_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_GOLD_ORE = BLOCKS.registerSimpleBlock("grimstone_gold_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_DIAMOND_ORE = BLOCKS.registerSimpleBlock("grimstone_diamond_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_EMERALD_ORE = BLOCKS.registerSimpleBlock("grimstone_emerald_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_REDSTONE_ORE = BLOCKS.registerSimpleBlock("grimstone_redstone_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GRIMSTONE_LAPISLAZULI_ORE = BLOCKS.registerSimpleBlock("grimstone_lapislazuli_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> GHOST_JELLY = BLOCKS.registerSimpleBlock("ghost_jelly", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> LONG_SCULK_TENDRIL = registerCavePlant("long_sculk_tendril", "sculk_plant_substrates", 16);
    public static final DeferredBlock<Block> LONG_SCULK_TENDRIL_ACTIVE = registerTrap("long_sculk_tendril_active", RegrowthTrapBlock.Kind.LONG_TENDRIL);

    private static DeferredBlock<RotatableBlock> registerPetronium(String id) {
        return BLOCKS.register(id, () -> new RotatableBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE).strength(0.6F, 10).sound(SoundType.COPPER)));
    }

    private static DeferredBlock<HorizontalFacingBlock> registerInfectedSculk(String id) {
        return BLOCKS.register(id, () -> new HorizontalFacingBlock(false, BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE).strength(0.3F, 0.5F).sound(SoundType.SCULK).noOcclusion()));
    }

    private static DeferredBlock<HorizontalFacingBlock> registerHorizontalGalm(String id) {
        return BLOCKS.register(id, () -> new HorizontalFacingBlock(true, BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE).strength(0.3F, 3).sound(SoundType.SCULK).noOcclusion()));
    }

    private static DeferredBlock<HorizontalFacingBlock> registerUnbreakableDoor(String id) {
        return BLOCKS.register(id, () -> new HorizontalFacingBlock(false, unbreakableProperties()));
    }

    private static BlockBehaviour.Properties unbreakableProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(-1, 3600000).requiresCorrectToolForDrops();
    }

    private static DeferredBlock<CaveDoublePlantBlock> registerCavePlant(String id) {
        TagKey<Block> substrate = TagKey.create(Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(NeoDDR.MOD_ID, id + "_substrates"));
        return BLOCKS.register(id, () -> new CaveDoublePlantBlock(substrate, BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT).instabreak().noCollission().sound(SoundType.SCULK_VEIN)
                .offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    }

    private static DeferredBlock<Block> registerTrap(String name, RegrowthTrapBlock.Kind kind) {
        return BLOCKS.register(name, () -> {
            var properties = BlockBehaviour.Properties.of().mapColor(MapColor.STONE);
            if (kind == RegrowthTrapBlock.Kind.TENDRIL || kind == RegrowthTrapBlock.Kind.LONG_TENDRIL) {
                properties.noCollission().noOcclusion().instabreak().sound(SoundType.SCULK);
            }
            return new RegrowthTrapBlock(kind, properties);
        });
    }

    private static DeferredBlock<Block> registerCavePlant(String name, String substrate, int height) {
        return BLOCKS.register(name, () -> new CavePlantBlock(TagKey.create(Registries.BLOCK, NeoDDR.id(substrate)), height,
                BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).noCollission().instabreak().sound(SoundType.SCULK)));
    }

    private static DeferredBlock<Block> registerDeepLightPlant(String name, String substrate, int height) {
        return BLOCKS.register(name, () -> new CavePlantBlock(TagKey.create(Registries.BLOCK, NeoDDR.id(substrate)), height,
                BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).noCollission().instabreak()
                        .sound(SoundType.GRASS).lightLevel(state -> 7)));
    }

    private ModBlocks() {}
}