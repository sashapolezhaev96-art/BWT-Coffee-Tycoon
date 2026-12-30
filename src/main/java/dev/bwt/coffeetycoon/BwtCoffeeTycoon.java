package dev.bwt.coffeetycoon;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BwtCoffeeTycoon implements ModInitializer {
    public static final String MOD_ID = "bwtcoffee";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    private static void handleMachineAction(ServerPlayerEntity player, net.minecraft.util.math.BlockPos pos, int action) {
        if (player.squaredDistanceTo(net.minecraft.util.math.Vec3d.ofCenter(pos)) > 36.0 || !player.getEntityWorld().getBlockState(pos).isOf(BwtCoffeeItems.ESPRESSO_MACHINE)) return;
        if (action < 0 || action > 10) return;
        if (!has(player, BwtCoffeeItems.GROUND_COFFEE) || !has(player, BwtCoffeeItems.PAPER_CUP)) {
            player.sendMessage(Text.literal("§6BWT COFFEE §7| Нужны молотый кофе и стаканчик."), true);
            return;
        }
        remove(player, BwtCoffeeItems.GROUND_COFFEE);
        remove(player, BwtCoffeeItems.PAPER_CUP);
        net.minecraft.item.Item result = switch (action) {
            case 5, 6, 7 -> BwtCoffeeItems.BWT_LATTE;
            case 8 -> BwtCoffeeItems.BWT_MOCHA;
            default -> BwtCoffeeItems.BWT_ESPRESSO;
        };
        ItemStack drink = new ItemStack(result);
        if (!player.getInventory().insertStack(drink)) player.dropItem(drink, false);
        player.sendMessage(Text.literal("§6BWT COFFEE §7| Напиток готов! Забирай ☕"), true);
    }

    private static boolean has(ServerPlayerEntity player, net.minecraft.item.Item item) {
        for (int i = 0; i < player.getInventory().size(); i++)
            if (player.getInventory().getStack(i).isOf(item)) return true;
        return false;
    }

    private static void remove(ServerPlayerEntity player, net.minecraft.item.Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) { stack.decrement(1); return; }
        }
    }

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(BwtCoffeeSaveManager::load);
        ServerLifecycleEvents.SERVER_STOPPING.register(BwtCoffeeSaveManager::save);
        ServerTickEvents.END_SERVER_TICK.register(BwtCoffeeSaveManager::tick);
        BwtCoffeeItems.initialize();
        PayloadTypeRegistry.playS2C().register(MachinePayloads.OpenMachineS2C.ID, MachinePayloads.OpenMachineS2C.CODEC);
        PayloadTypeRegistry.playC2S().register(MachinePayloads.MachineActionC2S.ID, MachinePayloads.MachineActionC2S.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(MachinePayloads.MachineActionC2S.ID, (payload, context) ->
                handleMachineAction(context.player(), payload.pos(), payload.action()));

        LOGGER.info("BWT COFFEE TYCOON is starting. Welcome to Coffee City!");
    }
}
