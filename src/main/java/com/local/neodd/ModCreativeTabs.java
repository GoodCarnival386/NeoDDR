package com.local.neodd;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoDDR.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DEEP_DARK_EXTENDED = TABS.register(
            "deep_dark_extended",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("item_group.neoddr.deep_dark_extended"))
                    .icon(() -> new ItemStack(ModItems.ANCIENT_VASE.get()))
                    .displayItems((parameters, output) -> ModItems.ITEMS.getEntries()
                            .forEach(item -> output.accept(item.get())))
                    .build());

    private ModCreativeTabs() {}
}