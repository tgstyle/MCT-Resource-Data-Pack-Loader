package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.oredict.OreDictionary;

final class CraftIngredient {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("ingredient", "slot", "damaged", "anyDamage", "tag", "contains", "count", "consume", "nbtMatch"));

    private final ItemMatch match;
    private final int slot;
    private final boolean damaged;
    private final boolean anyDamage;
    @Nullable private final NBTTagCompound tag;
    private final String fluid;
    private final int count;
    private final int consume;
    private final boolean exact;

    private CraftIngredient(ItemMatch match, int slot, boolean damaged, boolean anyDamage, @Nullable NBTTagCompound tag, String fluid, int count, int consume, boolean exact) {
        this.match = match;
        this.slot = slot;
        this.damaged = damaged;
        this.anyDamage = anyDamage;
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
        String written = Json.getString(json, "tag", "").trim();
        NBTTagCompound tag = written.isEmpty() ? null : ContentStates.parseTag(written, null, key.toString(), "The ingredient tag '{}' in {} is not valid, so it is ignored: {}", written, key);
        String mode = Json.getString(json, "nbtMatch", "subset").trim();
        if (!mode.equalsIgnoreCase("subset") && !mode.equalsIgnoreCase("exact")) { ContentLog.LOGGER.error("An ingredient condition in {} has the nbtMatch '{}', which is not subset or exact, using subset", key, mode); }
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        return new CraftIngredient(match, slot, Json.getBoolean(json, "damaged", false), Json.getBoolean(json, "anyDamage", false), tag, Json.getString(json, "contains", "").trim(), Math.max(0, Json.getInt(json, "count", 0)), Math.max(1, Json.getInt(json, "consume", 1)), mode.equalsIgnoreCase("exact"));
    }

    private boolean selects(int at, ItemStack stack) {
        if (slot >= 0 && slot != at) { return false; }
        if (stack.isEmpty()) { return false; }
        if (match.matches(stack)) { return true; }
        if (!anyDamage) { return false; }
        for (ItemStack member : match.stacks()) {
            if (OreDictionary.itemMatches(member, stack, false) || member.getItem() == stack.getItem()) { return true; }
        }
        return false;
    }

    private boolean holds(ItemStack stack) {
        if (damaged && !stack.isItemDamaged()) { return false; }
        if (stack.getCount() < Math.max(count, consume)) { return false; }
        if (!fluid.isEmpty()) {
            FluidStack contained = FluidUtil.getFluidContained(stack);
            if (contained == null || contained.amount <= 0 || !fluid.equals(contained.getFluid().getName())) { return false; }
        }
        if (tag == null) { return true; }
        NBTTagCompound held = stack.getTagCompound();
        if (held == null) { return false; }
        return exact ? tag.equals(held) : NBTUtil.areNBTEquals(tag, held, true);
    }

    static boolean allHold(List<CraftIngredient> ingredients, IInventory grid) {
        for (CraftIngredient ingredient : ingredients) {
            if (!ingredient.holdsIn(grid)) { return false; }
        }
        return true;
    }

    private boolean holdsIn(IInventory grid) {
        boolean found = false;
        for (int at = 0; at < grid.getSizeInventory(); at++) {
            ItemStack stack = grid.getStackInSlot(at);
            if (!selects(at, stack)) { continue; }
            if (!holds(stack)) { return false; }
            found = true;
        }
        return found;
    }

    static void consumeExtra(List<CraftIngredient> ingredients, IInventory grid) {
        for (CraftIngredient ingredient : ingredients) {
            if (ingredient.consume <= 1) { continue; }
            for (int at = 0; at < grid.getSizeInventory(); at++) {
                ItemStack stack = grid.getStackInSlot(at);
                if (ingredient.selects(at, stack) && stack.getCount() >= ingredient.consume) { stack.shrink(ingredient.consume - 1); }
            }
        }
    }
}
