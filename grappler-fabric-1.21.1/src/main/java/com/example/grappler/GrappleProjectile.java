package com.example.grappler;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.mob.ElderGuardianEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class GrappleProjectile extends ThrownItemEntity {
    private LivingEntity hookedMob;
    private Vec3d hookedBlock;
    private int pullTicks;

    public GrappleProjectile(EntityType<? extends ThrownItemEntity> type, World world) {
        super(type, world);
    }

    public GrappleProjectile(World world, LivingEntity owner, ItemStack stack) {
        super(world, owner, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return GrapplerMod.GRAPPLER;
    }

    @Override
    protected void onBlockHit(BlockHitResult hit) {
        if (getWorld().isClient) return;

        hookedBlock = hit.getPos();
        setPosition(hookedBlock);
        setVelocity(Vec3d.ZERO);
        setNoGravity(true);
        pullTicks = 0;
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        Entity entity = hit.getEntity();
        if (getWorld().isClient) return;

        if (entity instanceof LivingEntity living && !isImmune(living)
                && getOwner() instanceof PlayerEntity) {
            hookedMob = living;
            setVelocity(Vec3d.ZERO);
            setNoGravity(true);
            pullTicks = 0;
        } else {
            discard();
        }
    }

    private boolean isImmune(LivingEntity entity) {
        return entity instanceof EnderDragonEntity
                || entity instanceof WitherEntity
                || entity instanceof ElderGuardianEntity;
    }

    @Override
    public void tick() {
        if (getWorld().isClient || (hookedMob == null && hookedBlock == null)) {
            super.tick();
            return;
        }

        if (!(getOwner() instanceof PlayerEntity player) || !player.isAlive()) {
            discard();
            return;
        }

        pullTicks++;

        if (hookedMob != null) {
            if (!hookedMob.isAlive() || isImmune(hookedMob)) {
                discard();
                return;
            }

            Vec3d delta = player.getPos().subtract(hookedMob.getPos());
            if (delta.length() < 1.4 || pullTicks > 40) {
                discard();
                return;
            }

            Vec3d pull = delta.normalize().multiply(0.85).add(0.0, 0.10, 0.0);
            hookedMob.setVelocity(pull);
            hookedMob.velocityModified = true;
            setPosition(hookedMob.getX(), hookedMob.getBodyY(0.5), hookedMob.getZ());
        } else {
            Vec3d delta = hookedBlock.subtract(player.getPos());
            if (delta.length() < 1.5 || pullTicks > 80) {
                discard();
                return;
            }

            Vec3d pull = delta.normalize().multiply(0.85).add(0.0, 0.12, 0.0);
            player.setVelocity(player.getVelocity().multiply(0.55).add(pull));
            player.velocityModified = true;
        }
    }
}