package com.github.fly6ird.futuremite.blocks;

import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockConstants;
import net.minecraft.Entity;
import net.minecraft.EnumFace;
import net.minecraft.IBlockAccess;
import net.minecraft.Material;
import net.minecraft.World;

import java.util.ArrayList;
import java.util.List;

/** Attached sculk veneer; multipart JSON supplies the visible faces. */
public final class SculkVeinBlock extends Block {
    private static final double FACE_THICKNESS = 1.0D / 16.0D;

    public SculkVeinBlock(int id, String name) {
        super(id, Material.plants, new BlockConstants().setNeverHidesAdjacentFaces().setNotAlwaysLegal());
        this.setUnlocalizedName(name);
        this.setTextureName("sculk_vein");
        this.setHardness(0.2F);
        this.setResistance(0.2F);
        this.setStepSound(soundGrassFootstep);
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        double minX = 1.0D;
        double minY = 1.0D;
        double minZ = 1.0D;
        double maxX = 0.0D;
        double maxY = 0.0D;
        double maxZ = 0.0D;

        if (isAttachedTo(access, x, y, z, EnumFace.NORTH)) {
            minX = 0.0D;
            minY = 0.0D;
            minZ = 0.0D;
            maxX = 1.0D;
            maxY = 1.0D;
            maxZ = Math.max(maxZ, FACE_THICKNESS);
        }
        if (isAttachedTo(access, x, y, z, EnumFace.SOUTH)) {
            minX = 0.0D;
            minY = 0.0D;
            minZ = Math.min(minZ, 1.0D - FACE_THICKNESS);
            maxX = 1.0D;
            maxY = 1.0D;
            maxZ = 1.0D;
        }
        if (isAttachedTo(access, x, y, z, EnumFace.WEST)) {
            minX = 0.0D;
            minY = 0.0D;
            minZ = 0.0D;
            maxX = Math.max(maxX, FACE_THICKNESS);
            maxY = 1.0D;
            maxZ = 1.0D;
        }
        if (isAttachedTo(access, x, y, z, EnumFace.EAST)) {
            minX = Math.min(minX, 1.0D - FACE_THICKNESS);
            minY = 0.0D;
            minZ = 0.0D;
            maxX = 1.0D;
            maxY = 1.0D;
            maxZ = 1.0D;
        }
        if (isAttachedTo(access, x, y, z, EnumFace.BOTTOM)) {
            minX = 0.0D;
            minY = 0.0D;
            minZ = 0.0D;
            maxX = 1.0D;
            maxY = Math.max(maxY, FACE_THICKNESS);
            maxZ = 1.0D;
        }
        if (isAttachedTo(access, x, y, z, EnumFace.TOP)) {
            minX = 0.0D;
            minY = Math.min(minY, 1.0D - FACE_THICKNESS);
            minZ = 0.0D;
            maxX = 1.0D;
            maxY = 1.0D;
            maxZ = 1.0D;
        }

        if (minX > maxX || minY > maxY || minZ > maxZ) {
            this.setBlockBoundsForCurrentThread(0.5D, 0.5D, 0.5D, 0.5D, 0.5D, 0.5D);
        } else {
            this.setBlockBoundsForCurrentThread(minX, minY, minZ, maxX, maxY, maxZ);
        }
    }

    public static boolean isAttachedTo(IBlockAccess access, int x, int y, int z, EnumFace face) {
        int supportX = face.getNeighborX(x);
        int supportY = face.getNeighborY(y);
        int supportZ = face.getNeighborZ(z);
        int supportId = access.getBlockId(supportX, supportY, supportZ);
        Block support = supportId == 0 ? null : Block.blocksList[supportId];
        return support != null && support.isFaceFlatAndSolid(
                access.getBlockMetadata(supportX, supportY, supportZ), face.getOpposite());
    }

    private AxisAlignedBB[] getAttachedBounds(IBlockAccess access, int x, int y, int z) {
        List<AxisAlignedBB> bounds = new ArrayList<>(6);
        if (isAttachedTo(access, x, y, z, EnumFace.NORTH)) {
            bounds.add(Block.getBoundingBoxFromPool(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, FACE_THICKNESS));
        }
        if (isAttachedTo(access, x, y, z, EnumFace.SOUTH)) {
            bounds.add(Block.getBoundingBoxFromPool(
                    0.0D, 0.0D, 1.0D - FACE_THICKNESS, 1.0D, 1.0D, 1.0D));
        }
        if (isAttachedTo(access, x, y, z, EnumFace.WEST)) {
            bounds.add(Block.getBoundingBoxFromPool(0.0D, 0.0D, 0.0D, FACE_THICKNESS, 1.0D, 1.0D));
        }
        if (isAttachedTo(access, x, y, z, EnumFace.EAST)) {
            bounds.add(Block.getBoundingBoxFromPool(
                    1.0D - FACE_THICKNESS, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D));
        }
        if (isAttachedTo(access, x, y, z, EnumFace.BOTTOM)) {
            bounds.add(Block.getBoundingBoxFromPool(0.0D, 0.0D, 0.0D, 1.0D, FACE_THICKNESS, 1.0D));
        }
        if (isAttachedTo(access, x, y, z, EnumFace.TOP)) {
            bounds.add(Block.getBoundingBoxFromPool(
                    0.0D, 1.0D - FACE_THICKNESS, 0.0D, 1.0D, 1.0D, 1.0D));
        }
        return bounds.toArray(AxisAlignedBB[]::new);
    }

    @Override
    public boolean isLegalAt(World world, int x, int y, int z, int metadata) {
        for (EnumFace face : EnumFace.values()) {
            if (isAttachedTo(world, x, y, z, face)) return true;
        }
        return false;
    }

    @Override
    public Object getCollisionBounds(World world, int x, int y, int z, Entity entity) {
        return entity == null ? this.getAttachedBounds(world, x, y, z) : null;
    }

    @Override
    public boolean isStandardFormCube(boolean[] isStandardFormCube, int metadata) {
        return false;
    }

    @Override
    public boolean isSolid(boolean[] isSolid, int metadata) {
        return false;
    }
}
