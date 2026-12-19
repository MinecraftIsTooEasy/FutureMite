package com.github.fly6ird.futuremite.render.entity;

import com.github.fly6ird.futuremite.entities.BlockPos;
import com.github.fly6ird.futuremite.entities.EntityShulker;
import com.github.fly6ird.futuremite.models.ModelShulker;
import com.github.fly6ird.futuremite.render.TileEntityShulkerBoxRenderer;
import com.github.fly6ird.futuremite.render.ShulkerModelTransforms;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.EnumFacing;
import net.minecraft.RenderLiving;
import net.minecraft.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class ShulkerRenderer extends RenderLiving {

    private static final ResourceLocation[] TEXTURES = new ResourceLocation[17];

    static {
        String[] colors = {"black", "red", "green", "brown", "blue", "purple", "cyan", "light_gray",
                "gray", "pink", "lime", "yellow", "light_blue", "magenta", "orange", "white", ""};
        for (int color = 0; color < TEXTURES.length; color++) {
            TEXTURES[color] = TileEntityShulkerBoxRenderer.texture(colors[color]);
        }
    }

    public ShulkerRenderer() {
        super(new ModelShulker(), 0.0F);
    }

    @Override
    protected void setTextures() {
        // The synchronized dye selects the texture in getEntityTexture.
    }

    @Override
    public void doRender(Entity entity, double x, double y, double z, float yaw, float partialTick) {
        EntityShulker shulker = (EntityShulker) entity;
        int interpolation = shulker.getClientTeleportInterp();
        if (interpolation > 0 && shulker.isAttachedToBlock()) {
            BlockPos current = shulker.getAttachmentPos();
            BlockPos previous = shulker.getOldAttachPos();
            double factor = (interpolation - partialTick) / 6.0D;
            factor *= factor;
            x -= (current.getX() - previous.getX()) * factor;
            y -= (current.getY() - previous.getY()) * factor;
            z -= (current.getZ() - previous.getZ()) * factor;
        }
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT);
        try {
            // Original model uses entityCutoutNoCullZOffset, including the head layer.
            GL11.glDisable(GL11.GL_CULL_FACE);
            super.doRender(entity, x, y, z, yaw, partialTick);
        } finally {
            GL11.glPopAttrib();
        }
    }

    @Override
    protected void rotateCorpse(EntityLivingBase entity, float age, float yaw, float partialTick) {
        // Original setupRotations: living prefix, center, attachment quaternion, inverse center.
        super.rotateCorpse(entity, age, yaw + 180.0F, partialTick);
        GL11.glTranslatef(0, 0.5F, 0);
        EnumFacing opening = EnumFacing.getFront(((EntityShulker) entity).getAttachmentFacing().ordinal() ^ 1);
        ShulkerModelTransforms.applyDirectionRotation(opening);
        GL11.glTranslatef(0, -0.5F, 0);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TEXTURES[((EntityShulker) entity).getColor()];
    }

}
