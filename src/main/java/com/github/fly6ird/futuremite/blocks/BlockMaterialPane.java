package com.github.fly6ird.futuremite.blocks;

import net.minecraft.BlockPane;
import net.minecraft.Material;

public class BlockMaterialPane extends BlockPane {
    public BlockMaterialPane(int id, String faceTexture, String edgeTexture, Material material, boolean canDropItself) {
        super(id, faceTexture, edgeTexture, material, canDropItself);
    }

    @Override
    public int getRenderBlockPass() {
        return this.blockMaterial == Material.glass ? 1 : 0;
    }

    @Override
    public boolean isSolid(boolean[] is_solid, int metadata) {
        return false;
    }

}
