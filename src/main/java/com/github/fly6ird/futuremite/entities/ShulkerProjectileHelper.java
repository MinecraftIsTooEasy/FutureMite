package com.github.fly6ird.futuremite.entities;

import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.AABBIntercept;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Entity;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.Raycast;
import net.minecraft.RaycastCollision;
import net.minecraft.Vec3;
import net.minecraft.World;

/** Legacy projectile raycast and rotation bridge used by the vanilla shulker bullet. */
final class ShulkerProjectileHelper {

    static Entity findLoadedEntity(World world, UUID id) {
        for (Object object : world.getLoadedEntityList()) {
            Entity entity = (Entity) object;
            if (!entity.isDead && id.equals(entity.getUniqueID())) {
                return entity;
            }
        }
        return null;
    }

    static Entity getRootVehicle(Entity entity) {
        while (entity.ridingEntity != null) {
            entity = entity.ridingEntity;
        }
        return entity;
    }

    public static NBTTagCompound createUUIDTag(UUID uuid) {
        NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.setLong("M", uuid.getMostSignificantBits());
        nbttagcompound.setLong("L", uuid.getLeastSignificantBits());
        return nbttagcompound;
    }

    public static UUID getUUIDFromTag(NBTTagCompound tag) {
        return new UUID(tag.getLong("M"), tag.getLong("L"));
    }

    static RaycastCollision forwardsRaycast(Entity projectile, Predicate<Entity> canHit) {
        World world = projectile.worldObj;
        Vec3 start = Vec3.createVectorHelper(projectile.posX, projectile.posY, projectile.posZ);
        Vec3 end = Vec3.createVectorHelper(projectile.posX + projectile.motionX,
                projectile.posY + projectile.motionY, projectile.posZ + projectile.motionZ);
        RaycastCollision collision = new Raycast(world, start, end)
                .setForBluntProjectile(projectile).performVsBlocks().getBlockCollision();
        if (collision != null) {
            end = collision.position_hit;
        }

        Entity closest = null;
        double closestDistance = Double.MAX_VALUE;
        List<Entity> candidates = world.getEntitiesWithinAABBExcludingEntity(projectile,
                projectile.boundingBox.addCoord(projectile.motionX, projectile.motionY, projectile.motionZ)
                        .expand(1.0D, 1.0D, 1.0D));
        for (Entity candidate : candidates) {
            if (!canHit.test(candidate)) {
                continue;
            }
            AxisAlignedBB bounds = candidate.boundingBox.expand(0.3F, 0.3F, 0.3F);
            AABBIntercept intercept = bounds.calculateIntercept(world, start, end);
            if (intercept != null) {
                double distance = start.squareDistanceTo(intercept.position_hit);
                if (distance < closestDistance) {
                    closest = candidate;
                    closestDistance = distance;
                }
            }
        }
        return closest == null ? collision : new RaycastCollision(closest);
    }

    public static void rotateTowardsMovement(Entity p_188803_0_, float p_188803_1_) {
        double d0 = p_188803_0_.motionX;
        double d1 = p_188803_0_.motionY;
        double d2 = p_188803_0_.motionZ;
        if (d0 * d0 + d1 * d1 + d2 * d2 == 0.0D) {
            return;
        }
        float f = MathHelper.sqrt_double((double)(d0 * d0 + d2 * d2));
        p_188803_0_.rotationYaw = (float)(Math.atan2(d2, d0) * 57.29577951308232) + 90.0f;
        p_188803_0_.rotationPitch = (float)(Math.atan2(f, d1) * 57.29577951308232) - 90.0f;
        while (p_188803_0_.rotationPitch - p_188803_0_.prevRotationPitch < -180.0f) {
            p_188803_0_.prevRotationPitch -= 360.0f;
        }
        while (p_188803_0_.rotationPitch - p_188803_0_.prevRotationPitch >= 180.0f) {
            p_188803_0_.prevRotationPitch += 360.0f;
        }
        while (p_188803_0_.rotationYaw - p_188803_0_.prevRotationYaw < -180.0f) {
            p_188803_0_.prevRotationYaw -= 360.0f;
        }
        while (p_188803_0_.rotationYaw - p_188803_0_.prevRotationYaw >= 180.0f) {
            p_188803_0_.prevRotationYaw += 360.0f;
        }
        p_188803_0_.rotationPitch = p_188803_0_.prevRotationPitch + (p_188803_0_.rotationPitch - p_188803_0_.prevRotationPitch) * p_188803_1_;
        p_188803_0_.rotationYaw = p_188803_0_.prevRotationYaw + (p_188803_0_.rotationYaw - p_188803_0_.prevRotationYaw) * p_188803_1_;
    }


}
