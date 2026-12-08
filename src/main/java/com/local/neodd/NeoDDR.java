package com.local.neodd;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(NeoDDR.MOD_ID)
public final class NeoDDR {
    public static final String MOD_ID = "neoddr";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NeoDDR(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlockEntities.TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        RegrowthArmor.register(modEventBus);
        ModSounds.SOUNDS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);
        RegrowthInteractions.EFFECTS.register(modEventBus);
        CastleInput.registerEvents(modEventBus);
        EquipmentAbility.registerEvents(modEventBus);
        NeoForge.EVENT_BUS.addListener(RegrowthProgress::login);
        NeoForge.EVENT_BUS.addListener(RegrowthProgress::respawn);
        NeoForge.EVENT_BUS.addListener(RegrowthProgress::crafted);
        NeoForge.EVENT_BUS.addListener(RegrowthProgress::smelted);
        NeoForge.EVENT_BUS.addListener(RegrowthInteractions::onTarget);
        NeoForge.EVENT_BUS.addListener(RegrowthInteractions::onDeath);
        NeoForge.EVENT_BUS.addListener(RegrowthInteractions::onBlockUse);
        NeoForge.EVENT_BUS.addListener(RegrowthInteractions::onBlockAttack);
        NeoForge.EVENT_BUS.addListener(EquipmentAbility::protectPhasedPlayer);
        NeoForge.EVENT_BUS.addListener(EquipmentAbility::advanceEquipmentStages);
        RegrowthProgress.ATTACHMENTS.register(modEventBus);
        modEventBus.addListener(ModEntities::registerAttributes);
        modEventBus.addListener(ModEntities::registerSpawnPlacements);
        LOGGER.info("Neo DDR local migration workspace initialized with base registries");
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}