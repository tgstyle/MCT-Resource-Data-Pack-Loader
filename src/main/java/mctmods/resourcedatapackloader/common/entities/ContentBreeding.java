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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

public final class ContentBreeding {
    private static final List<String> FILE_KEYS = List.of("breeding");
    private static final List<String> ENTRY_KEYS = List.of("entity", "items", "temptSpeed");
    private static final Map<ResourceLocation, Food> FOODS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentBreeding() {}

    private static void load() {
        if (!GENERATION.stale()) { return; }
        FOODS.clear();
        if (!Config.content.breeding()) { return; }
        Json.eachObject(PackManager.BREEDING, "breeding file", ContentBreeding::read);
        if (!FOODS.isEmpty()) { Summary.info("breeding", "Loaded " + FOODS.size() + " breeding food entry/entries"); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "breeding"), "A breeding entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "breeding", ENTRY_KEYS);
            String named = Json.getString(entry, "entity", "");
            ResourceLocation animal = ResourceLocation.tryParse(named);
            if (animal == null || !BuiltInRegistries.ENTITY_TYPE.containsKey(animal)) {
                ContentLog.LOGGER.error("A breeding entry in {} has no known entity '{}', skipping it", key, named);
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

    @Nullable private static Food foodOf(Animal animal) {
        load();
        return FOODS.isEmpty() ? null : FOODS.get(BuiltInRegistries.ENTITY_TYPE.getKey(animal.getType()));
    }

    public static boolean accepts(Animal animal, ItemStack stack) {
        Food food = foodOf(animal);
        if (food == null) { return false; }
        for (ItemStack wanted : food.stacks) {
            if (Stacks.matches(animal.level().registryAccess(), wanted, stack)) { return true; }
        }
        return false;
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof Animal animal)) { return; }
        Food food = foodOf(animal);
        if (food == null) { return; }
        Integer priority = temptPriority(animal);
        if (priority == null) { return; }
        Set<Item> items = new HashSet<>();
        for (ItemStack stack : food.stacks) { items.add(stack.getItem()); }
        animal.goalSelector.addGoal(priority, new TemptGoal(animal, food.speed, Ingredient.of(items.toArray(new ItemLike[0])), false));
    }

    @Nullable private static Integer temptPriority(Animal animal) {
        for (WrappedGoal task : animal.goalSelector.getAvailableGoals()) {
            if (task.getGoal() instanceof TemptGoal) { return task.getPriority(); }
        }
        return null;
    }

    private static final class Food {
        private final List<ItemStack> stacks = new ArrayList<>();
        private float speed = 1.0F;
    }
}
