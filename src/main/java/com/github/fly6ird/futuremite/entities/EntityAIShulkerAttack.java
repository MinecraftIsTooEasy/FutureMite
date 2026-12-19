package com.github.fly6ird.futuremite.entities;

import net.minecraft.EntityAIBase;
import net.minecraft.EntityLivingBase;

final class EntityAIShulkerAttack extends EntityAIBase {

    private final EntityShulker shulker;
    private int attackTime;

    EntityAIShulkerAttack(EntityShulker shulker) {
        this.shulker = shulker;
        setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityLivingBase target = shulker.getAttackTarget();
        return target != null && target.isEntityAlive() && shulker.worldObj.difficultySetting != 0;
    }

    @Override
    public void startExecuting() {
        attackTime = 20;
        shulker.updateArmorModifier(100);
    }

    @Override
    public void resetTask() {
        shulker.updateArmorModifier(0);
    }

    @Override
    public void updateTask() {
        EntityLivingBase target = shulker.getAttackTarget();
        shulker.getLookHelper().setLookPositionWithEntity(target, 180.0F, 180.0F);
        if (shulker.getDistanceSqToEntity(target) >= 400.0D) {
            shulker.setAttackTarget(null);
        } else if (--attackTime <= 0) {
            attackTime = 20 + shulker.getRNG().nextInt(10) * 10;
            shulker.worldObj.spawnEntityInWorld(new EntityShulkerBullet(shulker.worldObj,
                    shulker, target, shulker.getAttachmentFacing()));
            shulker.playSound("futuremite:entity.shulker.shoot", 2.0F,
                    (shulker.getRNG().nextFloat() - shulker.getRNG().nextFloat()) * 0.2F + 1.0F);
        }
    }
}
