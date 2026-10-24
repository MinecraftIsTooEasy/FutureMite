package com.github.fly6ird.futuremite.creativetab;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.items.Items;

import huix.glacier.api.extension.creativetab.GlacierCreativeTabs;
import net.minecraft.CreativeTabs;

public final class FutureMITECreativeTabs {

    public static final CreativeTabs tabItem = new ItemTab();
    public static final CreativeTabs tabBuildingBlocks = new BuildingBlocksTab();
    public static final CreativeTabs tabNaturalBlocks = new NaturalBlocksTab();
    public static final CreativeTabs tabFunctionalBlocks = new FunctionalBlocksTab();
    public static final CreativeTabs tabRedstoneBlocks = new RedstoneBlocksTab();

    // Compatibility alias for existing registrations.
    public static final CreativeTabs tabBlock = tabBuildingBlocks;

    private static final class ItemTab extends GlacierCreativeTabs {
        private ItemTab() {
            super("FutureMITE_Item");
        }

        @Override
        public int getTabIconItemIndex() {
            return Items.prismarineCrystals.itemID;
        }
    }

    private static final class BuildingBlocksTab extends GlacierCreativeTabs {
        private BuildingBlocksTab() {
            super("FutureMITE_Building_Blocks");
        }

        @Override
        public int getTabIconItemIndex() {
            return Blocks.netheriteBlock.blockID;
        }
    }

    private static final class NaturalBlocksTab extends GlacierCreativeTabs {
        private NaturalBlocksTab() {
            super("FutureMITE_Natural_Blocks");
        }

        @Override
        public int getTabIconItemIndex() {
            return Blocks.sweetBerryBush.blockID;
        }
    }

    private static final class FunctionalBlocksTab extends GlacierCreativeTabs {
        private FunctionalBlocksTab() {
            super("FutureMITE_Functional_Blocks");
        }

        @Override
        public int getTabIconItemIndex() {
            return Blocks.smithingTable.blockID;
        }
    }

    private static final class RedstoneBlocksTab extends GlacierCreativeTabs {
        private RedstoneBlocksTab() {
            super("FutureMITE_Redstone_Blocks");
        }

        @Override
        public int getTabIconItemIndex() {
            return Blocks.soulTorch.blockID;
        }
    }
}
