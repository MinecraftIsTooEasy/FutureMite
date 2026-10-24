package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Material;

/** Structure block whose metadata selects the modern mode model. */
public final class ModernStructureBlock extends BlockSingleTexture {
    public ModernStructureBlock(int id, String name) {
        super(id, Material.stone);
        this.setUnlocalizedName(name);
        this.setTextureName(name);
        this.setHardness(1.5F);
        this.setResistance(6.0F);
        this.setStepSound(soundStoneFootstep);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 4;
    }
}
