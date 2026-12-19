package com.github.fly6ird.futuremite.gui.shulkerbox;

import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.ItemStack;
import net.minecraft.Slot;

final class SlotShulkerBox extends Slot {

    SlotShulkerBox(TileEntityShulkerBox inventory, int slot, int x, int y) {
        super(inventory, slot, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return super.isItemValid(stack) && (stack == null || inventory.isItemValidForSlot(0, stack));
    }
}
