package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.FutureMITEStart;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.IBlockAccess;
import net.minecraft.Material;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;

public final class BlockHoney extends BlockSingleTexture {
    private static final double SLIDE_MIN_FALL_SPEED = 0.08D;
    private static final double SLIDE_START_SPEED = 0.13D;
    private static final double SLIDE_SPEED = 0.05D;
    private static final double COLLISION_EDGE = 0.4375D;

    public BlockHoney(int id) {
        super(id, Material.clay);
        this.setBlockBoundsForAllThreads(1.0D / 16.0D, 0.0D, 1.0D / 16.0D,
                15.0D / 16.0D, 15.0D / 16.0D, 15.0D / 16.0D);
        this.setHardness(0.0F);
        this.setResistance(0.0F);
        this.setCushioning(0.0F);
        this.setStepSound(Blocks.stepSoundHoneyBlock);
        this.setTextureName("futuremite:honey_block");
        this.setUnlocalizedName("honey_block");
        this.setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess access, int x, int y, int z) {
        this.setBlockBoundsForCurrentThread(1.0D / 16.0D, 0.0D, 1.0D / 16.0D,
                15.0D / 16.0D, 15.0D / 16.0D, 15.0D / 16.0D);
    }

    @Override
    public void setBlockBoundsForItemRender(int metadata) {
        this.setBlockBoundsForCurrentThread(1.0D / 16.0D, 0.0D, 1.0D / 16.0D,
                15.0D / 16.0D, 15.0D / 16.0D, 15.0D / 16.0D);
    }

    @Override
    public boolean isStandardFormCube(boolean[] standardForm, int metadata) {
        return false;
    }

    @Override
    public void onFallenUpon(World world, int x, int y, int z, Entity entity, float fallDistance) {
        entity.playSound("futuremite:block.honey_block.slide", 1.0F, 1.0F);
        if (entity instanceof EntityLivingBase living) {
            PotionEffect jump = living.getActivePotionEffect(Potion.jump);
            float threshold = 2.5F + (jump == null ? 0.0F : jump.getAmplifier() + 1.0F);
            entity.fallDistance = Math.max(0.0F, threshold + (fallDistance - threshold) * 0.2F);
        } else {
            entity.fallDistance = Math.max(0.0F, 2.5F + (fallDistance - 2.5F) * 0.2F);
        }
    }

    @Override
    public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
        if (entity.onGround || entity.posY > y + 0.9375D - 1.0E-7D || entity.motionY >= -SLIDE_MIN_FALL_SPEED) {
            return;
        }

        double distanceX = Math.abs(x + 0.5D - entity.posX);
        double distanceZ = Math.abs(z + 0.5D - entity.posZ);
        double edgeDistance = COLLISION_EDGE + entity.width / 2.0D;
        if (distanceX <= edgeDistance && distanceZ <= edgeDistance) {
            return;
        }

        if (entity.motionY < -SLIDE_START_SPEED) {
            double scale = -SLIDE_SPEED / entity.motionY;
            entity.motionX *= scale;
            entity.motionZ *= scale;
        }
        entity.motionY = -SLIDE_SPEED;
        entity.fallDistance = 0.0F;

        if (!world.isRemote && world.rand.nextInt(5) == 0) {
            entity.playSound("futuremite:block.honey_block.slide", 1.0F, 1.0F);
        }
    }
}
