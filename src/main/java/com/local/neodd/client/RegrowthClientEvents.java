package com.local.neodd.client;

import com.local.neodd.CastleInput;
import com.local.neodd.EquipmentAbility;
import com.local.neodd.ModItems;
import com.local.neodd.NeoDDR;
import com.local.neodd.RegrowthInteractions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = NeoDDR.MOD_ID, value = Dist.CLIENT)
public final class RegrowthClientEvents {
    private static final net.minecraft.resources.ResourceLocation OVERLAY = NeoDDR.id("textures/screens/mysterious_entity_higher_res.png");
    private static final String KEY_CATEGORY = "key.categories.neoddr";
    private static final KeyMapping PRIMARY = new KeyMapping("key.neoddr.special_ability", GLFW.GLFW_KEY_R, KEY_CATEGORY);
    private static final KeyMapping SECONDARY = new KeyMapping("key.neoddr.laser_mask", GLFW.GLFW_KEY_G, KEY_CATEGORY);

    @EventBusSubscriber(modid = NeoDDR.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class KeyRegistration {
        @SubscribeEvent
        public static void register(RegisterKeyMappingsEvent event) {
            event.register(PRIMARY);
            event.register(SECONDARY);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        var minecraft = Minecraft.getInstance();
        boolean primary = false;
        boolean secondary = false;
        while (PRIMARY.consumeClick()) primary = true;
        while (SECONDARY.consumeClick()) secondary = true;
        if (minecraft.player == null || minecraft.screen != null) return;
        if (primary) PacketDistributor.sendToServer(new EquipmentAbility(false));
        if (secondary) PacketDistributor.sendToServer(new EquipmentAbility(true));
    }

    @SubscribeEvent
    public static void onKey(InputEvent.Key event) {
        var minecraft = Minecraft.getInstance();
        if (event.getAction() != GLFW.GLFW_PRESS || minecraft.screen != null || minecraft.player == null
                || !minecraft.player.getMainHandItem().is(ModItems.CASTLE.get())) return;
        int key = switch (event.getKey()) {
            case GLFW.GLFW_KEY_UP -> 0;
            case GLFW.GLFW_KEY_DOWN -> 1;
            case GLFW.GLFW_KEY_LEFT -> 2;
            case GLFW.GLFW_KEY_RIGHT -> 3;
            case GLFW.GLFW_KEY_B -> 4;
            case GLFW.GLFW_KEY_A -> 5;
            case GLFW.GLFW_KEY_ENTER -> 6;
            default -> -1;
        };
        if (key >= 0) PacketDistributor.sendToServer(new CastleInput(key));
    }

    @SubscribeEvent
    public static void renderInsanity(RenderGuiEvent.Pre event) {
        var minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !minecraft.player.hasEffect(RegrowthInteractions.INSANITY)
                || minecraft.getResourceManager().getResource(OVERLAY).isEmpty()) return;
        var gui = event.getGuiGraphics();
        com.mojang.blaze3d.systems.RenderSystem.enableBlend();
        gui.blit(OVERLAY, 0, 0, 0F, 0F, gui.guiWidth(), gui.guiHeight(), gui.guiWidth(), gui.guiHeight());
        com.mojang.blaze3d.systems.RenderSystem.disableBlend();
    }

    private RegrowthClientEvents() {}
}