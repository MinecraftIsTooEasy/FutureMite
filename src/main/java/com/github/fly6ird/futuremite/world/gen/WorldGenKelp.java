package com.github.fly6ird.futuremite.world.gen;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.Chunk;
import net.minecraft.World;
import net.minecraft.WorldGenerator;

import java.util.Random;

public final class WorldGenKelp extends WorldGenerator {

    @Override
    public boolean generate(World world, Random random, int centerX, int centerY, int centerZ) {
        for (int attempt = 0; attempt < 12; attempt++) {
            int x = centerX + random.nextInt(16) - 8;
            int z = centerZ + random.nextInt(16) - 8;
            // Decoration must not load a missing chunk while another chunk is being populated.
            Chunk chunk = world.getChunkFromBlockCoordsIfItExists(x, z);
            if (chunk == null || chunk.isEmpty()) {
                continue;
            }
            for (int y = 3; y < 62; y++) {
                Block floor = world.getBlock(x, y, z);
                if (!isWater(world.getBlock(x, y + 1, z)) || floor == null || !Block.isNormalCube(floor)) {
                    continue;
                }

                int waterDepth = 0;
                while (waterDepth < 16 && isWater(world.getBlock(x, y + 1 + waterDepth, z))) {
                    waterDepth++;
                }
                if (waterDepth < 2) {
                    break;
                }

                int height = Math.min(waterDepth, 2 + random.nextInt(4));
                for (int segment = 0; segment < height; segment++) {
                    world.setBlock(x, y + 1 + segment, z, Blocks.kelp.blockID, 0, 2);
                }
                break;
            }
        }
        return true;
    }

    private static boolean isWater(Block block) {
        return block == Block.waterStill || block == Block.waterMoving;
    }
}
