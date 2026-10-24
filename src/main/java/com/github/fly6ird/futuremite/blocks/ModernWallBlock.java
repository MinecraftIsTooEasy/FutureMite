package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Block;
import net.minecraft.BlockWall;
import net.minecraft.Icon;
import net.minecraft.IBlockAccess;

/** Connection and collision behavior for a modern wall block. */
public final class ModernWallBlock extends BlockWall {
    private final Block modelBlock;

    public ModernWallBlock(int id, String name, Block modelBlock, String fallbackTexture) {
        super(id, modelBlock);
        this.modelBlock = modelBlock;
        this.setUnlocalizedName(name);
        this.setTextureName(fallbackTexture);
        this.setResistance(6.0F);
    }

    @Override
    public int getBlockSubtypeUnchecked(int metadata) {
        return 0;
    }

    @Override
    public Icon getIcon(int side, int metadata) {
        return this.modelBlock.getIcon(side, this.modelBlock.getBlockSubtypeUnchecked(0));
    }

    @Override
    public boolean canConnectWallTo(IBlockAccess blockAccess, int x, int y, int z) {
        Block neighbor = blockAccess.getBlock(x, y, z);
        return neighbor instanceof ModernWallBlock || neighbor != null && neighbor.connectsWithFence();
    }
}
