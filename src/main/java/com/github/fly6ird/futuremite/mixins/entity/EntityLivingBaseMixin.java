package com.github.fly6ird.futuremite.mixins.entity;

import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.EntityLivingBase;
import net.minecraft.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixin {

    @Inject(method = "isOnLadder", at = @At("HEAD"), cancellable = true)
    private void checkScaffoldingClimb(CallbackInfoReturnable<Boolean> cir) {
        EntityLivingBase entity = (EntityLivingBase) (Object) this;
        int blockId = entity.worldObj.getBlockId(
                MathHelper.floor_double(entity.posX),
                MathHelper.floor_double(entity.boundingBox.minY),
                MathHelper.floor_double(entity.posZ)
        );
        if (blockId == Blocks.scaffolding.blockID) {
            cir.setReturnValue(true);
        }
    }
}
