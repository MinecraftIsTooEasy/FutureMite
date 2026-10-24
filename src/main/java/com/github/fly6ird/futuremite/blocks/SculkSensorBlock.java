package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import com.github.fly6ird.futuremite.tileentities.TileEntitySculkSensor;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockConstants;
import net.minecraft.BlockContainer;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.IBlockAccess;
import net.minecraft.Material;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.Random;

/** Sculk sensor phase and redstone behavior adapted to the 1.6.4 tick engine. */
public class SculkSensorBlock extends BlockContainer {
    private static final int INACTIVE = 0;
    private static final int ACTIVE = 1;
    private static final int COOLDOWN = 2;

    public SculkSensorBlock(int id, String name) {
        super(id, Material.stone, new BlockConstants().setNeverHidesAdjacentFaces().setNotAlwaysLegal());
        this.setUnlocalizedName(name);
        this.setTextureName("sculk_sensor_bottom");
        this.setHardness(1.5F);
        this.setResistance(6.0F);
        this.setStepSound(Block.soundStoneFootstep);
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntitySculkSensor();
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 16 && (metadata & 3) != 3;
    }

    @Override
    public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
        if (world.isRemote || !(entity instanceof EntityLivingBase) || entity instanceof EntityWarden) return;
        this.receiveVibration(world, x, y, z, (EntityLivingBase) entity, 0.0D, 1);
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (super.updateTick(world, x, y, z, random)) return true;
        int metadata = world.getBlockMetadata(x, y, z);
        int phase = metadata & 3;
        if (phase == ACTIVE) {
            setPhase(world, x, y, z, metadata, COOLDOWN);
            this.setPower(world, x, y, z, 0, this.getLastVibrationFrequency(world, x, y, z));
            world.scheduleBlockUpdate(x, y, z, this.blockID, 10);
            return true;
        }
        if (phase == COOLDOWN) {
            setPhase(world, x, y, z, metadata, INACTIVE);
            world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                    AncientCitySounds.SCULK_SENSOR_CLICKING_STOP.toString(),
                    1.0F, world.rand.nextFloat() * 0.2F + 0.8F);
            return true;
        }
        return false;
    }

    @Override
    public int isProvidingWeakPower(IBlockAccess access, int x, int y, int z, int side) {
        if ((access.getBlockMetadata(x, y, z) & 3) != ACTIVE) {
            return 0;
        }
        if (access instanceof World world) {
            TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
            if (tileEntity instanceof TileEntitySculkSensor sensor) {
                return sensor.getPower();
            }
        }
        return 15;
    }

    @Override
    public int isProvidingStrongPower(IBlockAccess access, int x, int y, int z, int side) {
        return side == 1 ? isProvidingWeakPower(access, x, y, z, side) : 0;
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World world, int x, int y, int z, int side) {
        return (world.getBlockMetadata(x, y, z) & 3) == ACTIVE
                ? this.getLastVibrationFrequency(world, x, y, z) : 0;
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        this.setBlockBoundsForCurrentThread(0.0D, 0.0D, 0.0D, 1.0D, 0.5D, 1.0D);
    }

    @Override
    public boolean isStandardFormCube(boolean[] isStandardFormCube, int metadata) {
        return false;
    }

    public int getActiveTicks() {
        return 30;
    }

    public int getListenerRadius() {
        return 8;
    }

    public boolean isInactive(int metadata) {
        return (metadata & 3) == INACTIVE;
    }

    public void receiveVibration(World world, int x, int y, int z, EntityLivingBase source,
                                 double distance, int frequency) {
        int metadata = world.getBlockMetadata(x, y, z);
        if (!this.isInactive(metadata) || source instanceof EntityWarden
                || !this.canReceiveVibration(world, x, y, z, frequency)) {
            return;
        }
        int power = Math.max(1, 15 - (int) Math.floor(15.0D / this.getListenerRadius() * distance));
        this.setPower(world, x, y, z, power, frequency);
        setPhase(world, x, y, z, metadata, ACTIVE);
        if (source instanceof EntityPlayer player) {
            notifyNearbyShriekers(world, x, y, z, player);
            notifyNearbyWardens(world, x, y, z, player);
        }
        world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                AncientCitySounds.SCULK_SENSOR_CLICKING.toString(),
                1.0F, world.rand.nextFloat() * 0.2F + 0.8F);
        world.scheduleBlockUpdate(x, y, z, this.blockID, this.getActiveTicks());
    }

    protected boolean canReceiveVibration(World world, int x, int y, int z, int frequency) {
        return true;
    }

    private void setPhase(World world, int x, int y, int z, int metadata, int phase) {
        world.setBlockMetadataWithNotify(x, y, z, (metadata & 12) | phase, 2);
        world.notifyBlocksOfNeighborChange(x, y, z, this.blockID);
        world.notifyBlocksOfNeighborChange(x, y - 1, z, this.blockID);
        world.markBlockForRenderUpdate(x, y, z);
    }

    private void setPower(World world, int x, int y, int z, int power, int frequency) {
        TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
        if (tileEntity instanceof TileEntitySculkSensor sensor) {
            sensor.setSignal(power, frequency);
        }
    }

    private int getLastVibrationFrequency(World world, int x, int y, int z) {
        TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
        return tileEntity instanceof TileEntitySculkSensor sensor
                ? sensor.getLastVibrationFrequency() : 0;
    }

    private static void notifyNearbyShriekers(World world, int x, int y, int z, EntityPlayer player) {
        int radius = 8;
        int radiusSquared = radius * radius;
        for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
            for (int offsetY = -radius; offsetY <= radius; ++offsetY) {
                for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
                    if (offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ > radiusSquared) {
                        continue;
                    }
                    int shriekerX = x + offsetX;
                    int shriekerY = y + offsetY;
                    int shriekerZ = z + offsetZ;
                    if (world.getBlockId(shriekerX, shriekerY, shriekerZ)
                            == Blocks.sculkShrieker.blockID) {
                        SculkShriekerBlock.tryShriek(world, shriekerX, shriekerY, shriekerZ, player);
                    }
                }
            }
        }
    }

    private static void notifyNearbyWardens(World world, int x, int y, int z, EntityPlayer player) {
        AxisAlignedBB area = AxisAlignedBB.getBoundingBox(
                x - 16.0D, y - 16.0D, z - 16.0D,
                x + 17.0D, y + 17.0D, z + 17.0D);
        for (Object value : world.getEntitiesWithinAABB(EntityWarden.class, area)) {
            EntityWarden warden = (EntityWarden) value;
            warden.hearVibration(player, x, y, z);
        }
    }
}
