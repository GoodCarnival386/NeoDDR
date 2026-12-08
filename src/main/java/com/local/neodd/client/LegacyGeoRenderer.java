package com.local.neodd.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public final class LegacyGeoRenderer<T extends Entity & GeoEntity> extends GeoEntityRenderer<T> {
    private final Model<T> resources;

    public LegacyGeoRenderer(EntityRendererProvider.Context context, ResourceLocation model,
                             ResourceLocation animation, ResourceLocation texture, float shadowRadius) {
        this(context, new Model<>(model, animation, texture), shadowRadius);
    }

    private LegacyGeoRenderer(EntityRendererProvider.Context context, Model<T> resources, float shadowRadius) {
        super(context, resources);
        this.resources = resources;
        this.shadowRadius = shadowRadius;
    }

    @Override
    public void render(T entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffers, int packedLight) {
        // The source-only build omits the local GeckoLib assets.
        if (GeckoLibCache.getBakedModels().containsKey(resources.model)
                && GeckoLibCache.getBakedAnimations().containsKey(resources.animation)) {
            super.render(entity, entityYaw, partialTick, poseStack, buffers, packedLight);
        }
    }

    private static final class Model<T extends Entity & GeoEntity> extends GeoModel<T> {
        private final ResourceLocation model;
        private final ResourceLocation animation;
        private final ResourceLocation texture;

        private Model(ResourceLocation model, ResourceLocation animation, ResourceLocation texture) {
            this.model = model;
            this.animation = animation;
            this.texture = texture;
        }

        @Override
        public ResourceLocation getModelResource(T entity) {
            return model;
        }

        @Override
        public ResourceLocation getAnimationResource(T entity) {
            return animation;
        }

        @Override
        public ResourceLocation getTextureResource(T entity) {
            return texture;
        }

        @Override
        public RenderType getRenderType(T entity, ResourceLocation texture) {
            return RenderType.entityTranslucent(texture);
        }
    }
}