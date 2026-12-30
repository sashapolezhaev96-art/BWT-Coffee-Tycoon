package dev.bwt.coffeetycoon.client;

import dev.bwt.coffeetycoon.MachinePayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;

public final class BwtCoffeeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(MachinePayloads.OpenMachineS2C.ID, (payload, context) ->
                context.client().execute(() ->
                        MinecraftClient.getInstance().setScreen(new CoffeeMachineScreen(payload.pos()))));
    }
}
