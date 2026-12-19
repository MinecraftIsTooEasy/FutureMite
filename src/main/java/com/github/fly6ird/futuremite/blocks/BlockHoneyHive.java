package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.entities.EntityBee;
import com.github.fly6ird.futuremite.misc.EnumParticles;
import com.github.fly6ird.futuremite.tileentities.TileEntityBeehive;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockContainer;
import net.minecraft.BlockConstants;
import net.minecraft.BlockBreakInfo;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityItem;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumDirection;
import net.minecraft.EnumFace;
import net.minecraft.IBlockAccess;
import net.minecraft.Icon;
import net.minecraft.IconRegister;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.NBTTagCompound;
import net.minecraft.TileEntity;
import net.minecraft.World;

import java.util.List;

public final class BlockHoneyHive extends BlockContainer {
    private static final String BEEHIVE_DATA_TAG = "BeehiveData";
    private static Icon honeyDripHangIcon;
    private static Icon honeyDripFallIcon;
    private static Icon honeyDripLandIcon;
    private final String bottomTexture;
    private final String topTexture;
    private final String frontTexture;
    private final String sideTexture;
    private final String honeyFrontTexture;
    private Icon bottomIcon;
    private Icon topIcon;
    private Icon frontIcon;
    private Icon sideIcon;
    private Icon honeyFrontIcon;

    public BlockHoneyHive(int id, String unlocalizedName, String bottom, String top, String front, String side,
                          String honeyFront) {
        super(id, Material.wood, new BlockConstants());
        this.bottomTexture = bottom;
        this.topTexture = top;
        this.frontTexture = front;
        this.sideTexture = side;
        this.honeyFrontTexture = honeyFront;
        this.setUnlocalizedName(unlocalizedName);
        this.setHardness(2.0F);
        this.setResistance(3.0F);
        this.setStepSound(soundWoodFootstep);
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata <= 7;
    }

    @Override
    public EnumDirection getDirectionFacing(int metadata) {
        return switch (metadata & 3) {
            case 0 -> EnumDirection.NORTH;
            case 1 -> EnumDirection.EAST;
            case 2 -> EnumDirection.SOUTH;
            default -> EnumDirection.WEST;
        };
    }

    @Override
    public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
        int facing = switch (direction) {
            case NORTH -> 0;
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            default -> metadata & 3;
        };
        return (metadata & 4) | facing;
    }

    @Override
    public int getMetadataForPlacement(World world, int x, int y, int z, ItemStack stack, Entity placer,
                                       EnumFace face, float offsetX, float offsetY, float offsetZ) {
        int metadata = super.getMetadataForPlacement(world, x, y, z, stack, placer, face, offsetX, offsetY, offsetZ);
        if (placer == null) {
            return metadata & 7;
        }
        EnumDirection playerFacing = placer.getDirectionFromYaw();
        EnumDirection hiveFacing = switch (playerFacing) {
            case NORTH -> EnumDirection.SOUTH;
            case SOUTH -> EnumDirection.NORTH;
            case EAST -> EnumDirection.WEST;
            case WEST -> EnumDirection.EAST;
            default -> EnumDirection.NORTH;
        };
        return this.getMetadataForDirectionFacing(metadata, hiveFacing);
    }

    @Override
    public void registerIcons(IconRegister iconRegister) {
        this.bottomIcon = iconRegister.registerIcon("futuremite:" + this.bottomTexture);
        this.topIcon = iconRegister.registerIcon("futuremite:" + this.topTexture);
        this.frontIcon = iconRegister.registerIcon("futuremite:" + this.frontTexture);
        this.sideIcon = iconRegister.registerIcon("futuremite:" + this.sideTexture);
        this.honeyFrontIcon = iconRegister.registerIcon("futuremite:" + this.honeyFrontTexture);
        honeyDripHangIcon = iconRegister.registerIcon("futuremite:particle/drip_hang");
        honeyDripFallIcon = iconRegister.registerIcon("futuremite:particle/drip_fall");
        honeyDripLandIcon = iconRegister.registerIcon("futuremite:particle/drip_land");
    }

    @Override
    public Icon getIcon(int side, int metadata) {
        if (side == getFrontSide(metadata)) {
            return (metadata & 4) != 0 ? this.honeyFrontIcon : this.frontIcon;
        }
        return side == 0 ? this.bottomIcon : side == 1 ? this.topIcon : this.sideIcon;
    }

    @Override
    public Icon getBlockTexture(IBlockAccess access, int x, int y, int z, int side) {
        return this.getIcon(side, access.getBlockMetadata(x, y, z));
    }

    @Override
    public void randomDisplayTick(World world, int x, int y, int z, java.util.Random random) {
        TileEntity tile = world.getBlockTileEntity(x, y, z);
        int honeyLevel = tile instanceof TileEntityBeehive hive ? hive.getHoneyLevel()
                : (world.getBlockMetadata(x, y, z) & 4) != 0 ? TileEntityBeehive.MAX_HONEY_LEVEL : 0;
        if (honeyLevel < TileEntityBeehive.MAX_HONEY_LEVEL || random.nextFloat() < 0.3F) {
            return;
        }
        Block below = world.getBlock(x, y - 1, z);
        if (below.isLiquid() || Block.isBlockSolidOpaqueStandardFormCube(world, x, y - 1, z)) {
            return;
        }

        world.spawnParticle(EnumParticles.drippingHoney,
                x + random.nextDouble(), y - 0.05D, z + random.nextDouble(), 0.0D, 0.0D, 0.0D);
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntityBeehive();
    }

    @Override
    public boolean canSilkHarvest(int metadata) {
        return true;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World world, int x, int y, int z, int side) {
        TileEntity tile = world.getBlockTileEntity(x, y, z);
        return tile instanceof TileEntityBeehive hive ? hive.getHoneyLevel()
                : (world.getBlockMetadata(x, y, z) & 4) != 0 ? TileEntityBeehive.MAX_HONEY_LEVEL : 0;
    }

    @Override
    public int dropBlockAsItself(BlockBreakInfo info) {
        if (!info.wasSilkHarvested()) {
            return 0;
        }
        if (!(info.tile_entity instanceof TileEntityBeehive hive)) {
            return super.dropBlockAsItself(info);
        }

        ItemStack stack = new ItemStack(this, 1, info.getMetadata());
        NBTTagCompound beehiveData = new NBTTagCompound();
        hive.preserveBeesOnBlockBreak();
        hive.writeToNBT(beehiveData);
        stack.setTagInfo(BEEHIVE_DATA_TAG, beehiveData);
        return this.dropBlockAsEntityItem(info, stack);
    }

    @Override
    public void onBlockAdded(World world, int x, int y, int z) {
        super.onBlockAdded(world, x, y, z);
        if (world.getBlockTileEntity(x, y, z) == null) {
            world.setBlockTileEntity(x, y, z, new TileEntityBeehive());
        }
    }

    @Override
    public boolean onBlockPlacedMITE(World world, int x, int y, int z, int metadata, Entity placer, boolean flag) {
        boolean placed = super.onBlockPlacedMITE(world, x, y, z, metadata, placer, flag);
        if (!placed || world.isRemote || !(placer instanceof EntityPlayer player)) {
            return placed;
        }

        ItemStack heldStack = player.getHeldItemStack();
        if (heldStack == null || !heldStack.hasTagCompound()
                || !heldStack.getTagCompound().hasKey(BEEHIVE_DATA_TAG)
                || !(world.getBlockTileEntity(x, y, z) instanceof TileEntityBeehive hive)) {
            return placed;
        }

        hive.readFromNBT(heldStack.getTagCompound().getCompoundTag(BEEHIVE_DATA_TAG));
        hive.xCoord = x;
        hive.yCoord = y;
        hive.zCoord = z;
        hive.blockMetadata = world.getBlockMetadata(x, y, z);
        hive.setWorldObj(world);
        hive.syncHoneyMetadata();
        hive.onInventoryChanged();
        world.markBlockForUpdate(x, y, z);
        if (!player.inCreativeMode()) {
            heldStack.getTagCompound().removeTag(BEEHIVE_DATA_TAG);
        }
        return placed;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, EnumFace face,
                                    float offsetX, float offsetY, float offsetZ) {
        TileEntity tile = world.getBlockTileEntity(x, y, z);
        if (!(tile instanceof TileEntityBeehive hive)
                || hive.getHoneyLevel() < TileEntityBeehive.MAX_HONEY_LEVEL) {
            return false;
        }
        ItemStack heldStack = player.getHeldItemStack();
        if (heldStack == null) {
            return false;
        }

        Item heldItem = heldStack.getItem();
        if (heldItem == Item.glassBottle) {
            if (player.onServer()) {
                player.convertOneOfHeldItem(new ItemStack(Items.honeyBottle));
                this.harvestHoney(world, x, y, z, hive, player);
            }
            world.playSound(x + 0.5D, y + 0.5D, z + 0.5D,
                    "futuremite:item.bottle.fill", 1.0F, 1.0F, false);
            return true;
        }
        if (heldItem == Item.shears) {
            if (player.onServer()) {
                world.spawnEntityInWorld(new EntityItem(world, x + 0.5D, y + 0.5D, z + 0.5D,
                        new ItemStack(Items.honeycomb, 3)));
                if (!player.inCreativeMode()) {
                    player.tryDamageHeldItem(DamageSource.generic, 1);
                }
                this.harvestHoney(world, x, y, z, hive, player);
            }
            world.playSound(x + 0.5D, y + 0.5D, z + 0.5D,
                    "futuremite:block.beehive.shear", 1.0F, 1.0F, false);
            return true;
        }
        return false;
    }

    private void harvestHoney(World world, int x, int y, int z, TileEntityBeehive hive, EntityPlayer player) {
        boolean smokey = hive.isSmokey();
        hive.harvestHoney();
        if (!smokey) {
            if (!hive.isEmpty()) {
                this.angerNearbyBees(world, x, y, z);
            }
            hive.releaseAll(player, true, true);
        }
        world.markBlockForUpdate(x, y, z);
    }

    @Override
    public void onBlockAboutToBeBroken(BlockBreakInfo info) {
        if (info.wasHarvestedByPlayer() && info.world != null && !info.world.isRemote
                && info.tile_entity instanceof TileEntityBeehive hive && info.wasSilkHarvested()) {
            hive.preserveBeesOnBlockBreak();
        } else if (info.wasHarvestedByPlayer() && info.world != null && !info.world.isRemote
                && info.tile_entity instanceof TileEntityBeehive hive) {
            EntityPlayer player = info.getResponsiblePlayer();
            hive.releaseAll(player, true, !hive.isSmokey());
            this.angerNearbyBees(info.world, info.x, info.y, info.z);
        }
        super.onBlockAboutToBeBroken(info);
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, int blockId, int metadata) {
        TileEntity tile = world.getBlockTileEntity(x, y, z);
        if (!world.isRemote && tile instanceof TileEntityBeehive hive && !hive.shouldPreserveBeesOnBlockBreak()) {
            hive.releaseAll(null, true, false);
        }
        super.breakBlock(world, x, y, z, blockId, metadata);
    }

    private void angerNearbyBees(World world, int x, int y, int z) {
        AxisAlignedBB bounds = AxisAlignedBB.getBoundingBox(x - 8.0D, y - 6.0D, z - 8.0D,
                x + 9.0D, y + 7.0D, z + 9.0D);
        List<?> bees = world.getEntitiesWithinAABB(EntityBee.class, bounds);
        List<?> players = world.getEntitiesWithinAABB(EntityPlayer.class, bounds);
        if (players.isEmpty()) {
            return;
        }
        for (Object value : bees) {
            if (value instanceof EntityBee bee && bee.getAttackTarget() == null) {
                EntityPlayer player = (EntityPlayer) players.get(world.rand.nextInt(players.size()));
                bee.setAngryTarget(player);
            }
        }
    }

    public static int getFrontSide(int metadata) {
        return switch (metadata & 3) {
            case 0 -> 2;
            case 1 -> 5;
            case 2 -> 3;
            default -> 4;
        };
    }

    public static int[] getSideOffset(int side) {
        return switch (side) {
            case 2 -> new int[]{0, 0, -1};
            case 3 -> new int[]{0, 0, 1};
            case 4 -> new int[]{-1, 0, 0};
            case 5 -> new int[]{1, 0, 0};
            default -> new int[]{0, 0, -1};
        };
    }

    public static Icon getHoneyDripHangIcon() {
        return honeyDripHangIcon;
    }

    public static Icon getHoneyDripFallIcon() {
        return honeyDripFallIcon;
    }

    public static Icon getHoneyDripLandIcon() {
        return honeyDripLandIcon;
    }
}
