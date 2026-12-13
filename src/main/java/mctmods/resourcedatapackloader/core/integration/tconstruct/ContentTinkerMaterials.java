package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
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
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.tools.TinkerTraits;

public final class ContentTinkerMaterials {
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "materials"));
    private static final List<String> MATERIAL_KEYS = Collections.unmodifiableList(Arrays.asList("id", "color", "head", "handle", "extra", "bow", "traits", "ore", "fluid"));
    private static final Map<String, ResourceLocation> OWNERS = new HashMap<>();
    private static int registered;

    private ContentTinkerMaterials() {}

    public static void register() {
        if (!Config.registersToClients()) { return; }
        registered = 0;
        OWNERS.clear();
        Json.eachObject(PackManager.TINKER_MATERIALS, "Tinkers material file", ContentTinkerMaterials::read);
        Summary.loaded("tinker_materials", registered, "Tinkers material(s)");
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "materials"), "A material in {} is not an object, skipping it", key)) {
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
        Material material = new Material(id, ContentTypes.rgb(Json.getString(entry, "color", "#FFFFFF"), key.toString()));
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
        addStats(material, entry);
        for (String traitId : Json.strings(entry, "traits")) {
            ITrait trait = findTrait(traitId);
            if (trait == null) { ContentLog.LOGGER.error("Tinkers material {} in {} names the unknown trait {}, skipping the trait", id, key, traitId); }
            else { TinkerRegistry.addMaterialTrait(material, trait, null); }
        }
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

    private static void addStats(Material material, JsonObject entry) {
        if (entry.has("head")) {
            JsonObject head = Json.getJsonObject(entry, "head");
            TinkerRegistry.addMaterialStats(material, new HeadMaterialStats(Json.getInt(head, "durability", 100), Json.getFloat(head, "speed", 1.0F), Json.getFloat(head, "attack", 1.0F), Json.getInt(head, "level", 0)));
        }
        if (entry.has("handle")) {
            JsonObject handle = Json.getJsonObject(entry, "handle");
            TinkerRegistry.addMaterialStats(material, new HandleMaterialStats(Json.getFloat(handle, "modifier", 1.0F), Json.getInt(handle, "durability", 0)));
        }
        if (entry.has("extra")) { TinkerRegistry.addMaterialStats(material, new ExtraMaterialStats(Json.getInt(Json.getJsonObject(entry, "extra"), "durability", 0))); }
        if (entry.has("bow")) {
            JsonObject bow = Json.getJsonObject(entry, "bow");
            TinkerRegistry.addMaterialStats(material, new BowMaterialStats(Json.getFloat(bow, "drawSpeed", 1.0F), Json.getFloat(bow, "range", 1.0F), Json.getFloat(bow, "damage", 0.0F)));
        }
    }
}
