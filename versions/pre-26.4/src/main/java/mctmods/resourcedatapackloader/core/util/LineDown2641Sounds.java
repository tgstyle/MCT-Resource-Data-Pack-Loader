package mctmods.resourcedatapackloader.core.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

final class LineDown2641Sounds {
    private static final String EMPTY = "minecraft:intentionally_empty";
    private static final String SOUND = "_sound";
    private static final List<String> CONSUMABLE = List.of("sound");
    private static final List<String> EQUIPPABLE = List.of("equip_sound", "shearing_sound");
    private static final List<String> ARCHETYPE = List.of("hit_sound", "push_sound");
    private static final Map<String, List<String>> VARIANTS = Map.of(
        "pig_sound_variant/", sounds("ambient", "hurt", "death", "step", "eat"),
        "wolf_sound_variant/", sounds("ambient", "death", "growl", "hurt", "pant", "whine", "step"),
        "cat_sound_variant/", sounds("ambient", "stray_ambient", "hiss", "hurt", "death", "eat", "beg_for_food", "purr", "purreow"),
        "chicken_sound_variant/", sounds("ambient", "hurt", "death", "step"),
        "cow_sound_variant/", sounds("ambient", "hurt", "death", "step")
    );
    private static final String COW = "cow_sound_variant/";

    private LineDown2641Sounds() {}

    private static List<String> sounds(String... names) {
        return Arrays.stream(names).map(name -> name + SOUND).toList();
    }

    static void component(String name, JsonElement value) {
        if (!value.isJsonObject()) { return; }
        if ("consumable".equals(name)) { fill(value.getAsJsonObject(), CONSUMABLE); }
        else if ("equippable".equals(name)) { fill(value.getAsJsonObject(), EQUIPPABLE); }
    }

    static void explode(JsonObject effect, ILineNote note) {
        boolean small = fill(effect, "small_particle", "minecraft:explosion");
        boolean large = fill(effect, "large_particle", "minecraft:explosion_emitter");
        boolean sound = fill(effect, "sound", EMPTY);
        if (small || large || sound) { note.accept("leaves out an explosion particle or sound, which 26.3 requires, so the vanilla explosion particles and a silent sound stand in for them"); }
    }

    static void variant(String path, JsonObject variant, ILineNote note) {
        for (Map.Entry<String, List<String>> kind : VARIANTS.entrySet()) {
            if (!path.startsWith(kind.getKey())) { continue; }
            boolean filled = false;
            if (COW.equals(kind.getKey())) { filled = fill(variant, kind.getValue()); }
            else {
                for (String age : List.of("adult_sounds", "baby_sounds")) { filled |= variant.get(age) instanceof JsonObject set && fill(set, kind.getValue()); }
            }
            if (filled) { note.accept("leaves out sounds, which 26.3 requires, so they are silent"); }
        }
    }

    static void archetype(JsonObject archetype, ILineNote note) {
        if (archetype.get("sound_settings") instanceof JsonObject settings && fill(settings, ARCHETYPE)) { note.accept("leaves out a sulfur cube hit or push sound, which 26.3 requires, so it is silent"); }
    }

    private static boolean fill(JsonObject owner, List<String> keys) {
        boolean filled = false;
        for (String key : keys) { filled |= fill(owner, key, EMPTY); }
        return filled;
    }

    private static boolean fill(JsonObject owner, String key, String value) {
        if (owner.has(key)) { return false; }
        owner.addProperty(key, value);
        return true;
    }
}
