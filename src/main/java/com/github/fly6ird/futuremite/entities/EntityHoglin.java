package com.github.fly6ird.futuremite.entities;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.entities.ai.EntityAINearestAttackableTarget;
import com.github.fly6ird.futuremite.entities.ai.HoglinAttackTargetSelector;
import net.minecraft.Block;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityAIAttackOnCollide;
import net.minecraft.EntityAIMate;
import net.minecraft.EntityAISwimming;
import net.minecraft.EntityAIWander;
import net.minecraft.EntityAIWatchClosest;
import net.minecraft.EntityAnimal;
import net.minecraft.EntityAgeable;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityLivingData;
import net.minecraft.EntityPlayer;
import net.minecraft.IMob;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;
import net.minecraft.WorldClient;

public class EntityHoglin extends EntityAnimal implements IMob {
    private static final int DATA_FLAGS = 18;
    private static final int FLAG_RETREATING = 1;
    private static final int CONVERSION_TICKS = 300;

    private int ticksInOverworld;
    private int attackCooldown;
    private int fungusCheckCooldown;
    private int dataAttackAnimationId;
    private boolean hadAttackTarget;

    public EntityHoglin(World world) {
        this(world, false);
    }

    protected EntityHoglin(World world, boolean zoglin) {
        super(world);
        this.setSize(1.396F, 1.4F);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIAttackOnCollide(this, 1.0D, true));
        if (!zoglin) {
            this.tasks.addTask(2, new EntityAIMate(this, 1.0D));
        }
        this.tasks.addTask(6, new EntityAIWander(this, 0.8D));
        this.tasks.addTask(7, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        if (zoglin) {
            this.targetTasks.addTask(1, new EntityAINearestAttackableTarget(
                    this, EntityLivingBase.class, 10, true, false, new HoglinAttackTargetSelector()));
        } else {
            this.targetTasks.addTask(1, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 10, true));
        }
    }

    public EntityHoglin(WorldClient world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_FLAGS, (byte) 0);
        this.dataAttackAnimationId = this.dataWatcher.addObject(this.dataWatcher.getNextAvailableId(), 0);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(40.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setAttribute(0.3D);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setAttribute(6.0D);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setAttribute(0.6D);
    }

    @Override
    public boolean canSpawnInShallowWater() {
        return false;
    }

    @Override
    public int getExperienceValue() {
        return this.isChild() && !this.isZoglin() ? 3 : 5;
    }

    public boolean isZoglin() {
        return false;
    }

    public boolean isRetreating() {
        return (this.dataWatcher.getWatchableObjectByte(DATA_FLAGS) & FLAG_RETREATING) != 0;
    }

    public int getAttackAnimationRemainingTicks() {
        return this.dataWatcher.getWatchableObjectInt(this.dataAttackAnimationId);
    }

    private void setRetreating(boolean retreating) {
        byte flags = this.dataWatcher.getWatchableObjectByte(DATA_FLAGS);
        this.dataWatcher.updateObject(DATA_FLAGS, (byte) (retreating
                ? flags | FLAG_RETREATING
                : flags & ~FLAG_RETREATING));
    }

    @Override
    public boolean willEat(ItemStack stack) {
        return !this.isZoglin() && stack != null && stack.itemID == Blocks.crimsonFungus.blockID
                && super.canEat();
    }

    @Override
    public boolean canMateWith(EntityAnimal other) {
        return !this.isZoglin() && other instanceof EntityHoglin && !((EntityHoglin) other).isZoglin()
                && super.canMateWith(other);
    }

    @Override
    public EntityAgeable createChild(EntityAgeable other) {
        return other instanceof EntityHoglin && !this.isZoglin()
                ? new EntityHoglin(this.worldObj) : null;
    }

    @Override
    public EntityLivingData onSpawnWithEgg(EntityLivingData data) {
        EntityLivingData result = super.onSpawnWithEgg(data);
        if (this.rand.nextFloat() < 0.2F) {
            this.setGrowingAge(-24000);
        }
        return result;
    }

    @Override
    public EntityDamageResult attackEntityAsMob(Entity target) {
        if (this.attackCooldown > 0 || target == null) {
            return null;
        }

        this.attackCooldown = this.isChild() ? 15 : 40;
        this.dataWatcher.updateObject(this.dataAttackAnimationId, 10);
        this.playSound(this.isZoglin() ? "futuremite:mob.zoglin.attack" : "futuremite:mob.hoglin.attack",
                1.0F, 1.0F);
        float damage = this.isChild() ? 0.5F : (float) this.getEntityAttribute(
                SharedMonsterAttributes.attackDamage).getAttributeValue();
        EntityDamageResult result = target.attackEntityFrom(new Damage(DamageSource.causeMobDamage(this), damage));
        if (result != null && result.entityWasNegativelyAffected()) {
            target.addVelocity(-Math.sin(Math.toRadians(this.rotationYaw)) * 0.8D,
                    this.isChild() ? 0.2D : 0.6D,
                    Math.cos(Math.toRadians(this.rotationYaw)) * 0.8D);
            target.velocityChanged = true;
        }
        return result;
    }

    @Override
    public EntityDamageResult attackEntityFrom(Damage damage) {
        EntityDamageResult result = super.attackEntityFrom(damage);
        Entity attacker = damage.getSource().getResponsibleEntity();
        if (result != null && attacker instanceof EntityLivingBase) {
            if (this.isChild() && !this.isZoglin()) {
                this.fleeFrom((EntityLivingBase) attacker);
            } else if (this.isRetaliationTarget(attacker)) {
                this.setAttackTarget((EntityLivingBase) attacker);
            }
        }
        return result;
    }

    private boolean isRetaliationTarget(Entity attacker) {
        if (this.isZoglin()) {
            return !(attacker instanceof EntityZoglin);
        }
        return !(attacker instanceof EntityHoglin) || attacker instanceof EntityZoglin;
    }

    private void fleeFrom(EntityLivingBase attacker) {
        double awayX = this.posX - attacker.posX;
        double awayZ = this.posZ - attacker.posZ;
        double length = Math.sqrt(awayX * awayX + awayZ * awayZ);
        if (length > 0.0D) {
            this.getNavigator().tryMoveToXYZ(this.posX + awayX / length * 8.0D,
                    this.posY, this.posZ + awayZ / length * 8.0D, 1.3D);
        }
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        int attackTicks = this.getAttackAnimationRemainingTicks();
        if (attackTicks > 0) {
            this.dataWatcher.updateObject(this.dataAttackAnimationId, attackTicks - 1);
        }
        if (this.worldObj.isRemote) {
            return;
        }

        if (this.attackCooldown > 0) {
            this.attackCooldown--;
        }
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setAttribute(
                this.isChild() ? 0.5D : 6.0D);
        boolean hasAttackTarget = this.getAttackTarget() != null;
        if (hasAttackTarget && !this.hadAttackTarget) {
            this.playSound(this.isZoglin() ? "futuremite:mob.zoglin.angry" : "futuremite:mob.hoglin.angry",
                    1.0F, 1.0F);
        }
        this.hadAttackTarget = hasAttackTarget;
        if (this.fungusCheckCooldown-- <= 0) {
            this.fungusCheckCooldown = 20;
            this.updateWarpedFungusAvoidance();
        }

        if (this.isZoglin()) {
            return;
        }
        if (!this.worldObj.isTheNether()) {
            if (++this.ticksInOverworld > CONVERSION_TICKS) {
                this.convertToZoglin();
            }
        } else {
            this.ticksInOverworld = 0;
        }
    }

    private void updateWarpedFungusAvoidance() {
        if (this.isZoglin()) {
            this.setRetreating(false);
            return;
        }

        int centerX = (int) Math.floor(this.posX);
        int centerY = (int) Math.floor(this.posY);
        int centerZ = (int) Math.floor(this.posZ);
        for (int x = centerX - 6; x <= centerX + 6; x++) {
            for (int z = centerZ - 6; z <= centerZ + 6; z++) {
                for (int y = centerY - 2; y <= centerY + 2; y++) {
                    if (this.worldObj.getBlock(x, y, z) == Blocks.warpedFungus) {
                        this.setRetreating(true);
                        this.setAttackTarget(null);
                        double awayX = this.posX - (x + 0.5D);
                        double awayZ = this.posZ - (z + 0.5D);
                        double length = Math.sqrt(awayX * awayX + awayZ * awayZ);
                        if (length > 0.0D) {
                            this.getNavigator().tryMoveToXYZ(this.posX + awayX / length * 8.0D,
                                    this.posY, this.posZ + awayZ / length * 8.0D, 1.2D);
                        }
                        return;
                    }
                }
            }
        }
        this.setRetreating(false);
    }

    private void convertToZoglin() {
        EntityZoglin zoglin = new EntityZoglin(this.worldObj);
        zoglin.copyLocationAndAnglesFrom(this);
        zoglin.onSpawnWithEgg(null);
        zoglin.setGrowingAge(this.getGrowingAge());
        zoglin.setHealth(Math.min(this.getHealth(), zoglin.getMaxHealth()));
        zoglin.addPotionEffect(new PotionEffect(Potion.confusion.id, 200, 0));
        this.worldObj.spawnEntityInWorld(zoglin);
        this.playSound("futuremite:mob.hoglin.converted", 1.0F, 1.0F);
        this.setDead();
    }

    @Override
    public boolean getCanSpawnHere(boolean performLightCheck) {
        int x = (int) Math.floor(this.posX);
        int y = (int) Math.floor(this.boundingBox.minY);
        int z = (int) Math.floor(this.posZ);
        Block ground = this.worldObj.getBlock(x, y - 1, z);
        return this.worldObj.isTheNether()
                && (ground == Block.netherrack || ground == Blocks.crimsonNylium)
                && this.worldObj.checkNoEntityCollision(this.boundingBox)
                && this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox).isEmpty();
    }

    @Override
    protected void dropFewItems(boolean recentlyHitByPlayer, DamageSource source) {
        int count = 2 + this.rand.nextInt(3)
                + this.rand.nextInt(1 + source.getButcheringModifier());
        for (int i = 0; i < count; i++) {
            this.dropItem(this.isBurning() ? Item.porkCooked : Item.porkRaw);
        }
        if (this.rand.nextInt(3) == 0) {
            this.dropItem(Item.leather);
        }
    }

    @Override
    protected String getLivingSound() {
        if (this.isRetreating()) {
            return "futuremite:mob.hoglin.retreat";
        }
        return this.getAttackTarget() == null
                ? "futuremite:mob.hoglin.idle" : "futuremite:mob.hoglin.angry";
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:mob.hoglin.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:mob.hoglin.death";
    }

    @Override
    protected void playStepSound(int x, int y, int z, int blockId) {
        this.playSound("futuremite:mob.hoglin.step", 0.15F, 1.0F);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.ticksInOverworld = nbt.getInteger("TimeInOverworld");
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setInteger("TimeInOverworld", this.ticksInOverworld);
    }
}
