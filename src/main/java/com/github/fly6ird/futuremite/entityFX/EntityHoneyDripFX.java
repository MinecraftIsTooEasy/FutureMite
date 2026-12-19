package com.github.fly6ird.futuremite.entityFX;

import com.github.fly6ird.futuremite.blocks.BlockHoneyHive;
import com.github.fly6ird.futuremite.misc.EnumParticles;
import net.minecraft.EntityFX;
import net.minecraft.World;

public final class EntityHoneyDripFX extends EntityFX {
    private static final float HANG_GRAVITY = 0.0006F;
    private static final float FALL_GRAVITY = 0.01F;
    private final Stage stage;

    public EntityHoneyDripFX(World world, double x, double y, double z, Stage stage) {
        super(world, x, y, z);
        this.stage = stage;
        this.noClip = false;
        this.setSize(0.01F, 0.01F);
        this.particleScale = stage == Stage.LAND ? 0.12F : 0.18F;

        switch (stage) {
            case HANG -> {
                this.particleGravity = HANG_GRAVITY;
                this.particleMaxAge = 100;
                this.setRBGColorF(0.622F, 0.508F, 0.082F);
                this.setParticleIcon(BlockHoneyHive.getHoneyDripHangIcon());
            }
            case FALL -> {
                this.particleGravity = FALL_GRAVITY;
                this.particleMaxAge = randomLifetime(64.0F);
                this.setRBGColorF(0.582F, 0.448F, 0.082F);
                this.setParticleIcon(BlockHoneyHive.getHoneyDripFallIcon());
            }
            case LAND -> {
                this.particleGravity = 0.0F;
                this.particleMaxAge = randomLifetime(16.0F);
                this.setRBGColorF(0.522F, 0.408F, 0.082F);
                this.setParticleIcon(BlockHoneyHive.getHoneyDripLandIcon());
            }
            case NECTAR -> {
                this.particleGravity = 0.007F;
                this.particleMaxAge = randomLifetime(16.0F);
                this.setRBGColorF(0.92F, 0.782F, 0.72F);
                this.setParticleIcon(BlockHoneyHive.getHoneyDripFallIcon());
            }
        }
    }

    private int randomLifetime(float base) {
        return (int) (base / (this.rand.nextDouble() * 0.8D + 0.2D));
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;

        if (this.particleAge++ >= this.particleMaxAge) {
            if (this.stage == Stage.HANG) {
                this.worldObj.spawnParticle(EnumParticles.fallingHoney, this.posX, this.posY, this.posZ,
                        this.motionX, this.motionY, this.motionZ);
            }
            this.setDead();
            return;
        }

        this.motionY -= this.particleGravity;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.98D;
        this.motionY *= 0.98D;
        this.motionZ *= 0.98D;

        if (this.onGround) {
            if (this.stage == Stage.FALL) {
                this.worldObj.spawnParticle(EnumParticles.landingHoney, this.posX, this.posY, this.posZ,
                        0.0D, 0.0D, 0.0D);
                this.worldObj.playSound(this.posX, this.posY, this.posZ, "futuremite:block.beehive.drip",
                        0.3F + this.rand.nextFloat() * 0.7F, 1.0F, false);
            }
            if (this.stage != Stage.LAND) {
                this.setDead();
            }
        }
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    public enum Stage {
        HANG,
        FALL,
        LAND,
        NECTAR
    }
}
