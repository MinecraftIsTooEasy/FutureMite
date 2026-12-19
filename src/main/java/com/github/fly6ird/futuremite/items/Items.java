package com.github.fly6ird.futuremite.items;

import com.github.fly6ird.futuremite.FutureMITEStart;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.blocks.BlockWoodSign;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import com.github.fly6ird.futuremite.entities.EntityNewBoat;
import com.github.fly6ird.futuremite.entities.EntityPufferFish;
import com.github.fly6ird.futuremite.entities.EntityTropicalFish;
import com.github.fly6ird.futuremite.items.register.RecipesFurnaceExtend;
import net.minecraft.*;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;
import net.xiaoyu233.fml.reload.event.RecipeRegistryEvent;
import net.xiaoyu233.fml.reload.utils.IdUtil;

public class Items extends Item {
    public static final ItemNewBoat oakBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.OAK, false);
    public static final ItemNewBoat birchBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.BIRCH, false);
    public static final ItemNewBoat jungleBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.JUNGLE, false);
    public static final ItemNewBoat spruceBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.SPRUCE, false);
    public static final ItemNewBoat cherryBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.CHERRY, false);
    public static final ItemNewBoat darkOakBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.DARK_OAK, false);
    public static final ItemNewBoat acaciaBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.ACACIA, false);

    public static final ItemNewBoat oakChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.OAK, true);
    public static final ItemNewBoat birchChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.BIRCH, true);
    public static final ItemNewBoat jungleChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.JUNGLE, true);
    public static final ItemNewBoat spruceChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.SPRUCE, true);
    public static final ItemNewBoat cherryChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.CHERRY, true);
    public static final ItemNewBoat darkOakChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.DARK_OAK, true);
    public static final ItemNewBoat acaciaChestBoat = new ItemNewBoat(getNextItemID(), EntityNewBoat.Type.ACACIA, true);

    public static final Item sweetBerry = new ItemSweetBerry(getNextItemID(), 1, 1, false, true, Blocks.sweetBerryBush.blockID, "futuremite:food/sweet_berries").setUnlocalizedName("sweetberries");
    public static final ItemFood beetroot = (ItemFood) new ItemFood(getNextItemID(), Material.seed, 1, 1,
            false, false, true, "futuremite:food/beetroot").setPlantProduct()
            .setUnlocalizedName("beetroot").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemFood beetrootSeeds = (ItemFood) new ItemSeeds(getNextItemID(), 1, 0,
            false, false, false, Blocks.beetrootCrop.blockID, Block.tilledField.blockID,
            "futuremite:beetroot_seeds").setUnlocalizedName("beetroot_seeds")
            .setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemBowl beetrootSoup = (ItemBowl) new ItemBowl(getNextItemID(), Material.vegetable_soup,
            "beetroot_soup").setFoodValue(6, 6, 0, false, false, true).setPlantProduct()
            .setUnlocalizedName("beetroot_soup").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemFood driedKelp = (ItemFood) new ItemFood(getNextItemID(), Material.seed, 1, 1,
            false, false, true, "futuremite:food/dried_kelp").setPlantProduct()
            .setUnlocalizedName("dried_kelp").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemFood glowBerries = new ItemGlowBerry(getNextItemID());
    public static final ItemHoneyBottle honeyBottle = (ItemHoneyBottle) new ItemHoneyBottle(getNextItemID())
            .setUnlocalizedName("honey_bottle").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final Item honeycomb = new Items(getNextItemID(), Material.seed, "futuremite:honeycomb")
            .setUnlocalizedName("honeycomb").setCreativeTab(FutureMITECreativeTabs.tabItem);

    // Keep following item IDs stable after removing the duplicate fish items.
    static {
        getNextItemID();
        getNextItemID();
        getNextItemID();
        getNextItemID();
    }

    public static final ItemMeat tropicalFish = (ItemMeat) new ItemMeat(getNextItemID(), 1, 1, true, false, "futuremite:tropical_fish")
            .setUnlocalizedName("tropical_fish").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemPufferfish pufferfish = (ItemPufferfish) new ItemPufferfish(getNextItemID())
            .setUnlocalizedName("pufferfish").setCreativeTab(FutureMITECreativeTabs.tabItem);

    // Preserve IDs formerly assigned to the removed cod and salmon buckets.
    static {
        getNextItemID();
        getNextItemID();
    }

    public static final ItemFishBucket tropicalFishBucket = new ItemFishBucket(getNextItemID(),
            "futuremite:tropical_fish_bucket", "tropical_fish_bucket", EntityTropicalFish::new);
    public static final ItemFishBucket pufferfishBucket = new ItemFishBucket(getNextItemID(),
            "futuremite:pufferfish_bucket", "pufferfish_bucket", EntityPufferFish::new);

    public static final ItemModDoor birchDoor = new ItemModDoor(getNextItemID(), Blocks.birchDoor, "birch");
    public static final ItemModDoor jungleDoor = new ItemModDoor(getNextItemID(), Blocks.jungleDoor, "jungle");
    public static final ItemModDoor spruceDoor = new ItemModDoor(getNextItemID(), Blocks.spruceDoor, "spruce");

    public static final ItemMeat rabbitRaw = (ItemMeat) (new ItemMeat(getNextItemID(), 3, 3, false, false, "futuremite:rabbit_raw")).setUnlocalizedName("rabbitRaw").setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final ItemMeat rabbitCooked = (ItemMeat) (new ItemMeat(getNextItemID(), 6, 6, false, false, "futuremite:rabbit_cooked")).setUnlocalizedName("rabbitCooked").setCreativeTab(FutureMITECreativeTabs.tabItem);

    public static final Item rabbitHide = (new Items(getNextItemID(), Material.leather, "futuremite:rabbit_hide")).setCraftingDifficultyAsComponent(100.0F).setUnlocalizedName("rabbitHide").setCreativeTab(FutureMITECreativeTabs.tabItem).setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final Item rabbitFoot = (new Items(getNextItemID(), Material.blaze, "futuremite:rabbit_foot")).setCraftingDifficultyAsComponent(25.0F).setUnlocalizedName("rabbitFoot").setPotionEffect(PotionHelper.blazePowderEffect).setCreativeTab(CreativeTabs.tabBrewing).setCreativeTab(FutureMITECreativeTabs.tabItem);
    public static final Item bowlRabbitStew = (new ItemBowl(getNextItemID(), Material.beef_stew, "futuremite:bowls/rabbit_stew")).setFoodValue(12, 14, true, false, true).setPlantProduct().setUnlocalizedName("rabbit_stew").setCreativeTab(FutureMITECreativeTabs.tabItem);

    public static final ItemArmorStand armorStand = new ItemArmorStand(getNextItemID(), Material.wood, "futuremite:wooden_armorstand");

    //海晶碎片
    public static final Item prismarineShard = (new Items(getNextItemID(), Material.diamond, "futuremite:prismarine_shard")).setCraftingDifficultyAsComponent(100.0F).setUnlocalizedName("prismarineShard").setCreativeTab(FutureMITECreativeTabs.tabItem);
    //海晶砂粒
    public static final Item prismarineCrystals = (new Items(getNextItemID(), Material.diamond, "futuremite:prismarine_crystals")).setCraftingDifficultyAsComponent(100.0F).setUnlocalizedName("prismarineCrystals").setCreativeTab(FutureMITECreativeTabs.tabItem);

    public static final Item woodChips = (new ItemWoodChips(getNextItemID(), Material.wood, "futuremite:wood_chips")).setUnlocalizedName("woodChips").setCreativeTab(FutureMITECreativeTabs.tabItem);

    public static final ItemBamboo bamboo = new ItemBamboo(getNextItemID(), Blocks.bamboo.Bamboo);

    public static final Item amethystShard = (new Items(getNextItemID(), Material.diamond,
            "futuremite:amethyst_shard"))
            .setCraftingDifficultyAsComponent(100.0F)
            .setUnlocalizedName("amethystShard")
            .setCreativeTab(FutureMITECreativeTabs.tabItem);

    public static final ItemLeatherHorseArmor leatherHorseArmor =
            new ItemLeatherHorseArmor(getNextItemID());

    public static final ItemWoodSign birchSign = new ItemWoodSign(getNextItemID(), Blocks.birchSignPost,
            Blocks.birchSignWall, "birch", false);
    public static final ItemWoodSign jungleSign = new ItemWoodSign(getNextItemID(), Blocks.jungleSignPost,
            Blocks.jungleSignWall, "jungle", false);
    public static final ItemWoodSign spruceSign = new ItemWoodSign(getNextItemID(), Blocks.spruceSignPost,
            Blocks.spruceSignWall, "spruce", false);
    public static final ItemWoodSign oakHangingSign = new ItemWoodSign(getNextItemID(), Blocks.oakHangingSignCeiling,
            Blocks.oakHangingSignWall, Blocks.oakHangingSignAttached, "oak");
    public static final ItemWoodSign birchHangingSign = new ItemWoodSign(getNextItemID(), Blocks.birchHangingSignCeiling,
            Blocks.birchHangingSignWall, Blocks.birchHangingSignAttached, "birch");
    public static final ItemWoodSign jungleHangingSign = new ItemWoodSign(getNextItemID(), Blocks.jungleHangingSignCeiling,
            Blocks.jungleHangingSignWall, Blocks.jungleHangingSignAttached, "jungle");
    public static final ItemWoodSign spruceHangingSign = new ItemWoodSign(getNextItemID(), Blocks.spruceHangingSignCeiling,
            Blocks.spruceHangingSignWall, Blocks.spruceHangingSignAttached, "spruce");
    public static final ItemShulkerShell shulkerShell = new ItemShulkerShell(getNextItemID());

    protected Items(int id, Material material, String texture) {
        super(id, material, texture);
    }

    public static void registerItems(ItemRegistryEvent event) {
        NetheriteItems.registerItems(event);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:rabbit_raw", "rabbitRaw", rabbitRaw);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:rabbit_cooked", "rabbitCooked", rabbitCooked);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:rabbit_hide", "rabbitHide", rabbitHide);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:rabbit_foot", "rabbitFoot", rabbitFoot);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:bowls/rabbit_stew", "rabbit_stew", bowlRabbitStew);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:food/sweet_berries", "sweetberries", sweetBerry);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:food/beetroot", "beetroot", beetroot,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:beetroot_seeds", "beetroot_seeds", beetrootSeeds,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:bowls/beetroot_soup", "beetroot_soup", beetrootSoup,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:food/dried_kelp", "dried_kelp", driedKelp,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:food/glow_berries", "glow_berries", glowBerries,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:food/honey_bottle", "honey_bottle", honeyBottle,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:honeycomb", "honeycomb", honeycomb,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:tropical_fish", "tropical_fish", tropicalFish,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:pufferfish", "pufferfish", pufferfish,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:tropical_fish_bucket", "tropical_fish_bucket", tropicalFishBucket,
                FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:pufferfish_bucket", "pufferfish_bucket", pufferfishBucket,
                FutureMITECreativeTabs.tabItem);

        // 注册未注册的物品
        event.register(FutureMITEStart.NameSpaceCompact, oakBoat);
        event.register(FutureMITEStart.NameSpaceCompact, birchBoat);
        event.register(FutureMITEStart.NameSpaceCompact, jungleBoat);
        event.register(FutureMITEStart.NameSpaceCompact, spruceBoat);
        event.register(FutureMITEStart.NameSpaceCompact, cherryBoat);
        event.register(FutureMITEStart.NameSpaceCompact, darkOakBoat);
        event.register(FutureMITEStart.NameSpaceCompact, acaciaBoat);

        event.register(FutureMITEStart.NameSpaceCompact, oakChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, birchChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, jungleChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, spruceChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, cherryChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, darkOakChestBoat);
        event.register(FutureMITEStart.NameSpaceCompact, acaciaChestBoat);

        event.register(FutureMITEStart.NameSpaceCompact, birchDoor);
        event.register(FutureMITEStart.NameSpaceCompact, jungleDoor);
        event.register(FutureMITEStart.NameSpaceCompact, spruceDoor);

        event.register(FutureMITEStart.NameSpaceCompact, prismarineShard);
        event.register(FutureMITEStart.NameSpaceCompact, prismarineCrystals);

        event.register(FutureMITEStart.NameSpaceCompact, woodChips);

        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:bamboo", "futuremite.bamboo", bamboo);

        event.register(FutureMITEStart.NameSpaceCompact, armorStand);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:amethyst_shard",
                "amethystShard", amethystShard, FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, "futuremite:leather_horse_armor",
                "leather_horse_armor", leatherHorseArmor, FutureMITECreativeTabs.tabItem);
        event.register(FutureMITEStart.NameSpaceCompact, birchSign);
        event.register(FutureMITEStart.NameSpaceCompact, jungleSign);
        event.register(FutureMITEStart.NameSpaceCompact, spruceSign);
        event.register(FutureMITEStart.NameSpaceCompact, oakHangingSign);
        event.register(FutureMITEStart.NameSpaceCompact, birchHangingSign);
        event.register(FutureMITEStart.NameSpaceCompact, jungleHangingSign);
        event.register(FutureMITEStart.NameSpaceCompact, spruceHangingSign);
        event.register(FutureMITEStart.NameSpaceCompact, shulkerShell);

    }

    public static void registerRecipes(RecipeRegistryEvent register) {
        NetheriteItems.registerRecipes(register);
        RecipesFurnaceExtend.registerFurnaceRecipes();
        register.registerShapedRecipe(new ItemStack(Blocks.amethystBlock, 1), true,
                "SS", "SS", 'S', amethystShard);
        Item kelp = Item.getItem(Blocks.kelp.blockID);
        if (kelp != null) {
            FurnaceRecipes.smelting().addSmelting(kelp.itemID, new ItemStack(driedKelp));
        }
        register.registerShapedRecipe(new ItemStack(Blocks.driedKelpBlock, 1), true,
                "KKK", "KKK", "KKK", 'K', driedKelp);
        register.registerShapelessRecipe(new ItemStack(driedKelp, 9), true, Blocks.driedKelpBlock);
        register.registerShapedRecipe(new ItemStack(Blocks.honeycombBlock, 1), true,
                "KK", "KK", 'K', honeycomb);
        register.registerShapelessRecipe(new ItemStack(honeycomb, 4), true, Blocks.honeycombBlock);
        register.registerShapedRecipe(new ItemStack(Blocks.honeyBlock, 1), true,
                "HH", "HH", 'H', honeyBottle);
        register.registerShapedRecipe(new ItemStack(beetrootSoup, 1), true,
                "RRR", "RRR", " B ", 'R', beetroot, 'B', Item.bowlEmpty);
        register.registerShapedRecipe(new ItemStack(Blocks.beehive, 1), true,
                "PPP", "HHH", "PPP", 'P', Block.planks, 'H', honeycomb);
        register.registerShapedRecipe(new ItemStack(armorStand, 1), true, new Object[]{"AAA", " A ", "ABA", Character.valueOf('A'), new ItemStack(Item.stick, 1), Character.valueOf('B'), new ItemStack(Block.stoneSingleSlab, 1)});
        register.registerShapedRecipe(new ItemStack(leatherHorseArmor, 1), true,
                "L L", "LLL", "L L", 'L', Item.leather);
        registerWoodSignRecipes(register, birchSign, birchHangingSign, 2, Blocks.strippedBirchLog);
        registerWoodSignRecipes(register, jungleSign, jungleHangingSign, 3, Blocks.strippedJungleLog);
        registerWoodSignRecipes(register, spruceSign, spruceHangingSign, 1, Blocks.strippedSpruceLog);
        registerHangingSignRecipe(register, oakHangingSign, Blocks.strippedOakLog);

        birchDoor.registerRecipeWithVanilla(register, 1);
        jungleDoor.registerRecipeWithVanilla(register, 2);
        spruceDoor.registerRecipeWithVanilla(register, 3);
        rabbitCooked.is_cooked = true;
        register.registerShapelessRecipe(new ItemStack(bowlRabbitStew, 1, 0), true, new ItemStack(rabbitCooked), new ItemStack(carrot), new ItemStack(potato), new ItemStack(Block.mushroomRed), new ItemStack(bowlWater));
        register.registerShapelessRecipe(new ItemStack(bowlRabbitStew, 1, 0), true, new ItemStack(rabbitCooked), new ItemStack(carrot), new ItemStack(potato), new ItemStack(Block.mushroomBrown), new ItemStack(bowlWater));
        register.registerShapedRecipe(new ItemStack(leather, 1), true, new Object[]{"AA", "AA", 'A', new ItemStack(rabbitHide, 1)});

        for (ItemNewBoat itemNewBoat : new ItemNewBoat[]{oakBoat, birchBoat, jungleBoat, spruceBoat, cherryBoat, darkOakBoat, acaciaBoat, oakChestBoat, birchChestBoat, jungleChestBoat, spruceChestBoat, cherryChestBoat, darkOakChestBoat, acaciaChestBoat}) {
            itemNewBoat.registerBoatRecipes(register);
        }
    }

    private static void registerWoodSignRecipes(RecipeRegistryEvent register, ItemWoodSign sign,
                                                ItemWoodSign hangingSign, int plankMetadata,
                                                Block strippedLog) {
        register.registerShapedRecipe(new ItemStack(sign, 3), true,
                "PPP", "PPP", " S ", 'P', new ItemStack(Block.planks, 1, plankMetadata), 'S', Item.stick);
        registerHangingSignRecipe(register, hangingSign, strippedLog);
    }

    private static void registerHangingSignRecipe(RecipeRegistryEvent register, ItemWoodSign hangingSign,
                                                  Block strippedLog) {
        register.registerShapedRecipe(new ItemStack(hangingSign, 6), true,
                "C C", "LLL", "LLL", 'C', Blocks.ironChain, 'L', strippedLog);
    }


    public static int getNextItemID() {
        return IdUtil.getNextItemID();
    }
}
