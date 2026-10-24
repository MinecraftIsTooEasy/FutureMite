package com.github.fly6ird.futuremite.ancientcity.client;

import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.MathHelper;
import net.minecraft.OpenGlHelper;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

/** Warden renderer with the original geometry and emissive texture layers. */
public final class RenderWardenCompat extends RenderLiving {

    private static final ResourceLocation BIOLUMINESCENT = texture("warden_bioluminescent_layer");
    private static final ResourceLocation HEART = texture("warden_heart");
    private static final ResourceLocation PULSATING_SPOTS_1 = texture("warden_pulsating_spots_1");
    private static final ResourceLocation PULSATING_SPOTS_2 = texture("warden_pulsating_spots_2");

    public RenderWardenCompat() {
        super(new ModelWarden(), 0.9F);
        setRenderPassModel(mainModel);
    }

    @Override
    protected void setTextures() {
        setTexture(0, "futuremite:textures/entity/warden/warden");
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return this.textures[0];
    }

    @Override
    protected void renderModelGlowing(EntityLivingBase living, float limbSwing, float limbSwingAmount,
                                      float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (!(living instanceof EntityWarden warden) || warden.isInvisible()) {
            return;
        }
        float partialTick = Math.max(0.0F, Math.min(1.0F, ageInTicks - warden.ticksExisted));

        renderLayer(BIOLUMINESCENT, warden, limbSwing, limbSwingAmount, ageInTicks,
                netHeadYaw, headPitch, scale, 1.0F, false);
        renderLayer(PULSATING_SPOTS_1, warden, limbSwing, limbSwingAmount, ageInTicks,
                netHeadYaw, headPitch, scale,
                Math.max(0.0F, MathHelper.cos(ageInTicks * 0.045F) * 0.25F), false);
        renderLayer(PULSATING_SPOTS_2, warden, limbSwing, limbSwingAmount, ageInTicks,
                netHeadYaw, headPitch, scale,
                Math.max(0.0F, MathHelper.cos(ageInTicks * 0.045F + (float) Math.PI) * 0.25F), false);
        renderLayer(textures[0], warden, limbSwing, limbSwingAmount, ageInTicks,
                netHeadYaw, headPitch, scale, warden.getTendrilAnimation(partialTick), true);
        renderLayer(HEART, warden, limbSwing, limbSwingAmount, ageInTicks,
                netHeadYaw, headPitch, scale, warden.getHeartAnimation(partialTick), false);
    }

    private void renderLayer(ResourceLocation texture, EntityWarden warden,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch, float scale,
                             float alpha, boolean tendrilsOnly) {
        if (alpha <= 0.0F) {
            return;
        }
        bindTexture(texture);
        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, alpha);
        if (tendrilsOnly) {
            ((ModelWarden) mainModel).renderTendrils(scale);
        } else {
            mainModel.render(warden, limbSwing, limbSwingAmount, ageInTicks,
                    netHeadYaw, headPitch, scale);
        }
        OpenGlHelper.restorePreviousLightmapTextureCoords();
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glDepthMask(true);
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("futuremite:textures/entity/warden/" + name + ".png");
    }
}
