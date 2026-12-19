package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.entities.EntityFish;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import net.minecraft.Block;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.minecraft.ItemVessel;
import net.minecraft.Material;
import net.minecraft.NBTTagCompound;
import net.minecraft.RaycastCollision;
import net.minecraft.World;

import java.util.function.Function;

public final class ItemFishBucket extends ItemVessel {
    private final Function<World, EntityFish> fishFactory;

    public ItemFishBucket(int id, String texture, String unlocalizedName,
                          Function<World, EntityFish> fishFactory) {
        super(id, Material.iron, Material.water, 4, 8, 1, texture);
        this.fishFactory = fishFactory;
        this.setUnlocalizedName(unlocalizedName);
        this.setCreativeTab(FutureMITECreativeTabs.tabItem);
    }

    @Override
    public boolean onItemRightClick(EntityPlayer player, float partialTick, boolean controlDown) {
        RaycastCollision hit = player.getSelectedObject(partialTick, true);
        if (hit == null || !hit.isBlock()) {
            return false;
        }

        int x;
        int y;
        int z;
        Material hitMaterial = hit.getBlockHitMaterial();
        if (hitMaterial != null && hitMaterial.isLiquid()) {
            x = hit.block_hit_x;
            y = hit.block_hit_y;
            z = hit.block_hit_z;
        } else {
            x = hit.neighbor_block_x;
            y = hit.neighbor_block_y;
            z = hit.neighbor_block_z;
        }

        if (!hit.world.isAirBlock(x, y, z) && !hit.world.isWaterBlock(x, y, z)) {
            return false;
        }
        boolean targetIsWater = hit.world.isWaterBlock(x, y, z);
        ItemStack heldStack = player.getHeldItemStack();
        if (!player.canPlayerEdit(x, y, z, heldStack)) {
            return false;
        }
        if (!player.onServer()) {
            return true;
        }

        EntityFish fish = this.fishFactory.apply(hit.world);
        if (fish instanceof EntityTropicalFish tropicalFish && heldStack != null
                && heldStack.hasTagCompound()) {
            NBTTagCompound tag = heldStack.getTagCompound();
            if (tag.hasKey("BucketVariantTag")) {
                tropicalFish.setPackedVariant(tag.getInteger("BucketVariantTag"));
            }
        }
        if (fish instanceof EntityPufferFish pufferFish && heldStack != null
                && heldStack.hasTagCompound()) {
            NBTTagCompound tag = heldStack.getTagCompound();
            if (tag.hasKey("PuffState")) {
                pufferFish.setPuffState(tag.getInteger("PuffState"));
            }
        }
        fish.setFromBucket(true);
        fish.setLocationAndAngles(x + 0.5D, y + 0.5D, z + 0.5D,
                player.rotationYaw, 0.0F);
        if (hit.world.spawnEntityInWorld(fish)) {
            if (!targetIsWater) {
                hit.world.setBlock(x, y, z, Block.waterStill.blockID, 0, 3);
            }
            if (!player.inCreativeMode()) {
                player.convertOneOfHeldItem(new ItemStack(this.getEmptyVessel()));
            }
            hit.world.playSoundAtEntity(player, "futuremite:item.bucket.empty_fish", 1.0F, 1.0F);
            return true;
        }
        return false;
    }

    @Override
    public ItemVessel getPeerForContents(Material contents) {
        if (contents == null) {
            return net.minecraft.Item.bucketIronEmpty;
        }
        return contents == Material.water ? this : null;
    }

    @Override
    public ItemVessel getPeerForVesselMaterial(Material vesselMaterial) {
        return vesselMaterial == Material.iron ? this : null;
    }
}
