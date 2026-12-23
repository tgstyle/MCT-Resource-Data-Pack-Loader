package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.Rarity;

public record FluidDef(Identifier key, String name, int color, Identifier still, Identifier flowing, int temperature, int density, int viscosity, int luminosity, boolean gaseous, boolean bucket,
                       boolean createBlock, String material, String creativeTab, int flammability, int fireSpread, int quantaPerBlock, List<String> potions, List<String> requires,
                       FluidBehaviorDef behavior, Rarity rarity, @Nullable Identifier overlay, String fillSound, String emptySound) {
    public static final int DEFAULT_TEMPERATURE = 300;
    public static final int DEFAULT_DENSITY = 1000;
    private static final int OPAQUE = 0xFF000000;
    private static final int LEGACY_WATER = 0x4260FF;

    public Identifier id() { return Identifier.fromNamespaceAndPath(key.getNamespace(), name); }

    public String descriptionId() { return "fluid." + key.getNamespace() + "." + name; }

    public static Identifier flowingOf(Identifier id) { return Identifier.fromNamespaceAndPath(id.getNamespace(), "flowing_" + id.getPath()); }

    public static Identifier bucketOf(Identifier id) { return Identifier.fromNamespaceAndPath(id.getNamespace(), id.getPath() + "_bucket"); }

    public boolean waterMaterial() { return "water".equals(material); }

    public boolean lavaMaterial() { return "lava".equals(material); }

    public int tint(int base) {
        if (!ContentParser.DEFAULT_STILL.equals(still.toString())) { return base | OPAQUE; }
        int red = ARGB.red(base) * ARGB.red(LEGACY_WATER) / 0xFF;
        int green = ARGB.green(base) * ARGB.green(LEGACY_WATER) / 0xFF;
        int blue = ARGB.blue(base) * ARGB.blue(LEGACY_WATER) / 0xFF;
        return OPAQUE | red << 16 | green << 8 | blue;
    }
}
