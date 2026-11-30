package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.enchantment.Repairable;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;

public final class ContentMaterials {
    private static final String NEEDS_PREFIX = ResourceDataPackLoader.MOD_ID + ":needs_level_";
    private static final String INCORRECT_PREFIX = ResourceDataPackLoader.MOD_ID + ":incorrect_for_level_";
    private static final Map<Identifier, ToolMaterial> TOOLS = new HashMap<>();
    private static final Map<Identifier, ArmorMaterial> ARMORS = new HashMap<>();
    private static final Map<String, ArmorMaterial> VANILLA_ARMORS = Map.of("minecraft:leather", ArmorMaterials.LEATHER, "minecraft:chainmail", ArmorMaterials.CHAINMAIL, "minecraft:iron", ArmorMaterials.IRON, "minecraft:gold", ArmorMaterials.GOLD,
            "minecraft:diamond", ArmorMaterials.DIAMOND, "minecraft:turtle", ArmorMaterials.TURTLE_SCUTE, "minecraft:netherite", ArmorMaterials.NETHERITE, "minecraft:armadillo", ArmorMaterials.ARMADILLO_SCUTE);

    private ContentMaterials() {}

    public static ToolMaterial tool(MaterialDef def) { return TOOLS.computeIfAbsent(def.key(), key -> new ToolMaterial(incorrect(def.harvestLevel()), def.durability(), def.efficiency(), def.damage(), def.enchantability(), TagKey.create(Registries.ITEM, key))); }

    public static ArmorMaterial armor(MaterialDef def) { return ARMORS.computeIfAbsent(def.key(), _ -> armorMaterial(def)); }

    public static boolean customArmor(MaterialDef def) { return !VANILLA_ARMORS.containsKey(def.key().toString()); }

    public static void repairWith(ResourceKey<Item> id, MaterialDef def) { BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.add(id, (components, lookup, _) -> components.set(DataComponents.REPAIRABLE, repair(def, lookup))); }

    public static void repairWith(ResourceKey<Item> id, Identifier owner, String repairItem, String repairOre) { BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.add(id, (components, lookup, _) -> components.set(DataComponents.REPAIRABLE, repair(owner, repairItem, repairOre, lookup))); }

    private static ArmorMaterial armorMaterial(MaterialDef def) {
        int durability = def.durability() / 10;
        ArmorMaterial vanilla = VANILLA_ARMORS.get(def.key().toString());
        if (vanilla != null) { return new ArmorMaterial(durability, vanilla.defense(), vanilla.enchantmentValue(), vanilla.equipSound(), vanilla.toughness(), vanilla.knockbackResistance(), vanilla.repairIngredient(), vanilla.assetId()); }
        Map<ArmorType, Integer> defense = new EnumMap<>(ArmorType.class);
        defense.put(ArmorType.BOOTS, def.reduction()[0]);
        defense.put(ArmorType.LEGGINGS, def.reduction()[1]);
        defense.put(ArmorType.CHESTPLATE, def.reduction()[2]);
        defense.put(ArmorType.HELMET, def.reduction()[3]);
        defense.put(ArmorType.BODY, def.reduction()[2]);
        Identifier texture = Identifier.tryParse(def.armorTexture());
        ResourceKey<EquipmentAsset> asset = ResourceKey.create(EquipmentAssets.ROOT_ID, texture == null ? def.key() : texture);
        return new ArmorMaterial(durability, defense, def.enchantability(), sound(def.equipSound()), def.toughness(), 0.0F, TagKey.create(Registries.ITEM, def.key()), asset);
    }

    private static TagKey<Block> incorrect(int level) {
        return switch (level) {
            case 0 -> BlockTags.INCORRECT_FOR_WOODEN_TOOL;
            case 1 -> BlockTags.INCORRECT_FOR_STONE_TOOL;
            case 2 -> BlockTags.INCORRECT_FOR_IRON_TOOL;
            case 3 -> BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
            default -> TagKey.create(Registries.BLOCK, Identifier.parse(INCORRECT_PREFIX + level));
        };
    }

    public static String needsTag(int level) { return NEEDS_PREFIX + level; }

    public static void levelTags(Map<String, Set<String>> tags) {
        Set<Integer> levels = new TreeSet<>();
        for (String name : tags.keySet()) {
            if (name.startsWith(NEEDS_PREFIX)) { levels.add(Integer.parseInt(name.substring(NEEDS_PREFIX.length()))); }
        }
        Set<Integer> tools = new TreeSet<>(List.of(4));
        for (MaterialDef def : ContentRegistry.materialDefs()) { tools.add(Math.max(4, def.harvestLevel())); }
        for (int level : levels) {
            tags.computeIfAbsent("minecraft:incorrect_for_netherite_tool", _ -> new LinkedHashSet<>()).add("#" + needsTag(level));
            for (int tool : tools) {
                if (tool < level) { tags.computeIfAbsent(INCORRECT_PREFIX + tool, _ -> new LinkedHashSet<>()).add("#" + needsTag(level)); }
            }
        }
    }

    @Nullable private static Repairable repair(MaterialDef def, HolderLookup.Provider lookup) { return repair(def.key(), def.repairItem(), lookup); }

    @Nullable private static Repairable repair(Identifier owner, String repairItem, String repairOre, HolderLookup.Provider lookup) {
        Repairable item = repair(owner, repairItem, lookup);
        Repairable ore = repair(owner, repairOre.isEmpty() || repairOre.startsWith("#") ? repairOre : "#" + repairOre, lookup);
        if (item == null || ore == null) { return item == null ? ore : item; }
        return new Repairable(HolderSet.direct(Stream.concat(item.items().stream(), ore.items().stream()).toList()));
    }

    @Nullable private static Repairable repair(Identifier owner, String repairItem, HolderLookup.Provider lookup) {
        if (repairItem.startsWith("#")) {
            Identifier tag = Registered.tagId(repairItem);
            Repairable found = tag == null ? null : lookup.lookupOrThrow(Registries.ITEM).get(TagKey.create(Registries.ITEM, tag)).map(Repairable::new).orElse(null);
            if (found == null) { ContentLog.LOGGER.error("{} names the repair tag '{}', which is not a known item tag, so it repairs with nothing", owner, repairItem); }
            return found;
        }
        Item item = ContentStacks.find(owner, repairItem);
        return item == null ? null : new Repairable(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(item)));
    }

    private static Holder<SoundEvent> sound(String name) {
        Identifier key = Identifier.tryParse(name);
        Holder<SoundEvent> sound = Registered.holder(BuiltInRegistries.SOUND_EVENT, key);
        return sound == null ? SoundEvents.ARMOR_EQUIP_IRON : sound;
    }
}
