package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.sound.BambooSounds;
import moddedmite.rustedironcore.api.event.Handlers;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockBreakInfo;
import net.minecraft.BlockConstants;
import net.minecraft.Entity;
import net.minecraft.IBlockAccess;
import net.minecraft.Icon;
import net.minecraft.IconRegister;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.minecraft.Raycast;
import net.minecraft.RaycastCollision;
import net.minecraft.Vec3;
import net.minecraft.World;

import java.util.Random;

/**
 * The vanilla 1.21 bamboo stalk contract expressed through MITE metadata.
 *
 * <p>Metadata layout is age (bit 0), leaves (bits 1-2), and stage (bit 3).
 * Leaves are a property of the stalk, not a separate placeable block.</p>
 */
public final class BlockBamboo extends Block {
    public static final int AGE_THIN = 0;
    public static final int AGE_THICK = 1;
    public static final int LEAVES_NONE = 0;
    public static final int LEAVES_SMALL = 1;
    public static final int LEAVES_LARGE = 2;
    public static final int STAGE_GROWING = 0;
    public static final int STAGE_DONE = 1;
    public static final int MAX_HEIGHT = 16;

    private static final double SMALL_MIN = 5.0D / 16.0D;
    private static final double SMALL_MAX = 11.0D / 16.0D;
    private static final double LARGE_MIN = 3.0D / 16.0D;
    private static final double LARGE_MAX = 13.0D / 16.0D;
    private static final double COLLISION_MIN = 6.5D / 16.0D;
    private static final double COLLISION_MAX = 9.5D / 16.0D;

    private Icon bambooIcon;

    public BlockBamboo(int blockId) {
        super(blockId, Material.plants,
                new BlockConstants().setNotAlwaysLegal().setNeverHidesAdjacentFaces());
        this.setTickRandomly(true);
        this.setStepSound(BambooSounds.BAMBOO);
        // Keep the translation key owned by Future-MITE.  Other MITE addons
        // also use the generic tile.bamboo key, which can otherwise override
        // this block's name (for example with "Golden Thunder Bamboo").
        this.setUnlocalizedName("futuremite.bamboo");
        this.setCushioning(0.8F);
        this.setBlockBoundsForAllThreads(COLLISION_MIN, 0.0D, COLLISION_MIN,
                COLLISION_MAX, 1.0D, COLLISION_MAX);
    }

    @Override
    public String getMetadataNotes() {
        return "Bit 1 is age, bits 2-3 are leaves (none/small/large), and bit 4 is growth stage";
    }

    @Override
    public boolean isValidMetadata(int metadata) {
        return metadata >= 0 && metadata < 16;
    }

    @Override
    public boolean isSolid(boolean[] isSolid, int metadata) {
        return false;
    }

    @Override
    public boolean isStandardFormCube(boolean[] isStandardFormCube, int metadata) {
        return false;
    }

    @Override
    public int getRenderType() {
        return 1;
    }

    @Override
    public int getRenderBlockPass() {
        // Bamboo uses the cutout layer in modern Minecraft. Keeping it in
        // MITE's translucent pass disables face culling and makes the
        // zero-thickness leaf planes depth-fight and flicker.
        return 0;
    }

    @Override
    public void setBlockBoundsBasedOnStateAndNeighbors(IBlockAccess blockAccess, int x, int y, int z) {
        setVisualBounds(getLeaves(blockAccess.getBlockMetadata(x, y, z)), false);
    }

    @Override
    public void setBlockBoundsForItemRender(int itemDamage) {
        setVisualBounds(LEAVES_NONE, false);
    }

    @Override
    public Object getCollisionBounds(World world, int x, int y, int z, Entity entity) {
        return AxisAlignedBB.getBoundingBoxFromPool(
                x + COLLISION_MIN, y, z + COLLISION_MIN,
                x + COLLISION_MAX, y + 1.0D, z + COLLISION_MAX);
    }

    /** MITE uses collision bounds for block raycasts; modern bamboo targets its outline shape. */
    @Override
    public RaycastCollision tryRaycastVsBlock(Raycast raycast, int x, int y, int z,
                                               Vec3 origin, Vec3 limit) {
        setBlockBoundsBasedOnStateAndNeighbors(raycast.getWorld(), x, y, z);
        return super.tryRaycastVsBlock(raycast, x, y, z, origin, limit, getBoundsFromPool());
    }

    @Override
    public int getMetadataForPlacement(World world, int x, int y, int z, ItemStack itemStack,
                                       Entity entity, net.minecraft.EnumFace face,
                                       float offsetX, float offsetY, float offsetZ) {
        if (world.getBlock(x, y - 1, z) == Blocks.bamboo.Sapling) {
            return pack(AGE_THIN, LEAVES_NONE, STAGE_GROWING);
        }
        if (world.getBlock(x, y - 1, z) == this
                && getAge(world.getBlockMetadata(x, y - 1, z)) == AGE_THICK) {
            return pack(AGE_THICK, LEAVES_NONE, STAGE_GROWING);
        }
        return pack(AGE_THIN, LEAVES_NONE, STAGE_GROWING);
    }

    @Override
    public boolean isLegalOn(int metadata, Block blockBelow, int blockBelowMetadata) {
        return blockBelow == this || blockBelow == Blocks.bamboo.Sapling
                || blockBelow == grass || blockBelow == dirt || blockBelow == sand || blockBelow == gravel
                || !Handlers.Plant.isFarmland(blockBelow, blockBelowMetadata)
                && Handlers.Plant.supportsPlainsPlants(blockBelow, blockBelowMetadata);
    }

    @Override
    public boolean isLegalAt(World world, int x, int y, int z, int metadata) {
        return super.isLegalAt(world, x, y, z, metadata)
                && getHeightBelow(world, x, y, z) + 1 <= MAX_HEIGHT;
    }

    @Override
    public boolean onNeighborBlockChange(World world, int x, int y, int z, int neighborBlockId) {
        if (!isLegalAt(world, x, y, z, world.getBlockMetadata(x, y, z))) {
            world.setBlockToAir(x, y, z);
            return true;
        }
        return super.onNeighborBlockChange(world, x, y, z, neighborBlockId);
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (world.isRemote || getStage(world.getBlockMetadata(x, y, z)) == STAGE_DONE
                || !world.isAirBlock(x, y + 1, z)
                || world.getBlockLightValue(x, y + 1, z) < 9
                || getHeightBelow(world, x, y, z) + 1 >= MAX_HEIGHT
                || random.nextInt(3) != 0) {
            return false;
        }

        growBamboo(world, x, y, z, random, getHeightBelow(world, x, y, z) + 1);
        return true;
    }

    protected void growBamboo(World world, int x, int y, int z, Random random, int height) {
        Block below = world.getBlock(x, y - 1, z);
        int belowMetadata = world.getBlockMetadata(x, y - 1, z);
        int belowTwoY = y - 2;
        Block belowTwo = world.getBlock(x, belowTwoY, z);
        int leaves = LEAVES_NONE;
        if (height >= 1) {
            if (below != this || getLeaves(belowMetadata) == LEAVES_NONE) {
                leaves = LEAVES_SMALL;
            } else {
                leaves = LEAVES_LARGE;
                world.setBlockMetadataWithNotify(x, y - 1, z,
                        withLeaves(belowMetadata, LEAVES_SMALL), 3);
                if (belowTwo == this) {
                    world.setBlockMetadataWithNotify(x, belowTwoY, z,
                            withLeaves(world.getBlockMetadata(x, belowTwoY, z), LEAVES_NONE), 3);
                }
            }
        }

        int age = getAge(world.getBlockMetadata(x, y, z)) != AGE_THICK && belowTwo != this
                ? AGE_THIN : AGE_THICK;
        int stage = (height >= 11 && height != 15 && random.nextFloat() < 0.25F) || height == 15
                ? STAGE_DONE : STAGE_GROWING;
        world.setBlock(x, y + 1, z, this.blockID);
        world.setBlockMetadataWithNotify(x, y + 1, z, pack(age, leaves, stage), 3);
    }

    /** Break the whole upper stalk, matching modern bamboo behavior. */
    @Override
    public void onBlockAboutToBeBroken(BlockBreakInfo info) {
        int y = info.y + 1;
        while (info.world.getBlock(info.x, y, info.z) == this) {
            info.world.destroyBlock(new BlockBreakInfo(info.world, info.x, y, info.z), true);
            y++;
        }
    }

    public int dropBlockAsEntityItem(BlockBreakInfo info) {
        return dropBlockAsEntityItem(info, Items.bamboo);
    }

    @Override
    public boolean canBeCarried() {
        return false;
    }

    @Override
    public int idPicked(World world, int x, int y, int z) {
        return Items.bamboo.itemID;
    }

    @Override
    public void registerIcons(IconRegister iconRegister) {
        this.bambooIcon = iconRegister.registerIcon("futuremite:bamboo_stalk");
    }

    @Override
    public Icon getIcon(int side, int metadata) {
        return this.bambooIcon;
    }

    public static int pack(int age, int leaves, int stage) {
        return (age & 1) | ((leaves & 3) << 1) | ((stage & 1) << 3);
    }

    public static int getAge(int metadata) {
        return metadata & 1;
    }

    public static int getLeaves(int metadata) {
        return (metadata >> 1) & 3;
    }

    public static int getStage(int metadata) {
        return (metadata >> 3) & 1;
    }

    public static int withLeaves(int metadata, int leaves) {
        return (metadata & ~6) | ((leaves & 3) << 1);
    }

    private static int getHeightBelow(World world, int x, int y, int z) {
        int height = 0;
        while (height < MAX_HEIGHT && world.getBlock(x, y - height - 1, z) == Blocks.bamboo.Bamboo) {
            height++;
        }
        return height;
    }

    private void setVisualBounds(int leaves, boolean allThreads) {
        double min = leaves == LEAVES_LARGE ? LARGE_MIN : SMALL_MIN;
        double max = leaves == LEAVES_LARGE ? LARGE_MAX : SMALL_MAX;
        if (allThreads) {
            setBlockBoundsForAllThreads(min, 0.0D, min, max, 1.0D, max);
        } else {
            setBlockBoundsForCurrentThread(min, 0.0D, min, max, 1.0D, max);
        }
    }
}

