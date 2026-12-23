package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.brewing.BrewingRecipe;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class BrewingRecipes {
    private static final List<String> FILE_KEYS = List.of("brewing");
    private static final List<String> KEYS = List.of("from", "to", "ingredient", "input", "output", "requires", "remove");
    private static final List<BrewingDef> DEFS = new ArrayList<>();
    private static boolean read;

    private BrewingRecipes() {}

    private record Reagent(@Nullable TagKey<Item> tag, ItemStack stack) {
        Ingredient ingredient() { return tag != null ? Ingredient.of(tag) : Ingredient.of(stack); }

        boolean rejects(Ingredient ingredient) {
            if (tag == null) { return !ingredient.test(stack); }
            HolderSet.Named<Item> members = BuiltInRegistries.ITEM.getTag(tag).orElse(null);
            if (members == null) { return true; }
            for (Holder<Item> member : members) {
                if (ingredient.test(new ItemStack(member.value()))) { return false; }
            }
            return true;
        }
    }

    public static void apply(PotionBrewing.Builder builder) {
        addPacked(builder);
        RecipeRemovals.reload();
        List<IBrewingRecipe> recipes = builderList(builder, "recipes");
        BrewingSelected.remove(recipes, builderList(builder, "potionMixes"));
        BrewingSwaps.apply(recipes);
    }

    private static void addPacked(PotionBrewing.Builder builder) {
        if (Config.contentOff() || !Config.content.brewing()) { return; }
        load();
        int added = 0;
        int removed = 0;
        for (BrewingDef def : DEFS) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (def.remove()) { removed += remove(builder, def); }
            else if (add(builder, def)) { added++; }
        }
        if (added > 0) { Summary.info("content_brewing", "Added " + added + " brewing recipe(s) from packs"); }
        if (removed > 0) { Summary.info("content_brewing_removed", "Removed " + removed + " brewing recipe(s) for packs"); }
    }

    public static void reload() {
        DEFS.clear();
        read = false;
        rebuild();
    }

    public static void dropDisabled() {
        if (!DEFS.isEmpty()) { rebuild(); }
    }

    private static void rebuild() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        Field field = MemberNames.field(MinecraftServer.class, "potionBrewing");
        if (server == null || field == null) { return; }
        try {
            field.setAccessible(true);
            field.set(server, PotionBrewing.bootstrap(server.getWorldData().enabledFeatures(), server.registryAccess()));
        }
        catch (IllegalAccessException e) { ContentLog.LOGGER.error("The server brewing table could not be rebuilt: {}", e.toString()); }
    }

    private static boolean anyDisabled(List<ItemStack> stacks) {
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

    private static void readFile(ResourceLocation key, String contents) {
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

    @Nullable private static Reagent reagent(BrewingDef def) {
        String held = def.ingredient().trim();
        if (held.startsWith("#")) {
            ResourceLocation tag = ContentParser.location(held.substring(1).trim());
            if (tag != null) { return new Reagent(TagKey.create(Registries.ITEM, tag), ItemStack.EMPTY); }
            ContentLog.LOGGER.error("A brewing recipe in {} names an unusable item tag '{}', skipping it", def.key(), held);
            return null;
        }
        ItemStack stack = ContentStacks.parse(def.key(), held, 1);
        return stack.isEmpty() ? null : new Reagent(null, stack);
    }

    private static boolean add(PotionBrewing.Builder builder, BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return false; }
        if (def.isMix()) { return addMix(builder, def, reagent); }
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        if (input.isEmpty() || output.isEmpty() || anyDisabled(List.of(input, reagent.stack(), output))) { return false; }
        builder.addRecipe(new BrewingRecipe(Ingredient.of(input), reagent.ingredient(), output));
        return true;
    }

    private static boolean addMix(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        Holder<Potion> from = type(def.key(), def.from());
        Holder<Potion> to = type(def.key(), def.to());
        if (from == null || to == null || anyDisabled(List.of(reagent.stack()))) { return false; }
        List<Object> mixes = builderList(builder, "potionMixes");
        Constructor<?> maker = mixMaker();
        if (mixes == null || maker == null) {
            ContentLog.LOGGER.error("The vanilla brewing mix list was not found, so the mix in {} cannot be added", def.key());
            return false;
        }
        try { mixes.add(maker.newInstance(from, reagent.ingredient(), to)); }
        catch (ReflectiveOperationException e) {
            ContentLog.LOGGER.error("The mix in {} could not be added: {}", def.key(), e.toString());
            return false;
        }
        return true;
    }

    private static int remove(PotionBrewing.Builder builder, BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return 0; }
        int removed = def.isMix() ? removeMix(builder, def, reagent) : removeRecipe(builder, def, reagent);
        if (removed == 0) { ContentLog.LOGGER.warn("The brewing recipe to remove in {} matches nothing, ignoring it", def.key()); }
        return removed;
    }

    private static int removeMix(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        Holder<Potion> from = type(def.key(), def.from());
        Holder<Potion> to = type(def.key(), def.to());
        List<Object> mixes = builderList(builder, "potionMixes");
        if (from == null || to == null || mixes == null) { return 0; }
        int removed = 0;
        for (int i = mixes.size() - 1; i >= 0; i--) {
            Object mix = mixes.get(i);
            if (!(part(mix, "from") instanceof Holder<?> mixFrom) || !(part(mix, "to") instanceof Holder<?> mixTo) || !(part(mix, "ingredient") instanceof Ingredient ingredient)) { continue; }
            if (mixFrom.value() != from.value() || mixTo.value() != to.value() || reagent.rejects(ingredient)) { continue; }
            mixes.remove(i);
            removed++;
        }
        return removed;
    }

    private static int removeRecipe(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        List<IBrewingRecipe> recipes = builderList(builder, "recipes");
        if (input.isEmpty() || output.isEmpty() || recipes == null) { return 0; }
        int removed = 0;
        for (int i = recipes.size() - 1; i >= 0; i--) {
            if (!(recipes.get(i) instanceof BrewingRecipe each)) { continue; }
            if (!each.getInput().test(input) || !ItemStack.isSameItem(each.getOutput(), output) || reagent.rejects(each.getIngredient())) { continue; }
            recipes.remove(i);
            removed++;
        }
        return removed;
    }

    @SuppressWarnings("unchecked") @Nullable private static <T> List<T> builderList(PotionBrewing.Builder builder, String name) {
        Field field = MemberNames.field(PotionBrewing.Builder.class, name);
        if (field == null) { return null; }
        try {
            field.setAccessible(true);
            return (List<T>) field.get(builder);
        }
        catch (IllegalAccessException e) { return null; }
    }

    @Nullable private static Class<?> mixClass() {
        try { return Class.forName(PotionBrewing.class.getName() + "$Mix"); }
        catch (ClassNotFoundException e) { return null; }
    }

    @Nullable private static Constructor<?> mixMaker() {
        Class<?> mix = mixClass();
        if (mix == null) { return null; }
        try {
            Constructor<?> maker = mix.getDeclaredConstructor(Holder.class, Ingredient.class, Holder.class);
            maker.setAccessible(true);
            return maker;
        }
        catch (NoSuchMethodException e) { return null; }
    }

    @Nullable static Object part(Object mix, String name) {
        try {
            Method method = mix.getClass().getDeclaredMethod(name);
            method.setAccessible(true);
            return method.invoke(mix);
        }
        catch (ReflectiveOperationException e) { return null; }
    }

    @Nullable private static Holder<Potion> type(ResourceLocation key, String name) {
        Holder<Potion> potion = Registered.holder(BuiltInRegistries.POTION, ResourceLocation.tryParse(name));
        if (potion == null) { ContentLog.LOGGER.error("Brewing recipe in {} names potion type '{}', which is not registered, skipping it", key, name); }
        return potion;
    }
}
