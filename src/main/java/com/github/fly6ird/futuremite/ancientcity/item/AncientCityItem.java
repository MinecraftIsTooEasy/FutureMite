package com.github.fly6ird.futuremite.ancientcity.item;

import net.minecraft.CreativeTabs;
import net.minecraft.Item;

/** Base for Ancient City material items that have no special use behavior. */
public class AncientCityItem extends Item {

    public AncientCityItem(int id) {
        super(id, "");
        this.setMaxStackSize(64);
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }
}
