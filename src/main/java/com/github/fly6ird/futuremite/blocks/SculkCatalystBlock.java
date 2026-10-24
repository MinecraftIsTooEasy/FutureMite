package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.tileentities.TileEntitySculkCatalyst;
import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import moddedmite.rustedironcore.api.entity.DeathExperience;
import net.minecraft.BlockConstants;
import net.minecraft.BlockContainer;
import net.minecraft.DamageSource;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.MathHelper;
import net.minecraft.Material;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.Random;

/** Sculk catalyst bloom and death-experience conversion. */
public final class SculkCatalystBlock extends BlockContainer {
    private static final int LISTENER_RADIUS = 8;
    private static final int BLOOM_BIT = 1;
    private static final int BLOOM_TICKS = 8;

    public SculkCatalystBlock(int id, String name) {
        super(id, Material.stone, new BlockConstants());
        this.setUnlocalizedName(name);
        this.setTextureName("sculk_catalyst_side");
        this.setHardness(3.0F);
        this.setResistance(6.0F);
        this.setStepSound(soundStoneFootstep);
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntitySculkCatalyst();
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata == 0 || metadata == BLOOM_BIT;
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (super.updateTick(world, x, y, z, random)) {
            return true;
        }
        int metadata = world.getBlockMetadata(x, y, z);
        if ((metadata & BLOOM_BIT) == 0) {
            return false;
        }
        world.setBlockMetadataWithNotify(x, y, z, metadata & ~BLOOM_BIT, 2);
        world.markBlockForRenderUpdate(x, y, z);
        return true;
    }

    public static void handleEntityDeath(EntityLivingBase entity, DamageSource damageSource) {
        World world = entity.worldObj;
        if (world == null || world.isRemote || entity instanceof EntityPlayer || entity.isChild()
                || !(damageSource.getResponsibleEntity() instanceof EntityPlayer)
                || !world.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
            return;
        }
        int charge = entity.getExperienceValue();
        if (charge <= 0) {
            return;
        }

        int deathX = MathHelper.floor_double(entity.posX);
        int deathY = MathHelper.floor_double(entity.posY + 0.5D);
        int deathZ = MathHelper.floor_double(entity.posZ);
        TileEntitySculkCatalyst catalyst = findNearestCatalyst(world, deathX, deathY, deathZ);
        if (catalyst == null) {
            return;
        }

        DeathExperience.consume(entity);
        catalyst.addCharge(deathX, deathY, deathZ, charge);
        bloom(world, catalyst.xCoord, catalyst.yCoord, catalyst.zCoord);
    }

    private static TileEntitySculkCatalyst findNearestCatalyst(World world, int x, int y, int z) {
        TileEntitySculkCatalyst nearest = null;
        int nearestDistanceSquared = LISTENER_RADIUS * LISTENER_RADIUS + 1;
        for (int offsetX = -LISTENER_RADIUS; offsetX <= LISTENER_RADIUS; ++offsetX) {
            for (int offsetY = -LISTENER_RADIUS; offsetY <= LISTENER_RADIUS; ++offsetY) {
                for (int offsetZ = -LISTENER_RADIUS; offsetZ <= LISTENER_RADIUS; ++offsetZ) {
                    int distanceSquared = offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ;
                    if (distanceSquared >= nearestDistanceSquared) {
                        continue;
                    }
                    TileEntity tileEntity = world.getBlockTileEntity(x + offsetX, y + offsetY, z + offsetZ);
                    if (tileEntity instanceof TileEntitySculkCatalyst catalyst) {
                        nearest = catalyst;
                        nearestDistanceSquared = distanceSquared;
                    }
                }
            }
        }
        return nearest;
    }

    private static void bloom(World world, int x, int y, int z) {
        int metadata = world.getBlockMetadata(x, y, z);
        world.setBlockMetadataWithNotify(x, y, z, metadata | BLOOM_BIT, 2);
        world.scheduleBlockUpdate(x, y, z, world.getBlockId(x, y, z), BLOOM_TICKS);
        world.markBlockForRenderUpdate(x, y, z);
        world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D,
                AncientCitySounds.SCULK_CATALYST_BLOOM.toString(),
                2.0F, 0.6F + world.rand.nextFloat() * 0.4F);
    }
}
