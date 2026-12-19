package com.github.fly6ird.futuremite.blocks;

import net.minecraft.Block;
import net.minecraft.Material;
import net.minecraft.World;

import java.util.Random;

public final class BlockKelp extends BlockCrossedSquares {

    public BlockKelp(int id) {
        super(id, Material.vine);
        // Kelp contains source water; preserve MITE water's opacity to avoid border relighting during decoration.
        setLightOpacity(Block.lightOpacity[Block.waterStill.blockID]);
        setTickRandomly(true);
        setBlockBounds(0.125F, 0.0F, 0.125F, 0.875F, 1.0F, 0.875F, false);
    }

    @Override
    public boolean isLegalOn(int metadata, Block blockBelow, int blockBelowMetadata) {
        return blockBelow == this || isSolidOceanFloor(blockBelow);
    }

    @Override
    public boolean isLegalAt(World world, int x, int y, int z, int metadata) {
        Block current = world.getBlock(x, y, z);
        Block above = world.getBlock(x, y + 1, z);
        return (current == this || isWater(current))
                && isLegalOn(metadata, world.getBlock(x, y - 1, z), world.getBlockMetadata(x, y - 1, z))
                && (isWater(above) || above == this);
    }

    @Override
    public boolean canBePlacedAt(World world, int x, int y, int z, int metadata) {
        return isWater(world.getBlock(x, y, z))
                && isLegalOn(metadata, world.getBlock(x, y - 1, z), world.getBlockMetadata(x, y - 1, z));
    }

    @Override
    public boolean canOccurAt(World world, int x, int y, int z, int metadata) {
        return canBePlacedAt(world, x, y, z, metadata);
    }

    @Override
    public boolean canReplaceBlock(int metadata, Block existingBlock, int existingMetadata) {
        return isWater(existingBlock) || super.canReplaceBlock(metadata, existingBlock, existingMetadata);
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (world.isRemote || random.nextInt(8) != 0 || !isWater(world.getBlock(x, y + 1, z))) {
            return false;
        }

        int height = 0;
        for (int scanY = y; scanY >= 0 && world.getBlock(x, scanY, z) == this; scanY--) {
            height++;
        }
        return height < 16 && world.setBlock(x, y + 1, z, blockID, 0, 2);
    }

    private static boolean isWater(Block block) {
        return block == Block.waterStill || block == Block.waterMoving;
    }

    private static boolean isSolidOceanFloor(Block block) {
        return block != null && !isWater(block) && Block.isNormalCube(block);
    }
}
