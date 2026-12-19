package com.github.fly6ird.futuremite.render;

import net.minecraft.EnumFacing;
import org.lwjgl.opengl.GL11;

public final class ShulkerModelTransforms {

    public static void applyDirectionRotation(EnumFacing facing) {
        // Vanilla Direction.getRotation: Quaternionf.rotationXYZ is Rx * Ry * Rz.
        switch (facing) {
            case DOWN -> GL11.glRotatef(180, 1, 0, 0);
            case NORTH -> {
                GL11.glRotatef(90, 1, 0, 0);
                GL11.glRotatef(180, 0, 0, 1);
            }
            case SOUTH -> GL11.glRotatef(90, 1, 0, 0);
            case WEST -> {
                GL11.glRotatef(90, 1, 0, 0);
                GL11.glRotatef(90, 0, 0, 1);
            }
            case EAST -> {
                GL11.glRotatef(90, 1, 0, 0);
                GL11.glRotatef(-90, 0, 0, 1);
            }
            default -> { }
        }
    }
}
