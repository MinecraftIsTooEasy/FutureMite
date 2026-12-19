package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.entities.EntityHoglin;
import com.github.fly6ird.futuremite.models.ModelHoglin;
import net.minecraft.Entity;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;

public final class HoglinRenderer extends RenderLiving {
    private static final ResourceLocation HOGLIN_TEXTURE = new ResourceLocation("futuremite:textures/entity/hoglin/hoglin.png");
    private static final ResourceLocation ZOGLIN_TEXTURE = new ResourceLocation("futuremite:textures/entity/hoglin/zoglin.png");

    public HoglinRenderer() {
        super(new ModelHoglin(), 0.7F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return ((EntityHoglin) entity).isZoglin() ? ZOGLIN_TEXTURE : HOGLIN_TEXTURE;
    }

    @Override
    protected void setTextures() {
    }
}
