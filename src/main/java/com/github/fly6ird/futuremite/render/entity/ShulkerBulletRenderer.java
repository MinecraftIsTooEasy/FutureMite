package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.models.ModelShulkerBullet;
import net.minecraft.Entity;
import net.minecraft.MathHelper;
import net.minecraft.Render;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class ShulkerBulletRenderer extends Render {

    private static final ResourceLocation SHULKER_SPARK_TEXTURE = new ResourceLocation("minecraft:textures/entity/shulker/spark.png");
    private final ModelShulkerBullet model = new ModelShulkerBullet();

    private float rotLerp(float p_188347_1_, float p_188347_2_, float p_188347_3_) {
        float f;
        for (f = p_188347_2_ - p_188347_1_; f < -180.0f; f += 360.0f) {
        }
        while (f >= 180.0f) {
            f -= 360.0f;
        }
        return p_188347_1_ + p_188347_3_ * f;
    }

    public void doRender(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
        GL11.glPushMatrix();
        float f = this.rotLerp(entity.prevRotationYaw, entity.rotationYaw, partialTicks);
        float f1 = entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks;
        float f2 = entity.ticksExisted + partialTicks;
        GL11.glTranslated(x, y + 0.15D, z);
        GL11.glRotatef((MathHelper.sin((f2 * 0.1f)) * 180.0f), 0.0f, 1.0f, 0.0f);
        GL11.glRotatef((MathHelper.cos((f2 * 0.1f)) * 180.0f), 1.0f, 0.0f, 0.0f);
        GL11.glRotatef((MathHelper.sin((f2 * 0.15f)) * 360.0f), 0.0f, 0.0f, 1.0f);
        float f3 = 0.03125f;
        GL11.glScalef(-1.0f, -1.0f, 1.0f);
        this.bindEntityTexture(entity);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.model.render(entity, 0.0f, 0.0f, 0.0f, f, f1, f3);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 0.5f);
        GL11.glScalef(1.5f, 1.5f, 1.5f);
        this.model.render(entity, 0.0f, 0.0f, 0.0f, f, f1, f3);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glPopMatrix();
    }

    protected ResourceLocation getEntityTexture(Entity entity) {
        return SHULKER_SPARK_TEXTURE;
    }
}
