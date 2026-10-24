package com.github.fly6ird.futuremite.ancientcity.client;

import com.github.fly6ird.futuremite.ancientcity.AncientCityItems;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.blocks.SculkVeinBlock;
import com.github.fly6ird.futuremite.ancientcity.client.particle.WardenSonicBoomParticleController;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.listener.IJsonModelListener;
import moddedmite.rustedironcore.api.model.JsonModelRegistry;
import net.minecraft.Block;
import net.minecraft.EnumFace;
import net.minecraft.IBlockAccess;
import net.xiaoyu233.fml.reload.event.MITEEvents;

import java.util.Map;

/** Registers the unmodified modern Ancient City model contract through RIC. */
public final class AncientCityClient {

    public static void register() {
        MITEEvents.MITE_EVENT_BUS.register(new AncientCityClientEvents());
        Handlers.Tick.register(new WardenSonicBoomParticleController());
        Handlers.JsonModel.register(new IJsonModelListener() {
            @Override
            public void onJsonModelRegister(JsonModelRegistry registry) {
                registerBlock(registry, Blocks.deepslate, "deepslate");
                registerBlock(registry, Blocks.deepslateBricks, "deepslate_bricks");
                registerBlock(registry, Blocks.deepslateTiles, "deepslate_tiles");
                registerBlock(registry, Blocks.polishedDeepslate, "polished_deepslate");
                registerBlock(registry, Blocks.chiseledDeepslate, "chiseled_deepslate");
                registerBlock(registry, Blocks.reinforcedDeepslate, "reinforced_deepslate");
                registerBlock(registry, Blocks.cobbledDeepslate, "cobbled_deepslate");
                registerBlock(registry, Blocks.cobbledDeepslateSlab, "cobbled_deepslate_slab");
                registerBlock(registry, Blocks.cobbledDeepslateStairs, "cobbled_deepslate_stairs");
                registerBlock(registry, Blocks.cobbledDeepslateWall, "cobbled_deepslate_wall");
                registerBlock(registry, Blocks.crackedDeepslateBricks, "cracked_deepslate_bricks");
                registerBlock(registry, Blocks.crackedDeepslateTiles, "cracked_deepslate_tiles");
                registerBlock(registry, Blocks.deepslateBrickSlab, "deepslate_brick_slab");
                registerBlock(registry, Blocks.deepslateBrickStairs, "deepslate_brick_stairs");
                registerBlock(registry, Blocks.deepslateBrickWall, "deepslate_brick_wall");
                registerBlock(registry, Blocks.deepslateTileSlab, "deepslate_tile_slab");
                registerBlock(registry, Blocks.deepslateTileStairs, "deepslate_tile_stairs");
                registerBlock(registry, Blocks.deepslateTileWall, "deepslate_tile_wall");
                registerBlock(registry, Blocks.polishedDeepslateSlab, "polished_deepslate_slab");
                registerBlock(registry, Blocks.polishedDeepslateStairs, "polished_deepslate_stairs");
                registerBlock(registry, Blocks.polishedDeepslateWall, "polished_deepslate_wall");
                registerBlock(registry, Blocks.sculk, "sculk");
                registerBlock(registry, Blocks.sculkCatalyst, "sculk_catalyst");
                registerBlock(registry, Blocks.sculkSensor, "sculk_sensor");
                registerBlock(registry, Blocks.calibratedSculkSensor, "calibrated_sculk_sensor");
                registerBlock(registry, Blocks.sculkShrieker, "sculk_shrieker");
                registerBlock(registry, Blocks.sculkVein, "sculk_vein");
                registerBlock(registry, Blocks.soulTorch, "soul_torch");
                registerBlock(registry, Blocks.candle, "candle");
                registerBlock(registry, Blocks.whiteCandle, "white_candle");
                registry.registerItemModel(AncientCityItems.ECHO_SHARD, "futuremite:item/echo_shard");
                registry.registerItemModel(AncientCityItems.DISC_FRAGMENT_5, "futuremite:item/disc_fragment_5");
                registry.registerItemModel(
                        AncientCityItems.MUSIC_DISC_OTHERSIDE, "futuremite:item/music_disc_otherside");

                registry.registerBlockStateProperties(Blocks.deepslate,
                        AncientCityClient::resolveDeepslateProperties);
                registry.registerBlockStateProperties(Blocks.cobbledDeepslateSlab,
                        AncientCityClient::resolveSlabProperties);
                registry.registerBlockStateProperties(Blocks.deepslateBrickSlab,
                        AncientCityClient::resolveSlabProperties);
                registry.registerBlockStateProperties(Blocks.deepslateTileSlab,
                        AncientCityClient::resolveSlabProperties);
                registry.registerBlockStateProperties(Blocks.polishedDeepslateSlab,
                        AncientCityClient::resolveSlabProperties);
                registry.registerBlockStateProperties(Blocks.cobbledDeepslateStairs,
                        AncientCityClient::resolveStairsProperties);
                registry.registerBlockStateProperties(Blocks.deepslateBrickStairs,
                        AncientCityClient::resolveStairsProperties);
                registry.registerBlockStateProperties(Blocks.deepslateTileStairs,
                        AncientCityClient::resolveStairsProperties);
                registry.registerBlockStateProperties(Blocks.polishedDeepslateStairs,
                        AncientCityClient::resolveStairsProperties);
                registry.registerBlockStateProperties(Blocks.cobbledDeepslateWall,
                        AncientCityClient::resolveWallProperties);
                registry.registerBlockStateProperties(Blocks.deepslateBrickWall,
                        AncientCityClient::resolveWallProperties);
                registry.registerBlockStateProperties(Blocks.deepslateTileWall,
                        AncientCityClient::resolveWallProperties);
                registry.registerBlockStateProperties(Blocks.polishedDeepslateWall,
                        AncientCityClient::resolveWallProperties);
                registry.registerBlockStateProperties(Blocks.sculkCatalyst,
                        AncientCityClient::resolveCatalystProperties);
                registry.registerBlockStateProperties(Blocks.sculkSensor,
                        AncientCityClient::resolveSensorProperties);
                registry.registerBlockStateProperties(Blocks.calibratedSculkSensor,
                        AncientCityClient::resolveCalibratedSensorProperties);
                registry.registerBlockStateProperties(Blocks.sculkShrieker,
                        AncientCityClient::resolveShriekerProperties);
                registry.registerBlockStateProperties(Blocks.sculkVein,
                        AncientCityClient::resolveVeinProperties);
                registry.registerBlockStateProperties(Blocks.soulTorch,
                        AncientCityClient::resolveSoulTorchProperties);
                registry.registerBlockStateProperties(Blocks.candle,
                        AncientCityClient::resolveCandleProperties);
                registry.registerBlockStateProperties(Blocks.whiteCandle,
                        AncientCityClient::resolveCandleProperties);
            }
        });
    }

    private static void registerBlock(JsonModelRegistry registry, Block block, String name) {
        String modelId = "minecraft:" + name;
        registry.registerBlockState(block, modelId);
        registry.registerItemModel(block, modelId);
    }

    private static void resolveDeepslateProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                    int metadata, Map<String, String> properties) {
        String axis = switch (metadata & 3) {
            case 1 -> "x";
            case 2 -> "z";
            default -> "y";
        };
        properties.put("axis", axis);
    }

    private static void resolveCatalystProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                    int metadata, Map<String, String> properties) {
        properties.put("bloom", Boolean.toString((metadata & 1) != 0));
    }

    private static void resolveSlabProperties(Block block, IBlockAccess access, int x, int y, int z,
                                               int metadata, Map<String, String> properties) {
        String type = (metadata & 4) != 0 ? "double" : ((metadata & 8) != 0 ? "top" : "bottom");
        properties.put("type", type);
        properties.put("waterlogged", "false");
    }

    private static void resolveStairsProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                 int metadata, Map<String, String> properties) {
        String currentFacing = stairFacing(metadata);
        String currentHalf = (metadata & 4) != 0 ? "top" : "bottom";
        properties.put("facing", currentFacing);
        properties.put("half", currentHalf);
        properties.put("shape", stairShape(block, access, x, y, z, currentFacing, currentHalf));
        properties.put("waterlogged", "false");
    }

    private static void resolveWallProperties(Block block, IBlockAccess access, int x, int y, int z,
                                               int metadata, Map<String, String> properties) {
        boolean north = wallConnects(access, x, y, z - 1);
        boolean east = wallConnects(access, x + 1, y, z);
        boolean south = wallConnects(access, x, y, z + 1);
        boolean west = wallConnects(access, x - 1, y, z);
        properties.put("north", wallSide(access, x, y, z - 1, north));
        properties.put("east", wallSide(access, x + 1, y, z, east));
        properties.put("south", wallSide(access, x, y, z + 1, south));
        properties.put("west", wallSide(access, x - 1, y, z, west));
        boolean post = !(north && east && south && west)
                || access.getBlockId(x, y + 1, z) == block.blockID;
        properties.put("up", Boolean.toString(post));
        properties.put("waterlogged", "false");
    }

    private static void resolveSensorProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                 int metadata, Map<String, String> properties) {
        properties.put("sculk_sensor_phase", sensorPhase(metadata));
    }

    private static void resolveCalibratedSensorProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                           int metadata, Map<String, String> properties) {
        properties.put("sculk_sensor_phase", sensorPhase(metadata));
        properties.put("facing", facing(metadata));
    }

    private static void resolveShriekerProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                   int metadata, Map<String, String> properties) {
        properties.put("can_summon", Boolean.toString((metadata & 1) != 0));
    }

    private static void resolveVeinProperties(Block block, IBlockAccess access, int x, int y, int z,
                                               int metadata, Map<String, String> properties) {
        properties.put("north", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.NORTH)));
        properties.put("east", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.EAST)));
        properties.put("south", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.SOUTH)));
        properties.put("west", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.WEST)));
        properties.put("up", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.TOP)));
        properties.put("down", Boolean.toString(SculkVeinBlock.isAttachedTo(
                access, x, y, z, EnumFace.BOTTOM)));
    }

    private static void resolveSoulTorchProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                    int metadata, Map<String, String> properties) {
        String facing = switch (metadata & 7) {
            case 1 -> "east";
            case 2 -> "west";
            case 3 -> "south";
            case 4 -> "north";
            default -> "up";
        };
        properties.put("facing", facing);
    }

    private static void resolveCandleProperties(Block block, IBlockAccess access, int x, int y, int z,
                                                 int metadata, Map<String, String> properties) {
        properties.put("candles", Integer.toString((metadata & 3) + 1));
        properties.put("lit", Boolean.toString((metadata & 4) != 0));
    }

    private static String sensorPhase(int metadata) {
        return switch (metadata & 3) {
            case 1 -> "active";
            case 2 -> "cooldown";
            default -> "inactive";
        };
    }

    private static String facing(int metadata) {
        return switch ((metadata >> 2) & 3) {
            case 1 -> "east";
            case 2 -> "south";
            case 3 -> "west";
            default -> "north";
        };
    }

    private static String stairFacing(int metadata) {
        return switch (metadata & 3) {
            case 0 -> "east";
            case 1 -> "west";
            case 2 -> "south";
            default -> "north";
        };
    }

    private static String stairShape(Block block, IBlockAccess access, int x, int y, int z,
                                     String facing, String half) {
        String frontFacing = neighborStairFacing(access, x, y, z, facing, 1, half, block);
        if (frontFacing != null && !sameAxis(frontFacing, facing)
                && canTakeStairShape(access, x, y, z, half, frontFacing, false, block)) {
            return frontFacing.equals(counterClockwise(facing)) ? "outer_left" : "outer_right";
        }
        String backFacing = neighborStairFacing(access, x, y, z, facing, -1, half, block);
        if (backFacing != null && !sameAxis(backFacing, facing)
                && canTakeStairShape(access, x, y, z, half, backFacing, true, block)) {
            return backFacing.equals(counterClockwise(facing)) ? "inner_left" : "inner_right";
        }
        return "straight";
    }

    private static String neighborStairFacing(IBlockAccess access, int x, int y, int z, String facing,
                                              int distance, String half, Block block) {
        int nx = x;
        int nz = z;
        if ("east".equals(facing)) nx += distance;
        else if ("west".equals(facing)) nx -= distance;
        else if ("south".equals(facing)) nz += distance;
        else nz -= distance;
        if (access.getBlockId(nx, y, nz) != block.blockID) return null;
        int metadata = access.getBlockMetadata(nx, y, nz);
        if (((metadata & 4) != 0 ? "top" : "bottom").equals(half)) return stairFacing(metadata);
        return null;
    }

    private static boolean canTakeStairShape(IBlockAccess access, int x, int y, int z, String half,
                                              String candidateFacing, boolean sameDirection, Block block) {
        int nx = x;
        int nz = z;
        int direction = sameDirection ? 1 : -1;
        if ("east".equals(candidateFacing)) nx += direction;
        else if ("west".equals(candidateFacing)) nx -= direction;
        else if ("south".equals(candidateFacing)) nz += direction;
        else nz -= direction;
        return access.getBlockId(nx, y, nz) != block.blockID
                || !sameStairState(access.getBlockMetadata(nx, y, nz), candidateFacing, half);
    }

    private static boolean sameStairState(int metadata, String facing, String half) {
        return stairFacing(metadata).equals(facing)
                && ((metadata & 4) != 0 ? "top" : "bottom").equals(half);
    }

    private static boolean sameAxis(String first, String second) {
        return ("east".equals(first) || "west".equals(first))
                == ("east".equals(second) || "west".equals(second));
    }

    private static String counterClockwise(String direction) {
        return switch (direction) {
            case "north" -> "west";
            case "west" -> "south";
            case "south" -> "east";
            default -> "north";
        };
    }

    private static boolean wallConnects(IBlockAccess access, int x, int y, int z) {
        int id = access.getBlockId(x, y, z);
        return isAncientWall(id) || (id != 0 && access.isBlockNormalCube(x, y, z));
    }

    private static String wallSide(IBlockAccess access, int x, int y, int z, boolean connects) {
        if (!connects) return "none";
        int id = access.getBlockId(x, y, z);
        return isAncientWall(id) ? "low" : "tall";
    }

    private static boolean isAncientWall(int blockId) {
        return blockId == Blocks.cobbledDeepslateWall.blockID
                || blockId == Blocks.deepslateBrickWall.blockID
                || blockId == Blocks.deepslateTileWall.blockID
                || blockId == Blocks.polishedDeepslateWall.blockID;
    }

}
