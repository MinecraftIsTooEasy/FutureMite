package com.github.fly6ird.futuremite.gui.shulkerbox;

import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.ContainerChest;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.minecraft.Slot;

public final class ContainerShulkerBox extends ContainerChest {

    public ContainerShulkerBox(EntityPlayer player, TileEntityShulkerBox inventory) {
        super(player, inventory);
        for (int slot = 0; slot < 27; slot++) {
            Slot replacement = new SlotShulkerBox(inventory, slot, 8 + slot % 9 * 18, 18 + slot / 9 * 18);
            replacement.slotNumber = slot;
            replacement.setContainer(this);
            inventorySlots.set(slot, replacement);
        }
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int slot) {
        Slot source = getSlot(slot);
        if (slot >= 27 && source.getHasStack()
                && !getLowerChestInventory().isItemValidForSlot(0, source.getStack())) {
            return null;
        }
        return super.transferStackInSlot(player, slot);
    }
}
