package com.github.fly6ird.futuremite;

import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.blocks.BlockShulkerBox;
import com.github.fly6ird.futuremite.dispenser.ShulkerBoxDispenseBehavior;
import net.minecraft.Block;
import net.minecraft.BlockDispenser;
import net.minecraft.Item;
import com.github.fly6ird.futuremite.tileentities.TileEntityWoodSign;
import com.github.fly6ird.futuremite.entities.*;
import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.models.ModelPufferFish;
import com.github.fly6ird.futuremite.models.ModelTropicalFish;
import com.github.fly6ird.futuremite.render.RenderCampfireTileEntity;
import com.github.fly6ird.futuremite.render.TileEntityWoodSignRenderer;
import com.github.fly6ird.futuremite.render.entity.*;
import com.github.fly6ird.futuremite.sound.BambooSounds;
import com.github.fly6ird.futuremite.tileentities.TileEntityBarrel;
import com.github.fly6ird.futuremite.tileentities.TileEntityBeehive;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;
import com.github.fly6ird.futuremite.render.TileEntityShulkerBoxRenderer;
import com.github.fly6ird.futuremite.potion.FutureMITEPotions;
import net.minecraft.Potion;
import com.github.fly6ird.futuremite.tileentities.TileEntityCampfire;
import com.github.fly6ird.futuremite.tileentities.TileEntityGrindstone;
import com.github.fly6ird.futuremite.tileentities.TileEntitySmithingTable;
import com.google.common.eventbus.Subscribe;
import net.minecraft.ResourceLocation;
import net.xiaoyu233.fml.reload.event.*;
import net.xiaoyu233.fml.reload.utils.IdUtil;

public class EventListener {

    public static final Potion levitation = FutureMITEPotions.LEVITATION;

    @Subscribe
    public void onItemRegister(ItemRegistryEvent event) {
        //物品被注册事件
        Items.registerItems(event);
        Blocks.registerItemBlocks(event);
        ShulkerBoxDispenseBehavior shulkerBoxDispenser = new ShulkerBoxDispenseBehavior();
        for (Block block : Block.blocksList) {
            if (block instanceof BlockShulkerBox) {
                BlockDispenser.dispenseBehaviorRegistry.putObject(Item.itemsList[block.blockID], shulkerBoxDispenser);
            }
        }
        Blocks.furnaceRecipe();
    }

    @Subscribe
    public void onRecipeRegister(RecipeRegistryEvent event) {
        //合成方式被注册事件
        Items.registerRecipes(event);
        Blocks.registerRecipes(event);
    }

    //玩家登录事件
    @Subscribe
    public void onPlayerLoggedIn(PlayerLoggedInEvent event) {

    }

    public static final ResourceLocation barrelOpen = new ResourceLocation("futuremite", "block.barrel.open");
    public static final ResourceLocation barrelClose = new ResourceLocation("futuremite", "block.barrel.close");

    public static final ResourceLocation chainBreak = new ResourceLocation("futuremite", "block.chain.break");
    public static final ResourceLocation chainStep = new ResourceLocation("futuremite", "block.chain.step");

    public static final ResourceLocation newWoodDig = new ResourceLocation("futuremite", "dig.newwood");
    public static final ResourceLocation newWoodStep = new ResourceLocation("futuremite", "step.newwood");

    public static final ResourceLocation lanternBreak = new ResourceLocation("futuremite", "block.lantern.break");
    public static final ResourceLocation lanternPlace = new ResourceLocation("futuremite", "block.lantern.place");

    public static final ResourceLocation sweetBerryBushBreak = new ResourceLocation("futuremite", "block.sweet_berry_bush.break");
    public static final ResourceLocation sweetBerryBushPlace = new ResourceLocation("futuremite", "block.sweet_berry_bush.place");
    public static final ResourceLocation sweetBerryBushPick = new ResourceLocation("futuremite", "item.sweet_berries.pick_from_bush");
    public static final ResourceLocation caveVinesBreak = new ResourceLocation("futuremite", "block.cave_vines.break");
    public static final ResourceLocation fungusBreak = new ResourceLocation("futuremite", "block.fungus.break");
    public static final ResourceLocation beehiveShear = new ResourceLocation("futuremite", "block.beehive.shear");
    public static final ResourceLocation beehiveWork = new ResourceLocation("futuremite", "block.beehive.work");
    public static final ResourceLocation beehiveEnter = new ResourceLocation("futuremite", "block.beehive.enter");
    public static final ResourceLocation beehiveExit = new ResourceLocation("futuremite", "block.beehive.exit");
    public static final ResourceLocation beehiveDrip = new ResourceLocation("futuremite", "block.beehive.drip");
    public static final ResourceLocation bottleFill = new ResourceLocation("futuremite", "item.bottle.fill");
    public static final ResourceLocation honeyBottleDrink = new ResourceLocation("futuremite", "item.bottle.drink_honey");
    public static final ResourceLocation honeyBlockBreak = new ResourceLocation("futuremite", "block.honey_block.break");
    public static final ResourceLocation honeyBlockSlide = new ResourceLocation("futuremite", "block.honey_block.slide");
    public static final ResourceLocation honeyBlockStep = new ResourceLocation("futuremite", "block.honey_block.step");

    public static final ResourceLocation beeAggressive = new ResourceLocation("futuremite", "mob.bee.aggressive");
    public static final ResourceLocation beeDeath = new ResourceLocation("futuremite", "mob.bee.death");
    public static final ResourceLocation beeHurt = new ResourceLocation("futuremite", "mob.bee.hurt");
    public static final ResourceLocation beeLoop = new ResourceLocation("futuremite", "mob.bee.loop");
    public static final ResourceLocation beePollinate = new ResourceLocation("futuremite", "mob.bee.pollinate");
    public static final ResourceLocation beeSting = new ResourceLocation("futuremite", "mob.bee.sting");

    public static final ResourceLocation rabbitBunnyMurder = new ResourceLocation("futuremite", "mob.rabbit.bunnymurder");
    public static final ResourceLocation rabbitHop = new ResourceLocation("futuremite", "mob.rabbit.hop");
    public static final ResourceLocation rabbitHurt = new ResourceLocation("futuremite", "mob.rabbit.hurt");
    public static final ResourceLocation rabbitIdle = new ResourceLocation("futuremite", "mob.rabbit.Idle");

    public static final ResourceLocation campfireCrackle = new ResourceLocation("futuremite", "block.campfire.crackle");
    public static final ResourceLocation boatPaddleLand = new ResourceLocation("futuremite", "entity.boat.paddle_land");
    public static final ResourceLocation boatPaddleWater = new ResourceLocation("futuremite", "entity.boat.paddle_water");

    public static final ResourceLocation fishFlop = new ResourceLocation("futuremite", "entity.fish.flop");
    public static final ResourceLocation fishHurt = new ResourceLocation("futuremite", "entity.fish.hurt");
    public static final ResourceLocation fishSwim = new ResourceLocation("futuremite", "entity.fish.swim");
    public static final ResourceLocation pufferfishBlowOut = new ResourceLocation("futuremite", "entity.pufferfish.blow_out");
    public static final ResourceLocation pufferfishBlowUp = new ResourceLocation("futuremite", "entity.pufferfish.blow_up");
    public static final ResourceLocation pufferfishDeath = new ResourceLocation("futuremite", "entity.pufferfish.death");
    public static final ResourceLocation pufferfishHurt = new ResourceLocation("futuremite", "entity.pufferfish.hurt");
    public static final ResourceLocation pufferfishFlop = new ResourceLocation("futuremite", "entity.pufferfish.flop");
    public static final ResourceLocation pufferfishSting = new ResourceLocation("futuremite", "entity.pufferfish.sting");
    public static final ResourceLocation bucketEmptyFish = new ResourceLocation("futuremite", "item.bucket.empty_fish");
    public static final ResourceLocation bucketFillFish = new ResourceLocation("futuremite", "item.bucket.fill_fish");

    public static final ResourceLocation armorStandBreak = new ResourceLocation("futuremite", "entity.armorstand.break");
    public static final ResourceLocation armorStandHit = new ResourceLocation("futuremite", "entity.armorstand.hit");

    @Subscribe
    public void onSoundsRegister(SoundsRegisterEvent event) {
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.ambient"), 7);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.close"), 5);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.death"), 4);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.hurt"), 4);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.hurt_closed"), 5);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.open"), 5);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.shoot"), 4);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker.teleport"), 2);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker_bullet.hit"), 4);
        event.registerSound(new ResourceLocation("futuremite:entity.shulker_bullet.hurt"), 4);
        event.registerSound(new ResourceLocation("futuremite:block.shulker_box.open"));
        event.registerSound(new ResourceLocation("futuremite:block.shulker_box.close"));
        event.registerSound(new ResourceLocation("futuremite:block.hanging_sign.break"), 4);
        event.registerSound(new ResourceLocation("futuremite:block.hanging_sign.step"), 4);
        BambooSounds.register(event);

        event.registerSound(barrelOpen, 2);
        event.registerSound(barrelClose);

        event.registerSound(chainBreak, 4);
        event.registerSound(chainStep, 6);

        event.registerSound(newWoodDig, 4);
        event.registerSound(newWoodStep, 6);

        event.registerSound(lanternBreak, 6);
        event.registerSound(lanternPlace, 6);

        event.registerSound(sweetBerryBushBreak, 4);
        event.registerSound(sweetBerryBushPlace, 6);
        event.registerSound(sweetBerryBushPick, 2);
        event.registerSound(caveVinesBreak, 5);
        event.registerSound(fungusBreak, 6);
        event.registerSound(beehiveShear);
        event.registerSound(beehiveWork, 4);
        event.registerSound(beehiveEnter);
        event.registerSound(beehiveExit);
        event.registerSound(beehiveDrip, 6);
        event.registerSound(bottleFill, 4);
        event.registerSound(honeyBottleDrink, 3);
        event.registerSound(honeyBlockBreak, 5);
        event.registerSound(honeyBlockSlide, 4);
        event.registerSound(honeyBlockStep, 5);

        event.registerSound(beeAggressive, 3);
        event.registerSound(beeDeath, 2);
        event.registerSound(beeHurt, 3);
        event.registerSound(beeLoop, 5);
        event.registerSound(beePollinate, 4);
        event.registerSound(beeSting);

        event.registerSound(rabbitBunnyMurder);
        event.registerSound(rabbitHop, 4);
        event.registerSound(rabbitHurt, 4);
        event.registerSound(rabbitIdle, 4);

        event.registerSound(campfireCrackle, 6);

        event.registerSound(boatPaddleLand, 6);
        event.registerSound(boatPaddleWater, 8);

        event.registerSound(fishFlop, 4);
        event.registerSound(fishHurt, 4);
        event.registerSound(fishSwim, 7);
        event.registerSound(pufferfishBlowOut, 2);
        event.registerSound(pufferfishBlowUp, 2);
        event.registerSound(pufferfishDeath, 2);
        event.registerSound(pufferfishHurt, 2);
        event.registerSound(pufferfishFlop, 4);
        event.registerSound(pufferfishSting, 2);
        event.registerSound(bucketEmptyFish, 3);
        event.registerSound(bucketFillFish, 3);

        event.registerSound(armorStandBreak, 4);
        event.registerSound(armorStandHit, 4);

        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.angry"), 6);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.attack"), 4);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.converted"), 2);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.death"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.hurt"), 4);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.idle"), 11);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.retreat"), 4);
        event.registerSound(new ResourceLocation("futuremite:mob.hoglin.step"), 6);

        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.angry"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.attack"), 4);
        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.death"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.hurt"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.idle"), 7);
        event.registerSound(new ResourceLocation("futuremite:mob.zoglin.step"), 5);

        event.registerSound(new ResourceLocation("futuremite:mob.llama.angry"));
        event.registerSound(new ResourceLocation("futuremite:mob.llama.death"), 2);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.eat"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.hurt"), 3);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.idle"), 5);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.spit"), 2);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.step"), 5);
        event.registerSound(new ResourceLocation("futuremite:mob.llama.swag"));
        event.registerSound(new ResourceLocation("futuremite:mob.llama.chest"));
    }

    @Subscribe
    public void handleChatCommand(HandleChatCommandEvent event) {

    }

    @Subscribe
    public void onEntityRegister(EntityRegisterEvent event) {
        // Preserve IDs formerly assigned to the removed cod and salmon entities.
        getNextEntityID();
        getNextEntityID();
        event.register(EntityTropicalFish.class, FutureMITEStart.MOD_ID, "TropicalFish", getNextEntityID());
        event.register(EntityPufferFish.class, FutureMITEStart.MOD_ID, "PufferFish", getNextEntityID());
        event.register(EntityBee.class, FutureMITEStart.MOD_ID, "Bee", getNextEntityID(), 0xF4C542, 0x3B2E1D);
        event.register(EntityRabbit.class, FutureMITEStart.MOD_ID, "Rabbit", getNextEntityID(), 10051392, 7555121);
        event.register(EntityEndermite.class, FutureMITEStart.MOD_ID, "Endermite", getNextEntityID(), 1447446, 7237230);
        event.register(EntityArmorStand.class, FutureMITEStart.MOD_ID, "ArmorStand", getNextEntityID());

        event.register(EntityNewBoat.class, FutureMITEStart.MOD_ID, "NewBoat", getNextEntityID());
        event.register(EntityNewBoatSeat.class, FutureMITEStart.MOD_ID, "NewBoatSeat", getNextEntityID());
        event.register(EntityNewBoatWithChest.class, FutureMITEStart.MOD_ID, "NewBoatWithChest", getNextEntityID());
        event.register(EntityShulker.class, FutureMITEStart.MOD_ID, "Shulker", getNextEntityID(), 0x946794, 0x4D3852);
        event.register(EntityShulkerBullet.class, FutureMITEStart.MOD_ID, "ShulkerBullet", getNextEntityID());
        event.register(EntityHoglin.class, FutureMITEStart.MOD_ID, "Hoglin", getNextEntityID(), 0x80654F, 0x402F28);
        event.register(EntityZoglin.class, FutureMITEStart.MOD_ID, "Zoglin", getNextEntityID(), 0x7A594B, 0x392C27);
        event.register(EntityLlama.class, FutureMITEStart.MOD_ID, "Llama", getNextEntityID(), 0xC8B7A5, 0x6B5142);
        event.register(EntityLlamaSpit.class, FutureMITEStart.MOD_ID, "LlamaSpit", getNextEntityID());
    }

    @Subscribe
    public void onEntityRendererRegistry(EntityRendererRegistryEvent event) {
        event.register(EntityShulker.class, new ShulkerRenderer());
        event.register(EntityShulkerBullet.class, new ShulkerBulletRenderer());
        event.register(EntityTropicalFish.class, new FishRenderer(new ModelTropicalFish(), 0.15F));
        event.register(EntityPufferFish.class, new FishRenderer(new ModelPufferFish(), 0.2F));
        event.register(EntityBee.class, new BeeRenderer());
        event.register(EntityRabbit.class, new RabbitRenderer());
        event.register(EntityArmorStand.class, new ArmorStandRenderer());
        event.register(EntityEndermite.class, new EndermiteRenderer());

        event.register(EntityNewBoat.class, new NewBoatRenderer());
        //event.register(EntityNewBoatSeat.class,new NewBoatRenderer());
        event.register(EntityNewBoatWithChest.class, new ChestBoatRenderer());
        event.register(EntityHoglin.class, new HoglinRenderer());
        event.register(EntityZoglin.class, new HoglinRenderer());
        event.register(EntityLlama.class, new LlamaRenderer());
        event.register(EntityLlamaSpit.class, new LlamaSpitRenderer());
    }

    @Subscribe
    public void onTileEntityRendererRegister(TileEntityRendererRegisterEvent event) {
        event.register(TileEntityCampfire.class, new RenderCampfireTileEntity());
        event.register(TileEntityWoodSign.class, new TileEntityWoodSignRenderer());
        event.register(TileEntityShulkerBox.class, new TileEntityShulkerBoxRenderer());
    }

    @Subscribe
    public void onTileEntityRegister(TileEntityRegisterEvent event) {
        //注册方块实体的地方
        event.register(TileEntityBarrel.class, "Barrel");
        event.register(TileEntityGrindstone.class, "Grindstone");
        event.register(TileEntityCampfire.class, "Campfire");
        event.register(TileEntitySmithingTable.class, "futuremite:smithing_table");
        event.register(TileEntityBeehive.class, "futuremite:beehive");
        event.register(TileEntityWoodSign.class, "FutureMITEWoodSign");
        event.register(TileEntityShulkerBox.class, "futuremite:shulker_box");
    }

    public static int getNextEntityID() {
        return IdUtil.getNextEntityID();
    }
}
