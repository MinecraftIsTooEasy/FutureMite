package com.github.fly6ird.futuremite.ancientcity.client.particle;

import net.minecraft.EntityFX;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;
import net.minecraft.Tessellator;
import net.minecraft.World;
import org.lwjgl.opengl.GL11;

public final class EntitySonicBoomFX extends EntityFX {
    private static final int FRAME_COUNT = 16;
    private static final float QUAD_SIZE = 1.5F;
    private static final ResourceLocation[] FRAMES = createFrames();

    public EntitySonicBoomFX(World world, double x, double y, double z) {
        super(world, x, y, z, 0.0D, 0.0D, 0.0D);
        this.motionX = 0.0D;
        this.motionY = 0.0D;
        this.motionZ = 0.0D;
        this.particleMaxAge = FRAME_COUNT;
        this.particleScale = QUAD_SIZE;
        this.noClip = true;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
    }

    @Override
    public void renderParticle(Tessellator tessellator, float partialTick, float rotationX,
                               float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(
                FRAMES[Math.min(this.particleAge, FRAME_COUNT - 1)]);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDepthMask(true);

        float x = (float) (this.prevPosX + (this.posX - this.prevPosX) * partialTick - interpPosX);
        float y = (float) (this.prevPosY + (this.posY - this.prevPosY) * partialTick - interpPosY);
        float z = (float) (this.prevPosZ + (this.posZ - this.prevPosZ) * partialTick - interpPosZ);
        float size = this.particleScale;

        tessellator.startDrawingQuads();
        tessellator.setColorRGBA_F(1.0F, 1.0F, 1.0F, 1.0F);
        tessellator.setBrightness(240);
        tessellator.addVertexWithUV(x - rotationX * size - rotationXY * size,
                y - rotationZ * size, z - rotationYZ * size - rotationXZ * size, 1.0D, 1.0D);
        tessellator.addVertexWithUV(x - rotationX * size + rotationXY * size,
                y + rotationZ * size, z - rotationYZ * size + rotationXZ * size, 1.0D, 0.0D);
        tessellator.addVertexWithUV(x + rotationX * size + rotationXY * size,
                y + rotationZ * size, z + rotationYZ * size + rotationXZ * size, 0.0D, 0.0D);
        tessellator.addVertexWithUV(x + rotationX * size - rotationXY * size,
                y - rotationZ * size, z + rotationYZ * size - rotationXZ * size, 0.0D, 1.0D);
        tessellator.draw();

        GL11.glEnable(GL11.GL_LIGHTING);
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    private static ResourceLocation[] createFrames() {
        ResourceLocation[] frames = new ResourceLocation[FRAME_COUNT];
        for (int frame = 0; frame < FRAME_COUNT; ++frame) {
            frames[frame] = new ResourceLocation(
                    "futuremite:textures/particle/sonic_boom_" + frame + ".png");
        }
        return frames;
    }
}
