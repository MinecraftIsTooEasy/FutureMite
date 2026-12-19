package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.blocks.BlockGlowBerryVine;
import com.github.fly6ird.futuremite.blocks.BlockSweetBerry;
import com.github.fly6ird.futuremite.misc.EnumParticles;
import com.github.fly6ird.futuremite.tileentities.TileEntityBeehive;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.BlockFlower;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityAIAttackOnCollide;
import net.minecraft.EntityAgeable;
import net.minecraft.EntityAnimal;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.EntityXPOrb;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;

import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public final class EntityBee extends EntityAnimal {
    private static final int DATA_FLAGS = 18;
    private static final int FLAG_ROLLING = 2;
    private static final int FLAG_HAS_STUNG = 4;
    private static final int FLAG_HAS_NECTAR = 8;
    private static final int FLAG_ANGRY = 1;
    private static final int POLLINATION_TICKS = 400;
    private static final int MAX_CROPS_GROWN = 10;
    private static final int MAX_HIVE_TRAVEL_TICKS = 600;
    private static final int MAX_BLACKLISTED_HIVES = 3;

    private int hiveX;
    private int hiveY;
    private int hiveZ;
    private boolean hasHive;
    private int flowerX;
    private int flowerY;
    private int flowerZ;
    private boolean hasFlower;
    private boolean hasSavedFlower;
    private int ticksWithoutNectar;
    private int stayOutOfHiveTicks;
    private int hiveSearchCooldown;
    private int flowerSearchCooldown;
    private int pollinatingTicks;
    private int successfulPollinatingTicks;
    private int lastPollinateSoundTicks;
    private int cropsGrownSincePollination;
    private int stingTicks;
    private int underwaterTicks;
    private int angerTicks;
    private UUID angerTarget;
    private int wanderTicks;
    private int hiveTravelTicks;
    private int hiveTicksStuck;
    private double lastHiveDistanceSq = Double.MAX_VALUE;
    private int knownFlowerTravelTicks;
    private EntityBee breedingMate;
    private int breedingTicks;
    private final List<Long> blacklistedHives = new ArrayList<>();
    private double flightTargetX;
    private double flightTargetY;
    private double flightTargetZ;
    private boolean hasFlightTarget;
    private float rollAmount;
    private float previousRollAmount;
    private boolean pollinating;

    public EntityBee(World world) {
        super(world);
        this.setSize(0.7F, 0.6F);
        this.tasks.addTask(0, new EntityAIAttackOnCollide(this, 1.4D, true));
        this.hiveSearchCooldown = 0;
        this.flowerSearchCooldown = 20 + this.rand.nextInt(41);
        this.func_110163_bv();
    }

    public EntityBee(World world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_FLAGS, (byte) 0);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(10.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setAttribute(0.3D);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setAttribute(2.0D);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setAttribute(48.0D);
    }

    @Override
    protected void updateAITasks() {
        super.updateAITasks();
        if (this.worldObj.isRemote) {
            return;
        }

        if (this.stayOutOfHiveTicks > 0) {
            this.stayOutOfHiveTicks--;
        }
        if (this.hiveSearchCooldown > 0) {
            this.hiveSearchCooldown--;
        }
        if (this.flowerSearchCooldown > 0) {
            this.flowerSearchCooldown--;
        }
        if (this.angerTicks > 0) {
            this.angerTicks--;
            if (this.angerTicks == 0) {
                this.angerTarget = null;
                this.setAttackTarget(null);
                this.setBeeFlag(FLAG_ANGRY, false);
            } else if (this.getAttackTarget() == null && this.angerTarget != null
                    && this.ticksExisted % 20 == 0) {
                this.restoreAngerTarget();
            }
        }

        if (!this.hasNectar()) {
            this.ticksWithoutNectar++;
        }
        if (this.hasStung() && ++this.stingTicks % 5 == 0
                && this.rand.nextInt(Math.max(1, 1200 - this.stingTicks)) == 0) {
            this.attackEntityFrom(new Damage(DamageSource.generic, this.getHealth()));
        }
        if (this.isInWater()) {
            this.underwaterTicks++;
            if (this.underwaterTicks > 20) {
                this.attackEntityFrom(new Damage(DamageSource.drown, 1.0F));
            }
        } else {
            this.underwaterTicks = 0;
        }

        this.tickCropPollination();
        this.updateFlightBehavior();
    }

    private void updateFlightBehavior() {
        EntityLivingBase target = this.getAttackTarget();
        if (this.isAngry() && !this.hasStung() && target != null && target.isEntityAlive()) {
            this.setFlightTarget(target.posX, target.posY + target.height * 0.5D, target.posZ);
            this.steerToFlightTarget(0.11D);
            this.setBeeFlag(FLAG_ROLLING, this.getDistanceSqToEntity(target) < 4.0D);
            return;
        }
        this.setBeeFlag(FLAG_ROLLING, false);

        if (!this.isHiveValid() && this.hasHive) {
            this.dropHive(false);
        }

        if (this.wantsToEnterHive()) {
            if (!this.hasHive && this.hiveSearchCooldown == 0) {
                this.findHive();
                this.hiveSearchCooldown = 200;
            }
            if (this.hasHive) {
                TileEntityBeehive hive = this.getHiveTile();
                if (hive == null || hive.isFull() || hive.isFireNearby()) {
                    this.dropHive(hive != null && (hive.isFull() || hive.isFireNearby()));
                } else {
                    this.hiveTravelTicks++;
                    double hiveDistance = this.getDistanceSq(this.hiveX + 0.5D,
                            this.hiveY + 0.5D, this.hiveZ + 0.5D);
                    if (hiveDistance + 0.01D < this.lastHiveDistanceSq) {
                        this.hiveTicksStuck = 0;
                        this.lastHiveDistanceSq = hiveDistance;
                    } else if (++this.hiveTicksStuck > 60) {
                        this.dropHive(true);
                        return;
                    }
                    if (this.hiveTravelTicks > MAX_HIVE_TRAVEL_TICKS) {
                        this.dropHive(true);
                        return;
                    }

                    int facing = hive.getFacingSide();
                    double dx = facing == 4 ? -1.25D : facing == 5 ? 1.25D : 0.0D;
                    double dz = facing == 2 ? -1.25D : facing == 3 ? 1.25D : 0.0D;
                    this.setFlightTarget(this.hiveX + 0.5D + dx, this.hiveY + 0.55D, this.hiveZ + 0.5D + dz);
                    this.steerToFlightTarget(0.085D);
                    if (hiveDistance < 4.0D && !hive.addOccupant(this)) {
                        this.dropHive(true);
                    }
                    return;
                }
            }
        }

        if (this.isAngry() || this.hasNectar() || this.worldObj.isPrecipitating(true)) {
            this.cancelPollinating();
            this.wanderNearHome();
            return;
        }

        if (this.tickBreeding() || this.followTemptingPlayer() || this.followParent()) {
            return;
        }

        if (!this.updatePollination()) {
            this.wanderNearHome();
        }

    }

    private boolean updatePollination() {
        if (this.hasFlower && !this.isFlowerValid(this.flowerX, this.flowerY, this.flowerZ)) {
            this.hasFlower = false;
            this.hasSavedFlower = false;
            this.stopPollinating();
        }
        if (this.hasFlower && this.ticksWithoutNectar <= 2400
                && this.getDistanceSq(this.flowerX + 0.5D, this.flowerY + 0.5D,
                this.flowerZ + 0.5D) > 25.0D) {
            this.hasFlower = false;
        }
        if (!this.hasFlower && this.flowerSearchCooldown == 0) {
            this.findFlower();
            this.flowerSearchCooldown = this.hasFlower ? 200 : 20 + this.rand.nextInt(41);
        }
        if (!this.hasFlower && this.ticksWithoutNectar > 2400 && this.hasSavedFlower
                && this.isFlowerValid(this.flowerX, this.flowerY, this.flowerZ)) {
            this.hasFlower = true;
        }
        if (!this.hasFlower) {
            this.knownFlowerTravelTicks = 0;
            return false;
        }

        double flowerXCenter = this.flowerX + 0.5D;
        double flowerYCenter = this.flowerY + 0.6D;
        double flowerZCenter = this.flowerZ + 0.5D;
        double flowerDistance = this.getDistanceSq(flowerXCenter, flowerYCenter, flowerZCenter);
        if (this.ticksWithoutNectar > 2400 && flowerDistance > 25.0D
                && ++this.knownFlowerTravelTicks > 600) {
            this.hasFlower = false;
            this.hasSavedFlower = false;
            this.knownFlowerTravelTicks = 0;
            this.flowerSearchCooldown = 20 + this.rand.nextInt(41);
            return false;
        }
        if (flowerDistance <= 25.0D) {
            this.knownFlowerTravelTicks = 0;
        }

        if (!this.pollinating) {
            this.pollinating = true;
            this.pollinatingTicks = 0;
            this.successfulPollinatingTicks = 0;
            this.lastPollinateSoundTicks = 0;
            this.ticksWithoutNectar = 0;
            this.setFlightTarget(flowerXCenter, flowerYCenter, flowerZCenter);
        }
        this.pollinatingTicks++;
        if (this.pollinatingTicks > 600) {
            this.hasFlower = false;
            this.hasSavedFlower = false;
            this.stopPollinating();
            return false;
        }

        if (this.getDistanceSq(flowerXCenter, flowerYCenter, flowerZCenter) > 1.0D) {
            this.setFlightTarget(flowerXCenter, flowerYCenter, flowerZCenter);
            this.steerToFlightTarget(0.07D);
            return true;
        }

        if (!this.hasFlightTarget) {
            this.setFlightTarget(flowerXCenter, flowerYCenter, flowerZCenter);
        }
        double distanceToHoverPosition = this.getDistanceSq(this.flightTargetX, this.flightTargetY,
                this.flightTargetZ);
        if (distanceToHoverPosition <= 0.01D && this.rand.nextInt(25) == 0) {
            this.setFlightTarget(flowerXCenter + this.getPollinationOffset(), flowerYCenter,
                    flowerZCenter + this.getPollinationOffset());
        }
        this.successfulPollinatingTicks++;
        if (this.rand.nextFloat() < 0.05F
                && this.successfulPollinatingTicks > this.lastPollinateSoundTicks + 60) {
            this.lastPollinateSoundTicks = this.successfulPollinatingTicks;
            this.playSound("futuremite:mob.bee.pollinate", 1.0F, 1.0F);
        }
        if (this.successfulPollinatingTicks > POLLINATION_TICKS && this.rand.nextFloat() < 0.2F) {
            this.stopPollinating();
            return true;
        }
        this.steerToFlightTarget(0.07D);
        return true;
    }

    private void stopPollinating() {
        if (this.successfulPollinatingTicks > POLLINATION_TICKS) {
            this.setHasNectar(true);
        }
        this.pollinating = false;
        this.pollinatingTicks = 0;
        this.successfulPollinatingTicks = 0;
        this.flowerSearchCooldown = 200;
    }

    private void cancelPollinating() {
        this.stopPollinating();
    }

    private float getPollinationOffset() {
        return (this.rand.nextFloat() * 2.0F - 1.0F) * 0.33333334F;
    }

    private void findFlower() {
        this.hasFlower = false;
        int centerX = MathHelper.floor_double(this.posX);
        int centerY = MathHelper.floor_double(this.posY);
        int centerZ = MathHelper.floor_double(this.posZ);
        for (int verticalOffset = 0; verticalOffset <= 5;
             verticalOffset = verticalOffset > 0 ? -verticalOffset : 1 - verticalOffset) {
            for (int radius = 0; radius < 5; radius++) {
                for (int offsetX = 0; offsetX <= radius;
                     offsetX = offsetX > 0 ? -offsetX : 1 - offsetX) {
                    int firstOffsetZ = offsetX < radius && offsetX > -radius ? radius : 0;
                    for (int offsetZ = firstOffsetZ; offsetZ <= radius;
                         offsetZ = offsetZ > 0 ? -offsetZ : 1 - offsetZ) {
                        int x = centerX + offsetX;
                        int y = centerY + verticalOffset - 1;
                        int z = centerZ + offsetZ;
                        double dx = x - centerX;
                        double dy = y - centerY;
                        double dz = z - centerZ;
                        if (dx * dx + dy * dy + dz * dz < 25.0D
                                && isFlowerBlock(this.worldObj.getBlock(x, y, z))) {
                            this.setSavedFlowerPos(x, y, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    private void findHive() {
        this.hasHive = false;
        int centerX = MathHelper.floor_double(this.posX);
        int centerY = MathHelper.floor_double(this.posY);
        int centerZ = MathHelper.floor_double(this.posZ);
        double nearestDistance = 401.0D;
        double fallbackDistance = 401.0D;
        int[] fallbackHive = null;
        for (Object value : this.worldObj.loadedTileEntityList) {
            if (!(value instanceof TileEntityBeehive hive) || hive.isFull() || hive.isFireNearby()) {
                continue;
            }
            int x = hive.xCoord;
            int y = hive.yCoord;
            int z = hive.zCoord;
            if (Math.abs(x - centerX) > 20 || Math.abs(y - centerY) > 10
                    || Math.abs(z - centerZ) > 20
                    || !isBeehive(this.worldObj.getBlock(x, y, z))) {
                continue;
            }
            double dx = x + 0.5D - this.posX;
            double dy = y + 0.5D - this.posY;
            double dz = z + 0.5D - this.posZ;
            double distance = dx * dx + dy * dy + dz * dz;
            if (distance >= 401.0D) {
                continue;
            }
            if (distance < fallbackDistance) {
                fallbackDistance = distance;
                fallbackHive = new int[]{x, y, z};
            }
            if (distance < nearestDistance && !this.blacklistedHives.contains(packPosition(x, y, z))) {
                nearestDistance = distance;
                this.setHivePos(x, y, z);
            }
        }
        if (!this.hasHive && fallbackHive != null) {
            this.blacklistedHives.clear();
            this.setHivePos(fallbackHive[0], fallbackHive[1], fallbackHive[2]);
        }
    }

    private void dropHive(boolean blacklist) {
        if (blacklist && this.hasHive) {
            long position = packPosition(this.hiveX, this.hiveY, this.hiveZ);
            this.blacklistedHives.remove(position);
            this.blacklistedHives.add(position);
            while (this.blacklistedHives.size() > MAX_BLACKLISTED_HIVES) {
                this.blacklistedHives.remove(0);
            }
        }
        this.hasHive = false;
        this.hiveTravelTicks = 0;
        this.hiveTicksStuck = 0;
        this.lastHiveDistanceSq = Double.MAX_VALUE;
        this.hiveSearchCooldown = 200;
    }

    private static long packPosition(int x, int y, int z) {
        return ((long) x & 0x3FFFFFFL) << 38 | ((long) z & 0x3FFFFFFL) << 12 | (y & 0xFFFL);
    }

    private void wanderNearHome() {
        if (this.wanderTicks-- <= 0 || !this.hasFlightTarget) {
            this.wanderTicks = 40 + this.rand.nextInt(60);
            double originX = this.hasHive ? this.hiveX + 0.5D : this.posX;
            double originY = this.hasHive ? this.hiveY + 1.0D : this.posY;
            double originZ = this.hasHive ? this.hiveZ + 0.5D : this.posZ;
            this.setFlightTarget(originX + this.rand.nextInt(13) - 6,
                    originY + this.rand.nextInt(7) - 3,
                    originZ + this.rand.nextInt(13) - 6);
        }
        this.steerToFlightTarget(0.035D);
    }

    private void steerToFlightTarget(double speed) {
        if (!this.hasFlightTarget) {
            return;
        }
        double dx = this.flightTargetX - this.posX;
        double dy = this.flightTargetY - (this.posY + this.height * 0.5D);
        double dz = this.flightTargetZ - this.posZ;
        double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (distance < 0.2D) {
            this.motionX *= 0.75D;
            this.motionY *= 0.75D;
            this.motionZ *= 0.75D;
            return;
        }
        double acceleration = Math.min(speed, distance * 0.08D) / distance;
        this.motionX = this.motionX * 0.8D + dx * acceleration * 0.2D;
        this.motionY = this.motionY * 0.8D + dy * acceleration * 0.2D;
        this.motionZ = this.motionZ * 0.8D + dz * acceleration * 0.2D;
        this.rotationYaw = (float) (Math.atan2(this.motionZ, this.motionX) * 180.0D / Math.PI) - 90.0F;
        this.rotationYawHead = this.rotationYaw;
    }

    private void setFlightTarget(double x, double y, double z) {
        this.flightTargetX = x;
        this.flightTargetY = y;
        this.flightTargetZ = z;
        this.hasFlightTarget = true;
    }

    private boolean wantsToEnterHive() {
        if (this.stayOutOfHiveTicks > 0 || this.isAngry() || this.hasStung()
                || this.getAttackTarget() != null || this.pollinating) {
            return false;
        }
        TileEntityBeehive hive = this.getHiveTile();
        if (hive != null && hive.isFireNearby()) {
            return false;
        }
        return this.hasNectar() || this.ticksWithoutNectar > 3600
                || this.worldObj.isPrecipitating(true) || !this.worldObj.isDaytime();
    }

    private boolean isHiveValid() {
        if (!this.hasHive || this.getDistanceSq(this.hiveX + 0.5D, this.hiveY + 0.5D, this.hiveZ + 0.5D) > 1024.0D) {
            return false;
        }
        return isBeehive(this.worldObj.getBlock(this.hiveX, this.hiveY, this.hiveZ))
                && this.worldObj.getBlockTileEntity(this.hiveX, this.hiveY, this.hiveZ) instanceof TileEntityBeehive;
    }

    private TileEntityBeehive getHiveTile() {
        if (!this.hasHive) {
            return null;
        }
        return this.worldObj.getBlockTileEntity(this.hiveX, this.hiveY, this.hiveZ) instanceof TileEntityBeehive hive
                ? hive : null;
    }

    private static boolean isBeehive(Block block) {
        return block == Blocks.beeNest || block == Blocks.beehive;
    }

    private boolean isFlowerValid(int x, int y, int z) {
        return isFlowerBlock(this.worldObj.getBlock(x, y, z));
    }

    private static boolean isFlowerBlock(Block block) {
        return block instanceof BlockFlower || block == Blocks.allium || block == Blocks.azureBluet
                || block == Blocks.blueOrchid || block == Blocks.cornflower || block == Blocks.lilyOfTheValley
                || block == Blocks.orangeTulip || block == Blocks.oxeyeDaisy || block == Blocks.pinkTulip
                || block == Blocks.poppy || block == Blocks.redTulip || block == Blocks.sunflower
                || block == Blocks.torchflower || block == Blocks.whiteTulip || block == Blocks.witherRose
                || block == Blocks.peony || block == Blocks.lilac || block == Blocks.roseBush;
    }

    private void tickCropPollination() {
        if (!this.hasNectar() || this.cropsGrownSincePollination >= MAX_CROPS_GROWN
                || !this.isHiveValid() || this.rand.nextFloat() < 0.3F || this.rand.nextInt(30) != 0) {
            return;
        }
        int x = MathHelper.floor_double(this.posX);
        int y = MathHelper.floor_double(this.posY);
        int z = MathHelper.floor_double(this.posZ);
        for (int attempt = 0; attempt < 2; attempt++) {
            int cropY = y - 1 - attempt;
            Block crop = this.worldObj.getBlock(x, cropY, z);
            int metadata = this.worldObj.getBlockMetadata(x, cropY, z);
            boolean grew = false;
            if (crop == Block.crops || crop == Block.carrot || crop == Block.potato
                    || crop == Blocks.beetrootCrop) {
                grew = metadata < 7 && this.worldObj.setBlockMetadataWithNotify(x, cropY, z, metadata + 1, 2);
            } else if (crop == Block.melonStem || crop == Block.pumpkinStem) {
                grew = metadata < 7 && this.worldObj.setBlockMetadataWithNotify(x, cropY, z, metadata + 1, 2);
            } else if (crop == Blocks.sweetBerryBush) {
                grew = BlockSweetBerry.getBerryStage(metadata) < 7
                        && this.worldObj.setBlockMetadataWithNotify(x, cropY, z,
                        BlockSweetBerry.incrementBerryStage(metadata), 2);
            } else if (crop instanceof BlockGlowBerryVine vine) {
                grew = vine.growFromBee(this.worldObj, x, cropY, z);
            }
            if (grew) {
                this.worldObj.playAuxSFX(2011, x, cropY, z, 15);
                this.cropsGrownSincePollination++;
                if (this.cropsGrownSincePollination >= MAX_CROPS_GROWN) {
                    return;
                }
            }
        }
    }

    private boolean tickBreeding() {
        if (!this.isInLove() || this.getGrowingAge() != 0) {
            this.breedingMate = null;
            this.breedingTicks = 0;
            return false;
        }

        if (this.breedingMate == null || !this.breedingMate.isEntityAlive()
                || !this.canMateWith(this.breedingMate)) {
            this.breedingMate = null;
            this.breedingTicks = 0;
            AxisAlignedBB area = this.boundingBox.expand(8.0D, 8.0D, 8.0D);
            double closestDistance = Double.MAX_VALUE;
            for (Object value : this.worldObj.getEntitiesWithinAABB(EntityBee.class, area)) {
                if (!(value instanceof EntityBee mate) || !this.canMateWith(mate)) {
                    continue;
                }
                double distance = this.getDistanceSqToEntity(mate);
                if (distance < closestDistance) {
                    this.breedingMate = mate;
                    closestDistance = distance;
                }
            }
        }

        if (this.breedingMate == null) {
            return false;
        }

        this.setFlightTarget(this.breedingMate.posX, this.breedingMate.posY + this.breedingMate.height * 0.5D,
                this.breedingMate.posZ);
        this.steerToFlightTarget(0.3D);
        if (++this.breedingTicks < 60) {
            return true;
        }

        EntityBee mate = this.breedingMate;
        boolean closeEnough = this.getDistanceSqToEntity(mate) < 9.0D;
        this.breedingMate = null;
        this.breedingTicks = 0;
        if (!closeEnough) {
            return false;
        }

        EntityAgeable child = this.createChild(mate);
        if (child != null) {
            child.setGrowingAgeToNewborn();
            child.setPosition(this.posX, this.posY, this.posZ);
            this.worldObj.spawnEntityInWorld(child);
            this.worldObj.spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ,
                    this.rand.nextInt(7) + 1));
            this.setGrowingAgeAfterBreeding();
            mate.setGrowingAgeAfterBreeding();
            this.resetInLove();
            mate.resetInLove();
        }
        return true;
    }

    private boolean followTemptingPlayer() {
        if (this.isInLove() || this.hasStung()) {
            return false;
        }
        AxisAlignedBB area = this.boundingBox.expand(8.0D, 4.0D, 8.0D);
        EntityPlayer closestPlayer = null;
        double closestDistance = Double.MAX_VALUE;
        for (Object value : this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, area)) {
            if (!(value instanceof EntityPlayer player) || !this.isFoodItem(player.getHeldItemStack())) {
                continue;
            }
            double distance = this.getDistanceSqToEntity(player);
            if (distance < closestDistance) {
                closestPlayer = player;
                closestDistance = distance;
            }
        }
        if (closestPlayer == null) {
            return false;
        }
        this.setFlightTarget(closestPlayer.posX, closestPlayer.posY + closestPlayer.height * 0.5D,
                closestPlayer.posZ);
        this.steerToFlightTarget(0.05D);
        return true;
    }

    private boolean followParent() {
        if (this.getGrowingAge() >= 0) {
            return false;
        }
        AxisAlignedBB area = this.boundingBox.expand(8.0D, 4.0D, 8.0D);
        EntityBee closestParent = null;
        double closestDistance = Double.MAX_VALUE;
        for (Object value : this.worldObj.getEntitiesWithinAABB(EntityBee.class, area)) {
            if (!(value instanceof EntityBee bee) || bee == this || bee.getGrowingAge() < 0) {
                continue;
            }
            double distance = this.getDistanceSqToEntity(bee);
            if (distance < closestDistance) {
                closestParent = bee;
                closestDistance = distance;
            }
        }
        if (closestParent == null || closestDistance < 9.0D) {
            return false;
        }
        this.setFlightTarget(closestParent.posX, closestParent.posY + closestParent.height * 0.5D,
                closestParent.posZ);
        this.steerToFlightTarget(0.05D);
        return true;
    }

    public boolean hasNectar() {
        return this.getBeeFlag(FLAG_HAS_NECTAR);
    }

    public void setHasNectar(boolean value) {
        this.setBeeFlag(FLAG_HAS_NECTAR, value);
        if (value) {
            this.ticksWithoutNectar = 0;
        }
    }

    public boolean hasStung() {
        return this.getBeeFlag(FLAG_HAS_STUNG);
    }

    public boolean isAngry() {
        return this.getBeeFlag(FLAG_ANGRY);
    }

    public boolean isRolling() {
        return this.getBeeFlag(FLAG_ROLLING);
    }

    public boolean isFlying() {
        return !this.onGround;
    }

    public float getRollAmount(float partialTick) {
        return this.previousRollAmount + (this.rollAmount - this.previousRollAmount) * partialTick;
    }

    public void dropOffNectar() {
        this.setHasNectar(false);
        this.cropsGrownSincePollination = 0;
    }

    public void setHivePos(int x, int y, int z) {
        this.hiveX = x;
        this.hiveY = y;
        this.hiveZ = z;
        this.hasHive = true;
        this.hiveTravelTicks = 0;
        this.hiveTicksStuck = 0;
        this.lastHiveDistanceSq = Double.MAX_VALUE;
    }

    public void setSavedFlowerPos(int x, int y, int z) {
        this.flowerX = x;
        this.flowerY = y;
        this.flowerZ = z;
        this.hasFlower = true;
        this.hasSavedFlower = true;
    }

    public boolean hasSavedFlowerPos() {
        return this.hasSavedFlower;
    }

    public int getSavedFlowerX() {
        return this.flowerX;
    }

    public int getSavedFlowerY() {
        return this.flowerY;
    }

    public int getSavedFlowerZ() {
        return this.flowerZ;
    }

    public boolean hasHive() {
        return this.hasHive;
    }

    public int getHiveX() {
        return this.hiveX;
    }

    public int getHiveY() {
        return this.hiveY;
    }

    public int getHiveZ() {
        return this.hiveZ;
    }

    public void setStayOutOfHiveTicks(int ticks) {
        this.stayOutOfHiveTicks = ticks;
    }

    public void setAngryTarget(EntityLivingBase target) {
        if (target == null || this.hasStung()) {
            return;
        }
        this.setAttackTarget(target);
        this.angerTarget = target.getUniqueID();
        this.setBeeFlag(FLAG_ANGRY, true);
        this.angerTicks = 400 + this.rand.nextInt(381);
    }

    private void restoreAngerTarget() {
        for (Object entity : this.worldObj.getLoadedEntityList()) {
            if (entity instanceof EntityLivingBase living && living.isEntityAlive()
                    && this.angerTarget.equals(living.getUniqueID())) {
                this.setAttackTarget(living);
                this.setBeeFlag(FLAG_ANGRY, true);
                return;
            }
        }
    }

    private void setBeeFlag(int flag, boolean value) {
        byte flags = this.dataWatcher.getWatchableObjectByte(DATA_FLAGS);
        this.dataWatcher.updateObject(DATA_FLAGS, value ? (byte) (flags | flag) : (byte) (flags & ~flag));
    }

    private boolean getBeeFlag(int flag) {
        return (this.dataWatcher.getWatchableObjectByte(DATA_FLAGS) & flag) != 0;
    }

    @Override
    public void moveEntityWithHeading(float strafe, float forward) {
        if (this.isInWater()) {
            this.motionY += 0.01D;
            this.moveFlying(strafe, forward, 0.02F);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.8D;
            this.motionY *= 0.8D;
            this.motionZ *= 0.8D;
        } else if (this.handleLavaMovement()) {
            this.moveFlying(strafe, forward, 0.02F);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.5D;
            this.motionY *= 0.5D;
            this.motionZ *= 0.5D;
        } else {
            float drag = 0.91F;
            if (this.onGround) {
                drag = 0.54600006F;
                int blockId = this.worldObj.getBlockId(MathHelper.floor_double(this.posX),
                        MathHelper.floor_double(this.boundingBox.minY) - 1,
                        MathHelper.floor_double(this.posZ));
                if (blockId > 0) {
                    drag = Block.blocksList[blockId].slipperiness * 0.91F;
                }
            }

            float groundAcceleration = 0.16277136F / (drag * drag * drag);
            this.moveFlying(strafe, forward, this.onGround ? 0.1F * groundAcceleration : 0.02F);
            if (this.onGround) {
                drag = 0.54600006F;
                int blockId = this.worldObj.getBlockId(MathHelper.floor_double(this.posX),
                        MathHelper.floor_double(this.boundingBox.minY) - 1,
                        MathHelper.floor_double(this.posZ));
                if (blockId > 0) {
                    drag = Block.blocksList[blockId].slipperiness * 0.91F;
                }
            } else {
                drag = 0.91F;
            }

            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= drag;
            this.motionY *= drag;
            this.motionZ *= drag;
        }

        this.prevLimbSwingAmount = this.limbSwingAmount;
        double dx = this.posX - this.prevPosX;
        double dz = this.posZ - this.prevPosZ;
        float limbSwing = MathHelper.sqrt_double(dx * dx + dz * dz) * 4.0F;
        if (limbSwing > 1.0F) {
            limbSwing = 1.0F;
        }
        this.limbSwingAmount += (limbSwing - this.limbSwingAmount) * 0.4F;
        this.limbSwing += this.limbSwingAmount;
    }

    @Override
    public boolean isOnLadder() {
        return false;
    }

    @Override
    protected void fall(float distance) {
    }

    @Override
    protected void updateFallState(double y, boolean onGround) {
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.previousRollAmount = this.rollAmount;
        if (this.isRolling()) {
            this.rollAmount = Math.min(1.0F, this.rollAmount + 0.2F);
        } else {
            this.rollAmount = Math.max(0.0F, this.rollAmount - 0.24F);
        }
        if (!this.worldObj.isRemote || !this.hasNectar() || this.cropsGrownSincePollination >= MAX_CROPS_GROWN
                || this.rand.nextFloat() >= 0.05F) {
            return;
        }

        int count = this.rand.nextInt(2) + 1;
        for (int index = 0; index < count; index++) {
            this.worldObj.spawnParticle(EnumParticles.fallingNectar,
                    this.posX + this.rand.nextDouble() * 0.6D - 0.3D,
                    this.posY + this.height * 0.5D,
                    this.posZ + this.rand.nextDouble() * 0.6D - 0.3D,
                    0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public EntityDamageResult attackEntityFrom(Damage damage) {
        EntityDamageResult result = super.attackEntityFrom(damage);
        if (result != null && result.entityLostHealth() && !this.worldObj.isRemote
                && damage.getSource().getResponsibleEntity() instanceof EntityLivingBase attacker) {
            this.alertNearbyBees(attacker);
        }
        if (!this.worldObj.isRemote) {
            this.cancelPollinating();
        }
        return result;
    }

    private void alertNearbyBees(EntityLivingBase attacker) {
        AxisAlignedBB area = this.boundingBox.expand(8.0D, 6.0D, 8.0D);
        for (Object value : this.worldObj.getEntitiesWithinAABB(EntityBee.class, area)) {
            if (value instanceof EntityBee bee && bee.getAttackTarget() == null
                    && bee.canSeeEntity(attacker, true)) {
                bee.setAngryTarget(attacker);
            }
        }
        this.setAngryTarget(attacker);
    }

    @Override
    public EntityDamageResult attackEntityAsMob(Entity entity) {
        if (this.hasStung() || !(entity instanceof EntityLivingBase target)) {
            return null;
        }
        EntityDamageResult result = target.attackEntityFrom(
                new Damage(DamageSource.causeMobDamage(this), 2.0F));
        if (result != null && result.entityWasAffected()) {
            if (this.worldObj.difficultySetting == 2) {
                target.addPotionEffect(new PotionEffect(Potion.poison.id, 200, 0));
            } else if (this.worldObj.difficultySetting >= 3) {
                target.addPotionEffect(new PotionEffect(Potion.poison.id, 360, 0));
            }
            this.setBeeFlag(FLAG_HAS_STUNG, true);
            this.setBeeFlag(FLAG_ANGRY, false);
            this.angerTicks = 0;
            this.angerTarget = null;
            this.setAttackTarget(null);
            this.playSound("futuremite:mob.bee.sting", 1.0F, 1.0F);
        }
        return result;
    }

    @Override
    protected String getLivingSound() {
        return null;
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:mob.bee.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:mob.bee.death";
    }

    @Override
    protected float getSoundVolume(String sound) {
        return 0.4F;
    }

    @Override
    protected void playStepSound(int x, int y, int z, int blockId) {
    }

    @Override
    public boolean isFoodItem(ItemStack stack) {
        if (stack == null) {
            return false;
        }
        return stack.itemID == Item.getItem(Block.plantYellow).itemID
                || stack.itemID == Item.getItem(Block.plantRed).itemID
                || isFlowerItem(stack.itemID);
    }

    private static boolean isFlowerItem(int itemId) {
        for (Block flower : new Block[]{Blocks.allium, Blocks.azureBluet, Blocks.blueOrchid, Blocks.cornflower,
                Blocks.lilyOfTheValley, Blocks.orangeTulip, Blocks.oxeyeDaisy, Blocks.pinkTulip, Blocks.poppy,
                Blocks.redTulip, Blocks.sunflower, Blocks.torchflower, Blocks.whiteTulip, Blocks.witherRose,
                Blocks.peony, Blocks.lilac, Blocks.roseBush}) {
            if (Item.getItem(flower).itemID == itemId) {
                return true;
            }
        }
        return false;
    }

    @Override
    public EntityAgeable createChild(EntityAgeable mate) {
        EntityBee child = new EntityBee(this.worldObj);
        if (this.hasHive) {
            child.setHivePos(this.hiveX, this.hiveY, this.hiveZ);
        } else if (mate instanceof EntityBee bee && bee.hasHive) {
            child.setHivePos(bee.hiveX, bee.hiveY, bee.hiveZ);
        }
        return child;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setBoolean("HasNectar", this.hasNectar());
        nbt.setBoolean("HasStung", this.hasStung());
        nbt.setInteger("TicksSincePollination", this.ticksWithoutNectar);
        nbt.setInteger("StayOutOfHiveTicks", this.stayOutOfHiveTicks);
        nbt.setInteger("CropsGrownSincePollination", this.cropsGrownSincePollination);
        nbt.setInteger("AngerTicks", this.angerTicks);
        nbt.setBoolean("Angry", this.isAngry());
        if (this.angerTarget != null) {
            nbt.setLong("AngerTargetMost", this.angerTarget.getMostSignificantBits());
            nbt.setLong("AngerTargetLeast", this.angerTarget.getLeastSignificantBits());
        }
        if (this.hasHive) {
            nbt.setInteger("HiveX", this.hiveX);
            nbt.setInteger("HiveY", this.hiveY);
            nbt.setInteger("HiveZ", this.hiveZ);
        }
        if (this.hasSavedFlower) {
            nbt.setInteger("FlowerX", this.flowerX);
            nbt.setInteger("FlowerY", this.flowerY);
            nbt.setInteger("FlowerZ", this.flowerZ);
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.setHasNectar(nbt.getBoolean("HasNectar"));
        this.setBeeFlag(FLAG_HAS_STUNG, nbt.getBoolean("HasStung"));
        this.ticksWithoutNectar = nbt.getInteger("TicksSincePollination");
        this.stayOutOfHiveTicks = nbt.getInteger("StayOutOfHiveTicks");
        this.cropsGrownSincePollination = nbt.getInteger("CropsGrownSincePollination");
        this.angerTicks = nbt.getInteger("AngerTicks");
        this.setBeeFlag(FLAG_ANGRY, nbt.getBoolean("Angry"));
        this.angerTarget = nbt.hasKey("AngerTargetMost") && nbt.hasKey("AngerTargetLeast")
                ? new UUID(nbt.getLong("AngerTargetMost"), nbt.getLong("AngerTargetLeast")) : null;
        if (this.angerTicks <= 0) {
            this.angerTarget = null;
            this.setBeeFlag(FLAG_ANGRY, false);
        }
        this.hasHive = false;
        this.hasFlower = false;
        this.hasSavedFlower = false;
        if (nbt.hasKey("HiveX")) {
            this.setHivePos(nbt.getInteger("HiveX"), nbt.getInteger("HiveY"), nbt.getInteger("HiveZ"));
        }
        if (nbt.hasKey("FlowerX")) {
            this.flowerX = nbt.getInteger("FlowerX");
            this.flowerY = nbt.getInteger("FlowerY");
            this.flowerZ = nbt.getInteger("FlowerZ");
            this.hasFlower = true;
            this.hasSavedFlower = true;
        }
    }
}
