package com.github.fly6ird.futuremite.entities;

import net.minecraft.EntityLivingData;

public final class FishSchoolSpawnData implements EntityLivingData {
    public final EntitySchoolingFish leader;
    public final int variant;
    public final boolean schooling;

    public FishSchoolSpawnData(EntitySchoolingFish leader) {
        this(leader, -1, true);
    }

    public FishSchoolSpawnData(EntitySchoolingFish leader, int variant, boolean schooling) {
        this.leader = leader;
        this.variant = variant;
        this.schooling = schooling;
    }
}
