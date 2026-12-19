package com.github.fly6ird.futuremite.render;

import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;

final class HangingWoodSignModel extends ModelBase {

    private static final float HANGING_SIGN_PIXEL = 0.0625F;
    private final ModelRenderer board;
    private final ModelRenderer wallPlank;
    private final ModelRenderer leftFrontChain;
    private final ModelRenderer leftBackChain;
    private final ModelRenderer rightFrontChain;
    private final ModelRenderer rightBackChain;
    private final ModelRenderer attachedChains;

    HangingWoodSignModel() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.board = part(0, 12, -7.0F, 0.0F, -1.0F, 14, 10, 2);
        this.wallPlank = part(0, 0, -8.0F, -6.0F, -2.0F, 16, 2, 4);
        this.leftFrontChain = chain(0, 6, -5.0F, -(float) Math.PI / 4.0F);
        this.leftBackChain = chain(6, 6, -5.0F, (float) Math.PI / 4.0F);
        this.rightFrontChain = chain(0, 6, 5.0F, -(float) Math.PI / 4.0F);
        this.rightBackChain = chain(6, 6, 5.0F, (float) Math.PI / 4.0F);
        this.attachedChains = part(14, 6, -6.0F, -6.0F, 0.0F, 12, 6, 0);
    }

    void render(boolean wallSign, boolean attached) {
        this.board.render(HANGING_SIGN_PIXEL);
        if (wallSign) {
            this.wallPlank.render(HANGING_SIGN_PIXEL);
        }
        if (attached && !wallSign) {
            this.attachedChains.render(HANGING_SIGN_PIXEL);
        } else {
            this.leftFrontChain.render(HANGING_SIGN_PIXEL);
            this.leftBackChain.render(HANGING_SIGN_PIXEL);
            this.rightFrontChain.render(HANGING_SIGN_PIXEL);
            this.rightBackChain.render(HANGING_SIGN_PIXEL);
        }
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth) {
        ModelRenderer part = new ModelRenderer(this, u, v);
        part.addBox(x, y, z, width, height, depth, 0.0F);
        return part;
    }

    private ModelRenderer chain(int u, int v, float x, float rotationY) {
        ModelRenderer chain = part(u, v, -1.5F, 0.0F, 0.0F, 3, 6, 0);
        chain.setRotationPoint(x, -6.0F, 0.0F);
        chain.rotateAngleY = rotationY;
        return chain;
    }
}
