package dev.bwt.coffeetycoon;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class CoffeeGrinderBlock extends Block {
    public CoffeeGrinderBlock(Settings settings) { super(settings); }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient()) return ActionResult.SUCCESS;
        int slot = -1;
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (player.getInventory().getStack(i).isOf(BwtCoffeeItems.ROASTED_BEANS)) { slot = i; break; }
        }
        if (slot < 0) {
            player.sendMessage(Text.literal("§6BWT COFFEE §7| Нужны обжаренные кофейные зёрна."), true);
            return ActionResult.SUCCESS;
        }
        player.getInventory().getStack(slot).decrement(1);
        ItemStack ground = new ItemStack(BwtCoffeeItems.GROUND_COFFEE, 2);
        if (!player.getInventory().insertStack(ground)) player.dropItem(ground, false);
        player.sendMessage(Text.literal("§6BWT COFFEE §7| Зёрна перемолоты! Получено 2 порции молотого кофе."), true);
        return ActionResult.SUCCESS;
    }
}
