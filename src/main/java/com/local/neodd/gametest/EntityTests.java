package com.local.neodd.gametest;

import com.local.neodd.ModEntities;
import com.local.neodd.ModItems;
import com.local.neodd.NeoDDR;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(NeoDDR.MOD_ID)
@PrefixGameTestTemplate(false)
public final class EntityTests {
    @GameTest(template = "state_test")
    public static void everySpawnEggPlacesItsMob(GameTestHelper helper) {
        var relative = new BlockPos(1, 1, 1);
        helper.setBlock(relative, Blocks.STONE);
        var pos = helper.absolutePos(relative);
        var hit = new BlockHitResult(Vec3.atBottomCenterOf(pos.above()), Direction.UP, pos, false);
        int count = 0;
        for (var entry : ModItems.ITEMS.getEntries()) {
            String path = entry.getId().getPath();
            if (!path.endsWith("_spawn_egg")) {
                continue;
            }
            count++;
            helper.assertTrue(entry.get() instanceof SpawnEggItem, "Not a spawn egg: " + path);
            var egg = (SpawnEggItem) entry.get();
            var stack = new ItemStack(egg);
            var type = egg.getType(stack);
            helper.assertTrue(BuiltInRegistries.ENTITY_TYPE.getKey(type)
                    .equals(NeoDDR.id(path.substring(0, path.length() - "_spawn_egg".length()))), "Wrong entity: " + path);
            egg.useOn(new UseOnContext(helper.getLevel(), null, InteractionHand.MAIN_HAND, stack, hit));
            var spawned = helper.getLevel().getEntities(type, new AABB(pos).inflate(5), entity -> entity.isAlive());
            helper.assertTrue(spawned.size() == 1 && stack.isEmpty(), "Spawn egg did not place exactly one mob: " + path);
            spawned.getFirst().discard();
        }
        helper.assertTrue(count == 17, "Expected 17 spawn eggs");
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void musicDiscsResolveSongs(GameTestHelper helper) {
        for (var disc : java.util.List.of(ModItems.BETWEEN_GEMS, ModItems.CEREBRAWL, ModItems.DUNGEON)) {
            var stack = new ItemStack(disc.get());
            var playable = stack.get(DataComponents.JUKEBOX_PLAYABLE);
            helper.assertTrue(stack.getMaxStackSize() == 1, "Disc must be unstackable: " + disc.getId());
            helper.assertTrue(playable != null && playable.song().unwrap(helper.getLevel().registryAccess())
                    .filter(song -> song.unwrapKey().orElseThrow().location().equals(disc.getId())).isPresent(),
                    "Disc must resolve its jukebox song: " + disc.getId());
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void chromeButterflySpawns(GameTestHelper helper) {
        var type = ModEntities.CHROME_BUTTERFLY.get();
        var egg = ModItems.CHROME_BUTTERFLY_SPAWN_EGG.get();
        helper.assertTrue(egg.getType(new ItemStack(egg)) == type, "Spawn egg must resolve to Chrome Butterfly");
        var butterfly = helper.spawn(type, new BlockPos(1, 2, 1));
        helper.runAfterDelay(5, () -> {
            helper.assertTrue(butterfly.isAlive() && butterfly.isNoGravity(), "Butterfly must tick as a flying mob");
            helper.assertTrue(butterfly.getAttributeValue(Attributes.FLYING_SPEED) > 0, "Flying speed must be registered");
            helper.assertTrue(butterfly.getAnimatableInstanceCache().getManagerForId(butterfly.getId())
                    .getAnimationControllers().containsKey("movement"), "GeckoLib movement controller must be registered");
            butterfly.discard();
            helper.succeed();
        });
    }

    @GameTest(template = "state_test")
    public static void ghostJellyfishSpawns(GameTestHelper helper) {
        var type = ModEntities.GHOST_JELLYFISH.get();
        var egg = ModItems.GHOST_JELLYFISH_SPAWN_EGG.get();
        helper.assertTrue(egg.getType(new ItemStack(egg)) == type, "Spawn egg must resolve to Ghost Jellyfish");
        var jellyfish = helper.spawn(type, new BlockPos(1, 2, 1));
        helper.runAfterDelay(5, () -> {
            helper.assertTrue(jellyfish.isAlive(), "Ghost Jellyfish must survive spawning and ticking");
            helper.assertTrue(jellyfish.getAttributeValue(Attributes.ATTACK_DAMAGE) == 6, "Attack damage must be registered");
            helper.assertTrue(jellyfish.getAnimatableInstanceCache().getManagerForId(jellyfish.getId())
                    .getAnimationControllers().containsKey("movement"), "Movement animation controller must be registered");
            jellyfish.discard();
            helper.succeed();
        });
    }

    private EntityTests() {}
}