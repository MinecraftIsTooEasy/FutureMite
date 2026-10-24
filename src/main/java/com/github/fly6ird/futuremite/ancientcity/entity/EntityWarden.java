package com.github.fly6ird.futuremite.ancientcity.entity;

import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import net.minecraft.AxisAlignedBB;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityAIBase;
import net.minecraft.EntityAILookIdle;
import net.minecraft.EntityAISwimming;
import net.minecraft.EntityAIWander;
import net.minecraft.EntityAIWatchClosest;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityMob;
import net.minecraft.EntityPlayer;
import net.minecraft.EnumParticle;
import net.minecraft.MathHelper;
import net.minecraft.Material;
import net.minecraft.NBTBase;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/** Warden gameplay translated onto the legacy AI and entity-state systems. */
public class EntityWarden extends EntityMob {

    private static final int EMERGING_TICKS = 134;
    private static final int ROARING_TICKS = 84;
    private static final int ROAR_SOUND_DELAY = 25;
    private static final int SNIFFING_TICKS = 84;
    private static final int DIGGING_TICKS = 100;
    private static final int DIGGING_PARTICLE_TICKS = 90;
    private static final int DIGGING_COOLDOWN = 1200;
    private static final int SONIC_DURATION = 60;
    private static final int SONIC_SOUND_DELAY = 34;
    private static final int SONIC_COOLDOWN = 40;
    private static final int INITIAL_SONIC_COOLDOWN = 200;
    private static final int VIBRATION_COOLDOWN = 40;
    private static final int DISTURBANCE_TICKS = 100;
    private static final int DARKNESS_INTERVAL = 120;
    private static final int DARKNESS_DURATION = 260;
    private static final int DARKNESS_REFRESH_LIMIT = 200;
    private static final int DARKNESS_RADIUS = 20;
    private static final int ANGRY_THRESHOLD = 80;
    private static final int MAX_ANGER = 150;
    private static final int STATE_WATCHER = 16;
    private static final int ANGER_WATCHER = 17;
    private static final int STATE_TICKS_WATCHER = 18;
    private static final int SONIC_TARGET_WATCHER = 19;
    private static final int TENDRIL_EVENT_WATCHER = 20;
    private static final int TOUCH_COOLDOWN = 20;
    private static final int EMERGING_STATE = 1;
    private static final int SONIC_STATE = 2;
    private static final int ROARING_STATE = 4;
    private static final int SNIFFING_STATE = 8;
    private static final int DIGGING_STATE = 16;

    private final Map<UUID, Integer> angerByTarget = new HashMap<>();
    private int sonicCooldown = INITIAL_SONIC_COOLDOWN;
    private int sonicTicks;
    private int emergingTicks;
    private int roaringTicks;
    private int sniffingTicks;
    private int diggingTicks;
    private int diggingCooldown = DIGGING_COOLDOWN;
    private int sniffingCooldown;
    private int vibrationCooldown;
    private int touchCooldown;
    private int disturbanceTicks;
    private int disturbanceX;
    private int disturbanceY;
    private int disturbanceZ;
    private UUID roarTargetId;
    private int tendrilAnimation;
    private int previousTendrilAnimation;
    private int heartAnimation;
    private int previousHeartAnimation;
    private int previousTendrilEvent;
    private boolean compactDimensions;

    public EntityWarden(World world) {
        super(world);
        this.setSize(0.9F, 2.9F);
        this.tasks.addTask(0, new EntityAIWardenState(this));
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIWardenAttack(this));
        this.tasks.addTask(3, new EntityAIWander(this, 0.5D));
        this.tasks.addTask(4, new EntityAIWatchClosest(this, EntityPlayer.class, 16.0F));
        this.tasks.addTask(5, new EntityAILookIdle(this));
    }

    public EntityWarden(World world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(STATE_WATCHER, (byte) 0);
        this.dataWatcher.addObject(ANGER_WATCHER, 0);
        this.dataWatcher.addObject(STATE_TICKS_WATCHER, 0);
        this.dataWatcher.addObject(SONIC_TARGET_WATCHER, -1);
        this.dataWatcher.addObject(TENDRIL_EVENT_WATCHER, 0);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.setEntityAttribute(SharedMonsterAttributes.maxHealth, 500.0D);
        this.setEntityAttribute(SharedMonsterAttributes.followRange, 48.0D);
        this.setEntityAttribute(SharedMonsterAttributes.movementSpeed, 0.30D);
        this.setEntityAttribute(SharedMonsterAttributes.attackDamage, 30.0D);
        this.setEntityAttribute(SharedMonsterAttributes.knockbackResistance, 1.0D);
    }

    @Override
    public boolean getCanSpawnHere(boolean performLightCheck) {
        return true;
    }

    @Override
    protected boolean isValidLightLevel() {
        return true;
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }

    @Override
    public boolean isChild() {
        return false;
    }

    public void startEmerging() {
        this.clearExclusiveStates();
        this.emergingTicks = EMERGING_TICKS;
        this.resetDiggingCooldown();
        this.setState(EMERGING_STATE, true);
        this.syncStateTicks();
        if (!this.worldObj.isRemote) {
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_AGITATED.toString(), 5.0F, 1.0F);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_EMERGE.toString(), 5.0F, 1.0F);
        }
    }

    public void hearVibration(EntityLivingBase source) {
        this.hearVibration(source,
                MathHelper.floor_double(source.posX),
                MathHelper.floor_double(source.posY),
                MathHelper.floor_double(source.posZ));
    }

    public void hearVibration(EntityLivingBase source, int x, int y, int z) {
        if (source == null || !this.canTargetEntity(source) || this.vibrationCooldown > 0
                || this.isDiggingOrEmerging()) {
            return;
        }
        this.vibrationCooldown = VIBRATION_COOLDOWN;
        this.increaseAngerAt(source, 35, true);
        if (this.getTarget() == null && this.findAngriestLoadedTarget() == null) {
            this.setDisturbanceLocation(x, y, z);
        }
        if (!this.worldObj.isRemote) {
            this.dataWatcher.updateObject(TENDRIL_EVENT_WATCHER,
                    this.dataWatcher.getWatchableObjectInt(TENDRIL_EVENT_WATCHER) + 1);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_TENDRIL_CLICKS.toString(), 5.0F, 1.0F);
        }
    }

    @Override
    public void onUpdate() {
        this.updatePoseDimensions();
        super.onUpdate();
        this.updateClientAnimations();
        if (this.worldObj.isRemote) {
            this.spawnDiggingParticles();
            return;
        }
        if (this.getHealth() <= 0.0F) {
            return;
        }

        this.tickCooldowns();
        if (this.ticksExisted % 20 == 0) {
            this.tickAnger();
        }
        if ((this.ticksExisted + this.entityId) % DARKNESS_INTERVAL == 0) {
            applyDarknessAround(this.worldObj, this.posX, this.posY, this.posZ, DARKNESS_RADIUS);
        }
        if (this.isNoDespawnRequired()) {
            this.resetDiggingCooldown();
        }
        if (this.emergingTicks > 0) {
            if (--this.emergingTicks == 0) {
                this.setState(EMERGING_STATE, false);
            }
            this.syncStateTicks();
            return;
        }
        if (this.diggingTicks > 0) {
            if (--this.diggingTicks == 0) {
                this.setDead();
            }
            this.syncStateTicks();
            return;
        }
        if (this.roaringTicks > 0) {
            this.tickRoaring();
            return;
        }
        if (this.sniffingTicks > 0) {
            this.tickSniffing();
            return;
        }
        if (this.sonicTicks > 0) {
            this.tickSonicBoom();
            return;
        }

        EntityLivingBase angryTarget = this.findAngriestLoadedTarget();
        if (this.getTarget() == null && angryTarget != null) {
            this.startRoaring(angryTarget);
            return;
        }

        EntityLivingBase target = this.getTarget();
        if (target != null) {
            this.resetDiggingCooldown();
            boolean canTarget = this.canTargetEntity(target);
            if (!canTarget || this.getAngerAt(target) < ANGRY_THRESHOLD) {
                if (!canTarget) {
                    this.angerByTarget.remove(target.getUniqueID());
                }
                this.setTarget(null);
                this.dataWatcher.updateObject(ANGER_WATCHER, this.getActiveAnger());
                this.getNavigator().clearPathEntity();
                return;
            }
            if (this.sonicCooldown == 0 && this.canUseSonicBoom(target)) {
                this.startSonicBoom();
            }
            return;
        }

        if (this.disturbanceTicks > 0) {
            this.tickDisturbance();
            return;
        }
        if (this.diggingCooldown == 0) {
            if (this.onGround) {
                this.startDigging();
                return;
            }
            if (this.isInWater() || this.worldObj.isMaterialInBB(this.boundingBox, Material.lava)) {
                this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                        AncientCitySounds.WARDEN_AGITATED.toString(), 5.0F, 1.0F);
                this.setDead();
                return;
            }
        }
        if (this.sniffingCooldown == 0 && this.findNearestAttackable() != null) {
            this.startSniffing();
        }
    }

    private void tickCooldowns() {
        if (this.sonicCooldown > 0) {
            --this.sonicCooldown;
        }
        if (this.sniffingCooldown > 0) {
            --this.sniffingCooldown;
        }
        if (this.vibrationCooldown > 0) {
            --this.vibrationCooldown;
        }
        if (this.touchCooldown > 0) {
            --this.touchCooldown;
        }
        if (this.diggingCooldown > 0) {
            --this.diggingCooldown;
        }
    }

    private void updateClientAnimations() {
        if (!this.worldObj.isRemote) {
            return;
        }
        int tendrilEvent = this.dataWatcher.getWatchableObjectInt(TENDRIL_EVENT_WATCHER);
        if (tendrilEvent != this.previousTendrilEvent) {
            this.tendrilAnimation = 10;
            this.previousTendrilEvent = tendrilEvent;
        }
        int anger = this.dataWatcher.getWatchableObjectInt(ANGER_WATCHER);
        int heartBeatDelay = 40 - Math.min(30, anger * 30 / ANGRY_THRESHOLD);
        if (this.ticksExisted % heartBeatDelay == 0) {
            this.heartAnimation = 10;
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_HEARTBEAT.toString(), 5.0F, 1.0F);
        }

        this.previousTendrilAnimation = this.tendrilAnimation;
        if (this.tendrilAnimation > 0) {
            --this.tendrilAnimation;
        }
        this.previousHeartAnimation = this.heartAnimation;
        if (this.heartAnimation > 0) {
            --this.heartAnimation;
        }
    }

    private void spawnDiggingParticles() {
        int elapsed;
        if (this.isEmerging()) {
            elapsed = EMERGING_TICKS - this.dataWatcher.getWatchableObjectInt(STATE_TICKS_WATCHER);
        } else if (this.isDigging()) {
            elapsed = DIGGING_TICKS - this.dataWatcher.getWatchableObjectInt(STATE_TICKS_WATCHER);
        } else {
            return;
        }
        if (elapsed < 0 || elapsed >= DIGGING_PARTICLE_TICKS) {
            return;
        }

        int blockX = MathHelper.floor_double(this.posX);
        int blockY = MathHelper.floor_double(this.boundingBox.minY - 0.2D);
        int blockZ = MathHelper.floor_double(this.posZ);
        int blockId = this.worldObj.getBlockId(blockX, blockY, blockZ);
        if (blockId == 0) {
            return;
        }
        int metadata = this.worldObj.getBlockMetadata(blockX, blockY, blockZ);
        for (int i = 0; i < 30; ++i) {
            this.worldObj.spawnParticleEx(EnumParticle.tilecrack, blockId, metadata,
                    this.posX + this.rand.nextFloat() * 1.4F - 0.7F, this.posY,
                    this.posZ + this.rand.nextFloat() * 1.4F - 0.7F, 0.0D, 0.0D, 0.0D);
        }
    }

    private void tickAnger() {
        Iterator<Map.Entry<UUID, Integer>> iterator = this.angerByTarget.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<UUID, Integer> entry = iterator.next();
            if (entry.getValue() <= 1) {
                iterator.remove();
            } else {
                entry.setValue(entry.getValue() - 1);
            }
        }
        this.dataWatcher.updateObject(ANGER_WATCHER, this.getActiveAnger());
    }

    private EntityLivingBase findAngriestLoadedTarget() {
        EntityLivingBase selected = null;
        int selectedAnger = ANGRY_THRESHOLD - 1;
        for (Object value : this.worldObj.loadedEntityList) {
            if (!(value instanceof EntityLivingBase living) || !this.canTargetEntity(living)) {
                continue;
            }
            int anger = this.getAngerAt(living);
            boolean playerPriority = living instanceof EntityPlayer && !(selected instanceof EntityPlayer);
            boolean sameTargetType = (living instanceof EntityPlayer) == (selected instanceof EntityPlayer);
            if (anger >= ANGRY_THRESHOLD && (selected == null || playerPriority
                    || sameTargetType && anger > selectedAnger)) {
                selected = living;
                selectedAnger = anger;
            }
        }
        return selected;
    }

    private EntityLivingBase findNearestAttackable() {
        AxisAlignedBB area = this.boundingBox.expand(24.0D, 24.0D, 24.0D);
        EntityLivingBase nearestPlayer = null;
        EntityLivingBase nearestOther = null;
        double playerDistance = Double.MAX_VALUE;
        double otherDistance = Double.MAX_VALUE;
        for (Object value : this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, area)) {
            if (!(value instanceof EntityLivingBase living) || !this.canTargetEntity(living)) {
                continue;
            }
            double distance = this.getDistanceSqToEntity(living);
            if (living instanceof EntityPlayer) {
                if (distance < playerDistance) {
                    nearestPlayer = living;
                    playerDistance = distance;
                }
            } else if (distance < otherDistance) {
                nearestOther = living;
                otherDistance = distance;
            }
        }
        return nearestPlayer != null ? nearestPlayer : nearestOther;
    }

    private boolean canTargetEntity(EntityLivingBase target) {
        return target != this
                && !(target instanceof EntityWarden)
                && target.worldObj == this.worldObj
                && target.isEntityAlive()
                && !target.isEntityInvulnerable()
                && (!(target instanceof EntityPlayer player) || !player.inCreativeMode() && !player.isGhost());
    }

    private void increaseAngerAt(EntityLivingBase target, int amount, boolean playListeningSound) {
        if (!this.canTargetEntity(target)) {
            return;
        }
        this.resetDiggingCooldown();
        int anger = Math.min(MAX_ANGER, this.getAngerAt(target) + amount);
        this.angerByTarget.put(target.getUniqueID(), anger);
        if (target instanceof EntityPlayer && !(this.getTarget() instanceof EntityPlayer)
                && anger >= ANGRY_THRESHOLD) {
            this.setTarget(null);
        }
        this.dataWatcher.updateObject(ANGER_WATCHER, this.getActiveAnger());
        if (playListeningSound && !this.isRoaring()) {
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    anger >= 40 ? AncientCitySounds.WARDEN_LISTENING_ANGRY.toString()
                            : AncientCitySounds.WARDEN_LISTENING.toString(), 10.0F, 1.0F);
        }
    }

    private int getAngerAt(EntityLivingBase target) {
        return this.angerByTarget.getOrDefault(target.getUniqueID(), 0);
    }

    private int getActiveAnger() {
        EntityLivingBase target = this.getTarget();
        if (target != null) {
            return this.getAngerAt(target);
        }
        int highest = 0;
        for (int anger : this.angerByTarget.values()) {
            highest = Math.max(highest, anger);
        }
        return highest;
    }

    private void startRoaring(EntityLivingBase target) {
        this.stopMoving();
        this.roarTargetId = target.getUniqueID();
        this.roaringTicks = ROARING_TICKS;
        this.setState(ROARING_STATE, true);
        this.increaseAngerAt(target, 20, false);
        this.syncStateTicks();
    }

    private void tickRoaring() {
        EntityLivingBase target = this.findLoadedEntity(this.roarTargetId);
        if (target != null) {
            this.getLookHelper().setLookPositionWithEntity(target, 30.0F, 30.0F);
        }
        if (ROARING_TICKS - this.roaringTicks == ROAR_SOUND_DELAY) {
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_ROAR.toString(), 3.0F, 1.0F);
        }
        if (--this.roaringTicks == 0) {
            this.setState(ROARING_STATE, false);
            this.roarTargetId = null;
            if (target != null && this.canTargetEntity(target)) {
                this.setAttackTargetDirect(target);
            }
        }
        this.syncStateTicks();
    }

    private void startSniffing() {
        this.stopMoving();
        this.sniffingTicks = SNIFFING_TICKS;
        this.sniffingCooldown = 100 + this.rand.nextInt(101);
        this.setState(SNIFFING_STATE, true);
        this.syncStateTicks();
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                AncientCitySounds.WARDEN_SNIFF.toString(), 5.0F, 1.0F);
    }

    private void tickSniffing() {
        if (--this.sniffingTicks == 0) {
            this.setState(SNIFFING_STATE, false);
            EntityLivingBase nearest = this.findNearestAttackable();
            if (nearest != null) {
                double dx = nearest.posX - this.posX;
                double dz = nearest.posZ - this.posZ;
                if (dx * dx + dz * dz <= 36.0D && Math.abs(nearest.posY - this.posY) <= 20.0D) {
                    this.increaseAngerAt(nearest, 35, true);
                }
                if (this.disturbanceTicks == 0) {
                    this.setDisturbanceLocation(MathHelper.floor_double(nearest.posX),
                            MathHelper.floor_double(nearest.posY), MathHelper.floor_double(nearest.posZ));
                }
            }
        }
        this.syncStateTicks();
    }

    private void startDigging() {
        this.stopMoving();
        this.diggingTicks = DIGGING_TICKS;
        this.setState(DIGGING_STATE, true);
        this.syncStateTicks();
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                AncientCitySounds.WARDEN_DIG.toString(), 5.0F, 1.0F);
    }

    private void setDisturbanceLocation(int x, int y, int z) {
        if (this.getTarget() != null || this.findAngriestLoadedTarget() != null) {
            return;
        }
        this.resetDiggingCooldown();
        this.sniffingCooldown = Math.max(this.sniffingCooldown, 100);
        this.disturbanceX = x;
        this.disturbanceY = y;
        this.disturbanceZ = z;
        this.disturbanceTicks = DISTURBANCE_TICKS;
        this.getNavigator().clearPathEntity();
    }

    private void tickDisturbance() {
        --this.disturbanceTicks;
        double x = this.disturbanceX + 0.5D;
        double y = this.disturbanceY;
        double z = this.disturbanceZ + 0.5D;
        this.getLookHelper().setLookPosition(x, y, z, 30.0F, 30.0F);
        double dx = x - this.posX;
        double dy = y - this.posY;
        double dz = z - this.posZ;
        if (dx * dx + dy * dy + dz * dz <= 4.0D) {
            this.disturbanceTicks = 0;
            this.getNavigator().clearPathEntity();
        } else if (this.ticksExisted % 10 == 0 || this.getNavigator().noPath()) {
            this.getNavigator().tryMoveToXYZ(x, y, z, 0.7D);
        }
    }

    private void startSonicBoom() {
        this.sonicTicks = SONIC_DURATION;
        EntityLivingBase target = this.getTarget();
        this.dataWatcher.updateObject(SONIC_TARGET_WATCHER, target == null ? -1 : target.entityId);
        this.setState(SONIC_STATE, true);
        this.stopMoving();
        this.syncStateTicks();
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                AncientCitySounds.WARDEN_SONIC_CHARGE.toString(), 3.0F, 1.0F);
    }

    private boolean canUseSonicBoom(EntityLivingBase target) {
        double dx = target.posX - this.posX;
        double dz = target.posZ - this.posZ;
        return this.canTargetEntity(target) && dx * dx + dz * dz < 225.0D
                && Math.abs(target.posY - this.posY) < 20.0D;
    }

    private void tickSonicBoom() {
        EntityLivingBase target = this.getTarget();
        if (target != null) {
            this.getLookHelper().setLookPositionWithEntity(target, 30.0F, 30.0F);
        }
        --this.sonicTicks;
        if (this.sonicTicks == SONIC_DURATION - SONIC_SOUND_DELAY
                && target != null && this.canUseSonicBoom(target)) {
            this.fireSonicBoom(target);
        }
        if (this.sonicTicks == 0) {
            this.setState(SONIC_STATE, false);
            this.dataWatcher.updateObject(SONIC_TARGET_WATCHER, -1);
            this.sonicCooldown = SONIC_COOLDOWN;
        }
        this.syncStateTicks();
    }

    private void fireSonicBoom(EntityLivingBase target) {
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                AncientCitySounds.WARDEN_SONIC_BOOM.toString(), 3.0F, 1.0F);
        EntityDamageResult result = target.attackEntityFrom(new Damage(new SonicBoomDamageSource(this), 10.0F));
        if (result == null || !result.entityLostHealth()) {
            return;
        }

        double dx = target.posX - this.posX;
        double dy = target.getEyePosY() - this.getEyePosY();
        double dz = target.posZ - this.posZ;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 0.001D) {
            return;
        }
        double resistance = Math.max(0.0D, Math.min(1.0D,
                target.getEntityAttributeValue(SharedMonsterAttributes.knockbackResistance)));
        target.addVelocity(dx / length * 2.5D * (1.0D - resistance),
                dy / length * 0.5D * (1.0D - resistance),
                dz / length * 2.5D * (1.0D - resistance));
    }

    private void setAttackTargetDirect(EntityLivingBase target) {
        this.roarTargetId = null;
        this.roaringTicks = 0;
        this.setState(ROARING_STATE, false);
        this.setTarget(target);
        this.sonicCooldown = INITIAL_SONIC_COOLDOWN;
        this.resetDiggingCooldown();
    }

    private EntityLivingBase findLoadedEntity(UUID id) {
        if (id == null) {
            return null;
        }
        for (Object value : this.worldObj.loadedEntityList) {
            if (value instanceof EntityLivingBase living && id.equals(living.getUniqueID())) {
                return living;
            }
        }
        return null;
    }

    private void resetDiggingCooldown() {
        this.diggingCooldown = DIGGING_COOLDOWN;
    }

    private void stopMoving() {
        this.getNavigator().clearPathEntity();
        this.motionX = 0.0D;
        this.motionZ = 0.0D;
    }

    private boolean hasExclusiveState() {
        return this.dataWatcher.getWatchableObjectByte(STATE_WATCHER) != 0;
    }

    private boolean isDiggingOrEmerging() {
        return this.isDigging() || this.isEmerging();
    }

    private void clearExclusiveStates() {
        this.emergingTicks = 0;
        this.sonicTicks = 0;
        this.roaringTicks = 0;
        this.sniffingTicks = 0;
        this.diggingTicks = 0;
        this.dataWatcher.updateObject(STATE_WATCHER, (byte) 0);
        this.dataWatcher.updateObject(STATE_TICKS_WATCHER, 0);
        this.dataWatcher.updateObject(SONIC_TARGET_WATCHER, -1);
    }

    private void updatePoseDimensions() {
        boolean shouldBeCompact = this.isDiggingOrEmerging();
        if (shouldBeCompact != this.compactDimensions) {
            this.setSize(0.9F, shouldBeCompact ? 1.0F : 2.9F);
            this.compactDimensions = shouldBeCompact;
        }
    }

    private void syncStateTicks() {
        int ticks = this.emergingTicks > 0 ? this.emergingTicks
                : this.diggingTicks > 0 ? this.diggingTicks
                : this.roaringTicks > 0 ? this.roaringTicks
                : this.sniffingTicks > 0 ? this.sniffingTicks : this.sonicTicks;
        this.dataWatcher.updateObject(STATE_TICKS_WATCHER, ticks);
    }

    @Override
    public EntityDamageResult attackEntityFrom(Damage damage) {
        if (this.isDiggingOrEmerging()) {
            return null;
        }
        EntityDamageResult result = super.attackEntityFrom(damage);
        Entity responsible = damage.getSource().getResponsibleEntity();
        if (!this.worldObj.isRemote && responsible instanceof EntityLivingBase living
                && this.canTargetEntity(living)) {
            this.increaseAngerAt(living, ANGRY_THRESHOLD + 20, false);
            if (this.getTarget() == null
                    && (damage.getSource().getImmediateEntity() == responsible
                    || this.getDistanceSqToEntity(living) <= 25.0D)) {
                this.setAttackTargetDirect(living);
            }
        }
        return result;
    }

    @Override
    public EntityDamageResult attackEntityAsMob(Entity target) {
        EntityDamageResult result = super.attackEntityAsMob(target);
        this.sonicCooldown = SONIC_COOLDOWN;
        if (result != null && result.entityWasNegativelyAffected() && target instanceof EntityLivingBase living) {
            this.applyMeleeKnockback(living);
        }
        if (!this.worldObj.isRemote) {
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ,
                    AncientCitySounds.WARDEN_ATTACK_IMPACT.toString(), 10.0F, 1.0F);
        }
        return result;
    }

    private void applyMeleeKnockback(EntityLivingBase target) {
        double dx = target.posX - this.posX;
        double dz = target.posZ - this.posZ;
        double horizontalLength = Math.sqrt(dx * dx + dz * dz);
        if (horizontalLength < 0.001D) {
            return;
        }
        double resistance = Math.max(0.0D, Math.min(1.0D,
                target.getEntityAttributeValue(SharedMonsterAttributes.knockbackResistance)));
        double strength = 0.75D * (1.0D - resistance);
        if (strength <= 0.0D) {
            return;
        }
        target.motionX = target.motionX / 2.0D + dx / horizontalLength * strength;
        target.motionZ = target.motionZ / 2.0D + dz / horizontalLength * strength;
        if (target.onGround) {
            target.motionY = Math.min(0.4D, target.motionY / 2.0D + strength);
        }
        target.velocityChanged = true;
        this.motionX *= 0.6D;
        this.motionZ *= 0.6D;
    }

    @Override
    protected void collideWithEntity(Entity entity) {
        if (!this.worldObj.isRemote && this.touchCooldown == 0 && !this.isDiggingOrEmerging()) {
            this.touchCooldown = TOUCH_COOLDOWN;
            if (entity instanceof EntityLivingBase living) {
                this.increaseAngerAt(living, 35, true);
            }
            this.setDisturbanceLocation(MathHelper.floor_double(entity.posX),
                    MathHelper.floor_double(entity.posY), MathHelper.floor_double(entity.posZ));
        }
        super.collideWithEntity(entity);
    }

    @Override
    protected void collideWithNearbyEntities() {
        if (!this.isDiggingOrEmerging()) {
            super.collideWithNearbyEntities();
        }
    }

    @Override
    public boolean canBePushed() {
        return !this.isDiggingOrEmerging() && super.canBePushed();
    }

    @Override
    protected void playStepSound(int x, int y, int z, int blockId) {
        this.playSound(AncientCitySounds.WARDEN_STEP.toString(), 10.0F, 1.0F);
    }

    public static void applyDarknessAround(World world, double x, double y, double z, double radius) {
        double radiusSquared = radius * radius;
        for (Object value : world.playerEntities) {
            EntityPlayer player = (EntityPlayer) value;
            PotionEffect current = player.getActivePotionEffect(Potion.blindness);
            if (player.isEntityAlive() && player.getDistanceSq(x, y, z) <= radiusSquared
                    && (current == null || current.getDuration() < DARKNESS_REFRESH_LIMIT)) {
                player.addPotionEffect(new PotionEffect(Potion.blindness.id, DARKNESS_DURATION, 0));
            }
        }
    }

    public boolean isEmerging() {
        return this.hasState(EMERGING_STATE);
    }

    public boolean isSonicCharging() {
        return this.hasState(SONIC_STATE);
    }

    public boolean isRoaring() {
        return this.hasState(ROARING_STATE);
    }

    public boolean isSniffing() {
        return this.hasState(SNIFFING_STATE);
    }

    public boolean isDigging() {
        return this.hasState(DIGGING_STATE);
    }

    private boolean hasState(int state) {
        return (this.dataWatcher.getWatchableObjectByte(STATE_WATCHER) & state) != 0;
    }

    private void setState(int flag, boolean enabled) {
        byte state = this.dataWatcher.getWatchableObjectByte(STATE_WATCHER);
        this.dataWatcher.updateObject(STATE_WATCHER,
                enabled ? (byte) (state | flag) : (byte) (state & ~flag));
    }

    private float getStateAnimationTime(int state, int duration, float partialTick) {
        if (!this.hasState(state)) {
            return 0.0F;
        }
        int remaining = this.dataWatcher.getWatchableObjectInt(STATE_TICKS_WATCHER);
        return Math.max(0.0F, duration - remaining + partialTick) / 20.0F;
    }

    public float getEmergingAnimationTime(float partialTick) {
        return this.getStateAnimationTime(EMERGING_STATE, EMERGING_TICKS, partialTick);
    }

    public float getSonicAnimationTime(float partialTick) {
        return this.getStateAnimationTime(SONIC_STATE, SONIC_DURATION, partialTick);
    }

    public float getRoaringAnimationTime(float partialTick) {
        return this.getStateAnimationTime(ROARING_STATE, ROARING_TICKS, partialTick);
    }

    public float getSniffingAnimationTime(float partialTick) {
        return this.getStateAnimationTime(SNIFFING_STATE, SNIFFING_TICKS, partialTick);
    }

    public float getDiggingAnimationTime(float partialTick) {
        return this.getStateAnimationTime(DIGGING_STATE, DIGGING_TICKS, partialTick);
    }

    public int getSonicElapsedTicks() {
        if (!this.isSonicCharging()) {
            return -1;
        }
        return SONIC_DURATION - this.dataWatcher.getWatchableObjectInt(STATE_TICKS_WATCHER);
    }

    public int getSonicTargetEntityId() {
        return this.dataWatcher.getWatchableObjectInt(SONIC_TARGET_WATCHER);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setInteger("SonicCooldown", this.sonicCooldown);
        nbt.setInteger("SonicTicks", this.sonicTicks);
        nbt.setInteger("EmergingTicks", this.emergingTicks);
        nbt.setInteger("RoaringTicks", this.roaringTicks);
        nbt.setInteger("SniffingTicks", this.sniffingTicks);
        nbt.setInteger("DiggingTicks", this.diggingTicks);
        nbt.setInteger("DiggingCooldown", this.diggingCooldown);
        nbt.setInteger("SniffingCooldown", this.sniffingCooldown);
        nbt.setInteger("VibrationCooldown", this.vibrationCooldown);
        nbt.setInteger("DisturbanceTicks", this.disturbanceTicks);
        nbt.setInteger("DisturbanceX", this.disturbanceX);
        nbt.setInteger("DisturbanceY", this.disturbanceY);
        nbt.setInteger("DisturbanceZ", this.disturbanceZ);
        if (this.roarTargetId != null) {
            nbt.setLong("RoarTargetMost", this.roarTargetId.getMostSignificantBits());
            nbt.setLong("RoarTargetLeast", this.roarTargetId.getLeastSignificantBits());
        }
        NBTTagList angerList = new NBTTagList();
        for (Map.Entry<UUID, Integer> value : this.angerByTarget.entrySet()) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setLong("UUIDMost", value.getKey().getMostSignificantBits());
            entry.setLong("UUIDLeast", value.getKey().getLeastSignificantBits());
            entry.setInteger("Anger", value.getValue());
            angerList.appendTag(entry);
        }
        nbt.setTag("Anger", angerList);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.sonicCooldown = nbt.hasKey("SonicCooldown")
                ? Math.max(0, nbt.getInteger("SonicCooldown")) : INITIAL_SONIC_COOLDOWN;
        this.sonicTicks = clampTimer(nbt.getInteger("SonicTicks"), SONIC_DURATION);
        this.emergingTicks = clampTimer(nbt.getInteger("EmergingTicks"), EMERGING_TICKS);
        this.roaringTicks = clampTimer(nbt.getInteger("RoaringTicks"), ROARING_TICKS);
        this.sniffingTicks = clampTimer(nbt.getInteger("SniffingTicks"), SNIFFING_TICKS);
        this.diggingTicks = clampTimer(nbt.getInteger("DiggingTicks"), DIGGING_TICKS);
        this.diggingCooldown = nbt.hasKey("DiggingCooldown")
                ? clampTimer(nbt.getInteger("DiggingCooldown"), DIGGING_COOLDOWN) : DIGGING_COOLDOWN;
        this.sniffingCooldown = clampTimer(nbt.getInteger("SniffingCooldown"), 200);
        this.vibrationCooldown = clampTimer(nbt.getInteger("VibrationCooldown"), VIBRATION_COOLDOWN);
        this.disturbanceTicks = clampTimer(nbt.getInteger("DisturbanceTicks"), DISTURBANCE_TICKS);
        this.disturbanceX = nbt.getInteger("DisturbanceX");
        this.disturbanceY = nbt.getInteger("DisturbanceY");
        this.disturbanceZ = nbt.getInteger("DisturbanceZ");
        this.roarTargetId = nbt.hasKey("RoarTargetMost") && nbt.hasKey("RoarTargetLeast")
                ? new UUID(nbt.getLong("RoarTargetMost"), nbt.getLong("RoarTargetLeast")) : null;
        this.angerByTarget.clear();
        NBTTagList angerList = nbt.getTagList("Anger");
        for (int i = 0; i < angerList.tagCount(); ++i) {
            NBTBase value = angerList.tagAt(i);
            if (value instanceof NBTTagCompound entry) {
                UUID targetId = new UUID(entry.getLong("UUIDMost"), entry.getLong("UUIDLeast"));
                this.angerByTarget.put(targetId,
                        Math.max(0, Math.min(MAX_ANGER, entry.getInteger("Anger"))));
            }
        }
        this.dataWatcher.updateObject(STATE_WATCHER, (byte) 0);
        this.dataWatcher.updateObject(SONIC_TARGET_WATCHER, -1);
        this.setState(EMERGING_STATE, this.emergingTicks > 0);
        this.setState(DIGGING_STATE, this.diggingTicks > 0);
        this.setState(ROARING_STATE, this.roaringTicks > 0);
        this.setState(SNIFFING_STATE, this.sniffingTicks > 0);
        this.setState(SONIC_STATE, this.sonicTicks > 0);
        this.syncStateTicks();
        this.dataWatcher.updateObject(ANGER_WATCHER, this.getActiveAnger());
    }

    private static int clampTimer(int value, int maximum) {
        return Math.max(0, Math.min(maximum, value));
    }

    @Override
    protected String getLivingSound() {
        if (this.isRoaring() || this.isDiggingOrEmerging()) {
            return null;
        }
        int anger = this.dataWatcher.getWatchableObjectInt(ANGER_WATCHER);
        if (anger >= ANGRY_THRESHOLD) {
            return AncientCitySounds.WARDEN_ANGRY.toString();
        }
        return anger >= 40 ? AncientCitySounds.WARDEN_AGITATED.toString()
                : AncientCitySounds.WARDEN_AMBIENT.toString();
    }

    @Override
    protected String getHurtSound() {
        return AncientCitySounds.WARDEN_HURT.toString();
    }

    @Override
    protected String getDeathSound() {
        return AncientCitySounds.WARDEN_DEATH.toString();
    }

    public float getTendrilAnimation(float partialTick) {
        return (this.previousTendrilAnimation
                + (this.tendrilAnimation - this.previousTendrilAnimation) * partialTick) / 10.0F;
    }

    public float getHeartAnimation(float partialTick) {
        return (this.previousHeartAnimation
                + (this.heartAnimation - this.previousHeartAnimation) * partialTick) / 10.0F;
    }

    private static final class EntityAIWardenState extends EntityAIBase {
        private final EntityWarden warden;

        private EntityAIWardenState(EntityWarden warden) {
            this.warden = warden;
            this.setMutexBits(7);
        }

        @Override
        public boolean shouldExecute() {
            return this.warden.hasExclusiveState();
        }

        @Override
        public boolean continueExecuting() {
            return this.warden.hasExclusiveState();
        }

        @Override
        public boolean isInterruptible() {
            return false;
        }

        @Override
        public void startExecuting() {
            this.warden.stopMoving();
        }

        @Override
        public void updateTask() {
            this.warden.stopMoving();
        }
    }

    private static final class EntityAIWardenAttack extends EntityAIBase {
        private static final int ATTACK_INTERVAL = 18;
        private final EntityWarden warden;
        private int attackCooldown;
        private int pathCooldown;

        private EntityAIWardenAttack(EntityWarden warden) {
            this.warden = warden;
            this.setMutexBits(3);
        }

        @Override
        public boolean shouldExecute() {
            EntityLivingBase target = this.warden.getTarget();
            return target != null && this.warden.canTargetEntity(target) && !this.warden.hasExclusiveState();
        }

        @Override
        public boolean continueExecuting() {
            return this.shouldExecute();
        }

        @Override
        public void resetTask() {
            this.warden.getNavigator().clearPathEntity();
        }

        @Override
        public void updateTask() {
            EntityLivingBase target = this.warden.getTarget();
            if (target == null) {
                return;
            }
            this.warden.getLookHelper().setLookPositionWithEntity(target, 30.0F, 30.0F);
            if (--this.pathCooldown <= 0) {
                this.pathCooldown = 5;
                this.warden.getNavigator().tryMoveToEntityLiving(target, 1.2D);
            }
            if (this.attackCooldown > 0) {
                --this.attackCooldown;
            }
            if (this.attackCooldown == 0 && this.warden.hasLineOfStrikeAndTargetIsWithinStrikingDistance(target)) {
                this.attackCooldown = ATTACK_INTERVAL;
                this.warden.swingArm();
                this.warden.attackEntityAsMob(target);
            }
        }
    }

    private static final class SonicBoomDamageSource extends DamageSource {
        private final EntityWarden owner;

        private SonicBoomDamageSource(EntityWarden owner) {
            super("sonic_boom");
            this.owner = owner;
            this.setDamageBypassesMundaneArmor();
        }

        @Override
        public Entity getResponsibleEntity() {
            return this.owner;
        }

        @Override
        public Entity getImmediateEntity() {
            return this.owner;
        }
    }
}
