package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.ContentCompostables;
import mctmods.resourcedatapackloader.common.loot.LootFunctions;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;

import java.util.Collection;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public final class LineCompostables {
    private static final String FOLDER = "compostable/";
    private static final String PROVIDER = """
        {"type":"minecraft:number_dispatcher","cases":[{"condition":{"type":"minecraft:match_block","blocks":"minecraft:composter","state":{"level":"0"}},"value":1}],"default":{"type":"minecraft:weighted_list","distribution":[{"data":1,"weight":%d},{"data":0,"weight":%d}]}}""";

    private LineCompostables() {}

    public static boolean apply(DataComponentMap.Builder components, Item item) {
        Float chance = ContentCompostables.chance(item, tag -> BuiltInRegistries.ITEM.wrapAsHolder(item).is(tag));
        if (chance == null) { return false; }
        Compostable compostable = chance > 0.0F ? new Compostable(layers(chance)) : null;
        components.set(DataComponents.COMPOSTABLE, compostable);
        return true;
    }

    public static void publish(Collection<Integer> percents) {
        for (int percent : percents) {
            GeneratedResources.put(PackType.SERVER_DATA, LootFunctions.NAMESPACE, "context_int_provider/" + FOLDER + percent + PackManager.JSON_SUFFIX, PROVIDER.formatted(percent, 100 - percent));
        }
    }

    public static void dataMap(@SuppressWarnings("unused") String namespace, @SuppressWarnings("unused") String path, @SuppressWarnings("unused") String json) {}

    private static ResolvableInt layers(float chance) {
        if (chance >= 1.0F) { return ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE); }
        ResourceKey<ContextIntProvider> key = ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath(LootFunctions.NAMESPACE, FOLDER + ContentCompostables.percent(chance)));
        return ResolvableInt.fromKey(key);
    }
}
