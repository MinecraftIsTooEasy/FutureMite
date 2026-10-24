package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Block;
import net.minecraft.BlockConstants;
import net.minecraft.Material;

public class BlockNonOccluding extends Block {
    public BlockNonOccluding(int id, Material material) {
        super(id, material, new BlockConstants().setNeverHidesAdjacentFaces());
    }
}
