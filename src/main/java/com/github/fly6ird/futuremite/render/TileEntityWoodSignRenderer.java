package com.github.fly6ird.futuremite.render;

import com.github.fly6ird.futuremite.blocks.BlockWoodSign;
import com.github.fly6ird.futuremite.tileentities.TileEntityWoodSign;
import net.minecraft.FontRenderer;
import net.minecraft.ModelSign;
import net.minecraft.ResourceLocation;
import net.minecraft.TileEntity;
import net.minecraft.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

public final class TileEntityWoodSignRenderer extends TileEntitySpecialRenderer {

    private static final float SIGN_MODEL_SCALE = 0.6666667F;
    private static final float HANGING_SIGN_PIXEL = 0.0625F;
    private final ModelSign standingModel = new ModelSign();
    private final HangingWoodSignModel hangingModel = new HangingWoodSignModel();

    @Override
    public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTick) {
        if (!(tile instanceof TileEntityWoodSign sign)
                || !(sign.getBlockType() instanceof BlockWoodSign block)) {
            return;
        }

        GL11.glPushMatrix();
        float verticalOffset = block.isHangingSign() ? 0.9375F : 0.5F;
        GL11.glTranslatef((float) x + 0.5F, (float) y + verticalOffset, (float) z + 0.5F);
        applyFacing(block, sign.getBlockMetadata());
        this.bindTexture(signTexture(block));
        if (block.isHangingSign()) {
            renderHangingModel(block);
            renderHangingText(sign);
        } else {
            renderStandingModel(block);
            renderStandingText(sign);
        }
        GL11.glPopMatrix();
    }

    private static void applyFacing(BlockWoodSign block, int metadata) {
        if (block.isWallSign()) {
            float rotation = switch (metadata) {
                case 2 -> 180.0F;
                case 4 -> 90.0F;
                case 5 -> -90.0F;
                default -> 0.0F;
            };
            GL11.glRotatef(-rotation, 0.0F, 1.0F, 0.0F);
            GL11.glTranslatef(0.0F, -0.3125F, block.isHangingSign() ? 0.0F : -0.4375F);
        } else {
            GL11.glRotatef(-(float) (metadata * 360) / 16.0F, 0.0F, 1.0F, 0.0F);
            if (block.isHangingSign()) {
                GL11.glTranslatef(0.0F, -0.3125F, 0.0F);
            }
        }
    }

    private void renderStandingModel(BlockWoodSign block) {
        this.standingModel.signStick.showModel = !block.isWallSign();
        GL11.glPushMatrix();
        GL11.glScalef(SIGN_MODEL_SCALE, -SIGN_MODEL_SCALE, -SIGN_MODEL_SCALE);
        this.standingModel.renderSign();
        GL11.glPopMatrix();
    }

    private void renderHangingModel(BlockWoodSign block) {
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glPushMatrix();
        GL11.glScalef(1.0F, -1.0F, -1.0F);
        this.hangingModel.render(block.isWallSign(), block.hasAttachedChains());
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    private void renderStandingText(TileEntityWoodSign sign) {
        GL11.glTranslatef(0.0F, 0.5F * SIGN_MODEL_SCALE, 0.07F * SIGN_MODEL_SCALE);
        renderText(sign, 0.016666668F * SIGN_MODEL_SCALE, 10);
    }

    private void renderHangingText(TileEntityWoodSign sign) {
        GL11.glTranslatef(0.0F, -0.32F, 0.073F);
        renderText(sign, 0.015625F * 0.9F, 9);
    }

    private void renderText(TileEntityWoodSign sign, float scale, int lineHeight) {
        FontRenderer font = this.getFontRenderer();
        GL11.glScalef(scale, -scale, scale);
        GL11.glNormal3f(0.0F, 0.0F, -scale);
        GL11.glDepthMask(false);
        for (int line = 0; line < sign.signText.length; line++) {
            String text = sign.signText[line];
            if (line == sign.lineBeingEdited) {
                text = "> " + text + " <";
            }
            font.drawString(text, -font.getStringWidth(text) / 2,
                    line * lineHeight - sign.signText.length * lineHeight / 2, 0x202020);
        }
        GL11.glDepthMask(true);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private static ResourceLocation signTexture(BlockWoodSign block) {
        String path = "textures/entity/signs/" + (block.isHangingSign() ? "hanging/" : "")
                + block.getWoodName() + ".png";
        return new ResourceLocation("minecraft", path);
    }
}
