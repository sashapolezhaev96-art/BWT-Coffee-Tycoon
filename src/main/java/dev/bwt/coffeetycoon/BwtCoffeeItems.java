package dev.bwt.coffeetycoon;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public final class BwtCoffeeItems {
    public static final Item COFFEE_BEANS = register("coffee_beans", Item::new, new Item.Settings());
    public static final Item ROASTED_BEANS = register("roasted_beans", Item::new, new Item.Settings());
    public static final Item PAPER_CUP = register("paper_cup", Item::new, new Item.Settings());
    public static final Item BWT_ESPRESSO = register("bwt_espresso", Item::new, new Item.Settings().maxCount(16));
    public static final Item BWT_LATTE = register("bwt_latte", Item::new, new Item.Settings().maxCount(16));
    public static final Item BWT_MOCHA = register("bwt_mocha", Item::new, new Item.Settings().maxCount(16));

    private BwtCoffeeItems() {}

    private static <T extends Item> T register(String name, Function<Item.Settings, T> factory, Item.Settings settings) {
        Identifier id = Identifier.of(BwtCoffeeTycoon.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(COFFEE_BEANS);
            entries.add(ROASTED_BEANS);
            entries.add(PAPER_CUP);
            entries.add(BWT_ESPRESSO);
            entries.add(BWT_LATTE);
            entries.add(BWT_MOCHA);
        });
    }
}
