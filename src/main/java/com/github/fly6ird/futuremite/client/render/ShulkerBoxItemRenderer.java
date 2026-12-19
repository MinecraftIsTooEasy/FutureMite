package com.github.fly6ird.futuremite.client.render;

import com.github.fly6ird.futuremite.models.ModelShulker;
import com.github.fly6ird.futuremite.render.TileEntityShulkerBoxRenderer;
import moddedmite.rustedironcore.api.model.BuiltInEntityRenderer;
import moddedmite.rustedironcore.api.model.JsonModelDisplayContext;
import net.minecraft.EnumFacing;
import net.minecraft.ItemStack;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;

public final class ShulkerBoxItemRenderer implements BuiltInEntityRenderer {

    private final ModelShulker model = new ModelShulker();
    private final ResourceLocation texture;

    public ShulkerBoxItemRenderer(String color) {
        texture = TileEntityShulkerBoxRenderer.texture(color);
    }

    @Override
    public void render(ItemStack stack, JsonModelDisplayContext context) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        TileEntityShulkerBoxRenderer.renderModel(model, EnumFacing.UP, 0, 0, 0, 0);
    }
}
