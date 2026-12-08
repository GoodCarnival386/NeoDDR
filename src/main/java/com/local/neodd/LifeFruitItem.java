package com.local.neodd;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class LifeFruitItem extends Item {
    public LifeFruitItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity eater) {
        if (eater instanceof ServerPlayer player && !RegrowthProgress.consumeLifeFruit(player)) {
            return stack;
        }
        return super.finishUsingItem(stack, level, eater);
    }
}