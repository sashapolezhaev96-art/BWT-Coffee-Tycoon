package dev.bwt.coffeetycoon;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BwtCoffeeTycoon implements ModInitializer {
    public static final String MOD_ID = "bwtcoffee";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(BwtCoffeeSaveManager::load);
        ServerLifecycleEvents.SERVER_STOPPING.register(BwtCoffeeSaveManager::save);
        ServerTickEvents.END_SERVER_TICK.register(BwtCoffeeSaveManager::tick);
        BwtCoffeeItems.initialize();

        LOGGER.info("BWT COFFEE TYCOON is starting. Welcome to Coffee City!");
    }
}
