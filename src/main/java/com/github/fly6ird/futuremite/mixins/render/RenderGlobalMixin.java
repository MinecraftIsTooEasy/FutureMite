package com.github.fly6ird.futuremite.mixins.render;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.entityFX.EntityBigSmokeFX;
import com.github.fly6ird.futuremite.entityFX.EntityHoneyDripFX;
import com.github.fly6ird.futuremite.entityFX.EntityEndRodFX;
import com.github.fly6ird.futuremite.entityFX.EntitySoulFlameFX;
import com.github.fly6ird.futuremite.misc.EnumParticles;
import net.minecraft.EntityFX;
import net.minecraft.EnumParticle;
import net.minecraft.Minecraft;
import net.minecraft.RenderGlobal;
import net.minecraft.WorldClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderGlobal.class)

public class RenderGlobalMixin {

    @Shadow
    private WorldClient theWorld;

    @Shadow
    private Minecraft mc;

    //修复叶子透视的问题
    @Inject(method = "loadRenderers", at = @At(value = "INVOKE", target = "Lnet/minecraft/BlockLeaves;setGraphicsLevel(Z)V"))
    private void updateLeavesGraphicsLevel(CallbackInfo ci) {
        Blocks.acacia.Leaves.setGraphicsLevel(this.mc.gameSettings.isFancyGraphicsEnabled());
        Blocks.darkOak.Leaves.setGraphicsLevel(this.mc.gameSettings.isFancyGraphicsEnabled());
        Blocks.cherry.Leaves.setGraphicsLevel(this.mc.gameSettings.isFancyGraphicsEnabled());
        Blocks.mangrove.Leaves.setGraphicsLevel(this.mc.gameSettings.isFancyGraphicsEnabled());
    }

    @Inject(method = "doSpawnParticle", at = @At(value = "RETURN", ordinal = 3))
    private void spawnFutureParticles(EnumParticle enum_particle, int index, int metadata, double posX, double posY, double posZ, double par8, double par10, double par12, CallbackInfoReturnable<EntityFX> cir) {
        EntityFX var21;
        if (enum_particle == EnumParticles.endRod) {
            this.mc.effectRenderer.addEffect(new EntityEndRodFX(this.theWorld, posX, posY, posZ, par8, par10, par12));
        }
        if (enum_particle == EnumParticles.soulFlame) {
            var21 = new EntitySoulFlameFX(this.theWorld, posX, posY, posZ, par8, par10, par12);
            this.mc.effectRenderer.addEffect(var21);
        }
        if (enum_particle == EnumParticles.largerSmoke) {
            var21 = new EntityBigSmokeFX(this.theWorld, (int) posX, (int) posY, (int) posZ, false);
            this.mc.effectRenderer.addEffect(var21);
        }
        if (enum_particle == EnumParticles.drippingHoney) {
            this.mc.effectRenderer.addEffect(new EntityHoneyDripFX(this.theWorld, posX, posY, posZ,
                    EntityHoneyDripFX.Stage.HANG));
        }
        if (enum_particle == EnumParticles.fallingHoney) {
            this.mc.effectRenderer.addEffect(new EntityHoneyDripFX(this.theWorld, posX, posY, posZ,
                    EntityHoneyDripFX.Stage.FALL));
        }
        if (enum_particle == EnumParticles.landingHoney) {
            this.mc.effectRenderer.addEffect(new EntityHoneyDripFX(this.theWorld, posX, posY, posZ,
                    EntityHoneyDripFX.Stage.LAND));
        }
        if (enum_particle == EnumParticles.fallingNectar) {
            this.mc.effectRenderer.addEffect(new EntityHoneyDripFX(this.theWorld, posX, posY, posZ,
                    EntityHoneyDripFX.Stage.NECTAR));
        }
    }

}



