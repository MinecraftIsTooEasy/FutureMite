package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.items.Items;
import net.minecraft.Block;
import net.minecraft.BlockBreakInfo;
import net.minecraft.BlockGrowingPlant;
import net.minecraft.EntityItem;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumFace;
import net.minecraft.Icon;
import net.minecraft.IconRegister;
import net.minecraft.ItemStack;
import net.minecraft.World;

import java.util.Random;

public final class BlockGlowBerryVine extends BlockGrowingPlant {

    private static final int MAX_VINE_LENGTH = 25;

    private final boolean hasBerries;
    private Icon vineIcon;
    private Icon berriesIcon;

    public BlockGlowBerryVine(int id) {
        this(id, false);
    }

    public BlockGlowBerryVine(int id, boolean hasBerries) {
        super(id);
        this.hasBerries = hasBerries;
        setUnlocalizedName("cave_vines");
        setCreativeTab(null);
        setTickRandomly(true);
        setStepSound(Blocks.stepSoundCaveVines);
        setHardness(0.0F);
        if (hasBerries) {
            setLightValue(14.0F / 15.0F);
        }
        setBlockBounds(0.25F, 0.0F, 0.25F, 0.75F, 1.0F, 0.75F, false);
    }

    @Override
    public float getLowestOptimalTemperature() {
        return 0.0F;
    }

    @Override
    public float getHighestOptimalTemperature() {
        return 2.0F;
    }

    @Override
    public float getHumidityGrowthRateModifier(boolean highHumidity) {
        return 1.0F;
    }

    @Override
    public float getGrowthRate(World world, int x, int y, int z) {
        return 0.1F;
    }

    @Override
    public boolean isLegalOn(int metadata, Block blockBelow, int blockBelowMetadata) {
        return false;
    }

    @Override
    public boolean isLegalAt(World world, int x, int y, int z, int metadata) {
        Block above = world.getBlock(x, y + 1, z);
        return isVine(above) || above != null && Block.isNormalCube(above);
    }

    @Override
    public boolean canOccurAt(World world, int x, int y, int z, int metadata) {
        return super.canOccurAt(world, x, y, z, metadata);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata == 0;
    }

    @Override
    public void registerIcons(IconRegister iconRegister) {
        String suffix = hasBerries ? "_lit" : "";
        vineIcon = iconRegister.registerIcon("futuremite:cave_vines_plant" + suffix);
        berriesIcon = iconRegister.registerIcon("futuremite:cave_vines" + suffix);
    }

    @Override
    public Icon getIcon(int side, int metadata) {
        return hasBerries ? berriesIcon : vineIcon;
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (world.isRemote) {
            return false;
        }

        int length = getVineLength(world, x, y, z);
        boolean changed = false;
        if (!hasBerries && random.nextFloat() < 0.11F) {
            changed = world.setBlock(x, y, z, Blocks.glowBerryVineLit.blockID, 0, 2);
        }
        if (length < MAX_VINE_LENGTH && world.isAirBlock(x, y - 1, z)
                && canOccurAt(world, x, y - 1, z, 0) && random.nextInt(4) == 0) {
            changed |= world.setBlock(x, y - 1, z, Blocks.glowBerryVine.blockID, 0, 2);
        }

        return changed;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player,
                                    EnumFace face, float offsetX, float offsetY, float offsetZ) {
        if (hasBerries) {
            if (!world.isRemote) {
                world.spawnEntityInWorld(new EntityItem(world,
                        x + 0.5D, y + 0.5D, z + 0.5D, new ItemStack(Items.glowBerries)));
                world.setBlock(x, y, z, Blocks.glowBerryVine.blockID, 0, 2);
            }
            world.playSound(x, y, z, "futuremite:item.sweet_berries.pick_from_bush", 0.8F,
                    0.8F + world.rand.nextFloat() * 0.4F, false);
            return true;
        }
        return false;
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        if (hasBerries && (info.wasHarvestedByPlayer() || info.wasSelfDropped())) {
            return dropBlockAsEntityItem(info, Items.glowBerries);
        }
        return 0;
    }

    private static int getVineLength(World world, int x, int y, int z) {
        int length = 0;
        while (y >= 0 && isVine(world.getBlock(x, y, z))) {
            length++;
            y--;
        }
        return length;
    }

    public boolean growFromBee(World world, int x, int y, int z) {
        return !this.hasBerries && world.setBlock(x, y, z, Blocks.glowBerryVineLit.blockID, 0, 2);
    }

    private static boolean isVine(Block block) {
        return block == Blocks.glowBerryVine || block == Blocks.glowBerryVineLit;
    }
}
