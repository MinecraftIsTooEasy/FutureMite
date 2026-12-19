package com.github.fly6ird.futuremite.world.gen;

import com.github.fly6ird.futuremite.blocks.BlockHoneyHive;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.entities.EntityBee;
import com.github.fly6ird.futuremite.tileentities.TileEntityBeehive;
import com.github.fly6ird.futuremite.world.biome.ModBiomes;
import net.minecraft.BiomeGenBase;
import net.minecraft.Block;
import net.minecraft.EnumDirection;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public final class WorldGenBeeNest {
    private static final ThreadLocal<Deque<BeeNestTreeCapture>> TREE_STACK = new ThreadLocal<>();
    private static final int[][] SPAWN_DIRECTIONS = {{1, 0, 0}, {0, 0, 1}, {-1, 0, 0}};

    public static void beginTreeGeneration(World world) {
        Deque<BeeNestTreeCapture> stack = TREE_STACK.get();
        if (stack == null) {
            stack = new ArrayDeque<>();
            TREE_STACK.set(stack);
        }
        stack.push(new BeeNestTreeCapture(world));
    }

    public static void recordTreeBlock(World world, int x, int y, int z) {
        Deque<BeeNestTreeCapture> stack = TREE_STACK.get();
        if (stack == null) {
            return;
        }
        BeeNestTreeCapture capture = stack.peek();
        if (capture == null || capture.world != world) {
            return;
        }

        Block block = world.getBlock(x, y, z);
        if (block == Block.wood || block == Blocks.cherry.Log) {
            capture.logs.add(new int[]{x, y, z});
        } else if (block == Block.leaves || block == Blocks.cherry.Leaves) {
            capture.leaves.add(new int[]{x, y, z});
        }
    }

    public static void finishTreeGeneration(World world, Random random, boolean succeeded) {
        Deque<BeeNestTreeCapture> stack = TREE_STACK.get();
        if (stack == null) {
            return;
        }
        BeeNestTreeCapture capture = stack.poll();
        if (stack.isEmpty()) {
            TREE_STACK.remove();
        }
        if (!succeeded || capture == null || capture.world != world || capture.logs.isEmpty()) {
            return;
        }

        Block firstLog = world.getBlock(capture.logs.get(0)[0], capture.logs.get(0)[1], capture.logs.get(0)[2]);
        int metadata = world.getBlockMetadata(capture.logs.get(0)[0], capture.logs.get(0)[1], capture.logs.get(0)[2]);
        BiomeGenBase biome = world.getBiomeGenForCoords(capture.logs.get(0)[0], capture.logs.get(0)[2]);
        float probability;
        if (firstLog == Blocks.cherry.Log
                && (biome == ModBiomes.cherryBlossomGrove || biome == ModBiomes.cherryBlossomGroveHills)) {
            probability = 0.05F;
        } else if (firstLog == Block.wood && (metadata & 3) == 0 && biome == BiomeGenBase.plains) {
            probability = 0.05F;
        } else if (firstLog == Block.wood && ((metadata & 3) == 0 || (metadata & 3) == 2)
                && (biome == BiomeGenBase.forest || biome == BiomeGenBase.forestHills)) {
            probability = 0.002F;
        } else {
            return;
        }

        if (random.nextFloat() >= probability) {
            return;
        }

        int hiveY;
        if (!capture.leaves.isEmpty()) {
            hiveY = Math.max(capture.leaves.get(0)[1] - 1, capture.logs.get(0)[1] + 1);
        } else {
            int lastLogY = capture.logs.get(capture.logs.size() - 1)[1];
            hiveY = Math.min(capture.logs.get(0)[1] + 1 + random.nextInt(3), lastLogY);
        }

        List<int[]> candidates = new ArrayList<>();
        for (int[] log : capture.logs) {
            if (log[1] != hiveY) {
                continue;
            }
            for (int[] direction : SPAWN_DIRECTIONS) {
                candidates.add(new int[]{log[0] + direction[0], hiveY, log[2] + direction[2]});
            }
        }
        if (candidates.isEmpty()) {
            return;
        }

        Collections.shuffle(candidates);
        int hiveMetadata = ((BlockHoneyHive) Blocks.beeNest)
                .getMetadataForDirectionFacing(0, EnumDirection.SOUTH);
        for (int[] position : candidates) {
            if (!world.isAirBlock(position[0], hiveY, position[2])
                    || !world.isAirBlock(position[0], hiveY, position[2] + 1)) {
                continue;
            }
            if (world.setBlock(position[0], hiveY, position[2], Blocks.beeNest.blockID, hiveMetadata, 2)) {
                populateNest(world, random, position[0], hiveY, position[2]);
            }
            return;
        }
    }

    private static void populateNest(World world, Random random, int x, int y, int z) {
        TileEntity tile = world.getBlockTileEntity(x, y, z);
        if (!(tile instanceof TileEntityBeehive hive)) {
            return;
        }
        int beeCount = 2 + random.nextInt(2);
        for (int index = 0; index < beeCount; index++) {
            EntityBee bee = new EntityBee(world);
            bee.setHivePos(x, y, z);
            hive.addOccupant(bee, random.nextInt(599), 600, false);
        }
    }
}
