package com.local.neodd;

import com.local.neodd.entity.ChromeButterfly;
import com.local.neodd.entity.GhostJellyfish;
import com.local.neodd.entity.RegrowthMob;
import com.local.neodd.entity.RegrowthMob.Behavior;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, NeoDDR.MOD_ID);
    private static final List<MobSpec> MOBS = new ArrayList<>();
    public static final DeferredHolder<EntityType<?>, EntityType<ChromeButterfly>> CHROME_BUTTERFLY =
            ENTITIES.register("chrome_butterfly", id -> EntityType.Builder.of(ChromeButterfly::new, MobCategory.AMBIENT)
                    .sized(0.6F, 0.3F).fireImmune().build(id.toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<GhostJellyfish>> GHOST_JELLYFISH =
            ENTITIES.register("ghost_jellyfish", id -> EntityType.Builder.of(GhostJellyfish::new, MobCategory.AMBIENT)
                    .sized(0.7F, 0.4F).fireImmune().build(id.toString()));

    public static final MobSpec ABOMINATION = hostile("abomination", 1.5F, 1.5F, true, 300, .22, 25, 64, 1,
            "abomination", "abomination", "idle", "walk", 0x000000, 0x333333);
    public static final MobSpec ANNIHILATOR = hostile("annihilator", 1.2F, 2.4F, true, 100, .3, 15, 9, 1,
            "annihilatornew", "annihilator2", "idlecalm", "walkcalm", 0x003333, 0x006666);
    public static final MobSpec CORRUPTED_SKELETON = hostile("corrupted_skeleton", .6F, 1.8F, false, 10, .25, 5, 16, 0,
            "corruptedskeleton", "corrupted_skeleton2", "idle", "walk", 0xCCCCCC, 0x666666);
    public static final MobSpec CORRUPTED_SKELETON_DEAD = register("corrupted_skeleton_dead", MobCategory.MONSTER,
            Behavior.STATIONARY, .6F, 1.8F, false, 10, 0, 0, 16, 0, 0,
            "corruptedskeletondead", "corrupted_skeleton2", "idle", "idle", 0, 0);
    public static final MobSpec HUNTER = hostile("hunter", .8F, .6F, true, 20, .1, 3, 16, 0,
            "hunter", "hunter", "idle", "walk", 0x000000, 0x333333);
    public static final MobSpec INFECTION_SPIDER = hostile("infection_spider", .7F, .7F, false, 1, .3, 2, 32, 0,
            "infectionspider", "infectionspider", "idle", "walk", 0x001416, 0x00111D);
    public static final MobSpec OBSERVER = hostile("observer", 1.5F, 2F, true, 100, .25, 18, 64, 1,
            "observer", "observer", "idlelook", "walk", 0x000000, 0xCC0000);
    public static final MobSpec REPLICATE = register("replicate", MobCategory.MISC, Behavior.STATIONARY, .6F, 2F, false,
            20, 0, 4, 64, 0, 0, null, "replicate", "idle", "idle", 0x666666, 0x333333);
    public static final MobSpec SCULK_PARASITE = hostile("sculk_parasite", 1F, .5F, false, 20, .3, 5, 32, 0,
            "sculk_parasite_new", "sculkparasite_new", "idle", "walk", 0x001416, 0x00111D);
    public static final MobSpec SOUL_KEY_AWAKE = register("soul_key_awake", MobCategory.CREATURE, Behavior.PASSIVE, .6F, 1.5F,
            false, 10, .3, 3, 16, 0, 0, "soulkey", "soul_key_awake", "idle", "run", 0x0099FF, 0x0066CC);
    public static final MobSpec SPECTATOR = register("spectator", MobCategory.MONSTER, Behavior.FLYING_HOSTILE, .8F, .8F,
            true, 50, .4, 5, 64, 0, 0, "spectator", "spectator_new", "idle", "chase", 0x000000, 0x990000);
    public static final MobSpec SPREADER = register("spreader", MobCategory.MONSTER, Behavior.HOSTILE, 1.3F, 2.5F, true,
            150, .2, 15, 16, 1, 5, "spreader_new", "spreader", "idle", "walk", 0x005891, 0x00101C);
    public static final MobSpec STALKER = hostile("stalker", .9F, 2.8F, true, 500, .25, 25, 64, 1,
            "stalkerfixed", "stalker", "idle", "walk", 0x021312, 0x070C20);
    public static final MobSpec STALKER_STATUE = register("stalker_statue", MobCategory.MONSTER, Behavior.STATIONARY, 1F, 3.1F,
            true, 350, 0, 0, 16, 1, 0, "stalkerstatue", "stalker_stone", "idle", "idle", 0x333333, 0x666666);
    public static final MobSpec TENTACLE_LAMP = register("tentacle_lamp", MobCategory.MONSTER, Behavior.STATIONARY, .8F, 4F,
            true, 50, 0, 10, 16, 1, 0, "tentacle_lamp_new", "tentacle_lamp_new", "idle", "idle", 0x001B36, 0x00084A);
    public static final MobSpec VAULT_CHEST = register("vault_chest", MobCategory.CREATURE, Behavior.STATIONARY, 1.4F, 2F,
            true, 350, 0, 0, 16, 1, 0, "vaultchest", "diamondchestfixed2", "idle", "idle", 0x32CD66, 0x0099FF);

    public record MobSpec(DeferredHolder<EntityType<?>, EntityType<RegrowthMob>> type, String model, String texture,
                          float shadowRadius, int eggBase, int eggSpots, double health, double speed,
                          double attack, double followRange, double knockbackResistance, double attackKnockback) {}

    public static List<MobSpec> mobs() {
        return List.copyOf(MOBS);
    }

    private static MobSpec hostile(String id, float width, float height, boolean fireImmune, double health, double speed,
                                   double attack, double followRange, double resistance, String model, String texture,
                                   String idle, String moving, int eggBase, int eggSpots) {
        return register(id, MobCategory.MONSTER, Behavior.HOSTILE, width, height, fireImmune, health, speed, attack,
                followRange, resistance, 0, model, texture, idle, moving, eggBase, eggSpots);
    }

    private static MobSpec register(String id, MobCategory category, Behavior behavior, float width, float height,
                                    boolean fireImmune, double health, double speed, double attack, double followRange,
                                    double resistance, double attackKnockback, String model, String texture,
                                    String idle, String moving, int eggBase, int eggSpots) {
        DeferredHolder<EntityType<?>, EntityType<RegrowthMob>> type = ENTITIES.register(id, key -> {
            var builder = EntityType.Builder.<RegrowthMob>of(
                    (entityType, level) -> new RegrowthMob(entityType, level, behavior, idle, moving), category)
                    .sized(width, height);
            if (fireImmune) {
                builder.fireImmune();
            }
            return builder.build(key.toString());
        });
        MobSpec spec = new MobSpec(type, model, texture, width / 2F, eggBase, eggSpots, health, speed, attack,
                followRange, resistance, attackKnockback);
        MOBS.add(spec);
        return spec;
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CHROME_BUTTERFLY.get(), ChromeButterfly.createAttributes().build());
        event.put(GHOST_JELLYFISH.get(), GhostJellyfish.createAttributes().build());
        for (MobSpec mob : MOBS) {
            event.put(mob.type().get(), RegrowthMob.createAttributes(mob.health(), mob.speed(), mob.attack(), mob.followRange())
                    .add(Attributes.KNOCKBACK_RESISTANCE, mob.knockbackResistance())
                    .add(Attributes.ATTACK_KNOCKBACK, mob.attackKnockback()).build());
        }
    }

    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        for (MobSpec mob : List.of(CORRUPTED_SKELETON_DEAD, SPREADER, STALKER_STATUE, TENTACLE_LAMP)) {
            event.register(mob.type().get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    (type, level, reason, pos, random) -> level.getDifficulty() != Difficulty.PEACEFUL
                            && Monster.isDarkEnoughToSpawn(level, pos, random)
                            && Mob.checkMobSpawnRules(type, level, reason, pos, random),
                    RegisterSpawnPlacementsEvent.Operation.REPLACE);
        }
    }

    private ModEntities() {}
}