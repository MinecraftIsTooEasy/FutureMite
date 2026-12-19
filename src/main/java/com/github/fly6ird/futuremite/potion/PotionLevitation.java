package com.github.fly6ird.futuremite.potion;

import moddedmite.rustedironcore.api.util.PotionExtend;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.ResourceLocation;

public final class PotionLevitation extends PotionExtend {

    public PotionLevitation(int id) {
        super(id, true, 0xCEFFFF, new ResourceLocation("minecraft:textures/mob_effect/levitation.png"));
        setPotionName("effect.minecraft.levitation");
    }

    @Override
    public void performEffect(EntityLivingBase entity, int amplifier) {
        if (entity instanceof EntityPlayer player && player.capabilities.isFlying) {
            return;
        }
        // MITE subtracts gravity later in moveEntityWithHeading; compensate that term only.
        entity.motionY += (0.05D * (amplifier + 1) - entity.motionY) * 0.2D;
        entity.fallDistance = 0.0F;
        if (!entity.isInWater() && !entity.handleLavaMovement()) {
            entity.motionY += 0.08D;
        }
    }

    @Override
    public int getEffectInterval(int amplifier) {
        return 1;
    }
}
