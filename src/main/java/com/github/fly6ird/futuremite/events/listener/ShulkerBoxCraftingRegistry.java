package com.github.fly6ird.futuremite.events.listener;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.items.Items;
import moddedmite.rustedironcore.api.event.events.CraftingRecipeRegisterEvent;
import net.minecraft.Block;
import net.minecraft.Item;
import net.minecraft.ItemStack;

import java.util.function.Consumer;

public final class ShulkerBoxCraftingRegistry implements Consumer<CraftingRecipeRegisterEvent> {

    @Override
    public void accept(CraftingRecipeRegisterEvent event) {
        event.registerShapedRecipe(new ItemStack(Blocks.shulkerBox), true,
                "S", "C", "S", 'S', Items.shulkerShell, 'C', Block.chest);
        Block[] colors = {Blocks.blackShulkerBox, Blocks.redShulkerBox, Blocks.greenShulkerBox,
                Blocks.brownShulkerBox, Blocks.blueShulkerBox, Blocks.purpleShulkerBox,
                Blocks.cyanShulkerBox, Blocks.lightGrayShulkerBox, Blocks.grayShulkerBox,
                Blocks.pinkShulkerBox, Blocks.limeShulkerBox, Blocks.yellowShulkerBox,
                Blocks.lightBlueShulkerBox, Blocks.magentaShulkerBox, Blocks.orangeShulkerBox,
                Blocks.whiteShulkerBox};
        for (int dye = 0; dye < colors.length; dye++) {
            event.registerShapelessRecipe(new ItemStack(colors[dye]), true,
                    Blocks.shulkerBox, new ItemStack(Item.dyePowder, 1, dye)).extendsNBT();
            for (Block source : colors) {
                event.registerShapelessRecipe(new ItemStack(colors[dye]), true,
                        source, new ItemStack(Item.dyePowder, 1, dye)).extendsNBT();
            }
        }
    }
}
