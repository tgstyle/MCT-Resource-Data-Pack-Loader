package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class ContentMaterials {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("reduction", "harvestLevel", "durability", "efficiency", "damage", "enchantability", "toughness", "equipSound", "armorTexture", "repairItem", "requires"));
    private static final Map<String, MaterialDef> DEFS = new LinkedHashMap<>();
    private static final Map<String, String> REPAIR_ORES = new HashMap<>();
    private static boolean loaded;

    private ContentMaterials() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (!Config.registersToClients()) { return; }
        Json.eachFile(PackManager.MATERIALS, "material file", ContentMaterials::read);
        Summary.loaded("materials", DEFS.size(), "material definition(s)");
    }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "material file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", KEYS);
        int[] reduction = {2, 5, 6, 2};
        if (json.has("reduction")) {
            JsonArray array = Json.getJsonArray(json, "reduction");
            if (array.size() != 4) { ContentLog.LOGGER.error("Reduction in {} needs four numbers, boots leggings chestplate helmet, using the defaults", key); }
            else {
                for (int i = 0; i < 4; i++) { reduction[i] = Json.asInt(array.get(i), "reduction", 0); }
            }
        }
        String name = key.getNamespace() + "_" + key.getPath().replace('/', '_');
        LastWins.put(DEFS, "Material file", key.toString(), new MaterialDef(key, name,
                Json.getInt(json, "harvestLevel", 1),
                Json.getInt(json, "durability", 250),
                Json.getFloat(json, "efficiency", 6.0F),
                Json.getFloat(json, "damage", 2.0F),
                Json.getInt(json, "enchantability", 14),
                reduction,
                Json.getFloat(json, "toughness", 0.0F),
                Json.getString(json, "equipSound", "item.armor.equip_iron"),
                Json.getString(json, "armorTexture", key.toString()),
                Json.getString(json, "repairItem", ""),
                Json.strings(json, "requires")));
    }

    public static void register() {
        load();
        for (MaterialDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires, def.registryName)) { continue; }
            Item.ToolMaterial tool = EnumHelper.addToolMaterial(def.name, def.harvestLevel, def.durability, def.efficiency, def.damage, def.enchantability);
            ItemArmor.ArmorMaterial armor = EnumHelper.addArmorMaterial(def.name, def.armorTexture, def.durability / 10, def.reduction, def.enchantability, sound(def.equipSound), def.toughness);
            def.resolve(tool, armor, net.minecraft.item.ItemStack.EMPTY);
        }
    }

    public static void resolveRepairItems() {
        for (MaterialDef def : DEFS.values()) {
            if (def.repairItem.isEmpty() || def.getTool() == null) { continue; }
            if (IdNames.isTag(def.repairItem)) {
                REPAIR_ORES.put(def.name, IdNames.tagPath(def.repairItem));
                continue;
            }
            def.resolve(def.getTool(), def.getArmor(), ContentStacks.parse(def.registryName, def.repairItem, 1));
            def.getTool().setRepairItem(def.getRepair());
            if (def.getArmor() != null) { def.getArmor().setRepairItem(def.getRepair()); }
        }
    }

    public static boolean repairsByOre(String materialName, ItemStack repair) { return hasOre(REPAIR_ORES.get(materialName), repair); }

    public static boolean hasOre(@Nullable String ore, ItemStack stack) {
        if (ore == null || ore.isEmpty() || stack.isEmpty()) { return false; }
        for (int id : OreDictionary.getOreIDs(stack)) {
            if (OreDictionary.getOreName(id).equals(ore)) { return true; }
        }
        return false;
    }

    @Nullable public static MaterialDef find(String name, Object context) {
        if (name == null || name.isEmpty()) { return null; }
        return NamedRegistry.skipping(DEFS, "material", "materials", name, context);
    }

    private static SoundEvent sound(String name) {
        ResourceLocation id = new ResourceLocation(name);
        SoundEvent found = Registries.find(ForgeRegistries.SOUND_EVENTS, id);
        if (found == null) { found = ContentSounds.requested(id); }
        if (found != null) { return found; }
        ContentLog.LOGGER.error("Unknown equip sound '{}', using item.armor.equip_iron", name);
        return SoundEvents.ITEM_ARMOR_EQUIP_IRON;
    }
}
