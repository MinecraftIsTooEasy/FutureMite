package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.MathHelper;
import net.minecraft.ModelBase;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class FishRenderer extends RenderLiving {
    private static final ResourceLocation TROPICAL_SMALL_TEXTURE = new ResourceLocation("futuremite:textures/entity/fish/tropical_a.png");
    private static final ResourceLocation TROPICAL_LARGE_TEXTURE = new ResourceLocation("futuremite:textures/entity/fish/tropical_b.png");
    private static final ResourceLocation PUFFERFISH_TEXTURE = new ResourceLocation("futuremite:textures/entity/fish/pufferfish.png");

    public FishRenderer(ModelBase model, float shadowSize) {
        super(model, shadowSize);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        if (entity instanceof EntityTropicalFish fish) {
            return fish.isLargeVariant() ? TROPICAL_LARGE_TEXTURE : TROPICAL_SMALL_TEXTURE;
        }
        if (entity instanceof EntityPufferFish) {
            return PUFFERFISH_TEXTURE;
        }
        return TROPICAL_SMALL_TEXTURE;
    }

    @Override
    protected void preRenderCallback(EntityLivingBase entity, float partialTick) {
        if (entity instanceof EntityPufferFish) {
            float age = entity.ticksExisted + partialTick;
            GL11.glTranslatef(0.0F, MathHelper.cos(age * 0.05F) * 0.08F, 0.0F);
        }
    }

    @Override
    protected void setTextures() {
    }
}
