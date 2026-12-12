package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class Generators {
    private static boolean settled;

    private Generators() {}

    public static void registry() {
        if (Config.contentOff()) { return; }
        run(GeneratorFile.Pass.REGISTRY, GeneratorSelect::matches, null);
        publish();
        settle();
    }

    public static void tagsAndRecipes(Map<ResourceLocation, JsonElement> recipes, Function<GeneratorFile, List<Map<String, String>>> recipeMatcher) {
        GeneratorStore.clear(GeneratorFile.Pass.TAGS, GeneratorFile.Pass.RECIPES);
        run(GeneratorFile.Pass.TAGS, file -> GeneratorSelect.matches(file, RecipeSwaps::itemTag), recipes);
        run(GeneratorFile.Pass.RECIPES, recipeMatcher, recipes);
        settle();
    }

    public static void assets() {
        GeneratorStore.clear(GeneratorFile.Pass.ASSETS);
        run(GeneratorFile.Pass.ASSETS, GeneratorSelect::matches, null);
        publish();
    }

    public static void publish() { if (GeneratorStore.takeDirty()) { PackManager.get().reindex(); } }

    public static void rerun() {
        if (!settled) { return; }
        GeneratorStore.clear(GeneratorFile.Pass.REGISTRY);
        registry();
        Set<String> differ = GeneratorStore.changedSinceStartup();
        GeneratorStore.restoreStartup(differ);
        ContentLog.LOGGER.info("Generators reload: {} file(s) differ from startup{}", differ.size(), differ.isEmpty() ? "" : ", restart needed");
        PackManager.get().reindex();
    }

    private static void settle() {
        if (settled) { return; }
        settled = true;
        GeneratorStore.snapshotStartup();
    }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher, @Nullable Map<ResourceLocation, JsonElement> recipes) {
        int written = 0;
        int generators = 0;
        int skipped = 0;
        for (GeneratorFile file : GeneratorFiles.read()) {
            if (file.pass() != pass) { continue; }
            generators++;
            for (Map<String, String> match : matcher.apply(file)) {
                int made = produce(file, match, recipes);
                if (made < 0) { skipped++; }
                else { written += made; }
            }
        }
        ContentLog.LOGGER.info("Generators {} pass: {} file(s) from {} generator(s), {} skipped", pass.name().toLowerCase(Locale.ROOT), written, generators, skipped);
    }

    private static int produce(GeneratorFile file, Map<String, String> match, @Nullable Map<ResourceLocation, JsonElement> recipes) {
        String prefix = file.alias();
        int made = 0;
        for (Map.Entry<String, JsonElement> template : file.files().entrySet()) {
            String path = Placeholders.fill(template.getKey(), match, prefix);
            JsonElement json = Placeholders.fill(template.getValue(), match, prefix);
            if (path == null || json == null) {
                List<String> unknown = Placeholders.unknown(template.getValue(), match, prefix);
                ContentLog.LOGGER.error("Generator {} match {} has no value for {} in {}, skipping the match", file.id(), match, unknown, template.getKey());
                return -1;
            }
            store(file, path, json, recipes);
            made++;
        }
        for (Map.Entry<String, JsonElement> written : GeneratorScript.produce(file, match).entrySet()) {
            store(file, written.getKey(), written.getValue(), recipes);
            made++;
        }
        return made;
    }

    private static void store(GeneratorFile file, String path, JsonElement json, @Nullable Map<ResourceLocation, JsonElement> recipes) {
        ResourceLocation recipe = recipes == null ? null : GeneratorStore.recipeId(path);
        boolean handShipped = recipe != null && !GeneratorStore.holds(path) && recipes.containsKey(recipe);
        if (!GeneratorStore.put(file.pass(), path, json.toString(), file.id().toString()) || recipe == null) { return; }
        if (handShipped) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", path); }
        else { recipes.put(recipe, json); }
    }
}
