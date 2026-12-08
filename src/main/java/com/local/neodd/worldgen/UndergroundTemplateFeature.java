package com.local.neodd.worldgen;

import com.local.neodd.NeoDDR;
import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class UndergroundTemplateFeature extends Feature<NoneFeatureConfiguration> {
    private static final TagKey<Block> SUBSTRATE = TagKey.create(Registries.BLOCK, NeoDDR.id("underground_template_substrates"));
    private final ResourceLocation templateId;
    private final int chancePerMillion;
    private final int minAttempts;
    private final int maxAttempts;
    private final BlockIgnoreProcessor processor;
    private final BiPredicate<WorldGenLevel, BlockPos> site;

    public UndergroundTemplateFeature(String template, int chancePerMillion, BlockIgnoreProcessor processor) {
        this(template, chancePerMillion, 1, 1, processor,
                (level, pos) -> pos.getY() < -15 && level.getBlockState(pos).is(SUBSTRATE));
    }

    public UndergroundTemplateFeature(String template, int chancePerMillion, int minAttempts, int maxAttempts,
                                      BlockIgnoreProcessor processor, BiPredicate<WorldGenLevel, BlockPos> site) {
        super(NoneFeatureConfiguration.CODEC);
        this.templateId = NeoDDR.id(template);
        this.chancePerMillion = chancePerMillion;
        this.minAttempts = minAttempts;
        this.maxAttempts = maxAttempts;
        this.processor = processor;
        this.site = site;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var level = context.level();
        var random = context.random();
        if (!level.getLevel().dimension().equals(Level.OVERWORLD) || random.nextInt(1_000_000) >= chancePerMillion) {
            return false;
        }

        var template = level.getLevel().getStructureManager().get(templateId);
        if (template.isEmpty()) {
            return false;
        }
        int minY = level.getMinBuildHeight() + 8;
        var heightmap = level instanceof WorldGenRegion ? Heightmap.Types.OCEAN_FLOOR_WG : Heightmap.Types.OCEAN_FLOOR;
        int attempts = Mth.nextInt(random, minAttempts, maxAttempts);
        boolean placed = false;
        for (int attempt = 0; attempt < attempts; attempt++) {
            int x = context.origin().getX() + random.nextInt(16);
            int z = context.origin().getZ() + random.nextInt(16);
            int surface = level.getHeight(heightmap, x, z);
            int y = Mth.nextInt(random, minY, Math.max(minY + 1, surface));
            var origin = new BlockPos(x, y, z);
            if (site.test(level, origin) && placeTemplate(level, origin, random, template.get())) {
                placed = true;
            }
        }
        return placed;
    }

    private boolean placeTemplate(WorldGenLevel level, BlockPos origin, RandomSource random, StructureTemplate template) {
        var settings = new StructurePlaceSettings().setMirror(random.nextBoolean() ? Mirror.NONE : Mirror.LEFT_RIGHT)
                .setRotation(Rotation.getRandom(random)).setRandom(random).addProcessor(processor);
        var bounds = template.getBoundingBox(settings, origin);
        if (level.isOutsideBuildHeight(bounds.minY()) || level.isOutsideBuildHeight(bounds.maxY())) {
            return false;
        }
        if (level instanceof WorldGenRegion region) {
            // FEATURES in 1.21.1 grants a one-chunk write radius. Preflight silently before ensureCanWrite logs.
            ChunkPos center = region.getCenter();
            if ((bounds.minX() >> 4) < center.x - 1 || (bounds.maxX() >> 4) > center.x + 1
                    || (bounds.minZ() >> 4) < center.z - 1 || (bounds.maxZ() >> 4) > center.z + 1) {
                return false;
            }
        }
        // Check every spanned chunk before writing any part of the template.
        for (int chunkX = bounds.minX() >> 4; chunkX <= bounds.maxX() >> 4; chunkX++) {
            for (int chunkZ = bounds.minZ() >> 4; chunkZ <= bounds.maxZ() >> 4; chunkZ++) {
                var chunk = new ChunkPos(chunkX, chunkZ);
                if (!level.ensureCanWrite(new BlockPos(chunk.getMinBlockX(), bounds.minY(), chunk.getMinBlockZ()))
                        || !level.ensureCanWrite(new BlockPos(chunk.getMinBlockX(), bounds.maxY(), chunk.getMinBlockZ()))) {
                    return false;
                }
            }
        }
        return template.placeInWorld(level, origin, origin, settings, random, Block.UPDATE_CLIENTS);
    }
}