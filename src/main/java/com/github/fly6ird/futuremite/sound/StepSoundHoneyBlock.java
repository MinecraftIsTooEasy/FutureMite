package com.github.fly6ird.futuremite.sound;

import net.minecraft.StepSound;

public final class StepSoundHoneyBlock extends StepSound {
    public StepSoundHoneyBlock(String name, float volume, float pitch) {
        super(name, volume, pitch);
    }

    @Override
    public String getBreakSound() {
        return "futuremite:block.honey_block.break";
    }

    @Override
    public String getPlaceSound() {
        return "futuremite:block.honey_block.step";
    }

    @Override
    public String getStepSound() {
        return "futuremite:block.honey_block.step";
    }
}
