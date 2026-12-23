package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

public final class Generators {
    private static final Map<Identifier, List<Identifier>> NO_TAGS = Map.of();
    private static volatile boolean settled;
    private static volatile boolean pending;

    private Generators() {}

    public static void registry() { run(GeneratorFile.Pass.REGISTRY, file -> GeneratorSelect.matches(file, NO_TAGS)); }

    public static void assets() {
        if (FMLEnvironment.getDist() != Dist.CLIENT) {
            if (!settled) { run(GeneratorFile.Pass.ASSETS, file -> GeneratorSelect.matches(file, NO_TAGS), true); }
            return;
        }
        run(GeneratorFile.Pass.ASSETS, file -> GeneratorSelect.matches(file, NO_TAGS));
        settle();
    }

    public static void recipePasses(Map<Identifier, List<Identifier>> tags, Function<GeneratorFile, List<Map<String, String>>> recipes) {
        run(GeneratorFile.Pass.TAGS, file -> GeneratorSelect.matches(file, tags));
        run(GeneratorFile.Pass.RECIPES, recipes);
        if (FMLEnvironment.getDist() != Dist.CLIENT) { settle(); }
        GeneratorFiles.reset();
    }

    public static void publish() {
        if (!pending) { return; }
        pending = false;
        PackManager.get().reindex();
    }

    public static void rerun() {
        if (!settled) { return; }
        GeneratorFiles.reset();
        registry();
        assets();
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

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher) { run(pass, matcher, false); }

    private static void run(GeneratorFile.Pass pass, Function<GeneratorFile, List<Map<String, String>>> matcher, boolean dry) {
        boolean cleared = !dry && GeneratorStore.clear(pass);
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
        if (dry || written == 0 && !cleared) { return; }
        if (pass == GeneratorFile.Pass.TAGS || pass == GeneratorFile.Pass.RECIPES) { pending = true; }
        else { PackManager.get().reindex(); }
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
