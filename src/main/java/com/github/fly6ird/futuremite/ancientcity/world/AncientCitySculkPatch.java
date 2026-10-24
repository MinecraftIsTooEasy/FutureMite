package com.github.fly6ird.futuremite.ancientcity.world;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.World;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Legacy execution of the vanilla sculk_patch_ancient_city configured feature. */
public final class AncientCitySculkPatch {

    private static final int CHARGE_COUNT = 10;
    private static final int AMOUNT_PER_CHARGE = 32;
    private static final int SPREAD_ATTEMPTS = 64;
    private static final int MAX_DISTANCE = 15;
    private static final int[][] DIRECTIONS = {
            {0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {1, 0, 0}, {0, 0, 1}, {-1, 0, 0}
    };
    private static final int[][] NON_CORNER_NEIGHBORS = {
            {-1, -1, 0}, {-1, 0, -1}, {-1, 0, 0}, {-1, 0, 1}, {-1, 1, 0},
            {0, -1, -1}, {0, -1, 0}, {0, -1, 1}, {0, 0, -1}, {0, 0, 1},
            {0, 1, -1}, {0, 1, 0}, {0, 1, 1},
            {1, -1, 0}, {1, 0, -1}, {1, 0, 0}, {1, 0, 1}, {1, 1, 0}
    };

    public static boolean generate(World world, Random random, int originX, int originY, int originZ) {
        if (!canSpreadFrom(world, originX, originY, originZ)) return false;

        List<SpreadCursor> cursors = new ArrayList<>(CHARGE_COUNT);
        for (int index = 0; index < CHARGE_COUNT; ++index) {
            cursors.add(new SpreadCursor(
                    originX, originY, originZ, originX, originZ, AMOUNT_PER_CHARGE, true));
        }

        for (int attempt = 0; attempt < SPREAD_ATTEMPTS; ++attempt) {
            for (SpreadCursor cursor : cursors) {
                tickCursor(world, random, cursor);
            }
        }

        if (random.nextFloat() <= 0.5F && isSolid(world, originX, originY - 1, originZ)) {
            world.setBlock(originX, originY, originZ, Blocks.sculkCatalyst.blockID, 0, 2);
        }
        int rareGrowths = 1 + random.nextInt(3);
        for (int index = 0; index < rareGrowths; ++index) {
            int x = originX + random.nextInt(5) - 2;
            int z = originZ + random.nextInt(5) - 2;
            if (world.isAirBlock(x, originY, z) && isSolid(world, x, originY - 1, z)) {
                world.setBlock(x, originY, z, Blocks.sculkShrieker.blockID, 1, 2);
            }
        }
        return true;
    }

    public static SpreadCursor createLevelCursor(int x, int y, int z, int charge) {
        return new SpreadCursor(x, y, z, x, z, Math.max(0, Math.min(1000, charge)), false);
    }

    public static boolean tickCursor(World world, Random random, SpreadCursor cursor) {
        if (cursor.charge <= 0) {
            return false;
        }
        spreadAt(world, random, cursor);
        moveCursor(world, random, cursor);
        return cursor.charge > 0;
    }

    private static void spreadAt(World world, Random random, SpreadCursor cursor) {
        List<Integer> directions = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5));
        Collections.shuffle(directions, random);
        for (int directionIndex : directions) {
            int[] direction = DIRECTIONS[directionIndex];
            int x = cursor.x + direction[0];
            int y = cursor.y + direction[1];
            int z = cursor.z + direction[2];
            Block block = world.getBlock(x, y, z);
            if (!isSculkReplaceable(block)) continue;
            world.setBlock(x, y, z, Blocks.sculk.blockID, 0, 2);
            --cursor.charge;
            if (world.isAirBlock(cursor.x, cursor.y, cursor.z)) {
                world.setBlock(cursor.x, cursor.y, cursor.z, Blocks.sculkVein.blockID, 0, 2);
            }
            tryPlaceGrowth(world, random, x, y, z, cursor.charge, cursor.worldGeneration);
            return;
        }
        if (random.nextInt(5) == 0) cursor.charge /= 2;
    }

    private static void moveCursor(World world, Random random, SpreadCursor cursor) {
        List<Integer> offsets = new ArrayList<>();
        for (int index = 0; index < NON_CORNER_NEIGHBORS.length; ++index) offsets.add(index);
        Collections.shuffle(offsets, random);
        for (int index : offsets) {
            int[] offset = NON_CORNER_NEIGHBORS[index];
            int x = cursor.x + offset[0];
            int y = cursor.y + offset[1];
            int z = cursor.z + offset[2];
            if (cursor.worldGeneration
                    && (Math.abs(x - cursor.originX) > MAX_DISTANCE
                    || Math.abs(z - cursor.originZ) > MAX_DISTANCE)) continue;
            Block block = world.getBlock(x, y, z);
            if (block != Blocks.sculkVein && block != Blocks.sculk
                    && !world.isAirBlock(x, y, z)) continue;
            if (!hasSolidNeighbor(world, x, y, z)) continue;
            if (world.isAirBlock(x, y, z)) {
                world.setBlock(x, y, z, Blocks.sculkVein.blockID, 0, 2);
            }
            cursor.x = x;
            cursor.y = y;
            cursor.z = z;
            return;
        }
    }

    private static void tryPlaceGrowth(World world, Random random, int x, int y, int z,
                                       int charge, boolean canSummon) {
        if (charge <= 0 || random.nextInt(5) != 0 || random.nextInt(50) >= charge) return;
        int growthY = y + 1;
        if (!world.isAirBlock(x, growthY, z) || countNearbyGrowths(world, x, growthY, z) > 2) return;
        Block growth = random.nextInt(11) == 0
                ? Blocks.sculkShrieker : Blocks.sculkSensor;
        int metadata = growth == Blocks.sculkShrieker && canSummon ? 1 : 0;
        world.setBlock(x, growthY, z, growth.blockID, metadata, 2);
    }

    private static int countNearbyGrowths(World world, int x, int y, int z) {
        int count = 0;
        for (int dx = -4; dx <= 4; ++dx) {
            for (int dy = 0; dy <= 2; ++dy) {
                for (int dz = -4; dz <= 4; ++dz) {
                    Block block = world.getBlock(x + dx, y + dy, z + dz);
                    if (block == Blocks.sculkSensor || block == Blocks.sculkShrieker) {
                        ++count;
                    }
                }
            }
        }
        return count;
    }

    private static boolean canSpreadFrom(World world, int x, int y, int z) {
        Block block = world.getBlock(x, y, z);
        return block == Blocks.sculk || block == Blocks.sculkVein
                || (world.isAirBlock(x, y, z) && hasSolidNeighbor(world, x, y, z));
    }

    private static boolean hasSolidNeighbor(World world, int x, int y, int z) {
        for (int[] direction : DIRECTIONS) {
            if (isSolid(world, x + direction[0], y + direction[1], z + direction[2])) return true;
        }
        return false;
    }

    private static boolean isSolid(World world, int x, int y, int z) {
        Block block = world.getBlock(x, y, z);
        return block != null && block.isSolid(world.getBlockMetadata(x, y, z));
    }

    private static boolean isSculkReplaceable(Block block) {
        return block == Block.stone || block == Block.cobblestone || block == Block.dirt
                || block == Block.grass || block == Blocks.deepslate
                || block == Blocks.cobbledDeepslate
                || block == Blocks.deepslateBricks
                || block == Blocks.deepslateTiles
                || block == Blocks.polishedDeepslate;
    }

    public static final class SpreadCursor {
        private int x;
        private int y;
        private int z;
        private final int originX;
        private final int originZ;
        private int charge;
        private final boolean worldGeneration;

        public SpreadCursor(int x, int y, int z, int originX, int originZ,
                            int charge, boolean worldGeneration) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.originX = originX;
            this.originZ = originZ;
            this.charge = Math.max(0, Math.min(1000, charge));
            this.worldGeneration = worldGeneration;
        }

        public int x() {
            return this.x;
        }

        public int y() {
            return this.y;
        }

        public int z() {
            return this.z;
        }

        public int originX() {
            return this.originX;
        }

        public int originZ() {
            return this.originZ;
        }

        public int charge() {
            return this.charge;
        }

        public boolean worldGeneration() {
            return this.worldGeneration;
        }
    }
}
