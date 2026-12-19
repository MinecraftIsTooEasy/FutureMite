package com.github.fly6ird.futuremite.mixins.item;

import com.github.fly6ird.futuremite.blocks.BlockModStairs;
import com.github.fly6ird.futuremite.blocks.BlockModWoodPlanks;
import com.github.fly6ird.futuremite.blocks.BlockModLog;
import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.items.ShulkerBoxContents;
import net.minecraft.EntityPlayer;
import net.minecraft.Slot;
import net.minecraft.Block;
import net.minecraft.Item;
import net.minecraft.ItemBlock;
import net.minecraft.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ItemBlock.class)
public abstract class ItemBlockMixin extends Item {

    @Inject(method = "addInformation", at = @At("TAIL"))
    private void addShulkerBoxContents(ItemStack stack, EntityPlayer player, List<String> info, boolean extended, Slot slot, CallbackInfo ci) {
        if (getBlock() instanceof BlockShulkerBox) {
            ShulkerBoxContents.addTooltip(stack, info);
        }
    }

    @Shadow
    public abstract Block getBlock();

    @Inject(method = "getBurnTime", at = @At("HEAD"), cancellable = true)
    private void setWoodBlockBurnTime(ItemStack item_stack, CallbackInfoReturnable<Integer> cir) {
        Block block = this.getBlock();
        if (block instanceof BlockModLog) {
            cir.setReturnValue(1600);
        }
        if (block instanceof BlockModWoodPlanks) {
            cir.setReturnValue(400);
        }
        if (block instanceof BlockModStairs) {
            cir.setReturnValue(400);
        }
    }
}
