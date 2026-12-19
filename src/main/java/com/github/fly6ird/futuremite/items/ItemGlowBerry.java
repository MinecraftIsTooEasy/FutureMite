package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import net.minecraft.Block;
import net.minecraft.BlockCrops;
import net.minecraft.BlockFarmland;
import net.minecraft.BlockStem;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.RaycastCollision;
import net.minecraft.Skill;

public final class ItemGlowBerry extends ItemFood {

    public ItemGlowBerry(int id) {
        super(id, Material.seed, 1, 1, false, false, true, "futuremite:food/glow_berries");
        setPlantProduct();
        setCreativeTab(FutureMITECreativeTabs.tabItem);
    }

    @Override
    public boolean onItemRightClick(EntityPlayer player, float partialTick, boolean ctrlIsDown) {
        RaycastCollision collision = player.getSelectedObject(partialTick, false);
        if (collision == null || !collision.isBlock()) {
            return false;
        }
        if (player.worldObj.areSkillsEnabled() && !player.hasSkill(Skill.FARMING)) {
            return false;
        }
        Block support = collision.getBlockHit();
        if (collision.face_hit.isBottom() && collision.isNeighborAirBlock()
                && support != null && Block.isNormalCube(support)) {
            return player.tryPlaceHeldItemAsBlock(collision, Blocks.glowBerryVine);
        }
        if (support instanceof BlockCrops || support instanceof BlockStem
                || collision.face_hit.isTop() && support instanceof BlockFarmland) {
            player.cancelRightClick();
            return true;
        }
        return false;
    }

    @Override
    public boolean hasIngestionPriority(ItemStack itemStack, boolean ctrlIsDown) {
        return false;
    }
}
