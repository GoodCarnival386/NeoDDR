package com.local.neodd;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.HashSet;

public record EquipmentAbility(boolean secondary) implements CustomPacketPayload {
    private static final String STAGE_END = "neoddr_ability_stage_end";
    private static final java.util.function.Supplier<AttachmentType<Long>> PHASE_UNTIL =
            RegrowthProgress.ATTACHMENTS.register("phase_until", () -> AttachmentType.builder(() -> 0L).build());
    public static final Type<EquipmentAbility> TYPE = new Type<>(NeoDDR.id("equipment_ability"));
    private static final StreamCodec<RegistryFriendlyByteBuf, EquipmentAbility> CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, EquipmentAbility::secondary, EquipmentAbility::new);

    public static void registerEvents(net.neoforged.bus.api.IEventBus bus) {
        bus.addListener(EquipmentAbility::register);
    }

    private static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, (message, context) -> {
            if (context.player() instanceof ServerPlayer player) activate(player, message.secondary());
        });
    }

    public static boolean activate(ServerPlayer player, boolean secondary) {
        if (!player.isAlive() || player.isSpectator()) return false;
        if (!secondary) {
            long now = player.serverLevel().getGameTime();
            if (player.getData(PHASE_UNTIL) > now) return false;
            Item item;
            if (wears(player, EquipmentSlot.CHEST, ModItems.VOID_COLLAR_CHESTPLATE.get())) {
                item = ModItems.VOID_COLLAR_CHESTPLATE.get();
            } else if (wearsSet(player, ModItems.PHANTOM_ARMOR_HELMET.get(), ModItems.PHANTOM_ARMOR_CHESTPLATE.get(),
                    ModItems.PHANTOM_ARMOR_LEGGINGS.get(), ModItems.PHANTOM_ARMOR_BOOTS.get())) {
                item = ModItems.PHANTOM_ARMOR_CHESTPLATE.get();
            } else return false;
            if (player.getCooldowns().isOnCooldown(item)) return false;
            player.getCooldowns().addCooldown(item, 600);
            player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 200, 1, false, false));
            player.setData(PHASE_UNTIL, now + 200);
            if (item == ModItems.VOID_COLLAR_CHESTPLATE.get()) {
                changeStage(player, EquipmentSlot.CHEST, ModItems.VOID_COLLAR_CHARGE_CHESTPLATE.get(), now + 600);
            } else {
                changeStage(player, EquipmentSlot.HEAD, ModItems.PHANTOM_ARMOR_INVISIBLE_HELMET.get(), now + 200);
                changeStage(player, EquipmentSlot.CHEST, ModItems.PHANTOM_ARMOR_INVISIBLE_CHESTPLATE.get(), now + 200);
                changeStage(player, EquipmentSlot.LEGS, ModItems.PHANTOM_ARMOR_INVISIBLE_LEGGINGS.get(), now + 200);
                changeStage(player, EquipmentSlot.FEET, ModItems.PHANTOM_ARMOR_INVISIBLE_BOOTS.get(), now + 200);
            }
            return true;
        }

        Item mask = ModItems.ANCIENT_ILLUSIONER_MASK_HELMET.get();
        if (wears(player, EquipmentSlot.HEAD, mask) && !player.getCooldowns().isOnCooldown(mask)) {
            player.getCooldowns().addCooldown(mask, 200);
            var level = player.serverLevel();
            changeStage(player, EquipmentSlot.HEAD, ModItems.ANCIENT_ILLUSIONER_MASK_CHARGE_HELMET.get(), level.getGameTime() + 200);
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                var pos = player.blockPosition().relative(direction, 2);
                if (level.hasChunkAt(pos) && level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()
                        && level.getBlockState(pos.above()).getCollisionShape(level, pos.above()).isEmpty()) {
                    ModEntities.REPLICATE.type().get().spawn(level, pos, MobSpawnType.MOB_SUMMONED);
                }
            }
            return true;
        }
        if (!wearsSet(player, ModItems.ANCIENT_HELMET.get(), ModItems.ANCIENT_CHESTPLATE.get(),
                ModItems.ANCIENT_LEGGINGS.get(), ModItems.ANCIENT_BOOTS.get())
                || player.hasEffect(RegrowthInteractions.COOLDOWN)) return false;
        player.addEffect(new MobEffectInstance(RegrowthInteractions.COOLDOWN, 400, 1, false, false));
        beam(player);
        return true;
    }

    private static void changeStage(ServerPlayer player, EquipmentSlot slot, Item replacement, long endsAt) {
        player.setItemSlot(slot, stage(player.getItemBySlot(slot), replacement, endsAt));
    }

    private static ItemStack stage(ItemStack stack, Item replacement, long endsAt) {
        ItemStack result = stack.transmuteCopy(replacement);
        CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> tag.putLong(STAGE_END, endsAt));
        return result;
    }

    public static void advanceEquipmentStages(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        var inventory = player.getInventory();
        long now = player.serverLevel().getGameTime();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            ItemStack updated = nextStage(stack, now);
            if (stack != updated) inventory.setItem(slot, updated);
        }
    }

    private static ItemStack nextStage(ItemStack stack, long now) {
        var data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.contains(STAGE_END)) return stack;
        long end = data.copyTag().getLong(STAGE_END);
        if (now < end) return stack;
        Item next;
        if (stack.is(ModItems.PHANTOM_ARMOR_INVISIBLE_HELMET.get())) next = ModItems.PHANTOM_ARMOR_CHARGE_HELMET.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_INVISIBLE_CHESTPLATE.get())) next = ModItems.PHANTOM_ARMOR_CHARGE_CHESTPLATE.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_INVISIBLE_LEGGINGS.get())) next = ModItems.PHANTOM_ARMOR_CHARGE_LEGGINGS.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_INVISIBLE_BOOTS.get())) next = ModItems.PHANTOM_ARMOR_CHARGE_BOOTS.get();
        else next = null;
        if (next != null) {
            if (now < end + 400) return stage(stack, next, end + 400);
            stack = stack.transmuteCopy(next);
        }
        if (stack.is(ModItems.PHANTOM_ARMOR_CHARGE_HELMET.get())) next = ModItems.PHANTOM_ARMOR_HELMET.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_CHARGE_CHESTPLATE.get())) next = ModItems.PHANTOM_ARMOR_CHESTPLATE.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_CHARGE_LEGGINGS.get())) next = ModItems.PHANTOM_ARMOR_LEGGINGS.get();
        else if (stack.is(ModItems.PHANTOM_ARMOR_CHARGE_BOOTS.get())) next = ModItems.PHANTOM_ARMOR_BOOTS.get();
        else if (stack.is(ModItems.VOID_COLLAR_CHARGE_CHESTPLATE.get())) next = ModItems.VOID_COLLAR_CHESTPLATE.get();
        else if (stack.is(ModItems.ANCIENT_ILLUSIONER_MASK_CHARGE_HELMET.get())) next = ModItems.ANCIENT_ILLUSIONER_MASK_HELMET.get();
        else return stack;
        ItemStack restored = stack.transmuteCopy(next);
        CustomData.update(DataComponents.CUSTOM_DATA, restored, tag -> tag.remove(STAGE_END));
        return restored;
    }

    private static void beam(ServerPlayer player) {
        var level = player.serverLevel();
        var eye = player.getEyePosition();
        var direction = player.getLookAngle();
        var end = level.clip(new ClipContext(eye, eye.add(direction.scale(14)),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        double range = end.getType() == HitResult.Type.MISS ? 14 : end.getLocation().distanceTo(eye);
        var hit = new HashSet<LivingEntity>();
        for (double distance = 0.5; distance < range; distance += 0.5) {
            var point = eye.add(direction.scale(distance));
            level.sendParticles(ParticleTypes.SONIC_BOOM, point.x, point.y, point.z, 1, 0, 0, 0, 0);
            for (var target : level.getEntitiesOfClass(LivingEntity.class, new AABB(point, point).inflate(0.5),
                    entity -> entity != player && entity.isAlive() && !player.isAlliedTo(entity))) {
                if (hit.add(target)) target.hurt(level.damageSources().sonicBoom(player), 20F);
            }
        }
    }

    public static void protectPhasedPlayer(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && player.getData(PHASE_UNTIL) > player.serverLevel().getGameTime()
                && !event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
        }
    }

    private static boolean wearsSet(ServerPlayer player, Item helmet, Item chest, Item legs, Item boots) {
        return wears(player, EquipmentSlot.HEAD, helmet) && wears(player, EquipmentSlot.CHEST, chest)
                && wears(player, EquipmentSlot.LEGS, legs) && wears(player, EquipmentSlot.FEET, boots);
    }

    private static boolean wears(ServerPlayer player, EquipmentSlot slot, Item item) {
        return player.getItemBySlot(slot).is(item);
    }

    @Override
    public Type<EquipmentAbility> type() { return TYPE; }
}