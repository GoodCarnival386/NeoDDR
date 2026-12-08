package com.local.neodd;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.SOUND_EVENT, NeoDDR.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> STALKERHURT = register("stalkerhurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> STALKERSTEP = register("stalkerstep");
    public static final DeferredHolder<SoundEvent, SoundEvent> STALKERAMBIENT = register("stalkerambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> DUNGEON = register("dungeon");
    public static final DeferredHolder<SoundEvent, SoundEvent> JUMPSCARE = register("jumpscare");
    public static final DeferredHolder<SoundEvent, SoundEvent> WEAKENEDBEDROCKAMBIENT = register("weakenedbedrockambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> PULSEFLOWERJUMP = register("pulseflowerjump");
    public static final DeferredHolder<SoundEvent, SoundEvent> PULSEFLOWERAMBIENT = register("pulseflowerambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> CASTLE = register("castle");
    public static final DeferredHolder<SoundEvent, SoundEvent> CAVECHIMES = register("cavechimes");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROTTENCAVERNSMOOD = register("rottencavernsmood");
    public static final DeferredHolder<SoundEvent, SoundEvent> STALKERDEATH = register("stalkerdeath");
    public static final DeferredHolder<SoundEvent, SoundEvent> OBSERVERAMBIENT = register("observerambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEBILITATORTRIGGER = register("debilitatortrigger");
    public static final DeferredHolder<SoundEvent, SoundEvent> ABOMINATIONAMBIENT = register("abominationambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> OMNITRIDENTUSE = register("omnitridentuse");
    public static final DeferredHolder<SoundEvent, SoundEvent> HUNTERWALK = register("hunterwalk");
    public static final DeferredHolder<SoundEvent, SoundEvent> HUNTERSCREECH = register("hunterscreech");
    public static final DeferredHolder<SoundEvent, SoundEvent> RANDOMTRACK01 = register("randomtrack01");
    public static final DeferredHolder<SoundEvent, SoundEvent> BETWEENGEMS = register("betweengems");
    public static final DeferredHolder<SoundEvent, SoundEvent> BOOMBOXMUSIC = register("boomboxmusic");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(NeoDDR.MOD_ID, name);
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    private ModSounds() {}
}