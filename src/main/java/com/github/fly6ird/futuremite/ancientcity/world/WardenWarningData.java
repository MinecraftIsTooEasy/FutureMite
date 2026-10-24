package com.github.fly6ird.futuremite.ancientcity.world;

import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.minecraft.AxisAlignedBB;
import net.minecraft.EntityPlayer;
import net.minecraft.NBTBase;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.World;
import net.minecraft.WorldSavedData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Persistent legacy equivalent of the per-player WardenSpawnTracker. */
public final class WardenWarningData extends WorldSavedData {
    private static final String DATA_NAME = "ancientcity_warden_warnings";
    private static final int WARNING_COOLDOWN = 200;
    private static final int WARNING_DECAY_INTERVAL = 12000;
    private static final double PLAYER_SEARCH_RADIUS = 16.0D;
    private static final double WARDEN_SEARCH_HALF_SIZE = 24.0D;

    private final Map<UUID, Tracker> trackers = new HashMap<>();

    public WardenWarningData() {
        this(DATA_NAME);
    }

    public WardenWarningData(String name) {
        super(name);
    }

    public static int tryWarn(World world, int x, int y, int z, EntityPlayer triggeringPlayer) {
        AxisAlignedBB wardenArea = AxisAlignedBB.getBoundingBox(
                x + 0.5D - WARDEN_SEARCH_HALF_SIZE,
                y + 0.5D - WARDEN_SEARCH_HALF_SIZE,
                z + 0.5D - WARDEN_SEARCH_HALF_SIZE,
                x + 0.5D + WARDEN_SEARCH_HALF_SIZE,
                y + 0.5D + WARDEN_SEARCH_HALF_SIZE,
                z + 0.5D + WARDEN_SEARCH_HALF_SIZE);
        if (!world.getEntitiesWithinAABB(EntityWarden.class, wardenArea).isEmpty()) {
            return -1;
        }

        List<EntityPlayer> nearbyPlayers = new ArrayList<>();
        double maxDistanceSquared = PLAYER_SEARCH_RADIUS * PLAYER_SEARCH_RADIUS;
        for (Object value : world.playerEntities) {
            EntityPlayer player = (EntityPlayer) value;
            if (player.isEntityAlive() && player.getDistanceSq(x + 0.5D, y + 0.5D, z + 0.5D) < maxDistanceSquared) {
                nearbyPlayers.add(player);
            }
        }
        if (!nearbyPlayers.contains(triggeringPlayer)) {
            nearbyPlayers.add(triggeringPlayer);
        }

        WardenWarningData data = get(world);
        long now = world.getTotalWorldTime();
        Tracker highest = null;
        for (EntityPlayer player : nearbyPlayers) {
            Tracker tracker = data.tracker(player.getUniqueID(), now);
            if (tracker.cooldownUntil > now) {
                return -1;
            }
            if (highest == null || tracker.warningLevel > highest.warningLevel) {
                highest = tracker;
            }
        }

        if (highest == null) {
            return -1;
        }
        highest.warningLevel = Math.min(4, highest.warningLevel + 1);
        highest.lastWarningTick = now;
        highest.cooldownUntil = now + WARNING_COOLDOWN;
        for (EntityPlayer player : nearbyPlayers) {
            data.trackers.put(player.getUniqueID(), highest.copy());
        }
        data.markDirty();
        return highest.warningLevel;
    }

    private Tracker tracker(UUID playerId, long now) {
        Tracker tracker = this.trackers.computeIfAbsent(playerId, ignored -> new Tracker(0, now, 0L));
        long elapsed = Math.max(0L, now - tracker.lastWarningTick);
        int decaySteps = (int) (elapsed / WARNING_DECAY_INTERVAL);
        if (decaySteps > 0) {
            tracker.warningLevel = Math.max(0, tracker.warningLevel - decaySteps);
            tracker.lastWarningTick += (long) decaySteps * WARNING_DECAY_INTERVAL;
            this.markDirty();
        }
        return tracker;
    }

    private static WardenWarningData get(World world) {
        WardenWarningData data = (WardenWarningData) world.mapStorage.loadData(WardenWarningData.class, DATA_NAME);
        if (data == null) {
            data = new WardenWarningData();
            world.mapStorage.setData(DATA_NAME, data);
        }
        return data;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        this.trackers.clear();
        NBTTagList list = nbt.getTagList("Trackers");
        for (int i = 0; i < list.tagCount(); ++i) {
            NBTBase value = list.tagAt(i);
            if (!(value instanceof NBTTagCompound entry)) {
                continue;
            }
            UUID playerId = new UUID(entry.getLong("UUIDMost"), entry.getLong("UUIDLeast"));
            this.trackers.put(playerId, new Tracker(
                    entry.getInteger("WarningLevel"),
                    entry.getLong("LastWarningTick"),
                    entry.getLong("CooldownUntil")));
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        NBTTagList list = new NBTTagList();
        for (Map.Entry<UUID, Tracker> value : this.trackers.entrySet()) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setLong("UUIDMost", value.getKey().getMostSignificantBits());
            entry.setLong("UUIDLeast", value.getKey().getLeastSignificantBits());
            entry.setInteger("WarningLevel", value.getValue().warningLevel);
            entry.setLong("LastWarningTick", value.getValue().lastWarningTick);
            entry.setLong("CooldownUntil", value.getValue().cooldownUntil);
            list.appendTag(entry);
        }
        nbt.setTag("Trackers", list);
    }

    private static final class Tracker {
        private int warningLevel;
        private long lastWarningTick;
        private long cooldownUntil;

        private Tracker(int warningLevel, long lastWarningTick, long cooldownUntil) {
            this.warningLevel = Math.max(0, Math.min(4, warningLevel));
            this.lastWarningTick = lastWarningTick;
            this.cooldownUntil = cooldownUntil;
        }

        private Tracker copy() {
            return new Tracker(this.warningLevel, this.lastWarningTick, this.cooldownUntil);
        }
    }
}
