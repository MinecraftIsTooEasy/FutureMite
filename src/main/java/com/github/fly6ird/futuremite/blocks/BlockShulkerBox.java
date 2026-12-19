package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.api.IFutureMITEPlayer;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.AxisAlignedBB;
import net.minecraft.BlockBreakInfo;
import net.minecraft.BlockConstants;
import net.minecraft.BlockDirectionalWithTileEntity;
import net.minecraft.Container;
import net.minecraft.Entity;
import net.minecraft.EntityItem;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumDirection;
import net.minecraft.EnumFace;
import net.minecraft.EnumFacing;
import net.minecraft.IBlockAccess;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.ArrayList;
import java.util.List;

public final class BlockShulkerBox extends BlockDirectionalWithTileEntity {

    private final String color;

    public BlockShulkerBox(int id, String name, String color) {
        super(id, Material.stone, new BlockConstants().setNeverHidesAdjacentFaces());
        this.color = color;
        setHardness(2.0F);
        setResistance(6.0F);
        setMaxStackSize(1);
        setStepSound(soundStoneFootstep);
        setTextureName("minecraft:" + name);
        setUnlocalizedName(name);
        setCreativeTab(FutureMITECreativeTabs.tabBlock);
    }

    public String getColor() {
        return color;
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntityShulkerBox();
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public boolean isStandardFormCube(boolean[] standard, int metadata) {
        return false;
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 6;
    }

    @Override
    public EnumDirection getDirectionFacing(int metadata) {
        return getDirectionFacingStandard6(metadata);
    }

    @Override
    public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
        return switch (direction) {
            case DOWN -> 0;
            case UP -> 1;
            case NORTH -> 2;
            case SOUTH -> 3;
            case WEST -> 4;
            case EAST -> 5;
        };
    }

    @Override
    public int getMetadataForPlacement(World world, int x, int y, int z, ItemStack stack, Entity entity,
                                       EnumFace face, float hitX, float hitY, float hitZ) {
        return face.ordinal();
    }

    @Override
    public boolean onBlockPlacedMITE(World world, int x, int y, int z, int metadata,
                                     Entity placer, boolean testOnly) {
        if (!testOnly && !world.isRemote && placer instanceof EntityPlayer player) {
            ItemStack stack = player.getHeldItemStack();
            TileEntityShulkerBox box = (TileEntityShulkerBox) world.getBlockTileEntity(x, y, z);
            box.loadFromItem(stack);
        }
        return true;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player,
                                     EnumFace face, float hitX, float hitY, float hitZ) {
        if (!world.isRemote) {
            TileEntityShulkerBox box = (TileEntityShulkerBox) world.getBlockTileEntity(x, y, z);
            if (!box.isClosed() || hasOpeningSpace(world, x, y, z)) {
                ((IFutureMITEPlayer) player).futureMITE$displayGUIShulkerBox(box);
            }
        }
        return true;
    }

    private boolean hasOpeningSpace(World world, int x, int y, int z) {
        AxisAlignedBB swept = getLidBounds(EnumFacing.getFront(world.getBlockMetadata(x, y, z)), 0.5F)
                .offset(x, y, z).contract(0.000001, 0.000001, 0.000001);
        List<AxisAlignedBB> collisions = new ArrayList<>();
        for (int bx = (int) Math.floor(swept.minX); bx <= Math.floor(swept.maxX); bx++) {
            for (int by = (int) Math.floor(swept.minY); by <= Math.floor(swept.maxY); by++) {
                for (int bz = (int) Math.floor(swept.minZ); bz <= Math.floor(swept.maxZ); bz++) {
                    if (bx == x && by == y && bz == z) {
                        continue;
                    }
                    if (world.getBlock(bx, by, bz) != null) {
                        world.getBlock(bx, by, bz).addCollidingBoundsToList(world, bx, by, bz,
                                swept, collisions, null);
                    }
                }
            }
        }
        return collisions.isEmpty();
    }

    public static AxisAlignedBB getLidBounds(EnumFacing facing, float extension) {
        return switch (facing) {
            case DOWN -> AxisAlignedBB.getBoundingBox(0, -extension, 0, 1, 0, 1);
            case UP -> AxisAlignedBB.getBoundingBox(0, 1, 0, 1, 1 + extension, 1);
            case NORTH -> AxisAlignedBB.getBoundingBox(0, 0, -extension, 1, 1, 0);
            case SOUTH -> AxisAlignedBB.getBoundingBox(0, 0, 1, 1, 1, 1 + extension);
            case WEST -> AxisAlignedBB.getBoundingBox(-extension, 0, 0, 0, 1, 1);
            case EAST -> AxisAlignedBB.getBoundingBox(1, 0, 0, 1 + extension, 1, 1);
        };
    }

    @Override
    public Object getCollisionBounds(World world, int x, int y, int z, Entity entity) {
        TileEntityShulkerBox box = (TileEntityShulkerBox) world.getBlockTileEntity(x, y, z);
        float extension = box == null ? 0 : box.getProgress(1.0F) * 0.5F;
        EnumFacing facing = EnumFacing.getFront(world.getBlockMetadata(x, y, z));
        return AxisAlignedBB.getBoundingBox(x + Math.min(0, facing.getFrontOffsetX() * extension),
                y + Math.min(0, facing.getFrontOffsetY() * extension),
                z + Math.min(0, facing.getFrontOffsetZ() * extension),
                x + 1 + Math.max(0, facing.getFrontOffsetX() * extension),
                y + 1 + Math.max(0, facing.getFrontOffsetY() * extension),
                z + 1 + Math.max(0, facing.getFrontOffsetZ() * extension));
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        TileEntity tile = access.getBlockTileEntity(x, y, z);
        float extension = tile instanceof TileEntityShulkerBox box ? box.getProgress(1.0F) * 0.5F : 0;
        EnumFacing facing = EnumFacing.getFront(access.getBlockMetadata(x, y, z));
        setBlockBoundsForCurrentThread(Math.min(0, facing.getFrontOffsetX() * extension),
                Math.min(0, facing.getFrontOffsetY() * extension),
                Math.min(0, facing.getFrontOffsetZ() * extension),
                1 + Math.max(0, facing.getFrontOffsetX() * extension),
                1 + Math.max(0, facing.getFrontOffsetY() * extension),
                1 + Math.max(0, facing.getFrontOffsetZ() * extension));
    }

    @Override
    public void onBlockAboutToBeBroken(BlockBreakInfo info) {
        if (info.tile_entity instanceof TileEntityShulkerBox box
                && info.responsible_entity instanceof EntityPlayer player && player.capabilities.isCreativeMode) {
            box.dropOnRemoval = !box.isEmpty();
        }
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, int oldId, int oldMetadata) {
        if (!world.isRemote && world.getBlockTileEntity(x, y, z) instanceof TileEntityShulkerBox box
                && box.dropOnRemoval) {
            EntityItem dropped = new EntityItem(world, x + 0.5D, y + 0.5D, z + 0.5D, box.createItemStack(this));
            dropped.delayBeforeCanPickup = 10;
            world.spawnEntityInWorld(dropped);
            world.func_96440_m(x, y, z, oldId);
        }
        super.breakBlock(world, x, y, z, oldId, oldMetadata);
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        // breakBlock owns the single NBT-bearing drop, including creative/explosion destruction.
        return 0;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World world, int x, int y, int z, int side) {
        return Container.calcRedstoneFromInventory((TileEntityShulkerBox) world.getBlockTileEntity(x, y, z));
    }

    @Override
    public int getMobilityFlag() {
        return 2;
    }
}
