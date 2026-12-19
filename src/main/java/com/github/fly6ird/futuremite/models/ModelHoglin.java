package com.github.fly6ird.futuremite.models;

import com.github.fly6ird.futuremite.entities.EntityHoglin;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.MathHelper;
import org.lwjgl.opengl.GL11;

public final class ModelHoglin extends ModelBase {
    private static final float DEFAULT_HEAD_PITCH = 0.87266463F;
    private static final float ATTACK_HEAD_PITCH = -0.34906584F;

    private final ModelRenderer body;
    private final ModelRenderer mane;
    private final ModelRenderer head;
    private final ModelRenderer rightEar;
    private final ModelRenderer leftEar;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;

    public ModelHoglin() {
        this.textureWidth = 128;
        this.textureHeight = 64;

        this.body = new ModelRenderer(this, 1, 1);
        this.body.addBox(-8.0F, -7.0F, -13.0F, 16, 14, 26);
        this.body.setRotationPoint(0.0F, 7.0F, 0.0F);
        this.mane = new ModelRenderer(this, 90, 33);
        this.mane.addBox(0.0F, 0.0F, -9.0F, 0, 10, 19);
        this.mane.setRotationPoint(0.0F, -14.0F, -5.0F);
        this.body.addChild(this.mane);

        this.head = new ModelRenderer(this, 61, 1);
        this.head.addBox(-7.0F, -3.0F, -19.0F, 14, 6, 19);
        this.head.setRotationPoint(0.0F, 2.0F, -12.0F);
        this.head.rotateAngleX = DEFAULT_HEAD_PITCH;

        this.rightEar = new ModelRenderer(this, 1, 1);
        this.rightEar.addBox(-6.0F, -1.0F, -2.0F, 6, 1, 4);
        this.rightEar.setRotationPoint(-6.0F, -2.0F, -3.0F);
        this.rightEar.rotateAngleZ = -0.6981317F;
        this.head.addChild(this.rightEar);
        this.leftEar = new ModelRenderer(this, 1, 6);
        this.leftEar.addBox(0.0F, -1.0F, -2.0F, 6, 1, 4);
        this.leftEar.setRotationPoint(6.0F, -2.0F, -3.0F);
        this.leftEar.rotateAngleZ = 0.6981317F;
        this.head.addChild(this.leftEar);

        ModelRenderer rightTusk = new ModelRenderer(this, 10, 13);
        rightTusk.addBox(-1.0F, -11.0F, -1.0F, 2, 11, 2);
        rightTusk.setRotationPoint(-7.0F, 2.0F, -12.0F);
        this.head.addChild(rightTusk);
        ModelRenderer leftTusk = new ModelRenderer(this, 1, 13);
        leftTusk.addBox(-1.0F, -11.0F, -1.0F, 2, 11, 2);
        leftTusk.setRotationPoint(7.0F, 2.0F, -12.0F);
        this.head.addChild(leftTusk);

        this.rightFrontLeg = new ModelRenderer(this, 66, 42);
        this.rightFrontLeg.addBox(-3.0F, 0.0F, -3.0F, 6, 14, 6);
        this.rightFrontLeg.setRotationPoint(-4.0F, 10.0F, -8.5F);
        this.leftFrontLeg = new ModelRenderer(this, 41, 42);
        this.leftFrontLeg.addBox(-3.0F, 0.0F, -3.0F, 6, 14, 6);
        this.leftFrontLeg.setRotationPoint(4.0F, 10.0F, -8.5F);
        this.rightHindLeg = new ModelRenderer(this, 21, 45);
        this.rightHindLeg.addBox(-2.5F, 0.0F, -2.5F, 5, 11, 5);
        this.rightHindLeg.setRotationPoint(-5.0F, 13.0F, 10.0F);
        this.leftHindLeg = new ModelRenderer(this, 0, 45);
        this.leftHindLeg.addBox(-2.5F, 0.0F, -2.5F, 5, 11, 5);
        this.leftHindLeg.setRotationPoint(5.0F, 13.0F, 10.0F);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTick) {
        EntityHoglin hoglin = (EntityHoglin) entity;
        float attack = Math.max(0.0F, hoglin.getAttackAnimationRemainingTicks() - partialTick) / 10.0F;
        float cycle = 1.0F - Math.abs(10.0F - attack * 20.0F) / 10.0F;
        this.head.rotateAngleX = DEFAULT_HEAD_PITCH + (ATTACK_HEAD_PITCH - DEFAULT_HEAD_PITCH) * cycle;
        this.head.rotationPointY = hoglin.isChild() ? 2.0F + 3.0F * cycle : 2.0F;
        this.mane.rotationPointZ = hoglin.isChild() ? -3.0F : -7.0F;
        this.rightEar.rotateAngleZ = -0.6981317F - limbSwingAmount * MathHelper.sin(limbSwing);
        this.leftEar.rotateAngleZ = 0.6981317F + limbSwingAmount * MathHelper.sin(limbSwing);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        this.head.rotateAngleY = netHeadYaw * (float) Math.PI / 180.0F;
        this.rightFrontLeg.rotateAngleX = MathHelper.cos(limbSwing) * 1.2F * limbSwingAmount;
        this.leftFrontLeg.rotateAngleX = MathHelper.cos(limbSwing + (float) Math.PI) * 1.2F * limbSwingAmount;
        this.rightHindLeg.rotateAngleX = this.leftFrontLeg.rotateAngleX;
        this.leftHindLeg.rotateAngleX = this.rightFrontLeg.rotateAngleX;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        if (((EntityHoglin) entity).isChild()) {
            GL11.glPushMatrix();
            GL11.glScalef(1.5F / 1.9F, 1.5F / 1.9F, 1.5F / 1.9F);
            GL11.glTranslatef(0.0F, 6.0F * scale, 1.9F * scale);
            this.head.render(scale);
            GL11.glPopMatrix();

            GL11.glPushMatrix();
            GL11.glScalef(0.5F, 0.5F, 0.5F);
            GL11.glTranslatef(0.0F, 24.0F * scale, 0.0F);
            this.body.render(scale);
            this.rightFrontLeg.render(scale);
            this.leftFrontLeg.render(scale);
            this.rightHindLeg.render(scale);
            this.leftHindLeg.render(scale);
            GL11.glPopMatrix();
        } else {
            this.body.render(scale);
            this.head.render(scale);
            this.rightFrontLeg.render(scale);
            this.leftFrontLeg.render(scale);
            this.rightHindLeg.render(scale);
            this.leftHindLeg.render(scale);
        }
    }
}
