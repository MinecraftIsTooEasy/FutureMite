package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import moddedmite.rustedironcore.api.block.DynamicLightBlock;
import net.minecraft.Block;
import net.minecraft.BlockBreakInfo;
import net.minecraft.BlockConstants;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumFace;
import net.minecraft.EnumParticle;
import net.minecraft.IBlockAccess;
import net.minecraft.Item;
import net.minecraft.ItemDamageResult;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.World;

import java.util.Random;

/** Modern candle state and interaction behavior backed by legacy metadata. */
public final class CandleBlock extends Block implements DynamicLightBlock {
    private static final double[][][] PARTICLE_OFFSETS = {
            {{0.5D, 0.5D, 0.5D}},
            {{0.375D, 0.44D, 0.5D}, {0.625D, 0.5D, 0.44D}},
            {{0.5D, 0.313D, 0.625D}, {0.375D, 0.44D, 0.5D}, {0.56D, 0.5D, 0.44D}},
            {{0.44D, 0.313D, 0.56D}, {0.625D, 0.44D, 0.56D},
                    {0.375D, 0.44D, 0.375D}, {0.56D, 0.5D, 0.375D}}
    };

    public CandleBlock(int id, String name) {
        super(id, Material.circuits, new BlockConstants().setNeverHidesAdjacentFaces().setNotAlwaysLegal());
        this.setUnlocalizedName(name);
        this.setTextureName(name);
        this.setHardness(0.1F);
        this.setResistance(0.1F);
        this.setStepSound(soundWoodFootstep);
        this.setMaxStackSize(64);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 8;
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        switch ((access.getBlockMetadata(x, y, z) & 3) + 1) {
            case 2 -> this.setBlockBoundsForCurrentThread(
                    0.3125D, 0.0D, 0.375D, 0.6875D, 0.375D, 0.5625D);
            case 3 -> this.setBlockBoundsForCurrentThread(
                    0.3125D, 0.0D, 0.375D, 0.625D, 0.375D, 0.6875D);
            case 4 -> this.setBlockBoundsForCurrentThread(
                    0.3125D, 0.0D, 0.3125D, 0.6875D, 0.375D, 0.625D);
            default -> this.setBlockBoundsForCurrentThread(
                    0.4375D, 0.0D, 0.4375D, 0.5625D, 0.375D, 0.5625D);
        }
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player,
                                    EnumFace face, float hitX, float hitY, float hitZ) {
        int metadata = world.getBlockMetadata(x, y, z);
        ItemStack heldStack = player.getHeldItemStack();
        if (heldStack == null) {
            if ((metadata & 4) == 0) {
                return false;
            }
            if (world.isRemote) {
                spawnExtinguishParticles(world, x, y, z, metadata);
            } else {
                setLit(world, x, y, z, metadata, false);
                world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                        AncientCitySounds.CANDLE_EXTINGUISH.toString(), 1.0F, 1.0F);
            }
            return true;
        }

        if (heldStack.itemID == this.blockID && (metadata & 3) < 3) {
            if (!world.isRemote) {
                world.setBlockMetadataWithNotify(x, y, z, metadata + 1, 3);
                if (!player.inCreativeMode()) {
                    player.convertOneOfHeldItem(null);
                }
                world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                        AncientCitySounds.CANDLE_PLACE.toString(), 1.0F, 1.0F);
            }
            return true;
        }

        if (heldStack.getItem() == Item.flintAndSteel && (metadata & 4) == 0) {
            if (!world.isRemote) {
                setLit(world, x, y, z, metadata, true);
                world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                        "fire.ignite", 1.0F, world.rand.nextFloat() * 0.4F + 0.8F);
                if (!player.inCreativeMode()) {
                    ItemDamageResult result = heldStack.tryDamageItem(world, 1, true);
                    if (result != null && result.itemWasDestroyed()) {
                        player.setHeldItemStack(null);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void randomDisplayTick(World world, int x, int y, int z, Random random) {
        int metadata = world.getBlockMetadata(x, y, z);
        if ((metadata & 4) == 0) {
            return;
        }
        for (double[] offset : offsets(metadata)) {
            double particleX = x + offset[0];
            double particleY = y + offset[1];
            double particleZ = z + offset[2];
            float chance = random.nextFloat();
            if (chance < 0.3F) {
                world.spawnParticle(EnumParticle.smoke, particleX, particleY, particleZ,
                        0.0D, 0.0D, 0.0D);
                if (chance < 0.17F) {
                    world.playSoundEffect(particleX + 0.5D, particleY + 0.5D, particleZ + 0.5D,
                            AncientCitySounds.CANDLE_AMBIENT.toString(),
                            1.0F + random.nextFloat(), random.nextFloat() * 0.7F + 0.3F);
                }
            }
            world.spawnParticle(EnumParticle.flame, particleX, particleY, particleZ,
                    0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public int getLightEmission(IBlockAccess access, int x, int y, int z) {
        int metadata = access.getBlockMetadata(x, y, z);
        return (metadata & 4) == 0 ? 0 : ((metadata & 3) + 1) * 3;
    }

    @Override
    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        int candles = (info.getMetadata() & 3) + 1;
        return this.dropBlockAsEntityItem(info, this.blockID, 0, candles, 1.0F);
    }

    @Override
    public boolean isStandardFormCube(boolean[] isStandardFormCube, int metadata) {
        return false;
    }

    @Override
    public boolean isSolid(boolean[] isSolid, int metadata) {
        return false;
    }

    private static double[][] offsets(int metadata) {
        return PARTICLE_OFFSETS[metadata & 3];
    }

    private static void setLit(World world, int x, int y, int z, int metadata, boolean lit) {
        int updatedMetadata = lit ? metadata | 4 : metadata & ~4;
        world.setBlockMetadataWithNotify(x, y, z, updatedMetadata, 3);
    }

    private static void spawnExtinguishParticles(World world, int x, int y, int z, int metadata) {
        for (double[] offset : offsets(metadata)) {
            world.spawnParticle(EnumParticle.smoke,
                    x + offset[0], y + offset[1], z + offset[2], 0.0D, 0.1D, 0.0D);
        }
    }
}
