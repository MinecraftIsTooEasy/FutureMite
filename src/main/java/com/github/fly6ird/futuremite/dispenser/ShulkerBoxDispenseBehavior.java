package com.github.fly6ird.futuremite.dispenser;

import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import net.minecraft.BehaviorDefaultDispenseItem;
import net.minecraft.AxisAlignedBB;
import net.minecraft.BlockDispenser;
import net.minecraft.EnumFacing;
import net.minecraft.IBlockSource;
import net.minecraft.ItemStack;
import net.minecraft.World;

public final class ShulkerBoxDispenseBehavior extends BehaviorDefaultDispenseItem {

    private boolean successful;

    @Override
    protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
        World world = source.getWorld();
        EnumFacing facing = BlockDispenser.getFacing(source.getBlockMetadata());
        int x = source.getXInt() + facing.getFrontOffsetX();
        int y = source.getYInt() + facing.getFrontOffsetY();
        int z = source.getZInt() + facing.getFrontOffsetZ();
        // Vanilla ShulkerBoxDispenseBehavior faces upwards when resting on a block.
        EnumFacing placement = world.isAirBlock(x, y - 1, z) ? facing : EnumFacing.UP;
        BlockShulkerBox block = (BlockShulkerBox) stack.getItemAsBlock().getBlock();
        successful = block.canBePlacedAt(world, x, y, z, placement.ordinal())
                && world.checkNoEntityCollision(AxisAlignedBB.getBoundingBox(x, y, z, x + 1, y + 1, z + 1))
                && world.setBlock(x, y, z, block.blockID, placement.ordinal(), 3);
        if (successful) {
            ((TileEntityShulkerBox) world.getBlockTileEntity(x, y, z)).loadFromItem(stack);
            stack.stackSize--;
        }
        return stack;
    }

    @Override
    protected void playDispenseSound(IBlockSource source) {
        source.getWorld().playAuxSFX(successful ? 1000 : 1001,
                source.getXInt(), source.getYInt(), source.getZInt(), 0);
    }
}
