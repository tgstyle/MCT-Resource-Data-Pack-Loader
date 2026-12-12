package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.ProviderNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import org.apache.commons.io.IOUtils;

final class RecipeSources implements AutoCloseable {
    private static final String MINECRAFT = "minecraft";
    private final Map<String, FileSystem> systems = new HashMap<>();
    private final Map<String, JsonContext> contexts = new HashMap<>();
    private final Set<String> failed = new HashSet<>();

    static final class Found {
        final JsonObject json;
        final JsonContext ctx;

        Found(JsonObject json, JsonContext ctx) {
            this.json = json;
            this.ctx = ctx;
        }
    }

    @Nullable Found find(ResourceLocation key) {
        String namespace = key.getNamespace();
        String path = key.getPath();
        try {
            String packText = PackManager.get().read(namespace, path, PackManager.RECIPES, PackManager.JSON);
            if (packText != null) { return found(packText, contexts.computeIfAbsent(namespace, JsonContext::new)); }
            if (namespace.equals(MINECRAFT)) { return vanilla(path); }
            return modded(namespace, path);
        }
        catch (IOException | JsonParseException | FileSystemAlreadyExistsException | ProviderNotFoundException ex) {
            if (failed.add(key.toString())) { ContentLog.LOGGER.error("Could not read the recipe file of {} for a rewrite: {}", key, ex.getMessage()); }
            return null;
        }
    }

    @Nullable private static Found found(String text, JsonContext ctx) {
        JsonObject json = JsonUtils.gsonDeserialize(Json.GSON, text, JsonObject.class);
        return json == null ? null : new Found(json, ctx);
    }

    @Nullable private Found vanilla(String path) throws IOException {
        try (InputStream stream = CraftingManager.class.getResourceAsStream("/assets/minecraft/recipes/" + path + ".json")) {
            if (stream == null) { return null; }
            JsonContext ctx = contexts.computeIfAbsent(MINECRAFT, JsonContext::new);
            return found(new String(IOUtils.toByteArray(stream), StandardCharsets.UTF_8), ctx);
        }
    }

    @Nullable private Found modded(String namespace, String path) throws IOException {
        ModContainer mod = Loader.instance().getIndexedModList().get(namespace);
        if (mod == null) { return null; }
        File source = mod.getSource();
        Path root = source.isFile() ? zipPath(source, "/assets/" + namespace + "/recipes") : source.toPath().resolve("assets/" + namespace + "/recipes");
        Path file = root.resolve(path + ".json");
        if (!Files.isRegularFile(file)) { return null; }
        JsonContext ctx = contexts.get(namespace);
        if (ctx == null) {
            ctx = RecipeOverrides.constants(namespace, root);
            contexts.put(namespace, ctx);
        }
        return found(Json.readText(file), ctx);
    }

    private Path zipPath(File source, String path) throws IOException {
        String id = source.getAbsolutePath();
        FileSystem held = systems.get(id);
        if (held == null) {
            held = FileSystems.newFileSystem(source.toPath(), null);
            systems.put(id, held);
        }
        return held.getPath(path);
    }

    @Override public void close() {
        for (FileSystem system : systems.values()) { IOUtils.closeQuietly(system); }
        systems.clear();
    }
}
