package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.sound.BambooSounds;
import moddedmite.rustedironcore.api.event.Handlers;
import net.minecraft.Block;
import net.minecraft.BlockBreakInfo;
import net.minecraft.World;

import java.util.Random;

/** Internal bamboo base state; modern Minecraft exposes only the bamboo item. */
public final class BlockBambooSapling extends BlockModSapling {

    public BlockBambooSapling(int blockId, TreeHelper treeHelper) {
        super(blockId, treeHelper);
        this.setStepSound(BambooSounds.BAMBOO_SAPLING);
        this.setBlockBoundsForAllThreads(4.0D / 16.0D, 0.0D, 4.0D / 16.0D,
                12.0D / 16.0D, 12.0D / 16.0D, 12.0D / 16.0D);
        this.setTextureName("futuremite:sapling/bamboo_sapling");
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (convertToStalkWhenGrown(world, x, y, z)) {
            return true;
        }
        if (world.isRemote || world.getBlockLightValue(x, y + 1, z) < 9
                || !world.isAirBlock(x, y + 1, z) || random.nextInt(3) != 0) {
            return false;
        }
        world.setBlock(x, y + 1, z, Blocks.bamboo.Bamboo.blockID);
        world.setBlockMetadataWithNotify(x, y + 1, z,
                BlockBamboo.pack(BlockBamboo.AGE_THIN, BlockBamboo.LEAVES_SMALL,
                        BlockBamboo.STAGE_GROWING), 3);
        return true;
    }

    @Override
    public boolean onNeighborBlockChange(World world, int x, int y, int z, int neighborBlockId) {
        if (convertToStalkWhenGrown(world, x, y, z)) {
            return true;
        }
        return super.onNeighborBlockChange(world, x, y, z, neighborBlockId);
    }

    /**
     * Modern bamboo keeps a sapling only as a transient base state. As soon as
     * a stalk exists above it, the base becomes an ordinary stalk as well.
     */
    private boolean convertToStalkWhenGrown(World world, int x, int y, int z) {
        if (world.isRemote || world.getBlock(x, y + 1, z) != Blocks.bamboo.Bamboo) {
            return false;
        }
        world.setBlock(x, y, z, Blocks.bamboo.Bamboo.blockID,
                BlockBamboo.pack(BlockBamboo.AGE_THIN, BlockBamboo.LEAVES_NONE,
                        BlockBamboo.STAGE_GROWING), 2);
        return true;
    }

    @Override
    public boolean isLegalOn(int metadata, Block blockBelow, int blockBelowMetadata) {
        return blockBelow == grass || blockBelow == dirt || blockBelow == sand || blockBelow == gravel
                || !Handlers.Plant.isFarmland(blockBelow, blockBelowMetadata)
                && Handlers.Plant.supportsPlainsPlants(blockBelow, blockBelowMetadata);
    }

    @Override
    public boolean canBeCarried() {
        return false;
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        return dropBlockAsEntityItem(info, Items.bamboo);
    }

    @Override
    public int idPicked(World world, int x, int y, int z) {
        return Items.bamboo.itemID;
    }
}
