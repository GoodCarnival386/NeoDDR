package com.local.neodd.gametest;

import com.local.neodd.NeoDDR;
import com.local.neodd.RegrowthProgress;
import com.local.neodd.CastleInput;
import com.local.neodd.ModItems;
import java.util.List;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(NeoDDR.MOD_ID)
@PrefixGameTestTemplate(false)
public final class ProgressTests {
    @GameTest(template = "state_test")
    public static void advancementTreeLoads(GameTestHelper helper) {
        var manager = helper.getLevel().getServer().getAdvancements();
        for (String name : List.of("the_forgotten_story", "bad_place", "bad_decision", "cracked_code", "ethereum_gem",
                "glowing_crystals", "gotcha", "heart_sculk", "highway_inmortality", "key_past", "life_fruit_full",
                "loot_chest", "neon_lamps", "not_the_best_idea", "stalker_fate", "unbreaking_one_million", "vault_chest_adv")) {
            var advancement = manager.get(NeoDDR.id(name));
            helper.assertTrue(advancement != null && advancement.value().display().isPresent(), "Missing DDR advancement " + name);
        }
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void vaultLootUnlocksGemAdvancement(GameTestHelper helper) {
        var level = helper.getLevel();
        var player = helper.makeMockServerPlayerInLevel();
        var table = level.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE,
                NeoDDR.id("entities/vault_chest")));
        var drops = table.getRandomItems(new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, player)
                .withParameter(LootContextParams.ORIGIN, player.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().generic())
                .create(LootContextParamSets.ENTITY));
        var gems = drops.stream().filter(stack -> stack.is(ModItems.ETHERIUM_GEM.get())).findFirst().orElse(ItemStack.EMPTY);
        helper.assertTrue(gems.getCount() == 4, "Vault loot table must contain four Etherium Gems");
        player.setItemInHand(InteractionHand.MAIN_HAND, gems);
        CriteriaTriggers.INVENTORY_CHANGED.trigger(player, player.getInventory(), gems);
        var milestone = level.getServer().getAdvancements().get(NeoDDR.id("ethereum_gem"));
        helper.assertTrue(player.getAdvancements().getOrStartProgress(milestone).isDone(), "Gem did not trigger the advancement");
        player.discard();
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void lifeFruitBonusHasACap(GameTestHelper helper) {
        var player = helper.makeMockServerPlayerInLevel();
        double initialHealth = player.getAttributeValue(Attributes.MAX_HEALTH);
        for (int i = 0; i < 5; i++) {
            helper.assertTrue(RegrowthProgress.consumeLifeFruit(player), "Rejected fruit before the cap");
        }
        helper.assertTrue(!RegrowthProgress.consumeLifeFruit(player), "Accepted a sixth fruit");
        helper.assertTrue(player.getAttributeValue(Attributes.MAX_HEALTH) == initialHealth + 20, "Wrong bonus health");
        var milestone = helper.getLevel().getServer().getAdvancements().get(NeoDDR.id("life_fruit_full"));
        helper.assertTrue(player.getAdvancements().getOrStartProgress(milestone).isDone(), "Missing Life Fruit advancement");
        player.discard();
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void castleSequenceRequiresHeldDisc(GameTestHelper helper) {
        var player = helper.makeMockServerPlayerInLevel();
        var milestone = helper.getLevel().getServer().getAdvancements().get(NeoDDR.id("cracked_code"));
        int[] keys = {0, 0, 1, 1, 2, 3, 2, 3, 4, 5, 6};
        for (int i = 0; i < keys.length * 2; i++) {
            int index = i;
            helper.runAfterDelay(i + 1, () -> {
                if (index == keys.length) {
                    helper.assertTrue(!player.getAdvancements().getOrStartProgress(milestone).isDone(), "Accepted input without the disc");
                    player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.CASTLE.get()));
                }
                CastleInput.handle(player, keys[index % keys.length]);
                if (index == keys.length * 2 - 1) {
                    helper.assertTrue(player.getAdvancements().getOrStartProgress(milestone).isDone(), "Valid sequence did not unlock Castle");
                    player.discard();
                    helper.succeed();
                }
            });
        }
    }
}