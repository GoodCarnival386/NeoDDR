package com.local.neodd.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class CaveDoublePlantBlock extends DoublePlantBlock {
    public static final MapCodec<CaveDoublePlantBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            TagKey.codec(Registries.BLOCK).fieldOf("substrate").forGetter(block -> block.substrate),
            propertiesCodec()
    ).apply(instance, CaveDoublePlantBlock::new));

    private final TagKey<Block> substrate;

    public CaveDoublePlantBlock(TagKey<Block> substrate, Properties properties) {
        super(properties);
        this.substrate = substrate;
    }

    @Override
    public MapCodec<CaveDoublePlantBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState ground, BlockGetter level, BlockPos pos) {
        return ground.is(substrate);
    }
}