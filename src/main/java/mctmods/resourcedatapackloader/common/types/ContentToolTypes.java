package mctmods.resourcedatapackloader.common.types;

import mctmods.resourcedatapackloader.common.util.NamedRegistry;

import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;

public final class ContentToolTypes {
    public static final String HOE = "hoe";
    private static final Map<String, Profile> TOOLS = new LinkedHashMap<>();
    private static final Map<String, EntityEquipmentSlot> SLOTS = new LinkedHashMap<>();

    private ContentToolTypes() {}

    static {
        TOOLS.put("pickaxe", new Profile("pickaxe", 1.0F, -2.8F, Sets.newHashSet(
                Blocks.COBBLESTONE, Blocks.STONE, Blocks.SANDSTONE, Blocks.RED_SANDSTONE, Blocks.MOSSY_COBBLESTONE,
                Blocks.NETHERRACK, Blocks.IRON_ORE, Blocks.IRON_BLOCK, Blocks.COAL_ORE, Blocks.GOLD_ORE,
                Blocks.GOLD_BLOCK, Blocks.DIAMOND_ORE, Blocks.DIAMOND_BLOCK, Blocks.LAPIS_ORE, Blocks.LAPIS_BLOCK,
                Blocks.REDSTONE_ORE, Blocks.LIT_REDSTONE_ORE, Blocks.ICE, Blocks.PACKED_ICE, Blocks.RAIL)));
        TOOLS.put("axe", new Profile("axe", 6.0F, -3.2F, Sets.newHashSet(
                Blocks.PLANKS, Blocks.BOOKSHELF, Blocks.LOG, Blocks.LOG2, Blocks.CHEST, Blocks.PUMPKIN,
                Blocks.LIT_PUMPKIN, Blocks.MELON_BLOCK, Blocks.LADDER, Blocks.WOODEN_BUTTON, Blocks.WOODEN_PRESSURE_PLATE)));
        TOOLS.put("shovel", new Profile("shovel", 1.5F, -3.0F, Sets.newHashSet(
                Blocks.CLAY, Blocks.DIRT, Blocks.FARMLAND, Blocks.GRASS, Blocks.GRAVEL, Blocks.MYCELIUM,
                Blocks.SAND, Blocks.SNOW, Blocks.SNOW_LAYER, Blocks.SOUL_SAND, Blocks.GRASS_PATH, Blocks.CONCRETE_POWDER)));
        TOOLS.put("sword", new Profile("sword", 3.0F, -2.4F, Collections.emptySet()));
        TOOLS.put(HOE, new Profile(HOE, 0.0F, 0.0F, Collections.emptySet()));
        SLOTS.put("helmet", EntityEquipmentSlot.HEAD);
        SLOTS.put("head", EntityEquipmentSlot.HEAD);
        SLOTS.put("chestplate", EntityEquipmentSlot.CHEST);
        SLOTS.put("chest", EntityEquipmentSlot.CHEST);
        SLOTS.put("leggings", EntityEquipmentSlot.LEGS);
        SLOTS.put("legs", EntityEquipmentSlot.LEGS);
        SLOTS.put("boots", EntityEquipmentSlot.FEET);
        SLOTS.put("feet", EntityEquipmentSlot.FEET);
    }

    @Nullable public static Profile tool(String name, Object context) {
        return NamedRegistry.skippingIgnoreCase(TOOLS, "toolClass", "classes", name, context);
    }

    @Nullable public static EntityEquipmentSlot slot(String name, Object context) {
        return NamedRegistry.skippingIgnoreCase(SLOTS, "armor slot", "slots", name, context);
    }

    public static final class Profile {
        public final String toolClass;
        public final float damage;
        public final float speed;
        public final Set<Block> effective;
        public final boolean sword;

        private Profile(String toolClass, float damage, float speed, Set<Block> effective) {
            this.toolClass = toolClass;
            this.damage = damage;
            this.speed = speed;
            this.effective = effective;
            this.sword = "sword".equals(toolClass);
        }
    }
}
