package com.local.neodd.gametest;

import com.local.neodd.EquipmentAbility;
import com.local.neodd.ModBlocks;
import com.local.neodd.ModEntities;
import com.local.neodd.ModItems;
import com.local.neodd.NeoDDR;
import com.local.neodd.RegrowthInteractions;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(NeoDDR.MOD_ID)
@PrefixGameTestTemplate(false)
public final class GameplayTests {
    @GameTest(template = "state_test")
    public static void collarRequiresEquipmentAndHasCooldown(GameTestHelper helper) {
        var player = helper.makeMockServerPlayerInLevel();
        helper.assertTrue(!EquipmentAbility.activate(player, false), "Activated without equipment");
        player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModItems.VOID_COLLAR_CHESTPLATE.get()));
        helper.assertTrue(EquipmentAbility.activate(player, false), "Collar did not activate");
        helper.assertTrue(player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.VOID_COLLAR_CHARGE_CHESTPLATE.get()),
                "Collar did not enter its charged state");
        helper.assertTrue(player.hasEffect(MobEffects.INVISIBILITY), "Missing invisibility");
        helper.assertTrue(!EquipmentAbility.activate(player, false), "Cooldown allowed immediate reuse");
        player.discard();
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void fakeSensorSpawnsOneParasite(GameTestHelper helper) {
        var player = helper.makeMockServerPlayerInLevel();
        var relative = new BlockPos(1, 2, 1);
        var pos = helper.absolutePos(relative);
        helper.setBlock(relative, ModBlocks.FAKE_SCULK_SENSOR.get());
        helper.assertTrue(RegrowthInteractions.wakeTrap(player, pos), "Sensor did not trigger");
        helper.assertTrue(!RegrowthInteractions.wakeTrap(player, pos), "Sensor triggered twice");
        helper.assertTrue(helper.getLevel().getEntities(ModEntities.SCULK_PARASITE.type().get(), new AABB(pos).inflate(2), e -> true).size() == 1,
                "Expected one parasite");
        player.discard();
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void ancientMaskSummonsTemporaryReplicas(GameTestHelper helper) {
        var player = helper.makeMockServerPlayerInLevel();
        var level = helper.getLevel();
        var pos = helper.absolutePos(new BlockPos(2, 3, 2));
        player.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        var mask = new ItemStack(ModItems.ANCIENT_ILLUSIONER_MASK_HELMET.get());
        helper.assertTrue(mask.getItem() instanceof ArmorItem armor && armor.getDefense() == 1,
                "Incorrect mask armor attributes");
        player.setItemSlot(EquipmentSlot.HEAD, mask);
        helper.assertTrue(EquipmentAbility.activate(player, true), "Mask did not activate");
        helper.assertTrue(!EquipmentAbility.activate(player, true), "Mask ignored cooldown");
        var replicas = level.getEntities(ModEntities.REPLICATE.type().get(), new AABB(pos).inflate(4), e -> true);
        helper.assertTrue(!replicas.isEmpty(), "No replica was summoned");
        for (var replica : replicas) {
            replica.hurt(level.damageSources().generic(), 1F);
            helper.assertTrue(replica.isRemoved(), "Replica did not disappear when hit");
        }
        player.discard();
        helper.succeed();
    }

    @GameTest(template = "state_test")
    public static void trappedTileAdvancesToFallingState(GameTestHelper helper) {
        var relative = new BlockPos(1, 2, 1);
        var pos = helper.absolutePos(relative);
        var level = helper.getLevel();
        helper.setBlock(relative.below(), Blocks.STONE);
        helper.setBlock(relative, ModBlocks.TRAPPED_STONE_TILES.get());
        var entity = EntityType.PIG.create(level);
        var state = level.getBlockState(pos);
        state.getBlock().stepOn(level, pos, state, entity);
        helper.assertBlockPresent(ModBlocks.TRAPPED_STONE_TILES_PRE_FALL.get(), relative);
        helper.runAfterDelay(5, () -> {
            helper.assertBlockPresent(ModBlocks.TRAPPED_STONE_TILES_FALL.get(), relative);
            helper.succeed();
        });
    }
}