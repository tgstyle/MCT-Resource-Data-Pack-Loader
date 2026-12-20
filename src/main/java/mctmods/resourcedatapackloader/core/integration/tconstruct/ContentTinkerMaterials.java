package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.tools.TinkerTraits;

public final class ContentTinkerMaterials {
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "materials", "edits", "removeMaterials"));
    private static final List<String> MATERIAL_KEYS = Lists.plus(Arrays.asList("id", "color", "traits", "ore", "fluid", "craftable", "displayName", "repair", "shard"), TinkerMaterialStats.KEYS);
    private static final List<String> EDIT_KEYS = Lists.plus(Arrays.asList("id", "traits", "removeTraits"), TinkerMaterialStats.KEYS);
    private static final Map<String, ResourceLocation> OWNERS = new HashMap<>();
    private static final List<Runnable> TRAIT_REMOVALS = new ArrayList<>();
    private static int registered;
    private static int edited;
    private static int removed;

    private ContentTinkerMaterials() {}

    public static void register() {
        if (!Config.registersToClients()) { return; }
        registered = 0;
        edited = 0;
        removed = 0;
        OWNERS.clear();
        TinkerMaterialItems.clearShards();
        TRAIT_REMOVALS.clear();
        Json.eachObject(PackManager.TINKER_MATERIALS, "Tinkers material file", ContentTinkerMaterials::read);
        Summary.loaded("tinker_materials", registered, "Tinkers material(s)");
        Summary.loaded("tinker_material_edits", edited, "Tinkers material edit(s)");
        Summary.loaded("tinker_material_removals", removed, "Tinkers material removal(s)");
    }

    public static void applyLate() {
        TinkerMaterialItems.applyShards();
        for (Runnable removal : TRAIT_REMOVALS) { removal.run(); }
        TRAIT_REMOVALS.clear();
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String id : Json.strings(json, "removeMaterials")) {
            if (TinkerMaterialAccess.removeMaterial(id)) { removed++; }
            else { ContentLog.LOGGER.error("Tinkers material {} in {} cannot be removed, since it does not exist", id, key); }
        }
        create(key, json);
        for (JsonObject entry : Json.objectsOrSkip(Json.array(json, "edits"), "An edit in {} is not an object, skipping it", key)) { edit(key, entry); }
    }

    private static void edit(ResourceLocation key, JsonObject entry) {
        Json.unknownKeys(entry, "edits", EDIT_KEYS);
        String id = Json.getString(entry, "id", "");
        Material material = TinkerRegistry.getMaterial(id);
        if (material == Material.UNKNOWN) {
            ContentLog.LOGGER.error("Tinkers edit in {} names the material '{}', which does not exist, skipping it", key, id);
            return;
        }
        TinkerMaterialStats.apply(material, entry, key);
        addTraits(material, entry, key);
        for (String traitId : Json.strings(entry, "removeTraits")) {
            TRAIT_REMOVALS.add(() -> {
                if (TinkerMaterialAccess.removeTrait(material, traitId) == 0) { ContentLog.LOGGER.error("Tinkers material {} in {} has no trait {} to remove", id, key, traitId); }
            });
        }
        edited++;
    }

    private static void addTraits(Material material, JsonObject entry, ResourceLocation key) {
        for (String traitId : Json.strings(entry, "traits")) {
            ITrait trait = findTrait(traitId);
            if (trait == null) { ContentLog.LOGGER.error("Tinkers material {} in {} names the unknown trait {}, skipping the trait", material.identifier, key, traitId); }
            else { TinkerRegistry.addMaterialTrait(material, trait, null); }
        }
    }

    private static void create(ResourceLocation key, JsonObject json) {
        for (JsonObject entry : Json.objectsOrSkip(Json.array(json, "materials"), "A material in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "materials", MATERIAL_KEYS);
            String id = Json.getString(entry, "id", "");
            if (id.isEmpty() || !id.equals(id.toLowerCase(Locale.ROOT)) || id.matches(".*\\s.*")) {
                ContentLog.LOGGER.error("Tinkers material in {} needs a lowercase id with no spaces, got '{}', skipping it", key, id);
                continue;
            }
            if (TinkerRegistry.getMaterial(id) != Material.UNKNOWN) {
                ContentLog.LOGGER.error("Tinkers material {} in {} already exists, skipping it", id, key);
                continue;
            }
            if (build(key, id, entry)) { LastWins.claim(OWNERS, "Tinkers material", id, key); }
        }
    }

    private static boolean build(ResourceLocation key, String id, JsonObject entry) {
        Fluid fluid = null;
        String fluidName = Json.getString(entry, "fluid", "");
        if (!fluidName.isEmpty()) {
            fluid = FluidRegistry.getFluid(fluidName);
            if (fluid == null) {
                ContentLog.LOGGER.error("Tinkers material {} in {} names the fluid {}, which is not registered, skipping the material", id, key, fluidName);
                return false;
            }
        }
        int color = ContentTypes.rgb(Json.getString(entry, "color", "#FFFFFF"), key.toString());
        String displayName = Json.getString(entry, "displayName", "");
        Material material = displayName.isEmpty() ? new Material(id, color) : new PackMaterial(id, color, displayName);
        material.setCraftable(Json.getBoolean(entry, "craftable", false));
        if (fluid != null) {
            material.setFluid(fluid);
            material.setCastable(true);
        }
        String ore = Json.getString(entry, "ore", "");
        if (!ore.isEmpty()) {
            material.addItemIngot(ore);
            material.setRepresentativeItem(ore);
        }
        TinkerRegistry.addMaterial(material);
        if (TinkerRegistry.getMaterial(id) != material) {
            ContentLog.LOGGER.error("Tinkers refused material {} from {}, see the Tinkers log", id, key);
            return false;
        }
        TinkerMaterialItems.apply(material, entry, key);
        TinkerMaterialStats.apply(material, entry, key);
        addTraits(material, entry, key);
        registered++;
        return true;
    }

    private static ITrait findTrait(String traitId) {
        ITrait trait = TinkerRegistry.getTrait(traitId);
        if (trait != null) { return trait; }
        for (Field field : TinkerTraits.class.getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || !ITrait.class.isAssignableFrom(field.getType())) { continue; }
            try {
                ITrait candidate = (ITrait) field.get(null);
                if (candidate != null && traitId.equals(candidate.getIdentifier())) { return candidate; }
            } catch (IllegalAccessException e) {
                ContentLog.LOGGER.error("Could not read the Tinkers trait field {}", field.getName(), e);
            }
        }
        return null;
    }
}
