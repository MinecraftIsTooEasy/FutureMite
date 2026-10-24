package com.github.fly6ird.futuremite.tileentities;

import com.github.fly6ird.futuremite.ancientcity.world.AncientCitySculkPatch;
import net.minecraft.NBTBase;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.TileEntity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Persistent level-spreader cursors owned by a sculk catalyst. */
public final class TileEntitySculkCatalyst extends TileEntity {
    private static final int MAX_CURSORS = 32;
    private static final int MAX_CHARGE_PER_CURSOR = 1000;

    private final List<AncientCitySculkPatch.SpreadCursor> cursors = new ArrayList<>();

    public void addCharge(int x, int y, int z, int charge) {
        while (charge > 0 && this.cursors.size() < MAX_CURSORS) {
            int cursorCharge = Math.min(charge, MAX_CHARGE_PER_CURSOR);
            this.cursors.add(AncientCitySculkPatch.createLevelCursor(x, y, z, cursorCharge));
            charge -= cursorCharge;
        }
        this.onInventoryChanged();
    }

    @Override
    public void updateEntity() {
        if (this.worldObj == null || this.worldObj.isRemote || this.cursors.isEmpty()) {
            return;
        }
        Iterator<AncientCitySculkPatch.SpreadCursor> iterator = this.cursors.iterator();
        while (iterator.hasNext()) {
            if (!AncientCitySculkPatch.tickCursor(this.worldObj, this.worldObj.rand, iterator.next())) {
                iterator.remove();
            }
        }
        this.onInventoryChanged();
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.cursors.clear();
        NBTTagList list = nbt.getTagList("Cursors");
        int count = Math.min(MAX_CURSORS, list.tagCount());
        for (int i = 0; i < count; ++i) {
            NBTBase value = list.tagAt(i);
            if (!(value instanceof NBTTagCompound entry)) {
                continue;
            }
            this.cursors.add(new AncientCitySculkPatch.SpreadCursor(
                    entry.getInteger("X"), entry.getInteger("Y"), entry.getInteger("Z"),
                    entry.getInteger("OriginX"), entry.getInteger("OriginZ"),
                    entry.getInteger("Charge"), entry.getBoolean("WorldGeneration")));
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        NBTTagList list = new NBTTagList();
        for (AncientCitySculkPatch.SpreadCursor cursor : this.cursors) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setInteger("X", cursor.x());
            entry.setInteger("Y", cursor.y());
            entry.setInteger("Z", cursor.z());
            entry.setInteger("OriginX", cursor.originX());
            entry.setInteger("OriginZ", cursor.originZ());
            entry.setInteger("Charge", cursor.charge());
            entry.setBoolean("WorldGeneration", cursor.worldGeneration());
            list.appendTag(entry);
        }
        nbt.setTag("Cursors", list);
    }
}
