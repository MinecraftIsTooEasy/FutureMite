package com.github.fly6ird.futuremite.entities;

import net.minecraft.EntityLivingData;
import net.minecraft.World;

public abstract class EntitySchoolingFish extends EntityFish {
    private EntitySchoolingFish leader;
    private int schoolSize = 1;

    protected EntitySchoolingFish(World world, float width, float height) {
        super(world, width, height);
    }

    protected EntitySchoolingFish(World world, float width, float height, double x, double y, double z) {
        super(world, width, height, x, y, z);
    }

    @Override
    protected void updateEntityActionState() {
        if (this.leader != null) {
            if (this.leader.isDead) {
                this.stopFollowing();
            } else {
                this.setSwimTarget(this.leader.posX, this.leader.posY, this.leader.posZ);
                return;
            }
        }
        super.updateEntityActionState();
    }

    @Override
    public EntityLivingData onSpawnWithEgg(EntityLivingData spawnData) {
        super.onSpawnWithEgg(spawnData);
        if (spawnData instanceof FishSchoolSpawnData schoolData
                && schoolData.leader.getClass() == this.getClass()
                && schoolData.schooling && schoolData.leader.canAcceptFollowers()) {
            this.startFollowing(schoolData.leader);
            return schoolData;
        }
        return new FishSchoolSpawnData(this);
    }

    public void startFollowing(EntitySchoolingFish schoolLeader) {
        if (schoolLeader == this || this.leader == schoolLeader) {
            return;
        }
        this.stopFollowing();
        this.leader = schoolLeader;
        schoolLeader.schoolSize++;
    }

    public void stopFollowing() {
        if (this.leader != null) {
            this.leader.schoolSize = Math.max(1, this.leader.schoolSize - 1);
            this.leader = null;
        }
    }

    public boolean isFollower() {
        return this.leader != null && !this.leader.isDead;
    }

    protected boolean canAcceptFollowers() {
        return this.schoolSize < this.getMaxSchoolSize();
    }

    protected int getMaxSchoolSize() {
        return 8;
    }
}
