package com.github.fly6ird.futuremite.models;

import com.github.fly6ird.futuremite.entities.EntityBee;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;

public final class ModelBee extends ModelBase {
    private final ModelRenderer bone;
    private final ModelRenderer body;
    private final ModelRenderer rightWing;
    private final ModelRenderer leftWing;
    private final ModelRenderer frontLegs;
    private final ModelRenderer middleLegs;
    private final ModelRenderer backLegs;
    private final ModelRenderer stinger;
    private final ModelRenderer leftAntenna;
    private final ModelRenderer rightAntenna;
    private float rollAmount;

    public ModelBee() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        this.bone = new ModelRenderer(this, "bone");
        this.bone.setRotationPoint(0.0F, 19.0F, 0.0F);

        this.body = new ModelRenderer(this, "body");
        this.body.addBox(-3.5F, -4.0F, -5.0F, 7, 7, 10);
        this.bone.addChild(this.body);

        this.stinger = new ModelRenderer(this, 26, 7);
        this.stinger.addBox(0.0F, -1.0F, 5.0F, 0, 1, 2);
        this.body.addChild(this.stinger);

        this.leftAntenna = new ModelRenderer(this, 2, 0);
        this.leftAntenna.setRotationPoint(0.0F, -2.0F, -5.0F);
        this.leftAntenna.addBox(1.5F, -2.0F, -3.0F, 1, 2, 3);
        this.body.addChild(this.leftAntenna);

        this.rightAntenna = new ModelRenderer(this, 2, 3);
        this.rightAntenna.setRotationPoint(0.0F, -2.0F, -5.0F);
        this.rightAntenna.addBox(-2.5F, -2.0F, -3.0F, 1, 2, 3);
        this.body.addChild(this.rightAntenna);

        this.rightWing = new ModelRenderer(this, 0, 18);
        this.rightWing.setRotationPoint(-1.5F, -4.0F, -3.0F);
        this.rightWing.addBox(-9.0F, 0.0F, 0.0F, 9, 0, 6);
        this.rightWing.rotateAngleY = -0.2618F;
        this.bone.addChild(this.rightWing);

        this.leftWing = new ModelRenderer(this, 0, 18);
        this.leftWing.mirror = true;
        this.leftWing.setRotationPoint(1.5F, -4.0F, -3.0F);
        this.leftWing.addBox(0.0F, 0.0F, 0.0F, 9, 0, 6);
        this.leftWing.rotateAngleY = 0.2618F;
        this.bone.addChild(this.leftWing);

        this.frontLegs = new ModelRenderer(this, 26, 1);
        this.frontLegs.setRotationPoint(1.5F, 3.0F, -2.0F);
        this.frontLegs.addBox(-5.0F, 0.0F, 0.0F, 7, 2, 0);
        this.bone.addChild(this.frontLegs);

        this.middleLegs = new ModelRenderer(this, 26, 3);
        this.middleLegs.setRotationPoint(1.5F, 3.0F, 0.0F);
        this.middleLegs.addBox(-5.0F, 0.0F, 0.0F, 7, 2, 0);
        this.bone.addChild(this.middleLegs);

        this.backLegs = new ModelRenderer(this, 26, 5);
        this.backLegs.setRotationPoint(1.5F, 3.0F, 2.0F);
        this.backLegs.addBox(-5.0F, 0.0F, 0.0F, 7, 2, 0);
        this.bone.addChild(this.backLegs);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTick) {
        EntityBee bee = (EntityBee) entity;
        this.rollAmount = bee.getRollAmount(partialTick);
        this.stinger.showModel = !bee.hasStung();
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityBee bee = (EntityBee) entity;
        this.rightWing.rotateAngleX = 0.0F;
        this.leftAntenna.rotateAngleX = 0.0F;
        this.rightAntenna.rotateAngleX = 0.0F;
        this.bone.rotateAngleX = 0.0F;

        double motionSquared = bee.motionX * bee.motionX + bee.motionY * bee.motionY + bee.motionZ * bee.motionZ;
        boolean resting = bee.onGround && motionSquared < 1.0E-7D;
        if (resting) {
            this.rightWing.rotateAngleY = -0.2618F;
            this.rightWing.rotateAngleZ = 0.0F;
            this.leftWing.rotateAngleX = 0.0F;
            this.leftWing.rotateAngleY = 0.2618F;
            this.leftWing.rotateAngleZ = 0.0F;
            this.frontLegs.rotateAngleX = 0.0F;
            this.middleLegs.rotateAngleX = 0.0F;
            this.backLegs.rotateAngleX = 0.0F;
        } else {
            float flap = ageInTicks * 120.32113F * (float) (Math.PI / 180.0D);
            this.rightWing.rotateAngleY = 0.0F;
            this.rightWing.rotateAngleZ = (float) Math.cos(flap) * (float) Math.PI * 0.15F;
            this.leftWing.rotateAngleX = this.rightWing.rotateAngleX;
            this.leftWing.rotateAngleY = this.rightWing.rotateAngleY;
            this.leftWing.rotateAngleZ = -this.rightWing.rotateAngleZ;
            this.frontLegs.rotateAngleX = (float) (Math.PI / 4.0D);
            this.middleLegs.rotateAngleX = (float) (Math.PI / 4.0D);
            this.backLegs.rotateAngleX = (float) (Math.PI / 4.0D);
            this.bone.rotateAngleY = 0.0F;
            this.bone.rotateAngleZ = 0.0F;
        }

        if (!bee.isAngry()) {
            this.bone.rotateAngleX = 0.0F;
            this.bone.rotateAngleY = 0.0F;
            this.bone.rotateAngleZ = 0.0F;
            if (!resting) {
                float sway = (float) Math.cos(ageInTicks * 0.18F);
                this.bone.rotateAngleX = 0.1F + sway * (float) Math.PI * 0.025F;
                this.leftAntenna.rotateAngleX = sway * (float) Math.PI * 0.03F;
                this.rightAntenna.rotateAngleX = sway * (float) Math.PI * 0.03F;
                this.frontLegs.rotateAngleX = -sway * (float) Math.PI * 0.1F + (float) (Math.PI / 8.0D);
                this.backLegs.rotateAngleX = -sway * (float) Math.PI * 0.05F + (float) (Math.PI / 4.0D);
                this.bone.rotationPointY = 19.0F - (float) Math.cos(ageInTicks * 0.18F) * 0.9F;
            }
        }

        if (this.rollAmount > 0.0F) {
            this.bone.rotateAngleX += (3.0915928F - this.bone.rotateAngleX) * this.rollAmount;
        }
        this.stinger.showModel = !bee.hasStung();
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.bone.render(scale);
    }
}
