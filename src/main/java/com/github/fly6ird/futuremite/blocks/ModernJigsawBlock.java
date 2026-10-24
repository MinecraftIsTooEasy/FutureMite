package com.github.fly6ird.futuremite.blocks;

import net.minecraft.BlockConstants;
import net.minecraft.BlockDirectional;
import net.minecraft.EnumDirection;
import net.minecraft.Material;

/** Jigsaw block with the twelve modern orientation states. */
public final class ModernJigsawBlock extends BlockDirectional {
    public ModernJigsawBlock(int id, String name) {
        super(id, Material.stone, new BlockConstants());
        this.setUnlocalizedName(name);
        this.setTextureName("jigsaw_side");
        this.setHardness(1.5F);
        this.setResistance(6.0F);
        this.setStepSound(soundStoneFootstep);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 12;
    }

    @Override
    public EnumDirection getDirectionFacing(int metadata) {
        return switch (metadata % 6) {
            case 0 -> EnumDirection.NORTH;
            case 1 -> EnumDirection.EAST;
            case 2 -> EnumDirection.SOUTH;
            case 3 -> EnumDirection.WEST;
            case 4 -> EnumDirection.UP;
            default -> EnumDirection.DOWN;
        };
    }

    @Override
    public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
        return switch (direction) {
            case NORTH -> 0;
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            case UP -> 4;
            case DOWN -> 5;
        };
    }
}
