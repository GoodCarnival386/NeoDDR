package com.local.neodd;

import com.mojang.serialization.Codec;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class RegrowthInteractions {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, NeoDDR.MOD_ID);
    public static final net.neoforged.neoforge.registries.DeferredHolder<MobEffect, MobEffect> INSANITY = EFFECTS.register("insanity",
            () -> new MobEffect(MobEffectCategory.HARMFUL, 0x102629) {});
    public static final net.neoforged.neoforge.registries.DeferredHolder<MobEffect, MobEffect> COOLDOWN = EFFECTS.register("cooldown",
            () -> new MobEffect(MobEffectCategory.NEUTRAL, 0x345264) {});
    private static final java.util.function.Supplier<AttachmentType<Boolean>> STALKER_DEFEATED =
            RegrowthProgress.ATTACHMENTS.register("stalker_defeated", () -> AttachmentType.builder(() -> false).serialize(Codec.BOOL).build());

    public static void onTarget(LivingChangeTargetEvent event) {
        if (event.getNewAboutToBeSetTarget() instanceof ServerPlayer player
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(ModItems.AWARENESS_GLASSES_HELMET.get())) {
            player.serverLevel().sendParticles(player, net.minecraft.core.particles.ParticleTypes.ANGRY_VILLAGER, false,
                    player.getX(), player.getEyeY() + 0.75, player.getZ(), 1, 0, 0, 0, 0);
        }
        if (event.getEntity().getType() == ModEntities.STALKER.type().get()
                && event.getNewAboutToBeSetTarget() instanceof ServerPlayer player && !player.isCreative()
                && !player.hasEffect(MobEffects.DARKNESS)) {
            player.level().playSound(null, event.getEntity().blockPosition(), ModSounds.CAVECHIMES.get(), SoundSource.HOSTILE, 0.2F, 1F);
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 1220));
            RegrowthProgress.award(player, "stalker_fate");
        }
    }

    public static void onDeath(LivingDeathEvent event) {
        if (event.getEntity().level() instanceof net.minecraft.server.level.ServerLevel server) {
            var entity = event.getEntity();
            if (entity.getType() == ModEntities.CORRUPTED_SKELETON.type().get()) {
                ModEntities.CORRUPTED_SKELETON_DEAD.type().get().spawn(server, entity.blockPosition(), net.minecraft.world.entity.MobSpawnType.MOB_SUMMONED);
            } else if (entity.getType() == ModEntities.SOUL_KEY_AWAKE.type().get()) {
                entity.spawnAtLocation(ModItems.SOUL_KEY.get());
            }
        }
        if (event.getEntity().getType() == ModEntities.STALKER_STATUE.type().get()
                && event.getEntity().level() instanceof net.minecraft.server.level.ServerLevel level
                && level.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL) {
            var pos = event.getEntity().blockPosition();
            for (int offset = 0; offset < 3; offset++) {
                level.levelEvent(2001, pos.above(offset), net.minecraft.world.level.block.Block.getId(Blocks.STONE.defaultBlockState()));
            }
            ModEntities.STALKER.type().get().spawn(level, pos, net.minecraft.world.entity.MobSpawnType.MOB_SUMMONED);
        }
        if (event.getEntity().getType() == ModEntities.STALKER.type().get()
                && event.getEntity().level() instanceof net.minecraft.server.level.ServerLevel level) {
            level.getServer().overworld().setData(STALKER_DEFEATED, true);
        }
    }

    public static void onBlockUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND || !(event.getEntity() instanceof ServerPlayer player)) return;
        var level = player.serverLevel();
        var pos = event.getPos();
        if (!level.mayInteract(player, pos)) return;
        var state = level.getBlockState(pos);
        var stack = event.getItemStack();
        if (state.is(ModBlocks.GALM_DEBILITATOR.get())) {
            com.local.neodd.block.RegrowthTrapBlock.triggerDebilitator(level, pos, player);
        } else if (wakeTrap(player, pos)) {
            // The trap consumed the interaction.
        } else if (player.isSecondaryUseActive() && stack.is(ModItems.MOSSY_FLUORITE.get()) && state.is(Blocks.GRINDSTONE)) {
            stack.consume(1, player);
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.FLUORITE_CRYSTAL.get()));
            RegrowthProgress.award(player, "glowing_crystals");
        } else if (stack.is(ModItems.SOUL_KEY.get()) && state.is(ModBlocks.UNBREAKABLE_DOOR_KEYFRAME.get())) {
            if (!level.destroyBlock(pos, false)) return;
            var pending = new java.util.ArrayDeque<net.minecraft.core.BlockPos>();
            pending.add(pos);
            while (!pending.isEmpty()) {
                var current = pending.removeFirst();
                for (Direction direction : Direction.values()) {
                    var neighbor = current.relative(direction);
                    if (!neighbor.closerThan(pos, 16) || !level.hasChunkAt(neighbor) || !level.mayInteract(player, neighbor)) continue;
                    var door = level.getBlockState(neighbor);
                    if (door.is(ModBlocks.UNBREAKABLE_DOOR.get()) && level.destroyBlock(neighbor, false)) pending.add(neighbor);
                }
            }
            stack.consume(1, player);
            RegrowthProgress.award(player, "key_past");
        } else if (stack.is(ModItems.VOID_BREAKER.get()) && state.is(Blocks.BEDROCK)
                && level.getServer().overworld().getData(STALKER_DEFEATED)) {
            if (player.getCooldowns().isOnCooldown(stack.getItem())) return;
            player.getCooldowns().addCooldown(stack.getItem(), 20);
            if (level.random.nextFloat() < 0.35F) {
                RegrowthProgress.award(player, "gotcha");
                player.removeEffect(INSANITY);
                level.setBlockAndUpdate(pos, ModBlocks.WEAKENED_BEDROCK.get().defaultBlockState());
            }
        } else return;
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    public static void onBlockAttack(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getAction() == PlayerInteractEvent.LeftClickBlock.Action.START
                && event.getEntity() instanceof ServerPlayer player && wakeTrap(player, event.getPos())) event.setCanceled(true);
    }

    public static boolean wakeTrap(ServerPlayer player, net.minecraft.core.BlockPos pos) {
        var level = player.serverLevel();
        if (player.isSpectator() || !level.mayInteract(player, pos) || level.getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL) return false;
        var state = level.getBlockState(pos);
        if (state.is(ModBlocks.FAKE_SCULK_SENSOR.get())) {
            if (!level.destroyBlock(pos, false)) return false;
            ModEntities.SCULK_PARASITE.type().get().spawn(level, pos, net.minecraft.world.entity.MobSpawnType.MOB_SUMMONED);
            return true;
        }
        if (!state.is(ModBlocks.SLEEPING_ANNIHILATOR.get()) && !state.is(ModBlocks.SLEEPING_ANNIHILATOR_TOP.get())) return false;
        var base = state.is(ModBlocks.SLEEPING_ANNIHILATOR_TOP.get()) ? pos.below() : pos;
        var top = base.above();
        if (!level.mayInteract(player, base) || !level.mayInteract(player, top)) return false;
        if (level.getBlockState(base).is(ModBlocks.SLEEPING_ANNIHILATOR.get())) level.removeBlock(base, false);
        if (level.getBlockState(top).is(ModBlocks.SLEEPING_ANNIHILATOR_TOP.get())) level.removeBlock(top, false);
        ModEntities.ANNIHILATOR.type().get().spawn(level, base, net.minecraft.world.entity.MobSpawnType.MOB_SUMMONED);
        return true;
    }

    private RegrowthInteractions() {}
}