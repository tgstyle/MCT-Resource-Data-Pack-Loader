package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;

final class CraftIngredient {
    private static final List<String> KEYS = List.of("ingredient", "slot", "damaged", "anyDamage", "tag", "contains", "count", "consume", "nbtMatch");
    private final ItemMatch match;
    private final int slot;
    private final boolean damaged;
    @Nullable private final CompoundTag tag;
    private final String fluid;
    private final int count;
    private final int consume;
    private final boolean exact;

    private CraftIngredient(ItemMatch match, int slot, boolean damaged, @Nullable CompoundTag tag, String fluid, int count, int consume, boolean exact) {
        this.match = match;
        this.slot = slot;
        this.damaged = damaged;
        this.tag = tag;
        this.fluid = fluid;
        this.count = count;
        this.consume = consume;
        this.exact = exact;
    }

    static List<CraftIngredient> parse(Identifier key, @Nullable JsonElement element) {
        List<CraftIngredient> parsed = new ArrayList<>();
        if (element == null || !element.isJsonArray()) { return parsed; }
        for (JsonElement each : element.getAsJsonArray()) {
            CraftIngredient ingredient = each.isJsonObject() ? one(key, each.getAsJsonObject()) : null;
            if (ingredient == null) { ContentLog.LOGGER.error("An ingredient condition in {} needs an object with an ingredient, skipping it", key); }
            else { parsed.add(ingredient); }
        }
        return parsed;
    }

    @Nullable private static CraftIngredient one(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "ingredient condition", KEYS);
        ItemMatch match = ItemMatch.parse(key, Json.getString(json, "ingredient", ""));
        if (match == null) { return null; }
        CompoundTag tag = CraftRule.tag(key, "The ingredient tag '{}' in {} is not valid, so it is ignored: {}", Json.getString(json, "tag", "").trim());
        String mode = Json.getString(json, "nbtMatch", "subset").trim();
        if (!mode.equalsIgnoreCase("subset") && !mode.equalsIgnoreCase("exact")) { ContentLog.LOGGER.error("An ingredient condition in {} has the nbtMatch '{}', which is not subset or exact, using subset", key, mode); }
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        String contains = Json.getString(json, "contains", "").trim();
        String fluid = contains.isEmpty() ? "" : String.valueOf(Identifier.tryParse(contains));
        return new CraftIngredient(match, slot, Json.getBoolean(json, "damaged", false), tag, fluid, Math.max(0, Json.getInt(json, "count", 0)), Math.max(1, Json.getInt(json, "consume", 1)), mode.equalsIgnoreCase("exact"));
    }

    private boolean selects(CraftingInput input, int at) {
        ItemStack stack = input.getItem(at);
        if (stack.isEmpty()) { return false; }
        if (slot >= 0 && slot != RecipeRemainders.gridSlot(input, at)) { return false; }
        return match.matches(stack);
    }

    private boolean holds(ItemStack stack) {
        if (damaged && !stack.isDamaged()) { return false; }
        if (stack.getCount() < Math.max(count, consume)) { return false; }
        if (!fluid.isEmpty() && !contains(stack)) { return false; }
        if (tag == null) { return true; }
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) { return false; }
        CompoundTag held = data.copyTag();
        return exact ? tag.equals(held) : NbtUtils.compareNbt(tag, held, true);
    }

    private boolean contains(ItemStack stack) {
        FluidStack contained = FluidUtil.getFirstStackContained(stack);
        return !contained.isEmpty() && fluid.equals(String.valueOf(BuiltInRegistries.FLUID.getKey(contained.getFluid())));
    }

    static boolean allHold(List<CraftIngredient> ingredients, CraftingInput input) {
        for (CraftIngredient ingredient : ingredients) {
            if (!ingredient.holdsIn(input)) { return false; }
        }
        return true;
    }

    private boolean holdsIn(CraftingInput input) {
        boolean found = false;
        for (int at = 0; at < input.size(); at++) {
            if (!selects(input, at)) { continue; }
            if (!holds(input.getItem(at))) { return false; }
            found = true;
        }
        return found;
    }

    static void consumeExtra(List<CraftIngredient> ingredients, CraftingInput input) {
        for (CraftIngredient ingredient : ingredients) {
            if (ingredient.consume <= 1) { continue; }
            for (int at = 0; at < input.size(); at++) {
                ItemStack stack = input.getItem(at);
                if (ingredient.selects(input, at) && stack.getCount() >= ingredient.consume) { stack.shrink(ingredient.consume - 1); }
            }
        }
    }
}
