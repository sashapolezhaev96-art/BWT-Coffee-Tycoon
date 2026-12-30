package dev.bwt.coffeetycoon;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldSavePath;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class BwtCoffeeSaveManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "bwtcoffee-save.json";
    private static BwtCoffeeSaveData current = new BwtCoffeeSaveData();
    private static int ticksSinceSave;

    private BwtCoffeeSaveManager() {}

    public static BwtCoffeeSaveData get() {
        return current;
    }

    public static void load(MinecraftServer server) {
        Path file = getFile(server);
        ticksSinceSave = 0;

        if (!Files.exists(file)) {
            current = new BwtCoffeeSaveData();
            BwtCoffeeTycoon.LOGGER.info("No BWT Coffee save found. Created a new business.");
            save(server);
            return;
        }

        try {
            String json = Files.readString(file, StandardCharsets.UTF_8);
            BwtCoffeeSaveData loaded = GSON.fromJson(json, BwtCoffeeSaveData.class);
            current = loaded != null ? loaded : new BwtCoffeeSaveData();

            if (current.inventory == null) current.inventory = new java.util.HashMap<>();
            if (current.unlockedUpgrades == null) current.unlockedUpgrades = new java.util.HashSet<>();

            BwtCoffeeTycoon.LOGGER.info(
                "Loaded BWT Coffee progress: {} coins, cafe level {}.",
                current.money, current.cafeLevel
            );
        } catch (Exception exception) {
            current = new BwtCoffeeSaveData();
            BwtCoffeeTycoon.LOGGER.error(
                "Could not read BWT Coffee save at {}. Starting with fresh progress; the original file was left untouched.",
                file, exception
            );
        }
    }

    public static void save(MinecraftServer server) {
        Path file = getFile(server);
        Path temporary = file.resolveSibling(FILE_NAME + ".tmp");

        try {
            Files.createDirectories(file.getParent());
            Files.writeString(temporary, GSON.toJson(current), StandardCharsets.UTF_8);

            try {
                Files.move(temporary, file,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicMoveNotSupported) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
            ticksSinceSave = 0;
        } catch (IOException exception) {
            BwtCoffeeTycoon.LOGGER.error("Failed to save BWT Coffee progress to {}.", file, exception);
        }
    }

    public static void tick(MinecraftServer server) {
        ticksSinceSave++;
        if (ticksSinceSave >= 600) save(server);
    }

    private static Path getFile(MinecraftServer server) {
        return server.getSavePath(WorldSavePath.ROOT).resolve(FILE_NAME);
    }
}
