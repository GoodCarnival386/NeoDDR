package com.local.neodd;

import com.local.neodd.block.TimeCapsuleInventory;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, NeoDDR.MOD_ID);
    public static final Supplier<BlockEntityType<TimeCapsuleInventory>> TIME_CAPSULE_OPEN = TYPES.register("time_capsule_open",
            () -> BlockEntityType.Builder.of(TimeCapsuleInventory::new, ModBlocks.TIME_CAPSULE_OPEN.get()).build(null));

    private ModBlockEntities() {}
}