package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.blocks.BlockWoodSign;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import net.minecraft.Block;
import net.minecraft.EnumFace;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemSign;
import net.minecraft.RaycastCollision;

public final class ItemWoodSign extends ItemSign {

    private final BlockWoodSign freestandingBlock;
    private final BlockWoodSign wallBlock;
    private final boolean hangingSign;
    private BlockWoodSign attachedBlock;

    public ItemWoodSign(int id, BlockWoodSign freestandingBlock, BlockWoodSign wallBlock,
                        String woodName, boolean hangingSign) {
        super(id);
        this.freestandingBlock = freestandingBlock;
        this.wallBlock = wallBlock;
        this.hangingSign = hangingSign;
        this.setTextureName("minecraft:" + woodName + (hangingSign ? "_hanging_sign" : "_sign"));
        this.setUnlocalizedName(woodName + (hangingSign ? "_hanging_sign" : "_sign"));
        this.setCreativeTab(FutureMITECreativeTabs.tabItem);
        this.freestandingBlock.setSignItem(this);
        this.wallBlock.setSignItem(this);
    }

    public ItemWoodSign(int id, BlockWoodSign ceiling, BlockWoodSign wall,
                        BlockWoodSign attached, String woodName) {
        this(id, ceiling, wall, woodName, true);
        this.attachedBlock = attached;
        attached.setSignItem(this);
    }

    @Override
    public boolean onItemRightClick(EntityPlayer player, float partialTick, boolean ctrlIsDown) {
        RaycastCollision collision = player.getSelectedObject(partialTick, true);
        if (collision == null || !collision.isBlock()) {
            return false;
        }

        boolean useFreestandingBlock = this.hangingSign
                ? collision.face_hit.isBottom() : collision.face_hit.isTop();
        if (!hangingSign && collision.face_hit.isBottom() || hangingSign && collision.face_hit.isTop()) {
            return false;
        }
        BlockWoodSign target = useFreestandingBlock ? freestandingBlock : wallBlock;
        if (hangingSign && useFreestandingBlock) {
            Block support = player.worldObj.getBlock(collision.block_hit_x, collision.block_hit_y,
                    collision.block_hit_z);
            int supportMetadata = player.worldObj.getBlockMetadata(collision.block_hit_x,
                    collision.block_hit_y, collision.block_hit_z);
            boolean attached = player.isSneaking()
                    || !support.isFaceFlatAndSolid(supportMetadata, EnumFace.BOTTOM);
            if (!player.isSneaking() && support instanceof BlockWoodSign sign && sign.isHangingSign()) {
                int rotation = (player.getRotationYawAsSixteenths() + 10) / 4 * 4 & 15;
                boolean sameAxis = sign.isWallSign() ? (supportMetadata < 4) == (rotation % 8 == 0)
                        : supportMetadata % 8 == rotation % 8;
                if (sameAxis) {
                    attached = false;
                }
            }
            if (attached) {
                target = attachedBlock;
            }
        }
        return player.tryPlaceHeldItemAsBlock(collision, target);
    }
}
