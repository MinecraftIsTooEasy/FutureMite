package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.items.Items;

import net.minecraft.AxisAlignedBB;
import net.minecraft.Block;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityAIHurtByTarget;
import net.minecraft.EntityAILookIdle;
import net.minecraft.EntityAIWatchClosest;
import net.minecraft.EntityArrow;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityGolem;
import net.minecraft.EntityLivingData;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumCreatureType;
import net.minecraft.EnumFacing;
import net.minecraft.EnumFace;
import net.minecraft.IMob;
import net.minecraft.Item;
import net.minecraft.MathHelper;
import net.minecraft.NBTTagCompound;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;

import java.util.List;

/** Vanilla 1.20.1 shulker behavior, using MITE entity, damage and attachment synchronization APIs. */
public class EntityShulker extends EntityGolem implements IMob {

    private static final int ATTACHED_FACE = 12;
    private static final int PEEK_TICK = 13;
    private static final int ATTACHED_X = 14;
    private static final int ATTACHED_Y = 15;
    private static final int ATTACHED_Z = 16;
    private static final int COLOR = 17;
    private float currentPeekAmount0;
    private float currentPeekAmount;
    private BlockPos currentAttachmentPosition;
    private int clientSideTeleportInterpolation;
    private boolean attachmentReady;
    private BlockPos lastSyncedAttachment;
    private float incomingDamage;

    public EntityShulker(World p_i1686_1_) {
        super(p_i1686_1_);
        this.lookHelper = new ShulkerLookHelper(this);
        this.tasks.addTask(1, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f, 0.02F));
        this.tasks.addTask(4, new EntityAIShulkerAttack(this));
        this.tasks.addTask(7, new EntityAIShulkerPeek(this));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAIShulkerTarget(this, EntityPlayer.class, 10));
        this.targetTasks.addTask(3, new EntityAIShulkerDefense(this));
        this.setSize(1.0f, 1.0f);
    }

    protected boolean canDespawn() {
        return false;
    }

    protected float func_110146_f(float p_110146_1_, float p_110146_2_) {
        return 0.0f;
    }

    public EntityLivingData onSpawnWithEgg(EntityLivingData livingdata) {
        this.renderYawOffset = 0.0f;
        this.prevRenderYawOffset = 0.0f;
        this.rotationYaw = 0.0f;
        this.prevRotationYaw = 0.0f;
        this.rotationYawHead = 0.0f;
        this.prevRotationYawHead = 0.0f;
        return super.onSpawnWithEgg(livingdata);
    }

    public void setLocationAndAngles(double p_70012_1_, double p_70012_3_, double p_70012_5_, float p_70012_7_, float p_70012_8_) {
        super.setLocationAndAngles(p_70012_1_, p_70012_3_, p_70012_5_, p_70012_7_, p_70012_8_);
        if (ticksExisted == 0 && !worldObj.isRemote) {
            BlockPos position = new BlockPos(this);
            this.setAttachmentPos(position);
            EnumFacing attachment = findAttachmentFace(position);
            if (attachment != null) {
                this.getDataWatcher().updateObject(ATTACHED_FACE, (byte) attachment.ordinal());
            }
        }
    }

    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(ATTACHED_FACE, (byte) 0);
        this.getDataWatcher().addObject(PEEK_TICK, (byte) 0);
        this.getDataWatcher().addObject(ATTACHED_X, 0);
        this.getDataWatcher().addObject(ATTACHED_Y, -1);
        this.getDataWatcher().addObject(ATTACHED_Z, 0);
        this.getDataWatcher().addObject(COLOR, (byte) 16);
        this.attachmentReady = true;
    }

    public void setColor(byte color) {
        this.getDataWatcher().updateObject(COLOR, ((byte)Math.min(Math.max(color, 0), 16)));
    }

    public byte getColor() {
        return this.getDataWatcher().getWatchableObjectByte(COLOR);
    }

    protected String getLivingSound() {
        return "futuremite:entity.shulker.ambient";
    }

    protected String getHurtSound() {
        return "futuremite:entity.shulker.hurt" + (this.isClosed() ? "_closed" : "");
    }

    protected String getDeathSound() {
        return "futuremite:entity.shulker.death";
    }

    protected boolean canTriggerWalking() {
        return false;
    }

    public void onPushedByLid() {
        tryTeleportToNewPosition();
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    public boolean isHarmedByFire() {
        return false;
    }

    public boolean isHarmedByLava() {
        return false;
    }

    public EnumCreatureType getCreatureType() {
        return EnumCreatureType.monster;
    }

    @Override
    public boolean canSpawnInShallowWater() {
        return false;
    }

    public void makeLivingSound() {
        if (!this.isClosed()) {
            super.makeLivingSound();
        }
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(30.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setAttribute(1.0D);
    }

    public void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.getDataWatcher().updateObject(ATTACHED_FACE, ((byte)EnumFacing.getFront((int)compound.getByte("AttachFace")).ordinal()));
        this.getDataWatcher().updateObject(PEEK_TICK, compound.getByte("Peek"));
        // APX/APY/APZ are MITE's attachment sync data, not vanilla Shulker NBT.
        this.setAttachmentPos(compound.hasKey("APX") && compound.hasKey("APY") && compound.hasKey("APZ")
                ? new BlockPos(compound.getInteger("APX"), compound.getInteger("APY"), compound.getInteger("APZ"))
                : new BlockPos(this));
        this.setColor(compound.hasKey("Color") ? compound.getByte("Color") : (byte) 16);
    }

    public void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setByte("AttachFace", this.getDataWatcher().getWatchableObjectByte(ATTACHED_FACE));
        compound.setByte("Peek", this.getDataWatcher().getWatchableObjectByte(PEEK_TICK));
        compound.setInteger("APX", this.getDataWatcher().getWatchableObjectInt(ATTACHED_X));
        compound.setInteger("APY", this.getDataWatcher().getWatchableObjectInt(ATTACHED_Y));
        compound.setInteger("APZ", this.getDataWatcher().getWatchableObjectInt(ATTACHED_Z));
        compound.setByte("Color", this.getDataWatcher().getWatchableObjectByte(COLOR));
    }

    public BlockPos getAttachmentPos() {
        return new BlockPos(this.getDataWatcher().getWatchableObjectInt(ATTACHED_X), this.getDataWatcher().getWatchableObjectInt(ATTACHED_Y), this.getDataWatcher().getWatchableObjectInt(ATTACHED_Z));
    }

    public void onUpdate() {
        super.onUpdate();
        BlockPos blockpos = this.getAttachmentPos();
        if (worldObj.isRemote && !blockpos.equals(lastSyncedAttachment)) {
            onAttachmentChanged();
            lastSyncedAttachment = blockpos;
        }
        if (blockpos.getY() == -1 && !this.worldObj.isRemote) {
            blockpos = new BlockPos(this);
            this.getDataWatcher().updateObject(ATTACHED_X, blockpos.getX());
            this.getDataWatcher().updateObject(ATTACHED_Y, blockpos.getY());
            this.getDataWatcher().updateObject(ATTACHED_Z, blockpos.getZ());
        }
        if (this.isRiding()) {
            float f;
            blockpos = null;
            this.rotationYaw = f = this.ridingEntity.rotationYaw;
            this.renderYawOffset = f;
            this.prevRenderYawOffset = f;
            this.clientSideTeleportInterpolation = 0;
        } else if (!worldObj.isRemote && !canStayAt(blockpos, getAttachmentFacing())) {
            EnumFacing attachment = findAttachmentFace(blockpos);
            if (attachment == null) {
                tryTeleportToNewPosition();
                blockpos = getAttachmentPos();
            } else {
                getDataWatcher().updateObject(ATTACHED_FACE, (byte) attachment.ordinal());
            }
        }
        float f1 = (float)this.getPeekTick() * 0.01f;
        this.currentPeekAmount0 = this.currentPeekAmount;
        if (this.currentPeekAmount > f1) {
            this.currentPeekAmount = MathHelper.clamp_float((float)(this.currentPeekAmount - 0.05f), (float)f1, (float)1.0f);
        } else if (this.currentPeekAmount < f1) {
            this.currentPeekAmount = MathHelper.clamp_float((float)(this.currentPeekAmount + 0.05f), (float)0.0f, (float)f1);
        }
        if (blockpos != null) {
            if (this.worldObj.isRemote) {
                if (this.clientSideTeleportInterpolation > 0 && this.currentAttachmentPosition != null) {
                    --this.clientSideTeleportInterpolation;
                } else {
                    this.currentAttachmentPosition = blockpos;
                }
            }
            this.prevPosX = this.posX = (double)blockpos.getX() + 0.5;
            this.lastTickPosX = this.posX;
            this.prevPosY = this.posY = (double)blockpos.getY();
            this.lastTickPosY = this.posY;
            this.prevPosZ = this.posZ = (double)blockpos.getZ() + 0.5;
            this.lastTickPosZ = this.posZ;
            double d3 = 0.5 - (double)MathHelper.sin((float)((0.5f + this.currentPeekAmount) * (float)Math.PI)) * 0.5;
            double d4 = 0.5 - (double)MathHelper.sin((float)((0.5f + this.currentPeekAmount0) * (float)Math.PI)) * 0.5;
            double d5 = d3 - d4;
            double d0 = 0.0;
            double d1 = 0.0;
            double d2 = 0.0;
            EnumFacing enumfacing2 = this.getAttachmentFacing();
            switch (enumfacing2) {
                default: {
                    this.boundingBox.setBounds(this.posX - 0.5, this.posY, this.posZ - 0.5, this.posX + 0.5, this.posY + 1.0 + d3, this.posZ + 0.5);
                    d1 = d5;
                    break;
                }
                case UP: {
                    this.boundingBox.setBounds(this.posX - 0.5, this.posY - d3, this.posZ - 0.5, this.posX + 0.5, this.posY + 1.0, this.posZ + 0.5);
                    d1 = -d5;
                    break;
                }
                case NORTH: {
                    this.boundingBox.setBounds(this.posX - 0.5, this.posY, this.posZ - 0.5, this.posX + 0.5, this.posY + 1.0, this.posZ + 0.5 + d3);
                    d2 = d5;
                    break;
                }
                case SOUTH: {
                    this.boundingBox.setBounds(this.posX - 0.5, this.posY, this.posZ - 0.5 - d3, this.posX + 0.5, this.posY + 1.0, this.posZ + 0.5);
                    d2 = -d5;
                    break;
                }
                case WEST: {
                    this.boundingBox.setBounds(this.posX - 0.5, this.posY, this.posZ - 0.5, this.posX + 0.5 + d3, this.posY + 1.0, this.posZ + 0.5);
                    d0 = d5;
                    break;
                }
                case EAST: {
                    this.boundingBox.setBounds(this.posX - 0.5 - d3, this.posY, this.posZ - 0.5, this.posX + 0.5, this.posY + 1.0, this.posZ + 0.5);
                    d0 = -d5;
                }
            }
            if (d5 > 0.0) {
                // Vanilla getProgressDeltaAabb: only the lid's swept slice can push entities.
                AxisAlignedBB sweptBounds = getLidSweepBounds(enumfacing2, d4, d3);
                List<Entity> list = worldObj.getEntitiesWithinAABBExcludingEntity(this, sweptBounds);
                for (Entity entity : list) {
                    if (entity instanceof EntityShulker || entity.noClip
                            || ShulkerProjectileHelper.getRootVehicle(entity)
                            == ShulkerProjectileHelper.getRootVehicle(this)) {
                        continue;
                    }
                    entity.moveEntity(d0, d1, d2);
                }
            }
        }
    }

    private AxisAlignedBB getLidSweepBounds(EnumFacing attachment, double previousPeek, double peek) {
        int dx = -attachment.getFrontOffsetX();
        int dy = -attachment.getFrontOffsetY();
        int dz = -attachment.getFrontOffsetZ();
        double min = Math.min(previousPeek, peek);
        double max = Math.max(previousPeek, peek);
        return AxisAlignedBB.getBoundingBox(
                posX - 0.5D + Math.min(0, dx * max) + Math.max(0, dx * (1.0D + min)),
                posY + Math.min(0, dy * max) + Math.max(0, dy * (1.0D + min)),
                posZ - 0.5D + Math.min(0, dz * max) + Math.max(0, dz * (1.0D + min)),
                posX + 0.5D + Math.max(0, dx * max) + Math.min(0, dx * (1.0D + min)),
                posY + 1.0D + Math.max(0, dy * max) + Math.min(0, dy * (1.0D + min)),
                posZ + 0.5D + Math.max(0, dz * max) + Math.min(0, dz * (1.0D + min)));
    }

    public void setPosition(double x, double y, double z) {
        if (attachmentReady && !isRiding()) {
            // Vanilla Shulker.setPos snaps to the block center, rounding Y by half a block.
            x = MathHelper.floor_double(x) + 0.5D;
            y = MathHelper.floor_double(y + 0.5D);
            z = MathHelper.floor_double(z) + 0.5D;
        }
        super.setPosition(x, y, z);
        if (this.attachmentReady && !worldObj.isRemote) {
            int xpos = MathHelper.floor_double(x);
            int ypos = MathHelper.floor_double(y);
            int zpos = MathHelper.floor_double(z);
            if (this.getDataWatcher().getWatchableObjectInt(ATTACHED_X) != xpos || this.getDataWatcher().getWatchableObjectInt(ATTACHED_Y) != ypos || this.getDataWatcher().getWatchableObjectInt(ATTACHED_Z) != zpos) {
                this.setAttachmentPos(new BlockPos(xpos, ypos, zpos));
                if (!this.isRiding()) {
                    this.getDataWatcher().updateObject(PEEK_TICK, (byte) 0);
                }
                this.isAirBorne = true;
            }
        }
    }

    protected boolean tryTeleportToNewPosition() {
        if (this.isAIEnabled() && this.isEntityAlive()) {
            for (int i = 0; i < 5; ++i) {
                int newx = MathHelper.floor_double(this.posX) + 8 - this.rand.nextInt(17);
                int newy = MathHelper.floor_double(this.posY) + 8 - this.rand.nextInt(17);
                int newz = MathHelper.floor_double(this.posZ) + 8 - this.rand.nextInt(17);
                if (newy <= 0 || !this.worldObj.isAirBlock(newx, newy, newz)
                        || !this.worldObj.getCollidingBoundingBoxes(this,
                        AxisAlignedBB.getBoundingBox(newx, newy, newz, newx + 1, newy + 1, newz + 1)
                                .contract(0.000001D, 0.000001D, 0.000001D)).isEmpty()) {
                    continue;
                }
                EnumFacing attachment = findAttachmentFace(new BlockPos(newx, newy, newz));
                if (attachment == null) {
                    continue;
                }
                if (isRiding()) {
                    mountEntity(null);
                }
                getDataWatcher().updateObject(ATTACHED_FACE, (byte) attachment.ordinal());
                this.playSound("futuremite:entity.shulker.teleport", 1.0f, 1.0f);
                this.setPosition(newx + 0.5D, newy, newz + 0.5D);
                this.setAttachmentPos(new BlockPos(newx, newy, newz));
                this.getDataWatcher().updateObject(PEEK_TICK, (byte) 0);
                this.setAttackTarget(null);
                return true;
            }
            return false;
        }
        return false;
    }

    private EnumFacing findAttachmentFace(BlockPos position) {
        for (EnumFacing facing : EnumFacing.values()) {
            if (canStayAt(position, facing)) {
                return facing;
            }
        }
        return null;
    }

    boolean canStayAt(BlockPos position, EnumFacing attachment) {
        if (!worldObj.isAirBlock(position.getX(), position.getY(), position.getZ())) {
            return false;
        }
        BlockPos supportPosition = position.offset(attachment);
        Block support = worldObj.getBlock(supportPosition.getX(), supportPosition.getY(), supportPosition.getZ());
        if (support == null || !support.isFaceFlatAndSolid(worldObj.getBlockMetadata(
                supportPosition.getX(), supportPosition.getY(), supportPosition.getZ()),
                EnumFace.values()[attachment.ordinal() ^ 1])) {
            return false;
        }
        int dx = -attachment.getFrontOffsetX();
        int dy = -attachment.getFrontOffsetY();
        int dz = -attachment.getFrontOffsetZ();
        AxisAlignedBB fullyOpen = AxisAlignedBB.getBoundingBox(position.getX() + Math.min(0, dx),
                position.getY() + Math.min(0, dy), position.getZ() + Math.min(0, dz),
                position.getX() + 1 + Math.max(0, dx), position.getY() + 1 + Math.max(0, dy),
                position.getZ() + 1 + Math.max(0, dz)).contract(0.000001, 0.000001, 0.000001);
        return worldObj.getCollidingBoundingBoxes(this, fullyOpen).isEmpty();
    }

    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.motionX = 0.0;
        this.motionY = 0.0;
        this.motionZ = 0.0;
        this.prevRenderYawOffset = 0.0f;
        this.renderYawOffset = 0.0f;
        this.rotationYaw = 0.0f;
    }

    private void onAttachmentChanged() {
        BlockPos blockpos;
        if (this.worldObj.isRemote && !this.isRiding() && (blockpos = this.getAttachmentPos()).getY() != -1) {
            if (this.currentAttachmentPosition == null) {
                this.currentAttachmentPosition = blockpos;
            } else if (this.ticksExisted > 0) {
                this.clientSideTeleportInterpolation = 6;
            }
            this.prevPosX = this.posX = (double)blockpos.getX() + 0.5;
            this.lastTickPosX = this.posX;
            this.prevPosY = this.posY = (double)blockpos.getY();
            this.lastTickPosY = this.posY;
            this.prevPosZ = this.posZ = (double)blockpos.getZ() + 0.5;
            this.lastTickPosZ = this.posZ;
        }
    }

    public EntityDamageResult attackEntityFrom(Damage damage) {
        Entity entity;
        DamageSource source = damage.getSource();
        if (this.isClosed() && (entity = source.getImmediateEntity()) instanceof EntityArrow) {
            return null;
        }
        EntityDamageResult result;
        incomingDamage = damage.getAmount();
        try {
            result = super.attackEntityFrom(damage);
        } finally {
            incomingDamage = 0;
        }
        if (result != null && result.entityWasNegativelyAffected() && !worldObj.isRemote) {
            if (getHealth() < getMaxHealth() * 0.5F && rand.nextInt(4) == 0) {
                tryTeleportToNewPosition();
            } else if (source.getImmediateEntity() instanceof EntityShulkerBullet) {
                int x = MathHelper.floor_double(this.posX);
                int y = MathHelper.floor_double(this.posY);
                int z = MathHelper.floor_double(this.posZ);
                AxisAlignedBB previousBounds = boundingBox.copy();
                boolean prevClosed = this.isClosed();
                boolean teleported = !prevClosed && this.tryTeleportToNewPosition();
                if (this.isEntityAlive() && teleported && !prevClosed) {
                    List<EntityShulker> nearby = this.worldObj.getEntitiesWithinAABB(EntityShulker.class,
                            previousBounds.expand(8.0D, 8.0D, 8.0D));
                    int i = 0;
                    for (EntityShulker shulker : nearby) {
                        if (shulker.isEntityAlive()) {
                            i++;
                        }
                    }
                    float f = (float)(i - 1) / 5.0f;
                    if (!(this.worldObj.rand.nextFloat() < f)) {
                        EntityShulker newShulker = new EntityShulker(this.worldObj);
                        newShulker.setPosition(x + 0.5D, y, z + 0.5D);
                        newShulker.setColor(this.getColor());
                        this.worldObj.spawnEntityInWorld((Entity)newShulker);
                    }
                }
            }
        }
        return result;
    }

    public boolean isClosed() {
        return this.getPeekTick() == 0;
    }

    public AxisAlignedBB getCollisionBox(Entity entityIn) {
        return null;
    }

    public AxisAlignedBB getBoundingBox() {
        return this.isEntityAlive() ? this.boundingBox : null;
    }

    public EnumFacing getAttachmentFacing() {
        return EnumFacing.getFront((int)this.getDataWatcher().getWatchableObjectByte(ATTACHED_FACE));
    }

    public void setAttachmentPos(BlockPos pos) {
        this.getDataWatcher().updateObject(ATTACHED_X, pos.getX());
        this.getDataWatcher().updateObject(ATTACHED_Y, pos.getY());
        this.getDataWatcher().updateObject(ATTACHED_Z, pos.getZ());
    }

    public int getPeekTick() {
        return this.getDataWatcher().getWatchableObjectByte(PEEK_TICK);
    }

    public void updateArmorModifier(int p_184691_1_) {
        if (!this.worldObj.isRemote) {
            if (p_184691_1_ == 0) {
                this.playSound("futuremite:entity.shulker.close", 1.0f, 1.0f);
            } else {
                this.playSound("futuremite:entity.shulker.open", 1.0f, 1.0f);
            }
        }
        this.getDataWatcher().updateObject(PEEK_TICK, ((byte)p_184691_1_));
    }

    @Override
    public float getNaturalDefense(DamageSource source) {
        if (!isClosed() || source != null && source.bypassesMundaneArmor()) {
            return super.getNaturalDefense(source);
        }
        // Vanilla CombatRules: closed shell has armor=20, toughness=0.
        // MITE subtracts protection points instead of applying modern armor percentages.
        float armor = Math.min(20.0F, Math.max(4.0F, 20.0F - incomingDamage / 2.0F));
        return super.getNaturalDefense(source) + incomingDamage * armor / 25.0F;
    }

    public float getClientPeekAmount(float p_184688_1_) {
        return this.currentPeekAmount0 + (this.currentPeekAmount - this.currentPeekAmount0) * p_184688_1_;
    }

    public int getClientTeleportInterp() {
        return this.clientSideTeleportInterpolation;
    }

    public BlockPos getOldAttachPos() {
        return this.currentAttachmentPosition;
    }

    public float getEyeHeight() {
        return 0.5f;
    }

    public int getVerticalFaceSpeed() {
        return 180;
    }

    public void applyEntityCollision(Entity entityIn) {
    }

    public float getCollisionBorderSize(Entity for_raycast_from_this_entity) {
        return 0.0f;
    }

    public boolean isAttachedToBlock() {
        return this.currentAttachmentPosition != null && this.getAttachmentPos().getY() != -1;
    }

    protected Item getDropItem() {
        return Items.shulkerShell;
    }

    protected void dropFewItems(boolean recently_hit_by_player, DamageSource damage_source) {
        Item item = this.getDropItem();
        float chance = this.rand.nextFloat();
        chance += (float)((double)damage_source.getLootingModifier() * 0.0625);
        if (chance > 0.5F) {
            this.dropItem(item, 1);
        }
    }

    protected boolean isAIEnabled() {
        return true;
    }

    public void travelToDimension(int p_71027_1_) {
        super.travelToDimension(p_71027_1_);
        this.setAttachmentPos(new BlockPos(this));
    }

    public void dismountEntity(Entity p_110145_1_) {
        super.dismountEntity(p_110145_1_);
        int y = (int)this.posY;
        if (this.worldObj.isAirBlock(MathHelper.floor_double(this.posX), y - 1, MathHelper.floor_double(this.posZ))) {
            --y;
        }
        this.setAttachmentPos(new BlockPos(this.posX, y, this.posZ));
    }

}
