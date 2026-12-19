package com.github.fly6ird.futuremite.mixins.entity;

import net.minecraft.EntityItem;
import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.items.ShulkerBoxContents;
import net.minecraft.Damage;
import net.minecraft.EntityDamageResult;
import net.minecraft.ItemStack;
import net.minecraft.Explosion;
import net.minecraft.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityItem.class)
public class EntityItemMixin {

    @Unique
    private boolean futuremite$contentsReleased;

    @Inject(method = "attackEntityFrom", at = @At("RETURN"))
    private void releaseDestroyedBoxContents(Damage damage, CallbackInfoReturnable<EntityDamageResult> cir) {
        futuremite$releaseContents();
    }

    @Inject(method = "handleExplosion", at = @At("RETURN"))
    private void releaseExplodedBoxContents(Explosion explosion, CallbackInfoReturnable<Boolean> cir) {
        futuremite$releaseContents();
    }

    @Unique
    private void futuremite$releaseContents() {
        EntityItem itemEntity = (EntityItem) (Object) this;
        if (itemEntity.worldObj.isRemote || !itemEntity.isDead || futuremite$contentsReleased) {
            return;
        }
        ItemStack stack = itemEntity.getEntityItem();
        if (stack != null && stack.getItem().isBlock()
                && stack.getItemAsBlock().getBlock() instanceof BlockShulkerBox) {
            futuremite$contentsReleased = true;
            ShulkerBoxContents.dropContents(itemEntity);
        }
    }

    @Inject(method = "handleExplosion",at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityItem;setDead()V",ordinal = 1), cancellable = true)
    private void protectNetherStarFromExplosion(Explosion explosion, CallbackInfoReturnable<Boolean> cir) {
        EntityItem itemEntity = (EntityItem) (Object) this;
        if(itemEntity.getEntityItem().getItem() == Item.netherStar)
        {
            cir.setReturnValue(false);
        }

    }

}
