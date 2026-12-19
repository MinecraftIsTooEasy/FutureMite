package com.github.fly6ird.futuremite.mixins.world.biome;

import com.github.fly6ird.futuremite.entities.EntityRabbit;
import net.minecraft.BiomeGenBase;
import net.minecraft.BiomeGenDesert;
import net.minecraft.SpawnListEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BiomeGenDesert.class)
public class BiomeGenDesertMixin extends BiomeGenBase {

    protected BiomeGenDesertMixin(int par1) {
        super(par1);
    }

    @Inject(method = {"<init>(I)V"}, at = {@At("RETURN")})
    private void addRabbitSpawns(CallbackInfo ci) {
        this.spawnableCreatureList.add(new SpawnListEntry(EntityRabbit.class, 10, 1, 2));
    }

}
