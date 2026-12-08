package com.local.neodd.block;

import com.local.neodd.ModBlocks;
import com.local.neodd.ModSounds;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class RegrowthTrapBlock extends Block {
    public enum Kind { TILE, WARNING_TILE, FALLING_TILE, SCULK_MARKER, GALM_MARKER, TENDRIL, LONG_TENDRIL, USED_DEBILITATOR, EXHALER }

    public static boolean isGenerationMarker(Block block) {
        return block instanceof RegrowthTrapBlock trap && (trap.kind == Kind.SCULK_MARKER || trap.kind == Kind.GALM_MARKER);
    }

    public static final MapCodec<RegrowthTrapBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.STRING.xmap(Kind::valueOf, Kind::name).fieldOf("kind").forGetter(block -> block.kind),
            propertiesCodec()).apply(instance, RegrowthTrapBlock::new));
    private final Kind kind;

    public RegrowthTrapBlock(Kind kind, Properties properties) {
        super(properties);
        this.kind = kind;
    }

    @Override
    protected MapCodec<RegrowthTrapBlock> codec() { return CODEC; }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (kind == Kind.TILE && level instanceof ServerLevel && entity instanceof LivingEntity
                && !entity.isSpectator()) {
            level.setBlockAndUpdate(pos, ModBlocks.TRAPPED_STONE_TILES_PRE_FALL.get().defaultBlockState());
        }
        super.stepOn(level, pos, state, entity);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState previous, boolean moving) {
        if (!state.is(previous.getBlock()) && kind != Kind.TILE) {
            int delay = switch (kind) {
                case TENDRIL, LONG_TENDRIL -> 20;
                case USED_DEBILITATOR -> 600;
                case EXHALER -> 60;
                default -> 1;
            };
            level.scheduleTick(pos, this, delay);
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighbor, BlockPos neighborPos, boolean moving) {
        if (kind == Kind.FALLING_TILE) level.scheduleTick(pos, this, 1);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        switch (kind) {
            case WARNING_TILE -> level.setBlockAndUpdate(pos, ModBlocks.TRAPPED_STONE_TILES_FALL.get().defaultBlockState());
            case FALLING_TILE -> {
                if (pos.getY() > level.getMinBuildHeight() && FallingBlock.isFree(level.getBlockState(pos.below()))) {
                    FallingBlockEntity.fall(level, pos, state);
                }
            }
            case GALM_MARKER -> level.setBlockAndUpdate(pos, (random.nextFloat() < 0.30F
                    ? ModBlocks.GALM_DEBILITATOR : ModBlocks.SOUL_BURNER).get().defaultBlockState());
            case SCULK_MARKER -> {
                if (random.nextFloat() < 0.25F) {
                    level.setBlockAndUpdate(pos, ModBlocks.SCULK_EXHALER.get().defaultBlockState());
                } else if (random.nextFloat() >= 0.92F && level.isEmptyBlock(pos.above())) {
                    level.setBlockAndUpdate(pos, ModBlocks.SLEEPING_ANNIHILATOR.get().defaultBlockState());
                    level.setBlockAndUpdate(pos.above(), ModBlocks.SLEEPING_ANNIHILATOR_TOP.get().defaultBlockState());
                } else {
                    level.setBlockAndUpdate(pos, ModBlocks.FAKE_SCULK_SENSOR.get().defaultBlockState());
                }
            }
            case TENDRIL -> level.setBlockAndUpdate(pos, ModBlocks.SCULK_TENDRIL.get().defaultBlockState());
            case LONG_TENDRIL -> level.setBlockAndUpdate(pos, ModBlocks.LONG_SCULK_TENDRIL.get().defaultBlockState());
            case USED_DEBILITATOR -> level.setBlockAndUpdate(pos, ModBlocks.GALM_DEBILITATOR.get().defaultBlockState());
            case EXHALER -> {
                if (level.hasNearbyAlivePlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 16)) {
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF,
                            pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 60, 0.25, 0.25, 0.25, 0.2);
                    level.playSound(null, pos, net.minecraft.sounds.SoundEvents.PLAYER_BREATH, SoundSource.BLOCKS, 0.5F, 1);
                }
                level.scheduleTick(pos, this, 60);
            }
            case TILE -> { }
        }
    }

    public static void triggerDebilitator(ServerLevel level, BlockPos pos, Player player) {
        level.setBlockAndUpdate(pos, ModBlocks.GALM_DEBILITATOR_UNACTIVE.get().defaultBlockState());
        level.playSound(null, pos, ModSounds.DEBILITATORTRIGGER.get(), SoundSource.BLOCKS, 1, 1);
        player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600, 1));
    }
}