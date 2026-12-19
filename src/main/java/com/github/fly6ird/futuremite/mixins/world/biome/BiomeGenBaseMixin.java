package com.github.fly6ird.futuremite.mixins.world.biome;

import com.github.fly6ird.futuremite.world.structure.OceanMonument;
import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import com.github.fly6ird.futuremite.entities.EntityLlama;
import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import net.minecraft.BiomeGenBase;
import net.minecraft.BiomeGenOcean;
import net.minecraft.BiomeGenHills;
import net.minecraft.EnumCreatureType;
import net.minecraft.SpawnListEntry;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(BiomeGenBase.class)
public class BiomeGenBaseMixin {

    @Inject(method = {"<init>(I)V"}, at = @At("RETURN"))
    private void addFishSpawns(int biomeId, CallbackInfo ci) {
        BiomeGenBase biome = (BiomeGenBase) (Object) this;
        if (biome instanceof BiomeGenOcean) {
            biome.getSpawnableList(EnumCreatureType.aquatic).add(new SpawnListEntry(EntityTropicalFish.class, 25, 8, 8));
            biome.getSpawnableList(EnumCreatureType.aquatic).add(new SpawnListEntry(EntityPufferFish.class, 5, 1, 3));
        }
        if (biome instanceof BiomeGenHills) {
            biome.getSpawnableList(EnumCreatureType.animal).add(new SpawnListEntry(EntityLlama.class, 5, 4, 6));
        }
    }

    @Inject(method = "decorate", at = @At("TAIL"))
    private void generateOceanMonument(World par1World, Random par2Random, int chunk_x, int chunk_z, CallbackInfo ci) {
        if (par1World.isOverworld() && OceanMonument.canSpawnAt(par1World, chunk_x, chunk_z)) {

            int x = chunk_x * 16 + par2Random.nextInt(16);
            int y = 256;
            int z = chunk_z * 16 + par2Random.nextInt(16);
            for (; y > 0; y--)
                if (!par1World.isAirBlock(x, y, z))
                    break;
            int monumentCeiling = y - (1 + par2Random.nextInt(3));
            System.out.print("OceanMonument:X" + x + "Z:" + z);
            OceanMonument.buildTemple(par1World, x, monumentCeiling - 22, z);
        }
    }

    @Inject(method = "setMinMaxHeight", at = @At("RETURN"))
    private void setOceanTerrainHeight(float par1, float par2, CallbackInfoReturnable<BiomeGenBase> cir) {
        BiomeGenBase biome = (BiomeGenBase) (Object) this;
        if (biome instanceof BiomeGenOcean) {
            biome.minHeight = -1.8f;
            biome.maxHeight = 0.1f;
        }
    }
}
