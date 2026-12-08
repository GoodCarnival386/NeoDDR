package com.local.neodd;

import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

final class RegrowthArmor {
    static final DeferredRegister<ArmorMaterial> MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, NeoDDR.MOD_ID);

    enum Set {
        ANCIENT("ancient", "ancient_armor_", 47, 4, 7, 9, 4, 9, 3F, 0.2F),
        PHANTOM("phantom", "phantom_armor_", 33, 3, 6, 8, 3, 0, 2F, 0F),
        PHANTOM_HIDDEN("phantom_hidden", null, 33, 3, 6, 8, 3, 0, 2F, 0F),
        MASK("mask", "ancient_illusioner_mask_armor_", 0, 0, 0, 0, 1, 0, 0F, 0F),
        COLLAR("collar", null, 4, 0, 0, 0, 0, 0, 0F, 0F),
        GLASSES("glasses", "awarenessglasses_", 11, 0, 0, 0, 1, 25, 0.5F, 0F),
        WARDEN("warden", "warden_helmet_", 5, 0, 0, 0, 7, 0, 2F, 0.3F),
        DEAD_WARDEN("dead_warden", "dead_warden_helmet_", 5, 0, 0, 0, 0, 0, 0F, 0F);

        private final DeferredHolder<ArmorMaterial, ArmorMaterial> material;
        private final int durability;

        Set(String id, String texture, int durability, int feet, int legs, int chest, int head,
            int enchantability, float toughness, float resistance) {
            this.durability = durability;
            material = MATERIALS.register(id, () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.BOOTS, feet, ArmorItem.Type.LEGGINGS, legs,
                    ArmorItem.Type.CHESTPLATE, chest, ArmorItem.Type.HELMET, head),
                    enchantability, SoundEvents.ARMOR_EQUIP_GENERIC, () -> Ingredient.EMPTY,
                    texture == null ? List.of() : List.of(new ArmorMaterial.Layer(NeoDDR.id(texture))), toughness, resistance));
        }

        Item create(EquipmentSlot slot) {
            ArmorItem.Type type = switch (slot) {
                case HEAD -> ArmorItem.Type.HELMET;
                case CHEST -> ArmorItem.Type.CHESTPLATE;
                case LEGS -> ArmorItem.Type.LEGGINGS;
                case FEET -> ArmorItem.Type.BOOTS;
                default -> throw new IllegalArgumentException("Invalid armor slot: " + slot);
            };
            var properties = new Item.Properties().stacksTo(1);
            if (durability > 0) properties.durability(type.getDurability(durability));
            return new ArmorItem(material, type, properties);
        }
    }

    static void register(net.neoforged.bus.api.IEventBus bus) {
        Set.values();
        MATERIALS.register(bus);
    }

    private RegrowthArmor() {}
}