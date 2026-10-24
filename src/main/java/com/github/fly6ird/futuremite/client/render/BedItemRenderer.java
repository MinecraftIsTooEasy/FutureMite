package com.github.fly6ird.futuremite.client.render;

import com.github.fly6ird.futuremite.models.ModelBedItem;
import moddedmite.rustedironcore.api.model.BuiltInEntityRenderer;
import moddedmite.rustedironcore.api.model.JsonModelDisplayContext;
import net.minecraft.ItemStack;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class BedItemRenderer implements BuiltInEntityRenderer {

    private static final ModelBedItem MODEL = new ModelBedItem();
    private static final float MODEL_SCALE = 1.0F / 16.0F;

    private final ResourceLocation texture;

    public BedItemRenderer(String color) {
        this.texture = new ResourceLocation("futuremite:textures/entity/bed/" + color + ".png");
    }

    @Override
    public void render(ItemStack stack, JsonModelDisplayContext context) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(this.texture);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.renderPiece(false);
        this.renderPiece(true);
    }

    private void renderPiece(boolean foot) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, 0.5625F, foot ? -1.0F : 0.0F);
        GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
        GL11.glTranslatef(0.5F, 0.5F, 0.5F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
        if (foot) {
            MODEL.renderFoot(MODEL_SCALE);
        } else {
            MODEL.renderHead(MODEL_SCALE);
        }
        GL11.glPopMatrix();
    }
}
