package com.github.fly6ird.futuremite.entities.ai;

import com.github.fly6ird.futuremite.entities.EntityZoglin;
import net.minecraft.Entity;
import net.minecraft.EntityCreeper;
import net.minecraft.EntityLivingBase;
import net.minecraft.IEntitySelector;

public final class HoglinAttackTargetSelector implements IEntitySelector {

    @Override
    public boolean isEntityApplicable(Entity entity) {
        return entity instanceof EntityLivingBase
                && !(entity instanceof EntityZoglin)
                && !(entity instanceof EntityCreeper);
    }
}
