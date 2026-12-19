package com.github.fly6ird.futuremite.items;

import net.minecraft.EntityPlayer;
import net.minecraft.ItemMeat;
import net.minecraft.ItemStack;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;

public final class ItemPufferfish extends ItemMeat {
    public ItemPufferfish(int id) {
        super(id, 1, 1, true, false, "futuremite:pufferfish");
        this.setUnlocalizedName("pufferfish");
        this.setCreativeTab(FutureMITECreativeTabs.tabItem);
    }

    @Override
    protected void onEaten(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            player.addPotionEffect(new PotionEffect(Potion.hunger.id, 15 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.confusion.id, 15 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.poison.id, 60 * 20, 0));
        }
    }
}
