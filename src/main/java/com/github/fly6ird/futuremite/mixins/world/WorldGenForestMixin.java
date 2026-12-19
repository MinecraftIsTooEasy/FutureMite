package com.github.fly6ird.futuremite.mixins.world;

import com.github.fly6ird.futuremite.world.gen.WorldGenBeeNest;
import net.minecraft.World;
import net.minecraft.WorldGenForest;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(WorldGenForest.class)
public abstract class WorldGenForestMixin {

    @Inject(method = "generate", at = @At("HEAD"))
    private void beginBeeNestCapture(World world, Random random, int x, int y, int z, CallbackInfoReturnable<Boolean> cir) {
        WorldGenBeeNest.beginTreeGeneration(world);
    }

    @Inject(method = "generate", at = @At("RETURN"))
    private void decorateBeeNest(World world, Random random, int x, int y, int z, CallbackInfoReturnable<Boolean> cir) {
        WorldGenBeeNest.finishTreeGeneration(world, random, Boolean.TRUE.equals(cir.getReturnValue()));
    }
}
