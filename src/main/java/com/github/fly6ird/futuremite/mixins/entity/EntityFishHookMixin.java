package com.github.fly6ird.futuremite.mixins.entity;

import com.github.fly6ird.futuremite.items.Items;
import net.minecraft.BiomeGenBase;
import net.minecraft.EntityFishHook;
import net.minecraft.Item;
import net.minecraft.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityFishHook.class)
public abstract class EntityFishHookMixin {

    @Inject(method = "getFishType", at = @At("RETURN"), cancellable = true)
    private void addFutureFishCatches(CallbackInfoReturnable<Item> cir) {
        EntityFishHook hook = (EntityFishHook) (Object) this;
        Item fishType = cir.getReturnValue();
        if (fishType != Item.fishRaw) {
            return;
        }

        if (hook.worldObj.getBiomeGenForCoords(MathHelper.floor_double(hook.posX),
                MathHelper.floor_double(hook.posZ)) != BiomeGenBase.ocean) {
            return;
        }

        float roll = hook.worldObj.rand.nextFloat();
        if (roll < 0.02F) {
            cir.setReturnValue(Items.tropicalFish);
        } else if (roll < 0.15F) {
            cir.setReturnValue(Items.pufferfish);
        }
    }
}
