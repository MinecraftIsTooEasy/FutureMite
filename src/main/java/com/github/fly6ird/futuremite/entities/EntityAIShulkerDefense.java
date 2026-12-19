package com.github.fly6ird.futuremite.entities;

import net.minecraft.EntityLivingBase;
import net.minecraft.IMob;

final class EntityAIShulkerDefense extends EntityAIShulkerTarget {

    EntityAIShulkerDefense(EntityShulker shulker) {
        super(shulker, EntityLivingBase.class, 10);
    }

    @Override
    public boolean shouldExecute() {
        return taskOwner.getTeam() != null && super.shouldExecute();
    }

    @Override
    protected boolean isSuitableTarget(EntityLivingBase candidate, boolean includeInvulnerable) {
        return candidate instanceof IMob && super.isSuitableTarget(candidate, includeInvulnerable);
    }
}
