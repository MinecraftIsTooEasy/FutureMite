package com.github.fly6ird.futuremite.tileentities;

import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import com.github.fly6ird.futuremite.entities.EntityShulker;
import net.minecraft.ContainerChest;
import net.minecraft.Entity;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumFacing;
import net.minecraft.ISidedInventory;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.TileEntity;

import java.util.Arrays;

public final class TileEntityShulkerBox extends TileEntity implements ISidedInventory {

    private static final int[] SLOTS = new int[27];

    static {
        for (int slot = 0; slot < SLOTS.length; slot++) {
            SLOTS[slot] = slot;
        }
    }

    private final ItemStack[] contents = new ItemStack[27];
    private int viewers;
    private int ticks;
    private float progress;
    private float previousProgress;
    private ShulkerBoxAnimationStatus animationStatus = ShulkerBoxAnimationStatus.CLOSED;
    public boolean dropOnRemoval = true;

    @Override
    public int getSizeInventory() {
        return contents.length;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return contents[slot];
    }

    @Override
    public ItemStack decrStackSize(int slot, int amount) {
        ItemStack stored = contents[slot];
        if (stored == null) {
            return null;
        }
        ItemStack result = stored.splitStack(Math.min(amount, stored.stackSize));
        if (stored.stackSize == 0) {
            contents[slot] = null;
        }
        onInventoryChanged();
        return result;
    }

    @Override
    public ItemStack getStackInSlotOnClosing(int slot) {
        ItemStack result = contents[slot];
        contents[slot] = null;
        return result;
    }

    @Override
    public void setInventorySlotContents(int slot, ItemStack stack) {
        contents[slot] = stack;
        if (stack != null) {
            stack.stackSize = Math.min(stack.stackSize, Math.min(getInventoryStackLimit(), stack.getMaxStackSize()));
        }
        onInventoryChanged();
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public String getUnlocalizedInvName() {
        return "container.shulkerBox";
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return worldObj.getBlockTileEntity(xCoord, yCoord, zCoord) == this
                && player.getDistanceSq(xCoord + 0.5D, yCoord + 0.5D, zCoord + 0.5D) <= 64.0D;
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return !(stack.getItem().isBlock() && stack.getItemAsBlock().getBlock() instanceof BlockShulkerBox);
    }

    @Override
    public int[] getAccessibleSlotsFromSide(int side) {
        return SLOTS;
    }

    @Override
    public boolean canInsertItem(int slot, ItemStack stack, int side) {
        return isItemValidForSlot(slot, stack);
    }

    @Override
    public boolean canExtractItem(int slot, ItemStack stack, int side) {
        return true;
    }

    @Override
    public void destroyInventory() {
        Arrays.fill(contents, null);
    }

    public boolean isEmpty() {
        for (ItemStack stack : contents) {
            if (stack != null) {
                return false;
            }
        }
        return true;
    }

    public void loadContents(NBTTagCompound tag) {
        Arrays.fill(contents, null);
        NBTTagList items = tag.getTagList("Items");
        for (int index = 0; index < items.tagCount(); index++) {
            NBTTagCompound item = (NBTTagCompound) items.tagAt(index);
            int slot = item.getByte("Slot") & 255;
            if (slot < contents.length) {
                contents[slot] = ItemStack.loadItemStackFromNBT(item);
            }
        }
        if (tag.hasKey("CustomName")) {
            setCustomInvName(tag.getString("CustomName"));
        }
    }

    public void loadFromItem(ItemStack stack) {
        if (stack.hasTagCompound() && stack.getTagCompound().hasKey("BlockEntityTag")) {
            loadContents(stack.getTagCompound().getCompoundTag("BlockEntityTag"));
        }
        if (stack.hasDisplayName()) {
            setCustomInvName(stack.getDisplayName());
        }
    }

    public NBTTagCompound saveContents() {
        NBTTagCompound tag = new NBTTagCompound();
        NBTTagList items = new NBTTagList();
        for (int slot = 0; slot < contents.length; slot++) {
            if (contents[slot] != null) {
                NBTTagCompound item = new NBTTagCompound();
                item.setByte("Slot", (byte) slot);
                contents[slot].writeToNBT(item);
                items.appendTag(item);
            }
        }
        tag.setTag("Items", items);
        if (hasCustomName()) {
            tag.setString("CustomName", getCustomInvName());
        }
        return tag;
    }

    public ItemStack createItemStack(Block block) {
        ItemStack stack = new ItemStack(block, 1);
        if (!isEmpty() || hasCustomName()) {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setCompoundTag("BlockEntityTag", saveContents());
            stack.setTagCompound(tag);
        }
        if (hasCustomName()) {
            stack.getTagCompound().setCompoundTag("display", new NBTTagCompound());
            stack.getTagCompound().getCompoundTag("display").setString("Name", getCustomInvName());
        }
        return stack;
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        loadContents(tag);
    }

    @Override
    public void writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setTag("Items", saveContents().getTagList("Items"));
    }

    @Override
    public void openChest() {
        if (!worldObj.isRemote && ++viewers == 1) {
            worldObj.playSoundEffect(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5,
                    "futuremite:block.shulker_box.open", 0.5F, worldObj.rand.nextFloat() * 0.1F + 0.9F);
        }
        updateViewers();
    }

    @Override
    public void closeChest() {
        if (!worldObj.isRemote && --viewers <= 0) {
            viewers = 0;
            worldObj.playSoundEffect(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5,
                    "futuremite:block.shulker_box.close", 0.5F, worldObj.rand.nextFloat() * 0.1F + 0.9F);
        }
        updateViewers();
    }

    private void updateViewers() {
        if (!worldObj.isRemote) {
            worldObj.addBlockEvent(xCoord, yCoord, zCoord, getBlockType().blockID, 1, viewers);
        }
    }

    @Override
    public boolean receiveClientEvent(int id, int value) {
        if (id != 1) {
            return super.receiveClientEvent(id, value);
        }
        viewers = value;
        animationStatus = value > 0 ? ShulkerBoxAnimationStatus.OPENING : ShulkerBoxAnimationStatus.CLOSING;
        return true;
    }

    public boolean isClosed() {
        return animationStatus == ShulkerBoxAnimationStatus.CLOSED;
    }

    public float getProgress(float partialTick) {
        return previousProgress + (progress - previousProgress) * partialTick;
    }

    @Override
    public void updateEntity() {
        previousProgress = progress;
        switch (animationStatus) {
            case OPENING -> {
                progress = Math.min(1.0F, progress + 0.1F);
                pushEntities();
                if (progress >= 1.0F) {
                    animationStatus = ShulkerBoxAnimationStatus.OPENED;
                }
            }
            case CLOSING -> {
                progress = Math.max(0.0F, progress - 0.1F);
                if (progress <= 0.0F) {
                    animationStatus = ShulkerBoxAnimationStatus.CLOSED;
                }
            }
            default -> { }
        }
        // Recover after disconnects without counting players viewing unrelated chests.
        if (!worldObj.isRemote && viewers != 0 && ++ticks % 200 == 0) {
            int actualViewers = 0;
            for (Object object : worldObj.getEntitiesWithinAABB(EntityPlayer.class,
                    AxisAlignedBB.getBoundingBox(xCoord - 5, yCoord - 5, zCoord - 5,
                            xCoord + 6, yCoord + 6, zCoord + 6))) {
                EntityPlayer player = (EntityPlayer) object;
                if (player.openContainer instanceof ContainerChest chest && chest.getLowerChestInventory() == this) {
                    actualViewers++;
                }
            }
            if (actualViewers != viewers) {
                viewers = actualViewers;
                updateViewers();
            }
        }
    }

    private void pushEntities() {
        if (worldObj.isRemote) {
            return;
        }
        EnumFacing facing = EnumFacing.getFront(getBlockMetadata());
        // Vanilla uses the progress delta for pushing; the physical shape uses 0.5 * progress.
        AxisAlignedBB swept = BlockShulkerBox.getLidBounds(facing, progress);
        switch (facing) {
            case DOWN -> swept.maxY -= previousProgress;
            case UP -> swept.minY += previousProgress;
            case NORTH -> swept.maxZ -= previousProgress;
            case SOUTH -> swept.minZ += previousProgress;
            case WEST -> swept.maxX -= previousProgress;
            case EAST -> swept.minX += previousProgress;
        }
        swept.offset(xCoord, yCoord, zCoord);
        for (Object object : worldObj.getEntitiesWithinAABBExcludingEntity(null, swept)) {
            Entity entity = (Entity) object;
            if (entity.noClip) {
                continue;
            }
            if (entity instanceof EntityShulker shulker) {
                shulker.onPushedByLid();
                continue;
            }
            double distance = switch (facing) {
                case DOWN, UP -> swept.maxY - swept.minY;
                case NORTH, SOUTH -> swept.maxZ - swept.minZ;
                case WEST, EAST -> swept.maxX - swept.minX;
            };
            distance += 0.01D;
            entity.moveEntity(distance * facing.getFrontOffsetX(), distance * facing.getFrontOffsetY(),
                    distance * facing.getFrontOffsetZ());
        }
    }
}
