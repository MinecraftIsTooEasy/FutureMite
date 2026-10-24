package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Block;

public class BlockModWoodSlab extends BlockSingleTypeSlab {
    public BlockModWoodSlab(int id, Block block, int metadata) {
        super(id, block.blockMaterial, block, metadata);
    }

    @Override
    public float getBlockHardness(int metadata) {
        return 0.4F;
    }
}
