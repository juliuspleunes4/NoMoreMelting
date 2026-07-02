package com.julius.nomoremelting;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(NoMoreMelting.MOD_ID)
public class NoMoreMelting {

    public static final String MOD_ID = "nomoremelting";
    public static final Logger LOGGER = LogManager.getLogger();

    public NoMoreMelting(IEventBus modEventBus) {
        LOGGER.info("NoMoreMelting loaded: SnowGolems no longer melt in hot biomes.");
    }
}
