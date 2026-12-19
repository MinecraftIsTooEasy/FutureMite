package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.items.ItemFishBucket;
import net.minecraft.DamageSource;
import net.minecraft.EntityPlayer;
import net.minecraft.EntityWaterMob;
import net.minecraft.Item;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;

import java.util.List;

public abstract class EntityFish extends EntityWaterMob {
    private static final int DATA_FROM_BUCKET = 20;
    private double swimTargetX;
    private double swimTargetY;
    private double swimTargetZ;
    private int swimTargetTicks;

    protected EntityFish(World world, float width, float height) {
        super(world);
        this.setSize(width, height);
        this.swimTargetX = this.posX;
        this.swimTargetY = this.posY;
        this.swimTargetZ = this.posZ;
    }

    protected EntityFish(World world, float width, float height, double x, double y, double z) {
        this(world, width, height);
        this.setPosition(x, y, z);
        this.prevPosX = x;
        this.prevPosY = y;
        this.prevPosZ = z;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_FROM_BUCKET, (byte) 0);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(3.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setAttribute(0.2D);
    }

    @Override
    public boolean isInWater() {
        return this.worldObj.handleMaterialAcceleration(
                this.boundingBox.expand(0.0D, -0.6D, 0.0D), Material.water, this);
    }

    @Override
    public boolean getCanSpawnHere(boolean performLightCheck) {
        if (this.posY <= 45.0D || this.posY >= 63.0D) {
            return false;
        }
        int x = MathHelper.floor_double(this.posX);
        int y = MathHelper.floor_double(this.boundingBox.minY);
        int z = MathHelper.floor_double(this.posZ);
        return this.worldObj.isWaterBlock(x, y - 1, z)
                && this.worldObj.isWaterBlock(x, y + 1, z)
                && super.getCanSpawnHere(performLightCheck);
    }

    @Override
    protected void updateEntityActionState() {
        if (this.worldObj.isRemote || !this.isInWater()) {
            return;
        }

        EntityPlayer nearestPlayer = null;
        double nearestPlayerDistance = 64.0D;
        List players = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class,
                this.boundingBox.expand(8.0D, 4.0D, 8.0D));
        for (Object value : players) {
            EntityPlayer player = (EntityPlayer) value;
            if (player.inCreativeMode()) {
                continue;
            }
            double distance = this.getDistanceSqToEntity(player);
            if (distance < nearestPlayerDistance) {
                nearestPlayer = player;
                nearestPlayerDistance = distance;
            }
        }

        if (nearestPlayer != null) {
            this.setSwimTarget(
                    this.posX + (this.posX - nearestPlayer.posX),
                    this.posY + (this.posY - nearestPlayer.posY) * 0.5D,
                    this.posZ + (this.posZ - nearestPlayer.posZ));
            this.swimTargetTicks = 20;
            return;
        }

        if (this.swimTargetTicks-- <= 0 || this.isAtSwimTarget()) {
            this.chooseSwimTarget();
        }
    }

    @Override
    public void moveEntityWithHeading(float strafe, float forward) {
        if (!this.isInWater()) {
            super.moveEntityWithHeading(strafe, forward);
            return;
        }

        double dx = this.swimTargetX - this.posX;
        double dy = this.swimTargetY - this.posY;
        double dz = this.swimTargetZ - this.posZ;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length > 0.001D) {
            this.motionX += dx / length * 0.01D;
            this.motionY += dy / length * 0.01D;
            this.motionZ += dz / length * 0.01D;
            this.rotationYaw = (float) (Math.atan2(dz, dx) * 180.0D / Math.PI) - 90.0F;
            this.rotationYawHead = this.rotationYaw;
        }

        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.9D;
        this.motionY *= 0.9D;
        this.motionZ *= 0.9D;
        if (length <= 0.001D) {
            this.motionY -= 0.005D;
        }
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!this.worldObj.isRemote && !this.isInWater() && this.onGround && this.isCollidedVertically) {
            this.motionX += (this.rand.nextFloat() * 2.0F - 1.0F) * 0.05D;
            this.motionY = 0.4D;
            this.motionZ += (this.rand.nextFloat() * 2.0F - 1.0F) * 0.05D;
            this.onGround = false;
            this.playSound(this.getFlopSound(), 0.3F, 1.0F);
        }
    }

    @Override
    protected boolean canDespawn() {
        return !this.isFromBucket() && super.canDespawn();
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected float getSoundVolume(String sound) {
        return 0.4F;
    }

    protected String getFlopSound() {
        return "futuremite:entity.fish.flop";
    }

    @Override
    protected int getDropItemId() {
        return 0;
    }

    @Override
    protected void dropFewItems(boolean recentlyHitByPlayer, DamageSource damageSource) {
        ItemFood item = this.isBurning() ? this.getCookedFish() : null;
        if (item == null) {
            item = this.getRawFish();
        }
        this.dropItemStack(new ItemStack(item), 0.0F);
    }

    @Override
    public int getExperienceValue() {
        return 1 + this.rand.nextInt(3);
    }

    @Override
    public boolean onEntityRightClicked(EntityPlayer player, ItemStack heldStack) {
        if (heldStack != null && heldStack.getItem() == Item.bucketIronEmpty) {
            if (player.onServer()) {
                ItemStack fishBucket = new ItemStack(this.getFishBucket());
                this.writeBucketData(fishBucket);
                if (!player.inCreativeMode()) {
                    player.convertOneOfHeldItem(fishBucket);
                }
                player.worldObj.playSoundAtEntity(player, "futuremite:item.bucket.fill_fish", 1.0F, 1.0F);
                this.setDead();
            }
            return true;
        }
        return super.onEntityRightClicked(player, heldStack);
    }

    public boolean isFromBucket() {
        return this.dataWatcher.getWatchableObjectByte(DATA_FROM_BUCKET) != 0;
    }

    public void setFromBucket(boolean fromBucket) {
        this.dataWatcher.updateObject(DATA_FROM_BUCKET, (byte) (fromBucket ? 1 : 0));
    }

    protected void writeBucketData(ItemStack bucket) {
    }

    protected abstract ItemFishBucket getFishBucket();

    protected abstract ItemFood getRawFish();

    protected ItemFood getCookedFish() {
        return null;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setBoolean("FromBucket", this.isFromBucket());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.setFromBucket(nbt.getBoolean("FromBucket"));
    }

    protected void setSwimTarget(double x, double y, double z) {
        this.swimTargetX = x;
        this.swimTargetY = y;
        this.swimTargetZ = z;
    }

    protected boolean isAtSwimTarget() {
        double dx = this.swimTargetX - this.posX;
        double dy = this.swimTargetY - this.posY;
        double dz = this.swimTargetZ - this.posZ;
        return dx * dx + dy * dy + dz * dz < 1.0D;
    }

    private void chooseSwimTarget() {
        int x = MathHelper.floor_double(this.posX);
        int y = MathHelper.floor_double(this.posY);
        int z = MathHelper.floor_double(this.posZ);
        for (int attempt = 0; attempt < 10; attempt++) {
            int targetX = x + this.rand.nextInt(9) - 4;
            int targetY = y + this.rand.nextInt(5) - 2;
            int targetZ = z + this.rand.nextInt(9) - 4;
            if (this.worldObj.isWaterBlock(targetX, targetY, targetZ)) {
                this.setSwimTarget(targetX + 0.5D, targetY + 0.5D, targetZ + 0.5D);
                this.swimTargetTicks = 40 + this.rand.nextInt(60);
                return;
            }
        }
        this.setSwimTarget(this.posX, this.posY, this.posZ);
        this.swimTargetTicks = 20;
    }
}
