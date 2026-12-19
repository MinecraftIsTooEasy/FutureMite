package com.github.fly6ird.futuremite.world.gen;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.World;
import net.minecraft.WorldGenerator;

import java.util.Random;

public final class WorldGenNetherFungi extends WorldGenerator {

    @Override
    public boolean generate(World world, Random random, int centerX, int centerY, int centerZ) {
        if (random.nextInt(8) != 0) {
            return false;
        }

        Block nylium = random.nextBoolean() ? Blocks.crimsonNylium : Blocks.warpedNylium;
        Block fungus = nylium == Blocks.crimsonNylium ? Blocks.crimsonFungus : Blocks.warpedFungus;
        for (int attempt = 0; attempt < 16; attempt++) {
            int x = centerX + random.nextInt(16) - 8;
            int z = centerZ + random.nextInt(16) - 8;
            int startY = 20 + random.nextInt(80);
            for (int y = startY; y < 120; y++) {
                if (world.getBlock(x, y, z) != Block.netherrack
                        || !world.isAirBlock(x, y + 1, z) || !world.isAirBlock(x, y + 2, z)) {
                    continue;
                }

                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (world.getBlock(x + dx, y, z + dz) == Block.netherrack
                                && world.isAirBlock(x + dx, y + 1, z + dz)
                                && random.nextInt(3) != 0) {
                            world.setBlock(x + dx, y, z + dz, nylium.blockID, 0, 2);
                        }
                    }
                }
                world.setBlock(x, y, z, nylium.blockID, 0, 2);
                return world.setBlock(x, y + 1, z, fungus.blockID, 0, 2);
            }
        }
        return false;
    }
}
