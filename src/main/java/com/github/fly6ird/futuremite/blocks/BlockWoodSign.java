package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.sound.StepSoundHangingSign;
import com.github.fly6ird.futuremite.tileentities.TileEntityWoodSign;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockFence;
import net.minecraft.BlockSign;
import net.minecraft.BlockBreakInfo;
import net.minecraft.Item;
import net.minecraft.IBlockAccess;
import net.minecraft.World;
import net.minecraft.EnumFace;
import net.minecraft.Entity;
import net.minecraft.Icon;
import net.minecraft.ItemStack;
import net.minecraft.Raycast;
import net.minecraft.RaycastCollision;
import net.minecraft.Vec3;

public final class BlockWoodSign extends BlockSign {

    private final String woodName;
    private final boolean freestanding;
    private final boolean hangingSign;
    private final boolean attachedChains;
    private Item signItem;

    public BlockWoodSign(int id, String woodName, boolean freestanding, boolean hangingSign) {
        this(id, woodName, freestanding, hangingSign, false);
    }

    public BlockWoodSign(int id, String woodName, boolean freestanding, boolean hangingSign,
                         boolean attachedChains) {
        super(id, TileEntityWoodSign.class, freestanding);
        this.woodName = woodName;
        this.freestanding = freestanding;
        this.hangingSign = hangingSign;
        this.attachedChains = attachedChains;
        this.setHardness(1.0F);
        this.setStepSound(hangingSign ? StepSoundHangingSign.INSTANCE : soundWoodFootstep);
        this.setUnlocalizedName(woodName + (hangingSign ? "_hanging_sign" : "_sign"));
    }

    public String getWoodName() {
        return this.woodName;
    }

    public boolean isHangingSign() {
        return this.hangingSign;
    }

    public boolean isWallSign() {
        return !this.freestanding;
    }

    private boolean isCeilingHangingSign() {
        return this.hangingSign && this.freestanding;
    }

    public boolean hasAttachedChains() {
        return attachedChains;
    }

    @Override
    public EnumFace getFaceMountedTo(int metadata) {
        return this.isCeilingHangingSign() ? EnumFace.BOTTOM : super.getFaceMountedTo(metadata);
    }

    @Override
    public int getMetadataForPlacement(World world, int x, int y, int z, ItemStack stack,
                                       Entity entity, EnumFace face,
                                       float offsetX, float offsetY, float offsetZ) {
        if (!hangingSign) {
            return super.getMetadataForPlacement(world, x, y, z, stack, entity, face,
                    offsetX, offsetY, offsetZ);
        }
        int rotation = (entity.getRotationYawAsSixteenths() + 8) & 15;
        if (freestanding) {
            return attachedChains ? rotation : ((rotation + 2) / 4 * 4) & 15;
        }
        // WallHangingSignBlock: board axis is perpendicular to the clicked support axis.
        if (face == EnumFace.WEST || face == EnumFace.EAST) {
            return rotation < 4 || rotation >= 12 ? 3 : 2;
        }
        return rotation < 8 ? 4 : 5;
    }

    @Override
    public boolean canMountToBlock(int metadata, Block neighbor, int neighborMetadata, EnumFace face) {
        if (!hangingSign) {
            return super.canMountToBlock(metadata, neighbor, neighborMetadata, face);
        }
        return neighbor.isFaceFlatAndSolid(neighborMetadata, face)
                || freestanding && (neighbor instanceof BlockFence || neighbor instanceof BlockWoodSign
                || neighbor instanceof BlockChain && (neighborMetadata & 12) == 0);
    }

    @Override
    public boolean isLegalAt(World world, int x, int y, int z, int metadata) {
        if (!hangingSign || freestanding) {
            return super.isLegalAt(world, x, y, z, metadata);
        }
        boolean alongX = metadata < 4;
        return supportsWallSign(world, x, y, z, alongX ? -1 : 0, alongX ? 0 : -1, metadata)
                || supportsWallSign(world, x, y, z, alongX ? 1 : 0, alongX ? 0 : 1, metadata);
    }

    private boolean supportsWallSign(World world, int x, int y, int z, int dx, int dz, int metadata) {
        Block support = world.getBlock(x + dx, y, z + dz);
        if (support == null) {
            return false;
        }
        int supportMetadata = world.getBlockMetadata(x + dx, y, z + dz);
        if (support instanceof BlockWoodSign sign && sign.hangingSign && sign.isWallSign()) {
            return (metadata < 4) == (supportMetadata < 4);
        }
        EnumFace face = dx < 0 ? EnumFace.EAST : dx > 0 ? EnumFace.WEST
                : dz < 0 ? EnumFace.SOUTH : EnumFace.NORTH;
        return support.isFaceFlatAndSolid(supportMetadata, face);
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        if (!hangingSign) {
            super.setBlockBoundsBasedOnStateAndNeighbors(access, x, y, z);
            return;
        }
        int metadata = access.getBlockMetadata(x, y, z);
        if (isWallSign()) {
            boolean northSouth = metadata < 4;
            setBlockBoundsForCurrentThread(northSouth ? 0 : 0.375, 0, northSouth ? 0.375 : 0,
                    northSouth ? 1 : 0.625, 1, northSouth ? 0.625 : 1);
        } else if (metadata == 0 || metadata == 8) {
            setBlockBoundsForCurrentThread(0.0625, 0, 0.4375, 0.9375, 0.625, 0.5625);
        } else if (metadata == 4 || metadata == 12) {
            setBlockBoundsForCurrentThread(0.4375, 0, 0.0625, 0.5625, 0.625, 0.9375);
        } else {
            setBlockBoundsForCurrentThread(0.1875, 0, 0.1875, 0.8125, 1, 0.8125);
        }
    }

    @Override
    public Object getCollisionBounds(World world, int x, int y, int z, Entity entity) {
        if (!hangingSign || freestanding) {
            return null;
        }
        return world.getBlockMetadata(x, y, z) < 4
                ? AxisAlignedBB.getBoundingBox(x, y + 0.875, z + 0.375, x + 1, y + 1, z + 0.625)
                : AxisAlignedBB.getBoundingBox(x + 0.375, y + 0.875, z, x + 0.625, y + 1, z + 1);
    }

    @Override
    public RaycastCollision tryRaycastVsBlock(Raycast raycast, int x, int y, int z, Vec3 origin, Vec3 limit) {
        if (!hangingSign || freestanding) {
            return super.tryRaycastVsBlock(raycast, x, y, z, origin, limit);
        }
        // Vanilla WallHangingSignBlock shape: support plank plus the thin board, not their bounding union.
        boolean alongX = raycast.getWorld().getBlockMetadata(x, y, z) < 4;
        AxisAlignedBB plank = alongX ? AxisAlignedBB.getBoundingBox(0, 0.875, 0.375, 1, 1, 0.625)
                : AxisAlignedBB.getBoundingBox(0.375, 0.875, 0, 0.625, 1, 1);
        AxisAlignedBB board = alongX ? AxisAlignedBB.getBoundingBox(0.0625, 0, 0.4375, 0.9375, 0.625, 0.5625)
                : AxisAlignedBB.getBoundingBox(0.4375, 0, 0.0625, 0.5625, 0.625, 0.9375);
        return Raycast.getShortestRaycastCollision(new RaycastCollision[]{
                tryRaycastVsBlock(raycast, x, y, z, origin, limit, plank),
                tryRaycastVsBlock(raycast, x, y, z, origin, limit, board)});
    }

    @Override
    public Icon getIcon(int side, int metadata) {
        int woodMetadata = switch (woodName) {
            case "spruce" -> 1;
            case "birch" -> 2;
            case "jungle" -> 3;
            default -> 0;
        };
        return Block.planks.getIcon(side, woodMetadata);
    }

    public void setSignItem(Item signItem) {
        this.signItem = signItem;
    }

    @Override
    public int idPicked(World world, int x, int y, int z) {
        return signItem.itemID;
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        return dropBlockAsEntityItem(info, signItem);
    }
}
