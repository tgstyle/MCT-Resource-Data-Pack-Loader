package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.GeneratedRecipes;
import mctmods.resourcedatapackloader.common.recipes.RecipeOverrides;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.SideUtils;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public final class Generators {
    private static boolean settled;

    private Generators() {}

    public static void registry() {
        if (!Config.registersToClients()) { return; }
        run(GeneratorFile.Pass.REGISTRY);
    }

    public static void recipes(IForgeRegistry<IRecipe> registry) {
        Set<ResourceLocation> before = GeneratorStore.recipeKeys();
        recipePasses(registry);
        Set<ResourceLocation> added = GeneratorStore.installedRecipeKeys();
        added.removeAll(before);
        RecipeOverrides.registerGenerated(registry, added);
        if (!SideUtils.isClient()) { settle(); }
    }

    public static void assets() {
        run(GeneratorFile.Pass.ASSETS);
        settle();
    }

    public static void rerun() {
        if (!settled) { return; }
        GeneratorStore.clear();
        registry();
        recipePasses(ForgeRegistries.RECIPES);
        if (SideUtils.isClient()) { assets(); }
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

    private static void recipePasses(IForgeRegistry<IRecipe> registry) {
        run(GeneratorFile.Pass.TAGS, GeneratorSelect::matches);
        run(GeneratorFile.Pass.RECIPES, file -> GeneratedRecipes.matches(file, registry));
    }

    public static void validateAssets() { run(GeneratorFile.Pass.ASSETS, GeneratorSelect::matches, true); }

    private static void run(GeneratorFile.Pass pass) { run(pass, GeneratorSelect::matches); }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher) { run(pass, matcher, false); }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher, boolean dry) {
        int written = 0;
        int generators = 0;
        int skipped = 0;
        for (GeneratorFile file : GeneratorFiles.read()) {
            if (file.pass() != pass) { continue; }
            generators++;
            if (!GeneratedRecipes.craftable(file)) {
                skipped++;
                continue;
            }
            for (Map<String, String> match : matcher.apply(file)) {
                int made = produce(file, match, dry);
                if (made < 0) { skipped++; }
                else { written += made; }
            }
        }
        ContentLog.LOGGER.info("Generators {} pass{}: {} file(s) from {} generator(s), {} skipped", pass.name().toLowerCase(Locale.ROOT), dry ? " (checked, not stored)" : "", written, generators, skipped);
        if (written > 0 && !dry) { PackManager.get().reindex(); }
    }

    private static int produce(GeneratorFile file, Map<String, String> match, boolean dry) {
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
            if (!dry) { GeneratorStore.put(file.pass(), path, GeneratorFile.text(template.getKey(), json), file.id().toString()); }
            made++;
        }
        for (Map.Entry<String, JsonElement> written : GeneratorScript.produce(file, match).entrySet()) {
            if (!dry) { GeneratorStore.put(file.pass(), written.getKey(), GeneratorFile.text(written.getKey(), written.getValue()), file.id().toString()); }
            made++;
        }
        return made;
    }
}
