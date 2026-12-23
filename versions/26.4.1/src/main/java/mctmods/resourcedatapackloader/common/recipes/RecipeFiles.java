package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedRecipes;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ConditionContext;
import net.neoforged.neoforge.common.conditions.ConditionalOps;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.util.NeoForgeExtraCodecs;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;

public final class RecipeFiles {
    private static final FileToIdConverter FILES = FileToIdConverter.registry(Registries.RECIPE);
    private static final Codec<Recipe<?>> DECODER = NeoForgeExtraCodecs.decodeOnly(Recipe.DIRECT_CODEC);
    private static final Codec<Optional<Recipe<?>>> CODEC = ConditionalOps.createConditionalCodec(DECODER);

    private RecipeFiles() {}

    public static Map<Identifier, Resource> filter(Map<Identifier, Resource> listed, ResourceManager manager, HolderGetter.Provider context, List<Registry.PendingTags<?>> pendingTags) {
        RegistryOps<JsonElement> ops = new ConditionalOps<>(RegistryOps.create(JsonOps.INSTANCE, context), new ConditionContext(pendingTags, context, FeatureFlags.VANILLA_SET));
        ContentStacks.provide(RegistryOps.create(NbtOps.INSTANCE, context));
        Map<Identifier, JsonElement> read = new HashMap<>();
        for (Map.Entry<Identifier, Resource> entry : listed.entrySet()) {
            JsonElement json = json(entry.getValue());
            if (json != null) { read.put(FILES.fileToId(entry.getKey()), json); }
        }
        Map<Identifier, JsonElement> kept = new HashMap<>(read);
        RecipeLoading.begin(kept, manager, json -> ICondition.conditionsMatched(ops, json), json -> CODEC.parse(ops, json).getOrThrow(JsonParseException::new));
        Set<Identifier> removed = new HashSet<>(read.keySet());
        removed.removeAll(kept.keySet());
        RecipeAdvancements.publish(context, removed);
        Map<Identifier, Resource> result = new LinkedHashMap<>();
        for (Map.Entry<Identifier, Resource> entry : listed.entrySet()) {
            Identifier id = FILES.fileToId(entry.getKey());
            JsonElement now = kept.get(id);
            JsonElement was = read.get(id);
            if (now == null) {
                if (was == null) { result.put(entry.getKey(), entry.getValue()); }
                continue;
            }
            result.put(entry.getKey(), now == was ? entry.getValue() : rewritten(entry.getValue(), now));
        }
        if (!listed.isEmpty()) {
            Resource anchor = listed.values().iterator().next();
            for (Map.Entry<Identifier, JsonElement> entry : kept.entrySet()) {
                if ((CompressedRecipes.ids().contains(entry.getKey()) || GeneratedRecipes.added(entry.getKey())) && !read.containsKey(entry.getKey())) { result.put(FILES.idToFile(entry.getKey()), rewritten(anchor, entry.getValue())); }
            }
        }
        return result;
    }

    private static Resource rewritten(Resource from, JsonElement json) {
        byte[] bytes = json.toString().getBytes(StandardCharsets.UTF_8);
        return new Resource(from.source(), () -> new ByteArrayInputStream(bytes));
    }

    @Nullable private static JsonElement json(Resource resource) {
        try (Reader reader = resource.openAsReader()) { return StrictJsonParser.parse(reader); }
        catch (IOException | JsonParseException ex) { return null; }
    }
}
