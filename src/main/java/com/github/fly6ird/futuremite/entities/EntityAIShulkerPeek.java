package com.github.fly6ird.futuremite.entities;

import net.minecraft.EntityAIBase;

final class EntityAIShulkerPeek extends EntityAIBase {

    private final EntityShulker shulker;
    private int peekTime;

    EntityAIShulkerPeek(EntityShulker shulker) {
        this.shulker = shulker;
    }

    @Override
    public boolean shouldExecute() {
        return shulker.getAttackTarget() == null && shulker.getRNG().nextInt(40) == 0
                && shulker.canStayAt(shulker.getAttachmentPos(), shulker.getAttachmentFacing());
    }

    @Override
    public boolean continueExecuting() {
        return shulker.getAttackTarget() == null && peekTime > 0;
    }

    @Override
    public void startExecuting() {
        peekTime = 20 * (1 + shulker.getRNG().nextInt(3));
        shulker.updateArmorModifier(30);
    }

    @Override
    public void resetTask() {
        if (shulker.getAttackTarget() == null) {
            shulker.updateArmorModifier(0);
        }
    }

    @Override
    public void updateTask() {
        --peekTime;
    }
}
