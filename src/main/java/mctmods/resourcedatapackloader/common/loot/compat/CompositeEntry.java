package mctmods.resourcedatapackloader.common.loot.compat;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraftforge.common.ForgeHooks;

public abstract class CompositeEntry extends LootEntry {
    private static final Set<String> KINDS = ImmutableSet.of("alternatives", "sequence", "group");
    private static final String NAMESPACE = "minecraft:";
    protected final LootEntry[] children;

    protected CompositeEntry(LootEntry[] children, int weight, int quality, LootCondition[] conditions, String entryName) {
        super(weight, quality, conditions, entryName);
        this.children = children;
    }

    protected abstract boolean expandChildren(Random rand, LootContext context, List<LootEntry> into);

    @Override public void addLoot(@Nonnull Collection<ItemStack> stacks, @Nonnull Random rand, @Nonnull LootContext context) { roll(Collections.singletonList(this), stacks, rand, context); }

    @Override protected void serialize(@Nonnull JsonObject json, @Nonnull JsonSerializationContext context) { json.add("children", context.serialize(children)); }

    public static boolean any(List<LootEntry> entries) {
        for (LootEntry entry : entries) {
            if (entry instanceof CompositeEntry) { return true; }
        }
        return false;
    }

    public static void roll(List<LootEntry> entries, Collection<ItemStack> stacks, Random rand, LootContext context) {
        List<LootEntry> offered = new ArrayList<>();
        for (LootEntry entry : entries) { expandEntry(entry, rand, context, offered); }
        float luck = context.getLuck();
        List<LootEntry> pickable = new ArrayList<>();
        int total = 0;
        for (LootEntry entry : offered) {
            int weight = entry.getEffectiveWeight(luck);
            if (weight > 0) {
                pickable.add(entry);
                total += weight;
            }
        }
        if (total == 0) { return; }
        int pick = rand.nextInt(total);
        for (LootEntry entry : pickable) {
            pick -= entry.getEffectiveWeight(luck);
            if (pick < 0) {
                entry.addLoot(stacks, rand, context);
                return;
            }
        }
    }

    protected static boolean expandEntry(LootEntry entry, Random rand, LootContext context, List<LootEntry> into) {
        if (!LootConditionManager.testAllConditions(entry.conditions, rand, context)) { return false; }
        if (entry instanceof CompositeEntry) { return ((CompositeEntry) entry).expandChildren(rand, context, into); }
        into.add(entry);
        return true;
    }

    @Nullable public static CompositeEntry read(JsonElement element, JsonDeserializationContext context) {
        if (!element.isJsonObject()) { return null; }
        JsonObject json = element.getAsJsonObject();
        JsonElement typeElement = json.get("type");
        if (typeElement == null || !typeElement.isJsonPrimitive()) { return null; }
        String type = typeElement.getAsString();
        String kind = type.startsWith(NAMESPACE) ? type.substring(NAMESPACE.length()) : type;
        if (!KINDS.contains(kind)) { return null; }
        int weight = JsonUtils.getInt(json, "weight", 1);
        int quality = JsonUtils.getInt(json, "quality", 0);
        LootCondition[] conditions = json.has("conditions") ? JsonUtils.deserializeClass(json, "conditions", context, LootCondition[].class) : new LootCondition[0];
        LootEntry[] children = json.has("children") ? JsonUtils.deserializeClass(json, "children", context, LootEntry[].class) : new LootEntry[0];
        String name = json.has("entryName") ? ForgeHooks.readLootEntryName(json, kind) : "custom#" + json.hashCode();
        if ("alternatives".equals(kind)) { return new AlternativesEntry(children, weight, quality, conditions, name); }
        if ("sequence".equals(kind)) { return new SequenceEntry(children, weight, quality, conditions, name); }
        return new GroupEntry(children, weight, quality, conditions, name);
    }
}
