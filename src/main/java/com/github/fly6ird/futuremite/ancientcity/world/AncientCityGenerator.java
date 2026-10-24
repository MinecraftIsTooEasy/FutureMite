package com.github.fly6ird.futuremite.ancientcity.world;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Assembles the original Ancient City template pools into persistent structure pieces. */
public final class AncientCityGenerator {

    private static final String START_POOL = "minecraft:ancient_city/city_center";
    private static final int MAX_DEPTH = 7;
    private static final int MAX_DISTANCE_FROM_CENTER = 116;
    private static final int MAX_PIECES = 256;
    private static final Map<String, Pool> POOL_CACHE = new HashMap<>();

    public static List<PieceDefinition> assemble(Random random, int x, int y, int z) {
        PoolEntry start = loadPool(START_POOL).pick(random);
        if (start == null || start.templates.isEmpty()) return Collections.emptyList();
        TemplateRef startRef = start.templates.get(0);
        AncientCityTemplate template = AncientCityTemplate.load(startRef.location());
        AncientCityTemplate.JigsawConnector anchor = findConnector(template, "minecraft:city_anchor");
        if (anchor == null) return Collections.emptyList();

        int rotation = random.nextInt(4);
        AncientCityTemplate.Position anchorPosition = anchor.position(template, rotation);
        int originX = x - anchorPosition.x();
        int originY = y - anchorPosition.y();
        int originZ = z - anchorPosition.z();

        PlacedCity city = new PlacedCity(x, z);
        PlacedPiece root = new PlacedPiece(startRef.location(), template, originX, originY, originZ,
                rotation, startRef.processor());
        city.add(root);
        expand(random, city, root, 0);
        return city.definitions();
    }

    private static void expand(Random random, PlacedCity city, PlacedPiece parent, int depth) {
        if (depth >= MAX_DEPTH || city.pieces.size() >= MAX_PIECES) return;
        for (AncientCityTemplate.JigsawConnector source : parent.template.getJigsaws()) {
            if (source.pool().isEmpty() || "minecraft:empty".equals(source.pool())
                    || source.target().isEmpty() || "minecraft:empty".equals(source.target())) {
                continue;
            }
            Pool pool = loadPool(source.pool());
            List<PoolEntry> candidates = pool.shuffled(random);
            boolean placed = false;
            for (PoolEntry candidate : candidates) {
                if (!candidate.feature.isEmpty()) {
                    AncientCityTemplate.Position sourceLocal = source.position(parent.template, parent.rotation);
                    Direction direction = directionOf(source.transformedOrientation(parent.rotation));
                    if (direction == null) continue;
                    int featureX = parent.originX + sourceLocal.x() + direction.x;
                    int featureY = parent.originY + sourceLocal.y() + direction.y;
                    int featureZ = parent.originZ + sourceLocal.z() + direction.z;
                    if (isSupportedFeature(candidate.feature)) {
                        city.addFeature(candidate.feature, featureX, featureY, featureZ);
                        placed = true;
                        break;
                    }
                    continue;
                }
                if (candidate.templates.isEmpty()) break;
                List<Integer> rotations = shuffledRotations(random);
                for (int childRotation : rotations) {
                    AncientCityTemplate childTemplate = AncientCityTemplate.load(candidate.templates.get(0).location());
                    for (AncientCityTemplate.JigsawConnector child : childTemplate.getJigsaws()) {
                        if (!source.target().equals(child.name())) continue;
                        if (!oppositeFacing(source.transformedOrientation(parent.rotation),
                                child.transformedOrientation(childRotation))) continue;

                        AncientCityTemplate.Position sourceLocal = source.position(parent.template, parent.rotation);
                        AncientCityTemplate.Position sourceWorld = new AncientCityTemplate.Position(
                                parent.originX + sourceLocal.x(), parent.originY + sourceLocal.y(),
                                parent.originZ + sourceLocal.z());
                        AncientCityTemplate.Position childLocal = child.position(childTemplate, childRotation);
                        Direction direction = directionOf(source.transformedOrientation(parent.rotation));
                        if (direction == null) continue;
                        int childX = sourceWorld.x() + direction.x - childLocal.x();
                        int childY = sourceWorld.y() + direction.y - childLocal.y();
                        int childZ = sourceWorld.z() + direction.z - childLocal.z();

                        List<PlacedPiece> group = new ArrayList<>(candidate.templates.size());
                        for (TemplateRef memberRef : candidate.templates) {
                            AncientCityTemplate member = AncientCityTemplate.load(memberRef.location());
                            group.add(new PlacedPiece(memberRef.location(), member, childX, childY, childZ,
                                    childRotation, memberRef.processor()));
                        }
                        Bounds bounds = Bounds.encapsulate(group);
                        if (!city.isWithinDistance(bounds) || city.intersects(bounds)) continue;

                        for (PlacedPiece piece : group) {
                            city.add(piece);
                        }
                        // ListPoolElement expands children from its first element.
                        expand(random, city, group.get(0), depth + 1);
                        placed = true;
                        break;
                    }
                    if (placed) break;
                }
                if (placed) break;
            }
        }
    }

    private static AncientCityTemplate.JigsawConnector findConnector(AncientCityTemplate template, String name) {
        for (AncientCityTemplate.JigsawConnector connector : template.getJigsaws()) {
            if (name.equals(connector.name())) return connector;
        }
        return null;
    }

    private static boolean isSupportedFeature(String feature) {
        return "minecraft:sculk_patch_ancient_city".equals(feature);
    }

    private static boolean oppositeFacing(String source, String child) {
        Direction first = directionOf(source);
        Direction second = directionOf(child);
        return first != null && second != null
                && first.x == -second.x && first.y == -second.y && first.z == -second.z;
    }

    private static Direction directionOf(String orientation) {
        int separator = orientation.indexOf('_');
        String front = separator < 0 ? orientation : orientation.substring(0, separator);
        return switch (front) {
            case "north" -> new Direction(0, 0, -1);
            case "east" -> new Direction(1, 0, 0);
            case "south" -> new Direction(0, 0, 1);
            case "west" -> new Direction(-1, 0, 0);
            case "up" -> new Direction(0, 1, 0);
            case "down" -> new Direction(0, -1, 0);
            default -> null;
        };
    }

    private static List<Integer> shuffledRotations(Random random) {
        List<Integer> result = new ArrayList<>(List.of(0, 1, 2, 3));
        Collections.shuffle(result, random);
        return result;
    }

    private static Pool loadPool(String poolId) {
        synchronized (POOL_CACHE) {
            Pool cached = POOL_CACHE.get(poolId);
            if (cached != null) return cached;
            Pool loaded = readPool(poolId);
            POOL_CACHE.put(poolId, loaded);
            return loaded;
        }
    }

    private static Pool readPool(String poolId) {
        String path = poolId.startsWith("minecraft:") ? poolId.substring("minecraft:".length()) : poolId;
        String resourcePath = "/data/minecraft/worldgen/template_pool/" + path + ".json";
        try (InputStream stream = AncientCityGenerator.class.getResourceAsStream(resourcePath)) {
            if (stream == null) return Pool.EMPTY;
            JsonObject root = new JsonParser().parse(new InputStreamReader(stream, StandardCharsets.UTF_8))
                    .getAsJsonObject();
            List<PoolEntry> entries = new ArrayList<>();
            JsonArray elements = root.has("elements") ? root.getAsJsonArray("elements") : new JsonArray();
            for (JsonElement element : elements) {
                if (!element.isJsonObject()) continue;
                JsonObject object = element.getAsJsonObject();
                int weight = object.has("weight") ? Math.max(1, object.get("weight").getAsInt()) : 1;
                if (object.has("element") && object.get("element").isJsonObject()) {
                    readElement(object.getAsJsonObject("element"), weight, entries);
                }
            }
            return new Pool(Collections.unmodifiableList(entries));
        } catch (IOException | RuntimeException exception) {
            System.err.println("[AncientCity] Could not read template pool " + poolId + ": " + exception);
            return Pool.EMPTY;
        }
    }

    private static void readElement(JsonObject element, int weight, List<PoolEntry> entries) {
        String type = element.has("element_type") ? element.get("element_type").getAsString() : "";
        String processor = readProcessor(element);
        if (type.endsWith("single_pool_element")) {
            if (element.has("location")) {
                entries.add(new PoolEntry(List.of(new TemplateRef(
                        toTemplatePath(element.get("location").getAsString()), processor)), "", weight));
            }
            return;
        }
        if (type.endsWith("empty_pool_element")) {
            entries.add(new PoolEntry(Collections.emptyList(), "", weight));
            return;
        }
        if (type.endsWith("feature_pool_element")) {
            if (element.has("feature") && element.get("feature").isJsonPrimitive()) {
                entries.add(new PoolEntry(Collections.emptyList(), element.get("feature").getAsString(), weight));
            }
            return;
        }
        if (type.endsWith("list_pool_element") && element.has("elements")) {
            List<TemplateRef> locations = new ArrayList<>();
            collectLocations(element.getAsJsonArray("elements"), processor, locations);
            if (!locations.isEmpty()) entries.add(new PoolEntry(Collections.unmodifiableList(locations), "", weight));
        }
    }

    private static String readProcessor(JsonObject element) {
        if (!element.has("processors")) return "";
        JsonElement processors = element.get("processors");
        if (processors.isJsonPrimitive()) return processors.getAsString();
        return "";
    }

    private static void collectLocations(JsonArray elements, String inheritedProcessor,
                                         List<TemplateRef> locations) {
        for (JsonElement child : elements) {
            if (!child.isJsonObject()) continue;
            JsonObject object = child.getAsJsonObject();
            String type = object.has("element_type") ? object.get("element_type").getAsString() : "";
            String processor = readProcessor(object);
            if (processor.isEmpty()) processor = inheritedProcessor;
            if (type.endsWith("single_pool_element") && object.has("location")) {
                locations.add(new TemplateRef(toTemplatePath(object.get("location").getAsString()), processor));
            } else if (type.endsWith("list_pool_element") && object.has("elements")) {
                collectLocations(object.getAsJsonArray("elements"), processor, locations);
            }
        }
    }

    private static String toTemplatePath(String location) {
        String path = location.startsWith("minecraft:") ? location.substring("minecraft:".length()) : location;
        return "/data/minecraft/structure/" + path + ".nbt";
    }

    private record Direction(int x, int y, int z) {}

    private record TemplateRef(String location, String processor) {}

    private record PoolEntry(List<TemplateRef> templates, String feature, int weight) {}

    public record PieceDefinition(String template, String processor, String feature,
                                  int x, int y, int z, int rotation) {

        public boolean isFeature() {
            return !feature.isEmpty();
        }
    }

    private static final class Pool {
        private static final Pool EMPTY = new Pool(Collections.emptyList());
        private final List<PoolEntry> entries;

        private Pool(List<PoolEntry> entries) {
            this.entries = entries;
        }

        private PoolEntry pick(Random random) {
            int total = 0;
            for (PoolEntry entry : entries) total += entry.weight;
            if (total <= 0) return null;
            int selected = random.nextInt(total);
            for (PoolEntry entry : entries) {
                selected -= entry.weight;
                if (selected < 0) return entry;
            }
            return null;
        }

        private List<PoolEntry> shuffled(Random random) {
            List<PoolEntry> result = new ArrayList<>();
            for (PoolEntry entry : entries) {
                for (int i = 0; i < entry.weight; ++i) result.add(entry);
            }
            Collections.shuffle(result, random);
            return result;
        }
    }

    private static final class PlacedCity {
        private final int centerX;
        private final int centerZ;
        private final List<PlacedPiece> pieces = new ArrayList<>();
        private final List<PieceDefinition> definitions = new ArrayList<>();

        private PlacedCity(int centerX, int centerZ) {
            this.centerX = centerX;
            this.centerZ = centerZ;
        }

        private void add(PlacedPiece piece) {
            pieces.add(piece);
            definitions.add(new PieceDefinition(piece.location, piece.processor, "",
                    piece.originX, piece.originY, piece.originZ, piece.rotation));
        }

        private void addFeature(String feature, int x, int y, int z) {
            definitions.add(new PieceDefinition("", "", feature, x, y, z, 0));
        }

        private List<PieceDefinition> definitions() {
            return Collections.unmodifiableList(new ArrayList<>(definitions));
        }

        private boolean intersects(Bounds candidate) {
            for (PlacedPiece piece : pieces) {
                if (candidate.intersects(piece.bounds())) return true;
            }
            return false;
        }

        private boolean isWithinDistance(Bounds bounds) {
            int maxX = Math.max(Math.abs(bounds.minX - centerX), Math.abs(bounds.maxX - 1 - centerX));
            int maxZ = Math.max(Math.abs(bounds.minZ - centerZ), Math.abs(bounds.maxZ - 1 - centerZ));
            return Math.max(maxX, maxZ) <= MAX_DISTANCE_FROM_CENTER;
        }
    }

    private static final class PlacedPiece {
        private final String location;
        private final AncientCityTemplate template;
        private final int originX;
        private final int originY;
        private final int originZ;
        private final int rotation;
        private final String processor;

        private PlacedPiece(String location, AncientCityTemplate template, int originX, int originY,
                            int originZ, int rotation, String processor) {
            this.location = location;
            this.template = template;
            this.originX = originX;
            this.originY = originY;
            this.originZ = originZ;
            this.rotation = rotation;
            this.processor = processor;
        }

        private Bounds bounds() {
            int width = (rotation & 1) == 0 ? template.getSizeX() : template.getSizeZ();
            int depth = (rotation & 1) == 0 ? template.getSizeZ() : template.getSizeX();
            return new Bounds(originX, originY, originZ, originX + width, originY + template.getSizeY(), originZ + depth);
        }
    }

    private record Bounds(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        private static Bounds encapsulate(List<PlacedPiece> pieces) {
            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;
            int minZ = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int maxY = Integer.MIN_VALUE;
            int maxZ = Integer.MIN_VALUE;
            for (PlacedPiece piece : pieces) {
                Bounds bounds = piece.bounds();
                minX = Math.min(minX, bounds.minX);
                minY = Math.min(minY, bounds.minY);
                minZ = Math.min(minZ, bounds.minZ);
                maxX = Math.max(maxX, bounds.maxX);
                maxY = Math.max(maxY, bounds.maxY);
                maxZ = Math.max(maxZ, bounds.maxZ);
            }
            return new Bounds(minX, minY, minZ, maxX, maxY, maxZ);
        }

        private boolean intersects(Bounds other) {
            return minX < other.maxX && maxX > other.minX
                    && minY < other.maxY && maxY > other.minY
                    && minZ < other.maxZ && maxZ > other.minZ;
        }
    }
}
