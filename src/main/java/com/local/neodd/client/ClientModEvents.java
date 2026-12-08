package com.local.neodd.client;

import com.local.neodd.ModEntities;
import com.local.neodd.NeoDDR;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = NeoDDR.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CHROME_BUTTERFLY.get(), context -> new LegacyGeoRenderer<>(context,
                NeoDDR.id("geo/chromebutterfly.geo.json"), NeoDDR.id("animations/chromebutterfly.animation.json"),
                NeoDDR.id("textures/entities/butterfly_wing.png"), 0.5F));
        event.registerEntityRenderer(ModEntities.GHOST_JELLYFISH.get(), context -> new LegacyGeoRenderer<>(context,
                NeoDDR.id("geo/ghostjellyfish2.geo.json"), NeoDDR.id("animations/ghostjellyfish2.animation.json"),
                NeoDDR.id("textures/entities/ghost_jellyfish2.png"), 0.4F));
        event.registerEntityRenderer(ModEntities.REPLICATE.type().get(), ReplicateRenderer::new);
        for (var mob : ModEntities.mobs()) {
            if (mob.model() != null) {
                event.registerEntityRenderer(mob.type().get(), context -> new LegacyGeoRenderer<>(context,
                        NeoDDR.id("geo/" + mob.model() + ".geo.json"),
                        NeoDDR.id("animations/" + mob.model() + ".animation.json"),
                        NeoDDR.id("textures/entities/" + mob.texture() + ".png"), mob.shadowRadius()));
            }
        }
    }

    private ClientModEvents() {}
}