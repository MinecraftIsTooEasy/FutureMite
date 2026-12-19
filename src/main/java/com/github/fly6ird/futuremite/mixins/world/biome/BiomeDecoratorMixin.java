package com.github.fly6ird.futuremite.mixins.world.biome;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.world.WorldGeneratorPlant;
import com.github.fly6ird.futuremite.world.biome.ModBiomes;
import com.github.fly6ird.futuremite.world.gen.WorldGenGlowBerryVines;
import com.github.fly6ird.futuremite.world.gen.WorldGenKelp;
import com.github.fly6ird.futuremite.world.gen.WorldGenMelon;
import com.github.fly6ird.futuremite.world.gen.WorldGenNetherFungi;
import net.minecraft.BiomeDecorator;
import net.minecraft.BiomeGenBase;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(BiomeDecorator.class)
public abstract class BiomeDecoratorMixin {

    @Unique
    private static final WorldGenKelp futuremite$kelpGenerator = new WorldGenKelp();
    @Unique
    private static final WorldGenGlowBerryVines futuremite$glowBerryVineGenerator = new WorldGenGlowBerryVines();
    @Unique
    private static final WorldGenNetherFungi futuremite$netherFungiGenerator = new WorldGenNetherFungi();

    @Unique
    private WorldGeneratorPlant futuremite$sweetBerryGenerator;
    @Unique
    private WorldGeneratorPlant futuremite$bigGrassGenerator;
    @Unique
    private WorldGeneratorPlant futuremite$fernGenerator;

    @Shadow
    protected Random randomGenerator;

    @Shadow
    protected int chunk_X;

    @Shadow
    protected int chunk_Z;

    @Shadow
    protected World currentWorld;

    @Shadow
    protected BiomeGenBase biome;

    @Unique
    private int futuremite$additionalPlantsPerChunk;

    @Inject(method = {"<init>(Lnet/minecraft/BiomeGenBase;)V"}, at = {@At("RETURN")})
    private void initializePlantDensity(CallbackInfo ci) {
        this.futuremite$additionalPlantsPerChunk = 2;
    }

    @Unique
    private void futuremite$initializePlantGenerators() {
        if (this.futuremite$sweetBerryGenerator == null) {
            this.futuremite$sweetBerryGenerator = new WorldGeneratorPlant(Blocks.sweetBerryBush.blockID);
            this.futuremite$bigGrassGenerator = new WorldGeneratorPlant(Blocks.bigGrass.blockID);
            this.futuremite$fernGenerator = new WorldGeneratorPlant(Blocks.tallGrass.blockID);
        }
    }

    @Inject(method = {"decorate(Lnet/minecraft/World;Ljava/util/Random;II)V"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/BiomeDecorator;decorate()V", shift = At.Shift.AFTER)})
    private void generateAdditionalPlants(CallbackInfo ci) {

        this.futuremite$initializePlantGenerators();

        int var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
        int var4 = this.randomGenerator.nextInt(128);
        int var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
        if (this.biome == BiomeGenBase.hell) {
            futuremite$netherFungiGenerator.generate(this.currentWorld, this.randomGenerator, var3, 40, var7);
        } else if (this.biome == BiomeGenBase.ocean || this.biome == ModBiomes.deepOcean) {
            futuremite$kelpGenerator.generate(this.currentWorld, this.randomGenerator, var3, 62, var7);
        }
        if (this.biome != BiomeGenBase.hell) {
            futuremite$glowBerryVineGenerator.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        if (this.biome == BiomeGenBase.jungle && this.randomGenerator.nextInt(8) == 0) {
            (new WorldGenMelon()).generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (int i = 0; i < this.futuremite$additionalPlantsPerChunk; i++) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.futuremite$sweetBerryGenerator.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);

            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.futuremite$bigGrassGenerator.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
            if (this.biome.isFreezing()) {
                var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
                var4 = this.randomGenerator.nextInt(128);
                var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
                this.futuremite$fernGenerator.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
            }

        }
    }

}
