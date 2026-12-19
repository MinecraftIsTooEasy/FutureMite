package com.github.fly6ird.futuremite.mixins.block;

import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.blocks.Blocks;
import net.minecraft.BlockCauldron;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumFace;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockCauldron.class)
public class BlockCauldronMixin {

    @Inject(method = "onBlockActivated", at = @At("HEAD"), cancellable = true)
    private void washShulkerBox(World world, int x, int y, int z, EntityPlayer player, EnumFace face, float hitX, float hitY, float hitZ, CallbackInfoReturnable<Boolean> cir) {
        ItemStack held = player.getHeldItemStack();
        int level = world.getBlockMetadata(x, y, z);
        if (level == 0 || held == null || !held.getItem().isBlock()
                || !(held.getItemAsBlock().getBlock() instanceof BlockShulkerBox box)
                || box.getColor().isEmpty()) {
            return;
        }
        if (!world.isRemote) {
            ItemStack washed = new ItemStack(Blocks.shulkerBox);
            if (held.hasTagCompound()) {
                washed.setTagCompound((NBTTagCompound) held.getTagCompound().copy());
            }
            player.inventory.setInventorySlotContents(player.inventory.currentItem, washed);
            world.setBlockMetadataWithNotify(x, y, z, level - 1, 2);
            world.func_96440_m(x, y, z, ((BlockCauldron) (Object) this).blockID);
        }
        cir.setReturnValue(true);
    }
}
