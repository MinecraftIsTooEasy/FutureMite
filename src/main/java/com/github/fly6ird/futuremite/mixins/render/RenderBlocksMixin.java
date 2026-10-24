package com.github.fly6ird.futuremite.mixins.render;

import com.github.fly6ird.futuremite.api.EnumItemRenderType;
import com.github.fly6ird.futuremite.api.IRenderBlock;
import com.github.fly6ird.futuremite.blocks.BlockCampfire;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.client.render.BedWorldRenderer;
import com.github.fly6ird.futuremite.render.*;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({RenderBlocks.class})
public abstract class RenderBlocksMixin implements IRenderBlock {
    @Shadow
    private Icon overrideBlockTexture;

    @Shadow
    public IBlockAccess blockAccess;

    @Shadow
    public Icon getBlockIconFromSideAndMetadata(Block par1Block, int side, int metadata) {
        Icon par1Icon = par1Block.getIcon(side, metadata);
        return par1Icon != null ? par1Icon : ((TextureMap) Minecraft.theMinecraft.getTextureManager().getTexture(TextureMap.locationBlocksTexture)).getAtlasSprite("missingno");
    }

    @Unique
    private EnumItemRenderType renderItemType;  //0为物品栏  1为手持  2为凋落物

    @Inject(method = "renderBlockByRenderType", at = @At("HEAD"), cancellable = true)
    private void renderModernBed(Block par1Block, int x, int y, int z, CallbackInfoReturnable<Boolean> cir) {
        if (this.overrideBlockTexture == null
                && par1Block instanceof BlockBed
                && BedWorldRenderer.render(par1Block, this.blockAccess, x, y, z)) {
            cir.setReturnValue(true);
            return;
        }

        int RenderType = par1Block.getRenderType();
        if (RenderType == RenderTypes.chainRenderType) {
            Icon Photo = this.overrideBlockTexture == null ? this.getBlockIconFromSideAndMetadata(par1Block, 0, this.blockAccess.getBlockMetadata(x, y, z)) : this.overrideBlockTexture;
            RenderChain.instance.drawChain(par1Block, this.blockAccess.getBlockMetadata(x, y, z), x, y, z, Photo, this.blockAccess);
            cir.setReturnValue(true);
        }
        if (RenderType == RenderTypes.normalcampfireRenderType) {
            RenderNormalCampfire.instance.DrawRenderCampfire(par1Block, this.blockAccess.getBlockMetadata(x, y, z), x, y, z, this.blockAccess);
            cir.setReturnValue(true);
        }
        if (RenderType == RenderTypes.campfireRenderType) {
            if (par1Block instanceof BlockCampfire) {
                if (((BlockCampfire) par1Block).getIsActive())
                    RenderCampfire.instance.DrawRenderCampfire((BlockCampfire) par1Block, this.blockAccess.getBlockMetadata(x, y, z), x, y, z, this.blockAccess);
                else
                    RenderNormalCampfire.instance.DrawRenderCampfire(par1Block, this.blockAccess.getBlockMetadata(x, y, z), x, y, z, this.blockAccess);
                cir.setReturnValue(true);
            }

        }
        if (RenderType == RenderTypes.lanternRenderType) {
            RenderLantern.instance.DrawBlockLantern(par1Block, this.blockAccess.getBlockMetadata(x, y, z), x, y, z, this.blockAccess);
            cir.setReturnValue(true);
        }
    }

    @Override
    public void FutureMITE$setFlag(EnumItemRenderType type) {
        renderItemType = type;
    }

    @Override
    public EnumItemRenderType FutureMITE$getFlag() {
        return renderItemType;
    }
}
