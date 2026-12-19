package com.github.fly6ird.futuremite.entities;

import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityLookHelper;
import net.minecraft.EnumFacing;
import net.minecraft.MathHelper;

/** Vanilla ShulkerLookControl, projecting the target into the attached face's local plane. */
final class ShulkerLookHelper extends EntityLookHelper {

    private final EntityShulker shulker;
    private double targetX;
    private double targetY;
    private double targetZ;
    private float yawSpeed;
    private int cooldown;

    ShulkerLookHelper(EntityShulker shulker) {
        super(shulker);
        this.shulker = shulker;
    }

    @Override
    public void setLookPositionWithEntity(Entity target, float yawSpeed, float pitchSpeed) {
        double y = target instanceof EntityLivingBase ? target.posY + target.getEyeHeight()
                : (target.boundingBox.minY + target.boundingBox.maxY) / 2;
        setLookPosition(target.posX, y, target.posZ, yawSpeed, pitchSpeed);
    }

    @Override
    public void setLookPosition(double x, double y, double z, float yawSpeed, float pitchSpeed) {
        targetX = x;
        targetY = y;
        targetZ = z;
        this.yawSpeed = yawSpeed;
        cooldown = 2;
    }

    @Override
    public void onUpdateLook() {
        shulker.rotationPitch = 0;
        if (cooldown <= 0) {
            shulker.rotationYawHead = approach(shulker.rotationYawHead, shulker.renderYawOffset, 10);
            return;
        }
        cooldown--;
        double dx = targetX - shulker.posX;
        double dy = targetY - shulker.posY - shulker.getEyeHeight();
        double dz = targetZ - shulker.posZ;
        EnumFacing opening = EnumFacing.getFront(shulker.getAttachmentFacing().ordinal() ^ 1);
        // fwd = Direction.getRotation() * (0,0,1); right = openingNormal cross fwd.
        double forward = switch (opening) {
            case UP -> dz;
            case DOWN -> -dz;
            default -> -dy;
        };
        double right = switch (opening) {
            case UP, DOWN, SOUTH -> dx;
            case NORTH -> -dx;
            case WEST -> dz;
            case EAST -> -dz;
        };
        if (Math.abs(forward) > 0.00001 || Math.abs(right) > 0.00001) {
            float yaw = (float) Math.toDegrees(Math.atan2(-right, forward));
            shulker.rotationYawHead = approach(shulker.rotationYawHead, yaw, yawSpeed);
        }
    }

    private static float approach(float current, float target, float speed) {
        return current + MathHelper.clamp_float(MathHelper.wrapAngleTo180_float(target - current), -speed, speed);
    }
}
