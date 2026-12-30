package dev.bwt.coffeetycoon;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BwtCoffeeTycoon implements ModInitializer {
    public static final String MOD_ID = "bwtcoffee";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("BWT COFFEE TYCOON is starting. Welcome to Coffee City!");
    }
}
