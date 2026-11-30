package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ContentBreeding {
    private static final List<String> FILE_KEYS = Collections.singletonList("breeding");
    private static final List<String> ENTRY_KEYS = Collections.unmodifiableList(Arrays.asList("entity", "items", "temptSpeed"));
    private static final Map<ResourceLocation, Food> FOODS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentBreeding() {}

    public static boolean load() {
        if (!GENERATION.stale()) { return !FOODS.isEmpty(); }
        FOODS.clear();
        if (!Config.content.breeding) { return false; }
        Json.eachObject(PackManager.BREEDING, "breeding file", ContentBreeding::read);
        Summary.loaded("breeding", FOODS.size(), "breeding food entry/entries");
        return !FOODS.isEmpty();
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "breeding"), "A breeding entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "breeding", ENTRY_KEYS);
            ResourceLocation animal = new ResourceLocation(Json.getString(entry, "entity", ""));
            if (!EntityList.isRegistered(animal)) {
                ContentLog.LOGGER.error("A breeding entry in {} has no known entity '{}', skipping it", key, animal);
                continue;
            }
            List<ItemStack> stacks = new ArrayList<>();
            for (String name : Json.texts(Json.getJsonArray(entry, "items"), "items")) {
                ItemStack stack = ContentStacks.parse(key, name, 1);
                if (!stack.isEmpty()) { stacks.add(stack); }
            }
            if (stacks.isEmpty()) {
                ContentLog.LOGGER.error("A breeding entry in {} for '{}' has no usable items, skipping it", key, animal);
                continue;
            }
            Food food = FOODS.computeIfAbsent(animal, id -> new Food());
            food.stacks.addAll(stacks);
            food.speed = Json.getFloat(entry, "temptSpeed", 1.0F);
        }
    }

    public static boolean accepts(EntityAnimal animal, ItemStack stack) {
        Food food = FOODS.get(EntityList.getKey(animal));
        if (food == null) { return false; }
        for (ItemStack wanted : food.stacks) {
            if (Stacks.matches(wanted, stack)) { return true; }
        }
        return false;
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote || !(event.getEntity() instanceof EntityAnimal)) { return; }
        EntityAnimal animal = (EntityAnimal) event.getEntity();
        Food food = FOODS.get(EntityList.getKey(animal));
        if (food == null) { return; }
        Integer priority = temptPriority(animal);
        if (priority == null) { return; }
        Set<Item> items = new HashSet<>();
        for (ItemStack stack : food.stacks) { items.add(stack.getItem()); }
        animal.tasks.addTask(priority, new EntityAITempt(animal, food.speed, false, items));
    }

    private static Integer temptPriority(EntityAnimal animal) {
        for (EntityAITasks.EntityAITaskEntry task : animal.tasks.taskEntries) {
            if (task.action instanceof EntityAITempt) { return task.priority; }
        }
        return null;
    }

    private static final class Food {
        private final List<ItemStack> stacks = new ArrayList<>();
        private float speed = 1.0F;
    }
}
