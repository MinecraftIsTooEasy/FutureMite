package com.github.fly6ird.futuremite.mixins.item;

import com.github.fly6ird.futuremite.blocks.BlockModSapling;
import net.minecraft.Block;
import net.minecraft.EnumFace;
import net.minecraft.Item;
import net.minecraft.ItemDye;
import net.minecraft.ItemStack;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemDye.class)
public class ItemDyeMixin extends Item {

    @Inject(method = "tryFertilize", at = @At("HEAD"), cancellable = true)
    private static void onTryFertilize(ItemStack item_stack, World world, int x, int y, int z, EnumFace face, CallbackInfoReturnable<Boolean> cir) {
        Block block = world.getBlock(x, y, z);
        if (block instanceof BlockModSapling) {

            if ((double) world.rand.nextFloat() < 0.45D) {
                if (((BlockModSapling) block).markOrGrowMarked(world, x, y, z, world.rand)) {
                    if (!world.isRemote) {
                        world.playAuxSFX(2005, x, y, z, 0);
                    }
                }

            }

            cir.setReturnValue(true);
        }
    }

}
