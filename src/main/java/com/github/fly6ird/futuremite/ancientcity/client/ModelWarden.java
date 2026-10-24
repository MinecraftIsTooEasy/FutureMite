package com.github.fly6ird.futuremite.ancientcity.client;

import com.github.fly6ird.futuremite.ancientcity.client.animation.WardenAnimation;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import moddedmite.rustedironcore.api.model.animation.KeyframeAnimations;
import net.minecraft.Entity;
import net.minecraft.MathHelper;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import org.lwjgl.opengl.GL11;

import java.util.Map;

/** Warden geometry and locomotion ported from the 1.21.1 model. */
public final class ModelWarden extends ModelBase {

    private final ModelRenderer bone;
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer rightTendril;
    private final ModelRenderer leftTendril;
    private final ModelRenderer rightRibcage;
    private final ModelRenderer leftRibcage;
    private final ModelRenderer leftLeg;
    private final ModelRenderer leftArm;
    private final ModelRenderer rightArm;
    private final ModelRenderer rightLeg;
    private final Map<String, ModelRenderer> animationParts;

    public ModelWarden() {
        textureWidth = 128;
        textureHeight = 128;

        bone = part(0, 0, 0.0F, 24.0F, 0.0F);
        body = part(0, 0, 0.0F, -21.0F, 0.0F);
        body.addBox(-9.0F, -13.0F, -4.0F, 18, 21, 11);
        bone.addChild(body);

        rightRibcage = part(90, 11, -7.0F, -2.0F, -4.0F);
        rightRibcage.addBox(-2.0F, -11.0F, -0.1F, 9, 21, 0);
        body.addChild(rightRibcage);

        leftRibcage = part(90, 11, 7.0F, -2.0F, -4.0F);
        leftRibcage.mirror = true;
        leftRibcage.addBox(-7.0F, -11.0F, -0.1F, 9, 21, 0);
        body.addChild(leftRibcage);

        head = part(0, 32, 0.0F, -13.0F, 0.0F);
        head.addBox(-8.0F, -16.0F, -5.0F, 16, 16, 10);
        body.addChild(head);

        rightTendril = part(52, 32, -8.0F, -12.0F, 0.0F);
        rightTendril.addBox(-16.0F, -13.0F, 0.0F, 16, 16, 0);
        head.addChild(rightTendril);

        leftTendril = part(58, 0, 8.0F, -12.0F, 0.0F);
        leftTendril.addBox(0.0F, -13.0F, 0.0F, 16, 16, 0);
        head.addChild(leftTendril);

        rightArm = part(44, 50, -13.0F, -13.0F, 1.0F);
        rightArm.addBox(-4.0F, 0.0F, -4.0F, 8, 28, 8);
        body.addChild(rightArm);

        leftArm = part(0, 58, 13.0F, -13.0F, 1.0F);
        leftArm.addBox(-4.0F, 0.0F, -4.0F, 8, 28, 8);
        body.addChild(leftArm);

        rightLeg = part(76, 48, -5.9F, -13.0F, 0.0F);
        rightLeg.addBox(-3.1F, 0.0F, -3.0F, 6, 13, 6);
        bone.addChild(rightLeg);

        leftLeg = part(76, 76, 5.9F, -13.0F, 0.0F);
        leftLeg.addBox(-2.9F, 0.0F, -3.0F, 6, 13, 6);
        bone.addChild(leftLeg);

        animationParts = Map.ofEntries(
                Map.entry("body", body),
                Map.entry("head", head),
                Map.entry("right_arm", rightArm),
                Map.entry("left_arm", leftArm),
                Map.entry("right_leg", rightLeg),
                Map.entry("left_leg", leftLeg),
                Map.entry("right_ribcage", rightRibcage),
                Map.entry("left_ribcage", leftRibcage),
                Map.entry("right_ear", rightTendril),
                Map.entry("left_ear", leftTendril));
    }

    private ModelRenderer part(int textureX, int textureY, float x, float y, float z) {
        ModelRenderer part = new ModelRenderer(this, textureX, textureY);
        part.setTextureSize(textureWidth, textureHeight);
        part.setRotationPoint(x, y, z);
        return part;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        bone.render(scale);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        resetPose();
        head.rotateAngleX = headPitch * (float) Math.PI / 180.0F;
        head.rotateAngleY = netHeadYaw * (float) Math.PI / 180.0F;

        float idle = ageInTicks * 0.1F;
        float idleCos = MathHelper.cos(idle);
        float idleSin = MathHelper.sin(idle);
        head.rotateAngleZ += 0.06F * idleCos;
        head.rotateAngleX += 0.06F * idleSin;
        body.rotateAngleZ += 0.025F * idleSin;
        body.rotateAngleX += 0.025F * idleCos;

        float movement = Math.min(0.5F, 3.0F * limbSwingAmount);
        float walk = limbSwing * 0.8662F;
        float walkCos = MathHelper.cos(walk);
        float walkSin = MathHelper.sin(walk);
        float headMovement = Math.min(0.35F, movement);
        head.rotateAngleZ += 0.3F * walkSin * movement;
        head.rotateAngleX += 1.2F * MathHelper.cos(walk + (float) Math.PI / 2.0F) * headMovement;
        body.rotateAngleZ += 0.1F * walkSin * movement;
        body.rotateAngleX += walkCos * headMovement;
        leftLeg.rotateAngleX = walkCos * movement;
        rightLeg.rotateAngleX = MathHelper.cos(walk + (float) Math.PI) * movement;
        leftArm.rotateAngleX = -0.8F * walkCos * movement;
        rightArm.rotateAngleX = -0.8F * walkSin * movement;

        float partialTick = Math.max(0.0F, Math.min(1.0F, ageInTicks - entity.ticksExisted));
        float tendrilStrength = entity instanceof EntityWarden
                ? ((EntityWarden) entity).getTendrilAnimation(partialTick) : 0.0F;
        float tendril = tendrilStrength
                * (float) (Math.cos((double) ageInTicks * 2.25D) * Math.PI * 0.1D);
        leftTendril.rotateAngleX = tendril;
        rightTendril.rotateAngleX = -tendril;

        if (entity instanceof EntityWarden warden) {
            if (warden.isSwingInProgress) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_ATTACK,
                        warden.getSwingProgress(partialTick) * WardenAnimation.WARDEN_ATTACK.lengthInSeconds());
            }
            if (warden.isSonicCharging()) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_SONIC_BOOM,
                        warden.getSonicAnimationTime(partialTick));
            }
            if (warden.isDigging()) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_DIG,
                        warden.getDiggingAnimationTime(partialTick));
            }
            if (warden.isEmerging()) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_EMERGE,
                        warden.getEmergingAnimationTime(partialTick));
            }
            if (warden.isRoaring()) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_ROAR,
                        warden.getRoaringAnimationTime(partialTick));
            }
            if (warden.isSniffing()) {
                KeyframeAnimations.animate(this.animationParts, WardenAnimation.WARDEN_SNIFF,
                        warden.getSniffingAnimationTime(partialTick));
            }
        }
    }

    public void renderTendrils(float scale) {
        GL11.glPushMatrix();
        bone.postRender(scale);
        body.postRender(scale);
        head.postRender(scale);
        rightTendril.render(scale);
        leftTendril.render(scale);
        GL11.glPopMatrix();
    }

    private void resetPose() {
        bone.setRotationPoint(0.0F, 24.0F, 0.0F);
        body.setRotationPoint(0.0F, -21.0F, 0.0F);
        head.setRotationPoint(0.0F, -13.0F, 0.0F);
        rightTendril.setRotationPoint(-8.0F, -12.0F, 0.0F);
        leftTendril.setRotationPoint(8.0F, -12.0F, 0.0F);
        rightRibcage.setRotationPoint(-7.0F, -2.0F, -4.0F);
        leftRibcage.setRotationPoint(7.0F, -2.0F, -4.0F);
        rightArm.setRotationPoint(-13.0F, -13.0F, 1.0F);
        leftArm.setRotationPoint(13.0F, -13.0F, 1.0F);
        rightLeg.setRotationPoint(-5.9F, -13.0F, 0.0F);
        leftLeg.setRotationPoint(5.9F, -13.0F, 0.0F);
        body.rotateAngleX = 0.0F;
        body.rotateAngleY = 0.0F;
        body.rotateAngleZ = 0.0F;
        head.rotateAngleX = 0.0F;
        head.rotateAngleY = 0.0F;
        head.rotateAngleZ = 0.0F;
        leftLeg.rotateAngleX = 0.0F;
        leftLeg.rotateAngleY = 0.0F;
        leftLeg.rotateAngleZ = 0.0F;
        rightLeg.rotateAngleX = 0.0F;
        rightLeg.rotateAngleY = 0.0F;
        rightLeg.rotateAngleZ = 0.0F;
        leftArm.rotateAngleX = 0.0F;
        leftArm.rotateAngleY = 0.0F;
        leftArm.rotateAngleZ = 0.0F;
        rightArm.rotateAngleX = 0.0F;
        rightArm.rotateAngleY = 0.0F;
        rightArm.rotateAngleZ = 0.0F;
        leftTendril.rotateAngleX = 0.0F;
        leftTendril.rotateAngleY = 0.0F;
        leftTendril.rotateAngleZ = 0.0F;
        rightTendril.rotateAngleX = 0.0F;
        rightTendril.rotateAngleY = 0.0F;
        rightTendril.rotateAngleZ = 0.0F;
        leftRibcage.rotateAngleX = 0.0F;
        leftRibcage.rotateAngleY = 0.0F;
        leftRibcage.rotateAngleZ = 0.0F;
        rightRibcage.rotateAngleX = 0.0F;
        rightRibcage.rotateAngleY = 0.0F;
        rightRibcage.rotateAngleZ = 0.0F;
    }
}
