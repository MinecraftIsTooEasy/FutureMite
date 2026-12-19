package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.items.ItemFishBucket;
import com.github.fly6ird.futuremite.items.Items;
import net.minecraft.EntityLivingData;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.World;

public final class EntityTropicalFish extends EntitySchoolingFish {
    private static final int DATA_VARIANT = 21;
    private static final int[] COMMON_VARIANTS = {
            packVariant(7, 1, 7), packVariant(6, 7, 7), packVariant(6, 7, 11),
            packVariant(11, 0, 7), packVariant(1, 11, 7), packVariant(0, 1, 0),
            packVariant(5, 6, 3), packVariant(9, 10, 4), packVariant(11, 0, 14),
            packVariant(5, 0, 4), packVariant(8, 0, 7), packVariant(11, 0, 1),
            packVariant(3, 9, 6), packVariant(4, 10, 3), packVariant(10, 12, 0),
            packVariant(2, 7, 12), packVariant(9, 12, 0), packVariant(6, 0, 4),
            packVariant(0, 12, 0), packVariant(1, 7, 0), packVariant(3, 9, 4),
            packVariant(6, 4, 4)
    };

    public EntityTropicalFish(World world) {
        super(world, 0.5F, 0.4F);
        this.setPackedVariant(packVariant(0, 0, 0));
    }

    public EntityTropicalFish(World world, double x, double y, double z) {
        super(world, 0.5F, 0.4F, x, y, z);
        this.setPackedVariant(packVariant(0, 0, 0));
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_VARIANT, 0);
    }

    @Override
    public EntityLivingData onSpawnWithEgg(EntityLivingData spawnData) {
        EntityLivingData result = super.onSpawnWithEgg(spawnData);
        if (spawnData instanceof FishSchoolSpawnData schoolData
                && schoolData.leader.getClass() == this.getClass()
                && schoolData.variant >= 0) {
            this.setPackedVariant(schoolData.variant);
            return schoolData;
        }

        boolean schooling = this.rand.nextFloat() < 0.9F;
        int variant;
        if (schooling) {
            variant = COMMON_VARIANTS[this.rand.nextInt(COMMON_VARIANTS.length)];
        } else {
            variant = packVariant(this.rand.nextInt(12), this.rand.nextInt(16), this.rand.nextInt(16));
        }
        this.setPackedVariant(variant);
        return new FishSchoolSpawnData(this, variant, schooling);
    }

    @Override
    protected String getLivingSound() {
        return "futuremite:entity.fish.swim";
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:entity.fish.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:entity.fish.hurt";
    }

    @Override
    protected ItemFishBucket getFishBucket() {
        return Items.tropicalFishBucket;
    }

    @Override
    protected ItemFood getRawFish() {
        return Items.tropicalFish;
    }

    @Override
    protected void writeBucketData(ItemStack bucket) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setInteger("BucketVariantTag", this.getPackedVariant());
        bucket.setTagCompound(tag);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setInteger("Variant", this.getPackedVariant());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.setPackedVariant(nbt.getInteger("Variant"));
        this.updateSizeForVariant();
    }

    public int getPatternId() {
        return this.getPackedVariant() & 0xFF;
    }

    public int getBaseColorId() {
        return this.getPackedVariant() >> 8 & 0xFF;
    }

    public int getPatternColorId() {
        return this.getPackedVariant() >> 16 & 0xFF;
    }

    public int getPackedVariant() {
        return this.dataWatcher.getWatchableObjectInt(DATA_VARIANT);
    }

    public void setPackedVariant(int variant) {
        this.dataWatcher.updateObject(DATA_VARIANT, variant);
        this.updateSizeForVariant();
    }

    public boolean isLargeVariant() {
        return this.getPatternId() >= 6;
    }

    private void updateSizeForVariant() {
        if (this.dataWatcher != null && this.getPatternId() >= 6) {
            this.setSize(0.8F, 0.6F);
        } else {
            this.setSize(0.5F, 0.4F);
        }
    }

    private static int packVariant(int pattern, int baseColor, int patternColor) {
        return pattern & 0xFF | (baseColor & 0xFF) << 8 | (patternColor & 0xFF) << 16;
    }
}
