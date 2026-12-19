package com.github.fly6ird.futuremite.mixins.render;

import com.github.fly6ird.futuremite.api.EnumItemRenderType;
import com.github.fly6ird.futuremite.api.IRenderBlock;
import net.minecraft.EntityLivingBase;
import net.minecraft.ItemRenderer;
import net.minecraft.ItemStack;
import net.minecraft.RenderBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @Shadow
    private RenderBlocks renderBlocksInstance;

    //手持
    @Inject(method = "renderItem(Lnet/minecraft/EntityLivingBase;Lnet/minecraft/ItemStack;I)V", at = {@At(value = "INVOKE", target = "Lnet/minecraft/RenderBlocks;renderBlockAsItem(Lnet/minecraft/Block;IF)V")})
    private void setHeldItemRenderContext(EntityLivingBase par1EntityLivingBase, ItemStack par2ItemStack, int par3, CallbackInfo ci) {
        ((IRenderBlock) this.renderBlocksInstance).FutureMITE$setFlag(EnumItemRenderType.HAND);

    }
}
