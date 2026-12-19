package com.github.fly6ird.futuremite.network.packets;

public enum EnumInventoryType {

    GrindStone(0, true),
    SmithingTable(1, true),
    ShulkerBox(2, true);

    public final int id;
    public final boolean hasCoords;

    EnumInventoryType(int id, boolean hasCoords) {
        this.id = id;
        this.hasCoords = hasCoords;
    }

    public static EnumInventoryType getFromID(int id) {
        return values()[id];
    }
}
