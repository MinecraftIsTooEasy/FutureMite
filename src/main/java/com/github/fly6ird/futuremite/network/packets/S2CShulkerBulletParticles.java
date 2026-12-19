package com.github.fly6ird.futuremite.network.packets;

import com.github.fly6ird.futuremite.network.FutureMITENetWork;
import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumParticle;
import net.minecraft.ResourceLocation;
import net.minecraft.World;

/** Vanilla shulker bullet impact particles; coordinates survive removal of the projectile. */
public final class S2CShulkerBulletParticles implements Packet {

    private final double x;
    private final double y;
    private final double z;
    private final boolean destroyed;

    public S2CShulkerBulletParticles(double x, double y, double z, boolean destroyed) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.destroyed = destroyed;
    }

    public S2CShulkerBulletParticles(PacketByteBuf buffer) {
        this(buffer.readDouble(), buffer.readDouble(), buffer.readDouble(), buffer.readBoolean());
    }

    @Override
    public void write(PacketByteBuf buffer) {
        buffer.writeDouble(x);
        buffer.writeDouble(y);
        buffer.writeDouble(z);
        buffer.writeBoolean(destroyed);
    }

    @Override
    public void apply(EntityPlayer player) {
        World world = player.worldObj;
        EnumParticle particle = destroyed ? EnumParticle.crit : EnumParticle.largeexplode;
        int count = destroyed ? 15 : 2;
        // ServerLevel.sendParticles: Gaussian position spread 0.2, initial velocity zero.
        for (int i = 0; i < count; i++) {
            world.spawnParticle(particle, x + world.rand.nextGaussian() * 0.2D,
                    y + world.rand.nextGaussian() * 0.2D, z + world.rand.nextGaussian() * 0.2D,
                    0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public ResourceLocation getChannel() {
        return FutureMITENetWork.ShulkerBulletParticles;
    }
}
