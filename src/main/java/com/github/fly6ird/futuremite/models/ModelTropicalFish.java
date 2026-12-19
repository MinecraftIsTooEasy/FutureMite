package com.github.fly6ird.futuremite.models;

import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import net.minecraft.Entity;
import net.minecraft.Minecraft;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.ResourceLocation;
import net.minecraft.MathHelper;
import org.lwjgl.opengl.GL11;

public final class ModelTropicalFish extends ModelBase {
    private static final ResourceLocation SMALL_TEXTURE = new ResourceLocation("futuremite:textures/entity/fish/tropical_a.png");
    private static final ResourceLocation LARGE_TEXTURE = new ResourceLocation("futuremite:textures/entity/fish/tropical_b.png");
    private static final int[] COLORS = {
            0xF9FFFE, 0xF9801D, 0xC74EBD, 0x3AB3DA, 0xFED83D, 0x80C71F,
            0xF38BAA, 0x474F52, 0x9D9D97, 0x169C9C, 0x8932B8, 0x3C44AA,
            0x835432, 0x5E7C16, 0xB02E26, 0x1D1D21
    };

    private final ModelRenderer[] smallParts;
    private final ModelRenderer[] largeParts;
    private final ModelRenderer smallTail;
    private final ModelRenderer largeTail;

    public ModelTropicalFish() {
        this.textureWidth = 32;
        this.textureHeight = 32;

        ModelRenderer smallBody = this.part(0, 0, -1.0F, -1.5F, -3.0F, 2, 3, 6, 0.0F, 22.0F, 0.0F);
        this.smallTail = this.part(22, -6, 0.0F, -1.5F, 0.0F, 0, 3, 6, 0.0F, 22.0F, 3.0F);
        ModelRenderer smallRightFin = this.part(2, 16, -2.0F, -1.0F, 0.0F, 2, 2, 0, -1.0F, 22.5F, 0.0F);
        smallRightFin.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer smallLeftFin = this.part(2, 12, 0.0F, -1.0F, 0.0F, 2, 2, 0, 1.0F, 22.5F, 0.0F);
        smallLeftFin.rotateAngleY = -(float) Math.PI / 4.0F;
        ModelRenderer smallTopFin = this.part(10, -5, 0.0F, -3.0F, 0.0F, 0, 3, 6, 0.0F, 20.5F, -3.0F);
        this.smallParts = new ModelRenderer[]{smallBody, this.smallTail, smallRightFin, smallLeftFin, smallTopFin};

        ModelRenderer largeBody = this.part(0, 20, -1.0F, -3.0F, -3.0F, 2, 6, 6, 0.0F, 19.0F, 0.0F);
        this.largeTail = this.part(21, 16, 0.0F, -3.0F, 0.0F, 0, 6, 5, 0.0F, 19.0F, 3.0F);
        ModelRenderer largeRightFin = this.part(2, 16, -2.0F, 0.0F, 0.0F, 2, 2, 0, -1.0F, 20.0F, 0.0F);
        largeRightFin.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer largeLeftFin = this.part(2, 12, 0.0F, 0.0F, 0.0F, 2, 2, 0, 1.0F, 20.0F, 0.0F);
        largeLeftFin.rotateAngleY = -(float) Math.PI / 4.0F;
        ModelRenderer largeTopFin = this.part(20, 11, 0.0F, -4.0F, 0.0F, 0, 4, 6, 0.0F, 16.0F, -3.0F);
        ModelRenderer largeBottomFin = this.part(20, 21, 0.0F, 0.0F, 0.0F, 0, 4, 6, 0.0F, 22.0F, -3.0F);
        this.largeParts = new ModelRenderer[]{largeBody, this.largeTail, largeRightFin, largeLeftFin,
                largeTopFin, largeBottomFin};
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        float speed = entity.isInWater() ? 1.0F : 1.5F;
        float angle = -speed * 0.45F * MathHelper.sin(0.6F * ageInTicks);
        this.smallTail.rotateAngleY = angle;
        this.largeTail.rotateAngleY = angle;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        EntityTropicalFish fish = (EntityTropicalFish) entity;
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        ModelRenderer[] parts = fish.isLargeVariant() ? this.largeParts : this.smallParts;
        int baseColor = COLORS[fish.getBaseColorId() & 15];
        int patternColor = COLORS[fish.getPatternColorId() & 15];
        ResourceLocation baseTexture = fish.isLargeVariant() ? LARGE_TEXTURE : SMALL_TEXTURE;

        GL11.glColor4f(red(baseColor), green(baseColor), blue(baseColor), 1.0F);
        this.renderParts(parts, scale);

        ResourceLocation patternTexture = this.getPatternTexture(fish);
        int previousDepthFunction = GL11.glGetInteger(GL11.GL_DEPTH_FUNC);
        GL11.glDepthFunc(GL11.GL_LEQUAL);
        Minecraft.theMinecraft.getTextureManager().bindTexture(patternTexture);
        GL11.glColor4f(red(patternColor), green(patternColor), blue(patternColor), 1.0F);
        this.renderParts(parts, scale);

        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDepthFunc(previousDepthFunction);
        Minecraft.theMinecraft.getTextureManager().bindTexture(baseTexture);
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth,
                               float pointX, float pointY, float pointZ) {
        ModelRenderer part = new ModelRenderer(this, u, v);
        part.addBox(x, y, z, width, height, depth);
        part.setRotationPoint(pointX, pointY, pointZ);
        return part;
    }

    private void renderParts(ModelRenderer[] parts, float scale) {
        for (ModelRenderer part : parts) {
            part.render(scale);
        }
    }

    private ResourceLocation getPatternTexture(EntityTropicalFish fish) {
        boolean large = fish.isLargeVariant();
        int pattern = fish.getPatternId() % 6 + 1;
        String model = large ? "b" : "a";
        return new ResourceLocation("futuremite:textures/entity/fish/tropical_" + model + "_pattern_" + pattern + ".png");
    }

    private static float red(int color) {
        return (color >> 16 & 255) / 255.0F;
    }

    private static float green(int color) {
        return (color >> 8 & 255) / 255.0F;
    }

    private static float blue(int color) {
        return (color & 255) / 255.0F;
    }
}
