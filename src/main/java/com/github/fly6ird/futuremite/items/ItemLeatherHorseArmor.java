package com.github.fly6ird.futuremite.items;

import net.minecraft.ItemHorseArmor;
import net.minecraft.Material;

public final class ItemLeatherHorseArmor extends ItemHorseArmor {

    public ItemLeatherHorseArmor(int id) {
        super(id, Material.leather);
        setUnlocalizedName("leather_horse_armor");
    }

    @Override
    public int getProtection() {
        return 2;
    }
}
