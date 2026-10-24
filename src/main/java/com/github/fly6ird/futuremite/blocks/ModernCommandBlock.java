package com.github.fly6ird.futuremite.blocks;

import net.minecraft.BlockConstants;
import net.minecraft.BlockDirectional;
import net.minecraft.EnumDirection;
import net.minecraft.Material;

/** Directional command block using the modern front/back/side model contract. */
public final class ModernCommandBlock extends BlockDirectional {
    public ModernCommandBlock(int id, String name) {
        super(id, Material.stone, new BlockConstants());
        this.setUnlocalizedName(name);
        this.setTextureName(name + "_side");
        this.setHardness(-1.0F);
        this.setResistance(3600000.0F);
        this.setStepSound(soundStoneFootstep);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 16;
    }

    @Override
    public EnumDirection getDirectionFacing(int metadata) {
        return this.getDirectionFacingStandard6(metadata & 7);
    }

    @Override
    public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
        return (metadata & 8) | switch (direction) {
            case DOWN -> 0;
            case UP -> 1;
            case NORTH -> 2;
            case SOUTH -> 3;
            case WEST -> 4;
            case EAST -> 5;
        };
    }
}
