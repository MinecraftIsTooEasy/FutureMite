package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.world.gen.WorldGenBigCherryTree;
import com.github.fly6ird.futuremite.world.gen.WorldGenCherryTrees;
import net.minecraft.Block;
import net.minecraft.World;
import moddedmite.rustedironcore.api.event.Handlers;

import java.util.Random;

/** Registers Future-MITE-owned growth behavior without a Farmer's Delight dependency. */
public final class PlantCapabilities {

    public static void register() {
        Handlers.Plant.registerTreeGenerator(WorldGenCherryTrees.class);
        Handlers.Plant.registerTreeGenerator(WorldGenBigCherryTree.class);
        Handlers.Plant.registerBonemeal(Blocks.beetrootCrop, ((BlockBeetrootCrop) Blocks.beetrootCrop)::growFromBonemeal);
        for (Block block : new Block[]{Blocks.sweetBerryBush, Blocks.bamboo.Sapling, Blocks.bamboo.Bamboo,
                Blocks.kelp, Blocks.acacia.Sapling, Blocks.darkOak.Sapling, Blocks.cherry.Sapling,
                Blocks.mangrove.Sapling}) {
            Handlers.Plant.registerBonemeal(block, (world, x, y, z, random) ->
                    growPlant(block, world, x, y, z, random));
        }
        for (Block block : new Block[]{Blocks.glowBerryVine, Blocks.glowBerryVineLit}) {
            Handlers.Plant.registerBonemeal(block, true, (world, x, y, z, random) ->
                    growPlant(block, world, x, y, z, random));
        }
    }

    private static boolean growPlant(Block plant, World world, int x, int y, int z, Random random) {
        if (plant instanceof BlockGlowBerryVine vine) return vine.growFromBee(world, x, y, z);
        if (plant instanceof BlockSweetBerry) {
            int metadata = world.getBlockMetadata(x, y, z);
            int stage = BlockSweetBerry.getBerryStage(metadata);
            // In Future-MITE 6 is ripe and 7 is blighted, not another healthy growth stage.
            if (stage >= 6) return false;
            return world.setBlockMetadataWithNotify(x, y, z,
                    BlockSweetBerry.setBerryStage(metadata, Math.min(6, stage + 2)), 2);
        }
        if (plant instanceof BlockBambooSapling) {
            return world.isAirBlock(x, y + 1, z)
                    && world.setBlock(x, y + 1, z, Blocks.bamboo.Bamboo.blockID,
                    BlockBamboo.pack(BlockBamboo.AGE_THIN, BlockBamboo.LEAVES_SMALL, BlockBamboo.STAGE_GROWING), 3);
        }
        if (plant instanceof BlockBamboo bamboo) {
            int top = y;
            while (world.getBlock(x, top + 1, z) == plant) top++;
            int growth = 1 + random.nextInt(2);
            boolean changed = false;
            for (int count = 0; count < growth && top - y + 1 < BlockBamboo.MAX_HEIGHT; count++) {
                if (!world.isAirBlock(x, top + 1, z)
                        || BlockBamboo.getStage(world.getBlockMetadata(x, top, z)) == BlockBamboo.STAGE_DONE) break;
                bamboo.growBamboo(world, x, top, z, random, top - y + 1);
                top++;
                changed = true;
            }
            return changed;
        }
        if (plant instanceof BlockModSapling sapling) {
            sapling.markOrGrowMarked(world, x, y, z, random);
            return true;
        }
        if (plant instanceof BlockKelp) {
            int top = y;
            while (world.getBlock(x, top + 1, z) == plant) top++;
            int growth = 1 + random.nextInt(4);
            boolean changed = false;
            for (int count = 0; count < growth && top - y + 1 < 16; count++) {
                Block above = world.getBlock(x, top + 1, z);
                if (above != Block.waterStill && above != Block.waterMoving) break;
                changed |= world.setBlock(x, ++top, z, plant.blockID, 0, 2);
            }
            return changed;
        }
        return false;
    }
}
