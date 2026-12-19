package com.github.fly6ird.futuremite.mixins.block;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.items.ItemSponge;
import net.minecraft.Block;
import net.minecraft.Item;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public class BlockMixin {

    @Shadow
    @Final
    public static Block sponge;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void registerSpongeItem(CallbackInfo ci) {
        Item.itemsList[sponge.blockID] = new ItemSponge(sponge);
    }

    @ModifyVariable(method = "canBePlacedOnBlock(ILnet/minecraft/Block;ID)Z", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private Block useFarmlandPlacementRulesForDirtPath(Block block_below) {
        if (block_below == Blocks.dirtPath)
            return Block.tilledField;
        else
            return block_below;
    }
}
