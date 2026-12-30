package dev.bwt.coffeetycoon;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public final class DrinkItem extends Item {
    public DrinkItem(Settings settings) { super(settings.maxCount(16)); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!user.canConsume(false)) return TypedActionResult.fail(stack);
        return ItemUsage.consumeHeldItem(world, user, hand);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof PlayerEntity player) {
            player.getHungerManager().add(3, 0.35f);
            player.playSound(SoundEvents.ENTITY_GENERIC_DRINK, 0.6f, 1.0f);
        }
        stack.decrement(1);
        return stack;
    }
}
