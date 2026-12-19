package com.github.fly6ird.futuremite.ancientcity.world;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.github.fly6ird.futuremite.ancientcity.AncientCityItems;
import com.github.fly6ird.futuremite.blocks.Blocks;
import com.github.fly6ird.futuremite.items.Items;
import net.minecraft.Block;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import net.minecraft.TileEntityChest;
import net.minecraft.WeightedRandomChestContent;
import net.minecraft.World;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Bridges the checked-in modern loot table to MITE's weighted chest API. */
public final class AncientCityLoot {

    private static final String RESOURCE = "/data/minecraft/loot_table/chests/ancient_city.json";
    private static volatile LootDefinition definition;

    public static void fill(World world, Random random, TileEntityChest chest, int y) {
        LootDefinition loaded = getDefinition();
        if (loaded.contents.length == 0) return;
        int rolls = loaded.minRolls + random.nextInt(loaded.maxRolls - loaded.minRolls + 1);
        WeightedRandomChestContent.generateChestContents(world, y, random, loaded.contents, chest, rolls, null);
    }

    /** Converts modern string-id/count compounds used by structure NBT to MITE's numeric format. */
    public static void convertItemList(NBTTagCompound tileNbt) {
        if (!tileNbt.hasKey("Items")) return;
        NBTTagList items = tileNbt.getTagList("Items");
        for (int index = items.tagCount() - 1; index >= 0; --index) {
            NBTTagCompound item = (NBTTagCompound) items.tagAt(index);
            if (item.hasKey("id")) {
                String id = item.getString("id");
                LootItem resolved = resolveItem(id);
                if (resolved == null) {
                    items.removeTag(index);
                    continue;
                }
                item.setShort("id", (short) resolved.itemId);
                if (resolved.subtype != 0) item.setShort("Damage", (short) resolved.subtype);
            }
            if (item.hasKey("count")) {
                item.setByte("Count", (byte) Math.max(1, item.getInteger("count")));
                item.removeTag("count");
            }
            if (!item.hasKey("Count")) item.setByte("Count", (byte) 1);
        }
    }

    private static LootDefinition getDefinition() {
        LootDefinition loaded = definition;
        if (loaded != null) return loaded;
        synchronized (AncientCityLoot.class) {
            loaded = definition;
            if (loaded == null) {
                loaded = readDefinition();
                definition = loaded;
            }
            return loaded;
        }
    }

    private static LootDefinition readDefinition() {
        try (InputStream stream = AncientCityLoot.class.getResourceAsStream(RESOURCE)) {
            if (stream == null) return LootDefinition.EMPTY;
            JsonObject root = new JsonParser().parse(new InputStreamReader(stream, StandardCharsets.UTF_8))
                    .getAsJsonObject();
            JsonArray pools = root.getAsJsonArray("pools");
            if (pools == null || pools.size() == 0) return LootDefinition.EMPTY;
            JsonObject pool = pools.get(0).getAsJsonObject();
            Rolls rolls = readRolls(pool.get("rolls"));
            List<WeightedRandomChestContent> entries = new ArrayList<>();
            JsonArray rawEntries = pool.getAsJsonArray("entries");
            if (rawEntries != null) {
                for (JsonElement rawEntry : rawEntries) {
                    if (!rawEntry.isJsonObject()) continue;
                    JsonObject entry = rawEntry.getAsJsonObject();
                    if (!"minecraft:item".equals(entry.has("type") ? entry.get("type").getAsString() : "")) {
                        continue;
                    }
                    LootItem item = resolveItem(entry.has("name") ? entry.get("name").getAsString() : "");
                    if (item == null) continue;
                    Count count = readCount(entry.getAsJsonArray("functions"));
                    int weight = entry.has("weight") ? Math.max(1, entry.get("weight").getAsInt()) : 1;
                    entries.add(new WeightedRandomChestContent(item.itemId, item.subtype,
                            count.min, count.max, weight));
                }
            }
            return new LootDefinition(entries.toArray(new WeightedRandomChestContent[0]), rolls.min, rolls.max);
        } catch (IOException | RuntimeException exception) {
            System.err.println("[AncientCity] Could not read loot table: " + exception);
            return LootDefinition.EMPTY;
        }
    }

    private static Rolls readRolls(JsonElement element) {
        if (element == null || element.isJsonPrimitive()) {
            int value = element == null ? 1 : Math.max(1, element.getAsInt());
            return new Rolls(value, value);
        }
        JsonObject object = element.getAsJsonObject();
        if ("minecraft:uniform".equals(object.has("type") ? object.get("type").getAsString() : "")) {
            int min = Math.max(0, object.get("min").getAsInt());
            int max = Math.max(min, object.get("max").getAsInt());
            return new Rolls(min, max);
        }
        return new Rolls(1, 1);
    }

    private static Count readCount(JsonArray functions) {
        if (functions == null) return new Count(1, 1);
        for (JsonElement rawFunction : functions) {
            if (!rawFunction.isJsonObject()) continue;
            JsonObject function = rawFunction.getAsJsonObject();
            if (!"minecraft:set_count".equals(function.has("function")
                    ? function.get("function").getAsString() : "")) continue;
            JsonElement count = function.get("count");
            if (count == null || count.isJsonPrimitive()) {
                int value = count == null ? 1 : Math.max(1, count.getAsInt());
                return new Count(value, value);
            }
            JsonObject uniform = count.getAsJsonObject();
            int min = Math.max(1, uniform.get("min").getAsInt());
            int max = Math.max(min, uniform.get("max").getAsInt());
            return new Count(min, max);
        }
        return new Count(1, 1);
    }

    private static LootItem resolveItem(String name) {
        String id = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        return switch (id) {
            case "enchanted_golden_apple" -> item(Item.appleGold);
            case "golden_apple" -> item(Item.appleGold);
            case "music_disc_otherside" -> item(AncientCityItems.MUSIC_DISC_OTHERSIDE);
            case "compass" -> item(Item.compass);
            case "sculk_catalyst" -> block(Blocks.sculkCatalyst);
            case "name_tag" -> item(Item.nameTag);
            // Ancient City's diamond-tier rewards use MITE's corresponding ancient-metal tier.
            case "diamond_hoe" -> item(Item.hoeAncientMetal);
            case "lead" -> item(Item.leash);
            case "diamond_horse_armor" -> item(Item.horseArmorAncientMetal);
            case "saddle" -> item(Item.saddle);
            case "music_disc_13" -> item(Item.record13);
            case "music_disc_cat" -> item(Item.recordCat);
            case "diamond_leggings" -> item(Item.legsAncientMetal);
            case "book" -> item(Item.book);
            case "sculk" -> block(Blocks.sculk);
            case "sculk_sensor" -> block(Blocks.sculkSensor);
            case "candle" -> block(Blocks.candle);
            case "amethyst_shard" -> item(Item.shardDiamond);
            case "experience_bottle" -> item(Item.expBottle);
            case "glow_berries" -> item(Items.glowBerries);
            case "iron_leggings" -> item(Item.legsIron);
            case "echo_shard" -> item(AncientCityItems.ECHO_SHARD);
            case "disc_fragment_5" -> item(AncientCityItems.DISC_FRAGMENT_5);
            case "potion" -> new LootItem(Item.potion.itemID, 8225);
            case "bone" -> item(Item.bone);
            case "soul_torch" -> block(Blocks.soulTorch);
            case "coal" -> item(Item.coal);
            case "wooden_shovel" -> item(Item.shovelWood);
            case "deepslate" -> block(Blocks.deepslate);
            default -> null;
        };
    }

    private static LootItem item(Item item) {
        return item == null ? null : new LootItem(item.itemID, 0);
    }

    private static LootItem block(Block block) {
        return block == null ? null : new LootItem(block.blockID, 0);
    }

    private record LootItem(int itemId, int subtype) {}

    private record Count(int min, int max) {}

    private record Rolls(int min, int max) {}

    private record LootDefinition(WeightedRandomChestContent[] contents, int minRolls, int maxRolls) {
        private static final LootDefinition EMPTY = new LootDefinition(new WeightedRandomChestContent[0], 0, 0);
    }
}
