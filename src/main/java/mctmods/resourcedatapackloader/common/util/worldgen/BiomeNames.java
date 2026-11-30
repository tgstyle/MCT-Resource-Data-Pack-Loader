package mctmods.resourcedatapackloader.common.util.worldgen;

import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomeControl;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class BiomeNames {
    private BiomeNames() {}

    public static boolean matches(List<String> wanted, Biome biome) {
        if (wanted.isEmpty()) { return true; }
        for (String one : wanted) {
            if (hit(one, biome)) { return true; }
        }
        return false;
    }

    public static boolean known(String name) {
        for (Biome held : ForgeRegistries.BIOMES) {
            if (hit(name, held)) { return true; }
        }
        return false;
    }

    private static boolean hit(String one, Biome biome) {
        String trimmed = one.trim();
        if (IdNames.isTag(trimmed)) { return BiomeDictionary.hasType(biome, BiomeDictionary.Type.getType(IdNames.tagPath(trimmed).toUpperCase(Locale.ROOT))); }
        ResourceLocation name = biome.getRegistryName();
        return trimmed.equalsIgnoreCase(ContentBiomeControl.shownName(biome)) || name != null && (trimmed.equalsIgnoreCase(name.toString()) || trimmed.equalsIgnoreCase(name.getPath()));
    }

    public static String title(Biome biome) {
        ResourceLocation name = biome.getRegistryName();
        if (name == null) { return ""; }
        StringBuilder title = new StringBuilder();
        for (String word : name.getPath().split("_")) {
            if (word.isEmpty()) { continue; }
            if (title.length() > 0) { title.append(' '); }
            title.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return title.toString();
    }

    public static boolean named(Biome biome, Set<String> names) {
        for (String one : names) {
            if (hit(one, biome)) { return true; }
        }
        return false;
    }
}
