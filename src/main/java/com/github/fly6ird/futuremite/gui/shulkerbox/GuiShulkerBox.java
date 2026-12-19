package com.github.fly6ird.futuremite.gui.shulkerbox;

import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.EntityPlayer;
import net.minecraft.GuiChest;

public final class GuiShulkerBox extends GuiChest {

    public GuiShulkerBox(EntityPlayer player, TileEntityShulkerBox inventory) {
        super(player, inventory);
        inventorySlots = new ContainerShulkerBox(player, inventory);
    }
}
