package com.github.fly6ird.futuremite.world.gen;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.World;
import net.minecraft.WorldGenerator;

import java.util.Random;

public final class WorldGenGlowBerryVines extends WorldGenerator {

    @Override
    public boolean generate(World world, Random random, int centerX, int centerY, int centerZ) {
        boolean generated = false;
        for (int attempt = 0; attempt < 12; attempt++) {
            int x = centerX + random.nextInt(16) - 8;
            int z = centerZ + random.nextInt(16) - 8;
            int y = 12 + random.nextInt(48);
            if (!world.isAirBlock(x, y, z) || world.canBlockSeeTheSky(x, y, z)) {
                continue;
            }

            Block ceiling = world.getBlock(x, y + 1, z);
            if (ceiling == null || !Block.isNormalCube(ceiling)) {
                continue;
            }

            int length = 1 + random.nextInt(5);
            for (int segment = 0; segment < length; segment++) {
                int vineY = y - segment;
                if (!world.isAirBlock(x, vineY, z)) {
                    break;
                }
                boolean ripe = segment == length - 1 && random.nextBoolean();
                Block vine = ripe ? Blocks.glowBerryVineLit : Blocks.glowBerryVine;
                generated |= world.setBlock(x, vineY, z, vine.blockID, 0, 2);
            }
        }
        return generated;
    }
}
