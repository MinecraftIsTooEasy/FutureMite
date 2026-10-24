package com.github.fly6ird.futuremite.models;

import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;

public final class ModelBedItem extends ModelBase {

    private final ModelRenderer headMain;
    private final ModelRenderer headLeftLeg;
    private final ModelRenderer headRightLeg;
    private final ModelRenderer footMain;
    private final ModelRenderer footLeftLeg;
    private final ModelRenderer footRightLeg;

    public ModelBedItem() {
        this.headMain = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
        this.headMain.addBox(0.0F, 0.0F, 0.0F, 16, 16, 6);

        this.headLeftLeg = new ModelRenderer(this, 50, 6).setTextureSize(64, 64);
        this.headLeftLeg.addBox(0.0F, 6.0F, 0.0F, 3, 3, 3);
        this.headLeftLeg.rotateAngleX = (float) (Math.PI / 2.0D);
        this.headLeftLeg.rotateAngleZ = (float) (Math.PI / 2.0D);

        this.headRightLeg = new ModelRenderer(this, 50, 18).setTextureSize(64, 64);
        this.headRightLeg.addBox(-16.0F, 6.0F, 0.0F, 3, 3, 3);
        this.headRightLeg.rotateAngleX = (float) (Math.PI / 2.0D);
        this.headRightLeg.rotateAngleZ = (float) Math.PI;

        this.footMain = new ModelRenderer(this, 0, 22).setTextureSize(64, 64);
        this.footMain.addBox(0.0F, 0.0F, 0.0F, 16, 16, 6);

        this.footLeftLeg = new ModelRenderer(this, 50, 0).setTextureSize(64, 64);
        this.footLeftLeg.addBox(0.0F, 6.0F, -16.0F, 3, 3, 3);
        this.footLeftLeg.rotateAngleX = (float) (Math.PI / 2.0D);

        this.footRightLeg = new ModelRenderer(this, 50, 12).setTextureSize(64, 64);
        this.footRightLeg.addBox(-16.0F, 6.0F, -16.0F, 3, 3, 3);
        this.footRightLeg.rotateAngleX = (float) (Math.PI / 2.0D);
        this.footRightLeg.rotateAngleZ = (float) (Math.PI * 3.0D / 2.0D);
    }

    public void renderHead(float scale) {
        this.headMain.render(scale);
        this.headLeftLeg.render(scale);
        this.headRightLeg.render(scale);
    }

    public void renderFoot(float scale) {
        this.footMain.render(scale);
        this.footLeftLeg.render(scale);
        this.footRightLeg.render(scale);
    }
}
