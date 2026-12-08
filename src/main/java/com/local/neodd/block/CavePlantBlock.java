package com.local.neodd.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.local.neodd.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class CavePlantBlock extends BushBlock {
    public static final MapCodec<CavePlantBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            TagKey.codec(Registries.BLOCK).fieldOf("substrate").forGetter(block -> block.substrate),
            com.mojang.serialization.Codec.INT.fieldOf("height").forGetter(block -> block.height),
            propertiesCodec()).apply(instance, CavePlantBlock::new));

    private final TagKey<Block> substrate;
    private final int height;
    private final VoxelShape shape;

    public CavePlantBlock(TagKey<Block> substrate, int height, Properties properties) {
        super(properties);
        this.substrate = substrate;
        this.height = height;
        this.shape = Block.box(0, 0, 0, 16, height, 16);
    }

    @Override
    public MapCodec<CavePlantBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState ground, BlockGetter level, BlockPos pos) {
        return ground.is(substrate);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
    }

    @Override
    protected void entityInside(BlockState state, net.minecraft.world.level.Level level, BlockPos pos,
                                net.minecraft.world.entity.Entity entity) {
        if (level.isClientSide || !(entity instanceof net.minecraft.world.entity.LivingEntity) || entity.isSpectator()) return;
        if (state.is(ModBlocks.VILETHORN.get())) {
            entity.hurt(level.damageSources().cactus(), 1F);
        } else if (state.is(ModBlocks.SCULK_TENDRIL.get()) || state.is(ModBlocks.LONG_SCULK_TENDRIL.get())) {
            var active = state.is(ModBlocks.SCULK_TENDRIL.get()) ? ModBlocks.SCULK_TENDRIL_ACTIVE : ModBlocks.LONG_SCULK_TENDRIL_ACTIVE;
            level.setBlockAndUpdate(pos, active.get().defaultBlockState());
            level.playSound(null, pos, net.minecraft.sounds.SoundEvents.WARDEN_TENDRIL_CLICKS,
                    net.minecraft.sounds.SoundSource.BLOCKS, 1, 1);
        }
    }
}