package com.local.neodd;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class RegrowthProgress {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, NeoDDR.MOD_ID);
    private static final Supplier<AttachmentType<Integer>> LIFE_FRUITS = ATTACHMENTS.register("life_fruits",
            () -> AttachmentType.builder(() -> 0).serialize(Codec.intRange(0, 5)).copyOnDeath().build());
    private static final ResourceLocation LIFE_BONUS = NeoDDR.id("life_fruit_health");

    public static void award(ServerPlayer player, String path) {
        var advancement = player.server.getAdvancements().get(NeoDDR.id(path));
        if (advancement != null) {
            for (String criterion : advancement.value().criteria().keySet()) {
                player.getAdvancements().award(advancement, criterion);
            }
        }
    }

    public static boolean consumeLifeFruit(ServerPlayer player) {
        int count = player.getData(LIFE_FRUITS);
        if (count >= 5) {
            return false;
        }
        player.setData(LIFE_FRUITS, count + 1);
        applyLifeBonus(player);
        if (count == 4) {
            award(player, "life_fruit_full");
        }
        return true;
    }

    private static void applyLifeBonus(ServerPlayer player) {
        int count = player.getData(LIFE_FRUITS);
        if (count > 0) {
            player.getAttribute(Attributes.MAX_HEALTH).addOrReplacePermanentModifier(
                    new AttributeModifier(LIFE_BONUS, count * 4.0, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    public static void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) applyLifeBonus(player);
    }

    public static void respawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) applyLifeBonus(player);
    }

    public static void crafted(PlayerEvent.ItemCraftedEvent event) {
        awardCrafting(event.getEntity(), event.getCrafting());
    }

    public static void smelted(PlayerEvent.ItemSmeltedEvent event) {
        awardCrafting(event.getEntity(), event.getSmelting());
    }

    private static void awardCrafting(net.minecraft.world.entity.player.Player entity, ItemStack stack) {
        if (entity instanceof ServerPlayer player) {
            if (stack.is(ModItems.LIFE_FRUIT.get())) award(player, "highway_inmortality");
            if (stack.is(ModItems.ETHEREUM_COIN.get())) award(player, "not_the_best_idea");
        }
    }

    private RegrowthProgress() {}
}