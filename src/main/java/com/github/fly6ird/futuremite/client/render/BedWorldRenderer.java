package com.github.fly6ird.futuremite.client.render;

import net.minecraft.Block;
import net.minecraft.BlockBed;
import net.minecraft.IBlockAccess;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;
import net.minecraft.Tessellator;
import net.minecraft.TextureMap;

import java.util.IdentityHashMap;
import java.util.Map;

/** Emits the vanilla modern bed model into the legacy block tessellator. */
public final class BedWorldRenderer {

    private static final Map<Block, ResourceLocation> BED_TEXTURES = new IdentityHashMap<>();
    private static final double TEXTURE_SIZE = 64.0D;
    private static final double MODEL_SCALE = 1.0D / 16.0D;

    public static void registerTexture(Block block, ResourceLocation texture) {
        BED_TEXTURES.put(block, texture);
    }

    public static boolean render(Block block, IBlockAccess blockAccess, int x, int y, int z) {
        ResourceLocation texture = BED_TEXTURES.get(block);
        if (texture == null) {
            return false;
        }

        int metadata = blockAccess.getBlockMetadata(x, y, z);
        boolean head = BlockBed.isBlockHeadOfBed(metadata);
        int direction = metadata & 3;
        int brightness = getBedBrightness(block, blockAccess, x, y, z, head, direction);

        Tessellator tessellator = Tessellator.instance;
        boolean wasDrawing = tessellator.isDrawing;
        if (wasDrawing) {
            tessellator.draw();
        }

        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        tessellator.startDrawingQuads();
        tessellator.setBrightness(brightness);
        tessellator.setColorOpaque_F(1.0F, 1.0F, 1.0F);

        float bedRotation = direction * 90.0F;
        if (head) {
            renderHead(tessellator, x, y, z, bedRotation);
        } else {
            renderFoot(tessellator, x, y, z, bedRotation);
        }

        tessellator.draw();
        Minecraft.getMinecraft().getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        if (wasDrawing) {
            tessellator.startDrawingQuads();
        }
        return true;
    }

    private static int getBedBrightness(Block block, IBlockAccess blockAccess,
                                        int x, int y, int z, boolean head, int direction) {
        int brightness = block.getMixedBrightnessForBlock(blockAccess, x, y, z);
        int partnerX = x;
        int partnerZ = z;
        switch (direction) {
            case 0 -> partnerZ += head ? -1 : 1;
            case 1 -> partnerX += head ? 1 : -1;
            case 2 -> partnerZ += head ? 1 : -1;
            case 3 -> partnerX += head ? -1 : 1;
            default -> {
                return brightness;
            }
        }

        if (blockAccess.getBlockId(partnerX, y, partnerZ) != block.blockID) {
            return brightness;
        }
        int partnerMetadata = blockAccess.getBlockMetadata(partnerX, y, partnerZ);
        if (BlockBed.isBlockHeadOfBed(partnerMetadata) == head) {
            return brightness;
        }

        int partnerBrightness = block.getMixedBrightnessForBlock(blockAccess, partnerX, y, partnerZ);
        int sky = Math.max(brightness >>> 20, partnerBrightness >>> 20);
        int blockLight = Math.max((brightness >>> 4) & 15, (partnerBrightness >>> 4) & 15);
        return (sky << 20) | (blockLight << 4);
    }

    private static void renderHead(Tessellator tessellator, int blockX, int blockY, int blockZ,
                                   float bedRotation) {
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 6.0F, 0, 0, 90.0F, 0.0F);
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                0.0F, 6.0F, 0.0F, 3.0F, 3.0F, 3.0F, 50, 6, 90.0F, 90.0F);
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                -16.0F, 6.0F, 0.0F, 3.0F, 3.0F, 3.0F, 50, 18, 90.0F, 180.0F);
    }

    private static void renderFoot(Tessellator tessellator, int blockX, int blockY, int blockZ,
                                   float bedRotation) {
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 6.0F, 0, 22, 90.0F, 0.0F);
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                0.0F, 6.0F, -16.0F, 3.0F, 3.0F, 3.0F, 50, 0, 90.0F, 0.0F);
        renderCube(tessellator, blockX, blockY, blockZ, bedRotation,
                -16.0F, 6.0F, -16.0F, 3.0F, 3.0F, 3.0F, 50, 12, 90.0F, 270.0F);
    }

    private static void renderCube(Tessellator tessellator, int blockX, int blockY, int blockZ,
                                   float bedRotation, float x, float y, float z,
                                   float width, float height, float depth,
                                   int textureU, int textureV, float rotateX, float rotateZ) {
        Point[] points = new Point[]{
                transform(x, y, z, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x + width, y, z, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x + width, y + height, z, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x, y + height, z, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x, y, z + depth, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x + width, y, z + depth, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x + width, y + height, z + depth, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation),
                transform(x, y + height, z + depth, rotateX, rotateZ, blockX, blockY, blockZ, bedRotation)
        };

        emitFace(tessellator, points[5], points[1], points[2], points[6],
                textureU + (int) depth + (int) width + (int) depth, textureV + (int) depth,
                textureU + (int) depth + (int) width, textureV + (int) depth,
                textureU + (int) depth + (int) width, textureV + (int) depth + (int) height,
                textureU + (int) depth + (int) width + (int) depth, textureV + (int) depth + (int) height);
        emitFace(tessellator, points[0], points[4], points[7], points[3],
                textureU + (int) depth, textureV + (int) depth,
                textureU, textureV + (int) depth,
                textureU, textureV + (int) depth + (int) height,
                textureU + (int) depth, textureV + (int) depth + (int) height);
        emitFace(tessellator, points[5], points[4], points[0], points[1],
                textureU + (int) depth + (int) width, textureV,
                textureU + (int) depth, textureV,
                textureU + (int) depth, textureV + (int) height,
                textureU + (int) depth + (int) width, textureV + (int) height);
        emitFace(tessellator, points[2], points[3], points[7], points[6],
                textureU + (int) depth + (int) width + (int) width, textureV + (int) depth,
                textureU + (int) depth + (int) width, textureV + (int) depth,
                textureU + (int) depth + (int) width, textureV,
                textureU + (int) depth + (int) width + (int) width, textureV);
        emitFace(tessellator, points[1], points[0], points[3], points[2],
                textureU + (int) depth + (int) width, textureV + (int) depth,
                textureU + (int) depth, textureV + (int) depth,
                textureU + (int) depth, textureV + (int) depth + (int) height,
                textureU + (int) depth + (int) width, textureV + (int) depth + (int) height);
        emitFace(tessellator, points[4], points[5], points[6], points[7],
                textureU + (int) depth + (int) width + (int) width + (int) depth, textureV + (int) depth,
                textureU + (int) depth + (int) width + (int) width + (int) depth + (int) width, textureV + (int) depth,
                textureU + (int) depth + (int) width + (int) width + (int) depth + (int) width, textureV + (int) depth + (int) height,
                textureU + (int) depth + (int) width + (int) width + (int) depth, textureV + (int) depth + (int) height);
    }

    private static Point transform(float x, float y, float z, float rotateX, float rotateZ,
                                   int blockX, int blockY, int blockZ, float bedRotation) {
        double px = x / 16.0D;
        double py = y / 16.0D;
        double pz = z / 16.0D;

        // ModelPart applies Z, Y, X rotations to its matrix, so the point sees X, Y, Z.
        Point point = rotateX(new Point(px, py, pz), rotateX);
        point = rotateZ(point, rotateZ);

        point = translate(point, -0.5D, -0.5D, -0.5D);
        point = rotateZ(point, 180.0F + bedRotation);
        point = translate(point, 0.5D, 0.5D, 0.5D);
        point = rotateX(point, 90.0F);
        point = translate(point, 0.0D, 0.5625D, 0.0D);
        return translate(point, blockX, blockY, blockZ);
    }

    private static Point translate(Point point, double x, double y, double z) {
        return new Point(point.x + x, point.y + y, point.z + z);
    }

    private static Point rotateX(Point point, double degrees) {
        double radians = Math.toRadians(degrees);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        return new Point(point.x, point.y * cos - point.z * sin, point.y * sin + point.z * cos);
    }

    private static Point rotateZ(Point point, double degrees) {
        double radians = Math.toRadians(degrees);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        return new Point(point.x * cos - point.y * sin, point.x * sin + point.y * cos, point.z);
    }

    private static void emitFace(Tessellator tessellator,
                                 Point p0, Point p1, Point p2, Point p3,
                                 double u0, double v0, double u1, double v1,
                                 double u2, double v2, double u3, double v3) {
        double ax = p1.x - p0.x;
        double ay = p1.y - p0.y;
        double az = p1.z - p0.z;
        double bx = p1.x - p2.x;
        double by = p1.y - p2.y;
        double bz = p1.z - p2.z;
        double nx = by * az - bz * ay;
        double ny = bz * ax - bx * az;
        double nz = bx * ay - by * ax;
        double length = Math.sqrt(nx * nx + ny * ny + nz * nz);
        tessellator.setNormal((float) (nx / length), (float) (ny / length), (float) (nz / length));
        addVertex(tessellator, p0, u0, v0);
        addVertex(tessellator, p1, u1, v1);
        addVertex(tessellator, p2, u2, v2);
        addVertex(tessellator, p3, u3, v3);
    }

    private static void addVertex(Tessellator tessellator, Point point, double u, double v) {
        tessellator.addVertexWithUV(point.x, point.y, point.z, u / TEXTURE_SIZE, v / TEXTURE_SIZE);
    }

    private record Point(double x, double y, double z) {
    }
}
