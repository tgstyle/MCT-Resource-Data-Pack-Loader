package mctmods.resourcedatapackloader.common.types;

import mctmods.resourcedatapackloader.common.items.ColorRarity;
import mctmods.resourcedatapackloader.common.util.NamedRegistry;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.IRarity;

public final class ContentTypes {
    public static final int NO_COLOR = -1;
    private static final Map<String, Material> MATERIALS = new HashMap<>();
    private static final Map<String, MapColor> MAP_COLORS = new HashMap<>();
    private static final Map<String, SoundType> SOUND_TYPES = new HashMap<>();

    private ContentTypes() {}

    static {
        MATERIALS.put("air", Material.AIR);
        MATERIALS.put("grass", Material.GRASS);
        MATERIALS.put("ground", Material.GROUND);
        MATERIALS.put("wood", Material.WOOD);
        MATERIALS.put("rock", Material.ROCK);
        MATERIALS.put("iron", Material.IRON);
        MATERIALS.put("anvil", Material.ANVIL);
        MATERIALS.put("water", Material.WATER);
        MATERIALS.put("lava", Material.LAVA);
        MATERIALS.put("leaves", Material.LEAVES);
        MATERIALS.put("plants", Material.PLANTS);
        MATERIALS.put("vine", Material.VINE);
        MATERIALS.put("sponge", Material.SPONGE);
        MATERIALS.put("cloth", Material.CLOTH);
        MATERIALS.put("fire", Material.FIRE);
        MATERIALS.put("sand", Material.SAND);
        MATERIALS.put("circuits", Material.CIRCUITS);
        MATERIALS.put("carpet", Material.CARPET);
        MATERIALS.put("glass", Material.GLASS);
        MATERIALS.put("redstone_light", Material.REDSTONE_LIGHT);
        MATERIALS.put("tnt", Material.TNT);
        MATERIALS.put("coral", Material.CORAL);
        MATERIALS.put("ice", Material.ICE);
        MATERIALS.put("packed_ice", Material.PACKED_ICE);
        MATERIALS.put("snow", Material.SNOW);
        MATERIALS.put("crafted_snow", Material.CRAFTED_SNOW);
        MATERIALS.put("cactus", Material.CACTUS);
        MATERIALS.put("clay", Material.CLAY);
        MATERIALS.put("gourd", Material.GOURD);
        MATERIALS.put("dragon_egg", Material.DRAGON_EGG);
        MATERIALS.put("portal", Material.PORTAL);
        MATERIALS.put("cake", Material.CAKE);
        MATERIALS.put("web", Material.WEB);
        MATERIALS.put("piston", Material.PISTON);
        MATERIALS.put("barrier", Material.BARRIER);
        MATERIALS.put("structure_void", Material.STRUCTURE_VOID);
        MAP_COLORS.put("air", MapColor.AIR);
        MAP_COLORS.put("grass", MapColor.GRASS);
        MAP_COLORS.put("sand", MapColor.SAND);
        MAP_COLORS.put("cloth", MapColor.CLOTH);
        MAP_COLORS.put("tnt", MapColor.TNT);
        MAP_COLORS.put("ice", MapColor.ICE);
        MAP_COLORS.put("iron", MapColor.IRON);
        MAP_COLORS.put("foliage", MapColor.FOLIAGE);
        MAP_COLORS.put("snow", MapColor.SNOW);
        MAP_COLORS.put("clay", MapColor.CLAY);
        MAP_COLORS.put("dirt", MapColor.DIRT);
        MAP_COLORS.put("stone", MapColor.STONE);
        MAP_COLORS.put("water", MapColor.WATER);
        MAP_COLORS.put("wood", MapColor.WOOD);
        MAP_COLORS.put("quartz", MapColor.QUARTZ);
        MAP_COLORS.put("adobe", MapColor.ADOBE);
        MAP_COLORS.put("magenta", MapColor.MAGENTA);
        MAP_COLORS.put("light_blue", MapColor.LIGHT_BLUE);
        MAP_COLORS.put("yellow", MapColor.YELLOW);
        MAP_COLORS.put("lime", MapColor.LIME);
        MAP_COLORS.put("pink", MapColor.PINK);
        MAP_COLORS.put("gray", MapColor.GRAY);
        MAP_COLORS.put("silver", MapColor.SILVER);
        MAP_COLORS.put("cyan", MapColor.CYAN);
        MAP_COLORS.put("purple", MapColor.PURPLE);
        MAP_COLORS.put("blue", MapColor.BLUE);
        MAP_COLORS.put("brown", MapColor.BROWN);
        MAP_COLORS.put("green", MapColor.GREEN);
        MAP_COLORS.put("red", MapColor.RED);
        MAP_COLORS.put("black", MapColor.BLACK);
        MAP_COLORS.put("gold", MapColor.GOLD);
        MAP_COLORS.put("diamond", MapColor.DIAMOND);
        MAP_COLORS.put("lapis", MapColor.LAPIS);
        MAP_COLORS.put("emerald", MapColor.EMERALD);
        MAP_COLORS.put("obsidian", MapColor.OBSIDIAN);
        MAP_COLORS.put("netherrack", MapColor.NETHERRACK);
        SOUND_TYPES.put("wood", SoundType.WOOD);
        SOUND_TYPES.put("ground", SoundType.GROUND);
        SOUND_TYPES.put("plant", SoundType.PLANT);
        SOUND_TYPES.put("stone", SoundType.STONE);
        SOUND_TYPES.put("metal", SoundType.METAL);
        SOUND_TYPES.put("glass", SoundType.GLASS);
        SOUND_TYPES.put("cloth", SoundType.CLOTH);
        SOUND_TYPES.put("sand", SoundType.SAND);
        SOUND_TYPES.put("snow", SoundType.SNOW);
        SOUND_TYPES.put("ladder", SoundType.LADDER);
        SOUND_TYPES.put("anvil", SoundType.ANVIL);
        SOUND_TYPES.put("slime", SoundType.SLIME);
    }

    public static Material material(String name, String context) {
        Material material = MATERIALS.get(NamedRegistry.key(name));
        if (material != null) { return material; }
        ContentLog.LOGGER.error("Unknown material '{}' in {}, using rock", name, context);
        return Material.ROCK;
    }

    public static MapColor mapColor(String name, MapColor fallback, String context) {
        if (name == null || name.isEmpty()) { return fallback; }
        MapColor color = MAP_COLORS.get(NamedRegistry.key(name));
        if (color != null) { return color; }
        ContentLog.LOGGER.error("Unknown mapColor '{}' in {}, using the material default", name, context);
        return fallback;
    }

    public static SoundType soundType(String name, SoundType fallback, String context) {
        if (name == null || name.isEmpty()) { return fallback; }
        SoundType sound = SOUND_TYPES.get(NamedRegistry.key(name));
        if (sound != null) { return sound; }
        ContentLog.LOGGER.error("Unknown soundType '{}' in {}, keeping the default", name, context);
        return fallback;
    }

    public static int color(String value, String context) {
        if (value == null || value.isEmpty()) { return 0xFFFFFFFF; }
        Long parsed = hex(value);
        if (parsed != null) { return parsed.intValue(); }
        ContentLog.LOGGER.error("Color '{}' in {} is not hexadecimal, using white", value, context);
        return 0xFFFFFFFF;
    }

    public static int optionalColor(@Nullable String value, String context) {
        return value == null || value.isEmpty() ? -1 : color(value, context);
    }

    public static int rgb(String value, String context) { return color(value, context) & 0xFFFFFF; }

    @Nullable public static Long hex(String value) {
        String digits = digits(value);
        if (digits.isEmpty()) { return null; }
        for (int at = 0; at < digits.length(); at++) {
            if (Character.digit(digits.charAt(at), 16) < 0) { return null; }
        }
        try { return Long.parseLong(digits, 16); }
        catch (NumberFormatException ex) { return null; }
    }

    public static int hexDigits(String value) { return digits(value).length(); }

    private static String digits(String value) {
        String cleaned = value.trim();
        if (cleaned.startsWith("#")) { cleaned = cleaned.substring(1); }
        if (cleaned.startsWith("0x") || cleaned.startsWith("0X")) { cleaned = cleaned.substring(2); }
        return cleaned;
    }

    public static IRarity rarityColor(String name, String context) {
        String held = name == null ? "" : name.trim();
        if (held.isEmpty()) { return EnumRarity.COMMON; }
        for (EnumRarity rarity : EnumRarity.values()) {
            if (rarity.name().equalsIgnoreCase(held)) { return rarity; }
        }
        TextFormatting color = TextFormatting.getValueByName(held);
        if (color != null && color.isColor()) { return new ColorRarity(color); }
        ContentLog.LOGGER.error("Unknown rarity '{}' in {}, which is common, uncommon, rare, epic or a color such as gold or dark_purple, using common", name, context);
        return EnumRarity.COMMON;
    }

    public static EnumRarity rarity(String name, String context) {
        if (name == null || name.isEmpty()) { return EnumRarity.COMMON; }
        try { return EnumRarity.valueOf(name.toUpperCase(Locale.ROOT)); }
        catch (IllegalArgumentException ex) {
            ContentLog.LOGGER.error("Unknown rarity '{}' in {}, using COMMON", name, context);
            return EnumRarity.COMMON;
        }
    }
}
