package com.github.fly6ird.futuremite.ancientcity.world;

import net.minecraft.ChunkPosition;
import net.minecraft.MapGenStructure;
import net.minecraft.NBTTagCompound;
import net.minecraft.StructureBoundingBox;
import net.minecraft.StructureComponent;
import net.minecraft.StructureStart;
import net.minecraft.World;

import java.util.List;
import java.util.Random;

/** Persistent, chunk-partitioned Ancient City generation for the MITE underworld. */
public final class AncientCityStructure extends MapGenStructure {

    public static final String STRUCTURE_ID = "AncientCityStart";
    public static final String TEMPLATE_PIECE_ID = "AncientCityPiece";
    public static final String FEATURE_PIECE_ID = "AncientCityFeature";

    private static final int SPACING = 24;
    private static final int SEPARATION = 8;
    private static final int SALT = 20083232;
    private static final int LOCATE_REGION_RADIUS = 100;
    /** MITE's underworld structure floor is Y=underworld_y_offset+24 (144). */
    private static final int UNDERWORLD_FLOOR_OFFSET = 24;
    private static final int CITY_ANCHOR_ABOVE_TEMPLATE_FLOOR = 24;

    public AncientCityStructure() {
        this.range = 8;
    }

    @Override
    public String func_143025_a() {
        return "AncientCity";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
        int regionX = Math.floorDiv(chunkX, SPACING);
        int regionZ = Math.floorDiv(chunkZ, SPACING);
        Random placementRandom = placementRandom(worldObj, regionX, regionZ);
        int bound = SPACING - SEPARATION;
        int candidateX = regionX * SPACING + placementRandom.nextInt(bound);
        int candidateZ = regionZ * SPACING + placementRandom.nextInt(bound);
        // Do not query World here. During chunk preparation the underworld
        // provider reports every chunk as existing; a block/height lookup
        // would recursively generate the same chunk and stall world loading.
        return chunkX == candidateX && chunkZ == candidateZ;
    }

    public ChunkPosition locateAt(World world, int x, int y, int z) {
        int startRegionX = Math.floorDiv(x >> 4, SPACING);
        int startRegionZ = Math.floorDiv(z >> 4, SPACING);
        int bound = SPACING - SEPARATION;
        for (int radius = 0; radius < LOCATE_REGION_RADIUS; ++radius) {
            for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
                    if (Math.max(Math.abs(offsetX), Math.abs(offsetZ)) != radius) continue;
                    int regionX = startRegionX + offsetX;
                    int regionZ = startRegionZ + offsetZ;
                    Random placementRandom = placementRandom(world, regionX, regionZ);
                    int chunkX = regionX * SPACING + placementRandom.nextInt(bound);
                    int chunkZ = regionZ * SPACING + placementRandom.nextInt(bound);
                    return new ChunkPosition(
                            (chunkX << 4) + 8,
                            world.underworld_y_offset + UNDERWORLD_FLOOR_OFFSET,
                            (chunkZ << 4) + 8);
                }
            }
        }
        return null;
    }

    public int getLocateRadius() {
        return LOCATE_REGION_RADIUS * SPACING;
    }

    private static Random placementRandom(World world, int regionX, int regionZ) {
        long seed = (long) regionX * 341873128712L
                + (long) regionZ * 132897987541L
                + world.getSeed()
                + SALT;
        return new Random(seed);
    }

    @Override
    protected StructureStart getStructureStart(int chunkX, int chunkZ) {
        return new Start(worldObj, rand, chunkX, chunkZ);
    }

    public static final class Start extends StructureStart {

        public Start() {
        }

        @SuppressWarnings("unchecked")
        private Start(World world, Random random, int chunkX, int chunkZ) {
            super(chunkX, chunkZ);
            int x = (chunkX << 4) + 8;
            int z = (chunkZ << 4) + 8;
            int y = world.underworld_y_offset
                    + UNDERWORLD_FLOOR_OFFSET
                    + CITY_ANCHOR_ABOVE_TEMPLATE_FLOOR;
            List<AncientCityGenerator.PieceDefinition> definitions =
                    AncientCityGenerator.assemble(random, x, y, z);
            for (AncientCityGenerator.PieceDefinition definition : definitions) {
                components.add(definition.isFeature()
                        ? new FeaturePiece(definition)
                        : new TemplatePiece(definition));
            }
            updateBoundingBox();
        }

        @Override
        public boolean isSizeableStructure() {
            return !components.isEmpty();
        }
    }

    public static final class TemplatePiece extends StructureComponent {
        private String template = "";
        private String processor = "";
        private int originX;
        private int originY;
        private int originZ;
        private int rotation;

        public TemplatePiece() {
        }

        private TemplatePiece(AncientCityGenerator.PieceDefinition definition) {
            super(0);
            template = definition.template();
            processor = definition.processor();
            originX = definition.x();
            originY = definition.y();
            originZ = definition.z();
            rotation = definition.rotation();

            AncientCityTemplate loaded = AncientCityTemplate.load(template);
            int width = (rotation & 1) == 0 ? loaded.getSizeX() : loaded.getSizeZ();
            int depth = (rotation & 1) == 0 ? loaded.getSizeZ() : loaded.getSizeX();
            boundingBox = new StructureBoundingBox(
                    originX, originY, originZ,
                    originX + Math.max(1, width) - 1,
                    originY + Math.max(1, loaded.getSizeY()) - 1,
                    originZ + Math.max(1, depth) - 1);
        }

        @Override
        protected void func_143012_a(NBTTagCompound nbt) {
            nbt.setString("Template", template);
            nbt.setString("Processor", processor);
            nbt.setInteger("OriginX", originX);
            nbt.setInteger("OriginY", originY);
            nbt.setInteger("OriginZ", originZ);
            nbt.setInteger("Rotation", rotation);
        }

        @Override
        protected void func_143011_b(NBTTagCompound nbt) {
            template = nbt.getString("Template");
            processor = nbt.getString("Processor");
            originX = nbt.getInteger("OriginX");
            originY = nbt.getInteger("OriginY");
            originZ = nbt.getInteger("OriginZ");
            rotation = nbt.getInteger("Rotation");
        }

        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox chunkBounds) {
            AncientCityTemplate.load(template).place(
                    world, originX, originY, originZ, rotation, random, processor, chunkBounds);
            return true;
        }
    }

    public static final class FeaturePiece extends StructureComponent {
        private String feature = "";
        private int originX;
        private int originY;
        private int originZ;
        private boolean generated;

        public FeaturePiece() {
        }

        private FeaturePiece(AncientCityGenerator.PieceDefinition definition) {
            super(0);
            feature = definition.feature();
            originX = definition.x();
            originY = definition.y();
            originZ = definition.z();
            boundingBox = new StructureBoundingBox(originX, originY, originZ, originX, originY, originZ);
        }

        @Override
        protected void func_143012_a(NBTTagCompound nbt) {
            nbt.setString("Feature", feature);
            nbt.setInteger("OriginX", originX);
            nbt.setInteger("OriginY", originY);
            nbt.setInteger("OriginZ", originZ);
            nbt.setBoolean("Generated", generated);
        }

        @Override
        protected void func_143011_b(NBTTagCompound nbt) {
            feature = nbt.getString("Feature");
            originX = nbt.getInteger("OriginX");
            originY = nbt.getInteger("OriginY");
            originZ = nbt.getInteger("OriginZ");
            generated = nbt.getBoolean("Generated");
        }

        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox chunkBounds) {
            if (!generated && chunkBounds.isVecInside(originX, originY, originZ)) {
                generated = true;
                if ("minecraft:sculk_patch_ancient_city".equals(feature)) {
                    AncientCitySculkPatch.generate(world, random, originX, originY, originZ);
                }
            }
            return true;
        }
    }
}
