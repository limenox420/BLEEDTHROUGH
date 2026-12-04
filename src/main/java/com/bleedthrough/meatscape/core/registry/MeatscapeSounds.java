package com.bleedthrough.meatscape.core.registry;

import com.bleedthrough.meatscape.Meatscape;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Synthetic bio-sound palette; files live under sounds/ and are keyed 1:1 with sounds.json. */
public final class MeatscapeSounds {
    private static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Meatscape.MOD_ID);

    public static final RegistryObject<SoundEvent> HEARTBEAT = sound("block.heartbeat");
    public static final RegistryObject<SoundEvent> MEMBRANE_FEED = sound("block.membrane_feed");
    public static final RegistryObject<SoundEvent> FLESH_BREAK = sound("block.flesh_break");
    public static final RegistryObject<SoundEvent> FLESH_STEP = sound("block.flesh_step");
    public static final RegistryObject<SoundEvent> FLESH_PLACE = sound("block.flesh_place");
    public static final RegistryObject<SoundEvent> GRAZER_AMBIENT = sound("entity.grazer.ambient");
    public static final RegistryObject<SoundEvent> GRAZER_HURT = sound("entity.grazer.hurt");
    public static final RegistryObject<SoundEvent> GRAZER_DEATH = sound("entity.grazer.death");
    public static final RegistryObject<SoundEvent> IMMUNE_AMBIENT = sound("entity.immune.ambient");
    public static final RegistryObject<SoundEvent> IMMUNE_HURT = sound("entity.immune.hurt");
    public static final RegistryObject<SoundEvent> IMMUNE_DEATH = sound("entity.immune.death");
    public static final RegistryObject<SoundEvent> POLAR_SILENCE = sound("ambient.polar_silence");

    private static RegistryObject<SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Meatscape.MOD_ID, name)));
    }

    private MeatscapeSounds() { }

    public static void register(IEventBus bus) {
        SOUNDS.register(bus);
    }
}
