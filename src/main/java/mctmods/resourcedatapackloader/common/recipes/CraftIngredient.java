package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.registries.ForgeRegistries;

final class CraftIngredient {
    private static final List<String> KEYS = List.of("ingredient", "slot", "damaged", "anyDamage", "tag", "contains", "count", "consume", "nbtMatch");
    private static final String DAMAGE_TAG = "Damage";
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

    static List<CraftIngredient> parse(ResourceLocation key, @Nullable JsonElement element) {
        List<CraftIngredient> parsed = new ArrayList<>();
        if (element == null || !element.isJsonArray()) { return parsed; }
        for (JsonElement each : element.getAsJsonArray()) {
            CraftIngredient ingredient = each.isJsonObject() ? one(key, each.getAsJsonObject()) : null;
            if (ingredient == null) { ContentLog.LOGGER.error("An ingredient condition in {} needs an object with an ingredient, skipping it", key); }
            else { parsed.add(ingredient); }
        }
        return parsed;
    }

    @Nullable private static CraftIngredient one(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "ingredient condition", KEYS);
        ItemMatch match = ItemMatch.parse(key, Json.getString(json, "ingredient", ""));
        if (match == null) { return null; }
        CompoundTag tag = CraftRule.tag(key, "The ingredient tag '{}' in {} is not valid, so it is ignored: {}", Json.getString(json, "tag", "").trim());
        String mode = Json.getString(json, "nbtMatch", "subset").trim();
        if (!mode.equalsIgnoreCase("subset") && !mode.equalsIgnoreCase("exact")) { ContentLog.LOGGER.error("An ingredient condition in {} has the nbtMatch '{}', which is not subset or exact, using subset", key, mode); }
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        String contains = Json.getString(json, "contains", "").trim();
        String fluid = contains.isEmpty() ? "" : String.valueOf(ResourceLocation.tryParse(contains));
        return new CraftIngredient(match, slot, Json.getBoolean(json, "damaged", false), tag, fluid, Math.max(0, Json.getInt(json, "count", 0)), Math.max(1, Json.getInt(json, "consume", 1)), mode.equalsIgnoreCase("exact"));
    }

    private boolean selects(int at, ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (slot >= 0 && slot != at) { return false; }
        return match.matches(stack);
    }

    private boolean holds(ItemStack stack) {
        if (damaged && !stack.isDamaged()) { return false; }
        if (stack.getCount() < Math.max(count, consume)) { return false; }
        if (!fluid.isEmpty() && !FluidUtil.getFluidContained(stack).map(contained -> contained.getAmount() > 0 && fluid.equals(String.valueOf(ForgeRegistries.FLUIDS.getKey(contained.getFluid())))).orElse(false)) { return false; }
        if (tag == null) { return true; }
        CompoundTag held = stack.getTag();
        if (held == null) { return false; }
        return exact ? tag.equals(comparable(held)) : NbtUtils.compareNbt(tag, held, true);
    }

    private CompoundTag comparable(CompoundTag held) {
        if (tag != null && tag.contains(DAMAGE_TAG)) { return held; }
        CompoundTag copy = held.copy();
        copy.remove(DAMAGE_TAG);
        return copy;
    }

    static boolean allHold(List<CraftIngredient> ingredients, CraftingContainer grid) {
        for (CraftIngredient ingredient : ingredients) {
            if (!ingredient.holdsIn(grid)) { return false; }
        }
        return true;
    }

    private boolean holdsIn(CraftingContainer grid) {
        boolean found = false;
        for (int at = 0; at < grid.getContainerSize(); at++) {
            ItemStack stack = grid.getItem(at);
            if (!selects(at, stack)) { continue; }
            if (!holds(stack)) { return false; }
            found = true;
        }
        return found;
    }

    static void consumeExtra(List<CraftIngredient> ingredients, CraftingContainer grid) {
        for (CraftIngredient ingredient : ingredients) {
            if (ingredient.consume <= 1) { continue; }
            for (int at = 0; at < grid.getContainerSize(); at++) {
                ItemStack stack = grid.getItem(at);
                if (ingredient.selects(at, stack) && stack.getCount() >= ingredient.consume) { stack.shrink(ingredient.consume - 1); }
            }
        }
    }
}
