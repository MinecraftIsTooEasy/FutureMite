package com.github.fly6ird.futuremite.mixins.world;

import com.github.fly6ird.futuremite.world.gen.WorldGenBeeNest;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class WorldMixin {

    @Inject(method = "setBlock(IIIIII)Z", at = @At("RETURN"))
    private void captureTreeBlocks(int x, int y, int z, int blockId, int metadata, int flags, CallbackInfoReturnable<Boolean> cir) {
        if (Boolean.TRUE.equals(cir.getReturnValue())) {
            WorldGenBeeNest.recordTreeBlock((World) (Object) this, x, y, z);
        }
    }
}
