package com.github.fly6ird.futuremite.mixins.entity;

import com.github.fly6ird.futuremite.entities.EntityEndermite;
import net.minecraft.EntityEnderPearl;
import net.minecraft.RaycastCollision;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityEnderPearl.class)
public class EntityEnderPearlMixin {

    @Inject(method = {"onImpact"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityEnderPearl;getThrower()Lnet/minecraft/EntityLivingBase;", ordinal = 6))
    private void spawnEndermite(RaycastCollision rc, CallbackInfo ci) {
        EntityEnderPearl pearl = (EntityEnderPearl) (Object) this;
        if (pearl.getThrower().getRNG().nextFloat() < 0.05F && pearl.getThrower().worldObj.getGameRules().getGameRuleBooleanValue("doMobSpawning")) {
            EntityEndermite entityendermite = new EntityEndermite(pearl.getThrower().worldObj);
            entityendermite.setSpawnedByPlayer(true);
            entityendermite.setLocationAndAngles(pearl.posX, pearl.posY, pearl.posZ, pearl.rotationYaw, pearl.rotationPitch);
            pearl.worldObj.spawnEntityInWorld(entityendermite);
        }

    }

}
