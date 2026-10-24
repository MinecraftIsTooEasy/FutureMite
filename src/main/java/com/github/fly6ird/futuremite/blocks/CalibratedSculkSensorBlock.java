package com.github.fly6ird.futuremite.blocks;


import net.minecraft.Entity;
import net.minecraft.EnumDirection;
import net.minecraft.EnumFace;
import net.minecraft.IBlockAccess;
import net.minecraft.ItemStack;
import net.minecraft.World;

/** Sculk sensor variant with the modern facing, timing, and output-side rules. */
public final class CalibratedSculkSensorBlock extends SculkSensorBlock {

    public CalibratedSculkSensorBlock(int id, String name) {
        super(id, name);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 16 && (metadata & 3) != 3;
    }

    @Override
    public int getMetadataForPlacement(World world, int x, int y, int z, ItemStack itemStack,
                                       Entity entity, EnumFace face,
                                       float offsetX, float offsetY, float offsetZ) {
        EnumDirection direction = entity == null ? EnumDirection.NORTH : entity.getDirectionFromYaw();
        return this.getMetadataForDirectionFacing(0, direction);
    }

    @Override
    public EnumDirection getDirectionFacing(int metadata) {
        return switch ((metadata >> 2) & 3) {
            case 1 -> EnumDirection.EAST;
            case 2 -> EnumDirection.SOUTH;
            case 3 -> EnumDirection.WEST;
            default -> EnumDirection.NORTH;
        };
    }

    @Override
    public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
        int facing = direction == EnumDirection.EAST ? 1
                : direction == EnumDirection.SOUTH ? 2
                : direction == EnumDirection.WEST ? 3
                : direction == EnumDirection.NORTH ? 0 : -1;
        return facing < 0 ? -1 : (metadata & 3) | facing << 2;
    }

    @Override
    public int isProvidingWeakPower(IBlockAccess access, int x, int y, int z, int side) {
        if (side == sideForFacing(this.getDirectionFacing(access.getBlockMetadata(x, y, z)))) {
            return 0;
        }
        return super.isProvidingWeakPower(access, x, y, z, side);
    }

    @Override
    public int getActiveTicks() {
        return 10;
    }

    @Override
    public int getListenerRadius() {
        return 16;
    }

    @Override
    protected boolean canReceiveVibration(World world, int x, int y, int z, int frequency) {
        int signal = this.getBackSignal(world, x, y, z,
                this.getDirectionFacing(world.getBlockMetadata(x, y, z)));
        return signal == 0 || signal == frequency;
    }

    private static int sideForFacing(EnumDirection direction) {
        if (direction == EnumDirection.NORTH) return 2;
        if (direction == EnumDirection.SOUTH) return 3;
        if (direction == EnumDirection.WEST) return 4;
        return 5;
    }

    private int getBackSignal(World world, int x, int y, int z, EnumDirection facing) {
        if (facing == EnumDirection.NORTH) return world.getIndirectPowerLevelTo(x, y, z + 1, 3);
        if (facing == EnumDirection.SOUTH) return world.getIndirectPowerLevelTo(x, y, z - 1, 2);
        if (facing == EnumDirection.WEST) return world.getIndirectPowerLevelTo(x + 1, y, z, 5);
        return world.getIndirectPowerLevelTo(x - 1, y, z, 4);
    }
}
