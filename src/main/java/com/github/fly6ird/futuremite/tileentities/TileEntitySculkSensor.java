package com.github.fly6ird.futuremite.tileentities;

import com.github.fly6ird.futuremite.blocks.SculkSensorBlock;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.TileEntity;

import java.util.UUID;

/** Persistent vibration travel and redstone state for a sculk sensor. */
public final class TileEntitySculkSensor extends TileEntity {
    private static final int STEP_FREQUENCY = 1;

    private int vibrationTicks;
    private int signalPower;
    private int lastVibrationFrequency;
    private double vibrationDistance;
    private UUID sourceId;

    @Override
    public void updateEntity() {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        Block block = this.worldObj.getBlock(this.xCoord, this.yCoord, this.zCoord);
        if (!(block instanceof SculkSensorBlock sensor)) {
            return;
        }
        if (this.vibrationTicks > 0) {
            if (--this.vibrationTicks == 0) {
                sensor.receiveVibration(this.worldObj, this.xCoord, this.yCoord, this.zCoord,
                        this.findSource(), this.vibrationDistance, this.lastVibrationFrequency);
                this.sourceId = null;
                this.onInventoryChanged();
            }
            return;
        }
        if (!sensor.isInactive(this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord))) {
            return;
        }
        EntityLivingBase source = this.findNearestMovingEntity(sensor.getListenerRadius());
        if (source != null) {
            this.scheduleVibration(source);
        }
    }

    public int getPower() {
        return this.signalPower;
    }

    public int getLastVibrationFrequency() {
        return this.lastVibrationFrequency;
    }

    public void setSignal(int power, int frequency) {
        this.signalPower = Math.max(0, Math.min(15, power));
        this.lastVibrationFrequency = Math.max(0, Math.min(15, frequency));
        this.onInventoryChanged();
    }

    private EntityLivingBase findNearestMovingEntity(int radius) {
        AxisAlignedBB area = AxisAlignedBB.getBoundingBox(
                this.xCoord + 0.5D - radius, this.yCoord + 0.5D - radius,
                this.zCoord + 0.5D - radius, this.xCoord + 0.5D + radius,
                this.yCoord + 0.5D + radius, this.zCoord + 0.5D + radius);
        EntityLivingBase nearest = null;
        double nearestDistanceSquared = radius * radius + 1.0D;
        for (Object value : this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, area)) {
            EntityLivingBase entity = (EntityLivingBase) value;
            if (!entity.isEntityAlive() || entity instanceof EntityWarden
                    || entity instanceof EntityPlayer player && player.isSneaking()
                    || !hasMoved(entity)) {
                continue;
            }
            double distanceSquared = entity.getDistanceSq(
                    this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D);
            if (distanceSquared >= nearestDistanceSquared || this.isOccludedByWool(entity)) {
                continue;
            }
            nearest = entity;
            nearestDistanceSquared = distanceSquared;
        }
        return nearest;
    }

    private void scheduleVibration(EntityLivingBase source) {
        this.vibrationDistance = Math.sqrt(source.getDistanceSq(
                this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D));
        this.vibrationTicks = Math.max(1, MathHelper.floor_double(this.vibrationDistance));
        this.lastVibrationFrequency = STEP_FREQUENCY;
        this.sourceId = source.getUniqueID();
        this.onInventoryChanged();
    }

    private EntityLivingBase findSource() {
        if (this.sourceId == null) {
            return null;
        }
        for (Object value : this.worldObj.loadedEntityList) {
            if (value instanceof EntityLivingBase living && this.sourceId.equals(living.getUniqueID())) {
                return living;
            }
        }
        return null;
    }

    private boolean isOccludedByWool(EntityLivingBase source) {
        double startX = this.xCoord + 0.5D;
        double startY = this.yCoord + 0.5D;
        double startZ = this.zCoord + 0.5D;
        double endX = source.posX;
        double endY = source.posY + source.height * 0.5D;
        double endZ = source.posZ;
        int samples = Math.max(1, (int) Math.ceil(Math.sqrt(source.getDistanceSq(startX, startY, startZ)) * 4.0D));
        for (int sample = 1; sample < samples; ++sample) {
            double progress = (double) sample / samples;
            int x = MathHelper.floor_double(startX + (endX - startX) * progress);
            int y = MathHelper.floor_double(startY + (endY - startY) * progress);
            int z = MathHelper.floor_double(startZ + (endZ - startZ) * progress);
            if (this.worldObj.getBlockId(x, y, z) == Block.cloth.blockID) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasMoved(EntityLivingBase entity) {
        double dx = entity.posX - entity.prevPosX;
        double dy = entity.posY - entity.prevPosY;
        double dz = entity.posZ - entity.prevPosZ;
        return dx * dx + dy * dy + dz * dz > 1.0E-4D;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.vibrationTicks = Math.max(0, nbt.getInteger("VibrationTicks"));
        this.signalPower = Math.max(0, Math.min(15, nbt.getInteger("SignalPower")));
        this.lastVibrationFrequency = Math.max(0, Math.min(15, nbt.getInteger("LastVibrationFrequency")));
        this.vibrationDistance = Math.max(0.0D, nbt.getDouble("VibrationDistance"));
        this.sourceId = nbt.hasKey("SourceUUIDMost")
                ? new UUID(nbt.getLong("SourceUUIDMost"), nbt.getLong("SourceUUIDLeast")) : null;
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setInteger("VibrationTicks", this.vibrationTicks);
        nbt.setInteger("SignalPower", this.signalPower);
        nbt.setInteger("LastVibrationFrequency", this.lastVibrationFrequency);
        nbt.setDouble("VibrationDistance", this.vibrationDistance);
        if (this.sourceId != null) {
            nbt.setLong("SourceUUIDMost", this.sourceId.getMostSignificantBits());
            nbt.setLong("SourceUUIDLeast", this.sourceId.getLeastSignificantBits());
        }
    }
}
