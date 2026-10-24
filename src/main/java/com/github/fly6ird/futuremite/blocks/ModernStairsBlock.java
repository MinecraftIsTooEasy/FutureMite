package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Block;
import net.minecraft.BlockStairs;

/** Collision and placement behavior for a modern stairs block. */
public final class ModernStairsBlock extends BlockStairs {
    public ModernStairsBlock(int id, String name, Block modelBlock, String fallbackTexture) {
        super(id, modelBlock, 0);
        this.setUnlocalizedName(name);
        this.setTextureName(fallbackTexture);
        this.setResistance(6.0F);
    }
}
