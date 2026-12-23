package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

public final class Generators {
    private static boolean settled;
    private static boolean served;
    private static boolean pending;

    private Generators() {}

    public static void registry() {
        registryPass();
        publish();
    }

    public static void assets() {
        assetsPass();
        if (!settled && !Config.contentOff()) { settle(); }
        publish();
    }

    public static void publish() {
        if (!pending) { return; }
        pending = false;
        PackManager.get().reindex();
    }

    private static void registryPass() {
        if (Config.contentOff()) { return; }
        run(GeneratorFile.Pass.REGISTRY, file -> GeneratorSelect.matches(file, Map.of()));
    }

    private static void assetsPass() {
        if (Config.contentOff() || FMLEnvironment.dist != Dist.CLIENT) { return; }
        run(GeneratorFile.Pass.ASSETS, file -> GeneratorSelect.matches(file, Map.of()));
    }

    public static void tagsAndRecipes(Map<ResourceLocation, Set<ResourceLocation>> itemTags, Function<GeneratorFile, List<Map<String, String>>> recipeMatcher, Map<ResourceLocation, JsonElement> recipes) {
        if (Config.contentOff()) { return; }
        boolean again = served;
        served = true;
        if (again) { redo(); }
        GeneratorStore.clear(GeneratorFile.Pass.TAGS);
        GeneratorStore.clear(GeneratorFile.Pass.RECIPES);
        run(GeneratorFile.Pass.TAGS, file -> GeneratorSelect.matches(file, itemTags));
        run(GeneratorFile.Pass.RECIPES, recipeMatcher);
        if (FMLEnvironment.dist != Dist.CLIENT) { run(GeneratorFile.Pass.ASSETS, file -> GeneratorSelect.matches(file, Map.of()), true); }
        if (again) { report(); }
        else { settle(); }
        inject(recipes);
    }

    public static void rerun() {
        redo();
        if (settled) { report(); }
        publish();
    }

    private static void settle() {
        settled = true;
        GeneratorStore.snapshotStartup();
    }

    private static void redo() {
        GeneratorFiles.reset();
        GeneratorStore.clear(GeneratorFile.Pass.REGISTRY);
        GeneratorStore.clear(GeneratorFile.Pass.ASSETS);
        registryPass();
        assetsPass();
    }

    private static void report() {
        Set<String> differ = GeneratorStore.changedSinceStartup();
        GeneratorStore.restoreStartup(differ);
        ContentLog.LOGGER.info("Generators reload: {} file(s) differ from startup{}", differ.size(), differ.isEmpty() ? "" : ", restart needed");
        if (!differ.isEmpty()) { pending = true; }
    }

    private static void inject(Map<ResourceLocation, JsonElement> recipes) {
        for (Map.Entry<ResourceLocation, String> file : GeneratorStore.recipes().entrySet()) {
            JsonElement parsed = JsonParser.parseString(file.getValue());
            if (recipes.putIfAbsent(file.getKey(), parsed) != null) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", RDPLPack.key(PackType.SERVER_DATA, file.getKey().getNamespace(), ContentFormats.RECIPE_FOLDER + "/" + file.getKey().getPath() + PackManager.JSON_SUFFIX)); }
        }
    }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher) { run(pass, matcher, false); }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher, boolean dry) {
        int written = 0;
        int generators = 0;
        int skipped = 0;
        for (GeneratorFile file : GeneratorFiles.read()) {
            if (file.pass() != pass) { continue; }
            generators++;
            for (Map<String, String> match : matcher.apply(file)) {
                int made = produce(file, match, dry);
                if (made < 0) { skipped++; }
                else { written += made; }
            }
        }
        ContentLog.LOGGER.info("Generators {} pass{}: {} file(s) from {} generator(s), {} skipped", pass.name().toLowerCase(Locale.ROOT), dry ? " (checked, not stored)" : "", written, generators, skipped);
        if (written > 0 && !dry) { pending = true; }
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
            store(file, path, GeneratorFile.text(template.getKey(), json), dry);
            made++;
        }
        for (Map.Entry<String, JsonElement> written : GeneratorScript.produce(file, match).entrySet()) {
            store(file, written.getKey(), GeneratorFile.text(written.getKey(), written.getValue()), dry);
            made++;
        }
        return made;
    }

    private static void store(GeneratorFile file, String path, String text, boolean dry) {
        for (Map.Entry<String, String> output : GeneratorPort.outputs(file, path, text).entrySet()) {
            if (!dry) { GeneratorStore.put(file.pass(), output.getKey(), output.getValue(), file.id().toString(), file.pack()); }
        }
    }
}
