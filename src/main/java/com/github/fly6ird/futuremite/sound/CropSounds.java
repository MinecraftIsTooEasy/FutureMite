package com.github.fly6ird.futuremite.sound;

import moddedmite.rustedironcore.api.sound.BlockSoundSet;
import moddedmite.rustedironcore.api.sound.SoundEvents;
import net.minecraft.ResourceLocation;

/** Vanilla 1.21.1 SoundType.CROP; sounds.json retains the original sample volumes and pitches. */
public final class CropSounds {

    private static final ResourceLocation BREAK = register("block.crop.break");
    private static final ResourceLocation STEP = register("block.grass.step");
    private static final ResourceLocation PLACE = register("item.crop.plant");
    private static final ResourceLocation HIT = register("block.grass.hit");
    private static final ResourceLocation FALL = register("block.grass.fall");

    public static final BlockSoundSet CROP = new BlockSoundSet(1.0F, 1.0F, BREAK, STEP, PLACE, HIT, FALL);

    private static ResourceLocation register(String path) {
        return SoundEvents.register(new ResourceLocation("futuremite", path)).getId();
    }
}
