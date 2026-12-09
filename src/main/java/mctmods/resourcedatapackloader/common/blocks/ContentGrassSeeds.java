package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ContentGrassSeeds {
    private static final String KIND = "grass seeds file";
    private static final String ADD = "add";
    private static final String REMOVE = "remove";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", ADD, REMOVE));
    private static final List<String> ENTRY_KEYS = Collections.unmodifiableList(Arrays.asList("item", "weight"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Field SEEDS = ReflectionUtil.fieldOrNull(ForgeHooks.class, "seedList");
    private static final Field SEED = ReflectionUtil.fieldOrNull(ReflectionUtil.getClassOrDefault("net.minecraftforge.common.ForgeHooks$SeedEntry", Object.class), "seed");
    private static final List<Object> SNAPSHOT = new ArrayList<>();
    private static final List<Removal> REMOVALS = new ArrayList<>();
    private static final List<Addition> ADDITIONS = new ArrayList<>();
    private static boolean snapped;

    private ContentGrassSeeds() {}

    private static final class Removal {
        final ResourceLocation file;
        final String id;

        Removal(ResourceLocation file, String id) {
            this.file = file;
            this.id = id;
        }
    }

    private static final class Addition {
        final ItemStack stack;
        final int weight;

        Addition(ItemStack stack, int weight) {
            this.stack = stack;
            this.weight = weight;
        }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        REMOVALS.clear();
        ADDITIONS.clear();
        Json.eachObject(PackManager.GRASS_SEEDS, KIND, ContentGrassSeeds::read);
        apply();
    }

    @SubscribeEvent public static void onBreak(BlockEvent.BreakEvent event) { load(); }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String id : Json.strings(json, REMOVE)) { REMOVALS.add(new Removal(key, id.trim())); }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, ADD, new JsonArray()), "An add entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, ADD, ENTRY_KEYS);
            ItemStack stack = ContentStacks.parse(key, Json.getString(entry, "item", "").trim(), 1);
            if (!stack.isEmpty()) { ADDITIONS.add(new Addition(stack, Json.atLeast(entry, "weight", 10, 1))); }
        }
    }

    private static List<Object> seeds() {
        if (SEEDS == null) { return null; }
        try { return ReflectionUtil.cast(SEEDS.get(null)); }
        catch (IllegalAccessException denied) { return null; }
    }

    private static void apply() {
        List<Object> seeds = seeds();
        if (seeds == null) {
            if (!REMOVALS.isEmpty() || !ADDITIONS.isEmpty()) { ContentLog.LOGGER.error("Grass seeds files cannot be applied, since ForgeHooks.seedList is not readable"); }
            return;
        }
        if (!snapped) {
            SNAPSHOT.addAll(seeds);
            snapped = true;
        }
        seeds.clear();
        seeds.addAll(SNAPSHOT);
        for (Removal removal : REMOVALS) { remove(seeds, removal); }
        for (Addition addition : ADDITIONS) { MinecraftForge.addGrassSeed(addition.stack, addition.weight); }
        Summary.loaded("content.grassseeds", ADDITIONS.size(), "grass seed(s)");
    }

    private static void remove(List<Object> seeds, Removal removal) {
        boolean matched = seeds.removeIf(entry -> named(entry, removal.id));
        if (!matched) { ContentLog.LOGGER.error("Grass seeds file {} removes {}, which matched no seed entry", removal.file, removal.id); }
    }

    private static boolean named(Object entry, String id) {
        if (SEED == null) { return false; }
        try {
            ResourceLocation name = ((ItemStack) SEED.get(entry)).getItem().getRegistryName();
            return name != null && name.toString().equals(id);
        }
        catch (IllegalAccessException denied) { return false; }
    }
}
