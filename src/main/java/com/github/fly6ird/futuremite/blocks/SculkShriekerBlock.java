package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.tileentities.TileEntitySculkShrieker;
import net.minecraft.BlockConstants;
import net.minecraft.BlockContainer;
import net.minecraft.Entity;
import net.minecraft.EntityPlayer;
import net.minecraft.IBlockAccess;
import net.minecraft.Material;
import net.minecraft.TileEntity;
import net.minecraft.World;

/** Deep Dark shrieker backed by a persistent 90-tick response lifecycle. */
public final class SculkShriekerBlock extends BlockContainer {
    public SculkShriekerBlock(int id, String name) {
        super(id, Material.stone, new BlockConstants());
        this.setUnlocalizedName(name);
        this.setTextureName("sculk_shrieker_bottom");
        this.setHardness(1.5F);
        this.setResistance(6.0F);
        this.setStepSound(soundStoneFootstep);
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntitySculkShrieker();
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 4;
    }

    @Override
    public void onEntityWalking(World world, int x, int y, int z, Entity entity) {
        if (!world.isRemote && entity instanceof EntityPlayer player) {
            tryShriek(world, x, y, z, player);
        }
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, int oldBlockId, int oldMetadata) {
        TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
        if (!world.isRemote && tileEntity instanceof TileEntitySculkShrieker shrieker) {
            shrieker.respondNow();
        }
        super.breakBlock(world, x, y, z, oldBlockId, oldMetadata);
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        this.setBlockBoundsForCurrentThread(0.0D, 0.0D, 0.0D, 1.0D, 0.5D, 1.0D);
    }

    @Override
    public boolean isStandardFormCube(boolean[] isStandardFormCube, int metadata) {
        return false;
    }

    public static void tryShriek(World world, int x, int y, int z, EntityPlayer player) {
        TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
        if (tileEntity instanceof TileEntitySculkShrieker shrieker) {
            shrieker.tryShriek(player);
        }
    }
}
