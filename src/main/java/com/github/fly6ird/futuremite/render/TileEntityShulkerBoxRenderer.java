package com.github.fly6ird.futuremite.render;

import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.models.ModelShulker;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.EnumFacing;
import net.minecraft.ResourceLocation;
import net.minecraft.TileEntity;
import net.minecraft.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

public final class TileEntityShulkerBoxRenderer extends TileEntitySpecialRenderer {

    private final ModelShulker model = new ModelShulker();

    @Override
    public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTick) {
        TileEntityShulkerBox box = (TileEntityShulkerBox) tile;
        BlockShulkerBox block = (BlockShulkerBox) box.getBlockType();
        bindTexture(texture(block.getColor()));
        renderModel(model, EnumFacing.getFront(box.getBlockMetadata()), box.getProgress(partialTick), x, y, z);
    }

    public static ResourceLocation texture(String color) {
        return new ResourceLocation("minecraft:textures/entity/shulker/shulker"
                + (color.isEmpty() ? "" : "_" + color) + ".png");
    }

    public static void renderModel(ModelShulker model, EnumFacing facing, float progress,
                                    double x, double y, double z) {
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_CURRENT_BIT);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glColor4f(1, 1, 1, 1);
        GL11.glPushMatrix();
        // Vanilla ShulkerBoxRenderer: center, scale, facing quaternion, model-axis conversion.
        GL11.glTranslated(x + 0.5D, y + 0.5D, z + 0.5D);
        GL11.glScalef(0.9995F, 0.9995F, 0.9995F);
        ShulkerModelTransforms.applyDirectionRotation(facing);
        GL11.glScalef(1, -1, -1);
        GL11.glTranslatef(0, -1, 0);
        model.lid.setRotationPoint(0, 24 - progress * 8, 0);
        model.lid.rotateAngleY = progress * 270 * (float) Math.PI / 180;
        model.base.render(0.0625F);
        model.lid.render(0.0625F);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }
}
