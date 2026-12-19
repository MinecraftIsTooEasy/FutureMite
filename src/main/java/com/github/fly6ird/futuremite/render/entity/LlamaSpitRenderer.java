package com.github.fly6ird.futuremite.render.entity;

import net.minecraft.Entity;
import net.minecraft.Item;
import net.minecraft.RenderSnowball;
import net.minecraft.ResourceLocation;

public final class LlamaSpitRenderer extends RenderSnowball {
    private static final ResourceLocation TEXTURE = new ResourceLocation("futuremite:textures/entity/llama/spit.png");

    public LlamaSpitRenderer() {
        super(Item.snowball);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TEXTURE;
    }
}
