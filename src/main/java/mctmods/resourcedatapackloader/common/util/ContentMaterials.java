package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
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
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentMaterials {
    private static final String NEEDS_PREFIX = ResourceDataPackLoader.MOD_ID + ":needs_level_";
    private static final Map<ResourceLocation, Tier> TIERS = new HashMap<>();
    private static final Map<Tier, Integer> TIER_LEVELS = new ConcurrentHashMap<>();
    private static volatile Map<Block, Integer> blockLevels = Map.of();
    private static final Map<ResourceLocation, ArmorMaterial> ARMORS = new HashMap<>();
    private static final Map<ArmorItem.Type, Integer> BASE_DURABILITY = new EnumMap<>(Map.of(ArmorItem.Type.BOOTS, 13, ArmorItem.Type.LEGGINGS, 15, ArmorItem.Type.CHESTPLATE, 16, ArmorItem.Type.HELMET, 11));

    private ContentMaterials() {}

    public static Tier tier(MaterialDef def) {
        return TIERS.computeIfAbsent(def.key(), key -> {
            Tier made = new ForgeTier(def.harvestLevel(), def.durability(), def.efficiency(), def.damage(), def.enchantability(), needs(def.harvestLevel()), () -> repair(def));
            TIER_LEVELS.put(made, def.harvestLevel());
            return made;
        });
    }

    public static ArmorMaterial armor(MaterialDef def) { return ARMORS.computeIfAbsent(def.key(), key -> new Armor(def)); }

    private static TagKey<Block> needs(int level) {
        return switch (level) {
            case 0 -> Tags.Blocks.NEEDS_WOOD_TOOL;
            case 1 -> BlockTags.NEEDS_STONE_TOOL;
            case 2 -> BlockTags.NEEDS_IRON_TOOL;
            case 3 -> BlockTags.NEEDS_DIAMOND_TOOL;
            default -> Tags.Blocks.NEEDS_NETHERITE_TOOL;
        };
    }

    public static String needsTag(int level) { return NEEDS_PREFIX + level; }

    public static void levelTags(Map<String, Set<String>> tags) {
        Map<Block, Integer> levels = new IdentityHashMap<>();
        for (Map.Entry<String, Set<String>> entry : tags.entrySet()) {
            if (!entry.getKey().startsWith(NEEDS_PREFIX)) { continue; }
            int level = Integer.parseInt(entry.getKey().substring(NEEDS_PREFIX.length()));
            for (String name : entry.getValue()) {
                ResourceLocation id = ResourceLocation.tryParse(name);
                Block block = id == null ? null : Registered.find(ForgeRegistries.BLOCKS, id);
                if (block != null) { levels.merge(block, level, Math::max); }
            }
        }
        blockLevels = levels;
    }

    public static int required(BlockState state) {
        Integer custom = blockLevels.get(state.getBlock());
        int tagged = state.is(Tags.Blocks.NEEDS_NETHERITE_TOOL) ? 4 : state.is(BlockTags.NEEDS_DIAMOND_TOOL) ? 3 : state.is(BlockTags.NEEDS_IRON_TOOL) ? 2 : state.is(BlockTags.NEEDS_STONE_TOOL) ? 1 : 0;
        return custom == null ? tagged : Math.max(custom, tagged);
    }

    public static void onHarvestCheck(PlayerEvent.HarvestCheck event) {
        Integer needed = blockLevels.get(event.getTargetBlock().getBlock());
        if (needed == null || !event.canHarvest() || !(event.getEntity().getMainHandItem().getItem() instanceof TieredItem tool)) { return; }
        Integer level = tool.getTier() instanceof Tiers ? Integer.valueOf(4) : TIER_LEVELS.get(tool.getTier());
        if (level != null && level < needed) { event.setCanHarvest(false); }
    }

    private static Ingredient repair(MaterialDef def) {
        String asked = def.repairItem();
        if (asked.startsWith("#")) {
            ResourceLocation tag = ResourceLocation.tryParse(asked.substring(1));
            if (tag != null) { return Ingredient.of(TagKey.create(Registries.ITEM, tag)); }
            ContentLog.LOGGER.error("Material {} names repairItem '{}', which is not a tag name, so nothing repairs it", def.key(), asked);
            return Ingredient.EMPTY;
        }
        Item item = ContentStacks.find(def.key(), def.repairItem());
        return item == null ? Ingredient.EMPTY : Ingredient.of(item);
    }

    public static boolean hasOre(@Nullable String tag, ItemStack stack) {
        ResourceLocation id = tag == null || tag.isEmpty() ? null : Registered.tagId(tag);
        return id != null && !stack.isEmpty() && stack.is(TagKey.create(Registries.ITEM, id));
    }

    private static SoundEvent sound(String name) {
        ResourceLocation key = ResourceLocation.tryParse(name);
        SoundEvent sound = Registered.find(ForgeRegistries.SOUND_EVENTS, key);
        return sound == null ? SoundEvents.ARMOR_EQUIP_IRON : sound;
    }

    private record Armor(MaterialDef def) implements ArmorMaterial {
        @Override public int getDurabilityForType(@Nonnull ArmorItem.Type type) { return BASE_DURABILITY.get(type) * (def.durability() / 10); }

        @Override public int getDefenseForType(@Nonnull ArmorItem.Type type) { return def.reduction()[type.getSlot().getIndex()]; }

        @Override public int getEnchantmentValue() { return def.enchantability(); }

        @Override @Nonnull public SoundEvent getEquipSound() { return sound(def.equipSound()); }

        @Override @Nonnull public Ingredient getRepairIngredient() { return repair(def); }

        @Override @Nonnull public String getName() { return def.armorTexture(); }

        @Override public float getToughness() { return def.toughness(); }

        @Override public float getKnockbackResistance() { return 0.0F; }
    }
}
