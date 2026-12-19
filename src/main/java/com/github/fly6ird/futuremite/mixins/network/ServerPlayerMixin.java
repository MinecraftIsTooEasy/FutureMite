package com.github.fly6ird.futuremite.mixins.network;

import com.github.fly6ird.futuremite.api.IFutureMITEPlayer;
import com.github.fly6ird.futuremite.entities.EntityNewBoat;
import com.github.fly6ird.futuremite.entities.EntityNewBoatWithChest;
import com.github.fly6ird.futuremite.gui.grindstone.ContainerGrindStone;
import com.github.fly6ird.futuremite.gui.grindstone.GrindStoneSlots;
import com.github.fly6ird.futuremite.gui.smithing.ContainerSmithingTable;
import com.github.fly6ird.futuremite.network.packets.S2COpenWindow;
import com.github.fly6ird.futuremite.network.packets.EnumInventoryType;
import com.github.fly6ird.futuremite.tileentities.TileEntitySmithingTable;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import com.github.fly6ird.futuremite.gui.shulkerbox.ContainerShulkerBox;
import moddedmite.rustedironcore.network.Network;
import net.minecraft.ChatMessageComponent;
import net.minecraft.ChunkCoordinates;
import net.minecraft.Entity;
import net.minecraft.EntityBoat;
import net.minecraft.EntityPlayer;
import net.minecraft.ICrafting;
import net.minecraft.INetworkManager;
import net.minecraft.MathHelper;
import net.minecraft.NetServerHandler;
import net.minecraft.Packet3Chat;
import net.minecraft.ServerPlayer;
import net.minecraft.TileEntity;
import net.minecraft.World;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends EntityPlayer implements ICrafting, IFutureMITEPlayer {

    public ServerPlayerMixin(World par1World, String par2Str) {
        super(par1World, par2Str);
    }

    @Shadow
    public NetServerHandler playerNetServerHandler;

    @Shadow
    private int currentWindowId;

    @Shadow
    protected abstract void incrementWindowID();

    @Override
    public void futureMITE$displayGUIShulkerBox(TileEntityShulkerBox tileEntity) {
        incrementWindowID();
        Network.sendToClient(getAsEntityPlayerMP(), new S2COpenWindow(currentWindowId,
                EnumInventoryType.ShulkerBox, tileEntity.getCustomNameOrUnlocalized(),
                27, tileEntity.hasCustomName()).setCoords(tileEntity.xCoord, tileEntity.yCoord, tileEntity.zCoord));
        openContainer = new ContainerShulkerBox(this, tileEntity);
        openContainer.windowId = currentWindowId;
        sendContainerAndContentsToPlayer(openContainer, openContainer.getInventory());
        openContainer.addCraftingToCrafters(this);
    }

    @Override
    public void futureMITE$displayGUIGrindstone(int x, int y, int z, GrindStoneSlots slots) {
        incrementWindowID();
        TileEntity tile_entity = this.worldObj.getBlockTileEntity(x, y, z);
        Network.sendToClient(this.getAsEntityPlayerMP(), (new S2COpenWindow(this.currentWindowId, EnumInventoryType.GrindStone, tile_entity.getCustomInvName(), 9, tile_entity.hasCustomName())).setCoords(x, y, z));

        this.openContainer = new ContainerGrindStone(slots, this, x, y, z);
        this.openContainer.windowId = this.currentWindowId;
        sendContainerAndContentsToPlayer(this.openContainer, ((ContainerGrindStone) this.openContainer).getInventory());
        this.openContainer.addCraftingToCrafters(this);
    }

    @Override
    public void futureMITE$displayGUISmithing(TileEntitySmithingTable tileEntity) {
        incrementWindowID();
        Network.sendToClient(this.getAsEntityPlayerMP(), (new S2COpenWindow(
                this.currentWindowId,
                EnumInventoryType.SmithingTable,
                tileEntity.getCustomNameOrUnlocalized(),
                tileEntity.getSizeInventory(),
                tileEntity.hasCustomName()
        )).setCoords(tileEntity.xCoord, tileEntity.yCoord, tileEntity.zCoord));

        this.openContainer = new ContainerSmithingTable(this, tileEntity);
        this.openContainer.windowId = this.currentWindowId;
        sendContainerAndContentsToPlayer(this.openContainer, ((ContainerSmithingTable) this.openContainer).getInventory());
        this.openContainer.addCraftingToCrafters(this);
    }

    @Redirect(method = "onUpdate", at = @At(value = "FIELD", target = "Lnet/minecraft/ServerPlayer;ridingEntity:Lnet/minecraft/Entity;", opcode = Opcodes.GETFIELD))
    private Entity allowModernBoatRiding(ServerPlayer instance) {
        // 替换原判断逻辑
        if (ridingEntity instanceof EntityNewBoatWithChest || ridingEntity instanceof EntityNewBoat || ridingEntity instanceof EntityBoat)
            return new EntityBoat(this.getWorld());

        return ridingEntity;
    }

    @Override
    public INetworkManager getNetManager() {
        return this.playerNetServerHandler.getNetManager();
    }

    @Override
    public void sendChatToPlayer(ChatMessageComponent par1ChatMessageComponent) {
        this.playerNetServerHandler.sendPacketToPlayer(new Packet3Chat(par1ChatMessageComponent));
    }

    @Override
    public ChunkCoordinates getPlayerCoordinates() {
        return new ChunkCoordinates(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY + 0.5), MathHelper.floor_double(this.posZ));
    }
}
