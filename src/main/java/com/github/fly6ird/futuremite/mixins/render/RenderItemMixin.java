package com.github.fly6ird.futuremite.mixins.render;

import com.github.fly6ird.futuremite.api.EnumItemRenderType;
import com.github.fly6ird.futuremite.api.IRenderBlock;
import net.minecraft.EntityItem;
import net.minecraft.FontRenderer;
import net.minecraft.ItemStack;
import net.minecraft.RenderBlocks;
import net.minecraft.RenderItem;
import net.minecraft.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderItem.class)
public class RenderItemMixin {

    @Shadow
    private RenderBlocks itemRenderBlocks;

    //物品栏渲染
    @Inject(method = {"renderItemIntoGUI"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/RenderBlocks;renderBlockAsItem(Lnet/minecraft/Block;IF)V")})
    private void setInventoryRenderContext(FontRenderer par1FontRenderer, TextureManager par2TextureManager, ItemStack par3ItemStack, int par4, int par5, CallbackInfo ci) {
        ((IRenderBlock) this.itemRenderBlocks).FutureMITE$setFlag(EnumItemRenderType.INVENTORY);
    }

    //凋落物
    @Inject(method = {"doRenderItem"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/RenderBlocks;renderBlockAsItem(Lnet/minecraft/Block;IF)V")})
    private void setDroppedItemRenderContext(EntityItem par1EntityItem, double par2, double par4, double par6, float par8, float par9, CallbackInfo ci) {
        ((IRenderBlock) this.itemRenderBlocks).FutureMITE$setFlag(EnumItemRenderType.ENTITY);
    }
}
