package com.github.fly6ird.futuremite.mixins.entity;

import com.github.fly6ird.futuremite.entities.EntityRabbit;
import net.minecraft.BiomeGenBase;
import net.minecraft.BiomeGenDesert;
import net.minecraft.BiomeGenSnow;
import net.minecraft.Block;
import net.minecraft.Chunk;
import net.minecraft.EntityLiving;
import net.minecraft.EntityLivingData;
import net.minecraft.EnumCreatureType;
import net.minecraft.SpawnListEntry;
import net.minecraft.SpawnerAnimals;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.List;
import java.util.Random;

@Mixin(SpawnerAnimals.class)
public class SpawnerAnimalsMixin {

    @Inject(method = {"performWorldGenSpawning"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/World;spawnEntityInWorld(Lnet/minecraft/Entity;)Z"), locals = LocalCapture.CAPTURE_FAILHARD)
    private static void setRabbitVariant(World world, BiomeGenBase biome, EnumCreatureType creature_type, int min_x, int min_z, int range_x, int range_z, Random random, CallbackInfo ci, List creatures, SpawnListEntry entry, EntityLivingData entity_living_data, int group_size, int x, int z, int initial_x, int initial_z, boolean is_animal, int group_size_spawned, int i, boolean spawn_successful, int attempt, int y, double[] resulting_y_pos, Chunk chunk, float pos_x, float pos_y, float pos_z, EntityLiving var22, int blocks_high, boolean placement_prevented) {
        if (var22 instanceof EntityRabbit) {
            EntityRabbit entityRabbit = (EntityRabbit) var22;
            if (biome instanceof BiomeGenDesert)
                entityRabbit.setRabbitType(4);
            if (biome instanceof BiomeGenSnow) {
                System.out.println("rabbit x:" + entityRabbit.posX + "z:" + entityRabbit.posZ);
                entityRabbit.setRabbitType(1);
            }

        }
    }

    @Inject(method = {"canCreatureTypeSpawnOn"}, at = @At(value = "RETURN", ordinal = 5), cancellable = true)
    private static void allowSandAndGrassSpawns(EnumCreatureType creature_type, Block block, int metadata, boolean initial_spawn, CallbackInfoReturnable<Boolean> cir) {
        if (block == Block.sand || block == Block.grass)
            cir.setReturnValue(true);
    }
}
