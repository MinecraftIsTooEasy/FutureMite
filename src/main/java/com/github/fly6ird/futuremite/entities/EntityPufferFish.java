package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.items.ItemFishBucket;
import com.github.fly6ird.futuremite.items.Items;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.EntityWaterMob;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;

import java.util.List;

public final class EntityPufferFish extends EntityFish {
    public static final int STATE_SMALL = 0;
    public static final int STATE_MID = 1;
    public static final int STATE_FULL = 2;
    private static final int DATA_PUFF_STATE = 21;
    private int inflateCounter;
    private int deflateTimer;

    public EntityPufferFish(World world) {
        super(world, 0.7F, 0.7F);
    }

    public EntityPufferFish(World world, double x, double y, double z) {
        super(world, 0.7F, 0.7F, x, y, z);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_PUFF_STATE, (byte) STATE_SMALL);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!this.worldObj.isRemote && this.isEntityAlive()) {
            if (this.hasNearbyScaryMob(2.0D)) {
                this.deflateTimer = 0;
                if (this.inflateCounter == 0 && this.getPuffState() == STATE_SMALL) {
                    this.setPuffState(STATE_MID);
                    this.playSound("futuremite:entity.pufferfish.blow_up", 1.0F, 1.0F);
                } else if (this.inflateCounter > 40 && this.getPuffState() == STATE_MID) {
                    this.setPuffState(STATE_FULL);
                    this.playSound("futuremite:entity.pufferfish.blow_up", 1.0F, 1.0F);
                }
                this.inflateCounter++;
            } else {
                this.inflateCounter = 0;
                if (this.getPuffState() != STATE_SMALL) {
                    this.deflateTimer++;
                    if (this.deflateTimer > 60 && this.getPuffState() == STATE_FULL) {
                        this.setPuffState(STATE_MID);
                        this.playSound("futuremite:entity.pufferfish.blow_out", 1.0F, 1.0F);
                    } else if (this.deflateTimer > 100 && this.getPuffState() == STATE_MID) {
                        this.setPuffState(STATE_SMALL);
                        this.playSound("futuremite:entity.pufferfish.blow_out", 1.0F, 1.0F);
                    }
                }
            }

        }
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer player) {
        if (!this.worldObj.isRemote && this.getPuffState() > STATE_SMALL && !player.inCreativeMode()) {
            this.sting(player);
        }
    }

    @Override
    protected void collideWithEntity(Entity entity) {
        if (!this.worldObj.isRemote && this.getPuffState() > STATE_SMALL
                && entity instanceof EntityLivingBase target && this.isScaryMob(target)) {
            this.sting(target);
        }
        super.collideWithEntity(entity);
    }

    @Override
    protected String getLivingSound() {
        return "futuremite:entity.fish.swim";
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:entity.pufferfish.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:entity.pufferfish.death";
    }

    @Override
    protected String getFlopSound() {
        return "futuremite:entity.pufferfish.flop";
    }

    @Override
    protected ItemFishBucket getFishBucket() {
        return Items.pufferfishBucket;
    }

    @Override
    protected ItemFood getRawFish() {
        return Items.pufferfish;
    }

    @Override
    protected void writeBucketData(ItemStack bucket) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setInteger("PuffState", this.getPuffState());
        bucket.setTagCompound(tag);
    }

    public int getPuffState() {
        return this.dataWatcher.getWatchableObjectByte(DATA_PUFF_STATE);
    }

    public void setPuffState(int state) {
        int clampedState = Math.max(STATE_SMALL, Math.min(STATE_FULL, state));
        this.dataWatcher.updateObject(DATA_PUFF_STATE, (byte) clampedState);
        float scale = clampedState == STATE_SMALL ? 0.5F : clampedState == STATE_MID ? 0.7F : 1.0F;
        this.setSize(0.7F * scale, 0.7F * scale);
    }

    @Override
    public void writeEntityToNBT(net.minecraft.NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setInteger("PuffState", this.getPuffState());
    }

    @Override
    public void readEntityFromNBT(net.minecraft.NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.setPuffState(nbt.getInteger("PuffState"));
    }

    private boolean hasNearbyScaryMob(double radius) {
        List nearby = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class,
                this.boundingBox.expand(radius, radius, radius));
        for (Object value : nearby) {
            if (value instanceof EntityLivingBase target && this.isScaryMob(target)) {
                return true;
            }
        }
        return false;
    }

    private boolean isScaryMob(EntityLivingBase target) {
        if (!target.isEntityAlive() || target instanceof EntityWaterMob) {
            return false;
        }
        return !(target instanceof EntityPlayer player) || !player.inCreativeMode();
    }

    private void sting(EntityLivingBase target) {
        int state = this.getPuffState();
        target.attackEntityFrom(new Damage(DamageSource.generic, 1.0F + state));
        target.addPotionEffect(new PotionEffect(Potion.poison.id, 60 * state * 20, 0));
        this.playSound("futuremite:entity.pufferfish.sting", 1.0F, 1.0F);
    }
}
