package com.github.fly6ird.futuremite.sound;

import net.minecraft.StepSound;

public final class StepSoundHangingSign extends StepSound {

    public static final StepSoundHangingSign INSTANCE = new StepSoundHangingSign();

    private StepSoundHangingSign() {
        super("futuremite:block.hanging_sign.step", 1.0F, 1.0F);
    }

    @Override
    public String getBreakSound() {
        return "futuremite:block.hanging_sign.break";
    }

    @Override
    public String getPlaceSound() {
        return "futuremite:block.hanging_sign.break";
    }

    @Override
    public String getStepSound() {
        return "futuremite:block.hanging_sign.step";
    }
}
