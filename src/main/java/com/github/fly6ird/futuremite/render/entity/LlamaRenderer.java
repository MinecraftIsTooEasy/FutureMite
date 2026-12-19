package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.entities.EntityLlama;
import com.github.fly6ird.futuremite.models.ModelLlama;
import com.github.fly6ird.futuremite.models.ModelLlamaDecor;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class LlamaRenderer extends RenderLiving {
    private static final ResourceLocation[] LLAMA_TEXTURES = {
            new ResourceLocation("futuremite:textures/entity/llama/creamy.png"),
            new ResourceLocation("futuremite:textures/entity/llama/white.png"),
            new ResourceLocation("futuremite:textures/entity/llama/brown.png"),
            new ResourceLocation("futuremite:textures/entity/llama/gray.png")
    };
    private static final String[] DECOR_COLORS = {
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
    };

    public LlamaRenderer() {
        super(new ModelLlama(), 0.7F);
        this.setRenderPassModel(new ModelLlamaDecor());
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return LLAMA_TEXTURES[((EntityLlama) entity).getVariant()];
    }

    @Override
    protected int shouldRenderPass(EntityLivingBase entity, int pass, float partialTick) {
        EntityLlama llama = (EntityLlama) entity;
        if (pass == 0 && llama.hasCarpet()) {
            this.bindTexture(new ResourceLocation("futuremite:textures/entity/llama/decor/"
                    + DECOR_COLORS[llama.getCarpetColor()] + ".png"));
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            return 1;
        }
        return -1;
    }

    @Override
    protected void setTextures() {
    }
}
