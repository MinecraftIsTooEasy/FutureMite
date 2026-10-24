package com.github.fly6ird.futuremite.compat;

import com.github.fly6ird.futuremite.blocks.BlockBamboo;
import com.github.fly6ird.futuremite.blocks.BlockBambooSapling;
import com.github.fly6ird.futuremite.items.Items;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.ServerPlayer;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.List;

/** Maps both runtime bamboo block states to the single modern-style bamboo item. */
public final class BambooHUDHandler implements IWailaDataProvider {

    @Override
    public ItemStack getWailaStack(IWailaDataAccessor accessor, IWailaConfigHandler config) {
        return new ItemStack(Items.bamboo);
    }

    @Override
    public List<String> getWailaHead(ItemStack itemStack, List<String> currenttip, IWailaDataAccessor accessor, IWailaConfigHandler config) {
        return currenttip;
    }

    @Override
    public List<String> getWailaBody(ItemStack itemStack, List<String> currenttip, IWailaDataAccessor accessor, IWailaConfigHandler config) {
        return currenttip;
    }

    @Override
    public List<String> getWailaTail(ItemStack itemStack, List<String> currenttip, IWailaDataAccessor accessor, IWailaConfigHandler config) {
        return currenttip;
    }

    @Override
    public NBTTagCompound getNBTData(ServerPlayer player, TileEntity tileEntity, NBTTagCompound tag, World world, int x, int y, int z) {
        return tag;
    }

    public static void register() {
        callbackRegister(ModuleRegistrar.instance());
    }

    public static void callbackRegister(IWailaRegistrar registrar) {
        IWailaDataProvider provider = new BambooHUDHandler();
        registrar.registerStackProvider(provider, BlockBamboo.class);
        registrar.registerStackProvider(provider, BlockBambooSapling.class);
    }
}
