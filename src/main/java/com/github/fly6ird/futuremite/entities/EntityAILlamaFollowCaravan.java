package com.github.fly6ird.futuremite.entities;

import net.minecraft.AxisAlignedBB;
import net.minecraft.EntityAIBase;
import net.minecraft.EntityLeashKnot;
import net.minecraft.PathNavigate;

import java.util.List;

public final class EntityAILlamaFollowCaravan extends EntityAIBase {
    private static final int MAX_CARAVAN_LENGTH = 8;
    private static final int DISTANCE_CHECK_DELAY = 40;
    private static final double START_SPEED = 2.1D;

    private final EntityLlama llama;
    private double speed;
    private int distanceCheckDelay;

    public EntityAILlamaFollowCaravan(EntityLlama llama, double speed) {
        this.llama = llama;
        this.speed = speed;
        this.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        if (this.llama.getLeashed() || this.llama.inCaravan()) {
            return false;
        }

        AxisAlignedBB searchBounds = this.llama.boundingBox.expand(9.0D, 4.0D, 9.0D);
        List nearbyLlamas = this.llama.worldObj.getEntitiesWithinAABB(EntityLlama.class, searchBounds);
        EntityLlama candidate = this.findNearestHead(nearbyLlamas, true);
        if (candidate == null) {
            candidate = this.findNearestHead(nearbyLlamas, false);
        }
        if (candidate == null || this.llama.getDistanceSqToEntity(candidate) < 4.0D) {
            return false;
        }
        if (!candidate.getLeashed() && !this.firstIsLeashed(candidate, 1)) {
            return false;
        }

        this.llama.joinCaravan(candidate);
        return true;
    }

    private EntityLlama findNearestHead(List nearbyLlamas, boolean preferCaravan) {
        EntityLlama nearest = null;
        double nearestDistance = Double.MAX_VALUE;
        for (Object entity : nearbyLlamas) {
            if (!(entity instanceof EntityLlama)) {
                continue;
            }
            EntityLlama candidate = (EntityLlama) entity;
            boolean matches = preferCaravan
                    ? candidate.inCaravan() && !candidate.hasCaravanTail()
                    : candidate.getLeashed() && !candidate.hasCaravanTail();
            if (!matches) {
                continue;
            }

            double distance = this.llama.getDistanceSqToEntity(candidate);
            if (distance < nearestDistance) {
                nearest = candidate;
                nearestDistance = distance;
            }
        }
        return nearest;
    }

    @Override
    public boolean continueExecuting() {
        if (!this.llama.inCaravan() || !this.llama.getCaravanHead().isEntityAlive()
                || !this.firstIsLeashed(this.llama, 0)) {
            return false;
        }

        double distance = this.llama.getDistanceSqToEntity(this.llama.getCaravanHead());
        if (distance > 676.0D) {
            if (this.speed <= 3.0D) {
                this.speed *= 1.2D;
                this.distanceCheckDelay = DISTANCE_CHECK_DELAY;
                return true;
            }
            if (this.distanceCheckDelay == 0) {
                return false;
            }
        }

        if (this.distanceCheckDelay > 0) {
            this.distanceCheckDelay--;
        }
        return true;
    }

    @Override
    public void resetTask() {
        this.llama.leaveCaravan();
        this.speed = START_SPEED;
    }

    @Override
    public void updateTask() {
        if (!this.llama.inCaravan() || this.llama.getLeashedToEntity() instanceof EntityLeashKnot) {
            return;
        }

        EntityLlama head = this.llama.getCaravanHead();
        double distance = this.llama.getDistanceToEntity(head);
        double dx = head.posX - this.llama.posX;
        double dy = head.posY - this.llama.posY;
        double dz = head.posZ - this.llama.posZ;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length > 0.0D) {
            double travel = Math.max(distance - 2.0D, 0.0D) / length;
            PathNavigate navigator = this.llama.getNavigator();
            navigator.tryMoveToXYZ(this.llama.posX + dx * travel,
                    this.llama.posY + dy * travel,
                    this.llama.posZ + dz * travel,
                    this.speed);
        }
    }

    private boolean firstIsLeashed(EntityLlama llama, int position) {
        if (position > MAX_CARAVAN_LENGTH) {
            return false;
        }
        if (!llama.inCaravan()) {
            return false;
        }

        EntityLlama head = llama.getCaravanHead();
        return head.getLeashed() || this.firstIsLeashed(head, position + 1);
    }
}
