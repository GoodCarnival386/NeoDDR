package com.local.neodd.gametest;

import com.local.neodd.ModBlocks;
import com.local.neodd.NeoDDR;
import com.local.neodd.block.TimeCapsuleInventory;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(NeoDDR.MOD_ID)
@PrefixGameTestTemplate(false)
public final class BlockStateTests {

    @GameTest(template = "state_test")
    public static void timeCapsuleOpensAndSavesInventory(GameTestHelper helper) {
        var level = helper.getLevel();
        var pos = new BlockPos(1, 2, 1);
        var absolute = helper.absolutePos(pos);
        var levelData = level.getServer().getWorldData().overworldData();
        long originalAge = levelData.getGameTime();
        helper.setBlock(pos.below(), Blocks.STONE);
        try {
            levelData.setGameTime(0);
            helper.setBlock(pos, ModBlocks.TIME_CAPSULE.get());
            level.neighborChanged(absolute, Blocks.STONE, absolute.below());
            helper.assertBlockPresent(ModBlocks.TIME_CAPSULE.get(), pos);

            levelData.setGameTime(2_400_001L);
            level.neighborChanged(absolute, Blocks.STONE, absolute.below());
            helper.assertBlockPresent(ModBlocks.TIME_CAPSULE_OPEN.get(), pos);
        } finally {
            levelData.setGameTime(originalAge);
        }

        TimeCapsuleInventory inventory = helper.getBlockEntity(pos);
        int lastSlot = inventory.getContainerSize() - 1;
        inventory.setItem(lastSlot, new ItemStack(Items.ECHO_SHARD, 3));
        var saved = inventory.saveWithoutMetadata(level.registryAccess());
        var loaded = new TimeCapsuleInventory(absolute, helper.getBlockState(pos));
        loaded.loadWithComponents(saved, level.registryAccess());
        helper.assertTrue(loaded.getItem(lastSlot).is(Items.ECHO_SHARD) && loaded.getItem(lastSlot).getCount() == 3,
                "Time capsule inventory did not survive the NBT round trip");
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void directionalStates(GameTestHelper helper) {
        BlockState petronium = ModBlocks.PETRONIUM.get().defaultBlockState();
        BlockState door = ModBlocks.UNBREAKABLE_DOOR.get().defaultBlockState();
        helper.assertTrue(petronium.setValue(BlockStateProperties.FACING, Direction.UP)
                .rotate(Rotation.CLOCKWISE_90).getValue(BlockStateProperties.FACING) == Direction.UP,
                "Six-way facing must preserve vertical faces when rotated");
        helper.assertTrue(door.rotate(Rotation.CLOCKWISE_90).getValue(BlockStateProperties.HORIZONTAL_FACING) == Direction.EAST,
                "Horizontal facing must rotate from north to east");
        helper.assertTrue(ModBlocks.SCULK_BONE_BLOCK.get().defaultBlockState().getValue(BlockStateProperties.AXIS) == Direction.Axis.Y,
                "Sculk bone must default to the vertical axis");
        helper.assertTrue(!ModBlocks.UNBREAKABLE_DEEPSLATE_PRESSURE_PLATE.get().defaultBlockState().getValue(BlockStateProperties.POWERED),
                "Pressure plate must default to unpowered");
        for (Block block : List.of(ModBlocks.LARGE_ANCIENT_VASE.get(), ModBlocks.FAKE_SCULK_SENSOR.get())) {
            BlockState state = block.defaultBlockState();
            helper.assertTrue(state.getFluidState().isEmpty(), "Block must default to dry: " + block);
            helper.assertTrue(state.setValue(BlockStateProperties.WATERLOGGED, true).getFluidState().is(Fluids.WATER),
                    "Waterlogged block must supply water: " + block);
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void cavePlantSubstrates(GameTestHelper helper) {
        assertPlant(helper, ModBlocks.APATINE_PLANT.get(), ModBlocks.SCULK_SOIL.get());
        assertPlant(helper, ModBlocks.LARGE_FERNUS.get(), Blocks.SCULK);
        assertPlant(helper, ModBlocks.LARGE_GALM_FANG.get(), ModBlocks.MOSSY_GALM.get());
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void sculkMossDoesNotScheduleGrowth(GameTestHelper helper) {
        BlockPos pos = new BlockPos(1, 1, 1);
        for (Block moss : List.of(ModBlocks.SCULK_MOSS.get(), ModBlocks.SCULK_MOSS_2.get(),
                ModBlocks.SCULK_MOSS_3.get(), ModBlocks.SCULK_MOSS_4.get())) {
            helper.setBlock(pos, moss);
            helper.assertTrue(helper.getBlockState(pos).is(moss), "Expected placed moss: " + moss);
            helper.assertTrue(!helper.getBlockState(pos).isRandomlyTicking(), "Moss must not receive random ticks: " + moss);
            helper.assertTrue(!helper.getLevel().getBlockTicks().hasScheduledTick(helper.absolutePos(pos), moss),
                    "Placing moss must not schedule a block tick: " + moss);
        }
        helper.succeed();
    }

    private static void assertPlant(GameTestHelper helper, DoublePlantBlock plant, Block substrate) {
        BlockPos ground = new BlockPos(1, 1, 1);
        BlockPos base = ground.above();
        BlockPos absoluteBase = helper.absolutePos(base);
        helper.setBlock(ground, Blocks.STONE);
        helper.assertTrue(!plant.defaultBlockState().canSurvive(helper.getLevel(), absoluteBase),
                "Plant must reject stone: " + plant);
        helper.setBlock(ground, substrate);
        helper.assertTrue(plant.defaultBlockState().canSurvive(helper.getLevel(), absoluteBase),
                "Plant must accept its original substrate: " + plant);
        DoublePlantBlock.placeAt(helper.getLevel(), plant.defaultBlockState(), absoluteBase, Block.UPDATE_ALL);
        BlockState upper = helper.getBlockState(base.above());
        helper.assertTrue(upper.is(plant) && upper.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER,
                "Placement must create the upper half: " + plant);
        helper.setBlock(ground, Blocks.STONE);
        helper.assertTrue(helper.getBlockState(base).isAir() && helper.getBlockState(base.above()).isAir(),
                "Removing valid ground must remove both halves: " + plant);
    }

    private BlockStateTests() {}
}