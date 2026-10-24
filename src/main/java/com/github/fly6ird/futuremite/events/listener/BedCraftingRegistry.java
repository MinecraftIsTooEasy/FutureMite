package com.github.fly6ird.futuremite.events.listener;

import com.github.fly6ird.futuremite.blocks.Blocks;
import moddedmite.rustedironcore.api.event.events.CraftingRecipeRegisterEvent;
import net.minecraft.Block;
import net.minecraft.IRecipe;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.ShapedRecipes;
import net.minecraft.Skill;

import java.util.List;
import java.util.function.Consumer;

public final class BedCraftingRegistry implements Consumer<CraftingRecipeRegisterEvent> {
    @Override
    public void accept(CraftingRecipeRegisterEvent event) {
        removeVanillaBedRecipe(event.getVanilla());

        Block[] bedsByWoolMetadata = {
                Blocks.whiteBed,
                Blocks.orangeBed,
                Blocks.magentaBed,
                Blocks.lightBlueBed,
                Blocks.yellowBed,
                Blocks.limeBed,
                Blocks.pinkBed,
                Blocks.grayBed,
                Blocks.lightGrayBed,
                Blocks.cyanBed,
                Blocks.purpleBed,
                Blocks.blueBed,
                Blocks.brownBed,
                Blocks.greenBed,
                Blocks.redBed,
                Blocks.blackBed
        };

        for (int woolMetadata = 0; woolMetadata < bedsByWoolMetadata.length; woolMetadata++) {
            event.registerShapedRecipe(
                    new ItemStack(bedsByWoolMetadata[woolMetadata]),
                    true,
                    "WWW",
                    "PPP",
                    'W', new ItemStack(Block.cloth, 1, woolMetadata),
                    'P', Block.planks
            ).skillSet(skillMask(Skill.CARPENTRY));
        }
    }

    private static int skillMask(Skill skill) {
        // Skill.id is package-private in MITE; Skill.list preserves its bit index.
        for (int index = 0; index < Skill.list.length; index++) {
            if (Skill.list[index] == skill) {
                return 1 << index;
            }
        }
        return 0;
    }

    private static void removeVanillaBedRecipe(List<IRecipe> recipes) {
        recipes.removeIf(BedCraftingRegistry::isVanillaBedRecipe);
    }

    private static boolean isVanillaBedRecipe(IRecipe recipe) {
        if (!(recipe instanceof ShapedRecipes)) {
            return false;
        }

        ItemStack output = recipe.getRecipeOutput();
        if (output == null || output.itemID != Item.bed.itemID) {
            return false;
        }

        ItemStack[] components = recipe.getComponents();
        if (components.length != 6) {
            return false;
        }

        for (int index = 0; index < 3; index++) {
            if (isInvalidWildcardComponent(components[index], Block.cloth.blockID)) {
                return false;
            }
            if (isInvalidWildcardComponent(components[index + 3], Block.planks.blockID)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isInvalidWildcardComponent(ItemStack component, int itemId) {
        return component == null
                || component.itemID != itemId
                || component.getItemSubtype() != Short.MAX_VALUE;
    }
}
