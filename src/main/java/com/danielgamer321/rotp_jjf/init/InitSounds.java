package com.danielgamer321.rotp_jjf.init;

import java.util.function.Supplier;

import com.danielgamer321.rotp_jjf.RotpJJFAddon;
import com.github.standobyte.jojo.init.ModSounds;
import com.github.standobyte.jojo.util.mc.OstSoundList;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class InitSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, RotpJJFAddon.MOD_ID);
    
    public static final RegistryObject<SoundEvent> LANG_RANGLER_JJF = SOUNDS.register("lang_rangler_jjf", 
            () -> new SoundEvent(new ResourceLocation(RotpJJFAddon.MOD_ID, "lang_rangler_jjf")));
    
    static final OstSoundList JJF_OST = new OstSoundList(new ResourceLocation(RotpJJFAddon.MOD_ID, "jjf_ost"), SOUNDS);

}
