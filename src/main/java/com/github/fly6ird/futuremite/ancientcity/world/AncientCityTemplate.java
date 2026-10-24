package com.github.fly6ird.futuremite.ancientcity.world;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.BlockLadder;
import net.minecraft.BlockLever;
import net.minecraft.BlockTorch;
import net.minecraft.BlockTrapDoor;
import net.minecraft.CompressedStreamTools;
import net.minecraft.EnumDirection;
import net.minecraft.EnumFace;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagInt;
import net.minecraft.NBTTagList;
import net.minecraft.StructureBoundingBox;
import net.minecraft.TileEntity;
import net.minecraft.TileEntityChest;
import net.minecraft.TileEntityComparator;
import net.minecraft.TileEntityFurnace;
import net.minecraft.TileEntityNote;
import net.minecraft.TileEntitySkull;
import net.minecraft.World;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/** Reads the MITE-disk-encoded copies of the original modern structure NBT. */
public final class AncientCityTemplate {

    private static final Map<String, AncientCityTemplate> CACHE = new ConcurrentHashMap<>();

    private final List<BlockEntry> blocks;
    private final List<JigsawConnector> jigsaws;
    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;

    private AncientCityTemplate(List<BlockEntry> blocks, List<JigsawConnector> jigsaws,
                                int sizeX, int sizeY, int sizeZ) {
        this.blocks = blocks;
        this.jigsaws = jigsaws;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.sizeZ = sizeZ;
    }

    public static AncientCityTemplate load(String resourcePath) {
        AncientCityTemplate cached = CACHE.get(resourcePath);
        if (cached != null) return cached;
        try (InputStream stream = AncientCityTemplate.class.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                System.err.println("[AncientCity] Missing structure resource " + resourcePath);
                return empty();
            }
            NBTTagCompound root = CompressedStreamTools.readCompressed(stream);
            NBTTagList size = root.getTagList("size");
            int sx = size.tagCount() > 0 ? ((NBTTagInt) size.tagAt(0)).data : 0;
            int sy = size.tagCount() > 1 ? ((NBTTagInt) size.tagAt(1)).data : 0;
            int sz = size.tagCount() > 2 ? ((NBTTagInt) size.tagAt(2)).data : 0;
            NBTTagList palette = root.getTagList("palette");
            List<Block> paletteBlocks = new ArrayList<>(palette.tagCount());
            List<String> paletteNames = new ArrayList<>(palette.tagCount());
            List<NBTTagCompound> paletteProperties = new ArrayList<>(palette.tagCount());
            for (int i = 0; i < palette.tagCount(); ++i) {
                NBTTagCompound state = (NBTTagCompound) palette.tagAt(i);
                String name = state.getString("Name");
                NBTTagCompound properties = state.hasKey("Properties")
                        ? (NBTTagCompound) state.getCompoundTag("Properties").copy() : null;
                paletteNames.add(name);
                paletteBlocks.add(resolveBlock(name, properties));
                paletteProperties.add(properties);
            }
            NBTTagList blockList = root.getTagList("blocks");
            List<BlockEntry> entries = new ArrayList<>(blockList.tagCount());
            List<JigsawConnector> jigsaws = new ArrayList<>();
            for (int i = 0; i < blockList.tagCount(); ++i) {
                NBTTagCompound entry = (NBTTagCompound) blockList.tagAt(i);
                NBTTagList pos = entry.getTagList("pos");
                if (pos.tagCount() < 3) continue;
                int state = entry.getInteger("state");
                if (state < 0 || state >= paletteBlocks.size()) continue;
                String name = paletteNames.get(state);
                NBTTagCompound properties = paletteProperties.get(state);
                NBTTagCompound blockEntity = entry.hasKey("nbt")
                        ? (NBTTagCompound) entry.getCompoundTag("nbt").copy() : null;
                if ("minecraft:jigsaw".equals(name) && blockEntity != null) {
                    jigsaws.add(new JigsawConnector(
                            ((NBTTagInt) pos.tagAt(0)).data,
                            ((NBTTagInt) pos.tagAt(1)).data,
                            ((NBTTagInt) pos.tagAt(2)).data,
                            blockEntity.getString("name"),
                            blockEntity.getString("target"),
                            blockEntity.getString("pool"),
                            properties == null ? "north_up" : property(properties, "orientation", "north_up")));
                }
                entries.add(new BlockEntry(
                        ((NBTTagInt) pos.tagAt(0)).data,
                        ((NBTTagInt) pos.tagAt(1)).data,
                        ((NBTTagInt) pos.tagAt(2)).data,
                        paletteBlocks.get(state),
                        paletteNames.get(state),
                        paletteProperties.get(state),
                        resolveMetadata(paletteNames.get(state), paletteProperties.get(state)),
                        blockEntity,
                        isAir(paletteNames.get(state))));
            }
            AncientCityTemplate result = new AncientCityTemplate(
                    Collections.unmodifiableList(entries), Collections.unmodifiableList(jigsaws), sx, sy, sz);
            CACHE.put(resourcePath, result);
            return result;
        } catch (IOException | RuntimeException exception) {
            System.err.println("[AncientCity] Could not read " + resourcePath + ": " + exception);
            return empty();
        }
    }

    private static AncientCityTemplate empty() {
        return new AncientCityTemplate(Collections.emptyList(), Collections.emptyList(), 0, 0, 0);
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public int getSizeZ() {
        return sizeZ;
    }

    public List<JigsawConnector> getJigsaws() {
        return jigsaws;
    }

    /** Returns a local block position after the same clockwise Y rotation used by place(). */
    public Position transformPosition(int x, int y, int z, int rotation) {
        return switch (rotation & 3) {
            case 1 -> new Position(sizeZ - 1 - z, y, x);
            case 2 -> new Position(sizeX - 1 - x, y, sizeZ - 1 - z);
            case 3 -> new Position(z, y, sizeX - 1 - x);
            default -> new Position(x, y, z);
        };
    }

    private static Block resolveBlock(String name, NBTTagCompound properties) {
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        Block custom = Blocks.getBlockByName(id);
        if (custom != null) return custom;
        switch (id) {
            case "air":
            case "cave_air":
            case "void_air":
                return null;
            case "stone": return Block.stone;
            case "cobblestone": return Block.cobblestone;
            case "deepslate": return Blocks.deepslate;
            case "cobbled_deepslate": return Blocks.cobbledDeepslate;
            case "cobbled_deepslate_slab":
                return Blocks.cobbledDeepslateSlab;
            case "cobbled_deepslate_stairs": return Blocks.cobbledDeepslateStairs;
            case "cobbled_deepslate_wall": return Blocks.cobbledDeepslateWall;
            case "cracked_deepslate_bricks": return Blocks.crackedDeepslateBricks;
            case "cracked_deepslate_tiles": return Blocks.crackedDeepslateTiles;
            case "deepslate_brick_slab": return Blocks.deepslateBrickSlab;
            case "deepslate_brick_stairs": return Blocks.deepslateBrickStairs;
            case "deepslate_brick_wall": return Blocks.deepslateBrickWall;
            case "deepslate_tile_slab": return Blocks.deepslateTileSlab;
            case "deepslate_tile_stairs": return Blocks.deepslateTileStairs;
            case "deepslate_tile_wall": return Blocks.deepslateTileWall;
            case "polished_deepslate_slab": return Blocks.polishedDeepslateSlab;
            case "polished_deepslate_stairs": return Blocks.polishedDeepslateStairs;
            case "polished_deepslate_wall": return Blocks.polishedDeepslateWall;
            case "water": return Block.waterStill;
            case "lava": return Block.lavaStill;
            case "chest": return Block.chest;
            case "iron_bars": return Block.fenceIron;
            case "iron_block": return Block.blockIron;
            case "gold_block": return Block.blockGold;
            case "redstone_wire": return Block.redstoneWire;
            case "redstone_lamp": return booleanProperty(properties, "lit")
                    ? Block.redstoneLampActive : Block.redstoneLampIdle;
            case "glowstone": return Block.glowStone;
            case "soul_torch": return Blocks.soulTorch;
            case "soul_lantern": return Blocks.soulLantern;
            case "lantern": return Blocks.soulLantern;
            case "torch": return Block.torchWood;
            case "candle": return Blocks.candle;
            case "white_candle": return Blocks.whiteCandle;
            case "blue_ice": return Block.ice;
            case "packed_ice": return Block.ice;
            case "campfire": return Block.fire;
            case "furnace": return booleanProperty(properties, "lit")
                    ? Block.furnaceBurning : Block.furnaceIdle;
            case "glass": return Block.glass;
            case "glass_pane": return Block.thinGlass;
            case "ice": return Block.ice;
            case "dirt": return Block.dirt;
            case "grass_block": return Block.grass;
            case "snow": return Block.snow;
            case "soul_sand": return Block.slowSand;
            case "ladder": return Block.ladder;
            case "lever": return Block.lever;
            case "iron_trapdoor": return Block.trapdoor;
            case "note_block": return Block.music;
            case "piston_head": return Block.pistonExtension;
            case "sticky_piston": return Block.pistonStickyBase;
            case "redstone_torch": return booleanProperty(properties, "lit")
                    ? Block.torchRedstoneActive : Block.torchRedstoneIdle;
            case "redstone_wall_torch": return booleanProperty(properties, "lit")
                    ? Block.torchRedstoneActive : Block.torchRedstoneIdle;
            case "redstone_block": return Block.blockRedstone;
            case "repeater": return booleanProperty(properties, "powered")
                    ? Block.redstoneRepeaterActive : Block.redstoneRepeaterIdle;
            case "comparator": return booleanProperty(properties, "powered")
                    ? Block.redstoneComparatorActive : Block.redstoneComparatorIdle;
            case "stone_pressure_plate": return Block.pressurePlateStone;
            case "target": return Block.stone;
            case "skeleton_skull":
            case "skull": return Block.skull;
            case "lectern": return Block.workbench;
            case "wooden_shovel":
            case "golden_apple": return null;
            case "dark_oak_fence": return Blocks.darkOak.Fence;
            case "acacia_log": return Blocks.acacia.Log;
            case "dark_oak_log": return Blocks.darkOak.Log;
            case "cherry_log": return Blocks.cherry.Log;
            case "mangrove_log": return Blocks.mangrove.Log;
            case "stripped_acacia_log": return Blocks.acacia.StrippedLog;
            case "stripped_dark_oak_log": return Blocks.darkOak.StrippedLog;
            case "stripped_cherry_log": return Blocks.cherry.StrippedLog;
            case "stripped_mangrove_log": return Blocks.mangrove.StrippedLog;
            case "soul_fire": return Block.fire;
            case "jigsaw":
            case "structure_void":
            case "empty":
            case "connect_bottom":
            case "connect_bottom_left_corner":
            case "connect_bottom_right_corner":
            case "connect_left":
            case "connect_right":
            case "connect_structure":
            case "connect_top":
            case "connect_top_left_corner":
            case "connect_top_right_corner":
            case "connect_wall":
            case "ancient_city":
            case "city_anchor":
            case "chests": return null;
            case "stone_bricks": return Block.stoneBrick;
            case "polished_basalt": return Block.stone;
            case "polished_blackstone": return Block.stone;
            case "blackstone": return Block.stone;
            case "smooth_basalt": return Blocks.polishedDeepslate;
            case "oak_planks": return Block.planks;
            case "spruce_planks": return Block.planks;
            case "birch_planks": return Block.planks;
            case "jungle_planks": return Block.planks;
            // The newer wood sets are independent blocks in FutureMITE, not
            // metadata variants of the legacy BlockWood.  Passing their
            // modern metadata (4/5) to BlockWood makes BlockWood.getIcon()
            // report invalid metadata while the city chunk is rendered.
            case "acacia_planks": return Blocks.acacia.Planks;
            case "dark_oak_planks": return Blocks.darkOak.Planks;
            case "cherry_planks": return Blocks.cherry.Planks;
            case "mangrove_planks": return Blocks.mangrove.Planks;
            case "crimson_planks": return Blocks.crimsonPlanks;
            case "warped_planks": return Blocks.warpedPlanks;
            case "cyan_wool":
            case "blue_wool":
            case "light_blue_wool":
            case "black_wool":
            case "gray_wool": return Block.cloth;
            case "cyan_carpet":
            case "blue_carpet":
            case "light_blue_carpet":
            case "black_carpet":
            case "gray_carpet": return Block.cloth;
            default:
                // Unknown modern blocks remain visible instead of silently
                // dropping parts of the original city.
                return Block.stone;
        }
    }

    private static int resolveMetadata(String name, NBTTagCompound properties) {
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        if (id.equals("chest")) {
            return Block.chest.getMetadataForDirectionFacing(0, directionProperty(properties, "south"));
        }
        if (id.equals("furnace")) {
            return Block.furnaceIdle.getMetadataForDirectionFacing(0, directionProperty(properties, "north"));
        }
        if (id.equals("comparator")) {
            int metadata = Block.redstoneComparatorIdle.getMetadataForDirectionFacing(0,
                    directionProperty(properties, "north"));
            if ("subtract".equals(property(properties, "mode", "compare"))) metadata |= 4;
            return booleanProperty(properties, "powered") ? metadata | 8 : metadata;
        }
        if (id.equals("repeater")) {
            int delay = Math.max(1, Math.min(4, parseIntProperty(properties, "delay", 1)));
            int metadata = Block.redstoneRepeaterIdle.getMetadataForDirectionFacing(0,
                    directionProperty(properties, "north"));
            metadata |= (delay - 1) << 2;
            return booleanProperty(properties, "powered") ? metadata | 8 : metadata;
        }
        if (id.equals("ladder")) {
            return ((BlockLadder) Block.ladder).getDefaultMetadataForFaceMountedTo(faceFor(properties, "facing", "north"));
        }
        if (id.equals("iron_trapdoor")) {
            int metadata = ((BlockTrapDoor) Block.trapdoor).getDefaultMetadataForFaceMountedTo(faceFor(properties, "facing", "north"));
            if (booleanProperty(properties, "open")) metadata |= 4;
            if ("top".equals(property(properties, "half", "bottom"))) metadata |= 8;
            return metadata;
        }
        if (id.equals("lever")) {
            return leverMetadata(properties);
        }
        if (id.equals("sticky_piston")) {
            int metadata = Block.pistonStickyBase.getMetadataForDirectionFacing(0,
                    directionProperty(properties, "north"));
            return booleanProperty(properties, "extended") ? metadata | 8 : metadata;
        }
        if (id.equals("piston_head")) {
            int metadata = Block.pistonExtension.getMetadataForDirectionFacing(0,
                    directionProperty(properties, "north"));
            return "sticky".equals(property(properties, "type", "normal")) ? metadata | 8 : metadata;
        }
        if (id.equals("redstone_wall_torch")) {
            return ((BlockTorch) Block.torchRedstoneActive).getDefaultMetadataForFaceMountedTo(
                    faceFor(properties, "facing", "north"));
        }
        if (id.equals("redstone_torch") || id.equals("torch") || id.equals("soul_torch")) {
            Block torch = id.equals("soul_torch") ? Blocks.soulTorch : Block.torchRedstoneActive;
            return ((BlockTorch) torch).getDefaultMetadataForFaceMountedTo(EnumFace.TOP);
        }
        if (id.equals("skeleton_skull") || id.equals("skull")) {
            return 1;
        }
        if (id.equals("deepslate")) {
            return switch (property(properties, "axis", "y")) {
                case "x" -> 1;
                case "z" -> 2;
                default -> 0;
            };
        }
        if (id.equals("sculk_catalyst")) {
            return booleanProperty(properties, "bloom") ? 1 : 0;
        }
        if (id.equals("sculk_sensor") || id.equals("calibrated_sculk_sensor")) {
            int phase = switch (property(properties, "sculk_sensor_phase", "inactive")) {
                case "active" -> 1;
                case "cooldown" -> 2;
                default -> 0;
            };
            int facing = switch (property(properties, "facing", "north")) {
                case "east" -> 1;
                case "south" -> 2;
                case "west" -> 3;
                default -> 0;
            };
            return phase | (facing << 2);
        }
        if (id.equals("sculk_shrieker")) {
            return booleanProperty(properties, "can_summon") ? 1 : 0;
        }
        if (id.equals("soul_lantern")) {
            return booleanProperty(properties, "hanging") ? 0 : 1;
        }
        if (id.equals("candle") || id.endsWith("_candle")) {
            int candles = parseIntProperty(properties, "candles", 1);
            int metadata = Math.max(0, Math.min(3, candles - 1));
            return booleanProperty(properties, "lit") ? metadata | 4 : metadata;
        }
        if (id.endsWith("_slab")) {
            String type = property(properties, "type", "bottom");
            return "double".equals(type) ? 4 : ("top".equals(type) ? 8 : 0);
        }
        if (id.endsWith("_stairs")) {
            int metadata = switch (property(properties, "facing", "north")) {
                case "east" -> 0;
                case "west" -> 1;
                case "south" -> 2;
                default -> 3;
            };
            return "top".equals(property(properties, "half", "bottom")) ? metadata | 4 : metadata;
        }
        if (id.endsWith("_wall")) {
            return 0;
        }
        if (id.endsWith("_planks")) {
            switch (id) {
                case "spruce_planks": return 1;
                case "birch_planks": return 2;
                case "jungle_planks": return 3;
                // FutureMITE's post-1.6 wood blocks each use metadata 0.
                // Only the four legacy BlockWood variants above use the
                // vanilla metadata table.
                case "acacia_planks":
                case "dark_oak_planks":
                case "cherry_planks":
                case "mangrove_planks":
                case "crimson_planks":
                case "warped_planks":
                    return 0;
                default: return 0;
            }
        }
        if (id.equals("acacia_log") || id.equals("dark_oak_log")
                || id.equals("cherry_log") || id.equals("mangrove_log")
                || id.equals("stripped_acacia_log") || id.equals("stripped_dark_oak_log")
                || id.equals("stripped_cherry_log") || id.equals("stripped_mangrove_log")) {
            return 0;
        }
        switch (id) {
            case "light_blue_wool": case "light_blue_carpet": return 3;
            case "gray_wool": case "gray_carpet": return 7;
            case "cyan_wool": case "cyan_carpet": return 9;
            case "blue_wool": case "blue_carpet": return 11;
            case "black_wool": case "black_carpet": return 15;
            default: return 0;
        }
    }

    private static int leverMetadata(NBTTagCompound properties) {
        String face = property(properties, "face", "floor");
        EnumDirection direction = directionProperty(properties, "north");
        int metadata;
        if ("ceiling".equals(face)) {
            metadata = direction == EnumDirection.EAST || direction == EnumDirection.WEST ? 0 : 7;
        } else if ("floor".equals(face)) {
            metadata = direction == EnumDirection.NORTH || direction == EnumDirection.SOUTH ? 5 : 6;
        } else {
            metadata = ((BlockLever) Block.lever).getDefaultMetadataForFaceMountedTo(faceFor(properties, "facing", "north"));
        }
        return booleanProperty(properties, "powered") ? metadata | 8 : metadata;
    }

    private static EnumDirection directionProperty(NBTTagCompound properties, String fallback) {
        switch (property(properties, "facing", fallback)) {
            case "east": return EnumDirection.EAST;
            case "south": return EnumDirection.SOUTH;
            case "west": return EnumDirection.WEST;
            case "up": return EnumDirection.UP;
            case "down": return EnumDirection.DOWN;
            default: return EnumDirection.NORTH;
        }
    }

    private static EnumFace faceFor(NBTTagCompound properties, String key, String fallback) {
        switch (property(properties, key, fallback)) {
            case "east": return EnumFace.EAST;
            case "south": return EnumFace.SOUTH;
            case "west": return EnumFace.WEST;
            case "up": return EnumFace.TOP;
            case "down": return EnumFace.BOTTOM;
            default: return EnumFace.NORTH;
        }
    }

    private static String property(NBTTagCompound properties, String key, String fallback) {
        return properties == null || !properties.hasKey(key) ? fallback : properties.getString(key);
    }

    private static boolean booleanProperty(NBTTagCompound properties, String key) {
        return "true".equals(property(properties, key, "false"));
    }

    private static int parseIntProperty(NBTTagCompound properties, String key, int fallback) {
        try {
            return Integer.parseInt(property(properties, key, Integer.toString(fallback)));
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    private static boolean isAir(String name) {
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        return id.equals("air") || id.equals("cave_air") || id.equals("void_air");
    }

    private static NBTTagCompound rotateProperties(String name, NBTTagCompound properties, int rotation) {
        if (properties == null || (rotation & 3) == 0) return properties;
        NBTTagCompound rotated = (NBTTagCompound) properties.copy();
        if (rotated.hasKey("facing")) {
            rotated.setString("facing", rotateFacing(rotated.getString("facing"), rotation));
        }
        if (rotated.hasKey("axis")) {
            String axis = rotated.getString("axis");
            if ((rotation & 1) != 0 && ("x".equals(axis) || "z".equals(axis))) {
                rotated.setString("axis", "x".equals(axis) ? "z" : "x");
            }
        }
        if (rotated.hasKey("rotation") && (name.endsWith("skull") || name.endsWith("skeleton_skull"))) {
            int skullRotation = parseIntProperty(rotated, "rotation", 0);
            rotated.setString("rotation", Integer.toString((skullRotation + (rotation & 3) * 4) & 15));
        }
        rotateSides(rotated, rotation);
        return rotated;
    }

    private static String rotateFacing(String facing, int rotation) {
        if ("up".equals(facing) || "down".equals(facing)) return facing;
        String result = facing;
        for (int i = 0; i < (rotation & 3); ++i) {
            result = switch (result) {
                case "north" -> "east";
                case "east" -> "south";
                case "south" -> "west";
                case "west" -> "north";
                default -> result;
            };
        }
        return result;
    }

    private static void rotateSides(NBTTagCompound properties, int rotation) {
        if (!properties.hasKey("north") || !properties.hasKey("east")
                || !properties.hasKey("south") || !properties.hasKey("west")) return;
        String north = properties.getString("north");
        String east = properties.getString("east");
        String south = properties.getString("south");
        String west = properties.getString("west");
        String[] sides = {north, east, south, west};
        int turns = rotation & 3;
        properties.setString("north", sides[(0 - turns + 4) & 3]);
        properties.setString("east", sides[(1 - turns + 4) & 3]);
        properties.setString("south", sides[(2 - turns + 4) & 3]);
        properties.setString("west", sides[(3 - turns + 4) & 3]);
    }

    public void place(World world, int originX, int originY, int originZ, int rotation) {
        place(world, originX, originY, originZ, rotation, null, "", null);
    }

    public void place(World world, int originX, int originY, int originZ, int rotation,
                      Random random, String processor) {
        place(world, originX, originY, originZ, rotation, random, processor, null);
    }

    public void place(World world, int originX, int originY, int originZ, int rotation,
                      Random random, String processor, StructureBoundingBox placementBounds) {
        for (BlockEntry entry : blocks) {
            boolean jigsaw = "minecraft:jigsaw".equals(entry.name);
            if (entry.block == null && !entry.clears && !jigsaw) continue;
            int x = originX;
            int z = originZ;
            if ((rotation & 3) == 1) {
                x += sizeZ - 1 - entry.z;
                z += entry.x;
            } else if ((rotation & 3) == 2) {
                x += sizeX - 1 - entry.x;
                z += sizeZ - 1 - entry.z;
            } else if ((rotation & 3) == 3) {
                x += entry.z;
                z += sizeX - 1 - entry.x;
            } else {
                x += entry.x;
                z += entry.z;
            }
            int y = originY + entry.y;
            if (y >= 0 && y < 256
                    && (placementBounds == null || placementBounds.isVecInside(x, y, z))) {
                String blockName = entry.name;
                Block block = entry.block;
                NBTTagCompound properties = entry.properties;
                boolean clears = entry.clears;
                if (jigsaw) {
                    FinalState finalState = parseFinalState(entry.blockEntity);
                    blockName = finalState.name;
                    properties = finalState.properties;
                    block = resolveBlock(blockName, properties);
                    clears = block == null || isAir(blockName);
                }
                ProcessedState processed = processState(blockName, properties, processor, x, y, z);
                if (processed == null || isProtectedTarget(world, x, y, z, processor)) continue;
                blockName = processed.name;
                properties = processed.properties;
                block = resolveBlock(blockName, properties);
                clears = block == null || isAir(blockName);
                properties = rotateProperties(blockName, properties, rotation);
                int metadata = properties == null ? entry.metadata : resolveMetadata(blockName, properties);
                world.setBlock(x, y, z, clears ? 0 : block.blockID, metadata, 2);
                if (!jigsaw && !clears && block != null && entry.blockEntity != null) {
                    applyBlockEntity(world, random, x, y, z, entry.name, entry.blockEntity, properties);
                }
            }
        }
    }

    private static ProcessedState processState(String name, NBTTagCompound properties,
                                                String processor, int x, int y, int z) {
        if (processor == null || processor.isEmpty()) {
            return new ProcessedState(name, properties);
        }
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        boolean start = processor.endsWith("ancient_city_start_degradation");
        boolean generic = processor.endsWith("ancient_city_generic_degradation");
        boolean walls = processor.endsWith("ancient_city_walls_degradation");
        if (!start && !generic && !walls) return new ProcessedState(name, properties);

        long positionSeed = positionSeed(x, y, z);
        if ((generic || walls) && isAncientCityReplaceable(id)) {
            Random blockRotRandom = new Random(positionSeed);
            if (blockRotRandom.nextFloat() > 0.95F) return null;
        }
        Random ruleRandom = new Random(positionSeed);
        if ((start || generic || walls) && isRandomMatch(ruleRandom, id, "deepslate_bricks", 0.3F)) {
            return new ProcessedState("minecraft:cracked_deepslate_bricks", null);
        }
        if ((start || generic || walls) && isRandomMatch(ruleRandom, id, "deepslate_tiles", 0.3F)) {
            return new ProcessedState("minecraft:cracked_deepslate_tiles", null);
        }
        if (walls && isRandomMatch(ruleRandom, id, "deepslate_tile_slab", 0.3F)) {
            return new ProcessedState("minecraft:air", null);
        }
        if ((start || generic || walls) && isRandomMatch(ruleRandom, id, "soul_lantern", 0.05F)) {
            return new ProcessedState("minecraft:air", null);
        }
        return new ProcessedState(name, properties);
    }

    private static long positionSeed(int x, int y, int z) {
        long seed = (long) (x * 3129871) ^ (long) z * 116129781L ^ y;
        seed = seed * seed * 42317861L + seed * 11L;
        return seed >> 16;
    }

    private static boolean isRandomMatch(Random random, String id, String expected, float probability) {
        return expected.equals(id) && random.nextFloat() < probability;
    }

    private static boolean isAncientCityReplaceable(String id) {
        return id.equals("deepslate") || id.equals("deepslate_bricks") || id.equals("deepslate_tiles")
                || id.equals("deepslate_brick_slab") || id.equals("deepslate_tile_slab")
                || id.equals("deepslate_brick_stairs") || id.equals("deepslate_tile_wall")
                || id.equals("deepslate_brick_wall")
                || id.equals("cobbled_deepslate") || id.equals("cracked_deepslate_bricks")
                || id.equals("cracked_deepslate_tiles") || id.equals("gray_wool");
    }

    private static boolean isProtectedTarget(World world, int x, int y, int z, String processor) {
        if (processor == null || processor.isEmpty()) return false;
        Block existing = world.getBlock(x, y, z);
        return existing == Block.bedrock || existing == Block.mantleOrCore;
    }

    private static FinalState parseFinalState(NBTTagCompound jigsawNbt) {
        if (jigsawNbt == null || !jigsawNbt.hasKey("final_state")) {
            return new FinalState("minecraft:air", null);
        }
        String serialized = jigsawNbt.getString("final_state");
        int propertiesStart = serialized.indexOf('[');
        if (propertiesStart < 0 || !serialized.endsWith("]")) {
            return new FinalState(serialized, null);
        }
        String name = serialized.substring(0, propertiesStart);
        NBTTagCompound properties = new NBTTagCompound();
        String values = serialized.substring(propertiesStart + 1, serialized.length() - 1);
        for (String value : values.split(",")) {
            int equals = value.indexOf('=');
            if (equals > 0 && equals < value.length() - 1) {
                properties.setString(value.substring(0, equals).trim(), value.substring(equals + 1).trim());
            }
        }
        return new FinalState(name, properties);
    }

    private static void applyBlockEntity(World world, Random random, int x, int y, int z, String name,
                                          NBTTagCompound source, NBTTagCompound properties) {
        TileEntity tileEntity = world.getBlockTileEntity(x, y, z);
        if (tileEntity == null) return;
        NBTTagCompound nbt = (NBTTagCompound) source.copy();
        nbt.setInteger("x", x);
        nbt.setInteger("y", y);
        nbt.setInteger("z", z);
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        switch (id) {
            case "chest":
                if (tileEntity instanceof TileEntityChest chest) {
                    if (nbt.hasKey("Items")) {
                        AncientCityLoot.convertItemList(nbt);
                        tileEntity.readFromNBT(nbt);
                    } else if (nbt.hasKey("LootTable") && random != null) {
                        AncientCityLoot.fill(world, random, chest, y);
                    }
                }
                break;
            case "comparator":
                if (tileEntity instanceof TileEntityComparator) tileEntity.readFromNBT(nbt);
                break;
            case "furnace":
                if (tileEntity instanceof TileEntityFurnace && nbt.hasKey("Items")) {
                    AncientCityLoot.convertItemList(nbt);
                    tileEntity.readFromNBT(nbt);
                }
                break;
            case "note_block":
                if (tileEntity instanceof TileEntityNote) tileEntity.readFromNBT(nbt);
                break;
            case "skeleton_skull":
            case "skull":
                if (tileEntity instanceof TileEntitySkull) {
                    nbt.setByte("SkullType", (byte) 0);
                    nbt.setByte("Rot", (byte) parseIntProperty(properties, "rotation", 0));
                    tileEntity.readFromNBT(nbt);
                }
                break;
            default:
                break;
        }
    }

    public record Position(int x, int y, int z) {}

    public record JigsawConnector(int x, int y, int z, String name, String target,
                                  String pool, String orientation) {
        public Position position(AncientCityTemplate template, int rotation) {
            return template.transformPosition(x, y, z, rotation);
        }

        public String transformedOrientation(int rotation) {
            int turns = rotation & 3;
            String front = orientation;
            int separator = front.indexOf('_');
            if (separator > 0) front = front.substring(0, separator);
            String top = separator > 0 ? orientation.substring(separator + 1) : "up";
            if (!isHorizontal(front)) return front + "_" + top;
            for (int i = 0; i < turns; ++i) {
                front = switch (front) {
                    case "north" -> "east";
                    case "east" -> "south";
                    case "south" -> "west";
                    default -> "north";
                };
            }
            if (isHorizontal(top)) {
                for (int i = 0; i < turns; ++i) {
                    top = switch (top) {
                        case "north" -> "east";
                        case "east" -> "south";
                        case "south" -> "west";
                        default -> "north";
                    };
                }
            }
            return front + "_" + top;
        }

        private static boolean isHorizontal(String direction) {
            return "north".equals(direction) || "east".equals(direction)
                    || "south".equals(direction) || "west".equals(direction);
        }
    }

    private record FinalState(String name, NBTTagCompound properties) {}

    private record ProcessedState(String name, NBTTagCompound properties) {}

    private record BlockEntry(int x, int y, int z, Block block, String name,
                              NBTTagCompound properties, int metadata,
                              NBTTagCompound blockEntity, boolean clears) {}
}
