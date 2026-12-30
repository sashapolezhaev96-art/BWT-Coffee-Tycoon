package dev.bwt.coffeetycoon;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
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
    public static final Item GROUND_COFFEE = register("ground_coffee", Item::new, new Item.Settings());
    public static final Item PAPER_CUP = register("paper_cup", Item::new, new Item.Settings());
    public static final Item BWT_ESPRESSO = register("bwt_espresso", Item::new, new Item.Settings().maxCount(16));
    public static final Item BWT_LATTE = register("bwt_latte", Item::new, new Item.Settings().maxCount(16));
    public static final Item BWT_MOCHA = register("bwt_mocha", Item::new, new Item.Settings().maxCount(16));
    public static final Block ESPRESSO_MACHINE = registerBlock("espresso_machine");
    public static final Block COFFEE_GRINDER = Registry.register(Registries.BLOCK, RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(BwtCoffeeTycoon.MOD_ID, "coffee_grinder")), new CoffeeGrinderBlock(Block.Settings.create().strength(2.0f).registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(BwtCoffeeTycoon.MOD_ID, "coffee_grinder")))));
    public static final Item COFFEE_GRINDER_ITEM = Registry.register(Registries.ITEM, RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BwtCoffeeTycoon.MOD_ID, "coffee_grinder")), new BlockItem(COFFEE_GRINDER, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BwtCoffeeTycoon.MOD_ID, "coffee_grinder")))));

    private BwtCoffeeItems() {}

    private static <T extends Item> T register(String name, Function<Item.Settings, T> factory, Item.Settings settings) {
        Identifier id = Identifier.of(BwtCoffeeTycoon.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
    }

    private static Block registerBlock(String name) {
        Identifier id = Identifier.of(BwtCoffeeTycoon.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = Registry.register(Registries.BLOCK, blockKey,
                new EspressoMachineBlock(Block.Settings.create().strength(2.5f).registryKey(blockKey)));
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);
        Registry.register(Registries.ITEM, itemKey,
                new BlockItem(block, new Item.Settings().registryKey(itemKey)));
        return block;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(COFFEE_BEANS);
            entries.add(ROASTED_BEANS);
            entries.add(GROUND_COFFEE);
            entries.add(PAPER_CUP);
            entries.add(BWT_ESPRESSO);
            entries.add(BWT_LATTE);
            entries.add(BWT_MOCHA);
            entries.add(ESPRESSO_MACHINE);
            entries.add(COFFEE_GRINDER_ITEM);
        });
    }
}
