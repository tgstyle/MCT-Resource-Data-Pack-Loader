package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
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
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.SimpleTier;

public final class ContentMaterials {
    private static final String NEEDS_PREFIX = ResourceDataPackLoader.MOD_ID + ":needs_level_";
    private static final String INCORRECT_PREFIX = ResourceDataPackLoader.MOD_ID + ":incorrect_for_level_";
    private static final Map<ResourceLocation, Tier> TIERS = new HashMap<>();
    private static final Map<ResourceLocation, Holder<ArmorMaterial>> ARMORS = new HashMap<>();

    private ContentMaterials() {}

    public static Tier tier(MaterialDef def) { return TIERS.computeIfAbsent(def.key(), key -> new SimpleTier(incorrect(def.harvestLevel()), def.durability(), def.efficiency(), def.damage(), def.enchantability(), () -> repair(def))); }

    public static void registerArmor(BiConsumer<ResourceLocation, ArmorMaterial> out) {
        for (MaterialDef def : ContentRegistry.materialDefs()) {
            if (BuiltInRegistries.ARMOR_MATERIAL.containsKey(def.key())) { continue; }
            out.accept(def.key(), armorMaterial(def));
        }
    }

    public static Holder<ArmorMaterial> armor(MaterialDef def) { return ARMORS.computeIfAbsent(def.key(), key -> BuiltInRegistries.ARMOR_MATERIAL.getHolder(key).map(held -> (Holder<ArmorMaterial>) held).orElseGet(() -> Holder.direct(armorMaterial(def)))); }

    private static ArmorMaterial armorMaterial(MaterialDef def) {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.BOOTS, def.reduction()[0]);
        defense.put(ArmorItem.Type.LEGGINGS, def.reduction()[1]);
        defense.put(ArmorItem.Type.CHESTPLATE, def.reduction()[2]);
        defense.put(ArmorItem.Type.HELMET, def.reduction()[3]);
        defense.put(ArmorItem.Type.BODY, def.reduction()[2]);
        ResourceLocation texture = ResourceLocation.tryParse(def.armorTexture());
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(texture == null ? def.key() : texture));
        return new ArmorMaterial(defense, def.enchantability(), sound(def.equipSound()), () -> repair(def), layers, def.toughness(), 0.0F);
    }

    private static TagKey<Block> incorrect(int level) {
        return switch (level) {
            case 0 -> BlockTags.INCORRECT_FOR_WOODEN_TOOL;
            case 1 -> BlockTags.INCORRECT_FOR_STONE_TOOL;
            case 2 -> BlockTags.INCORRECT_FOR_IRON_TOOL;
            case 3 -> BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
            default -> TagKey.create(Registries.BLOCK, ResourceLocation.parse(INCORRECT_PREFIX + level));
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
            tags.computeIfAbsent("minecraft:incorrect_for_netherite_tool", k -> new LinkedHashSet<>()).add("#" + needsTag(level));
            for (int tool : tools) {
                if (tool < level) { tags.computeIfAbsent(INCORRECT_PREFIX + tool, k -> new LinkedHashSet<>()).add("#" + needsTag(level)); }
            }
        }
    }

    private static Ingredient repair(MaterialDef def) {
        if (def.repairItem().startsWith("#")) {
            ResourceLocation tag = ContentParser.location(def.repairItem().substring(1).trim());
            if (tag != null) { return Ingredient.of(TagKey.create(Registries.ITEM, tag)); }
            ContentLog.LOGGER.error("The material {} names the repair tag '{}', which is not a valid tag id, so it has no repair item", def.key(), def.repairItem());
            return Ingredient.EMPTY;
        }
        Item item = ContentStacks.find(def.key(), def.repairItem());
        return item == null ? Ingredient.EMPTY : Ingredient.of(item);
    }

    public static boolean hasOre(@Nullable String tag, ItemStack stack) {
        ResourceLocation id = tag == null || tag.isEmpty() ? null : Registered.tagId(tag);
        return id != null && !stack.isEmpty() && stack.is(TagKey.create(Registries.ITEM, id));
    }

    private static Holder<SoundEvent> sound(String name) {
        ResourceLocation key = ResourceLocation.tryParse(name);
        Holder<SoundEvent> sound = Registered.holder(BuiltInRegistries.SOUND_EVENT, key);
        return sound == null ? SoundEvents.ARMOR_EQUIP_IRON : sound;
    }
}
