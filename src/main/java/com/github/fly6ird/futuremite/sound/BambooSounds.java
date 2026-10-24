package com.github.fly6ird.futuremite.sound;

import moddedmite.rustedironcore.api.sound.BlockSoundSet;
import net.minecraft.ResourceLocation;
import net.xiaoyu233.fml.reload.event.SoundsRegisterEvent;

/** Modern bamboo and bamboo-sapling sound contracts backed by vanilla 1.21.1 audio. */
public final class BambooSounds {

    public static final ResourceLocation BAMBOO_BREAK = sound("block.bamboo.break");
    public static final ResourceLocation BAMBOO_STEP = sound("block.bamboo.step");
    public static final ResourceLocation BAMBOO_PLACE = sound("block.bamboo.place");
    public static final ResourceLocation BAMBOO_HIT = sound("block.bamboo.hit");
    public static final ResourceLocation BAMBOO_FALL = sound("block.bamboo.fall");

    public static final ResourceLocation BAMBOO_SAPLING_BREAK = sound("block.bamboo_sapling.break");
    public static final ResourceLocation BAMBOO_SAPLING_PLACE = sound("block.bamboo_sapling.place");
    public static final ResourceLocation BAMBOO_SAPLING_HIT = sound("block.bamboo_sapling.hit");

    public static final BlockSoundSet BAMBOO = new BlockSoundSet(1.0F, 1.0F,
            BAMBOO_BREAK, BAMBOO_STEP, BAMBOO_PLACE, BAMBOO_HIT, BAMBOO_FALL);

    public static final BlockSoundSet BAMBOO_SAPLING = new BlockSoundSet(1.0F, 1.0F,
            BAMBOO_SAPLING_BREAK, BAMBOO_STEP, BAMBOO_SAPLING_PLACE,
            BAMBOO_SAPLING_HIT, BAMBOO_FALL);

    public static void register(SoundsRegisterEvent event) {
        event.registerSound(BAMBOO_BREAK, 6);
        event.registerSound(BAMBOO_STEP, 6);
        event.registerSound(BAMBOO_PLACE, 6);
        event.registerSound(BAMBOO_HIT, 6);
        event.registerSound(BAMBOO_FALL, 6);

        event.registerSound(BAMBOO_SAPLING_BREAK, 6);
        event.registerSound(BAMBOO_SAPLING_PLACE, 6);
        event.registerSound(BAMBOO_SAPLING_HIT, 5);
    }

    private static ResourceLocation sound(String path) {
        return new ResourceLocation("futuremite", path);
    }
}
