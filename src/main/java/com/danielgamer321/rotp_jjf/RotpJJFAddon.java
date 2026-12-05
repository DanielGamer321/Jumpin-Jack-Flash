package com.danielgamer321.rotp_jjf;

import com.danielgamer321.rotp_jjf.init.InitStandEffects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.danielgamer321.rotp_jjf.init.InitEntities;
import com.danielgamer321.rotp_jjf.init.InitSounds;
import com.danielgamer321.rotp_jjf.init.InitStands;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(RotpJJFAddon.MOD_ID)
public class RotpJJFAddon {
    // The value here should match an entry in the META-INF/mods.toml file
    public static final String MOD_ID = "rotp_jjf";
    private static final Logger LOGGER = LogManager.getLogger();

    public RotpJJFAddon() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        InitEntities.ENTITIES.register(modEventBus);
        InitSounds.SOUNDS.register(modEventBus);
        InitStands.ACTIONS.register(modEventBus);
        InitStands.STANDS.register(modEventBus);
        InitStandEffects.STAND_EFFECTS.register(modEventBus);
    }

    public static Logger getLogger() {
        return LOGGER;
    }
}
