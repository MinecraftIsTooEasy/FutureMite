package com.github.fly6ird.futuremite.blocks;

import com.github.fly6ird.futuremite.FutureMITEStart;
import com.github.fly6ird.futuremite.ancientcity.AncientCitySounds;
import com.github.fly6ird.futuremite.creativetab.FutureMITECreativeTabs;
import com.github.fly6ird.futuremite.items.ItemBigGrass;
import com.github.fly6ird.futuremite.items.Items;
import com.github.fly6ird.futuremite.items.NetheriteItems;
import com.github.fly6ird.futuremite.material.Materials;
import com.github.fly6ird.futuremite.sound.*;
import com.github.fly6ird.futuremite.world.gen.WorldGenBigCherryTree;
import com.github.fly6ird.futuremite.world.gen.WorldGenCherryTrees;
import moddedmite.rustedironcore.api.block.DoorBlock;
import net.minecraft.*;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;
import net.xiaoyu233.fml.reload.event.RecipeRegistryEvent;
import net.xiaoyu233.fml.reload.utils.IdUtil;

import java.util.LinkedHashMap;
import java.util.Map;

public class Blocks extends Block {
    public static final StepSound stepSoundChain = new StepSoundChain("chain", 1.0f, 1.0f);
    public static final StepSound stepSoundWood = new StepSoundWood("wood", 1.0f, 1.0f);
    public static final StepSound stepSoundLantern = new StepSoundLantern("Lantern", 1.0f, 1.0f);
    public static final StepSound stepSoundSweetBerryBush = new StepSoundSweetBerryBush("sweetBerryBush", 1.0f, 1.0f);
    public static final StepSound stepSoundSlime = new StepSoundSliem("slime", 1.0f, 1.0f);
    public static final StepSound stepSoundCaveVines = new StepSoundCaveVines("caveVines", 1.0f, 1.0f);
    public static final StepSound stepSoundFungus = new StepSoundFungus("fungus", 1.0f, 1.0f);
    public static final StepSound stepSoundHoneyBlock = new StepSoundHoneyBlock("honey_block", 1.0f, 1.0f);

    public static final Block grindStone = new BlockGrindstone(getNextBlockID());
    public static final Block bigGrass = new BlockBigGrass(getNextBlockID(), "bigGrass").setHardness(0.02F).setCushioning(0.2F).setStepSound(soundGrassFootstep);
    public static final Block sweetBerryBush = new BlockSweetBerry(getNextBlockID());
    public static final Block beetrootCrop = new BlockBeetrootCrop(getNextBlockID());
    public static final Block glowBerryVine = new BlockGlowBerryVine(getNextBlockID());

    public static final Block copperChain = new BlockChain(getNextBlockID(), Material.copper)
            .setUnlocalizedName("copper_chain");
    public static final Block silverChain = new BlockChain(getNextBlockID(), Material.silver)
            .setUnlocalizedName("silver_chain");
    public static final Block goldenChain = new BlockChain(getNextBlockID(), Material.gold)
            .setUnlocalizedName("golden_chain");
    public static final Block ironChain = new BlockChain(getNextBlockID(), Material.iron)
            .setUnlocalizedName("iron_chain");
    public static final Block ancientChain = new BlockChain(getNextBlockID(), Material.ancient_metal)
            .setUnlocalizedName("ancient_chain");
    public static final Block mithrilChain = new BlockChain(getNextBlockID(), Material.mithril)
            .setUnlocalizedName("mithril_chain");
    public static final Block adamantiumChain = new BlockChain(getNextBlockID(), Material.adamantium)
            .setUnlocalizedName("adamantium_chain");

    public static final Block campfire = new BlockCampfire(getNextBlockID(), 1.0f, true).setLightValue(0.6f);
    public static final Block extinguishedCampfire = new BlockCampfire(getNextBlockID(), 0f, false);
    public static final Block soulCampfire = new BlockCampfire(getNextBlockID(), 2.0f, true).setLightValue(0.6666f);

    //public static final Block normalCampfire = new BlockExtinguishedCampfire(getNextBlockID());

    public static final Block dirtPath = new BlockDirtPath(getNextBlockID());

    public static final Block soulTorch = new BlockSoulTorch(getNextBlockID());
    public static final Block ancientDebris = new BlockAncientDebris(getNextBlockID()).setCreativeTab(FutureMITECreativeTabs.tabBlock);
    public static final Block netheriteBlock = new BlockOreBlockExtend(getNextBlockID(), Materials.netherite).setHardness(3.0F).setStepSound(Block.soundStoneFootstep).setCreativeTab(FutureMITECreativeTabs.tabBlock);
    public static final Block smithingTable = new BlockSmithingTable(getNextBlockID()).setCreativeTab(FutureMITECreativeTabs.tabBlock);

    public static final Block copperLantern = new BlockLantern(getNextBlockID(), Material.copper, "copper_lantern");
    public static final Block silverLantern = new BlockLantern(getNextBlockID(), Material.silver, "silver_lantern");
    public static final Block goldenLantern = new BlockLantern(getNextBlockID(), Material.gold, "golden_lantern");
    public static final Block ironLantern = new BlockLantern(getNextBlockID(), Material.iron, "iron_lantern");
    public static final Block soulLantern = new BlockLantern(getNextBlockID(), Material.iron, "soul_lantern");
    public static final Block ancientLantern = new BlockLantern(getNextBlockID(), Material.ancient_metal, "ancient_lantern");
    public static final Block mithrilLantern = new BlockLantern(getNextBlockID(), Material.mithril, "mithril_lantern");
    public static final Block adamantiumLantern = new BlockLantern(getNextBlockID(), Material.adamantium, "adamantium_lantern");

    public static final Block seaLantern = new BlockSeaLantern(getNextBlockID());
    public static final PrismarineBlocks prismarineBlock = new PrismarineBlocks(getNextBlockID());

    public static final Block endStoneBrick = new BlockStone(getNextBlockID()).setHardness(0.8f);

    public static final Block endStoneBrickWall = new BlockWallExtend(getNextBlockID(), endStoneBrick);
    public static final Block stoneBrickWall = new BlockWallExtend(getNextBlockID(), Block.stoneBrick);
    public static final Block BrickWall = new BlockWallExtend(getNextBlockID(), Block.brick);
    public static final Block mud = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:mud").setUnlocalizedName("mud").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block packedMud = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(1.0F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:packed_mud").setUnlocalizedName("packed_mud").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mudBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:mud_bricks").setUnlocalizedName("mud_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mudBrickStairs = new BlockModStairs(getNextBlockID(), mudBricks, 0).setUnlocalizedName("stairs.mud_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab mudBrickSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, mudBricks, 0);
    public static final BlockDoubleSlab mudBrickDoubleSlab = new BlockDoubleSlab(getNextBlockID(), mudBrickSingleSlab);
    public static final Block mudBrickWall = new BlockWallExtend(getNextBlockID(), mudBricks).setUnlocalizedName("mud_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block calcite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:calcite").setUnlocalizedName("calcite").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tuff = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:tuff").setUnlocalizedName("tuff").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block tuffStairs = new BlockModStairs(getNextBlockID(), tuff, 0).setUnlocalizedName("stairs.tuff").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab tuffSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, tuff, 0);
    public static final BlockDoubleSlab tuffDoubleSlab = new BlockDoubleSlab(getNextBlockID(), tuffSingleSlab);
    public static final Block tuffWall = new BlockWallExtend(getNextBlockID(), tuff).setUnlocalizedName("tuff_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedTuff = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_tuff").setUnlocalizedName("polished_tuff").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedTuffStairs = new BlockModStairs(getNextBlockID(), polishedTuff, 0).setUnlocalizedName("stairs.polished_tuff").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab polishedTuffSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedTuff, 0);
    public static final BlockDoubleSlab polishedTuffDoubleSlab = new BlockDoubleSlab(getNextBlockID(), polishedTuffSingleSlab);
    public static final Block polishedTuffWall = new BlockWallExtend(getNextBlockID(), polishedTuff).setUnlocalizedName("polished_tuff_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledTuff = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_tuff").setUnlocalizedName("chiseled_tuff").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block tuffBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:tuff_bricks").setUnlocalizedName("tuff_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block tuffBrickStairs = new BlockModStairs(getNextBlockID(), tuffBricks, 0).setUnlocalizedName("stairs.tuff_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab tuffBrickSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, tuffBricks, 0);
    public static final BlockDoubleSlab tuffBrickDoubleSlab = new BlockDoubleSlab(getNextBlockID(), tuffBrickSingleSlab);
    public static final Block tuffBrickWall = new BlockWallExtend(getNextBlockID(), tuffBricks).setUnlocalizedName("tuff_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledTuffBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_tuff_bricks").setUnlocalizedName("chiseled_tuff_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:blackstone").setUnlocalizedName("blackstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackstoneStairs = new BlockModStairs(getNextBlockID(), blackstone, 0).setUnlocalizedName("stairs.blackstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab blackstoneSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, blackstone, 0);
    public static final BlockDoubleSlab blackstoneDoubleSlab = new BlockDoubleSlab(getNextBlockID(), blackstoneSingleSlab);
    public static final Block blackstoneWall = new BlockWallExtend(getNextBlockID(), blackstone).setUnlocalizedName("blackstone_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_blackstone").setUnlocalizedName("polished_blackstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstoneStairs = new BlockModStairs(getNextBlockID(), polishedBlackstone, 0).setUnlocalizedName("stairs.polished_blackstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab polishedBlackstoneSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedBlackstone, 0);
    public static final BlockDoubleSlab polishedBlackstoneDoubleSlab = new BlockDoubleSlab(getNextBlockID(), polishedBlackstoneSingleSlab);
    public static final Block polishedBlackstoneWall = new BlockWallExtend(getNextBlockID(), polishedBlackstone).setUnlocalizedName("polished_blackstone_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_blackstone_bricks").setUnlocalizedName("polished_blackstone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstoneBrickStairs = new BlockModStairs(getNextBlockID(), polishedBlackstoneBricks, 0).setUnlocalizedName("stairs.polished_blackstone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab polishedBlackstoneBrickSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedBlackstoneBricks, 0);
    public static final BlockDoubleSlab polishedBlackstoneBrickDoubleSlab = new BlockDoubleSlab(getNextBlockID(), polishedBlackstoneBrickSingleSlab);
    public static final Block polishedBlackstoneBrickWall = new BlockWallExtend(getNextBlockID(), polishedBlackstoneBricks).setUnlocalizedName("polished_blackstone_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crackedPolishedBlackstoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cracked_polished_blackstone_bricks").setUnlocalizedName("cracked_polished_blackstone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledPolishedBlackstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_polished_blackstone").setUnlocalizedName("chiseled_polished_blackstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block gildedBlackstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:gilded_blackstone").setUnlocalizedName("gilded_blackstone").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block redNetherBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(2.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_nether_bricks").setUnlocalizedName("red_nether_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redNetherBrickStairs = new BlockModStairs(getNextBlockID(), redNetherBricks, 0).setUnlocalizedName("stairs.red_nether_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab redNetherBrickSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, redNetherBricks, 0);
    public static final BlockDoubleSlab redNetherBrickDoubleSlab = new BlockDoubleSlab(getNextBlockID(), redNetherBrickSingleSlab);
    public static final Block redNetherBrickWall = new BlockWallExtend(getNextBlockID(), redNetherBricks).setUnlocalizedName("red_nether_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crackedNetherBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(2.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cracked_nether_bricks").setUnlocalizedName("cracked_nether_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledNetherBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(2.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_nether_bricks").setUnlocalizedName("chiseled_nether_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block copperBlock = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_block").setUnlocalizedName("copper_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block exposedCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper").setUnlocalizedName("exposed_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper").setUnlocalizedName("weathered_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oxidizedCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper").setUnlocalizedName("oxidized_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedCopperBlock = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_block").setUnlocalizedName("waxed_copper_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedExposedCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper").setUnlocalizedName("waxed_exposed_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedWeatheredCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper").setUnlocalizedName("waxed_weathered_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedOxidizedCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper").setUnlocalizedName("waxed_oxidized_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block rawCopperBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(5.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:raw_copper_block").setUnlocalizedName("raw_copper_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block cutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:cut_copper").setUnlocalizedName("cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cutCopperStairs = new BlockModStairs(getNextBlockID(), cutCopper, 0).setUnlocalizedName("stairs.cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab cutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, cutCopper, 0);
    public static final BlockDoubleSlab cutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), cutCopperSingleSlab);
    public static final Block exposedCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_cut_copper").setUnlocalizedName("exposed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block exposedCutCopperStairs = new BlockModStairs(getNextBlockID(), exposedCutCopper, 0).setUnlocalizedName("stairs.exposed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab exposedCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, exposedCutCopper, 0);
    public static final BlockDoubleSlab exposedCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), exposedCutCopperSingleSlab);
    public static final Block weatheredCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_cut_copper").setUnlocalizedName("weathered_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredCutCopperStairs = new BlockModStairs(getNextBlockID(), weatheredCutCopper, 0).setUnlocalizedName("stairs.weathered_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab weatheredCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, weatheredCutCopper, 0);
    public static final BlockDoubleSlab weatheredCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), weatheredCutCopperSingleSlab);
    public static final Block oxidizedCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_cut_copper").setUnlocalizedName("oxidized_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oxidizedCutCopperStairs = new BlockModStairs(getNextBlockID(), oxidizedCutCopper, 0).setUnlocalizedName("stairs.oxidized_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab oxidizedCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, oxidizedCutCopper, 0);
    public static final BlockDoubleSlab oxidizedCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), oxidizedCutCopperSingleSlab);
    public static final Block waxedCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:cut_copper").setUnlocalizedName("waxed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedCutCopperStairs = new BlockModStairs(getNextBlockID(), waxedCutCopper, 0).setUnlocalizedName("stairs.waxed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab waxedCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, waxedCutCopper, 0);
    public static final BlockDoubleSlab waxedCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), waxedCutCopperSingleSlab);
    public static final Block waxedExposedCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_cut_copper").setUnlocalizedName("waxed_exposed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedExposedCutCopperStairs = new BlockModStairs(getNextBlockID(), waxedExposedCutCopper, 0).setUnlocalizedName("stairs.waxed_exposed_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab waxedExposedCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, waxedExposedCutCopper, 0);
    public static final BlockDoubleSlab waxedExposedCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), waxedExposedCutCopperSingleSlab);
    public static final Block waxedWeatheredCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_cut_copper").setUnlocalizedName("waxed_weathered_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedWeatheredCutCopperStairs = new BlockModStairs(getNextBlockID(), waxedWeatheredCutCopper, 0).setUnlocalizedName("stairs.waxed_weathered_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab waxedWeatheredCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, waxedWeatheredCutCopper, 0);
    public static final BlockDoubleSlab waxedWeatheredCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), waxedWeatheredCutCopperSingleSlab);
    public static final Block waxedOxidizedCutCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_cut_copper").setUnlocalizedName("waxed_oxidized_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedOxidizedCutCopperStairs = new BlockModStairs(getNextBlockID(), waxedOxidizedCutCopper, 0).setUnlocalizedName("stairs.waxed_oxidized_cut_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final BlockSingleTypeSlab waxedOxidizedCutCopperSingleSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.copper, waxedOxidizedCutCopper, 0);
    public static final BlockDoubleSlab waxedOxidizedCutCopperDoubleSlab = new BlockDoubleSlab(getNextBlockID(), waxedOxidizedCutCopperSingleSlab);
    public static final Block chiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:chiseled_copper").setUnlocalizedName("chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block exposedChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_chiseled_copper").setUnlocalizedName("exposed_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_chiseled_copper").setUnlocalizedName("weathered_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oxidizedChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_chiseled_copper").setUnlocalizedName("oxidized_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:chiseled_copper").setUnlocalizedName("waxed_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedExposedChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_chiseled_copper").setUnlocalizedName("waxed_exposed_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedWeatheredChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_chiseled_copper").setUnlocalizedName("waxed_weathered_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedOxidizedChiseledCopper = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_chiseled_copper").setUnlocalizedName("waxed_oxidized_chiseled_copper").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block copperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_grate").setUnlocalizedName("copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block exposedCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper_grate").setUnlocalizedName("exposed_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper_grate").setUnlocalizedName("weathered_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oxidizedCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper_grate").setUnlocalizedName("oxidized_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_grate").setUnlocalizedName("waxed_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedExposedCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper_grate").setUnlocalizedName("waxed_exposed_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedWeatheredCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper_grate").setUnlocalizedName("waxed_weathered_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedOxidizedCopperGrate = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper_grate").setUnlocalizedName("waxed_oxidized_copper_grate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block copperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_bulb").setUnlocalizedName("copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block exposedCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper_bulb").setUnlocalizedName("exposed_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper_bulb").setUnlocalizedName("weathered_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oxidizedCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper_bulb").setUnlocalizedName("oxidized_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:copper_bulb").setUnlocalizedName("waxed_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedExposedCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:exposed_copper_bulb").setUnlocalizedName("waxed_exposed_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedWeatheredCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:weathered_copper_bulb").setUnlocalizedName("waxed_weathered_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block waxedOxidizedCopperBulb = new BlockSingleTexture(getNextBlockID(), Material.copper).setHardness(3.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setTextureName("futuremite:oxidized_copper_bulb").setUnlocalizedName("waxed_oxidized_copper_bulb").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block basalt = new BlockTopSide(getNextBlockID(), Material.stone, "basalt").setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setUnlocalizedName("basalt").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block polishedBasalt = new BlockTopSide(getNextBlockID(), Material.stone, "polished_basalt").setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setUnlocalizedName("polished_basalt").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothBasalt = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:smooth_basalt").setUnlocalizedName("smooth_basalt").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block soulSoil = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:soul_soil").setUnlocalizedName("soul_soil").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block cryingObsidian = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(50.0F).setResistance(1200.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:crying_obsidian").setUnlocalizedName("crying_obsidian").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(0.625F);
    public static final Block amethystBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(1.5F).setStepSound(soundStoneFootstep).setTextureName("futuremite:amethyst_block").setUnlocalizedName("amethyst_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block buddingAmethyst = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(1.5F).setStepSound(soundStoneFootstep).setTextureName("futuremite:budding_amethyst").setUnlocalizedName("budding_amethyst").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block mossBlock = new BlockSingleTexture(getNextBlockID(), Material.grass).setHardness(0.1F).setResistance(0.1F).setStepSound(soundGrassFootstep).setTextureName("futuremite:moss_block").setUnlocalizedName("moss_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block mangroveRoots = new BlockNonOccludingTopSide(getNextBlockID(), Material.wood, "mangrove_roots").setHardness(0.7F).setResistance(0.7F).setStepSound(soundWoodFootstep).setUnlocalizedName("mangrove_roots").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block muddyMangroveRoots = new BlockNonOccludingTopSide(getNextBlockID(), Material.wood, "muddy_mangrove_roots").setHardness(0.7F).setResistance(0.7F).setStepSound(soundWoodFootstep).setUnlocalizedName("muddy_mangrove_roots").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block dripstoneBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(1.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dripstone_block").setUnlocalizedName("dripstone_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block packedIce = new BlockSingleTexture(getNextBlockID(), Material.ice).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGlassFootstep).setTextureName("futuremite:packed_ice").setUnlocalizedName("packed_ice").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueIce = new BlockSingleTexture(getNextBlockID(), Material.ice).setHardness(2.8F).setResistance(2.8F).setStepSound(soundGlassFootstep).setTextureName("futuremite:blue_ice").setUnlocalizedName("blue_ice").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block frogspawn = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:frogspawn").setUnlocalizedName("frogspawn").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block rawIronBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(5.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:raw_iron_block").setUnlocalizedName("raw_iron_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block rawGoldBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(5.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:raw_gold_block").setUnlocalizedName("raw_gold_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block honeycombBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.6F).setResistance(0.6F).setStepSound(soundStoneFootstep).setTextureName("futuremite:honeycomb_block").setUnlocalizedName("honeycomb_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magmaBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setTextureName("futuremite:magma").setUnlocalizedName("magma_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks).setLightValue(0.2F);
    public static final Block lodestone = new BlockTopSide(getNextBlockID(), Material.stone, "lodestone").setHardness(3.5F).setResistance(3.5F).setStepSound(soundStoneFootstep).setUnlocalizedName("lodestone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block ochreFroglight = new BlockTopSide(getNextBlockID(), Material.glass, "ochre_froglight").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("ochre_froglight").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(1.0F);
    public static final Block verdantFroglight = new BlockTopSide(getNextBlockID(), Material.glass, "verdant_froglight").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("verdant_froglight").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(1.0F);
    public static final Block pearlescentFroglight = new BlockTopSide(getNextBlockID(), Material.glass, "pearlescent_froglight").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("pearlescent_froglight").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(1.0F);
    public static final Block shroomlight = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(1.0F).setResistance(1.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:shroomlight").setUnlocalizedName("shroomlight").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(1.0F);
    public static final Block terracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:terracotta").setUnlocalizedName("terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:white_terracotta").setUnlocalizedName("white_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:orange_terracotta").setUnlocalizedName("orange_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:magenta_terracotta").setUnlocalizedName("magenta_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_blue_terracotta").setUnlocalizedName("light_blue_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:yellow_terracotta").setUnlocalizedName("yellow_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:lime_terracotta").setUnlocalizedName("lime_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:pink_terracotta").setUnlocalizedName("pink_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:gray_terracotta").setUnlocalizedName("gray_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_gray_terracotta").setUnlocalizedName("light_gray_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cyan_terracotta").setUnlocalizedName("cyan_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:purple_terracotta").setUnlocalizedName("purple_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:blue_terracotta").setUnlocalizedName("blue_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:brown_terracotta").setUnlocalizedName("brown_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:green_terracotta").setUnlocalizedName("green_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_terracotta").setUnlocalizedName("red_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.25F).setResistance(4.2F).setStepSound(soundStoneFootstep).setTextureName("futuremite:black_terracotta").setUnlocalizedName("black_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:white_concrete").setUnlocalizedName("white_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:orange_concrete").setUnlocalizedName("orange_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:magenta_concrete").setUnlocalizedName("magenta_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_blue_concrete").setUnlocalizedName("light_blue_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:yellow_concrete").setUnlocalizedName("yellow_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:lime_concrete").setUnlocalizedName("lime_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:pink_concrete").setUnlocalizedName("pink_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:gray_concrete").setUnlocalizedName("gray_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_gray_concrete").setUnlocalizedName("light_gray_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cyan_concrete").setUnlocalizedName("cyan_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:purple_concrete").setUnlocalizedName("purple_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:blue_concrete").setUnlocalizedName("blue_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:brown_concrete").setUnlocalizedName("brown_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:green_concrete").setUnlocalizedName("green_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_concrete").setUnlocalizedName("red_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackConcrete = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.8F).setResistance(1.8F).setStepSound(soundStoneFootstep).setTextureName("futuremite:black_concrete").setUnlocalizedName("black_concrete").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:white_concrete_powder").setUnlocalizedName("white_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:orange_concrete_powder").setUnlocalizedName("orange_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:magenta_concrete_powder").setUnlocalizedName("magenta_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:light_blue_concrete_powder").setUnlocalizedName("light_blue_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:yellow_concrete_powder").setUnlocalizedName("yellow_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:lime_concrete_powder").setUnlocalizedName("lime_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:pink_concrete_powder").setUnlocalizedName("pink_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:gray_concrete_powder").setUnlocalizedName("gray_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:light_gray_concrete_powder").setUnlocalizedName("light_gray_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:cyan_concrete_powder").setUnlocalizedName("cyan_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:purple_concrete_powder").setUnlocalizedName("purple_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:blue_concrete_powder").setUnlocalizedName("blue_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:brown_concrete_powder").setUnlocalizedName("brown_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:green_concrete_powder").setUnlocalizedName("green_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:red_concrete_powder").setUnlocalizedName("red_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackConcretePowder = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundSandFootstep).setTextureName("futuremite:black_concrete_powder").setUnlocalizedName("black_concrete_powder").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:white_glazed_terracotta").setUnlocalizedName("white_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:orange_glazed_terracotta").setUnlocalizedName("orange_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:magenta_glazed_terracotta").setUnlocalizedName("magenta_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_blue_glazed_terracotta").setUnlocalizedName("light_blue_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:yellow_glazed_terracotta").setUnlocalizedName("yellow_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:lime_glazed_terracotta").setUnlocalizedName("lime_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:pink_glazed_terracotta").setUnlocalizedName("pink_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:gray_glazed_terracotta").setUnlocalizedName("gray_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:light_gray_glazed_terracotta").setUnlocalizedName("light_gray_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cyan_glazed_terracotta").setUnlocalizedName("cyan_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:purple_glazed_terracotta").setUnlocalizedName("purple_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:blue_glazed_terracotta").setUnlocalizedName("blue_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:brown_glazed_terracotta").setUnlocalizedName("brown_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:green_glazed_terracotta").setUnlocalizedName("green_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_glazed_terracotta").setUnlocalizedName("red_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackGlazedTerracotta = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.4F).setResistance(1.4F).setStepSound(soundStoneFootstep).setTextureName("futuremite:black_glazed_terracotta").setUnlocalizedName("black_glazed_terracotta").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block deepslateCoalOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_coal_ore").setUnlocalizedName("deepslate_coal_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateIronOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_iron_ore").setUnlocalizedName("deepslate_iron_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateCopperOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_copper_ore").setUnlocalizedName("deepslate_copper_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateGoldOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_gold_ore").setUnlocalizedName("deepslate_gold_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateRedstoneOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_redstone_ore").setUnlocalizedName("deepslate_redstone_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateEmeraldOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_emerald_ore").setUnlocalizedName("deepslate_emerald_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateLapisOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_lapis_ore").setUnlocalizedName("deepslate_lapis_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deepslateDiamondOre = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(4.5F).setResistance(3.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:deepslate_diamond_ore").setUnlocalizedName("deepslate_diamond_ore").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block boneBlock = new BlockTopSide(getNextBlockID(), Material.stone, "bone_block").setHardness(2.0F).setResistance(2.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("bone_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block target = new BlockTopSide(getNextBlockID(), Material.cloth, "target").setHardness(0.5F).setResistance(0.5F).setStepSound(soundClothFootstep).setUnlocalizedName("target").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block driedKelpBlock = new BlockTopBottomSide(getNextBlockID(), Material.wood, "dried_kelp").setHardness(0.5F).setResistance(2.5F).setStepSound(soundGrassFootstep).setUnlocalizedName("dried_kelp_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block respawnAnchor = new BlockTopBottomSide(getNextBlockID(), Material.stone, "respawn_anchor").setHardness(50.0F).setResistance(1200.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("respawn_anchor").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block tubeCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:tube_coral_block").setUnlocalizedName("tube_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block brainCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:brain_coral_block").setUnlocalizedName("brain_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block bubbleCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:bubble_coral_block").setUnlocalizedName("bubble_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block fireCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:fire_coral_block").setUnlocalizedName("fire_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block hornCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:horn_coral_block").setUnlocalizedName("horn_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadTubeCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dead_tube_coral_block").setUnlocalizedName("dead_tube_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBrainCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dead_brain_coral_block").setUnlocalizedName("dead_brain_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBubbleCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dead_bubble_coral_block").setUnlocalizedName("dead_bubble_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadFireCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dead_fire_coral_block").setUnlocalizedName("dead_fire_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadHornCoralBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dead_horn_coral_block").setUnlocalizedName("dead_horn_coral_block").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tintedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:tinted_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("tinted_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block rootedDirt = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:rooted_dirt").setUnlocalizedName("rooted_dirt").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block hangingRoots = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:hanging_roots").setUnlocalizedName("hanging_roots").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block pinkPetals = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:pink_petals").setUnlocalizedName("pink_petals").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block azalea = new BlockTopSide(getNextBlockID(), Material.grass, "azalea").setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setUnlocalizedName("azalea").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block floweringAzalea = new BlockTopSide(getNextBlockID(), Material.grass, "flowering_azalea").setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setUnlocalizedName("flowering_azalea").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block azaleaLeaves = new BlockSingleTexture(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:azalea_leaves").setUnlocalizedName("azalea_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block floweringAzaleaLeaves = new BlockSingleTexture(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:flowering_azalea_leaves").setUnlocalizedName("flowering_azalea_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block cherryLeaves = new BlockSingleTexture(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:cherry_leaves").setUnlocalizedName("cherry_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tubeCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:tube_coral").setUnlocalizedName("tube_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block brainCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:brain_coral").setUnlocalizedName("brain_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block bubbleCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:bubble_coral").setUnlocalizedName("bubble_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block fireCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:fire_coral").setUnlocalizedName("fire_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block hornCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:horn_coral").setUnlocalizedName("horn_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadTubeCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_tube_coral").setUnlocalizedName("dead_tube_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBrainCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_brain_coral").setUnlocalizedName("dead_brain_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBubbleCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_bubble_coral").setUnlocalizedName("dead_bubble_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadFireCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_fire_coral").setUnlocalizedName("dead_fire_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadHornCoral = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_horn_coral").setUnlocalizedName("dead_horn_coral").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tubeCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:tube_coral_fan").setUnlocalizedName("tube_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block brainCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:brain_coral_fan").setUnlocalizedName("brain_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block bubbleCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:bubble_coral_fan").setUnlocalizedName("bubble_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block fireCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:fire_coral_fan").setUnlocalizedName("fire_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block hornCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:horn_coral_fan").setUnlocalizedName("horn_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadTubeCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_tube_coral_fan").setUnlocalizedName("dead_tube_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBrainCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_brain_coral_fan").setUnlocalizedName("dead_brain_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBubbleCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_bubble_coral_fan").setUnlocalizedName("dead_bubble_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadFireCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_fire_coral_fan").setUnlocalizedName("dead_fire_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadHornCoralFan = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_horn_coral_fan").setUnlocalizedName("dead_horn_coral_fan").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block seaPickle = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:sea_pickle").setUnlocalizedName("sea_pickle").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block kelp = new BlockKelp(getNextBlockID()).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:kelp").setUnlocalizedName("kelp").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block kelpPlant = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:kelp_plant").setUnlocalizedName("kelp_plant").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block seagrass = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:seagrass").setUnlocalizedName("seagrass").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tallSeagrassBottom = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:tall_seagrass_bottom").setUnlocalizedName("tall_seagrass_bottom").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block tallSeagrassTop = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:tall_seagrass_top").setUnlocalizedName("tall_seagrass_top").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block whiteStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:white_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("white_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:orange_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("orange_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:magenta_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("magenta_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:light_blue_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("light_blue_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:yellow_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("yellow_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:lime_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("lime_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:pink_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("pink_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:gray_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("gray_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:light_gray_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("light_gray_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:cyan_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("cyan_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:purple_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("purple_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:blue_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("blue_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:brown_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("brown_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:green_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("green_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:red_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("red_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackStainedGlass = new BlockTranslucentGlass(getNextBlockID(), "futuremite:black_stained_glass").setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("black_stained_glass").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);

    public static final Block andesite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:andesite").setUnlocalizedName("andesite").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block bricks = Block.brick;
    public static final Block chiseledBookshelf = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(1.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:chiseled_bookshelf").setUnlocalizedName("chiseled_bookshelf").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledQuartzBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_quartz_block").setUnlocalizedName("chiseled_quartz_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledRedSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_red_sandstone").setUnlocalizedName("chiseled_red_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_sandstone").setUnlocalizedName("chiseled_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chiseledStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:chiseled_stone_bricks").setUnlocalizedName("chiseled_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block coarseDirt = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:coarse_dirt").setUnlocalizedName("coarse_dirt").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block crackedStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cracked_stone_bricks").setUnlocalizedName("cracked_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block darkPrismarine = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:dark_prismarine").setUnlocalizedName("dark_prismarine").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block granite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:granite").setUnlocalizedName("granite").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block hayBlock = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(1.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:hay_block").setUnlocalizedName("hay_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block honeyBlock = new BlockHoney(getNextBlockID());
    public static final Block mossyCobblestone = Block.cobblestoneMossy;
    public static final Block mossyStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:mossy_stone_bricks").setUnlocalizedName("mossy_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block netherBricks = Block.netherBrick;
    public static final Block netherWartBlock = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(1.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:nether_wart_block").setUnlocalizedName("nether_wart_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block prismarine = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:prismarine_rough").setUnlocalizedName("prismarine").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block prismarineBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:prismarine_bricks").setUnlocalizedName("prismarine_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpurBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:purpur_block").setUnlocalizedName("purpur_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpurPillar = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:purpur_pillar").setUnlocalizedName("purpur_pillar").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block quartzBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:quartz_block").setUnlocalizedName("quartz_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block quartzBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:quartz_bricks").setUnlocalizedName("quartz_bricks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block quartzPillar = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:quartz_pillar").setUnlocalizedName("quartz_pillar").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redSand = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:red_sand").setUnlocalizedName("red_sand").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block redSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_sandstone").setUnlocalizedName("red_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block slimeBlock = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:slime_block").setUnlocalizedName("slime_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothQuartz = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:smooth_quartz").setUnlocalizedName("smooth_quartz").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothRedSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:smooth_red_sandstone").setUnlocalizedName("smooth_red_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:smooth_sandstone").setUnlocalizedName("smooth_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothStone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:smooth_stone").setUnlocalizedName("smooth_stone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block stoneBricks = Block.stoneBrick;
    public static final Block wetSponge = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(1.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:wet_sponge").setUnlocalizedName("wet_sponge").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block glassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:glass", "futuremite:glass_pane_top", Material.glass, false).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:white_stained_glass", "futuremite:white_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("white_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:orange_stained_glass", "futuremite:orange_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("orange_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:magenta_stained_glass", "futuremite:magenta_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("magenta_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:light_blue_stained_glass", "futuremite:light_blue_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("light_blue_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:yellow_stained_glass", "futuremite:yellow_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("yellow_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:lime_stained_glass", "futuremite:lime_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("lime_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:pink_stained_glass", "futuremite:pink_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("pink_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:gray_stained_glass", "futuremite:gray_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("gray_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:light_gray_stained_glass", "futuremite:light_gray_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("light_gray_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:cyan_stained_glass", "futuremite:cyan_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("cyan_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:purple_stained_glass", "futuremite:purple_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("purple_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:blue_stained_glass", "futuremite:blue_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("blue_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:brown_stained_glass", "futuremite:brown_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("brown_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:green_stained_glass", "futuremite:green_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("green_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:red_stained_glass", "futuremite:red_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("red_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackStainedGlassPane = new BlockMaterialPane(getNextBlockID(), "futuremite:black_stained_glass", "futuremite:black_stained_glass_pane_top", Material.glass, true).setHardness(0.3F).setResistance(0.3F).setStepSound(soundGlassFootstep).setUnlocalizedName("black_stained_glass_pane").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block allium = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:allium").setUnlocalizedName("allium").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block azureBluet = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:azure_bluet").setUnlocalizedName("azure_bluet").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block blueOrchid = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:blue_orchid").setUnlocalizedName("blue_orchid").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block cornflower = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:cornflower").setUnlocalizedName("cornflower").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block deadBush = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dead_bush").setUnlocalizedName("dead_bush").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block fern = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:fern").setUnlocalizedName("fern").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block lilyOfTheValley = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:lily_of_the_valley").setUnlocalizedName("lily_of_the_valley").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block lilyPad = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:lily_pad").setUnlocalizedName("lily_pad").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block orangeTulip = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:orange_tulip").setUnlocalizedName("orange_tulip").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block oxeyeDaisy = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:oxeye_daisy").setUnlocalizedName("oxeye_daisy").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block pinkTulip = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:pink_tulip").setUnlocalizedName("pink_tulip").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block poppy = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:poppy").setUnlocalizedName("poppy").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block redTulip = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:red_tulip").setUnlocalizedName("red_tulip").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block shortGrass = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:short_grass").setUnlocalizedName("short_grass").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block smallDripleaf = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:small_dripleaf").setUnlocalizedName("small_dripleaf").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block sporeBlossom = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:spore_blossom").setUnlocalizedName("spore_blossom").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block sunflower = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:sunflower").setUnlocalizedName("sunflower").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block torchflower = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:torchflower").setUnlocalizedName("torchflower").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block whiteTulip = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:white_tulip").setUnlocalizedName("white_tulip").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block witherRose = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:wither_rose").setUnlocalizedName("wither_rose").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block peony = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:peony").setUnlocalizedName("peony").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block lilac = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:lilac").setUnlocalizedName("lilac").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block roseBush = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:rose_bush").setUnlocalizedName("rose_bush").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block bigDripleaf = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:big_dripleaf").setUnlocalizedName("big_dripleaf").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block chorusFlower = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:chorus_flower").setUnlocalizedName("chorus_flower").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block chorusPlant = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:chorus_plant").setUnlocalizedName("chorus_plant").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block amethystCluster = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:amethyst_cluster").setUnlocalizedName("amethyst_cluster").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks).setLightValue(0.5F);
    public static final Block smallAmethystBud = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:small_amethyst_bud").setUnlocalizedName("small_amethyst_bud").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block mediumAmethystBud = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:medium_amethyst_bud").setUnlocalizedName("medium_amethyst_bud").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks).setLightValue(0.25F);
    public static final Block largeAmethystBud = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:large_amethyst_bud").setUnlocalizedName("large_amethyst_bud").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks).setLightValue(0.4F);

    public static final Block bambooBlock = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:bamboo_block").setUnlocalizedName("bamboo_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block beeNest = new BlockHoneyHive(getNextBlockID(), "bee_nest", "bee_nest_bottom",
            "bee_nest_top", "bee_nest_front", "bee_nest_side", "bee_nest_front_honey")
            .setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block beehive = new BlockHoneyHive(getNextBlockID(), "beehive", "beehive_bottom",
            "beehive_top", "beehive_front", "beehive_side", "beehive_front_honey")
            .setCreativeTab(FutureMITECreativeTabs.tabFunctionalBlocks);
    public static final Block blastFurnace = new BlockSixSided(getNextBlockID(), Material.stone, "blast_furnace_bottom", "blast_furnace_top", "blast_furnace_front", "blast_furnace_front", "blast_furnace_side", "blast_furnace_side").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("blast_furnace").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cartographyTable = new BlockTopBottomSide(getNextBlockID(), Material.wood, "cartography_table").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("cartography_table").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block carvedPumpkin = new BlockSixSided(getNextBlockID(), Material.stone, "pumpkin_top", "pumpkin_top", "pumpkin_side", "carved_pumpkin", "pumpkin_side", "pumpkin_side").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("carved_pumpkin").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block composter = new BlockFixedBoundsTopBottomSide(getNextBlockID(), Material.wood, "composter", 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("composter").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crafter = new BlockSixSided(getNextBlockID(), Material.wood, "crafter_bottom", "crafter_top", "crafter_north", "crafter_south", "crafter_west", "crafter_east").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("crafter").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonFungus = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(stepSoundFungus).setTextureName("futuremite:crimson_fungus").setUnlocalizedName("crimson_fungus").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block crimsonHyphae = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:crimson_hyphae").setUnlocalizedName("crimson_hyphae").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonNylium = new BlockTopBottomSide(getNextBlockID(), Material.stone, "crimson_nylium").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("crimson_nylium").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonPlanks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:crimson_planks").setUnlocalizedName("crimson_planks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonRoots = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:crimson_roots").setUnlocalizedName("crimson_roots").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block crimsonStem = new BlockTopSide(getNextBlockID(), Material.stone, "crimson_stem").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("crimson_stem").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cutRedSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cut_red_sandstone").setUnlocalizedName("cut_red_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cutSandstone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:cut_sandstone").setUnlocalizedName("cut_sandstone").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block diorite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:diorite").setUnlocalizedName("diorite").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block endRod = new BlockCrossedSquares(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:end_rod").setUnlocalizedName("end_rod").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(0.875F);
    public static final Block fletchingTable = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:fletching_table").setUnlocalizedName("fletching_table").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block glowLichen = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:glow_lichen").setUnlocalizedName("glow_lichen").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block heavyCore = new BlockFixedBounds(getNextBlockID(), Material.stone, 0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:heavy_core").setUnlocalizedName("heavy_core").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block ironBars = new BlockMaterialPane(getNextBlockID(), "futuremite:iron_bars", "futuremite:iron_bars", Material.iron, true).setHardness(5.0F).setResistance(6.0F).setStepSound(soundMetalFootstep).setUnlocalizedName("iron_bars").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block jigsaw = new ModernJigsawBlock(getNextBlockID(), "jigsaw").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lectern = new BlockTopBottomSide(getNextBlockID(), Material.wood, "lectern").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("lectern").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightningRod = new BlockCrossedSquares(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:lightning_rod").setUnlocalizedName("lightning_rod").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block loom = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:loom").setUnlocalizedName("loom").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mossCarpet = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.6F).setResistance(0.6F).setStepSound(soundGravelFootstep).setTextureName("futuremite:moss_carpet").setUnlocalizedName("moss_carpet").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block observer = new BlockSixSided(getNextBlockID(), Material.stone, "observer_top", "observer_top", "observer_front", "observer_back", "observer_side", "observer_side").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("observer").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block podzol = new BlockSingleTexture(getNextBlockID(), Material.dirt).setHardness(0.6F).setResistance(0.6F).setStepSound(soundGravelFootstep).setTextureName("futuremite:podzol").setUnlocalizedName("podzol").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block polishedAndesite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_andesite").setUnlocalizedName("polished_andesite").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedDiorite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_diorite").setUnlocalizedName("polished_diorite").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedGranite = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_granite").setUnlocalizedName("polished_granite").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block scaffolding = new BlockFixedBoundsTopBottomSide(getNextBlockID(), Material.wood, "scaffolding", 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("scaffolding").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoker = new BlockSixSided(getNextBlockID(), Material.stone, "smoker_bottom", "smoker_top", "smoker_front", "smoker_front", "smoker_side", "smoker_side").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("smoker").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block spawner = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:spawner").setUnlocalizedName("spawner").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block trialSpawner = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:trial_spawner").setUnlocalizedName("trial_spawner").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block vault = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:vault").setUnlocalizedName("vault").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);

    public static final Block acaciaLeaves = new BlockNonOccluding(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:acacia_leaves").setUnlocalizedName("acacia_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final BlockShulkerBox blackShulkerBox = new BlockShulkerBox(getNextBlockID(), "black_shulker_box", "black");
    public static final BlockShulkerBox blueShulkerBox = new BlockShulkerBox(getNextBlockID(), "blue_shulker_box", "blue");
    public static final BlockShulkerBox brownShulkerBox = new BlockShulkerBox(getNextBlockID(), "brown_shulker_box", "brown");
    public static final Block copperTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.copper, "futuremite:copper_trapdoor", "copper_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundMetalFootstep);
    public static final Block crimsonTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.wood, "futuremite:crimson_trapdoor", "crimson_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep);
    public static final BlockShulkerBox cyanShulkerBox = new BlockShulkerBox(getNextBlockID(), "cyan_shulker_box", "cyan");
    public static final Block darkOakLeaves = new BlockNonOccluding(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:dark_oak_leaves").setUnlocalizedName("dark_oak_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block exposedCopperTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.copper, "futuremite:exposed_copper_trapdoor", "exposed_copper_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundMetalFootstep);
    public static final BlockShulkerBox grayShulkerBox = new BlockShulkerBox(getNextBlockID(), "gray_shulker_box", "gray");
    public static final BlockShulkerBox greenShulkerBox = new BlockShulkerBox(getNextBlockID(), "green_shulker_box", "green");
    public static final Block ironTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.iron, "futuremite:iron_trapdoor", "iron_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundMetalFootstep);
    public static final Block jackOLantern = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:jack_o_lantern").setUnlocalizedName("jack_o_lantern").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks).setLightValue(1.0F);
    public static final BlockShulkerBox lightBlueShulkerBox = new BlockShulkerBox(getNextBlockID(), "light_blue_shulker_box", "light_blue");
    public static final BlockShulkerBox lightGrayShulkerBox = new BlockShulkerBox(getNextBlockID(), "light_gray_shulker_box", "light_gray");
    public static final BlockShulkerBox limeShulkerBox = new BlockShulkerBox(getNextBlockID(), "lime_shulker_box", "lime");
    public static final BlockShulkerBox magentaShulkerBox = new BlockShulkerBox(getNextBlockID(), "magenta_shulker_box", "magenta");
    public static final Block mangroveLeaves = new BlockNonOccluding(getNextBlockID(), Material.grass).setHardness(0.2F).setResistance(0.2F).setStepSound(soundGrassFootstep).setTextureName("futuremite:mangrove_leaves").setUnlocalizedName("mangrove_leaves").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final BlockShulkerBox orangeShulkerBox = new BlockShulkerBox(getNextBlockID(), "orange_shulker_box", "orange");
    public static final Block oxidizedCopperTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.copper, "futuremite:oxidized_copper_trapdoor", "oxidized_copper_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundMetalFootstep);
    public static final BlockShulkerBox pinkShulkerBox = new BlockShulkerBox(getNextBlockID(), "pink_shulker_box", "pink");
    public static final BlockShulkerBox purpleShulkerBox = new BlockShulkerBox(getNextBlockID(), "purple_shulker_box", "purple");
    public static final BlockShulkerBox redShulkerBox = new BlockShulkerBox(getNextBlockID(), "red_shulker_box", "red");
    public static final BlockShulkerBox shulkerBox = new BlockShulkerBox(getNextBlockID(), "shulker_box", "");
    public static final Block strippedBambooBlock = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:stripped_bamboo_block").setUnlocalizedName("stripped_bamboo_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedCrimsonStem = new BlockTopSide(getNextBlockID(), Material.wood, "stripped_crimson_stem").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("stripped_crimson_stem").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedWarpedStem = new BlockTopSide(getNextBlockID(), Material.wood, "stripped_warped_stem").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("stripped_warped_stem").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block structureBlockFm = new ModernStructureBlock(getNextBlockID(), "structure_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block twistingVines = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:twisting_vines").setUnlocalizedName("twisting_vines").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block warpedFungus = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(stepSoundFungus).setTextureName("futuremite:warped_fungus").setUnlocalizedName("warped_fungus").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block warpedNylium = new BlockTopBottomSide(getNextBlockID(), Material.stone, "warped_nylium").setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("warped_nylium").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block warpedPlanks = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:warped_planks").setUnlocalizedName("warped_planks").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block warpedRoots = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:warped_roots").setUnlocalizedName("warped_roots").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block warpedStem = new BlockTopSide(getNextBlockID(), Material.wood, "warped_stem").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("warped_stem").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block warpedTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.wood, "futuremite:warped_trapdoor", "warped_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep);
    public static final Block warpedWartBlock = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:warped_wart_block").setUnlocalizedName("warped_wart_block").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block weatheredCopperTrapdoor = new BlockModTrapDoor(getNextBlockID(), Material.copper, "futuremite:weathered_copper_trapdoor", "weathered_copper_trapdoor").setHardness(2.0F).setResistance(3.0F).setStepSound(soundMetalFootstep);
    public static final Block weepingVines = new BlockCrossedSquares(getNextBlockID(), Material.vine).setHardness(0.0F).setResistance(0.0F).setStepSound(soundGrassFootstep).setTextureName("futuremite:weeping_vines").setUnlocalizedName("weeping_vines").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final BlockShulkerBox whiteShulkerBox = new BlockShulkerBox(getNextBlockID(), "white_shulker_box", "white");
    public static final BlockShulkerBox yellowShulkerBox = new BlockShulkerBox(getNextBlockID(), "yellow_shulker_box", "yellow");

    public static final Block andesiteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, andesite, 0).setUnlocalizedName("andesite_slab");
    public static final BlockDoubleSlab andesiteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) andesiteSlab);
    public static final Block andesiteStairs = new BlockModStairs(getNextBlockID(), andesite, 0).setUnlocalizedName("andesite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block andesiteWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:andesite_wall").setUnlocalizedName("andesite_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, bricks, 0).setUnlocalizedName("brick_slab");
    public static final BlockDoubleSlab brickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) brickSlab);
    public static final Block brickStairs = new BlockModStairs(getNextBlockID(), bricks, 0).setUnlocalizedName("brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cobblestoneStairs = new BlockModStairs(getNextBlockID(), Block.cobblestone, 0).setUnlocalizedName("cobblestone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.wood, crimsonPlanks, 0).setUnlocalizedName("crimson_slab");
    public static final BlockDoubleSlab crimsonSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) crimsonSlab);
    public static final Block crimsonStairs = new BlockModStairs(getNextBlockID(), crimsonPlanks, 0).setUnlocalizedName("crimson_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cutRedSandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, cutRedSandstone, 0).setUnlocalizedName("cut_red_sandstone_slab");
    public static final BlockDoubleSlab cutRedSandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) cutRedSandstoneSlab);
    public static final Block cutSandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, cutSandstone, 0).setUnlocalizedName("cut_sandstone_slab");
    public static final BlockDoubleSlab cutSandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) cutSandstoneSlab);
    public static final Block darkPrismarineSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, darkPrismarine, 0).setUnlocalizedName("dark_prismarine_slab");
    public static final BlockDoubleSlab darkPrismarineSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) darkPrismarineSlab);
    public static final Block darkPrismarineStairs = new BlockModStairs(getNextBlockID(), darkPrismarine, 0).setUnlocalizedName("dark_prismarine_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block dioriteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, diorite, 0).setUnlocalizedName("diorite_slab");
    public static final BlockDoubleSlab dioriteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) dioriteSlab);
    public static final Block dioriteStairs = new BlockModStairs(getNextBlockID(), diorite, 0).setUnlocalizedName("diorite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block dioriteWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:diorite_wall").setUnlocalizedName("diorite_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block endStoneBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, endStoneBrick, 0).setUnlocalizedName("end_stone_brick_slab");
    public static final BlockDoubleSlab endStoneBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) endStoneBrickSlab);
    public static final Block endStoneBrickStairs = new BlockModStairs(getNextBlockID(), endStoneBrick, 0).setUnlocalizedName("end_stone_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block graniteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, granite, 0).setUnlocalizedName("granite_slab");
    public static final BlockDoubleSlab graniteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) graniteSlab);
    public static final Block graniteStairs = new BlockModStairs(getNextBlockID(), granite, 0).setUnlocalizedName("granite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block graniteWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:granite_wall").setUnlocalizedName("granite_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mossyCobblestoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, mossyCobblestone, 0).setUnlocalizedName("mossy_cobblestone_slab");
    public static final BlockDoubleSlab mossyCobblestoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) mossyCobblestoneSlab);
    public static final Block mossyCobblestoneStairs = new BlockModStairs(getNextBlockID(), mossyCobblestone, 0).setUnlocalizedName("mossy_cobblestone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mossyCobblestoneWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:mossy_cobblestone_wall").setUnlocalizedName("mossy_cobblestone_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mossyStoneBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, mossyStoneBricks, 0).setUnlocalizedName("mossy_stone_brick_slab");
    public static final BlockDoubleSlab mossyStoneBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) mossyStoneBrickSlab);
    public static final Block mossyStoneBrickStairs = new BlockModStairs(getNextBlockID(), mossyStoneBricks, 0).setUnlocalizedName("mossy_stone_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mossyStoneBrickWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:mossy_stone_brick_wall").setUnlocalizedName("mossy_stone_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block mudBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, mudBricks, 0).setUnlocalizedName("mud_brick_slab");
    public static final BlockDoubleSlab mudBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) mudBrickSlab);
    public static final Block mudBrickStairsBlock = new BlockModStairs(getNextBlockID(), mudBricks, 0).setUnlocalizedName("mud_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block netherBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, netherBricks, 0).setUnlocalizedName("nether_brick_slab");
    public static final BlockDoubleSlab netherBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) netherBrickSlab);
    public static final Block netherBrickStairs = new BlockModStairs(getNextBlockID(), netherBricks, 0).setUnlocalizedName("nether_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block petrifiedOakSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.wood, Block.planks, 0).setUnlocalizedName("petrified_oak_slab");
    public static final BlockDoubleSlab petrifiedOakSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) petrifiedOakSlab);
    public static final Block polishedAndesiteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedAndesite, 0).setUnlocalizedName("polished_andesite_slab");
    public static final BlockDoubleSlab polishedAndesiteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) polishedAndesiteSlab);
    public static final Block polishedAndesiteStairs = new BlockModStairs(getNextBlockID(), polishedAndesite, 0).setUnlocalizedName("polished_andesite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstoneBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedBlackstoneBricks, 0).setUnlocalizedName("polished_blackstone_brick_slab");
    public static final BlockDoubleSlab polishedBlackstoneBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) polishedBlackstoneBrickSlab);
    public static final Block polishedBlackstoneBrickStairsBlock = new BlockModStairs(getNextBlockID(), polishedBlackstoneBricks, 0).setUnlocalizedName("polished_blackstone_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedDioriteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedDiorite, 0).setUnlocalizedName("polished_diorite_slab");
    public static final BlockDoubleSlab polishedDioriteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) polishedDioriteSlab);
    public static final Block polishedDioriteStairs = new BlockModStairs(getNextBlockID(), polishedDiorite, 0).setUnlocalizedName("polished_diorite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedGraniteSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, polishedGranite, 0).setUnlocalizedName("polished_granite_slab");
    public static final BlockDoubleSlab polishedGraniteSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) polishedGraniteSlab);
    public static final Block polishedGraniteStairs = new BlockModStairs(getNextBlockID(), polishedGranite, 0).setUnlocalizedName("polished_granite_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block prismarineBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, prismarineBricks, 0).setUnlocalizedName("prismarine_brick_slab");
    public static final BlockDoubleSlab prismarineBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) prismarineBrickSlab);
    public static final Block prismarineBrickStairs = new BlockModStairs(getNextBlockID(), prismarineBricks, 0).setUnlocalizedName("prismarine_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block prismarineSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, prismarine, 0).setUnlocalizedName("prismarine_slab");
    public static final BlockDoubleSlab prismarineSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) prismarineSlab);
    public static final Block prismarineStairs = new BlockModStairs(getNextBlockID(), prismarine, 0).setUnlocalizedName("prismarine_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block prismarineWall = new BlockWallExtend(getNextBlockID(), prismarine).setUnlocalizedName("prismarine_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpurSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, purpurBlock, 0).setUnlocalizedName("purpur_slab");
    public static final BlockDoubleSlab purpurSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) purpurSlab);
    public static final Block purpurStairs = new BlockModStairs(getNextBlockID(), purpurBlock, 0).setUnlocalizedName("purpur_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block quartzSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, quartzBlock, 0).setUnlocalizedName("quartz_slab");
    public static final BlockDoubleSlab quartzSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) quartzSlab);
    public static final Block quartzStairs = new BlockModStairs(getNextBlockID(), quartzBlock, 0).setUnlocalizedName("quartz_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redNetherBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, redNetherBricks, 0).setUnlocalizedName("red_nether_brick_slab");
    public static final BlockDoubleSlab redNetherBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) redNetherBrickSlab);
    public static final Block redNetherBrickStairsBlock = new BlockModStairs(getNextBlockID(), redNetherBricks, 0).setUnlocalizedName("red_nether_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redSandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, redSandstone, 0).setUnlocalizedName("red_sandstone_slab");
    public static final BlockDoubleSlab redSandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) redSandstoneSlab);
    public static final Block redSandstoneStairs = new BlockModStairs(getNextBlockID(), redSandstone, 0).setUnlocalizedName("red_sandstone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redSandstoneWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:red_sandstone_wall").setUnlocalizedName("red_sandstone_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block sandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, Block.sandStone, 0).setUnlocalizedName("sandstone_slab");
    public static final BlockDoubleSlab sandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) sandstoneSlab);
    public static final Block sandstoneStairs = new BlockModStairs(getNextBlockID(), Block.sandStone, 0).setUnlocalizedName("sandstone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block sandstoneWall = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:sandstone_wall").setUnlocalizedName("sandstone_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothQuartzSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, smoothQuartz, 0).setUnlocalizedName("smooth_quartz_slab");
    public static final BlockDoubleSlab smoothQuartzSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) smoothQuartzSlab);
    public static final Block smoothQuartzStairs = new BlockModStairs(getNextBlockID(), smoothQuartz, 0).setUnlocalizedName("smooth_quartz_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothRedSandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, smoothRedSandstone, 0).setUnlocalizedName("smooth_red_sandstone_slab");
    public static final BlockDoubleSlab smoothRedSandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) smoothRedSandstoneSlab);
    public static final Block smoothRedSandstoneStairs = new BlockModStairs(getNextBlockID(), smoothRedSandstone, 0).setUnlocalizedName("smooth_red_sandstone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothSandstoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, smoothSandstone, 0).setUnlocalizedName("smooth_sandstone_slab");
    public static final BlockDoubleSlab smoothSandstoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) smoothSandstoneSlab);
    public static final Block smoothSandstoneStairs = new BlockModStairs(getNextBlockID(), smoothSandstone, 0).setUnlocalizedName("smooth_sandstone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block smoothStoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, smoothStone, 0).setUnlocalizedName("smooth_stone_slab");
    public static final BlockDoubleSlab smoothStoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) smoothStoneSlab);
    public static final Block stoneBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, stoneBricks, 0).setUnlocalizedName("stone_brick_slab");
    public static final BlockDoubleSlab stoneBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) stoneBrickSlab);
    public static final Block stoneBrickStairs = new BlockModStairs(getNextBlockID(), stoneBricks, 0).setUnlocalizedName("stone_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block stoneSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, Block.stone, 0).setUnlocalizedName("stone_slab");
    public static final BlockDoubleSlab stoneSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) stoneSlab);
    public static final Block stoneStairs = new BlockModStairs(getNextBlockID(), Block.stone, 0).setUnlocalizedName("stone_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block tuffBrickSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.stone, tuffBricks, 0).setUnlocalizedName("tuff_brick_slab");
    public static final BlockDoubleSlab tuffBrickSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) tuffBrickSlab);
    public static final Block tuffBrickStairsBlock = new BlockModStairs(getNextBlockID(), tuffBricks, 0).setUnlocalizedName("tuff_brick_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block warpedSlab = new BlockSingleTypeSlab(getNextBlockID(), Material.wood, warpedPlanks, 0).setUnlocalizedName("warped_slab");
    public static final BlockDoubleSlab warpedSlabDouble = new BlockDoubleSlab(getNextBlockID(), (BlockSlab) warpedSlab);
    public static final Block warpedStairs = new BlockModStairs(getNextBlockID(), warpedPlanks, 0).setUnlocalizedName("warped_stairs").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);

    public static final Block acaciaButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:acacia_button").setUnlocalizedName("acacia_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block acaciaPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:acacia_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("acacia_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block acaciaWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/acacia_side").setUnlocalizedName("acacia_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block bambooButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:bamboo_button").setUnlocalizedName("bamboo_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block bambooPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:bamboo_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("bamboo_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block birchButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:birch_button").setUnlocalizedName("birch_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block birchPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:birch_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("birch_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block birchWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/birch_side").setUnlocalizedName("birch_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block chainCommandBlock = new ModernCommandBlock(getNextBlockID(), "chain_command_block").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block cherryButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:cherry_button").setUnlocalizedName("cherry_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block cherryPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:cherry_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("cherry_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block cherryWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/cherry_side").setUnlocalizedName("cherry_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block commandBlock = new ModernCommandBlock(getNextBlockID(), "command_block").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block crimsonButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:crimson_button").setUnlocalizedName("crimson_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block crimsonPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:crimson_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("crimson_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block darkOakButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:dark_oak_button").setUnlocalizedName("dark_oak_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block darkOakPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:dark_oak_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("dark_oak_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block darkOakWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/dark_oak_side").setUnlocalizedName("dark_oak_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block heavyWeightedPressurePlate = new BlockConfigurableWeightedPressurePlate(getNextBlockID(), "futuremite:heavy_weighted_pressure_plate", Material.stone, 640).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setUnlocalizedName("heavy_weighted_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block infestedChiseledStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_chiseled_stone_bricks").setUnlocalizedName("infested_chiseled_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedCobblestone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_cobblestone").setUnlocalizedName("infested_cobblestone").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedCrackedStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_cracked_stone_bricks").setUnlocalizedName("infested_cracked_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedDeepslate = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_deepslate").setUnlocalizedName("infested_deepslate").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedMossyStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_mossy_stone_bricks").setUnlocalizedName("infested_mossy_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedStone = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_stone").setUnlocalizedName("infested_stone").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block infestedStoneBricks = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(0.75F).setResistance(0.75F).setStepSound(soundStoneFootstep).setTextureName("futuremite:infested_stone_bricks").setUnlocalizedName("infested_stone_bricks").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block jungleButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:jungle_button").setUnlocalizedName("jungle_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block junglePressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:jungle_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("jungle_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block jungleWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/jungle_side").setUnlocalizedName("jungle_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightWeightedPressurePlate = new BlockConfigurableWeightedPressurePlate(getNextBlockID(), "futuremite:light_weighted_pressure_plate", Material.stone, 64).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setUnlocalizedName("light_weighted_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block mangroveButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:mangrove_button").setUnlocalizedName("mangrove_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block mangrovePressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:mangrove_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("mangrove_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block mangroveWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/mangrove_side").setUnlocalizedName("mangrove_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block oakButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:oak_button").setUnlocalizedName("oak_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block oakPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:oak_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("oak_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block oakWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/oak_side").setUnlocalizedName("oak_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block polishedBlackstoneButton = new BlockMaterialButton(getNextBlockID(), false).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setTextureName("futuremite:polished_blackstone_button").setUnlocalizedName("polished_blackstone_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block polishedBlackstonePressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:polished_blackstone_pressure_plate", Material.stone, EnumMobType.mobs).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setUnlocalizedName("polished_blackstone_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block repeatingCommandBlock = new ModernCommandBlock(getNextBlockID(), "repeating_command_block").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block spruceButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:spruce_button").setUnlocalizedName("spruce_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block sprucePressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:spruce_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("spruce_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block spruceWood = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:log/spruce_side").setUnlocalizedName("spruce_wood").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block stoneButton = new BlockMaterialButton(getNextBlockID(), false).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stone_button").setUnlocalizedName("stone_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block stonePressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:stone_pressure_plate", Material.stone, EnumMobType.mobs).setHardness(0.5F).setResistance(0.5F).setStepSound(soundStoneFootstep).setUnlocalizedName("stone_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block suspiciousGravel = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:suspicious_gravel").setUnlocalizedName("suspicious_gravel").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block suspiciousSand = new BlockSingleTexture(getNextBlockID(), Material.sand).setHardness(0.5F).setResistance(0.5F).setStepSound(soundGravelFootstep).setTextureName("futuremite:suspicious_sand").setUnlocalizedName("suspicious_sand").setCreativeTab(FutureMITECreativeTabs.tabNaturalBlocks);
    public static final Block warpedButton = new BlockMaterialButton(getNextBlockID(), true).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setTextureName("futuremite:warped_button").setUnlocalizedName("warped_button").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block warpedPressurePlate = new BlockConfigurablePressurePlate(getNextBlockID(), "futuremite:warped_pressure_plate", Material.wood, EnumMobType.everything).setHardness(0.5F).setResistance(0.5F).setStepSound(soundWoodFootstep).setUnlocalizedName("warped_pressure_plate").setCreativeTab(FutureMITECreativeTabs.tabRedstoneBlocks);
    public static final Block warpedHyphae = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(3.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:warped_hyphae").setUnlocalizedName("warped_hyphae").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blackBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:black_bed").setUnlocalizedName("black_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block blueBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:blue_bed").setUnlocalizedName("blue_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block brownBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:brown_bed").setUnlocalizedName("brown_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonFence = new BlockFence(getNextBlockID(), "futuremite:crimson_fence", Material.wood).setHardness(2.0F).setResistance(5.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("crimson_fence").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block crimsonFenceGate = new BlockTexturedFenceGate(getNextBlockID()).setHardness(2.0F).setResistance(5.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:crimson_fence_gate").setUnlocalizedName("crimson_fence_gate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block cyanBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:cyan_bed").setUnlocalizedName("cyan_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block grayBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:gray_bed").setUnlocalizedName("gray_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block greenBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:green_bed").setUnlocalizedName("green_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightBlueBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:light_blue_bed").setUnlocalizedName("light_blue_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block lightGrayBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:light_gray_bed").setUnlocalizedName("light_gray_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block limeBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:lime_bed").setUnlocalizedName("lime_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block magentaBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:magenta_bed").setUnlocalizedName("magenta_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block netherBrickFence = new BlockFence(getNextBlockID(), "futuremite:nether_brick_fence", Material.stone).setHardness(2.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setUnlocalizedName("nether_brick_fence").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block netherBrickWall = new BlockSingleTexture(getNextBlockID(), Material.wood).setHardness(2.0F).setResistance(5.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:nether_brick_wall").setUnlocalizedName("nether_brick_wall").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block orangeBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:orange_bed").setUnlocalizedName("orange_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block pinkBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:pink_bed").setUnlocalizedName("pink_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block purpleBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:purple_bed").setUnlocalizedName("purple_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block redBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:red_bed").setUnlocalizedName("red_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedBirchLog = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_birch_log").setUnlocalizedName("stripped_birch_log").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedCrimsonHyphae = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_crimson_hyphae").setUnlocalizedName("stripped_crimson_hyphae").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedJungleLog = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_jungle_log").setUnlocalizedName("stripped_jungle_log").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedOakLog = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_oak_log").setUnlocalizedName("stripped_oak_log").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedSpruceLog = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_spruce_log").setUnlocalizedName("stripped_spruce_log").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block strippedWarpedHyphae = new BlockSingleTexture(getNextBlockID(), Material.stone).setHardness(1.5F).setResistance(6.0F).setStepSound(soundStoneFootstep).setTextureName("futuremite:stripped_warped_hyphae").setUnlocalizedName("stripped_warped_hyphae").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block warpedFence = new BlockFence(getNextBlockID(), "futuremite:warped_fence", Material.wood).setHardness(2.0F).setResistance(5.0F).setStepSound(soundWoodFootstep).setUnlocalizedName("warped_fence").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block warpedFenceGate = new BlockTexturedFenceGate(getNextBlockID()).setHardness(2.0F).setResistance(5.0F).setStepSound(soundWoodFootstep).setTextureName("futuremite:warped_fence_gate").setUnlocalizedName("warped_fence_gate").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block whiteBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:white_bed").setUnlocalizedName("white_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block yellowBed = new BlockBed(getNextBlockID()).setHardness(0.2F).setResistance(0.2F).setStepSound(soundClothFootstep).setTextureName("futuremite:yellow_bed").setUnlocalizedName("yellow_bed").setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
    public static final Block barrel = new BlockBarrel(getNextBlockID(), Material.wood, "barrel");

/*
    public static final Block birchDoor = new BlockModDoor(getNextBlockID(),"birch",Items.birchDoor);
    public static final Block jungleDoor = new BlockModDoor(getNextBlockID(),"jungle",Items.jungleDoor);
    public static final Block spruceDoor = new BlockModDoor(getNextBlockID(),"spruce",Items.spruceDoor);
*/

    public static final DoorBlock birchDoor = new DoorBlock(getNextBlockID(), Material.wood, () -> Items.birchDoor);
    public static final DoorBlock jungleDoor = new DoorBlock(getNextBlockID(), Material.wood, () -> Items.jungleDoor);
    public static final DoorBlock spruceDoor = new DoorBlock(getNextBlockID(), Material.wood, () -> Items.spruceDoor);

    public static final BlockWoodFenceExtend spruceFence = (new BlockWoodFenceExtend(getNextBlockID(), 1));
    public static final BlockWoodFenceExtend birchFence = (new BlockWoodFenceExtend(getNextBlockID(), 2));
    public static final BlockWoodFenceExtend jungleFence = (new BlockWoodFenceExtend(getNextBlockID(), 3));
    public static final BlockFenceGateExtend spruceFenceGate = new BlockFenceGateExtend(getNextBlockID(), 1);
    public static final BlockFenceGateExtend birchFenceGate = new BlockFenceGateExtend(getNextBlockID(), 2);
    public static final BlockFenceGateExtend jungleFenceGate = new BlockFenceGateExtend(getNextBlockID(), 3);

    /*    public static final BlockModLog birchLog = new BlockModLog(getNextBlockID(), "birch").setIsVanilla();
        public static final BlockModLog jungleLog = new BlockModLog(getNextBlockID(), "jungle").setIsVanilla();
        public static final BlockModLog oakLog = new BlockModLog(getNextBlockID(), "oak").setIsVanilla();
        public static final BlockModLog spruceLog = new BlockModLog(getNextBlockID(), "spruce").setIsVanilla();*/
    public static final TreeHelper acacia = new TreeHelper("acacia");
    public static final TreeHelper darkOak = new TreeHelper("dark_oak");
    public static final TreeHelper cherry = new TreeHelper("cherry").Sapling.setSmallTreeGenerator(new WorldGenCherryTrees(true, 4, 3, 3, false)).Sapling.setLargeTreeGenerator(new WorldGenBigCherryTree(true));
    public static final TreeHelper mangrove = new TreeHelper("mangrove");
    public static final TreeHelper bamboo = new TreeHelper("bamboo");
    public static final BlockModWoodPlanks bambooMosaic = new BlockModWoodPlanks(getNextBlockID(), "bamboo_mosaic");
    public static final Block bambooMosaicStairs = new BlockModStairs(getNextBlockID(), bambooMosaic, 0);
    public static final BlockModWoodSlab bambooMosaicSingleSlab = new BlockModWoodSlab(getNextBlockID(), bambooMosaic, 0);
    public static final BlockDoubleSlab bambooMosaicDoubleSlab = new BlockDoubleSlab(getNextBlockID(), bambooMosaicSingleSlab);

    public static final BlockModLog birchLog = new BlockModLog(getNextBlockID());
    public static final BlockModLog jungleLog = new BlockModLog(getNextBlockID());
    public static final BlockModLog oakLog = new BlockModLog(getNextBlockID());
    public static final BlockModLog spruceLog = new BlockModLog(getNextBlockID());
    public static final Block strippedBirchWood = new BlockStrippedWood(getNextBlockID());
    public static final Block strippedJungleWood = new BlockStrippedWood(getNextBlockID());
    public static final Block strippedOakWood = new BlockStrippedWood(getNextBlockID());
    public static final Block strippedSpruceWood = new BlockStrippedWood(getNextBlockID());


    public static final BlockModTrapDoor birchTrapDoor = (new BlockModTrapDoor(getNextBlockID(), "birch"));
    public static final BlockModTrapDoor jungleTrapDoor = (new BlockModTrapDoor(getNextBlockID(), "jungle"));
    public static final BlockModTrapDoor spruceTrapDoor = (new BlockModTrapDoor(getNextBlockID(), "spruce"));

    // Shared modern blocks live in the main FutureMITE registry.
    private static final Map<String, Block> MODERN_BLOCKS = new LinkedHashMap<>();
    public static final Block deepslate = modernStone("deepslate", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BLOCK_SOUNDS);
    public static final Block deepslateBricks = modernStone("deepslate_bricks", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BRICK_BLOCK_SOUNDS);
    public static final Block deepslateTiles = modernStone("deepslate_tiles", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_TILE_BLOCK_SOUNDS);
    public static final Block polishedDeepslate = modernStone("polished_deepslate", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BLOCK_SOUNDS);
    public static final Block chiseledDeepslate = modernStone("chiseled_deepslate", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BRICK_BLOCK_SOUNDS);
    public static final Block cobbledDeepslate = modernStone("cobbled_deepslate", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BLOCK_SOUNDS);
    public static final Block cobbledDeepslateSlab = modernSlab("cobbled_deepslate_slab", cobbledDeepslate);
    public static final Block cobbledDeepslateStairs = modernStairs("cobbled_deepslate_stairs", cobbledDeepslate);
    public static final Block cobbledDeepslateWall = modernWall("cobbled_deepslate_wall", cobbledDeepslate);
    public static final Block crackedDeepslateBricks = modernStone("cracked_deepslate_bricks", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_BRICK_BLOCK_SOUNDS);
    public static final Block crackedDeepslateTiles = modernStone("cracked_deepslate_tiles", 3.5F, 6.0F, AncientCitySounds.DEEPSLATE_TILE_BLOCK_SOUNDS);
    public static final Block deepslateBrickSlab = modernSlab("deepslate_brick_slab", deepslateBricks);
    public static final Block deepslateBrickStairs = modernStairs("deepslate_brick_stairs", deepslateBricks);
    public static final Block deepslateBrickWall = modernWall("deepslate_brick_wall", deepslateBricks);
    public static final Block deepslateTileSlab = modernSlab("deepslate_tile_slab", deepslateTiles);
    public static final Block deepslateTileStairs = modernStairs("deepslate_tile_stairs", deepslateTiles);
    public static final Block deepslateTileWall = modernWall("deepslate_tile_wall", deepslateTiles);
    public static final Block polishedDeepslateSlab = modernSlab("polished_deepslate_slab", polishedDeepslate);
    public static final Block polishedDeepslateStairs = modernStairs("polished_deepslate_stairs", polishedDeepslate);
    public static final Block polishedDeepslateWall = modernWall("polished_deepslate_wall", polishedDeepslate);
    public static final Block reinforcedDeepslate = modernStone("reinforced_deepslate", 55.0F, 1200.0F, AncientCitySounds.DEEPSLATE_BLOCK_SOUNDS);
    public static final Block sculk = modernStone("sculk", 1.5F, 6.0F, Block.soundStoneFootstep);
    public static final Block sculkCatalyst = modernSpecial(new SculkCatalystBlock(getNextBlockID(), "sculk_catalyst"), "sculk_catalyst");
    public static final Block sculkSensor = modernSpecial(new SculkSensorBlock(getNextBlockID(), "sculk_sensor"), "sculk_sensor");
    public static final Block calibratedSculkSensor = modernSpecial(new CalibratedSculkSensorBlock(getNextBlockID(), "calibrated_sculk_sensor"), "calibrated_sculk_sensor");
    public static final Block sculkShrieker = modernSpecial(new SculkShriekerBlock(getNextBlockID(), "sculk_shrieker"), "sculk_shrieker");
    public static final Block sculkVein = modernSpecial(new SculkVeinBlock(getNextBlockID(), "sculk_vein"), "sculk_vein");
    public static final Block candle = modernSpecial(new CandleBlock(getNextBlockID(), "candle"), "candle");
    public static final Block whiteCandle = modernSpecial(new CandleBlock(getNextBlockID(), "white_candle"), "white_candle");
    public static final Block glowBerryVineLit = new BlockGlowBerryVine(getNextBlockID(), true);

    public static final BlockWoodSign oakHangingSignCeiling = new BlockWoodSign(getNextBlockID(), "oak", true, true);
    public static final BlockWoodSign oakHangingSignWall = new BlockWoodSign(getNextBlockID(), "oak", false, true);
    public static final BlockWoodSign birchSignPost = new BlockWoodSign(getNextBlockID(), "birch", true, false);
    public static final BlockWoodSign birchSignWall = new BlockWoodSign(getNextBlockID(), "birch", false, false);
    public static final BlockWoodSign jungleSignPost = new BlockWoodSign(getNextBlockID(), "jungle", true, false);
    public static final BlockWoodSign jungleSignWall = new BlockWoodSign(getNextBlockID(), "jungle", false, false);
    public static final BlockWoodSign spruceSignPost = new BlockWoodSign(getNextBlockID(), "spruce", true, false);
    public static final BlockWoodSign spruceSignWall = new BlockWoodSign(getNextBlockID(), "spruce", false, false);
    public static final BlockWoodSign birchHangingSignCeiling = new BlockWoodSign(getNextBlockID(), "birch", true, true);
    public static final BlockWoodSign birchHangingSignWall = new BlockWoodSign(getNextBlockID(), "birch", false, true);
    public static final BlockWoodSign jungleHangingSignCeiling = new BlockWoodSign(getNextBlockID(), "jungle", true, true);
    public static final BlockWoodSign jungleHangingSignWall = new BlockWoodSign(getNextBlockID(), "jungle", false, true);
    public static final BlockWoodSign spruceHangingSignCeiling = new BlockWoodSign(getNextBlockID(), "spruce", true, true);
    public static final BlockWoodSign spruceHangingSignWall = new BlockWoodSign(getNextBlockID(), "spruce", false, true);
    public static final BlockWoodSign oakHangingSignAttached = new BlockWoodSign(getNextBlockID(), "oak", true, true, true);
    public static final BlockWoodSign birchHangingSignAttached = new BlockWoodSign(getNextBlockID(), "birch", true, true, true);
    public static final BlockWoodSign jungleHangingSignAttached = new BlockWoodSign(getNextBlockID(), "jungle", true, true, true);
    public static final BlockWoodSign spruceHangingSignAttached = new BlockWoodSign(getNextBlockID(), "spruce", true, true, true);

    protected Blocks(int par1, Material par2Material, BlockConstants constants) {
        super(par1, par2Material, constants);

    }

    static {
        Item.itemsList[bigGrass.blockID] = (new ItemBigGrass(bigGrass));
        MODERN_BLOCKS.put("soul_torch", soulTorch);
        MODERN_BLOCKS.put("soul_lantern", soulLantern);
/*        for (BlockModLog log : new BlockModLog[]{oakLog, birchLog, spruceLog, jungleLog}) {
            Item.itemsList[log.blockID] = (new ItemMultiTextureTileFuelBlock(log, log.getNames(), 1600));
        }*/

/*        for (BlockWoodWorkBench blockModLog : new BlockWoodWorkBench[]{oakWorkbench, birchWorkbench, jungleWorkbench, spruceWorkbench}) {
            String[] workbenchNameList = new String[8];
            for (int i = 0; i < workbenchNameList.length; i++)
                workbenchNameList[i] = ((i < 4) ? "flint" : "obsidian") + "." + blockModLog.Log.getName(i);
            Item.itemsList[blockModLog.blockID] = (new ItemMultiTextureTileFuelBlock(blockModLog, workbenchNameList, 1600));
        }*/
    }

    public static void registerItemBlocks(ItemRegistryEvent registryEvent) {
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, barrel);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakHangingSignAttached);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchHangingSignAttached);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleHangingSignAttached);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceHangingSignAttached);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchSignPost);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleSignPost);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceSignPost);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakHangingSignCeiling);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakHangingSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchHangingSignCeiling);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchHangingSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleHangingSignCeiling);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleHangingSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceHangingSignCeiling);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceHangingSignWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bigGrass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineBlock);
        new ItemMultiTextureTile(prismarineBlock, prismarineBlock.getNames());
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:sea_lantern", seaLantern);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grindStone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "netherite_ore", ancientDebris);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:netherite_block", netheriteBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "smithing_table", smithingTable);

        String[] chainNames = {"copper_chain", "silver_chain", "golden_chain", "iron_chain", "ancient_chain", "mithril_chain", "adamantium_chain"};
        Block[] chains = {copperChain, silverChain, goldenChain, ironChain, ancientChain, mithrilChain, adamantiumChain};
        for (int chainIndex = 0; chainIndex < chains.length; chainIndex++)
            registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chainNames[chainIndex], chains[chainIndex]);

        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "campfire", campfire);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "extinguished_Campfire", extinguishedCampfire);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "soul_campfire", soulCampfire);

        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:soul_torch", "soul_torch", soulTorch);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "dirtPath", dirtPath);

        String[] lanternNames = {"copper_lantern", "silver_lantern", "golden_lantern", "iron_lantern", "soul_lantern", "ancient_lantern", "mithril_lantern", "adamantium_lantern"};
        Block[] lanterns = {copperLantern, silverLantern, goldenLantern, ironLantern, soulLantern, ancientLantern, mithrilLantern, adamantiumLantern};
        for (int lanternIndex = 0; lanternIndex < lanterns.length; lanternIndex++)
            registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lanternNames[lanternIndex], lanterns[lanternIndex]);

        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:end_stone_bricks", endStoneBrick.setCreativeTab(FutureMITECreativeTabs.tabBlock));
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "stonebrick", stoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "brick", BrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:end_stone_bricks", endStoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mud);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, packedMud);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, calcite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuff);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedTuff);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedTuffStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedTuffSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedTuffDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedTuffWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledTuff);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledTuffBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackstoneSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackstoneDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackstoneWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crackedPolishedBlackstoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledPolishedBlackstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, gildedBlackstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crackedNetherBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledNetherBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, copperBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCopperBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, rawCopperBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCutCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCutCopperStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCutCopperSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCutCopperDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedChiseledCopper);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, copperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCopperGrate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, copperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedExposedCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedWeatheredCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, waxedOxidizedCopperBulb);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, basalt);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBasalt);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothBasalt);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, soulSoil);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cryingObsidian);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, amethystBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, buddingAmethyst);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mangroveRoots);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, muddyMangroveRoots);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, dripstoneBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, packedIce);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueIce);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, frogspawn);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, rawIronBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, rawGoldBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, honeycombBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magmaBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lodestone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, ochreFroglight);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, verdantFroglight);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pearlescentFroglight);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, shroomlight);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, terracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackConcrete);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackConcretePowder);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackGlazedTerracotta);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateCoalOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateIronOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateCopperOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateGoldOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateRedstoneOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateEmeraldOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateLapisOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deepslateDiamondOre);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, boneBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, target);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, driedKelpBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, respawnAnchor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tubeCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brainCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bubbleCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fireCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, hornCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadTubeCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBrainCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBubbleCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadFireCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadHornCoralBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tintedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, rootedDirt);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, hangingRoots);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkPetals);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, azalea);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, floweringAzalea);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, azaleaLeaves);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, floweringAzaleaLeaves);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cherryLeaves);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tubeCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brainCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bubbleCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fireCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, hornCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadTubeCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBrainCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBubbleCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadFireCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadHornCoral);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tubeCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brainCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bubbleCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fireCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, hornCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadTubeCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBrainCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBubbleCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadFireCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadHornCoralFan);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, seaPickle);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, kelp);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, kelpPlant);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, seagrass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tallSeagrassBottom);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tallSeagrassTop);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redStainedGlass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackStainedGlass);

        stoneBrickWall.setUnlocalizedName("stonebrickWall");
        grindStone.setUnlocalizedName("grindstone");
        endStoneBrick.setUnlocalizedName("end_stone_bricks");
        BrickWall.setUnlocalizedName("brickWall");
        endStoneBrickWall.setUnlocalizedName("endStoneBrickWall");
        seaLantern.setUnlocalizedName("sea_lantern");
        ancientDebris.setUnlocalizedName("netherite_ore");
        netheriteBlock.setUnlocalizedName("netherite_block");
        smithingTable.setUnlocalizedName("smithing_table");

        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, andesite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledBookshelf);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledQuartzBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledRedSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chiseledStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, coarseDirt);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crackedStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkPrismarine);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, granite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, hayBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, honeyBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, netherWartBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarine);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpurBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpurPillar);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, quartzBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, quartzBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, quartzPillar);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redSand);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, slimeBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothQuartz);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothRedSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothStone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, wetSponge);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, glassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackStainedGlassPane);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, allium);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, azureBluet);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueOrchid);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cornflower);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, deadBush);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fern);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lilyOfTheValley);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lilyPad);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeTulip);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxeyeDaisy);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkTulip);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, poppy);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redTulip);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, shortGrass);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smallDripleaf);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sporeBlossom);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sunflower);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, torchflower);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteTulip);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, witherRose);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, peony);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lilac);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, roseBush);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bigDripleaf);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chorusFlower);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chorusPlant);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, amethystCluster);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smallAmethystBud);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mediumAmethystBud);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, largeAmethystBud);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, beeNest);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, beehive);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blastFurnace);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cartographyTable);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, carvedPumpkin);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, composter);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crafter);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonFungus);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonHyphae);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonNylium);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonPlanks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonRoots);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonStem);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutRedSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutSandstone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, diorite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, endRod);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fletchingTable);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, glowLichen);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, heavyCore);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, ironBars);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jigsaw);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lectern);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightningRod);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, loom);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossCarpet);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, observer);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, podzol);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedAndesite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedDiorite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedGranite);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, scaffolding);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoker);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spawner);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, trialSpawner);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, vault);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, acaciaLeaves);
        // Vanilla already provides birch leaves/planks/sapling.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, copperTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkOakLeaves);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, exposedCopperTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, ironTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jackOLantern);
        // Vanilla already provides jungle leaves/planks/sapling.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mangroveLeaves);
        // Vanilla already provides oak leaves/planks.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oxidizedCopperTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, shulkerBox);
        // Vanilla already provides spruce leaves/planks/sapling.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedBambooBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedCrimsonStem);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedWarpedStem);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, structureBlockFm);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, twistingVines);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedFungus);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedNylium);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedPlanks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedRoots);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedStem);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedWartBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weatheredCopperTrapdoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, weepingVines);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowShulkerBox);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, andesiteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, andesiteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, andesiteWall);
        // Vanilla already provides birch slab/stairs.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cobblestoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutRedSandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cutSandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkPrismarineSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkPrismarineStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, dioriteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, dioriteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, dioriteWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, endStoneBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, endStoneBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, graniteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, graniteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, graniteWall);
        // Vanilla already provides jungle slab/stairs.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyCobblestoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyCobblestoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyCobblestoneWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyStoneBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyStoneBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mossyStoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mudBrickStairsBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, netherBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, netherBrickStairs);
        // Vanilla already provides oak slab/stairs.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, petrifiedOakSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedAndesiteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedAndesiteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneBrickStairsBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedDioriteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedDioriteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedGraniteSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedGraniteStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, prismarineWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpurSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpurStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, quartzSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, quartzStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redNetherBrickStairsBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redSandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redSandstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redSandstoneWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sandstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sandstoneWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothQuartzSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothQuartzStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothRedSandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothRedSandstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothSandstoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothSandstoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, smoothStoneSlab);
        // Vanilla already provides spruce slab/stairs.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneBrickStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, tuffBrickStairsBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedStairs);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sweetBerryBush);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, beetrootCrop);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, glowBerryVine);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blackBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, blueBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, brownBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonFence);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonFenceGate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cyanBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, grayBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, greenBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightBlueBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightGrayBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, limeBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, magentaBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, netherBrickFence);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, netherBrickWall);
        // Vanilla already provides oak sapling.
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, orangeBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, pinkBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, purpleBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, redBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedBirchLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedCrimsonHyphae);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedJungleLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedOakLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedSpruceLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, strippedWarpedHyphae);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedFence);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedFenceGate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, whiteBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, yellowBed);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, acaciaButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, acaciaPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, acaciaWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, chainCommandBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cherryButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cherryPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, cherryWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, commandBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, crimsonPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkOakButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkOakPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, darkOakWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, heavyWeightedPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedChiseledStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedCobblestone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedCrackedStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedDeepslate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedMossyStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedStone);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, infestedStoneBricks);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, junglePressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, lightWeightedPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mangroveButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mangrovePressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, mangroveWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstoneButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, polishedBlackstonePressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, repeatingCommandBlock);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, sprucePressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceWood);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stonePressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, suspiciousGravel);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, suspiciousSand);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedButton);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedPressurePlate);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, warpedHyphae);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, dirtPath);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, soulTorch);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, endStoneBrick);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, endStoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, stoneBrickWall);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, BrickWall);
        mudBrickSingleSlab.setUnlocalizedName("mud_bricks");
        tuffSingleSlab.setUnlocalizedName("tuff");
        polishedTuffSingleSlab.setUnlocalizedName("polished_tuff");
        tuffBrickSingleSlab.setUnlocalizedName("tuff_bricks");
        blackstoneSingleSlab.setUnlocalizedName("blackstone");
        polishedBlackstoneSingleSlab.setUnlocalizedName("polished_blackstone");
        polishedBlackstoneBrickSingleSlab.setUnlocalizedName("polished_blackstone_bricks");
        cutCopperSingleSlab.setUnlocalizedName("cut_copper");
        exposedCutCopperSingleSlab.setUnlocalizedName("exposed_cut_copper");
        weatheredCutCopperSingleSlab.setUnlocalizedName("weathered_cut_copper");
        oxidizedCutCopperSingleSlab.setUnlocalizedName("oxidized_cut_copper");
        waxedCutCopperSingleSlab.setUnlocalizedName("waxed_cut_copper");
        waxedExposedCutCopperSingleSlab.setUnlocalizedName("waxed_exposed_cut_copper");
        waxedWeatheredCutCopperSingleSlab.setUnlocalizedName("waxed_weathered_cut_copper");
        waxedOxidizedCutCopperSingleSlab.setUnlocalizedName("waxed_oxidized_cut_copper");
        Item.itemsList[mudBrickSingleSlab.blockID] = (new ItemSlab(mudBrickSingleSlab, mudBrickDoubleSlab, false));
        Item.itemsList[mudBrickDoubleSlab.blockID] = (new ItemSlab(mudBrickSingleSlab, mudBrickDoubleSlab, true));
        Item.itemsList[tuffSingleSlab.blockID] = (new ItemSlab(tuffSingleSlab, tuffDoubleSlab, false));
        Item.itemsList[tuffDoubleSlab.blockID] = (new ItemSlab(tuffSingleSlab, tuffDoubleSlab, true));
        Item.itemsList[polishedTuffSingleSlab.blockID] = (new ItemSlab(polishedTuffSingleSlab, polishedTuffDoubleSlab, false));
        Item.itemsList[polishedTuffDoubleSlab.blockID] = (new ItemSlab(polishedTuffSingleSlab, polishedTuffDoubleSlab, true));
        Item.itemsList[tuffBrickSingleSlab.blockID] = (new ItemSlab(tuffBrickSingleSlab, tuffBrickDoubleSlab, false));
        Item.itemsList[tuffBrickDoubleSlab.blockID] = (new ItemSlab(tuffBrickSingleSlab, tuffBrickDoubleSlab, true));
        Item.itemsList[blackstoneSingleSlab.blockID] = (new ItemSlab(blackstoneSingleSlab, blackstoneDoubleSlab, false));
        Item.itemsList[blackstoneDoubleSlab.blockID] = (new ItemSlab(blackstoneSingleSlab, blackstoneDoubleSlab, true));
        Item.itemsList[polishedBlackstoneSingleSlab.blockID] = (new ItemSlab(polishedBlackstoneSingleSlab, polishedBlackstoneDoubleSlab, false));
        Item.itemsList[polishedBlackstoneDoubleSlab.blockID] = (new ItemSlab(polishedBlackstoneSingleSlab, polishedBlackstoneDoubleSlab, true));
        Item.itemsList[polishedBlackstoneBrickSingleSlab.blockID] = (new ItemSlab(polishedBlackstoneBrickSingleSlab, polishedBlackstoneBrickDoubleSlab, false));
        Item.itemsList[polishedBlackstoneBrickDoubleSlab.blockID] = (new ItemSlab(polishedBlackstoneBrickSingleSlab, polishedBlackstoneBrickDoubleSlab, true));
        Item.itemsList[redNetherBrickSingleSlab.blockID] = (new ItemSlab(redNetherBrickSingleSlab, redNetherBrickDoubleSlab, false));
        Item.itemsList[redNetherBrickDoubleSlab.blockID] = (new ItemSlab(redNetherBrickSingleSlab, redNetherBrickDoubleSlab, true));
        Item.itemsList[cutCopperSingleSlab.blockID] = (new ItemSlab(cutCopperSingleSlab, cutCopperDoubleSlab, false));
        Item.itemsList[cutCopperDoubleSlab.blockID] = (new ItemSlab(cutCopperSingleSlab, cutCopperDoubleSlab, true));
        Item.itemsList[exposedCutCopperSingleSlab.blockID] = (new ItemSlab(exposedCutCopperSingleSlab, exposedCutCopperDoubleSlab, false));
        Item.itemsList[exposedCutCopperDoubleSlab.blockID] = (new ItemSlab(exposedCutCopperSingleSlab, exposedCutCopperDoubleSlab, true));
        Item.itemsList[weatheredCutCopperSingleSlab.blockID] = (new ItemSlab(weatheredCutCopperSingleSlab, weatheredCutCopperDoubleSlab, false));
        Item.itemsList[weatheredCutCopperDoubleSlab.blockID] = (new ItemSlab(weatheredCutCopperSingleSlab, weatheredCutCopperDoubleSlab, true));
        Item.itemsList[oxidizedCutCopperSingleSlab.blockID] = (new ItemSlab(oxidizedCutCopperSingleSlab, oxidizedCutCopperDoubleSlab, false));
        Item.itemsList[oxidizedCutCopperDoubleSlab.blockID] = (new ItemSlab(oxidizedCutCopperSingleSlab, oxidizedCutCopperDoubleSlab, true));
        Item.itemsList[waxedCutCopperSingleSlab.blockID] = (new ItemSlab(waxedCutCopperSingleSlab, waxedCutCopperDoubleSlab, false));
        Item.itemsList[waxedCutCopperDoubleSlab.blockID] = (new ItemSlab(waxedCutCopperSingleSlab, waxedCutCopperDoubleSlab, true));
        Item.itemsList[waxedExposedCutCopperSingleSlab.blockID] = (new ItemSlab(waxedExposedCutCopperSingleSlab, waxedExposedCutCopperDoubleSlab, false));
        Item.itemsList[waxedExposedCutCopperDoubleSlab.blockID] = (new ItemSlab(waxedExposedCutCopperSingleSlab, waxedExposedCutCopperDoubleSlab, true));
        Item.itemsList[waxedWeatheredCutCopperSingleSlab.blockID] = (new ItemSlab(waxedWeatheredCutCopperSingleSlab, waxedWeatheredCutCopperDoubleSlab, false));
        Item.itemsList[waxedWeatheredCutCopperDoubleSlab.blockID] = (new ItemSlab(waxedWeatheredCutCopperSingleSlab, waxedWeatheredCutCopperDoubleSlab, true));
        Item.itemsList[waxedOxidizedCutCopperSingleSlab.blockID] = (new ItemSlab(waxedOxidizedCutCopperSingleSlab, waxedOxidizedCutCopperDoubleSlab, false));
        Item.itemsList[waxedOxidizedCutCopperDoubleSlab.blockID] = (new ItemSlab(waxedOxidizedCutCopperSingleSlab, waxedOxidizedCutCopperDoubleSlab, true));
        Item.itemsList[andesiteSlab.blockID] = (new ItemSlab((BlockSlab) andesiteSlab, andesiteSlabDouble, false));
        Item.itemsList[brickSlab.blockID] = (new ItemSlab((BlockSlab) brickSlab, brickSlabDouble, false));
        Item.itemsList[crimsonSlab.blockID] = (new ItemSlab((BlockSlab) crimsonSlab, crimsonSlabDouble, false));
        Item.itemsList[cutRedSandstoneSlab.blockID] = (new ItemSlab((BlockSlab) cutRedSandstoneSlab, cutRedSandstoneSlabDouble, false));
        Item.itemsList[cutSandstoneSlab.blockID] = (new ItemSlab((BlockSlab) cutSandstoneSlab, cutSandstoneSlabDouble, false));
        Item.itemsList[darkPrismarineSlab.blockID] = (new ItemSlab((BlockSlab) darkPrismarineSlab, darkPrismarineSlabDouble, false));
        Item.itemsList[dioriteSlab.blockID] = (new ItemSlab((BlockSlab) dioriteSlab, dioriteSlabDouble, false));
        Item.itemsList[endStoneBrickSlab.blockID] = (new ItemSlab((BlockSlab) endStoneBrickSlab, endStoneBrickSlabDouble, false));
        Item.itemsList[graniteSlab.blockID] = (new ItemSlab((BlockSlab) graniteSlab, graniteSlabDouble, false));
        Item.itemsList[mossyCobblestoneSlab.blockID] = (new ItemSlab((BlockSlab) mossyCobblestoneSlab, mossyCobblestoneSlabDouble, false));
        Item.itemsList[mossyStoneBrickSlab.blockID] = (new ItemSlab((BlockSlab) mossyStoneBrickSlab, mossyStoneBrickSlabDouble, false));
        Item.itemsList[mudBrickSlab.blockID] = (new ItemSlab((BlockSlab) mudBrickSlab, mudBrickSlabDouble, false));
        Item.itemsList[netherBrickSlab.blockID] = (new ItemSlab((BlockSlab) netherBrickSlab, netherBrickSlabDouble, false));
        Item.itemsList[petrifiedOakSlab.blockID] = (new ItemSlab((BlockSlab) petrifiedOakSlab, petrifiedOakSlabDouble, false));
        Item.itemsList[polishedAndesiteSlab.blockID] = (new ItemSlab((BlockSlab) polishedAndesiteSlab, polishedAndesiteSlabDouble, false));
        Item.itemsList[polishedBlackstoneBrickSlab.blockID] = (new ItemSlab((BlockSlab) polishedBlackstoneBrickSlab, polishedBlackstoneBrickSlabDouble, false));
        Item.itemsList[polishedDioriteSlab.blockID] = (new ItemSlab((BlockSlab) polishedDioriteSlab, polishedDioriteSlabDouble, false));
        Item.itemsList[polishedGraniteSlab.blockID] = (new ItemSlab((BlockSlab) polishedGraniteSlab, polishedGraniteSlabDouble, false));
        Item.itemsList[prismarineBrickSlab.blockID] = (new ItemSlab((BlockSlab) prismarineBrickSlab, prismarineBrickSlabDouble, false));
        Item.itemsList[prismarineSlab.blockID] = (new ItemSlab((BlockSlab) prismarineSlab, prismarineSlabDouble, false));
        Item.itemsList[purpurSlab.blockID] = (new ItemSlab((BlockSlab) purpurSlab, purpurSlabDouble, false));
        Item.itemsList[quartzSlab.blockID] = (new ItemSlab((BlockSlab) quartzSlab, quartzSlabDouble, false));
        Item.itemsList[redNetherBrickSlab.blockID] = (new ItemSlab((BlockSlab) redNetherBrickSlab, redNetherBrickSlabDouble, false));
        Item.itemsList[redSandstoneSlab.blockID] = (new ItemSlab((BlockSlab) redSandstoneSlab, redSandstoneSlabDouble, false));
        Item.itemsList[sandstoneSlab.blockID] = (new ItemSlab((BlockSlab) sandstoneSlab, sandstoneSlabDouble, false));
        Item.itemsList[smoothQuartzSlab.blockID] = (new ItemSlab((BlockSlab) smoothQuartzSlab, smoothQuartzSlabDouble, false));
        Item.itemsList[smoothRedSandstoneSlab.blockID] = (new ItemSlab((BlockSlab) smoothRedSandstoneSlab, smoothRedSandstoneSlabDouble, false));
        Item.itemsList[smoothSandstoneSlab.blockID] = (new ItemSlab((BlockSlab) smoothSandstoneSlab, smoothSandstoneSlabDouble, false));
        Item.itemsList[smoothStoneSlab.blockID] = (new ItemSlab((BlockSlab) smoothStoneSlab, smoothStoneSlabDouble, false));
        Item.itemsList[stoneBrickSlab.blockID] = (new ItemSlab((BlockSlab) stoneBrickSlab, stoneBrickSlabDouble, false));
        Item.itemsList[stoneSlab.blockID] = (new ItemSlab((BlockSlab) stoneSlab, stoneSlabDouble, false));
        Item.itemsList[tuffBrickSlab.blockID] = (new ItemSlab((BlockSlab) tuffBrickSlab, tuffBrickSlabDouble, false));
        Item.itemsList[warpedSlab.blockID] = (new ItemSlab((BlockSlab) warpedSlab, warpedSlabDouble, false));
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact,
                "futuremite:doors/birch", "doors.birch", birchDoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact,
                "futuremite:doors/jungle", "doors.jungle", jungleDoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact,
                "futuremite:doors/spruce", "doors.spruce", spruceDoor);
        for (Block fence : new Block[]{spruceFence, birchFence, jungleFence, spruceFenceGate, birchFenceGate, jungleFenceGate})
            registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, fence);
/*        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, oakLog);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceLog);*/
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, birchTrapDoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, jungleTrapDoor);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, spruceTrapDoor);

        String[] vanillaLogNames = {"birch", "jungle", "oak", "spruce"};
        BlockModLog[] vanillaLogs = {birchLog, jungleLog, oakLog, spruceLog};
        Block[] strippedWoods = {strippedBirchWood, strippedJungleWood, strippedOakWood, strippedSpruceWood};
        for (int logIndex = 0; logIndex < vanillaLogs.length; logIndex++) {
            String name = vanillaLogNames[logIndex];
            registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "stripped_" + name, "log." + name + "_log", vanillaLogs[logIndex]);
            registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:log/stripped_" + name + "_side", "log.stripped_" + name + "_wood", strippedWoods[logIndex]);
        }

        acacia.registerItemBlocks(registryEvent);
        darkOak.registerItemBlocks(registryEvent);
        cherry.registerItemBlocks(registryEvent);
        mangrove.registerItemBlocks(registryEvent);
        bamboo.registerItemBlocks(registryEvent);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, "futuremite:planks/bamboo_mosaic", "planks.bamboo_mosaic", bambooMosaic);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooMosaicDoubleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooMosaicSingleSlab);
        registryEvent.registerItemBlock(FutureMITEStart.NameSpaceCompact, bambooMosaicStairs);
        bambooMosaicSingleSlab.setUnlocalizedName("bamboo_mosaic");
        bambooMosaicStairs.setUnlocalizedName("stairs.bamboo_mosaic");
        Item.itemsList[bambooMosaicSingleSlab.blockID] = new ItemSlab(bambooMosaicSingleSlab, bambooMosaicDoubleSlab, false)
                .setMaxStackSize(bambooMosaicSingleSlab.getItemStackLimit());
        Item.itemsList[bambooMosaicDoubleSlab.blockID] = new ItemSlab(bambooMosaicSingleSlab, bambooMosaicDoubleSlab, true)
                .setMaxStackSize(bambooMosaicDoubleSlab.getItemStackLimit());
        registerModernItemBlocks(registryEvent);
    }

    public static Block getBlockByName(String name) {
        return MODERN_BLOCKS.get(name);
    }

    private static void registerModernItemBlocks(ItemRegistryEvent event) {
        for (Map.Entry<String, Block> entry : MODERN_BLOCKS.entrySet()) {
            String texture = modernItemTexture(entry.getKey());
            // ItemRegistryEvent uses this value for both the legacy block
            // texture name and the unlocalized name.  The legacy atlas treats
            // a namespace as literal path text, so "minecraft:foo" would be
            // looked up as textures/blocks/minecraft:foo.png.  Vanilla is the
            // default namespace here; keep the texture path unqualified.
            event.registerItemBlock(FutureMITEStart.NameSpaceCompact, texture,
                    entry.getKey(), entry.getValue());
        }
    }

    /**
     * Legacy ItemBlock registration also assigns the block's atlas icon name.
     * Keep that fallback pointed at a real modern texture when the block's
     * JSON model is assembled from several directional textures.
     */
    private static String modernItemTexture(String name) {
        return switch (name) {
            case "reinforced_deepslate" -> "reinforced_deepslate_side";
            case "sculk_catalyst" -> "sculk_catalyst_side";
            case "sculk_sensor" -> "sculk_sensor_bottom";
            case "calibrated_sculk_sensor" -> "calibrated_sculk_sensor_top";
            case "sculk_shrieker" -> "sculk_shrieker_bottom";
            default -> name;
        };
    }

    private static Block modernStone(String name, float hardness, float resistance, StepSound sound) {
        String texture = name.equals("reinforced_deepslate") ? "reinforced_deepslate_side" : name;
        Block block = new BlockSingleTexture(getNextBlockID(), Material.stone)
                .setUnlocalizedName(name)
                .setTextureName(texture)
                .setHardness(hardness)
                .setResistance(resistance)
                .setStepSound(sound)
                .setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
        MODERN_BLOCKS.put(name, block);
        return block;
    }

    private static Block modernSlab(String name, Block modelBlock) {
        Block block = new ModernSlabBlock(getNextBlockID(), name, modelBlock, modernBaseTexture(name));
        block.setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
        MODERN_BLOCKS.put(name, block);
        return block;
    }

    private static Block modernStairs(String name, Block modelBlock) {
        Block block = new ModernStairsBlock(getNextBlockID(), name, modelBlock, modernBaseTexture(name));
        block.setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
        MODERN_BLOCKS.put(name, block);
        return block;
    }

    private static Block modernWall(String name, Block modelBlock) {
        Block block = new ModernWallBlock(getNextBlockID(), name, modelBlock, modernBaseTexture(name));
        block.setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
        MODERN_BLOCKS.put(name, block);
        return block;
    }

    private static Block modernSpecial(Block block, String name) {
        block.setCreativeTab(FutureMITECreativeTabs.tabBuildingBlocks);
        MODERN_BLOCKS.put(name, block);
        return block;
    }

    private static String modernBaseTexture(String name) {
        if (name.startsWith("deepslate_brick_")) return "deepslate_bricks";
        if (name.startsWith("deepslate_tile_")) return "deepslate_tiles";
        if (name.startsWith("polished_deepslate_")) return "polished_deepslate";
        if (name.startsWith("cobbled_deepslate_")) return "cobbled_deepslate";
        return name;
    }

    public static void registerRecipes(RecipeRegistryEvent register) {
        register.registerShapedRecipe(new ItemStack(seaLantern, 1), true, "ABA", "BBB", "ABA", 'A', Item.getItem(Items.prismarineShard.itemID), 'B', Item.getItem(Items.prismarineCrystals.itemID));
        register.registerShapedRecipe(new ItemStack(smithingTable, 1), true, "II", "PP", "PP", 'I', Item.ingotIron, 'P', Block.planks);
        register.registerShapedRecipe(new ItemStack(netheriteBlock, 1), true, "III", "III", "III", 'I', NetheriteItems.netheriteIngot);
        register.registerShapelessRecipe(new ItemStack(NetheriteItems.netheriteIngot, 9), true, netheriteBlock);

        for (int woodIndex = 0; woodIndex < 4; woodIndex++) {
            register.registerShapedRecipe(new ItemStack(barrel, 1), true, "ABA", "A A", "ABA", 'A', new ItemStack((Block.planks), 1, woodIndex), 'B', new ItemStack((Block.woodSingleSlab), 1, woodIndex));
            register.registerShapedRecipe(new ItemStack(campfire, 1), true, " A ", "ABA", "CCC", 'A', Item.getItem(Item.stick.itemID), 'B', Item.getItem(Item.coal.itemID), 'C', new ItemStack(Block.wood, 1, woodIndex));
            register.registerShapedRecipe(new ItemStack(campfire, 1), true, " A ", "ABA", "CCC", 'A', Item.getItem(Item.stick.itemID), 'B', new ItemStack(Item.coal, 1, 1), 'C', new ItemStack(Block.wood, 1, woodIndex));
            register.registerShapedRecipe(new ItemStack(soulCampfire, 1), true, " A ", "ABA", "CCC", 'A', Item.getItem(Item.stick.itemID), 'B', Item.getItem(Block.slowSand), 'C', new ItemStack(Block.wood, 1, woodIndex));
            register.registerShapedRecipe(new ItemStack(grindStone, 1), true, "ABA", "C C", "   ", 'A', Item.getItem(Item.stick.itemID), 'B', Item.getItem(Block.stoneSingleSlab), 'C', new ItemStack(Block.planks, 1, woodIndex));
            register.registerShapedRecipe(new ItemStack(grindStone, 1), true, "   ", "ABA", "C C", 'A', Item.getItem(Item.stick.itemID), 'B', Item.getItem(Block.stoneSingleSlab), 'C', new ItemStack(Block.planks, 1, woodIndex));
        }

        Block[] chainBlocks = {copperChain, silverChain, goldenChain, ironChain, ancientChain, mithrilChain, adamantiumChain};
        Item[] chainNuggets = {Item.copperNugget, Item.silverNugget, Item.goldNugget, Item.ironNugget, Item.ancientMetalNugget, Item.mithrilNugget, Item.adamantiumNugget};
        Item[] chainIngots = {Item.ingotCopper, Item.ingotSilver, Item.ingotGold, Item.ingotIron, Item.ingotAncientMetal, Item.ingotMithril, Item.ingotAdamantium};
        for (int chainIndex = 0; chainIndex < chainBlocks.length; chainIndex++) {
            Item nugget = Item.getItem(chainNuggets[chainIndex].itemID), ingot = Item.getItem(chainIngots[chainIndex].itemID);
            for (String col : new String[]{"A  |B  |A  ", " A | B | A ", "  A|  B|  A"}) {
                String[] rows = col.split("\\|");
                register.registerShapedRecipe(new ItemStack(chainBlocks[chainIndex], 16), true, rows[0], rows[1], rows[2], 'A', nugget, 'B', ingot);
            }
        }

        Item stick = Item.getItem(Item.stick.itemID), slowSand = Item.getItem(Block.slowSand);
        for (Object coalFuel : new Object[]{Item.getItem(Item.coal.itemID), new ItemStack(Item.coal, 1, 1)}) {
            for (String col : new String[]{"A  |B  |C  ", " A | B | C ", "  A|  B|  C"}) {
                String[] rows = col.split("\\|");
                register.registerShapedRecipe(new ItemStack(soulTorch, 4), true, rows[0], rows[1], rows[2], 'A', coalFuel, 'B', stick, 'C', slowSand);
            }
        }

        Item torchItem = Item.getItem(Blocks.torchWood);
        Block[] lanternBlocks = {copperLantern, silverLantern, goldenLantern, ironLantern, soulLantern, ancientLantern, mithrilLantern, adamantiumLantern};
        Item[] lanternNuggets = {Item.copperNugget, Item.silverNugget, Item.goldNugget, Item.ironNugget, Item.ironNugget, Item.ancientMetalNugget, Item.mithrilNugget, Item.adamantiumNugget};
        Object[] lanternTorches = {torchItem, torchItem, torchItem, Item.getItem(Block.torchWood), Item.getItem(Blocks.soulTorch), torchItem, torchItem, torchItem};
        for (int lanternIndex = 0; lanternIndex < lanternBlocks.length; lanternIndex++)
            register.registerShapedRecipe(new ItemStack(lanternBlocks[lanternIndex], 1), true, "AAA", "ABA", "AAA", 'A', Item.getItem(lanternNuggets[lanternIndex].itemID), 'B', lanternTorches[lanternIndex]);

        BlockModTrapDoor[] trapDoors = {birchTrapDoor, jungleTrapDoor, spruceTrapDoor};
        int[] trapDoorPlanks = {2, 3, 1};
        for (int trapIndex = 0; trapIndex < trapDoors.length; trapIndex++) {
            register.registerShapedRecipe(new ItemStack(trapDoors[trapIndex], 2), true, "AAA", "AAA", "   ", 'A', new ItemStack(Block.planks, 1, trapDoorPlanks[trapIndex]));
            register.registerShapedRecipe(new ItemStack(trapDoors[trapIndex], 2), true, "   ", "AAA", "AAA", 'A', new ItemStack(Block.planks, 1, trapDoorPlanks[trapIndex]));
        }

        Block[][] wallPairs = {{stoneBrickWall, Block.stoneBrick}, {BrickWall, Block.brick}, {endStoneBrickWall, endStoneBrick}};
        for (Block[] wallPair : wallPairs) {
            register.registerShapedRecipe(new ItemStack(wallPair[0], 8), true, "   ", "AAA", "AAA", 'A', Item.getItem(wallPair[1]));
            register.registerShapedRecipe(new ItemStack(wallPair[0], 8), true, "AAA", "AAA", "   ", 'A', Item.getItem(wallPair[1]));
        }
        register.registerShapedRecipe(new ItemStack(mudBrickWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(mudBricks));
        register.registerShapedRecipe(new ItemStack(mudBrickWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(mudBricks));

        for (String pattern : new String[]{"AA |AA |   ", " AA| AA|   ", "   |AA |AA ", "   | AA| AA"}) {
            String[] rows = pattern.split("\\|");
            register.registerShapedRecipe(new ItemStack(endStoneBrick, 4), true, rows[0], rows[1], rows[2], 'A', Item.getItem(Block.whiteStone));
        }

        //WoodWorkBench
/*        birchWorkbench.registerRecipe(register);
        jungleWorkbench.registerRecipe(register);
        spruceWorkbench.registerRecipe(register);
        oakWorkbench.registerRecipe(register);*/

        //0 oak   1 spruce   2 birch  3 jungle
        BlockModLog[] vanillaLogs = {oakLog, spruceLog, birchLog, jungleLog};
        for (int woodIndex = 0; woodIndex < 4; woodIndex++)
            for (int metaIndex = 0; metaIndex < 4; metaIndex++)
                register.registerShapedRecipe(new ItemStack(planks, 4, woodIndex), true, "A", 'A', new ItemStack(vanillaLogs[woodIndex], 1, metaIndex));

        Block[] strippedWoods = {strippedBirchWood, strippedJungleWood, strippedOakWood, strippedSpruceWood};
        BlockModLog[] strippedLogs = {birchLog, jungleLog, oakLog, spruceLog};
        for (int logIndex = 0; logIndex < strippedWoods.length; logIndex++) {
            for (String pattern : new String[]{"AA |AA |   ", " AA| AA|   ", "   |AA |AA ", "   | AA| AA"}) {
                String[] rows = pattern.split("\\|");
                register.registerShapedRecipe(new ItemStack(strippedWoods[logIndex], 3), true, rows[0], rows[1], rows[2], 'A', Item.getItem(strippedLogs[logIndex]));
            }
        }

       /* register.registerShapedRecipe(new ItemStack(oakLog, 3, 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(wood, 1, 0)});
        register.registerShapedRecipe(new ItemStack(spruceLog, 3, 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(wood, 1, 1)});
        register.registerShapedRecipe(new ItemStack(birchLog, 3, 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(wood, 1, 2)});
        register.registerShapedRecipe(new ItemStack(jungleLog, 3, 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(wood, 1, 3)});

        for (int i = 0; i <= 1; i++) {
            register.registerShapedRecipe(new ItemStack(birchLog, 3, i + 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(birchLog, 1, i)});
            register.registerShapedRecipe(new ItemStack(jungleLog, 3, i + 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(jungleLog, 1, i)});
            register.registerShapedRecipe(new ItemStack(oakLog, 3, i + 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(oakLog, 1, i)});
            register.registerShapedRecipe(new ItemStack(spruceLog, 3, i + 2), true, new Object[]{"AA", "AA", Character.valueOf('A'), new ItemStack(spruceLog, 1, i)});
        }
        for (int i = 0; i < 4; i++) {
            register.registerShapedRecipe(new ItemStack(planks, 4, 0), true, "A", 'A', new ItemStack(oakLog, 1, i));
            register.registerShapedRecipe(new ItemStack(planks, 4, 1), true, "A", 'A', new ItemStack(spruceLog, 1, i));
            register.registerShapedRecipe(new ItemStack(planks, 4, 2), true, "A", 'A', new ItemStack(birchLog, 1, i));
            register.registerShapedRecipe(new ItemStack(planks, 4, 3), true, "A", 'A', new ItemStack(jungleLog, 1, i));
        }
*/
        birchTrapDoor.registerRecipeWithVanilla(register, 1);
        jungleTrapDoor.registerRecipeWithVanilla(register, 2);
        spruceTrapDoor.registerRecipeWithVanilla(register, 3);

        acacia.registerRecipes(register);
        darkOak.registerRecipes(register);
        cherry.registerRecipes(register);
        mangrove.registerRecipes(register);
        bamboo.registerRecipes(register);
        register.registerShapedRecipe(new ItemStack(bambooMosaic, 1), true, "A", "A", 'A', new ItemStack(bamboo.SingleSlab));
        register.registerShapedRecipe(new ItemStack(bambooMosaicStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(bambooMosaic));
        register.registerShapedRecipe(new ItemStack(bambooMosaicSingleSlab, 6), true, "AAA", 'A', new ItemStack(bambooMosaic));
        register.registerShapelessRecipe(new ItemStack(mud, 1), true, new ItemStack(Block.dirt), new ItemStack(Item.bowlWater));
        register.registerShapelessRecipe(new ItemStack(packedMud, 1), true, new ItemStack(mud), new ItemStack(Item.wheat));
        register.registerShapedRecipe(new ItemStack(mudBricks, 4), true, "AA", "AA", 'A', new ItemStack(packedMud));
        register.registerShapedRecipe(new ItemStack(mudBrickStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(mudBricks));
        register.registerShapedRecipe(new ItemStack(mudBrickSingleSlab, 6), true, "AAA", 'A', new ItemStack(mudBricks));
        register.registerShapedRecipe(new ItemStack(polishedTuff, 4), true, "AA", "AA", 'A', new ItemStack(tuff));
        register.registerShapedRecipe(new ItemStack(tuffBricks, 4), true, "AA", "AA", 'A', new ItemStack(polishedTuff));
        register.registerShapedRecipe(new ItemStack(chiseledTuff, 1), true, "A", "A", 'A', new ItemStack(polishedTuffSingleSlab));
        register.registerShapedRecipe(new ItemStack(chiseledTuffBricks, 1), true, "A", "A", 'A', new ItemStack(tuffBrickSingleSlab));
        register.registerShapedRecipe(new ItemStack(tuffStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(tuff));
        register.registerShapedRecipe(new ItemStack(polishedTuffStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(polishedTuff));
        register.registerShapedRecipe(new ItemStack(tuffBrickStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(tuffBricks));
        register.registerShapedRecipe(new ItemStack(tuffSingleSlab, 6), true, "AAA", 'A', new ItemStack(tuff));
        register.registerShapedRecipe(new ItemStack(polishedTuffSingleSlab, 6), true, "AAA", 'A', new ItemStack(polishedTuff));
        register.registerShapedRecipe(new ItemStack(tuffBrickSingleSlab, 6), true, "AAA", 'A', new ItemStack(tuffBricks));
        register.registerShapedRecipe(new ItemStack(tuffWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(tuff));
        register.registerShapedRecipe(new ItemStack(tuffWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(tuff));
        register.registerShapedRecipe(new ItemStack(polishedTuffWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(polishedTuff));
        register.registerShapedRecipe(new ItemStack(polishedTuffWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(polishedTuff));
        register.registerShapedRecipe(new ItemStack(tuffBrickWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(tuffBricks));
        register.registerShapedRecipe(new ItemStack(tuffBrickWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(tuffBricks));
        register.registerShapedRecipe(new ItemStack(polishedBlackstone, 4), true, "AA", "AA", 'A', new ItemStack(blackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneBricks, 4), true, "AA", "AA", 'A', new ItemStack(polishedBlackstone));
        register.registerShapedRecipe(new ItemStack(chiseledPolishedBlackstone, 1), true, "A", "A", 'A', new ItemStack(polishedBlackstoneBrickSingleSlab));
        register.registerShapedRecipe(new ItemStack(blackstoneStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(blackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(polishedBlackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneBrickStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(polishedBlackstoneBricks));
        register.registerShapedRecipe(new ItemStack(blackstoneSingleSlab, 6), true, "AAA", 'A', new ItemStack(blackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneSingleSlab, 6), true, "AAA", 'A', new ItemStack(polishedBlackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneBrickSingleSlab, 6), true, "AAA", 'A', new ItemStack(polishedBlackstoneBricks));
        register.registerShapedRecipe(new ItemStack(blackstoneWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(blackstone));
        register.registerShapedRecipe(new ItemStack(blackstoneWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(blackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(polishedBlackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(polishedBlackstone));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneBrickWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(polishedBlackstoneBricks));
        register.registerShapedRecipe(new ItemStack(polishedBlackstoneBrickWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(polishedBlackstoneBricks));
        register.registerShapedRecipe(new ItemStack(redNetherBrickStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(redNetherBricks));
        register.registerShapedRecipe(new ItemStack(redNetherBrickSingleSlab, 6), true, "AAA", 'A', new ItemStack(redNetherBricks));
        register.registerShapedRecipe(new ItemStack(redNetherBrickWall, 8), true, "   ", "AAA", "AAA", 'A', new ItemStack(redNetherBricks));
        register.registerShapedRecipe(new ItemStack(redNetherBrickWall, 8), true, "AAA", "AAA", "   ", 'A', new ItemStack(redNetherBricks));
        register.registerShapedRecipe(new ItemStack(copperBlock, 1), true, "AAA", "AAA", "AAA", 'A', Item.getItem(Item.ingotCopper.itemID));
        register.registerShapelessRecipe(new ItemStack(Item.getItem(Item.ingotCopper.itemID), 9), true, new ItemStack(copperBlock));
        register.registerShapedRecipe(new ItemStack(cutCopper, 4), true, "AA", "AA", 'A', new ItemStack(copperBlock));
        register.registerShapedRecipe(new ItemStack(cutCopperStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(cutCopper));
        register.registerShapedRecipe(new ItemStack(cutCopperSingleSlab, 6), true, "AAA", 'A', new ItemStack(cutCopper));
        register.registerShapedRecipe(new ItemStack(exposedCutCopperStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(exposedCutCopper));
        register.registerShapedRecipe(new ItemStack(exposedCutCopperSingleSlab, 6), true, "AAA", 'A', new ItemStack(exposedCutCopper));
        register.registerShapedRecipe(new ItemStack(weatheredCutCopperStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(weatheredCutCopper));
        register.registerShapedRecipe(new ItemStack(weatheredCutCopperSingleSlab, 6), true, "AAA", 'A', new ItemStack(weatheredCutCopper));
        register.registerShapedRecipe(new ItemStack(oxidizedCutCopperStairs, 4), true, "A  ", "AA ", "AAA", 'A', new ItemStack(oxidizedCutCopper));
        register.registerShapedRecipe(new ItemStack(oxidizedCutCopperSingleSlab, 6), true, "AAA", 'A', new ItemStack(oxidizedCutCopper));
        register.registerShapedRecipe(new ItemStack(polishedBasalt, 4), true, "AA", "AA", 'A', new ItemStack(basalt));
        register.registerShapedRecipe(new ItemStack(packedIce, 1), true, "AAA", "AAA", "AAA", 'A', new ItemStack(Block.ice));
        register.registerShapedRecipe(new ItemStack(blueIce, 1), true, "AAA", "AAA", "AAA", 'A', new ItemStack(packedIce));
        register.registerShapelessRecipe(new ItemStack(muddyMangroveRoots, 1), true, new ItemStack(mangroveRoots), new ItemStack(mud));

        for (BlockFenceGateExtend fenceGate : new BlockFenceGateExtend[]{spruceFenceGate, birchFenceGate, jungleFenceGate})
            fenceGate.registerRecipe(register);
        for (BlockWoodFenceExtend woodFence : new BlockWoodFenceExtend[]{spruceFence, birchFence, jungleFence})
            woodFence.registerRecipe(register);
        register.registerShapedRecipe(new ItemStack(Block.fence, 3), true, "ABA", "ABA", 'A', new ItemStack(Block.planks, 1, 0), 'B', Item.stick);
        register.registerShapedRecipe(new ItemStack(Block.fence, 2), true, "SSS", "SSS", 'S', Item.stick);
    }

    public static void furnaceRecipe() {
        FurnaceRecipes.smelting().addSmelting(sponge.blockID, new ItemStack(Item.itemsList[sponge.blockID], 1, 0));
        FurnaceRecipes.smelting().addSmelting(ancientDebris.blockID, new ItemStack(NetheriteItems.netheriteScrap, 1));
        FurnaceRecipes.smelting().addSmelting(polishedBlackstoneBricks.blockID, new ItemStack(crackedPolishedBlackstoneBricks, 1));
        FurnaceRecipes.smelting().addSmelting(Block.netherBrick.blockID, new ItemStack(crackedNetherBricks, 1));
        FurnaceRecipes.smelting().addSmelting(basalt.blockID, new ItemStack(smoothBasalt, 1));
    }

    public static int getNextBlockID() {
        return IdUtil.getNextBlockID();
    }
}
