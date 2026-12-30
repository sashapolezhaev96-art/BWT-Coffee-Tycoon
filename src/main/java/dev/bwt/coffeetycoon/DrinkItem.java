package dev.bwt.coffeetycoon;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public final class DrinkItem extends Item {
    public DrinkItem(Settings settings) {
        super(settings.maxCount(16).useRemainder(new ItemStack(net.minecraft.item.Items.GLASS_BOTTLE)));
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        // Coffee is a drink, not food: allow drinking even when the hunger bar is full.
        return ItemUsage.consumeHeldItem(world, user, hand);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof PlayerEntity player) {
            player.playSound(SoundEvents.ENTITY_GENERIC_DRINK.value(), 0.6f, 1.0f);
            player.getHungerManager().add(1, 0.1f);
        }
        return super.finishUsing(stack, world, user);
    }
}
