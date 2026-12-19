package com.github.fly6ird.futuremite.items;

import net.minecraft.EntityItem;
import net.minecraft.EnumChatFormatting;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.StatCollector;

import java.util.List;

public final class ShulkerBoxContents {

    public static ItemStack[] read(ItemStack box) {
        ItemStack[] contents = new ItemStack[27];
        if (!box.hasTagCompound() || !box.getTagCompound().hasKey("BlockEntityTag")) {
            return contents;
        }
        NBTTagList items = box.getTagCompound().getCompoundTag("BlockEntityTag").getTagList("Items");
        for (int index = 0; index < items.tagCount(); index++) {
            NBTTagCompound tag = (NBTTagCompound) items.tagAt(index);
            int slot = tag.getByte("Slot") & 255;
            if (slot < contents.length) {
                contents[slot] = ItemStack.loadItemStackFromNBT(tag);
            }
        }
        return contents;
    }

    public static void addTooltip(ItemStack box, List<String> tooltip) {
        int occupied = 0;
        for (ItemStack stored : read(box)) {
            if (stored != null) {
                if (++occupied <= 5) {
                    tooltip.add(stored.getDisplayName() + " x" + stored.stackSize);
                }
            }
        }
        if (occupied > 5) {
            tooltip.add(EnumChatFormatting.ITALIC
                    + StatCollector.translateToLocalFormatted("container.shulkerBox.more", occupied - 5));
        }
    }

    public static void dropContents(EntityItem destroyed) {
        for (ItemStack stored : read(destroyed.getEntityItem())) {
            if (stored != null) {
                EntityItem dropped = new EntityItem(destroyed.worldObj,
                        destroyed.posX, destroyed.posY, destroyed.posZ, stored);
                dropped.delayBeforeCanPickup = 10;
                destroyed.worldObj.spawnEntityInWorld(dropped);
            }
        }
    }
}
