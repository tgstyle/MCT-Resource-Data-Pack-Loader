package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.pack.io.FallbackIcon;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

public final class ContentPotions {
    private static final String ICON = "icon";
    private static final List<String> POTION_KEYS = List.of("attributes", "name", "badEffect", "beneficial", "color", ICON, "iconTexture", "instant", "requires", "tickDamage", "breakSpeed", "jump", "blocksSprint", "noAI");
    private static final List<String> ATTRIBUTE_KEYS = List.of("uuid", "attribute", "amount", "operation");
    private static final List<String> TICK_DAMAGE_KEYS = List.of("amount", "perAmplifier", "every", "halvesPerAmplifier", "damageType", "fireImmuneMultiplier", "ignoresHurtTime");
    private static final float MOST_DAMAGE = 1000.0F;
    private static final float MOST_TICKS = 72000.0F;
    private static final float MOST_MULTIPLIER = 100.0F;
    private static final float MOST_SCALE = 16.0F;
    private static final List<String> ICON_KEYS = List.of("x", "y");
    private static final List<String> TYPE_KEYS = List.of("baseName", "effects", "requires");
    private static final List<String> EFFECT_KEYS = List.of("potion", "duration", "amplifier", "ambient", "showParticles");
    private static final Map<ResourceLocation, PotionDef> POTIONS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, PotionTypeDef> TYPES = new LinkedHashMap<>();
    private static boolean loaded;

    private ContentPotions() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (!Config.content.potions()) { return; }
        if (!Config.contentOff()) {
            Json.eachFile(PackManager.POTIONS, "potion file", (key, contents) -> {
                if (!ContentRegistry.reserved(key)) { readPotion(key, contents); }
            });
            Json.eachFile(PackManager.POTION_TYPES, "potion type file", (key, contents) -> {
                if (!ContentRegistry.reserved(key)) { readType(key, contents); }
            });
        }
        if (!POTIONS.isEmpty()) { Summary.info("potions", "Loaded " + POTIONS.size() + " potion effect(s) from packs"); }
        if (!TYPES.isEmpty()) { Summary.info("potion_types", "Loaded " + TYPES.size() + " potion type(s) from packs"); }
    }

    public static Collection<PotionDef> defs() { return POTIONS.values(); }

    private static void readPotion(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "potion file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", POTION_KEYS);
        List<AttributeDef> attributes = new ArrayList<>();
        if (json.has("attributes")) {
            for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "attributes"), "An attribute in {} is not an object, skipping it", key)) {
                Json.unknownKeys(entry, "attributes", ATTRIBUTE_KEYS);
                String uuid = Json.getString(entry, "uuid", "");
                if (uuid.isEmpty()) {
                    ContentLog.LOGGER.error("An attribute in {} has no uuid, skipping it. Generate one once and keep it, because it identifies the modifier", key);
                    continue;
                }
                attributes.add(new AttributeDef(Json.getString(entry, "attribute", ""), uuid,
                        Json.getFloat(entry, "amount", 0.0F),
                        Json.getInt(entry, "operation", 0)));
            }
        }
        JsonObject icon = Json.getJsonObject(json, ICON, new JsonObject());
        Json.unknownKeys(icon, ICON, ICON_KEYS);
        LastWins.put(POTIONS, "Potion", key, new PotionDef(key,
                Json.getString(json, "name", "effect." + key.getNamespace() + "." + key.getPath()),
                Json.getBoolean(json, "badEffect", false),
                Json.getBoolean(json, "beneficial", false),
                ContentParser.color(Json.getString(json, "color", "FFFFFF"), key.toString()),
                Json.getInt(icon, "x", 0),
                Json.getInt(icon, "y", 0),
                Json.getString(json, "iconTexture", json.has(ICON) ? "" : FallbackIcon.TEXTURE),
                Json.getBoolean(json, "instant", false),
                Collections.unmodifiableList(attributes),
                Json.strings(json, "requires"),
                tickDamage(key, json),
                Json.ranged(json, "breakSpeed", 1.0F, 0.0F, MOST_SCALE, key),
                Json.ranged(json, "jump", 1.0F, 0.0F, MOST_SCALE, key),
                Json.getBoolean(json, "blocksSprint", false),
                Json.getBoolean(json, "noAI", false)));
    }

    @Nullable private static PotionDef.TickDamage tickDamage(ResourceLocation key, JsonObject json) {
        if (!json.has("tickDamage")) { return null; }
        JsonObject tick = Json.getJsonObject(json, "tickDamage", new JsonObject());
        Json.unknownKeys(tick, "tickDamage", TICK_DAMAGE_KEYS);
        return new PotionDef.TickDamage(
                Json.ranged(tick, "amount", 1.0F, 0.0F, MOST_DAMAGE, key),
                Json.ranged(tick, "perAmplifier", 0.0F, 0.0F, MOST_DAMAGE, key),
                (int) Json.ranged(tick, "every", 20.0F, 1.0F, MOST_TICKS, key),
                Json.getBoolean(tick, "halvesPerAmplifier", false),
                Json.getString(tick, "damageType", "magic"),
                Json.ranged(tick, "fireImmuneMultiplier", 1.0F, 0.0F, MOST_MULTIPLIER, key),
                Json.getBoolean(tick, "ignoresHurtTime", false));
    }

    private static void readType(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "potion type file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", TYPE_KEYS);
        for (JsonElement element : Json.getJsonArray(json, "effects", new JsonArray())) {
            if (element.isJsonObject()) { Json.unknownKeys(element.getAsJsonObject(), "effects", EFFECT_KEYS); }
        }
        List<PotionEffectDef> effects = ContentParser.effects(key, json);
        if (effects.isEmpty()) {
            ContentLog.LOGGER.error("Potion type {} has no usable effects, ignoring it", key);
            return;
        }
        LastWins.put(TYPES, "Potion type", key, new PotionTypeDef(key,
                Json.getString(json, "baseName", key.getNamespace() + "." + key.getPath()),
                effects,
                Json.strings(json, "requires")));
    }

    public static void registerPotions(RegisterEvent.RegisterHelper<MobEffect> helper) {
        load();
        int count = 0;
        for (PotionDef def : POTIONS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (ForgeRegistries.MOB_EFFECTS.containsKey(def.key())) {
                ContentLog.LOGGER.debug("Potion {} is already registered, leaving it alone", def.key());
                continue;
            }
            ContentPotion potion = new ContentPotion(def);
            helper.register(def.key(), potion);
            PotionBehaviors.add(potion);
            count++;
        }
        if (count > 0) { Summary.info("content_potions", "Registered " + count + " potion effect(s) from packs"); }
    }

    public static void registerTypes(RegisterEvent.RegisterHelper<Potion> helper) {
        int count = 0;
        for (PotionTypeDef def : TYPES.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (ForgeRegistries.POTIONS.containsKey(def.key())) {
                ContentLog.LOGGER.debug("Potion type {} is already registered, leaving it alone", def.key());
                continue;
            }
            List<MobEffectInstance> effects = new ArrayList<>();
            for (PotionEffectDef entry : def.effects()) {
                MobEffect effect = ContentEffects.find(entry.potion());
                if (effect == null) {
                    ContentLog.LOGGER.error("Potion type {} names potion '{}', which is not registered, skipping that effect", def.key(), entry.potion());
                    continue;
                }
                effects.add(new MobEffectInstance(effect, entry.duration(), entry.amplifier(), entry.ambient(), entry.showParticles()));
            }
            if (effects.isEmpty()) {
                ContentLog.LOGGER.error("Potion type {} has no effect whose potion exists, skipping it", def.key());
                continue;
            }
            helper.register(def.key(), new Potion(def.baseName(), effects.toArray(new MobEffectInstance[0])));
            count++;
        }
        if (count > 0) { Summary.info("content_potion_types", "Registered " + count + " potion type(s) from packs"); }
    }

    public static void registerContainers() {
        int count = 0;
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (!(entry.item() instanceof ContentPotionItem)) { continue; }
            PotionBrewing.addContainer(entry.item());
            count++;
        }
        if (count > 0) { Summary.info("content_potion_containers", "Registered " + count + " potion container item(s) from packs"); }
    }
}
