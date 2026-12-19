package com.github.fly6ird.futuremite.mixins.item;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.Block;
import net.minecraft.ItemScythe;
import net.minecraft.ItemTool;
import net.minecraft.Material;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemScythe.class)
public abstract class ItemScytheMixin extends ItemTool {

    protected ItemScytheMixin(int par1, Material material) {
        super(par1, material);
    }

    @Inject(method = "<init>(ILnet/minecraft/Material;)V", at = @At("RETURN"))
    private void addTallGrassToEffectiveBlocks(CallbackInfo ci) {
        this.addBlocksEffectiveAgainst(new Block[]{Blocks.bigGrass});
    }
}
