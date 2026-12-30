package dev.bwt.coffeetycoon;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class EspressoMachineBlock extends Block {
    public EspressoMachineBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient()) return ActionResult.SUCCESS;

        if (!hasItem(player, BwtCoffeeItems.ROASTED_BEANS) || !hasItem(player, BwtCoffeeItems.PAPER_CUP)) {
            player.sendMessage(Text.literal("§6BWT COFFEE §7| Нужны обжаренные зёрна и бумажный стаканчик."), true);
            return ActionResult.SUCCESS;
        }

        removeOne(player, BwtCoffeeItems.ROASTED_BEANS);
        removeOne(player, BwtCoffeeItems.PAPER_CUP);
        ItemStack espresso = new ItemStack(BwtCoffeeItems.BWT_ESPRESSO);
        if (!player.getInventory().insertStack(espresso)) {
            player.dropItem(espresso, false);
        }
        player.sendMessage(Text.literal("§6BWT COFFEE §7| Эспрессо готов! ☕"), true);
        return ActionResult.SUCCESS;
    }

    private static boolean hasItem(PlayerEntity player, Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (player.getInventory().getStack(i).isOf(item)) return true;
        }
        return false;
    }

    private static void removeOne(PlayerEntity player, Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) {
                stack.decrement(1);
                return;
            }
        }
    }
}
