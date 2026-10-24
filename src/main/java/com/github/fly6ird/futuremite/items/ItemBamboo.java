package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.blocks.BlockBamboo;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import net.minecraft.Block;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumFace;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.RaycastCollision;

/** Places bamboo as a stalk and extends an existing stalk from its top. */
public final class ItemBamboo extends Item {

    private final BlockBamboo bamboo;

    public ItemBamboo(int itemId, BlockBamboo bamboo) {
        super(itemId, bamboo.blockMaterial, "futuremite:item/bamboo");
        this.bamboo = bamboo;
        // Use the MITE-style plant stack size for the bamboo item.
        this.setMaxStackSize(16);
        this.setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    }

    @Override
    public boolean onItemRightClick(EntityPlayer player, float partialTick, boolean ctrlIsDown) {
        RaycastCollision collision = player.getSelectedObject(partialTick, false);
        return collision != null && collision.isBlock()
                && player.tryPlaceHeldItemAsBlock(collision, this.bamboo);
    }

    @Override
    public boolean tryPlaceAsBlock(RaycastCollision collision, Block block,
                                   EntityPlayer player, ItemStack itemStack) {
        if (block == this.bamboo && collision.getBlockHit() == this.bamboo
                && this.bamboo.tryPlaceBlock(collision.world,
                collision.block_hit_x, collision.block_hit_y + 1, collision.block_hit_z,
                EnumFace.TOP, 0, player, true, true)) {
            return true;
        }
        if (block == this.bamboo && collision.face_hit == EnumFace.TOP) {
            Block hit = collision.getBlockHit();
            if (hit == Blocks.bamboo.Sapling) {
                return this.bamboo.tryPlaceFromHeldItem(
                        collision.neighbor_block_x, collision.neighbor_block_y, collision.neighbor_block_z,
                        collision.face_hit, itemStack, player,
                        collision.block_hit_offset_x, collision.block_hit_offset_y, collision.block_hit_offset_z,
                        true, true, player.onClient());
            }
            if (hit == Block.grass || hit == Block.dirt || hit == Block.sand || hit == Block.gravel) {
                return Blocks.bamboo.Sapling.tryPlaceFromHeldItem(
                        collision.neighbor_block_x, collision.neighbor_block_y, collision.neighbor_block_z,
                        collision.face_hit, itemStack, player,
                        collision.block_hit_offset_x, collision.block_hit_offset_y, collision.block_hit_offset_z,
                        true, true, player.onClient());
            }
        }
        return false;
    }
}
