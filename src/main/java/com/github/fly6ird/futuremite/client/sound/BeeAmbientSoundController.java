package com.github.fly6ird.futuremite.client.sound;

import com.github.fly6ird.futuremite.entities.EntityBee;
import moddedmite.rustedironcore.api.event.listener.ITickListener;
import net.minecraft.Minecraft;
import net.minecraft.World;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class BeeAmbientSoundController implements ITickListener {
    private final Map<Integer, EntityBee> trackedBees = new HashMap<>();
    private final Map<Integer, Boolean> aggressiveSounds = new HashMap<>();
    private World trackedWorld;

    @Override
    public void onClientTick(Minecraft client) {
        if (client.sndManager == null) {
            this.trackedBees.clear();
            this.aggressiveSounds.clear();
            this.trackedWorld = null;
            return;
        }
        if (client.theWorld == null) {
            this.stopAll(client);
            this.trackedWorld = null;
            return;
        }
        if (this.trackedWorld != client.theWorld) {
            this.stopAll(client);
            this.trackedWorld = client.theWorld;
        }

        Set<Integer> loadedBees = new HashSet<>();
        for (Object value : client.theWorld.loadedEntityList) {
            if (!(value instanceof EntityBee bee)) {
                continue;
            }
            int entityId = bee.entityId;
            loadedBees.add(entityId);
            this.updateBeeSound(client, bee);
        }

        Iterator<Map.Entry<Integer, EntityBee>> iterator = this.trackedBees.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, EntityBee> entry = iterator.next();
            if (!loadedBees.contains(entry.getKey())) {
                client.sndManager.stopEntitySound(entry.getValue());
                this.aggressiveSounds.remove(entry.getKey());
                iterator.remove();
            }
        }
    }

    private void updateBeeSound(Minecraft client, EntityBee bee) {
        int entityId = bee.entityId;
        boolean aggressive = bee.isAngry();
        Boolean previousAggressive = this.aggressiveSounds.get(entityId);
        if (previousAggressive != null && previousAggressive != aggressive) {
            client.sndManager.stopEntitySound(bee);
        }
        this.aggressiveSounds.put(entityId, aggressive);
        this.trackedBees.put(entityId, bee);

        double horizontalSpeed = Math.sqrt(bee.motionX * bee.motionX + bee.motionZ * bee.motionZ);
        float volume = clamp((float) horizontalSpeed, 0.0F, 0.5F) * 1.2F;
        float minPitch = bee.getGrowingAge() < 0 ? 1.1F : 0.7F;
        float maxPitch = bee.getGrowingAge() < 0 ? 1.5F : 1.1F;
        float pitch = minPitch + clamp((float) horizontalSpeed, minPitch, maxPitch) * (maxPitch - minPitch);

        if (!client.sndManager.isEntitySoundPlaying(bee)) {
            if (volume > 0.0F) {
                client.sndManager.playEntitySound(aggressive ? "futuremite:mob.bee.aggressive"
                        : "futuremite:mob.bee.loop", bee, volume, pitch, false);
            }
            return;
        }

        client.sndManager.updateSoundLocation(bee);
        client.sndManager.setEntitySoundPitch(bee, pitch);
        client.sndManager.setEntitySoundVolume(bee, Math.min(1.2F, volume));
    }

    private void stopAll(Minecraft client) {
        for (EntityBee bee : this.trackedBees.values()) {
            client.sndManager.stopEntitySound(bee);
        }
        this.trackedBees.clear();
        this.aggressiveSounds.clear();
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
