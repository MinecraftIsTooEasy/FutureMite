package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import net.minecraft.CreativeTabs;
import net.minecraft.Item;
import net.minecraft.Material;

public final class ItemShulkerShell extends Item {

    public ItemShulkerShell(int id) {
        super(id, Material.frags, "minecraft:shulker_shell");
        this.setUnlocalizedName("shulker_shell");
        this.setCraftingDifficultyAsComponent(200.0F);
        this.setCreativeTab(FutureMITECreativeTabs.tabItem);
    }
}
