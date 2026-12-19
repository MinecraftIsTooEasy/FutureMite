package com.github.fly6ird.futuremite.entities;

import net.minecraft.Block;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityAIHurtByTarget;
import net.minecraft.EntityAIMate;
import net.minecraft.EntityAINearestAttackableTarget;
import net.minecraft.EntityAISwimming;
import net.minecraft.EntityAIWander;
import net.minecraft.EntityAIWatchClosest;
import net.minecraft.EntityAgeable;
import net.minecraft.EntityAnimal;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityLivingData;
import net.minecraft.EntityPlayer;
import net.minecraft.EntityWolf;
import net.minecraft.AnimalChest;
import net.minecraft.InventoryBasic;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.SharedMonsterAttributes;
import net.minecraft.World;
import net.minecraft.WorldClient;

public final class EntityLlama extends net.minecraft.EntityHorse {
    private static final int VARIANT_COUNT = 4;
    private static final int DECOR_NONE = -1;

    private int dataVariantId;
    private int dataStrengthId;
    private int dataCarpetId;
    private int spitCooldown;
    private AnimalChest llamaInventory;
    private EntityLlama caravanHead;
    private EntityLlama caravanTail;

    public EntityLlama(World world) {
        super(world);
        this.setSize(0.9F, 1.87F);
        this.setHorseType(1);
        this.setStrength(3);
        this.createLlamaInventory();
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIMate(this, 1.0D));
        this.tasks.addTask(2, new EntityAILlamaFollowCaravan(this, 2.1D));
        this.tasks.addTask(5, new EntityAIWander(this, 0.7D));
        this.tasks.addTask(7, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityWolf.class, 10, true));
    }

    public EntityLlama(WorldClient world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataVariantId = this.dataWatcher.addObject(this.dataWatcher.getNextAvailableId(), Integer.valueOf(0));
        this.dataStrengthId = this.dataWatcher.addObject(this.dataWatcher.getNextAvailableId(), Integer.valueOf(3));
        this.dataCarpetId = this.dataWatcher.addObject(this.dataWatcher.getNextAvailableId(), Integer.valueOf(DECOR_NONE));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(15.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setAttribute(0.175D);
    }

    public int getVariant() {
        return this.dataWatcher.getWatchableObjectInt(this.dataVariantId);
    }

    public void setVariant(int variant) {
        this.dataWatcher.updateObject(this.dataVariantId, Math.floorMod(variant, VARIANT_COUNT));
    }

    public int getStrength() {
        return Math.max(1, Math.min(5, this.dataWatcher.getWatchableObjectInt(this.dataStrengthId)));
    }

    private void setStrength(int strength) {
        this.dataWatcher.updateObject(this.dataStrengthId, Math.max(1, Math.min(5, strength)));
        this.createLlamaInventory();
    }

    public int getCarpetColor() {
        return this.dataWatcher.getWatchableObjectInt(this.dataCarpetId);
    }

    private void setCarpetColor(int color) {
        this.dataWatcher.updateObject(this.dataCarpetId, color < 0 ? DECOR_NONE : color & 15);
    }

    public boolean hasCarpet() {
        return this.getCarpetColor() != DECOR_NONE;
    }

    @Override
    public EntityLivingData onSpawnWithEgg(EntityLivingData data) {
        if (!(data instanceof EntityLlamaSpawnData)) {
            data = new EntityLlamaSpawnData(this.rand.nextInt(VARIANT_COUNT));
        }
        EntityLlamaSpawnData spawnData = (EntityLlamaSpawnData) data;
        EntityLivingData result = super.onSpawnWithEgg(data);
        this.setHorseType(1);
        this.setVariant(spawnData.variant);
        int strengthLimit = this.rand.nextFloat() < 0.04F ? 5 : 3;
        this.setStrength(1 + this.rand.nextInt(strengthLimit));
        return result;
    }

    @Override
    public EntityAgeable createChild(EntityAgeable other) {
        if (!(other instanceof EntityLlama)) {
            return null;
        }

        EntityLlama child = new EntityLlama(this.worldObj);
        EntityLlama mate = (EntityLlama) other;
        child.setVariant(this.rand.nextBoolean() ? this.getVariant() : mate.getVariant());
        int childStrength = this.rand.nextInt(Math.max(this.getStrength(), mate.getStrength())) + 1;
        if (this.rand.nextFloat() < 0.03F) {
            childStrength++;
        }
        child.setStrength(childStrength);
        child.setHorseType(1);
        return child;
    }

    @Override
    public boolean canMateWith(EntityAnimal other) {
        return other instanceof EntityLlama && super.canMateWith(other);
    }

    @Override
    public boolean tryOpenGUI(EntityPlayer player) {
        if (!this.isTame() || !this.isChested() || player.onServer() && this.riddenByEntity != null
                && this.riddenByEntity != player) {
            return false;
        }
        if (player.onServer()) {
            player.displayGUIHorse(this, this.llamaInventory);
        }
        return true;
    }

    @Override
    public boolean onEntityRightClicked(EntityPlayer player, ItemStack stack) {
        if (stack != null && stack.itemID == Block.carpet.blockID && this.isTame() && !this.hasCarpet()) {
            if (player.onServer()) {
                this.setCarpetColor(stack.getItemDamage());
                if (!player.inCreativeMode()) {
                    player.convertOneOfHeldItem(null);
                }
                this.playSound("futuremite:mob.llama.swag", 0.5F, 1.0F);
            }
            return true;
        }

        if (stack != null && stack.itemID == Block.chest.blockID && this.isTame() && !this.isChested()) {
            if (player.onServer()) {
                this.setChested(true);
                this.createLlamaInventory();
                if (!player.inCreativeMode()) {
                    player.convertOneOfHeldItem(null);
                }
                this.playSound("futuremite:mob.llama.chest", 1.0F, 1.0F);
            }
            return true;
        }

        if (player.isSneaking() && this.isTame()) {
            return this.tryOpenGUI(player);
        }

        if (stack == null && !this.isTame() && this.isAdultHorse()) {
            if (player.onServer()) {
                int temper = this.increaseTemper(5);
                if (this.rand.nextInt(this.getMaxTemper()) < temper) {
                    this.setTamedBy(player);
                } else {
                    this.makeHorseRearWithSound();
                }
            }
            return true;
        }

        if (stack != null && (stack.itemID == Item.wheat.itemID || stack.itemID == Item.getItem(net.minecraft.Block.hay).itemID)) {
            return super.onEntityRightClicked(player, stack);
        }
        return false;
    }

    @Override
    public int getMaxTemper() {
        return 30;
    }

    public void leaveCaravan() {
        if (this.caravanHead != null) {
            this.caravanHead.caravanTail = null;
        }
        this.caravanHead = null;
    }

    public void joinCaravan(EntityLlama head) {
        this.caravanHead = head;
        head.caravanTail = this;
    }

    public boolean hasCaravanTail() {
        return this.caravanTail != null;
    }

    public boolean inCaravan() {
        return this.caravanHead != null;
    }

    public EntityLlama getCaravanHead() {
        return this.caravanHead;
    }

    private void createLlamaInventory() {
        int slots = this.isChested() ? 2 + this.getStrength() * 3 : 2;
        AnimalChest previous = this.llamaInventory;
        this.llamaInventory = new AnimalChest("LlamaChest", slots);
        if (previous != null) {
            int count = Math.min(previous.getSizeInventory(), slots);
            for (int slot = 0; slot < count; slot++) {
                ItemStack stack = previous.getStackInSlot(slot);
                if (stack != null) {
                    this.llamaInventory.setInventorySlotContents(slot, stack.copy());
                }
            }
        }
    }

    @Override
    public void onInventoryChanged(InventoryBasic inventory) {
        if (inventory == this.llamaInventory) {
            return;
        }
        super.onInventoryChanged(inventory);
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (this.worldObj.isRemote || this.llamaInventory == null) {
            return;
        }
        for (int slot = 0; slot < this.llamaInventory.getSizeInventory(); slot++) {
            ItemStack stack = this.llamaInventory.getStackInSlot(slot);
            if (stack != null) {
                this.dropItemStack(stack, 0.0F);
                this.llamaInventory.setInventorySlotContents(slot, null);
            }
        }
        if (this.hasCarpet()) {
            this.dropItemStack(new ItemStack(Block.carpet.blockID, 1, this.getCarpetColor()));
        }
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.worldObj.isRemote) {
            return;
        }

        if (this.spitCooldown > 0) {
            this.spitCooldown--;
        }
        EntityLivingBase target = this.getAttackTarget();
        if (target instanceof EntityWolf && this.spitCooldown == 0 && this.getDistanceSqToEntity(target) < 400.0D) {
            EntityLlamaSpit spit = new EntityLlamaSpit(this.worldObj, this, target);
            this.worldObj.spawnEntityInWorld(spit);
            this.playSound("futuremite:mob.llama.spit", 1.0F, 1.0F);
            this.spitCooldown = 40;
        }
    }

    @Override
    protected void dropFewItems(boolean recentlyHitByPlayer, DamageSource source) {
        int count = this.rand.nextInt(3);
        while (count-- > 0) {
            this.dropItem(Item.leather);
        }
    }

    @Override
    protected String getLivingSound() {
        return "futuremite:mob.llama.idle";
    }

    @Override
    protected String getAngrySoundName() {
        return "futuremite:mob.llama.angry";
    }

    @Override
    public void onFoodEaten(ItemStack stack) {
        super.onFoodEaten(stack);
        if (stack != null) {
            this.playSound("futuremite:mob.llama.eat", 1.0F, 1.0F);
        }
    }

    @Override
    protected String getHurtSound() {
        return "futuremite:mob.llama.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "futuremite:mob.llama.death";
    }

    @Override
    protected void playStepSound(int x, int y, int z, int blockId) {
        this.playSound("futuremite:mob.llama.step", 0.15F, 1.0F);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbt) {
        super.readEntityFromNBT(nbt);
        this.setVariant(nbt.getInteger("LlamaVariant"));
        this.setStrength(nbt.getInteger("LlamaStrength"));
        this.setCarpetColor(nbt.getInteger("LlamaCarpet"));
        this.createLlamaInventory();
        NBTTagList items = nbt.getTagList("LlamaItems");
        for (int i = 0; i < items.tagCount(); i++) {
            NBTTagCompound entry = (NBTTagCompound) items.tagAt(i);
            int slot = entry.getByte("Slot") & 255;
            if (slot < this.llamaInventory.getSizeInventory()) {
                this.llamaInventory.setInventorySlotContents(slot, ItemStack.loadItemStackFromNBT(entry));
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbt) {
        super.writeEntityToNBT(nbt);
        nbt.setInteger("LlamaVariant", this.getVariant());
        nbt.setInteger("LlamaStrength", this.getStrength());
        nbt.setInteger("LlamaCarpet", this.getCarpetColor());
        NBTTagList items = new NBTTagList();
        for (int slot = 0; slot < this.llamaInventory.getSizeInventory(); slot++) {
            ItemStack stack = this.llamaInventory.getStackInSlot(slot);
            if (stack != null) {
                NBTTagCompound entry = new NBTTagCompound();
                entry.setByte("Slot", (byte) slot);
                stack.writeToNBT(entry);
                items.appendTag(entry);
            }
        }
        nbt.setTag("LlamaItems", items);
    }
}
