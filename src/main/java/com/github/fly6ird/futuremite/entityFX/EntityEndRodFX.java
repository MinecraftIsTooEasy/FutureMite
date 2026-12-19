package com.github.fly6ird.futuremite.entityFX;

import net.minecraft.ActiveRenderInfo;
import net.minecraft.EntityFX;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;
import net.minecraft.Tessellator;
import net.minecraft.World;
import org.lwjgl.opengl.GL11;

/** Vanilla EndRodParticle / SimpleAnimatedParticle, with the legacy particle rendering bridge. */
public final class EntityEndRodFX extends EntityFX {

    private static final ResourceLocation[] TEXTURES = new ResourceLocation[8];
    private static final int FADE_COLOR = 15916745;

    static {
        for (int index = 0; index < TEXTURES.length; index++) {
            TEXTURES[index] = new ResourceLocation("minecraft:textures/particle/glitter_" + (7 - index) + ".png");
        }
    }

    public EntityEndRodFX(World world, double x, double y, double z, double vx, double vy, double vz) {
        super(world, x, y, z);
        motionX = vx;
        motionY = vy;
        motionZ = vz;
        particleScale *= 0.75F;
        particleMaxAge = 60 + rand.nextInt(12);
        noClip = true;
    }

    @Override
    public void onUpdate() {
        prevPosX = posX;
        prevPosY = posY;
        prevPosZ = posZ;
        if (particleAge++ >= particleMaxAge) {
            setDead();
            return;
        }
        motionY -= 0.04D * 0.0125D;
        setPosition(posX + motionX, posY + motionY, posZ + motionZ);
        motionX *= 0.91D;
        motionY *= 0.91D;
        motionZ *= 0.91D;
        if (particleAge > particleMaxAge / 2) {
            particleAlpha = 1.0F - (float) (particleAge - particleMaxAge / 2) / particleMaxAge;
            particleRed += (((FADE_COLOR >> 16) & 255) / 255.0F - particleRed) * 0.2F;
            particleGreen += (((FADE_COLOR >> 8) & 255) / 255.0F - particleGreen) * 0.2F;
            particleBlue += ((FADE_COLOR & 255) / 255.0F - particleBlue) * 0.2F;
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    @Override
    public int getBrightnessForRender(float partialTick) {
        return 0xF000F0;
    }

    @Override
    public void renderParticle(Tessellator tess, float partialTick, float unusedX, float unusedXZ,
                               float unusedZ, float unusedYZ, float unusedXY) {
        float x = (float) (prevPosX + (posX - prevPosX) * partialTick - interpPosX);
        float y = (float) (prevPosY + (posY - prevPosY) * partialTick - interpPosY);
        float z = (float) (prevPosZ + (posZ - prevPosZ) * partialTick - interpPosZ);
        float size = 0.1F * particleScale;
        float rx = ActiveRenderInfo.rotationX * size;
        float rxz = ActiveRenderInfo.rotationXZ * size;
        float rz = ActiveRenderInfo.rotationZ * size;
        float ryz = ActiveRenderInfo.rotationYZ * size;
        float rxy = ActiveRenderInfo.rotationXY * size;
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT | GL11.GL_TEXTURE_BIT);
        try {
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
            GL11.glDepthMask(false);
            GL11.glAlphaFunc(GL11.GL_GREATER, 0.003921569F);
            Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURES[Math.min(7, particleAge * 7 / particleMaxAge)]);
            tess.startDrawingQuads();
            tess.setBrightness(getBrightnessForRender(partialTick));
            tess.setColorRGBA_F(particleRed, particleGreen, particleBlue, particleAlpha);
            tess.addVertexWithUV(x - rx - ryz, y - rxz, z - rz - rxy, 1, 1);
            tess.addVertexWithUV(x - rx + ryz, y + rxz, z - rz + rxy, 1, 0);
            tess.addVertexWithUV(x + rx + ryz, y + rxz, z + rz + rxy, 0, 0);
            tess.addVertexWithUV(x + rx - ryz, y - rxz, z + rz - rxy, 0, 1);
            tess.draw();
        } finally {
            GL11.glPopAttrib();
        }
    }
}
