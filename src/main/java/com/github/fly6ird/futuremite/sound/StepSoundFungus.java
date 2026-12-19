package com.github.fly6ird.futuremite.sound;

import net.minecraft.StepSound;

public final class StepSoundFungus extends StepSound {

    public StepSoundFungus(String name, float volume, float pitch) {
        super(name, volume, pitch);
    }

    @Override
    public String getBreakSound() {
        return "futuremite:block.fungus.break";
    }

    @Override
    public String getPlaceSound() {
        return "step.grass";
    }

    @Override
    public String getStepSound() {
        return "step.grass";
    }
}
