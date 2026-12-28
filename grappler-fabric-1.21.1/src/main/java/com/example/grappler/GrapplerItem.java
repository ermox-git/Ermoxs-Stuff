package com.example.grappler;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class GrapplerItem extends Item {
    public GrapplerItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {
            GrappleProjectile projectile = new GrappleProjectile(world, user, stack.copy());
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0f, 2.7f, 1.0f);
            world.spawnEntity(projectile);
            stack.damage(1, user, LivingEntity.getSlotForHand(hand));
        }

        return TypedActionResult.success(stack, world.isClient);
    }
}