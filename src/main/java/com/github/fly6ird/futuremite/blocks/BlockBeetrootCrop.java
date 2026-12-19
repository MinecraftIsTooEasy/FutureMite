package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.sound.CropSounds;
import moddedmite.rustedironcore.api.block.BlockDrops;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.plant.SoilDefinition;
import net.minecraft.Block;
import net.minecraft.BlockBreakInfo;
import net.minecraft.BlockCrops;
import net.minecraft.BlockFarmland;
import net.minecraft.IBlockAccess;
import net.minecraft.Icon;
import net.minecraft.IconRegister;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.World;

import java.util.Random;

public final class BlockBeetrootCrop extends BlockCrops {

    private static final int MAX_AGE = 3;

    public BlockBeetrootCrop(int id) {
        super(id, 4);
        setUnlocalizedName("beetroots");
        setTickRandomly(true);
        setHardness(0.0F);
        setStepSound(CropSounds.CROP);
        setBlockBoundsForAllThreads(0.0D, 0.0D, 0.0D, 1.0D, 2.0D / 16.0D, 1.0D);
    }

    @Override
    protected int getSeedItem() {
        return Items.beetrootSeeds.itemID;
    }

    @Override
    protected int getCropItem() {
        return Items.beetroot.itemID;
    }

    @Override
    public int getMaxGrowth() {
        return MAX_AGE;
    }

    @Override
    public int getGrowth(int metadata) {
        // Keep the old save representation: 0/1, 2/3, 4/5 and 6/7 map to vanilla ages 0-3.
        // New growth writes only 0, 2, 4 and 7, so there are four actual stages, not eight.
        return Math.min(metadata & getGrowthBits(), 6) / 2;
    }

    @Override
    public int incrementGrowth(int metadata) {
        return withGrowth(metadata, Math.min(MAX_AGE, getGrowth(metadata) + 1));
    }

    @Override
    public int getGrowthStage(int metadata) {
        return getGrowth(metadata);
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (world.isRemote) return false;
        if (checkIfNotLegal(world, x, y, z)) return true;
        if (!world.checkChunksExist(x - 1, y - 1, z - 1, x + 1, y + 1, z + 1)
                || random.nextInt(3) == 0 || world.getBlockLightValue(x, y + 1, z) < 9) return false;

        int metadata = world.getBlockMetadata(x, y, z);
        if (isMature(metadata)) return false;
        // BeetrootBlock.randomTick: 2/3 of ticks attempt CropBlock's natural growth.
        // Retain MITE's climate, row, moisture, fertilizer and registered seasonal modifiers.
        float growthRate = getGrowthRate(world, x, y, z);
        if (growthRate <= 0.0F || random.nextInt((int) (25.0F / growthRate) + 1) != 0) return false;
        boolean changed = world.setBlockMetadataWithNotify(x, y, z, incrementGrowth(metadata), 2);
        if (changed && random.nextInt(256) == 0) consumeFertilizer(world, x, y - 1, z);
        return changed;
    }

    public boolean growFromBonemeal(World world, int x, int y, int z, Random random) {
        int metadata = world.getBlockMetadata(x, y, z);
        if (isMature(metadata)) return false;
        // Vanilla BeetrootBlock#getBonemealAgeIncrease: integer division allows a zero increment.
        int growth = Math.min(MAX_AGE, getGrowth(metadata) + (2 + random.nextInt(4)) / 3);
        world.setBlockMetadataWithNotify(x, y, z, withGrowth(metadata, growth), 2);
        return true;
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess world, int x, int y, int z) {
        double height = (getGrowth(world.getBlockMetadata(x, y, z)) + 1) * 2.0D / 16.0D;
        setBlockBoundsForCurrentThread(0.0D, 0.0D, 0.0D, 1.0D, height, 1.0D);
    }

    @Override
    public int idPicked(World world, int x, int y, int z) {
        return Items.beetrootSeeds.itemID;
    }

    @Override
    public float chanceOfBlightPerRandomTick() {
        return 0.0F;
    }

    @Override
    public boolean isBlighted(int metadata) {
        // Vanilla beetroot has no diseased state. Legacy infection bits must not select absent icons.
        return false;
    }

    @Override
    public int setBlighted(int metadata, boolean blighted) {
        return metadata & ~getBlightBit();
    }

    @Override
    public void registerIcons(IconRegister iconRegister) {
        iconArray = new Icon[4];
        for (int stage = 0; stage < iconArray.length; stage++) {
            iconArray[stage] = iconRegister.registerIcon("futuremite:beetroots_stage" + stage);
        }
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        if (info.wasEaten() || info.wasCrushed() || info.wasReplaced()) return 0;
        if (!isMature(info.getMetadata())) return dropItems(info, Items.beetrootSeeds, 1);

        int seeds = 1;
        int rounds = 3 + Math.max(0, info.getHarvesterFortune());
        for (int round = 0; round < rounds; round++) {
            if (info.world.rand.nextFloat() < 4.0F / 7.0F) seeds++;
        }
        return dropItems(info, Items.beetroot, 1) + dropItems(info, Items.beetrootSeeds, seeds);
    }

    private int withGrowth(int metadata, int growth) {
        int encoded = growth == MAX_AGE ? 7 : growth * 2;
        return metadata & ~(getGrowthBits() | getBlightBit()) | encoded;
    }

    private static void consumeFertilizer(World world, int x, int y, int z) {
        Block block = world.getBlock(x, y, z);
        int metadata = world.getBlockMetadata(x, y, z);
        SoilDefinition soil = Handlers.Plant.getSoil(block);
        boolean fertilized = soil != null ? soil.isFarmland(metadata) && soil.isFertilized(metadata)
                : block == Block.tilledField && BlockFarmland.isFertilized(metadata);
        if (fertilized) BlockFarmland.setFertilized(world, x, y, z, false);
    }

    private static int dropItems(BlockBreakInfo info, Item item, int count) {
        if (info.wasExploded()) {
            // Vanilla crop loot applies explosion decay per item, not MITE's unconditional plant loss.
            float chance = 1.0F / info.explosion.explosion_size_vs_blocks;
            int survived = 0;
            for (int index = 0; index < count; index++) {
                if (info.world.rand.nextFloat() <= chance) survived++;
            }
            count = survived;
        }
        return count > 0 ? BlockDrops.dropStack(info, new ItemStack(item, count)) : 0;
    }
}
