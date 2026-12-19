package com.github.fly6ird.futuremite.entities;

import net.minecraft.AxisAlignedBB;
import net.minecraft.EntityAITarget;
import net.minecraft.EntityLivingBase;
import net.minecraft.EnumFacing;

class EntityAIShulkerTarget extends EntityAITarget {

    private final Class<? extends EntityLivingBase> targetClass;
    private final int chance;
    private EntityLivingBase selected;

    EntityAIShulkerTarget(EntityShulker shulker, Class<? extends EntityLivingBase> targetClass, int chance) {
        super(shulker, true, false);
        this.targetClass = targetClass;
        this.chance = chance;
        setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        if (taskOwner.worldObj.difficultySetting == 0
                || chance > 0 && taskOwner.getRNG().nextInt(chance) != 0) {
            return false;
        }
        selected = null;
        double nearest = Double.MAX_VALUE;
        for (Object object : taskOwner.worldObj.getEntitiesWithinAABB(targetClass, getTargetableArea(16))) {
            EntityLivingBase candidate = (EntityLivingBase) object;
            double distance = taskOwner.getDistanceSqToEntity(candidate);
            if (distance < nearest && isSuitableTarget(candidate, false)) {
                nearest = distance;
                selected = candidate;
            }
        }
        return selected != null;
    }

    @Override
    public void startExecuting() {
        taskOwner.setAttackTarget(selected);
        super.startExecuting();
    }

    private AxisAlignedBB getTargetableArea(double distance) {
        EnumFacing facing = ((EntityShulker) taskOwner).getAttachmentFacing();
        return facing.getFrontOffsetX() != 0 ? taskOwner.boundingBox.expand(4, distance, distance)
                : facing.getFrontOffsetZ() != 0 ? taskOwner.boundingBox.expand(distance, distance, 4)
                : taskOwner.boundingBox.expand(distance, 4, distance);
    }
}
