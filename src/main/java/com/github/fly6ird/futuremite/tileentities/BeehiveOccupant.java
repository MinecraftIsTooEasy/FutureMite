package com.github.fly6ird.futuremite.tileentities;

import net.minecraft.NBTTagCompound;

public final class BeehiveOccupant {
    private final NBTTagCompound entityData;
    private final int minimumTicksInHive;
    private int ticksInHive;

    public BeehiveOccupant(NBTTagCompound entityData, int ticksInHive, int minimumTicksInHive) {
        this.entityData = entityData;
        this.ticksInHive = Math.max(0, ticksInHive);
        this.minimumTicksInHive = Math.max(0, minimumTicksInHive);
    }

    public NBTTagCompound getEntityData() {
        return this.entityData;
    }

    public int getTicksInHive() {
        return this.ticksInHive;
    }

    public int getMinimumTicksInHive() {
        return this.minimumTicksInHive;
    }

    public boolean tick() {
        return this.ticksInHive++ > this.minimumTicksInHive;
    }

    public boolean hasNectar() {
        return this.entityData.getBoolean("HasNectar");
    }
}
