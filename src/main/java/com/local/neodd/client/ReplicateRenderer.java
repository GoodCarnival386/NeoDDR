package com.local.neodd.client;

import com.local.neodd.NeoDDR;
import com.local.neodd.entity.RegrowthMob;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.ResourceLocation;

final class ReplicateRenderer extends MobRenderer<RegrowthMob, PlayerModel<RegrowthMob>> {
    private static final ResourceLocation TEXTURE = NeoDDR.id("textures/entities/replicate.png");

    ReplicateRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(RegrowthMob entity) {
        return Minecraft.getInstance().getResourceManager().getResource(TEXTURE).isPresent()
                ? TEXTURE : DefaultPlayerSkin.getDefaultTexture();
    }
}