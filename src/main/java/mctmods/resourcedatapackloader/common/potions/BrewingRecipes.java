package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.crafting.Ingredient;

public final class BrewingRecipes {
    private static final List<String> FILE_KEYS = List.of("brewing");
    private static final List<String> KEYS = List.of("from", "to", "ingredient", "input", "output", "requires", "remove");
    private static final List<BrewingDef> DEFS = new ArrayList<>();
    private static boolean read;

    private BrewingRecipes() {}

    public record Reagent(@Nullable TagKey<Item> tag, ItemStack stack) {
        public Ingredient ingredient() { return tag != null ? Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(tag)) : Ingredient.of(stack.getItem()); }

        public boolean rejects(Ingredient ingredient) {
            if (tag == null) { return !ingredient.test(stack); }
            HolderSet.Named<Item> members = BuiltInRegistries.ITEM.get(tag).orElse(null);
            if (members == null) { return true; }
            for (Holder<Item> member : members) {
                if (ingredient.test(new ItemStack(member.value()))) { return false; }
            }
            return true;
        }
    }

    public static List<BrewingDef> active() {
        if (Config.contentOff() || !Config.content.brewing()) { return List.of(); }
        load();
        List<BrewingDef> out = new ArrayList<>();
        for (BrewingDef def : DEFS) {
            if (ContentRegistry.available(def.requires(), def.key())) { out.add(def); }
        }
        return out;
    }

    public static void reload() {
        DEFS.clear();
        read = false;
        LineCompat.rebuildBrewing();
    }

    public static void dropDisabled() {
        if (!DEFS.isEmpty()) { LineCompat.rebuildBrewing(); }
    }

    public static boolean anyDisabled(List<ItemStack> stacks) {
        for (ItemStack stack : stacks) {
            if (!stack.isEmpty() && ContentDisabled.disabled(stack)) { return true; }
        }
        return false;
    }

    private static void load() {
        if (read) { return; }
        read = true;
        Json.eachFile(PackManager.BREWING, "brewing file", (key, contents) -> {
            if (!ContentRegistry.reserved(key)) { readFile(key, contents); }
        });
        if (!DEFS.isEmpty()) { Summary.info("brewing", "Loaded " + DEFS.size() + " brewing recipe(s) from packs"); }
    }

    private static void readFile(Identifier key, String contents) {
        JsonObject json = Json.object(key, contents, "brewing file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "brewing"), "A brewing recipe in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "brewing", KEYS);
            BrewingDef def = new BrewingDef(key,
                    Json.getString(entry, "from", ""),
                    Json.getString(entry, "to", ""),
                    Json.getString(entry, "ingredient", ""),
                    Json.getString(entry, "input", ""),
                    Json.getString(entry, "output", ""),
                    Json.strings(entry, "requires"),
                    Json.getBoolean(entry, "remove", false));
            if (def.ingredient().isEmpty()) {
                ContentLog.LOGGER.error("A brewing recipe in {} has no ingredient, skipping it", key);
                continue;
            }
            if (!def.isMix() && (def.input().isEmpty() || def.output().isEmpty())) {
                ContentLog.LOGGER.error("A brewing recipe in {} needs either from and to, or input and output, skipping it", key);
                continue;
            }
            DEFS.add(def);
        }
    }

    @Nullable public static Reagent reagent(BrewingDef def) {
        String held = def.ingredient().trim();
        if (held.startsWith("#")) {
            Identifier tag = ContentParser.location(held.substring(1).trim());
            if (tag != null) { return new Reagent(TagKey.create(Registries.ITEM, tag), ItemStack.EMPTY); }
            ContentLog.LOGGER.error("A brewing recipe in {} names an unusable item tag '{}', skipping it", def.key(), held);
            return null;
        }
        ItemStack stack = ContentStacks.parse(def.key(), held, 1);
        return stack.isEmpty() ? null : new Reagent(null, stack);
    }

    @Nullable public static Holder<Potion> type(Identifier key, String name) {
        Holder<Potion> potion = Registered.holder(BuiltInRegistries.POTION, Identifier.tryParse(name));
        if (potion == null) { ContentLog.LOGGER.error("Brewing recipe in {} names potion type '{}', which is not registered, skipping it", key, name); }
        return potion;
    }
}
