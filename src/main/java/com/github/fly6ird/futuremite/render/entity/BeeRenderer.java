package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.entities.EntityBee;
import com.github.fly6ird.futuremite.models.ModelBee;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;

public final class BeeRenderer extends RenderLiving {
    private static final ResourceLocation BEE_TEXTURE = new ResourceLocation("futuremite:textures/entity/bee/bee.png");
    private static final ResourceLocation ANGRY_BEE_TEXTURE = new ResourceLocation("futuremite:textures/entity/bee/bee_angry.png");
    private static final ResourceLocation NECTAR_BEE_TEXTURE = new ResourceLocation("futuremite:textures/entity/bee/bee_nectar.png");
    private static final ResourceLocation ANGRY_NECTAR_BEE_TEXTURE = new ResourceLocation("futuremite:textures/entity/bee/bee_angry_nectar.png");

    public BeeRenderer() {
        super(new ModelBee(), 0.4F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        EntityBee bee = (EntityBee) entity;
        if (bee.isAngry()) {
            return bee.hasNectar() ? ANGRY_NECTAR_BEE_TEXTURE : ANGRY_BEE_TEXTURE;
        }
        return bee.hasNectar() ? NECTAR_BEE_TEXTURE : BEE_TEXTURE;
    }

    @Override
    protected void setTextures() {
    }
}
