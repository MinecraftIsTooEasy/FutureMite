package com.github.fly6ird.futuremite.tileentities;

import com.github.fly6ird.futuremite.blocks.BlockCampfire;
import com.github.fly6ird.futuremite.blocks.BlockHoneyHive;
import com.github.fly6ird.futuremite.entities.EntityBee;
import net.minecraft.Block;
import net.minecraft.EntityPlayer;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.ArrayList;
import java.util.List;

public final class TileEntityBeehive extends TileEntity {
    public static final int CAPACITY = 3;
    public static final int MAX_HONEY_LEVEL = 5;
    private static final int MIN_OCCUPATION_WITH_NECTAR = 2400;
    private static final int MIN_OCCUPATION_WITHOUT_NECTAR = 600;
    private final List<BeehiveOccupant> occupants = new ArrayList<>();
    private int honeyLevel;
    private int savedFlowerX;
    private int savedFlowerY;
    private int savedFlowerZ;
    private boolean hasSavedFlower;
    private boolean preserveBeesOnBlockBreak;

    @Override
    public void updateEntity() {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        if (this.isFireNearby()) {
            this.releaseAll(null, true, false);
            return;
        }
        if (this.occupants.isEmpty()) {
            return;
        }

        for (int index = this.occupants.size() - 1; index >= 0; index--) {
            BeehiveOccupant occupant = this.occupants.get(index);
            if (occupant.tick() && this.release(occupant, null, false, false)) {
                this.occupants.remove(index);
                this.markChanged();
            }
        }
        if (!this.occupants.isEmpty() && this.worldObj.rand.nextDouble() < 0.005D) {
            this.worldObj.playSound(this.xCoord + 0.5D, this.yCoord, this.zCoord + 0.5D,
                    "futuremite:block.beehive.work", 1.0F, 1.0F, false);
        }
    }

    public boolean addOccupant(EntityBee bee) {
        return this.addOccupant(bee, 0, bee.hasNectar() ? MIN_OCCUPATION_WITH_NECTAR
                : MIN_OCCUPATION_WITHOUT_NECTAR, true);
    }

    public boolean addOccupant(EntityBee bee, int ticksInHive, int minimumTicksInHive) {
        return this.addOccupant(bee, ticksInHive, minimumTicksInHive, true);
    }

    public boolean addOccupant(EntityBee bee, int ticksInHive, int minimumTicksInHive, boolean playEnterSound) {
        if (this.worldObj != null && this.worldObj.isRemote || this.isFull()) {
            return false;
        }
        bee.setHivePos(this.xCoord, this.yCoord, this.zCoord);
        bee.setPosition(this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D);
        if (bee.hasSavedFlowerPos() && (this.worldObj == null
                || !this.hasSavedFlower || this.worldObj.rand.nextBoolean())) {
            this.savedFlowerX = bee.getSavedFlowerX();
            this.savedFlowerY = bee.getSavedFlowerY();
            this.savedFlowerZ = bee.getSavedFlowerZ();
            this.hasSavedFlower = true;
        }
        NBTTagCompound entityData = new NBTTagCompound();
        bee.writeEntityToNBT(entityData);
        stripTransientBeeData(entityData);
        this.occupants.add(new BeehiveOccupant(entityData, ticksInHive, minimumTicksInHive));
        bee.setDead();
        if (playEnterSound && this.worldObj != null) {
            this.worldObj.playSound(this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D,
                    "futuremite:block.beehive.enter", 1.0F, 1.0F, false);
        }
        this.markChanged();
        return true;
    }

    public int getOccupantCount() {
        return this.occupants.size();
    }

    public boolean isEmpty() {
        return this.occupants.isEmpty();
    }

    public boolean isFull() {
        return this.occupants.size() >= CAPACITY;
    }

    public void preserveBeesOnBlockBreak() {
        this.preserveBeesOnBlockBreak = true;
    }

    public boolean shouldPreserveBeesOnBlockBreak() {
        return this.preserveBeesOnBlockBreak;
    }

    public int getHoneyLevel() {
        return this.honeyLevel;
    }

    public void setHoneyLevel(int level) {
        int clamped = Math.max(0, Math.min(MAX_HONEY_LEVEL, level));
        if (this.honeyLevel == clamped) {
            return;
        }
        this.honeyLevel = clamped;
        if (this.worldObj != null) {
            int metadata = this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord);
            int newMetadata = (metadata & 3) | (clamped > 0 ? 4 : 0);
            if (metadata != newMetadata) {
                this.worldObj.setBlockMetadataWithNotify(this.xCoord, this.yCoord, this.zCoord, newMetadata, 3);
            }
        }
        this.markChanged();
    }

    public void syncHoneyMetadata() {
        if (this.worldObj == null) {
            return;
        }
        int metadata = this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord);
        int syncedMetadata = (metadata & 3) | (this.honeyLevel > 0 ? 4 : 0);
        if (metadata != syncedMetadata) {
            this.worldObj.setBlockMetadataWithNotify(this.xCoord, this.yCoord, this.zCoord, syncedMetadata, 3);
        }
    }

    public int getFacingSide() {
        int metadata = this.worldObj == null ? this.blockMetadata : this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord);
        return BlockHoneyHive.getFrontSide(metadata);
    }

    public boolean isFireNearby() {
        if (this.worldObj == null) {
            return false;
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    Block block = this.worldObj.getBlock(this.xCoord + dx, this.yCoord + dy, this.zCoord + dz);
                    if (block == Block.fire) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isSmokey() {
        if (this.worldObj == null) {
            return false;
        }
        for (int distance = 1; distance <= 5; distance++) {
            Block below = this.worldObj.getBlock(this.xCoord, this.yCoord - distance, this.zCoord);
            if (below instanceof BlockCampfire campfire) {
                return campfire.getIsActive();
            }
            if (!this.worldObj.isAirBlock(this.xCoord, this.yCoord - distance, this.zCoord)) {
                return false;
            }
        }
        return false;
    }

    public void releaseAll(EntityPlayer player, boolean emergency, boolean anger) {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        boolean changed = false;
        for (int index = this.occupants.size() - 1; index >= 0; index--) {
            if (this.release(this.occupants.get(index), player, emergency, anger)) {
                this.occupants.remove(index);
                changed = true;
            }
        }
        if (changed) {
            this.markChanged();
        }
    }

    private boolean release(BeehiveOccupant occupant, EntityPlayer player, boolean emergency, boolean anger) {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return false;
        }
        if (!emergency && (!this.worldObj.isDaytime() || this.worldObj.isPrecipitating(true))) {
            return false;
        }

        int frontSide = this.getFacingSide();
        int[] direction = BlockHoneyHive.getSideOffset(frontSide);
        int exitX = this.xCoord + direction[0];
        int exitY = this.yCoord;
        int exitZ = this.zCoord + direction[2];
        Block exitBlock = this.worldObj.getBlock(exitX, exitY, exitZ);
        boolean exitBlocked = !this.worldObj.isAirBlock(exitX, exitY, exitZ)
                && exitBlock.getCollisionBoundsCombined(this.worldObj, exitX, exitY, exitZ, null, true) != null;
        if (!emergency && exitBlocked) {
            return false;
        }

        EntityBee bee = new EntityBee(this.worldObj);
        bee.readEntityFromNBT(occupant.getEntityData());
        bee.setHivePos(this.xCoord, this.yCoord, this.zCoord);
        if (this.hasSavedFlower && !bee.hasSavedFlowerPos() && this.worldObj.rand.nextFloat() < 0.9F) {
            bee.setSavedFlowerPos(this.savedFlowerX, this.savedFlowerY, this.savedFlowerZ);
        }
        if (!emergency && occupant.hasNectar()) {
            bee.dropOffNectar();
            int increase = this.worldObj.rand.nextInt(100) == 0 ? 2 : 1;
            this.setHoneyLevel(this.honeyLevel + increase);
        }
        double exitOffset = exitBlocked ? 0.0D : 0.55D + bee.width / 2.0D;
        bee.setPositionAndRotation(this.xCoord + 0.5D + direction[0] * exitOffset,
                this.yCoord + 0.5D - bee.height / 2.0D,
                this.zCoord + 0.5D + direction[2] * exitOffset, bee.rotationYaw, bee.rotationPitch);
        if (player != null && bee.getDistanceSqToEntity(player) <= 16.0D) {
            if (anger) {
                bee.setAngryTarget(player);
            } else {
                bee.setStayOutOfHiveTicks(400);
            }
        }

        boolean spawned = this.worldObj.spawnEntityInWorld(bee);
        if (spawned) {
            this.worldObj.playSound(this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D,
                    "futuremite:block.beehive.exit", 1.0F, 1.0F, false);
        }
        return spawned;
    }

    public void harvestHoney() {
        this.setHoneyLevel(0);
    }

    private void markChanged() {
        this.onInventoryChanged();
        if (this.worldObj != null) {
            this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        }
    }

    private static void stripTransientBeeData(NBTTagCompound entityData) {
        String[] tags = {
                "Air", "ArmorDropChances", "ArmorItems", "Brain", "CanPickUpLoot", "DeathTime",
                "FallDistance", "FallFlying", "Fire", "HandDropChances", "HandItems", "HurtByTimestamp",
                "HurtTime", "LeftHanded", "Motion", "NoGravity", "OnGround", "PortalCooldown", "Pos",
                "Rotation", "SleepingX", "SleepingY", "SleepingZ", "Passengers", "leash", "UUID",
                "UUIDMost", "UUIDLeast", "HiveX", "HiveY", "HiveZ", "TicksSincePollination",
                "StayOutOfHiveTicks", "CropsGrownSincePollination"
        };
        for (String tag : tags) {
            entityData.removeTag(tag);
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.honeyLevel = nbt.hasKey("HoneyLevel")
                ? Math.max(0, Math.min(MAX_HONEY_LEVEL, nbt.getInteger("HoneyLevel")))
                : (this.blockMetadata & 4) != 0 ? MAX_HONEY_LEVEL : 0;
        this.occupants.clear();
        this.hasSavedFlower = nbt.hasKey("FlowerX");
        if (this.hasSavedFlower) {
            this.savedFlowerX = nbt.getInteger("FlowerX");
            this.savedFlowerY = nbt.getInteger("FlowerY");
            this.savedFlowerZ = nbt.getInteger("FlowerZ");
        }
        NBTTagList list = nbt.getTagList("Bees");
        for (int index = 0; index < list.tagCount() && index < CAPACITY; index++) {
            NBTTagCompound entry = (NBTTagCompound) list.tagAt(index);
            this.occupants.add(new BeehiveOccupant(entry.getCompoundTag("Entity"),
                    entry.getInteger("TicksInHive"), entry.getInteger("MinimumTicksInHive")));
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setInteger("HoneyLevel", this.honeyLevel);
        if (this.hasSavedFlower) {
            nbt.setInteger("FlowerX", this.savedFlowerX);
            nbt.setInteger("FlowerY", this.savedFlowerY);
            nbt.setInteger("FlowerZ", this.savedFlowerZ);
        }
        NBTTagList list = new NBTTagList();
        for (BeehiveOccupant occupant : this.occupants) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setTag("Entity", occupant.getEntityData());
            entry.setInteger("TicksInHive", occupant.getTicksInHive());
            entry.setInteger("MinimumTicksInHive", occupant.getMinimumTicksInHive());
            list.appendTag(entry);
        }
        nbt.setTag("Bees", list);
    }
}
