package com.github.fly6ird.futuremite.tileentities;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import com.github.fly6ird.futuremite.ancientcity.world.WardenWarningData;
import net.minecraft.EntityPlayer;
import net.minecraft.NBTTagCompound;
import net.minecraft.TileEntity;
import net.minecraft.World;

/** Server-side shrieking lifecycle and response state. */
public final class TileEntitySculkShrieker extends TileEntity {
    private static final int SHRIEKING_TICKS = 90;
    private static final int CAN_SUMMON_BIT = 1;
    private static final int SHRIEKING_BIT = 2;

    private int shriekingTicks;
    private int warningLevel;

    public void tryShriek(EntityPlayer player) {
        if (this.worldObj == null || this.worldObj.isRemote || player == null || this.isShrieking()) {
            return;
        }

        int warning = 0;
        if (this.canRespond()) {
            warning = WardenWarningData.tryWarn(
                    this.worldObj, this.xCoord, this.yCoord, this.zCoord, player);
            if (warning < 0) {
                return;
            }
        }
        this.warningLevel = warning;
        this.shriekingTicks = SHRIEKING_TICKS;
        this.setShriekingState(true);
        this.worldObj.playSoundEffect(
                this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D,
                AncientCitySounds.SCULK_SHRIEKER_SHRIEK.toString(), 2.0F, 1.0F);
        this.onInventoryChanged();
    }

    public boolean isShrieking() {
        return this.shriekingTicks > 0
                || this.worldObj != null && (this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord)
                & SHRIEKING_BIT) != 0;
    }

    public void respondNow() {
        if (this.shriekingTicks <= 0 && this.warningLevel <= 0) {
            return;
        }
        this.shriekingTicks = 0;
        this.setShriekingState(false);
        if (this.canRespond() && this.warningLevel > 0) {
            boolean summoned = this.warningLevel >= 4 && this.trySummonWarden();
            if (!summoned) {
                this.playWardenReplySound();
            }
            EntityWarden.applyDarknessAround(
                    this.worldObj, this.xCoord + 0.5D, this.yCoord + 0.5D, this.zCoord + 0.5D, 40.0D);
        }
        this.warningLevel = 0;
        this.onInventoryChanged();
    }

    @Override
    public void updateEntity() {
        if (this.worldObj == null || this.worldObj.isRemote || this.shriekingTicks <= 0) {
            return;
        }
        if (--this.shriekingTicks == 0) {
            this.respondNow();
        }
    }

    private boolean canRespond() {
        return this.worldObj != null
                && this.worldObj.difficultySetting != 0
                && (this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord) & CAN_SUMMON_BIT) != 0;
    }

    private boolean trySummonWarden() {
        for (int attempt = 0; attempt < 20; ++attempt) {
            int spawnX = this.xCoord + this.worldObj.rand.nextInt(11) - 5;
            int spawnZ = this.zCoord + this.worldObj.rand.nextInt(11) - 5;
            for (int groundY = this.yCoord + 5; groundY >= this.yCoord - 7; --groundY) {
                if (!this.worldObj.isBlockTopFlatAndSolid(spawnX, groundY, spawnZ)
                        || !this.worldObj.isAirBlock(spawnX, groundY + 1, spawnZ)) {
                    continue;
                }
                EntityWarden warden = new EntityWarden(
                        this.worldObj, spawnX + 0.5D, groundY + 1.0D, spawnZ + 0.5D);
                if (!this.worldObj.checkNoEntityCollision(warden.boundingBox)
                        || !this.worldObj.getCollidingBoundingBoxes(warden, warden.boundingBox).isEmpty()) {
                    continue;
                }
                warden.startEmerging();
                warden.refreshDespawnCounter(-9600);
                if (this.worldObj.spawnEntityInWorld(warden)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void playWardenReplySound() {
        String sound = switch (this.warningLevel) {
            case 1 -> AncientCitySounds.WARDEN_NEARBY_CLOSE.toString();
            case 2 -> AncientCitySounds.WARDEN_NEARBY_CLOSER.toString();
            case 3 -> AncientCitySounds.WARDEN_NEARBY_CLOSEST.toString();
            default -> AncientCitySounds.WARDEN_LISTENING_ANGRY.toString();
        };
        int soundX = this.xCoord + this.worldObj.rand.nextInt(21) - 10;
        int soundY = this.yCoord + this.worldObj.rand.nextInt(21) - 10;
        int soundZ = this.zCoord + this.worldObj.rand.nextInt(21) - 10;
        this.worldObj.playSoundEffect(soundX, soundY, soundZ, sound, 5.0F, 1.0F);
    }

    private void setShriekingState(boolean shrieking) {
        if (this.worldObj == null
                || this.worldObj.getBlockId(this.xCoord, this.yCoord, this.zCoord)
                != Blocks.sculkShrieker.blockID) {
            return;
        }
        int metadata = this.worldObj.getBlockMetadata(this.xCoord, this.yCoord, this.zCoord);
        int updated = shrieking ? metadata | SHRIEKING_BIT : metadata & ~SHRIEKING_BIT;
        if (metadata != updated) {
            this.worldObj.setBlockMetadataWithNotify(this.xCoord, this.yCoord, this.zCoord, updated, 2);
            this.worldObj.markBlockForRenderUpdate(this.xCoord, this.yCoord, this.zCoord);
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.shriekingTicks = Math.max(0, nbt.getInteger("ShriekingTicks"));
        this.warningLevel = Math.max(0, Math.min(4, nbt.getInteger("WarningLevel")));
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setInteger("ShriekingTicks", this.shriekingTicks);
        nbt.setInteger("WarningLevel", this.warningLevel);
    }
}
