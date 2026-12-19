package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.misc.EnumParticles;
import com.github.fly6ird.futuremite.network.packets.S2CShulkerBulletParticles;
import com.github.fly6ird.futuremite.potion.FutureMITEPotions;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EnumFacing;
import net.minecraft.IProjectile;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.PotionEffect;
import net.minecraft.RaycastCollision;
import net.minecraft.World;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Vanilla 1.20.1 tracking, collision and effects, bridged to MITE's projectile API. */
public class EntityShulkerBullet extends Entity implements IProjectile {

    private static final int OWNER_ID = 2;
    private static final int TARGET_ID = 3;
    private EntityLivingBase owner;
    private Entity target;
    private EnumFacing direction;
    private int steps;
    private double targetDeltaX;
    private double targetDeltaY;
    private double targetDeltaZ;
    private UUID ownerUniqueId;
    private UUID targetUniqueId;
    private boolean leftOwner;

    @Override
    public void setThrowableHeading(double x, double y, double z, float speed, float inaccuracy) {
        double length = Math.sqrt(x * x + y * y + z * z);
        if (length == 0) {
            return;
        }
        motionX = (x / length + rand.nextGaussian() * 0.0075D * inaccuracy) * speed;
        motionY = (y / length + rand.nextGaussian() * 0.0075D * inaccuracy) * speed;
        motionZ = (z / length + rand.nextGaussian() * 0.0075D * inaccuracy) * speed;
        ShulkerProjectileHelper.rotateTowardsMovement(this, 1.0F);
    }

    public EntityShulkerBullet(World worldIn) {
        super(worldIn);
        this.setSize(0.3125f, 0.3125f);
        this.noClip = true;
    }

    public EntityShulkerBullet(World worldIn, double x, double y, double z, double motionXIn, double motionYIn, double motionZIn) {
        this(worldIn);
        this.setLocationAndAngles(x, y, z, this.rotationYaw, this.rotationPitch);
        this.motionX = motionXIn;
        this.motionY = motionYIn;
        this.motionZ = motionZIn;
    }

    public EntityShulkerBullet(World worldIn, EntityLivingBase ownerIn, Entity targetIn, EnumFacing excludedAxis) {
        this(worldIn);
        this.owner = ownerIn;
        BlockPos blockpos = new BlockPos(ownerIn);
        double d0 = (double)blockpos.getX() + 0.5;
        double d1 = (double)blockpos.getY() + 0.5;
        double d2 = (double)blockpos.getZ() + 0.5;
        this.setLocationAndAngles(d0, d1, d2, this.rotationYaw, this.rotationPitch);
        this.target = targetIn;
        this.direction = EnumFacing.UP;
        this.selectNextMoveDirection(excludedAxis);
        this.getDataWatcher().updateObject(OWNER_ID, this.owner.entityId);
        this.getDataWatcher().updateObject(TARGET_ID, this.target.entityId);
    }

    @Override
    protected void entityInit() {
        this.getDataWatcher().addObject(OWNER_ID, -1);
        this.getDataWatcher().addObject(TARGET_ID, -1);
    }

    private void firstTick() {
        Entity entity;
        if (this.getDataWatcher().getWatchableObjectInt(OWNER_ID) > -1 && this.owner == null && (entity = this.worldObj.getEntityByID(this.getDataWatcher().getWatchableObjectInt(OWNER_ID))) instanceof EntityLivingBase) {
            this.owner = (EntityLivingBase)entity;
        }
        if (this.getDataWatcher().getWatchableObjectInt(TARGET_ID) > -1 && this.target == null && (entity = this.worldObj.getEntityByID(this.getDataWatcher().getWatchableObjectInt(TARGET_ID))) != null) {
            this.target = entity;
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {
        if (this.owner != null) {
            BlockPos blockpos = new BlockPos(this.owner);
            NBTTagCompound nbttagcompound = ShulkerProjectileHelper.createUUIDTag(this.owner.getUniqueID());
            nbttagcompound.setInteger("X", blockpos.getX());
            nbttagcompound.setInteger("Y", blockpos.getY());
            nbttagcompound.setInteger("Z", blockpos.getZ());
            compound.setTag("Owner", nbttagcompound);
        }
        if (this.target != null) {
            BlockPos blockpos1 = new BlockPos(this.target);
            NBTTagCompound nbttagcompound1 = ShulkerProjectileHelper.createUUIDTag(this.target.getUniqueID());
            nbttagcompound1.setInteger("X", blockpos1.getX());
            nbttagcompound1.setInteger("Y", blockpos1.getY());
            nbttagcompound1.setInteger("Z", blockpos1.getZ());
            compound.setTag("Target", nbttagcompound1);
        }
        if (this.direction != null) {
            compound.setInteger("Dir", this.direction.ordinal());
        }
        compound.setInteger("Steps", this.steps);
        compound.setDouble("TXD", this.targetDeltaX);
        compound.setDouble("TYD", this.targetDeltaY);
        compound.setDouble("TZD", this.targetDeltaZ);
        compound.setBoolean("LeftOwner", leftOwner);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        this.steps = compound.getInteger("Steps");
        this.targetDeltaX = compound.getDouble("TXD");
        this.targetDeltaY = compound.getDouble("TYD");
        this.targetDeltaZ = compound.getDouble("TZD");
        if (compound.hasKey("Dir")) {
            this.direction = EnumFacing.getFront(compound.getInteger("Dir"));
        }
        if (compound.hasKey("Owner")) {
            NBTTagCompound nbttagcompound = compound.getCompoundTag("Owner");
            this.ownerUniqueId = ShulkerProjectileHelper.getUUIDFromTag(nbttagcompound);
        }
        if (compound.hasKey("Target")) {
            NBTTagCompound nbttagcompound1 = compound.getCompoundTag("Target");
            this.targetUniqueId = ShulkerProjectileHelper.getUUIDFromTag(nbttagcompound1);
        }
        leftOwner = compound.getBoolean("LeftOwner");
    }

    private void setDirection(EnumFacing directionIn) {
        this.direction = directionIn;
    }

    private void selectNextMoveDirection(EnumFacing excludedAxis) {
        BlockPos blockpos;
        double d0 = 0.5;
        if (this.target == null) {
            blockpos = new BlockPos(this).down();
        } else {
            d0 = (double)this.target.height * 0.5;
            blockpos = new BlockPos(this.target.posX, this.target.posY + d0, this.target.posZ);
        }
        double d1 = (double)blockpos.getX() + 0.5;
        double d2 = (double)blockpos.getY() + d0;
        double d3 = (double)blockpos.getZ() + 0.5;
        EnumFacing enumfacing = null;
        // Vanilla tests distance to the block CENTER, not its minimum corner.
        double centerX = blockpos.getX() + 0.5D - posX;
        double centerY = blockpos.getY() + 0.5D - posY;
        double centerZ = blockpos.getZ() + 0.5D - posZ;
        if (centerX * centerX + centerY * centerY + centerZ * centerZ >= 4.0D) {
            BlockPos blockpos1 = new BlockPos(this);
            List<EnumFacing> list = new ArrayList<>();
            // EnumFacing has no Axis type in MITE; a nonzero component identifies the excluded axis.
            if (excludedAxis == null || excludedAxis.getFrontOffsetX() == 0) {
                if (blockpos1.getX() < blockpos.getX() && this.worldObj.isAirBlock(blockpos1.east().getX(), blockpos1.getY(), blockpos1.getZ())) {
                    list.add(EnumFacing.EAST);
                } else if (blockpos1.getX() > blockpos.getX() && this.worldObj.isAirBlock(blockpos1.west().getX(), blockpos1.getY(), blockpos1.getZ())) {
                    list.add(EnumFacing.WEST);
                }
            }
            if (excludedAxis == null || excludedAxis.getFrontOffsetY() == 0) {
                if (blockpos1.getY() < blockpos.getY() && this.worldObj.isAirBlock(blockpos1.getX(), blockpos1.up().getY(), blockpos1.getZ())) {
                    list.add(EnumFacing.UP);
                } else if (blockpos1.getY() > blockpos.getY() && this.worldObj.isAirBlock(blockpos1.getX(), blockpos1.down().getY(), blockpos1.getZ())) {
                    list.add(EnumFacing.DOWN);
                }
            }
            if (excludedAxis == null || excludedAxis.getFrontOffsetZ() == 0) {
                if (blockpos1.getZ() < blockpos.getZ() && this.worldObj.isAirBlock(blockpos1.getX(), blockpos1.getY(), blockpos1.south().getZ())) {
                    list.add(EnumFacing.SOUTH);
                } else if (blockpos1.getZ() > blockpos.getZ() && this.worldObj.isAirBlock(blockpos1.getX(), blockpos1.getY(), blockpos1.north().getZ())) {
                    list.add(EnumFacing.NORTH);
                }
            }
            enumfacing = EnumFacing.getFront(this.rand.nextInt(6));
            if (list.isEmpty()) {
                for (int i = 5; !this.worldObj.isAirBlock(blockpos1.getX() + enumfacing.getFrontOffsetX(), blockpos1.getY() + enumfacing.getFrontOffsetY(), blockpos1.getZ() + enumfacing.getFrontOffsetZ()) && i > 0; --i) {
                    enumfacing = EnumFacing.getFront(this.rand.nextInt(6));
                }
            } else {
                enumfacing = list.get(this.rand.nextInt(list.size()));
            }
            d1 = this.posX + (double)enumfacing.getFrontOffsetX();
            d2 = this.posY + (double)enumfacing.getFrontOffsetY();
            d3 = this.posZ + (double)enumfacing.getFrontOffsetZ();
        }
        this.setDirection(enumfacing);
        double d6 = d1 - this.posX;
        double d7 = d2 - this.posY;
        double d4 = d3 - this.posZ;
        double d5 = Math.sqrt(d6 * d6 + d7 * d7 + d4 * d4);
        if (d5 == 0.0) {
            this.targetDeltaX = 0.0;
            this.targetDeltaY = 0.0;
            this.targetDeltaZ = 0.0;
        } else {
            this.targetDeltaX = d6 / d5 * 0.15;
            this.targetDeltaY = d7 / d5 * 0.15;
            this.targetDeltaZ = d4 / d5 * 0.15;
        }
        this.isAirBorne = true;
        this.steps = 10 + this.rand.nextInt(5) * 10;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            if (this.target == null && this.targetUniqueId != null) {
                this.target = ShulkerProjectileHelper.findLoadedEntity(worldObj, targetUniqueId);
                this.targetUniqueId = null;
            }
            if (this.owner == null && this.ownerUniqueId != null) {
                Entity loadedOwner = ShulkerProjectileHelper.findLoadedEntity(worldObj, ownerUniqueId);
                if (loadedOwner instanceof EntityLivingBase livingOwner) {
                    owner = livingOwner;
                    ownerUniqueId = null;
                }
            }
            if (!leftOwner) {
                leftOwner = checkLeftOwner();
            }
            if (this.worldObj.difficultySetting == 0) {
                setDead();
                return;
            }
            if (this.target == null || !this.target.isEntityAlive()) {
                this.motionY -= 0.04;
            } else {
                this.targetDeltaX = MathHelper.clamp_double(this.targetDeltaX * 1.025, -1.0, 1.0);
                this.targetDeltaY = MathHelper.clamp_double(this.targetDeltaY * 1.025, -1.0, 1.0);
                this.targetDeltaZ = MathHelper.clamp_double(this.targetDeltaZ * 1.025, -1.0, 1.0);
                this.motionX += (this.targetDeltaX - this.motionX) * 0.2;
                this.motionY += (this.targetDeltaY - this.motionY) * 0.2;
                this.motionZ += (this.targetDeltaZ - this.motionZ) * 0.2;
            }
        }
        if (this.ticksExisted == 1 && this.worldObj.isRemote) {
            this.firstTick();
        }
        if (!worldObj.isRemote) {
            RaycastCollision collision = ShulkerProjectileHelper.forwardsRaycast(this, this::canHitEntity);
            if (collision != null) {
                this.bulletHit(collision);
                return;
            }
        }
        this.setPosition(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
        ShulkerProjectileHelper.rotateTowardsMovement(this, 0.5f);
        if (this.worldObj.isRemote) {
            this.worldObj.spawnParticle(EnumParticles.endRod, this.posX - this.motionX, this.posY - this.motionY + 0.15, this.posZ - this.motionZ, 0, 0, 0);
        } else if (this.target != null && !this.target.isDead) {
            if (this.steps > 0) {
                --this.steps;
                if (this.steps == 0) {
                    this.selectNextMoveDirection(this.direction);
                }
            }
            if (this.direction != null) {
                BlockPos blockpos = new BlockPos(this);
                EnumFacing movementAxis = this.direction;
                if (this.worldObj.isBlockNormalCubeDefault(blockpos.getX() + this.direction.getFrontOffsetX(), blockpos.getY() + this.direction.getFrontOffsetY(), blockpos.getZ() + this.direction.getFrontOffsetZ(), false)) {
                    this.selectNextMoveDirection(movementAxis);
                } else {
                    BlockPos blockpos1 = new BlockPos(this.target);
                    if (movementAxis.getFrontOffsetX() != 0 && blockpos.getX() == blockpos1.getX()
                            || movementAxis.getFrontOffsetY() != 0 && blockpos.getY() == blockpos1.getY()
                            || movementAxis.getFrontOffsetZ() != 0 && blockpos.getZ() == blockpos1.getZ()) {
                        this.selectNextMoveDirection(movementAxis);
                    }
                }
            }
        }
    }

    private boolean checkLeftOwner() {
        if (owner != null) {
            Entity ownerVehicle = ShulkerProjectileHelper.getRootVehicle(owner);
            List<Entity> nearby = worldObj.getEntitiesWithinAABBExcludingEntity(this,
                    boundingBox.addCoord(motionX, motionY, motionZ).expand(1.0D, 1.0D, 1.0D));
            for (Entity entity : nearby) {
                if (entity.canBeCollidedWith()
                        && ShulkerProjectileHelper.getRootVehicle(entity) == ownerVehicle) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean canHitEntity(Entity entity) {
        return entity.isEntityAlive() && entity.canBeCollidedWith() && !entity.noClip
                && (owner == null || leftOwner
                || ShulkerProjectileHelper.getRootVehicle(owner) != ShulkerProjectileHelper.getRootVehicle(entity));
    }

    @Override
    public void setPositionAndRotation2(double p_70056_1_, double p_70056_3_, double p_70056_5_, float p_70056_7_, float p_70056_8_, int p_70056_9_) {
        this.setPosition(p_70056_1_, p_70056_3_, p_70056_5_);
        this.setRotation(p_70056_7_, p_70056_8_);
    }

    @Override
    public boolean isBurning() {
        return false;
    }

    @Override
    public boolean isInRangeToRenderDist(double distance) {
        return distance < 16384.0D;
    }

    @Override
    public float getBrightness(float partialTicks) {
        return 1.0f;
    }

    @Override
    public int getBrightnessForRender(float partialTicks) {
        return 0xF000F0;
    }

    protected void bulletHit(RaycastCollision result) {
        Entity hitEntity = result.getEntityHit();
        if (hitEntity == null) {
            sendImpactParticles(false);
            this.playSound("futuremite:entity.shulker_bullet.hit", 1.0f, 1.0f);
        } else {
            EntityDamageResult damage = hitEntity.attackEntityFrom(
                    new Damage(DamageSource.causeThrownDamage(this, owner), 4.0F));
            if (damage != null && damage.entityWasNegativelyAffectedButNotDestroyed()
                    && hitEntity instanceof EntityLivingBase living) {
                living.addPotionEffect(new PotionEffect(FutureMITEPotions.LEVITATION.getId(), 200));
            }
        }
        this.setDead();
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public EntityDamageResult attackEntityFrom(Damage source) {
        if (!this.worldObj.isRemote) {
            this.playSound("futuremite:entity.shulker_bullet.hurt", 1.0f, 1.0f);
            sendImpactParticles(true);
            this.setDead();
        }
        return new EntityDamageResult(this).setEntityWasDestroyed();
    }

    private void sendImpactParticles(boolean destroyed) {
        // MITE's server World.spawnParticle is a no-op; use RIC's existing packet transport.
        worldObj.getAsWorldServer().sendPacketToAllNearbyPlayers(MathHelper.floor_double(posX),
                MathHelper.floor_double(posY), MathHelper.floor_double(posZ),
                new S2CShulkerBulletParticles(posX, posY, posZ, destroyed).toVanilla(), 1024.0D);
    }
}
