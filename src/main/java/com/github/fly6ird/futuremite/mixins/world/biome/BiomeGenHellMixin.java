package com.github.fly6ird.futuremite.mixins.world.biome;

import com.github.fly6ird.futuremite.entities.EntityHoglin;
import net.minecraft.BiomeGenBase;
import net.minecraft.BiomeGenHell;
import net.minecraft.SpawnListEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BiomeGenHell.class)
public abstract class BiomeGenHellMixin extends BiomeGenBase {

    protected BiomeGenHellMixin(int biomeId) {
        super(biomeId);
    }

    @Inject(method = "<init>(I)V", at = @At("RETURN"))
    private void addHoglinSpawn(CallbackInfo ci) {
        this.spawnableMonsterList.add(new SpawnListEntry(EntityHoglin.class, 5, 3, 4));
    }
}
