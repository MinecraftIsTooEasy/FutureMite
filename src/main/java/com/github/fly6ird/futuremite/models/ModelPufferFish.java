package com.github.fly6ird.futuremite.models;

import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import net.minecraft.Entity;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.MathHelper;

public final class ModelPufferFish extends ModelBase {
    private final ModelRenderer[] smallParts;
    private final ModelRenderer[] midParts;
    private final ModelRenderer[] bigParts;
    private final ModelRenderer smallRightFin;
    private final ModelRenderer smallLeftFin;
    private final ModelRenderer midRightFin;
    private final ModelRenderer midLeftFin;
    private final ModelRenderer bigRightFin;
    private final ModelRenderer bigLeftFin;

    public ModelPufferFish() {
        this.textureWidth = 32;
        this.textureHeight = 32;

        ModelRenderer smallBody = this.part(0, 27, -1.5F, -2.0F, -1.5F, 3, 2, 3, 0.0F, 23.0F, 0.0F);
        ModelRenderer smallRightEye = this.part(24, 6, -1.5F, 0.0F, -1.5F, 1, 1, 1, 0.0F, 20.0F, 0.0F);
        ModelRenderer smallLeftEye = this.part(28, 6, 0.5F, 0.0F, -1.5F, 1, 1, 1, 0.0F, 20.0F, 0.0F);
        ModelRenderer smallBackFin = this.part(-3, 0, -1.5F, 0.0F, 0.0F, 3, 0, 3, 0.0F, 22.0F, 1.5F);
        this.smallRightFin = this.part(25, 0, -1.0F, 0.0F, 0.0F, 1, 0, 2, -1.5F, 22.0F, -1.5F);
        this.smallLeftFin = this.part(25, 0, 0.0F, 0.0F, 0.0F, 1, 0, 2, 1.5F, 22.0F, -1.5F);
        this.smallParts = new ModelRenderer[]{smallBody, smallRightEye, smallLeftEye, smallBackFin,
                this.smallRightFin, this.smallLeftFin};

        ModelRenderer midBody = this.part(12, 22, -2.5F, -5.0F, -2.5F, 5, 5, 5, 0.0F, 22.0F, 0.0F);
        this.midRightFin = this.part(24, 0, -2.0F, 0.0F, 0.0F, 2, 0, 2, -2.5F, 17.0F, -1.5F);
        this.midLeftFin = this.part(24, 3, 0.0F, 0.0F, 0.0F, 2, 0, 2, 2.5F, 17.0F, -1.5F);
        ModelRenderer midTopFront = this.part(15, 16, -2.5F, -1.0F, 0.0F, 5, 1, 1, 0.0F, 17.0F, -2.5F);
        midTopFront.rotateAngleX = (float) Math.PI / 4.0F;
        ModelRenderer midTopBack = this.part(10, 16, -2.5F, -1.0F, -1.0F, 5, 1, 1, 0.0F, 17.0F, 2.5F);
        midTopBack.rotateAngleX = -(float) Math.PI / 4.0F;
        ModelRenderer midRightFront = this.part(8, 16, -1.0F, -5.0F, 0.0F, 1, 5, 1, -2.5F, 22.0F, -2.5F);
        midRightFront.rotateAngleY = -(float) Math.PI / 4.0F;
        ModelRenderer midRightBack = this.part(8, 16, -1.0F, -5.0F, 0.0F, 1, 5, 1, -2.5F, 22.0F, 2.5F);
        midRightBack.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer midLeftBack = this.part(4, 16, 0.0F, -5.0F, 0.0F, 1, 5, 1, 2.5F, 22.0F, 2.5F);
        midLeftBack.rotateAngleY = -(float) Math.PI / 4.0F;
        ModelRenderer midLeftFront = this.part(0, 16, 0.0F, -5.0F, 0.0F, 1, 5, 1, 2.5F, 22.0F, -2.5F);
        midLeftFront.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer midBottomBack = this.part(8, 22, 0.0F, 0.0F, 0.0F, 1, 1, 1, 0.5F, 22.0F, 2.5F);
        midBottomBack.rotateAngleX = (float) Math.PI / 4.0F;
        ModelRenderer midBottomFront = this.part(17, 21, -2.5F, 0.0F, 0.0F, 5, 1, 1, 0.0F, 22.0F, -2.5F);
        midBottomFront.rotateAngleX = -(float) Math.PI / 4.0F;
        this.midParts = new ModelRenderer[]{midBody, this.midRightFin, this.midLeftFin, midTopFront, midTopBack,
                midRightFront, midRightBack, midLeftBack, midLeftFront, midBottomBack, midBottomFront};

        ModelRenderer bigBody = this.part(0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, 22.0F, 0.0F);
        this.bigRightFin = this.part(24, 0, -2.0F, 0.0F, -1.0F, 2, 1, 2, -4.0F, 15.0F, -2.0F);
        this.bigLeftFin = this.part(24, 3, 0.0F, 0.0F, -1.0F, 2, 1, 2, 4.0F, 15.0F, -2.0F);
        ModelRenderer bigTopFront = this.part(15, 17, -4.0F, -1.0F, 0.0F, 8, 1, 0, 0.0F, 14.0F, -4.0F);
        bigTopFront.rotateAngleX = (float) Math.PI / 4.0F;
        ModelRenderer bigTopMiddle = this.part(14, 16, -4.0F, -1.0F, 0.0F, 8, 1, 1, 0.0F, 14.0F, 0.0F);
        ModelRenderer bigTopBack = this.part(23, 18, -4.0F, -1.0F, 0.0F, 8, 1, 0, 0.0F, 14.0F, 4.0F);
        bigTopBack.rotateAngleX = -(float) Math.PI / 4.0F;
        ModelRenderer bigRightFront = this.part(5, 17, -1.0F, -8.0F, 0.0F, 1, 8, 0, -4.0F, 22.0F, -4.0F);
        bigRightFront.rotateAngleY = -(float) Math.PI / 4.0F;
        ModelRenderer bigLeftFront = this.part(1, 17, 0.0F, -8.0F, 0.0F, 1, 8, 0, 4.0F, 22.0F, -4.0F);
        bigLeftFront.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer bigBottomFront = this.part(15, 20, -4.0F, 0.0F, 0.0F, 8, 1, 0, 0.0F, 22.0F, -4.0F);
        bigBottomFront.rotateAngleX = -(float) Math.PI / 4.0F;
        ModelRenderer bigBottomMiddle = this.part(15, 20, -4.0F, 0.0F, 0.0F, 8, 1, 0, 0.0F, 22.0F, 0.0F);
        ModelRenderer bigBottomBack = this.part(15, 20, -4.0F, 0.0F, 0.0F, 8, 1, 0, 0.0F, 22.0F, 4.0F);
        bigBottomBack.rotateAngleX = (float) Math.PI / 4.0F;
        ModelRenderer bigRightBack = this.part(9, 17, -1.0F, -8.0F, 0.0F, 1, 8, 0, -4.0F, 22.0F, 4.0F);
        bigRightBack.rotateAngleY = (float) Math.PI / 4.0F;
        ModelRenderer bigLeftBack = this.part(9, 17, 0.0F, -8.0F, 0.0F, 1, 8, 0, 4.0F, 22.0F, 4.0F);
        bigLeftBack.rotateAngleY = -(float) Math.PI / 4.0F;
        this.bigParts = new ModelRenderer[]{bigBody, this.bigRightFin, this.bigLeftFin, bigTopFront, bigTopMiddle,
                bigTopBack, bigRightFront, bigLeftFront, bigBottomFront, bigBottomMiddle, bigBottomBack,
                bigRightBack, bigLeftBack};
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        float sway = 0.4F * MathHelper.sin(ageInTicks * 0.2F);
        this.smallRightFin.rotateAngleZ = -0.2F + sway;
        this.smallLeftFin.rotateAngleZ = 0.2F - sway;
        this.midRightFin.rotateAngleZ = -0.2F + sway;
        this.midLeftFin.rotateAngleZ = 0.2F - sway;
        this.bigRightFin.rotateAngleZ = -0.2F + sway;
        this.bigLeftFin.rotateAngleZ = 0.2F - sway;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        int puffState = ((EntityPufferFish) entity).getPuffState();
        ModelRenderer[] parts = puffState == EntityPufferFish.STATE_SMALL ? this.smallParts
                : puffState == EntityPufferFish.STATE_MID ? this.midParts : this.bigParts;
        for (ModelRenderer part : parts) {
            part.render(scale);
        }
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth,
                               float pointX, float pointY, float pointZ) {
        ModelRenderer part = new ModelRenderer(this, u, v);
        part.addBox(x, y, z, width, height, depth);
        part.setRotationPoint(pointX, pointY, pointZ);
        return part;
    }
}
