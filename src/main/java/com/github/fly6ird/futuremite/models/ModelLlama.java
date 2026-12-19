package com.github.fly6ird.futuremite.models;

import com.github.fly6ird.futuremite.entities.EntityLlama;
import net.minecraft.Entity;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.MathHelper;
import org.lwjgl.opengl.GL11;

public final class ModelLlama extends ModelBase {
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightChest;
    private final ModelRenderer leftChest;

    public ModelLlama() {
        this.textureWidth = 128;
        this.textureHeight = 64;

        this.head = new ModelRenderer(this, 0, 0);
        this.head.addBox(-2.0F, -14.0F, -10.0F, 4, 4, 9);
        this.head.setTextureOffset(0, 14).addBox(-4.0F, -16.0F, -6.0F, 8, 18, 6);
        this.head.setTextureOffset(17, 0).addBox(-4.0F, -19.0F, -4.0F, 3, 3, 2);
        this.head.setTextureOffset(17, 0).addBox(1.0F, -19.0F, -4.0F, 3, 3, 2);
        this.head.setRotationPoint(0.0F, 7.0F, -6.0F);

        this.body = new ModelRenderer(this, 29, 0);
        this.body.addBox(-6.0F, -10.0F, -7.0F, 12, 18, 10);
        this.body.setRotationPoint(0.0F, 5.0F, 2.0F);
        this.body.rotateAngleX = (float) (Math.PI / 2.0D);

        this.rightChest = new ModelRenderer(this, 45, 28);
        this.rightChest.addBox(-3.0F, 0.0F, 0.0F, 8, 8, 3);
        this.rightChest.setRotationPoint(-8.5F, 3.0F, 3.0F);
        this.rightChest.rotateAngleY = (float) (Math.PI / 2.0D);
        this.leftChest = new ModelRenderer(this, 45, 41);
        this.leftChest.addBox(-3.0F, 0.0F, 0.0F, 8, 8, 3);
        this.leftChest.setRotationPoint(5.5F, 3.0F, 3.0F);
        this.leftChest.rotateAngleY = (float) (Math.PI / 2.0D);

        this.rightHindLeg = createLeg(29, 29, -3.5F, 10.0F, 6.0F);
        this.leftHindLeg = createLeg(29, 29, 3.5F, 10.0F, 6.0F);
        this.rightFrontLeg = createLeg(29, 29, -3.5F, 10.0F, -5.0F);
        this.leftFrontLeg = createLeg(29, 29, 3.5F, 10.0F, -5.0F);
    }

    private ModelRenderer createLeg(int textureX, int textureY, float x, float y, float z) {
        ModelRenderer leg = new ModelRenderer(this, textureX, textureY);
        leg.addBox(-2.0F, 0.0F, -2.0F, 4, 14, 4);
        leg.setRotationPoint(x, y, z);
        return leg;
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityLlama llama = (EntityLlama) entity;
        this.head.rotateAngleX = headPitch * (float) Math.PI / 180.0F;
        this.head.rotateAngleY = netHeadYaw * (float) Math.PI / 180.0F;
        this.rightHindLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.leftHindLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.rightFrontLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.leftFrontLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.rightChest.showModel = !llama.isChild() && llama.isChested();
        this.leftChest.showModel = this.rightChest.showModel;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                       float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        EntityLlama llama = (EntityLlama) entity;
        if (llama.isChild()) {
            GL11.glPushMatrix();
            GL11.glScalef(0.71428573F, 0.64935064F, 0.7936508F);
            GL11.glTranslatef(0.0F, 1.3125F, 0.22F);
            this.head.render(scale);
            GL11.glPopMatrix();

            GL11.glPushMatrix();
            GL11.glScalef(0.625F, 0.45454544F, 0.45454544F);
            GL11.glTranslatef(0.0F, 2.0625F, 0.0F);
            this.body.render(scale);
            GL11.glPopMatrix();

            GL11.glPushMatrix();
            GL11.glScalef(0.45454544F, 0.41322312F, 0.45454544F);
            GL11.glTranslatef(0.0F, 2.0625F, 0.0F);
            this.rightHindLeg.render(scale);
            this.leftHindLeg.render(scale);
            this.rightFrontLeg.render(scale);
            this.leftFrontLeg.render(scale);
            this.rightChest.render(scale);
            this.leftChest.render(scale);
            GL11.glPopMatrix();
        } else {
            this.head.render(scale);
            this.body.render(scale);
            this.rightHindLeg.render(scale);
            this.leftHindLeg.render(scale);
            this.rightFrontLeg.render(scale);
            this.leftFrontLeg.render(scale);
            this.rightChest.render(scale);
            this.leftChest.render(scale);
        }
    }
}
