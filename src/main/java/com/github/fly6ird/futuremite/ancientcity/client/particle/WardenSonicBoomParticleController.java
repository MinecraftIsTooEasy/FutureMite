package com.github.fly6ird.futuremite.ancientcity.client.particle;

import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import moddedmite.rustedironcore.api.event.listener.ITickListener;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.Minecraft;
import net.minecraft.World;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class WardenSonicBoomParticleController implements ITickListener {
    private static final int ATTACK_TICK = 34;
    private static final double CHEST_HEIGHT = 1.6D;

    private final Map<Integer, Integer> previousElapsedTicks = new HashMap<>();
    private World previousWorld;

    @Override
    public void onClientTick(Minecraft client) {
        if (client.theWorld == null || client.effectRenderer == null) {
            this.previousElapsedTicks.clear();
            this.previousWorld = null;
            return;
        }
        if (client.theWorld != this.previousWorld) {
            this.previousElapsedTicks.clear();
            this.previousWorld = client.theWorld;
        }

        Set<Integer> loadedWardens = new HashSet<>();
        for (Object value : client.theWorld.loadedEntityList) {
            if (!(value instanceof EntityWarden warden)) {
                continue;
            }
            loadedWardens.add(warden.entityId);
            int elapsedTicks = warden.getSonicElapsedTicks();
            if (elapsedTicks < 0) {
                this.previousElapsedTicks.remove(warden.entityId);
                continue;
            }
            int previousTicks = this.previousElapsedTicks.getOrDefault(warden.entityId, -1);
            if (previousTicks < ATTACK_TICK && elapsedTicks >= ATTACK_TICK
                    && this.spawnParticleChain(client, warden)) {
                this.previousElapsedTicks.put(warden.entityId, elapsedTicks);
            } else if (elapsedTicks < ATTACK_TICK || previousTicks >= ATTACK_TICK) {
                this.previousElapsedTicks.put(warden.entityId, elapsedTicks);
            }
        }

        Iterator<Integer> iterator = this.previousElapsedTicks.keySet().iterator();
        while (iterator.hasNext()) {
            if (!loadedWardens.contains(iterator.next())) {
                iterator.remove();
            }
        }
    }

    private boolean spawnParticleChain(Minecraft client, EntityWarden warden) {
        Entity target = client.theWorld.getEntityByID(warden.getSonicTargetEntityId());
        if (!(target instanceof EntityLivingBase living)) {
            return false;
        }

        double startX = warden.posX;
        double startY = warden.posY + CHEST_HEIGHT;
        double startZ = warden.posZ;
        double dx = living.posX - startX;
        double dy = living.getEyePosY() - startY;
        double dz = living.posZ - startZ;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 0.001D) {
            return false;
        }

        double directionX = dx / length;
        double directionY = dy / length;
        double directionZ = dz / length;
        int particleEnd = (int) Math.floor(length) + 7;
        for (int step = 1; step < particleEnd; ++step) {
            client.effectRenderer.addEffect(new EntitySonicBoomFX(client.theWorld,
                    startX + directionX * step,
                    startY + directionY * step,
                    startZ + directionZ * step));
        }
        return true;
    }
}
