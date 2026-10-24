package com.github.fly6ird.futuremite.mixins.world.biome;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.world.WorldGeneratorPlant;
import com.github.fly6ird.futuremite.world.gen.WorldGenMelon;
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

@Mixin({BiomeDecorator.class})
public abstract class BiomeDecoratorMixin {
    @Unique
    protected WorldGeneratorPlant sweetBerruGen;
    @Unique
    protected WorldGeneratorPlant bigGrassGen;
    @Unique
    protected WorldGeneratorPlant fernGen;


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
    protected int flowersExtendPerChunk;

    @Inject(method = {"<init>(Lnet/minecraft/BiomeGenBase;)V"}, at = {@At("RETURN")})
    public void BiomeDecorator(CallbackInfo callbackInfo) {
        this.flowersExtendPerChunk = 2;
    }

    @Unique
    private void ensurePlantGenerators() {
        if (this.sweetBerruGen == null) {
            this.sweetBerruGen = new WorldGeneratorPlant(Blocks.sweetBerryBush.blockID);
            this.bigGrassGen = new WorldGeneratorPlant(Blocks.bigGrass.blockID);
            this.fernGen = new WorldGeneratorPlant(Blocks.tallGrass.blockID);
        }
    }


    @Inject(method = {"decorate(Lnet/minecraft/World;Ljava/util/Random;II)V"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/BiomeDecorator;decorate()V", shift = At.Shift.AFTER)})
    private void Injector_world_decorate(CallbackInfo ci) {

        this.ensurePlantGenerators();

        int var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
        int var4 = this.randomGenerator.nextInt(128);
        int var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
        if (this.biome == BiomeGenBase.jungle && this.randomGenerator.nextInt(8) == 0) {
            (new WorldGenMelon()).generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (int i = 0; i < this.flowersExtendPerChunk; i++) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.sweetBerruGen.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);

            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.bigGrassGen.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
            if (this.biome.isFreezing()) {
                var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
                var4 = this.randomGenerator.nextInt(128);
                var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
                this.fernGen.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
            }

        }
    }
}
