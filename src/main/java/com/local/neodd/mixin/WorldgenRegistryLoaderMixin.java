package com.local.neodd.mixin;

import com.local.neodd.NeoDDR;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RegistryDataLoader.class)
abstract class WorldgenRegistryLoaderMixin {
    @Inject(method = "load(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/core/RegistryAccess;Ljava/util/List;)Lnet/minecraft/core/RegistryAccess$Frozen;",
            at = @At("RETURN"))
    private static void neoddr$addCaveBiomes(ResourceManager resources, RegistryAccess context,
                                            List<RegistryDataLoader.RegistryData<?>> definitions,
                                            CallbackInfoReturnable<RegistryAccess.Frozen> callback) {
        var loaded = callback.getReturnValue();
        var presets = loaded.registry(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST);
        var biomes = loaded.registry(Registries.BIOME);
        if (presets.isEmpty() || biomes.isEmpty()) {
            return;
        }
        presets.get().getHolder(MultiNoiseBiomeSourceParameterLists.OVERWORLD).ifPresent(holder -> {
            var preset = holder.value();
            var entries = new ArrayList<>(preset.parameters().values());
            neoddr$add(entries, biomes.get(), "rotten_caverns", new Climate.ParameterPoint(
                    Parameter.span(0.8F, 1F), Parameter.span(-1F, -0.5F), Parameter.span(0.3F, 1F),
                    Parameter.span(0.5F, 1F), Parameter.span(0.2F, 0.9F), Parameter.span(0F, 0.7F), 0L));
            neoddr$add(entries, biomes.get(), "deep_light", new Climate.ParameterPoint(
                    Parameter.span(0.5F, 1F), Parameter.span(0F, 1F), Parameter.span(-1F, -0.5F),
                    Parameter.span(-1F, 0F), Parameter.span(0.2F, 0.9F), Parameter.span(-0.3F, 0.5F), 0L));
            if (entries.size() != preset.parameters().values().size()) {
                ((OverworldBiomeParametersMixin) (Object) preset).neoddr$setParameters(new Climate.ParameterList<>(entries));
            }
        });
    }

    @Unique
    private static void neoddr$add(List<Pair<Climate.ParameterPoint, Holder<Biome>>> entries, Registry<Biome> biomes,
                                   String id, Climate.ParameterPoint point) {
        biomes.getHolder(NeoDDR.id(id)).ifPresent(biome -> entries.add(Pair.of(point, biome)));
    }
}