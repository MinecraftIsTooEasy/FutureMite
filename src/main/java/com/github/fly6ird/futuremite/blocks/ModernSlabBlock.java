package com.github.fly6ird.futuremite.blocks;

import moddedmite.rustedironcore.api.block.SlabBlock;
import moddedmite.rustedironcore.api.util.IdUtilExtra;
import net.minecraft.Block;
import net.minecraft.EnumFace;
import net.minecraft.IBlockAccess;
import net.minecraft.Material;

/** Collision and placement behavior for a modern single slab block. */
public final class ModernSlabBlock extends SlabBlock {
    private static final int GROUP = IdUtilExtra.getNextSlabGroup();

    public ModernSlabBlock(int id, String name, Block modelBlock, String fallbackTexture) {
        super(id, Material.stone, modelBlock);
        this.setUnlocalizedName(name);
        this.setTextureName(fallbackTexture);
        this.setHardness(2.0F);
        this.setResistance(6.0F);
        this.setStepSound(modelBlock.stepSound);
    }

    @Override
    public int getGroup() {
        return GROUP;
    }

    @Override
    public String[] getTypes() {
        return new String[]{"normal"};
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 16;
    }

    @Override
    public int getBlockSubtypeUnchecked(int metadata) {
        return 0;
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess blockAccess, int x, int y, int z) {
        if ((blockAccess.getBlockMetadata(x, y, z) & 4) != 0) {
            this.setBlockBoundsForCurrentThread(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
        } else {
            super.setBlockBoundsBasedOnStateAndNeighbors(blockAccess, x, y, z);
        }
    }

    @Override
    public boolean isFaceFlatAndSolid(int metadata, EnumFace face) {
        if ((metadata & 4) != 0) {
            return true;
        }
        return super.isFaceFlatAndSolid(metadata, face);
    }
}
