package com.github.fly6ird.futuremite.events.listener;

import com.github.fly6ird.futuremite.entities.EntityArmorStand;
import com.github.fly6ird.futuremite.entities.EntityBee;
import com.github.fly6ird.futuremite.entities.EntityHoglin;
import com.github.fly6ird.futuremite.entities.EntityLlama;
import com.github.fly6ird.futuremite.entities.EntityLlamaSpit;
import com.github.fly6ird.futuremite.entities.EntityShulker;
import com.github.fly6ird.futuremite.entities.EntityShulkerBullet;
import com.github.fly6ird.futuremite.entities.EntityNewBoat;
import com.github.fly6ird.futuremite.entities.EntityNewBoatSeat;
import com.github.fly6ird.futuremite.entities.EntityNewBoatWithChest;
import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import com.github.fly6ird.futuremite.entities.EntityZoglin;
import moddedmite.rustedironcore.api.event.events.EntityTrackerRegisterEvent;
import moddedmite.rustedironcore.api.event.handler.EntityTrackerHandler;
import moddedmite.rustedironcore.api.util.IdUtilExtra;
import net.minecraft.Packet23VehicleSpawn;
import net.minecraft.Entity;
import net.minecraft.WorldClient;

import java.util.function.Consumer;

public class EntityTrackerRegistry implements Consumer<EntityTrackerRegisterEvent> {
    @Override
    public void accept(EntityTrackerRegisterEvent event) {
        event.registerEntityTracker(entity -> entity instanceof EntityShulker, 80, 3, false);
        event.registerEntityTracker(entity -> entity instanceof EntityShulkerBullet, 64, 1, true);
        int bulletType = IdUtilExtra.getNextPacket23Type();
        event.registerEntityPacket(entity -> entity instanceof EntityShulkerBullet, bulletType,
                entity -> new Packet23VehicleSpawn(entity, bulletType, 1),
                (world, x, y, z, packet) -> new EntityShulkerBullet(world, x, y, z,
                        packet.approx_motion_x, packet.approx_motion_y, packet.approx_motion_z));
        event.registerEntityTracker(entity -> entity instanceof EntityTropicalFish, 64, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityPufferFish, 64, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityBee, 64, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityNewBoat, 80, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityNewBoatWithChest, 80, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityNewBoatSeat, 80, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityArmorStand, 64, 5, true);
        event.registerEntityTracker(entity -> entity instanceof EntityHoglin || entity instanceof EntityZoglin,
                80, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityLlama, 80, 3, true);
        event.registerEntityTracker(entity -> entity instanceof EntityLlamaSpit, 64, 1, true);
        int llamaSpitType = IdUtilExtra.getNextPacket23Type();
        event.registerEntityPacket(entity -> entity instanceof EntityLlamaSpit, llamaSpitType,
                entity -> new Packet23VehicleSpawn(entity, llamaSpitType, 1),
                (world, x, y, z, packet) -> new EntityLlamaSpit(world, x, y, z));

        event.registerEntityPacket(entity -> entity instanceof EntityBee, transform(EntityBee::new));
        event.registerEntityPacket(entity -> entity instanceof EntityHoglin, transform(EntityHoglin::new));
        event.registerEntityPacket(entity -> entity instanceof EntityZoglin, transform(EntityZoglin::new));
        event.registerEntityPacket(entity -> entity instanceof EntityLlama, transform(EntityLlama::new));
        event.registerEntityPacket(entity -> entity instanceof EntityTropicalFish, transform(EntityTropicalFish::new));
        event.registerEntityPacket(entity -> entity instanceof EntityPufferFish, transform(EntityPufferFish::new));
        event.registerEntityPacket(entity -> entity instanceof EntityNewBoat, transform(EntityNewBoat::new));
        event.registerEntityPacket(entity -> entity instanceof EntityNewBoatWithChest, transform(EntityNewBoatWithChest::new));
        event.registerEntityPacket(entity -> entity instanceof EntityNewBoatSeat, transform(EntityNewBoatSeat::new));
    }

    private static EntityTrackerHandler.EntitySupplier transform(SimpleConstructor simpleConstructor) {
        return (world, x, y, z, packet) -> simpleConstructor.get(world, x, y, z);
    }


    @FunctionalInterface
    private interface SimpleConstructor {
        Entity get(WorldClient world, double x, double y, double z);
    }
}
