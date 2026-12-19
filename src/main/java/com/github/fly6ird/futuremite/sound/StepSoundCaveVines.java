package com.github.fly6ird.futuremite.sound;

import net.minecraft.StepSound;

public final class StepSoundCaveVines extends StepSound {

    public StepSoundCaveVines(String name, float volume, float pitch) {
        super(name, volume, pitch);
    }

    @Override
    public String getBreakSound() {
        return "futuremite:block.cave_vines.break";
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
