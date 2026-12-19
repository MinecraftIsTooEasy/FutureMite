package com.github.fly6ird.futuremite.entities;

import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityThrowable;
import net.minecraft.RaycastCollision;
import net.minecraft.World;

public final class EntityLlamaSpit extends EntityThrowable {
    public EntityLlamaSpit(World world) {
        super(world);
        this.setSize(0.25F, 0.25F);
    }

    public EntityLlamaSpit(World world, EntityLlama llama, Entity target) {
        super(world, llama);
        this.setSize(0.25F, 0.25F);
        this.setPosition(llama.posX, llama.posY + llama.getEyeHeight() - 0.1D, llama.posZ);
        double dx = target.posX - llama.posX;
        double dy = target.posY + target.height * 0.5D - this.posY;
        double dz = target.posZ - llama.posZ;
        this.setThrowableHeading(dx, dy, dz, 1.5F, 10.0F);
    }

    public EntityLlamaSpit(World world, double x, double y, double z) {
        super(world, x, y, z);
        this.setSize(0.25F, 0.25F);
    }

    @Override
    protected void onImpact(RaycastCollision collision) {
        if (!this.worldObj.isRemote && collision.isEntity()) {
            Entity target = collision.getEntityHit();
            if (target != this.getThrower()) {
                target.attackEntityFrom(new Damage(DamageSource.causeThrownDamage(this, this.getThrower()), 1.0F));
            }
        }
        this.setDead();
    }
}
