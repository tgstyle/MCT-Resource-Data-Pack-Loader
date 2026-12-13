package mctmods.resourcedatapackloader.core.integration.botania;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class BotaniaLexiconPages implements AdapterTarget {
    private static final String ENTRY = "vazkii.botania.api.lexicon.LexiconEntry";
    private static final String PAGE = "vazkii.botania.api.lexicon.LexiconPage";
    private static final String PAGES = "vazkii.botania.common.lexicon.page.";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("entry", "index", "type", "name", "resource", "recipe", "output", "brew", "bottom"));
    private static final Map<String, String[]> RECIPE_PAGES = new HashMap<>();
    private final AdapterIssued issued = new AdapterIssued();

    static {
        RECIPE_PAGES.put("infusion", new String[] {"manaInfusionRecipes", "PageManaInfusionRecipe"});
        RECIPE_PAGES.put("rune", new String[] {"runeAltarRecipes", "PageRuneRecipe"});
        RECIPE_PAGES.put("petal", new String[] {"petalRecipes", "PagePetalRecipe"});
        RECIPE_PAGES.put("elven", new String[] {"elvenTradeRecipes", "PageElvenRecipe"});
    }

    private static List<Object> pagesOf(Object entry) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(ENTRY), "pages").get(entry)); }

    @Nullable private static Object page(String type, String name, JsonObject json, String where) throws ReflectiveOperationException {
        if ("text".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PAGES + "PageText"), name); }
        if ("lore".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PAGES + "PageLoreText"), name); }
        if ("image".equals(type)) {
            String resource = Json.text(json.get("resource"));
            return resource == null ? AdapterJson.fail(where, "an image page needs a resource") : AdapterReflect.create(AdapterReflect.type(PAGES + "PageImage"), name, resource);
        }
        if ("crafting".equals(type)) {
            String recipe = Json.text(json.get("recipe"));
            return recipe == null ? AdapterJson.fail(where, "a crafting page needs a recipe id") : AdapterReflect.create(AdapterReflect.type(PAGES + "PageCraftingRecipe"), name, new ResourceLocation(recipe));
        }
        if ("brew".equals(type)) { return brewPage(name, json, where); }
        String[] source = RECIPE_PAGES.get(type);
        if (source == null) { return AdapterJson.fail(where, "type " + type + " must be one of text, lore, image, crafting, infusion, rune, petal, elven, brew"); }
        ItemStack output = AdapterJson.item(json, "output", where);
        if (output == null) { return null; }
        Object recipe = recipeFor(source[0], output);
        if (recipe == null) { return AdapterJson.fail(where, "no " + type + " recipe makes " + output.getDisplayName()); }
        return AdapterReflect.create(AdapterReflect.type(PAGES + source[1]), name, recipe);
    }

    @Nullable private static Object brewPage(String name, JsonObject json, String where) throws ReflectiveOperationException {
        String brew = Json.text(json.get("brew"));
        String bottom = Json.text(json.get("bottom"));
        if (brew == null || bottom == null) { return AdapterJson.fail(where, "a brew page needs brew and bottom text"); }
        for (Object recipe : BotaniaNativeAdapter.list("brewRecipes")) {
            if (brew.equals(AdapterReflect.call(AdapterReflect.call(recipe, "getBrew"), "getKey"))) { return AdapterReflect.create(AdapterReflect.type(PAGES + "PageBrew"), recipe, name, bottom); }
        }
        return AdapterJson.fail(where, "no brew recipe has the brew " + brew);
    }

    @Nullable private static Object recipeFor(String list, ItemStack output) throws ReflectiveOperationException {
        boolean elven = "elvenTradeRecipes".equals(list);
        for (Object recipe : BotaniaNativeAdapter.list(list)) {
            List<ItemStack> made = elven ? ReflectionUtil.cast(AdapterReflect.call(recipe, "getOutputs")) : Collections.singletonList((ItemStack) AdapterReflect.call(recipe, "getOutput"));
            for (ItemStack stack : Objects.requireNonNull(made)) {
                if (ItemStack.areItemsEqual(stack, output)) { return recipe; }
            }
        }
        return null;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object entry : BotaniaLexiconEntries.all()) {
            for (Object page : pagesOf(entry)) { fresh.add(new AdapterEntry(page, entry)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object page = ((AdapterEntry) entry).key;
        List<Object> inputs = new ArrayList<>();
        inputs.add(AdapterReflect.call(page, "getUnlocalizedName"));
        inputs.addAll(displayed(page));
        return inputs;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>(displayed(((AdapterEntry) entry).key)); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry ref = (AdapterEntry) entry;
        List<Object> pages = pagesOf(ref.values[0]);
        int index = pages.indexOf(ref.key);
        if (index < 0) { return -1; }
        pages.remove(index);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry ref = (AdapterEntry) entry;
        List<Object> pages = pagesOf(ref.values[0]);
        pages.add(Math.min(index, pages.size()), ref.key);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String entryName = Json.text(entry.get("entry"));
        String type = Json.text(entry.get("type"));
        String name = Json.text(entry.get("name"));
        if (entryName == null || type == null || name == null) { AdapterJson.fail(where, "entry, type and name must be text"); return; }
        Object lexicon = BotaniaLexiconEntries.named(entryName);
        if (lexicon == null) { AdapterJson.fail(where, "entry " + entryName + " is unknown"); return; }
        List<Object> pages = pagesOf(lexicon);
        Integer index = AdapterJson.wholeOr(entry, "index", where, 0, pages.size(), pages.size());
        if (index == null) { return; }
        Object page = page(type, name, entry, where);
        if (page == null) { return; }
        pages.add(index, page);
        if (!AdapterReflect.access(AdapterReflect.type(PAGE), "skipRegistry").getBoolean(page)) { AdapterReflect.call(page, "onPageAdded", lexicon, index); }
    }

    private static List<ItemStack> displayed(Object page) throws ReflectiveOperationException {
        List<ItemStack> stacks = ReflectionUtil.cast(AdapterReflect.call(page, "getDisplayedRecipes"));
        return stacks == null ? Collections.emptyList() : stacks;
    }
}
