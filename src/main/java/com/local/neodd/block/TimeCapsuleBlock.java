package com.local.neodd.block;

import com.local.neodd.ModBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class TimeCapsuleBlock extends FallingBlock {
    private static final MapCodec<TimeCapsuleBlock> CODEC = simpleCodec(TimeCapsuleBlock::new);
    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 16, 15);

    public TimeCapsuleBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<TimeCapsuleBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!tryOpen(level, pos)) {
            super.tick(state, level, pos, random);
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighbor, BlockPos fromPos, boolean moving) {
        super.neighborChanged(state, level, pos, neighbor, fromPos, moving);
        tryOpen(level, pos);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        super.stepOn(level, pos, state, entity);
        tryOpen(level, pos);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        tryOpen(level, pos);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private boolean tryOpen(Level level, BlockPos pos) {
        if (!(level instanceof ServerLevel serverLevel) || !level.getBlockState(pos).is(this)) {
            return false;
        }
        long age = serverLevel.getGameTime();
        if (age > 2_400_000L || (age > 1_200_000L && serverLevel.getRandom().nextFloat() < 0.7f)) {
            return level.setBlockAndUpdate(pos, ModBlocks.TIME_CAPSULE_OPEN.get().defaultBlockState());
        }
        return false;
    }
}