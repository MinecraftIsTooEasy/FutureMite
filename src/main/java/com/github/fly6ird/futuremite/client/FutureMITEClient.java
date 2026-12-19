package com.github.fly6ird.futuremite.client;

import com.github.fly6ird.futuremite.ancientcity.client.AncientCityClient;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.blocks.BlockBamboo;
import com.github.fly6ird.futuremite.blocks.BlockMaterialPane;
import com.github.fly6ird.futuremite.client.sound.BeeAmbientSoundController;
import com.github.fly6ird.futuremite.client.render.BedItemRenderer;
import com.github.fly6ird.futuremite.client.render.ShulkerBoxItemRenderer;
import com.github.fly6ird.futuremite.client.render.BedWorldRenderer;
import com.github.fly6ird.futuremite.items.Items;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.listener.IJsonModelListener;
import moddedmite.rustedironcore.api.model.JsonModelRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.Block;
import net.minecraft.IBlockAccess;
import net.minecraft.ResourceLocation;

import java.util.Map;

/** Registers client-only model overrides consumed by RustedIronCore. */
public final class FutureMITEClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        AncientCityClient.register();
        Handlers.Tick.register(new BeeAmbientSoundController());
        Handlers.JsonModel.register(new IJsonModelListener() {
            @Override
            public void onJsonModelRegister(JsonModelRegistry registry) {
                registerBlockModelAndItem(registry, Blocks.grindStone, "grindstone");
                registerBlockModelAndItem(registry, Blocks.endRod, "end_rod");
                registerBlockModelAndItem(registry, Blocks.lightningRod, "lightning_rod");
                registerBlockModelAndItem(registry, Blocks.composter, "composter");
                registerSoulLantern(registry);
                registry.registerItemModel(Items.amethystShard, "futuremite:item/amethyst_shard");
                registry.registerItemModel(Items.leatherHorseArmor, "futuremite:item/leather_horse_armor");
                registry.registerItemModel(Items.oakHangingSign, "minecraft:item/oak_hanging_sign");
                registry.registerItemModel(Items.birchSign, "minecraft:item/birch_sign");
                registry.registerItemModel(Items.jungleSign, "minecraft:item/jungle_sign");
                registry.registerItemModel(Items.spruceSign, "minecraft:item/spruce_sign");
                registry.registerItemModel(Items.birchHangingSign, "minecraft:item/birch_hanging_sign");
                registry.registerItemModel(Items.jungleHangingSign, "minecraft:item/jungle_hanging_sign");
                registry.registerItemModel(Items.spruceHangingSign, "minecraft:item/spruce_hanging_sign");
                registry.registerItemModel(Items.shulkerShell, "minecraft:item/shulker_shell");
                registry.registerItemModel(Blocks.blackShulkerBox, "minecraft:item/black_shulker_box");
                registry.registerBuiltInRenderer(Blocks.blackShulkerBox, new ShulkerBoxItemRenderer("black"));
                registry.registerItemModel(Blocks.blueShulkerBox, "minecraft:item/blue_shulker_box");
                registry.registerBuiltInRenderer(Blocks.blueShulkerBox, new ShulkerBoxItemRenderer("blue"));
                registry.registerItemModel(Blocks.brownShulkerBox, "minecraft:item/brown_shulker_box");
                registry.registerBuiltInRenderer(Blocks.brownShulkerBox, new ShulkerBoxItemRenderer("brown"));
                registry.registerItemModel(Blocks.cyanShulkerBox, "minecraft:item/cyan_shulker_box");
                registry.registerBuiltInRenderer(Blocks.cyanShulkerBox, new ShulkerBoxItemRenderer("cyan"));
                registry.registerItemModel(Blocks.grayShulkerBox, "minecraft:item/gray_shulker_box");
                registry.registerBuiltInRenderer(Blocks.grayShulkerBox, new ShulkerBoxItemRenderer("gray"));
                registry.registerItemModel(Blocks.greenShulkerBox, "minecraft:item/green_shulker_box");
                registry.registerBuiltInRenderer(Blocks.greenShulkerBox, new ShulkerBoxItemRenderer("green"));
                registry.registerItemModel(Blocks.lightBlueShulkerBox, "minecraft:item/light_blue_shulker_box");
                registry.registerBuiltInRenderer(Blocks.lightBlueShulkerBox, new ShulkerBoxItemRenderer("light_blue"));
                registry.registerItemModel(Blocks.lightGrayShulkerBox, "minecraft:item/light_gray_shulker_box");
                registry.registerBuiltInRenderer(Blocks.lightGrayShulkerBox, new ShulkerBoxItemRenderer("light_gray"));
                registry.registerItemModel(Blocks.limeShulkerBox, "minecraft:item/lime_shulker_box");
                registry.registerBuiltInRenderer(Blocks.limeShulkerBox, new ShulkerBoxItemRenderer("lime"));
                registry.registerItemModel(Blocks.magentaShulkerBox, "minecraft:item/magenta_shulker_box");
                registry.registerBuiltInRenderer(Blocks.magentaShulkerBox, new ShulkerBoxItemRenderer("magenta"));
                registry.registerItemModel(Blocks.orangeShulkerBox, "minecraft:item/orange_shulker_box");
                registry.registerBuiltInRenderer(Blocks.orangeShulkerBox, new ShulkerBoxItemRenderer("orange"));
                registry.registerItemModel(Blocks.pinkShulkerBox, "minecraft:item/pink_shulker_box");
                registry.registerBuiltInRenderer(Blocks.pinkShulkerBox, new ShulkerBoxItemRenderer("pink"));
                registry.registerItemModel(Blocks.purpleShulkerBox, "minecraft:item/purple_shulker_box");
                registry.registerBuiltInRenderer(Blocks.purpleShulkerBox, new ShulkerBoxItemRenderer("purple"));
                registry.registerItemModel(Blocks.redShulkerBox, "minecraft:item/red_shulker_box");
                registry.registerBuiltInRenderer(Blocks.redShulkerBox, new ShulkerBoxItemRenderer("red"));
                registry.registerItemModel(Blocks.shulkerBox, "minecraft:item/shulker_box");
                registry.registerBuiltInRenderer(Blocks.shulkerBox, new ShulkerBoxItemRenderer(""));
                registry.registerItemModel(Blocks.whiteShulkerBox, "minecraft:item/white_shulker_box");
                registry.registerBuiltInRenderer(Blocks.whiteShulkerBox, new ShulkerBoxItemRenderer("white"));
                registry.registerItemModel(Blocks.yellowShulkerBox, "minecraft:item/yellow_shulker_box");
                registry.registerBuiltInRenderer(Blocks.yellowShulkerBox, new ShulkerBoxItemRenderer("yellow"));

                registerCommandBlock(registry, Blocks.commandBlock, "command_block");
                registerCommandBlock(registry, Blocks.chainCommandBlock, "chain_command_block");
                registerCommandBlock(registry, Blocks.repeatingCommandBlock, "repeating_command_block");
                registry.registerBlockState(Blocks.jigsaw, "minecraft:jigsaw");
                registry.registerBlockStateProperties(Blocks.jigsaw,
                        (block, access, x, y, z, metadata, properties) ->
                                properties.put("orientation", jigsawOrientation(metadata)));
                registry.registerItemModel(Blocks.jigsaw, "minecraft:item/jigsaw");
                registry.registerBlockStateProperties(Blocks.structureBlockFm,
                        (block, access, x, y, z, metadata, properties) ->
                                properties.put("mode", structureMode(metadata)));
                registry.registerBlockState(Blocks.structureBlockFm, "minecraft:structure_block");
                registry.registerItemModel(Blocks.structureBlockFm, "minecraft:item/structure_block");

                // Beds keep BlockBed's native renderer; modern bed.json is only a special-renderer hook.
                registerBed(registry, Blocks.blackBed, "black");
                registerBed(registry, Blocks.blueBed, "blue");
                registerBed(registry, Blocks.brownBed, "brown");
                registerBed(registry, Blocks.cyanBed, "cyan");
                registerBed(registry, Blocks.grayBed, "gray");
                registerBed(registry, Blocks.greenBed, "green");
                registerBed(registry, Blocks.lightBlueBed, "light_blue");
                registerBed(registry, Blocks.lightGrayBed, "light_gray");
                registerBed(registry, Blocks.limeBed, "lime");
                registerBed(registry, Blocks.magentaBed, "magenta");
                registerBed(registry, Blocks.orangeBed, "orange");
                registerBed(registry, Blocks.pinkBed, "pink");
                registerBed(registry, Blocks.purpleBed, "purple");
                registerBed(registry, Blocks.redBed, "red");
                registerBed(registry, Blocks.whiteBed, "white");
                registerBed(registry, Blocks.yellowBed, "yellow");

                registry.registerBlockState(Blocks.heavyCore, "futuremite:heavy_core");

                registerScaffolding(registry);
                registerPane(registry, Blocks.glassPane, "glass_pane");
                registerPane(registry, Blocks.whiteStainedGlassPane, "white_stained_glass_pane");
                registerPane(registry, Blocks.orangeStainedGlassPane, "orange_stained_glass_pane");
                registerPane(registry, Blocks.magentaStainedGlassPane, "magenta_stained_glass_pane");
                registerPane(registry, Blocks.lightBlueStainedGlassPane, "light_blue_stained_glass_pane");
                registerPane(registry, Blocks.yellowStainedGlassPane, "yellow_stained_glass_pane");
                registerPane(registry, Blocks.limeStainedGlassPane, "lime_stained_glass_pane");
                registerPane(registry, Blocks.pinkStainedGlassPane, "pink_stained_glass_pane");
                registerPane(registry, Blocks.grayStainedGlassPane, "gray_stained_glass_pane");
                registerPane(registry, Blocks.lightGrayStainedGlassPane, "light_gray_stained_glass_pane");
                registerPane(registry, Blocks.cyanStainedGlassPane, "cyan_stained_glass_pane");
                registerPane(registry, Blocks.purpleStainedGlassPane, "purple_stained_glass_pane");
                registerPane(registry, Blocks.blueStainedGlassPane, "blue_stained_glass_pane");
                registerPane(registry, Blocks.brownStainedGlassPane, "brown_stained_glass_pane");
                registerPane(registry, Blocks.greenStainedGlassPane, "green_stained_glass_pane");
                registerPane(registry, Blocks.redStainedGlassPane, "red_stained_glass_pane");
                registerPane(registry, Blocks.blackStainedGlassPane, "black_stained_glass_pane");
                registerPane(registry, Blocks.ironBars, "iron_bars");

                registerBlockStateAndItem(registry, Blocks.azaleaLeaves, "azalea_leaves");
                registerBlockStateAndItem(registry, Blocks.floweringAzaleaLeaves, "flowering_azalea_leaves");
                registerBlockStateAndItem(registry, Blocks.cherryLeaves, "cherry_leaves");
                registerBlockStateAndItem(registry, Blocks.acaciaLeaves, "acacia_leaves");
                registerBlockStateAndItem(registry, Blocks.darkOakLeaves, "dark_oak_leaves");
                registerBlockStateAndItem(registry, Blocks.mangroveLeaves, "mangrove_leaves");

                registerBlockModelAndItem(registry, Blocks.acacia.Leaves, "acacia_tree_leaves");
                registerBlockModelAndItem(registry, Blocks.darkOak.Leaves, "dark_oak_tree_leaves");
                registerBlockModelAndItem(registry, Blocks.cherry.Leaves, "cherry_tree_leaves");
                registerBlockModelAndItem(registry, Blocks.mangrove.Leaves, "mangrove_tree_leaves");
                // Bamboo leaves are state properties of the stalk, exactly as in the modern blockstate.
                registerBamboo(registry);
            }
        });
    }

    private static void registerBed(JsonModelRegistry registry, Block bed, String color) {
        registry.registerItemModel(bed, "futuremite:item/" + color + "_bed");
        registry.registerBuiltInRenderer(bed, new BedItemRenderer(color));
        BedWorldRenderer.registerTexture(bed,
                new ResourceLocation("futuremite:textures/entity/bed/" + color + ".png"));
    }

    private static void registerSoulLantern(JsonModelRegistry registry) {
        registry.registerBlockState(Blocks.soulLantern, "minecraft:soul_lantern");
        registry.registerBlockStateProperties(Blocks.soulLantern,
                (block, access, x, y, z, metadata, properties) ->
                        properties.put("hanging", Boolean.toString(metadata != 0)));
        registry.registerItemModel(Blocks.soulLantern, "minecraft:item/soul_lantern");
    }

    private static void registerCommandBlock(JsonModelRegistry registry, Block block, String name) {
        registry.registerBlockState(block, "minecraft:" + name);
        registry.registerBlockStateProperties(block, (value, access, x, y, z, metadata, properties) -> {
            properties.put("conditional", Boolean.toString((metadata & 8) != 0));
            properties.put("facing", commandFacing(metadata));
        });
        registry.registerItemModel(block, "minecraft:item/" + name);
    }

    private static String commandFacing(int metadata) {
        return switch (metadata & 7) {
            case 0 -> "down";
            case 1 -> "up";
            case 2 -> "north";
            case 3 -> "south";
            case 4 -> "west";
            default -> "east";
        };
    }

    private static String jigsawOrientation(int metadata) {
        return switch (metadata % 12) {
            case 0 -> "north_up";
            case 1 -> "east_up";
            case 2 -> "south_up";
            case 3 -> "west_up";
            case 4 -> "up_north";
            case 5 -> "up_east";
            case 6 -> "up_south";
            case 7 -> "up_west";
            case 8 -> "down_north";
            case 9 -> "down_east";
            case 10 -> "down_south";
            default -> "down_west";
        };
    }

    private static String structureMode(int metadata) {
        return switch (metadata & 3) {
            case 0 -> "save";
            case 1 -> "load";
            case 2 -> "corner";
            default -> "data";
        };
    }

    private static void registerBlockModelAndItem(JsonModelRegistry registry, Block block, String name) {
        registry.registerBlockModel(block, "futuremite:block/" + name);
        registry.registerItemModel(block, "futuremite:item/" + name);
    }

    private static void registerBlockStateAndItem(JsonModelRegistry registry, Block block, String name) {
        registry.registerBlockState(block, "futuremite:" + name);
        registry.registerItemModel(block, "futuremite:item/" + name);
    }

    private static void registerScaffolding(JsonModelRegistry registry) {
        registerBlockStateAndItem(registry, Blocks.scaffolding, "scaffolding");
        registry.registerBlockStateProperties(Blocks.scaffolding, (block, blockAccess, x, y, z, metadata, properties) -> {
            boolean bottom = blockAccess != null && blockAccess.getBlockId(x, y - 1, z) != block.blockID;
            properties.put("bottom", Boolean.toString(bottom));
        });
    }

    private static void registerPane(JsonModelRegistry registry, Block pane, String blockState) {
        registerBlockStateAndItem(registry, pane, blockState);
        registry.registerBlockStateProperties(pane, FutureMITEClient::resolvePaneProperties);
    }

    private static void resolvePaneProperties(Block block, IBlockAccess blockAccess, int x, int y, int z,
                                               int metadata, Map<String, String> properties) {
        BlockMaterialPane pane = (BlockMaterialPane) block;
        boolean north = blockAccess != null && pane.canThisPaneConnectToThisBlockID(blockAccess.getBlockId(x, y, z - 1));
        boolean south = blockAccess != null && pane.canThisPaneConnectToThisBlockID(blockAccess.getBlockId(x, y, z + 1));
        boolean west = blockAccess != null && pane.canThisPaneConnectToThisBlockID(blockAccess.getBlockId(x - 1, y, z));
        boolean east = blockAccess != null && pane.canThisPaneConnectToThisBlockID(blockAccess.getBlockId(x + 1, y, z));
        properties.put("north", Boolean.toString(north));
        properties.put("south", Boolean.toString(south));
        properties.put("west", Boolean.toString(west));
        properties.put("east", Boolean.toString(east));
    }

    private static void registerBamboo(JsonModelRegistry registry) {
        registry.registerBlockState(Blocks.bamboo.Bamboo, "futuremite:bamboo");
        registry.registerBlockStateProperties(Blocks.bamboo.Bamboo,
                (block, blockAccess, x, y, z, metadata, properties) -> {
                    properties.put("age", Integer.toString(BlockBamboo.getAge(metadata)));
                    properties.put("leaves", switch (BlockBamboo.getLeaves(metadata)) {
                        case BlockBamboo.LEAVES_SMALL -> "small";
                        case BlockBamboo.LEAVES_LARGE -> "large";
                        default -> "none";
                    });
                    properties.put("stage", Integer.toString(BlockBamboo.getStage(metadata)));
                });
        registry.registerItemModel(Items.bamboo, "futuremite:item/bamboo");
    }
}
