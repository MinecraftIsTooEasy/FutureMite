package com.github.fly6ird.futuremite.entities;

import net.minecraft.DamageSource;
import net.minecraft.EntityAgeable;
import net.minecraft.EntityAnimal;
import net.minecraft.ItemStack;
import net.minecraft.Item;
import net.minecraft.World;
import net.minecraft.WorldClient;

public final class EntityZoglin extends EntityHoglin {
    public EntityZoglin(World world) {
        super(world, true);
    }

    public EntityZoglin(WorldClient world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    public boolean isZoglin() {
        return true;
    }

    @Override
    public boolean isEntityUndead() {
        return true;
    }

    @Override
    public boolean willEat(ItemStack stack) {
        return false;
    }

    @Override
    public boolean canMateWith(EntityAnimal other) {
        return false;
    }

    @Override
    public EntityAgeable createChild(EntityAgeable other) {
        return null;
    }

    @Override
    protected void dropFewItems(boolean recentlyHitByPlayer, DamageSource source) {
        int count = 1 + this.rand.nextInt(3) + source.getLootingModifier();
        for (int i = 0; i < count; i++) {
            this.dropItem(Item.rottenFlesh);
        }
    }

    @Override
    protected String getLivingSound() {
        return this.getAttackTarget() == null
                ? "futuremite:mob.zoglin.idle" : "futuremite:mob.zoglin.angry";
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:mob.zoglin.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:mob.zoglin.death";
    }

    @Override
    protected void playStepSound(int x, int y, int z, int blockId) {
        this.playSound("futuremite:mob.zoglin.step", 0.15F, 1.0F);
    }
}
