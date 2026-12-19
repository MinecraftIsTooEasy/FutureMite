package com.github.fly6ird.futuremite.items;

import net.minecraft.EntityPlayer;
import net.minecraft.Item;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.Potion;
import net.minecraft.World;

public final class ItemHoneyBottle extends ItemFood {

    public ItemHoneyBottle(int id) {
        super(id, Material.fruit, 3, 2, false, false, true, "futuremite:food/honey_bottle");
        setMaxStackSize(16);
        setAlwaysEdible();
        setPlantProduct();
        setContainerItem(Item.glassBottle);
    }

    @Override
    public Item getItemProducedOnItemUseFinish() {
        return Item.glassBottle;
    }

    @Override
    public void onItemUseFinish(ItemStack itemStack, World world, EntityPlayer player) {
        if (player.onServer()) {
            player.removePotionEffect(Potion.poison.id);
            world.playSoundAtEntity(player, "futuremite:item.bottle.drink_honey", 0.5F,
                    world.rand.nextFloat() * 0.1F + 0.9F);
        }
        super.onItemUseFinish(itemStack, world, player);
    }
}
