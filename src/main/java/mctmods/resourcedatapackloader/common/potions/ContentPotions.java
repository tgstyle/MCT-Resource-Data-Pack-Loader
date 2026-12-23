package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import static mctmods.resourcedatapackloader.core.util.json.Json.strings;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.potion.PotionType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentPotions {
    private static final List<String> POTION_KEYS = Collections.unmodifiableList(Arrays.asList("attributes", "name", "badEffect", "beneficial", "color", "icon", "iconTexture", "instant", "effectiveness", "requires", "tickDamage", "breakSpeed", "jump", "blocksSprint", "noAI"));
    private static final List<String> ATTRIBUTE_KEYS = Collections.unmodifiableList(Arrays.asList("uuid", "attribute", "amount", "operation"));
    private static final List<String> TICK_DAMAGE_KEYS = Collections.unmodifiableList(Arrays.asList("amount", "perAmplifier", "every", "halvesPerAmplifier", "damageType", "fireImmuneMultiplier", "ignoresHurtTime"));
    private static final float MOST_DAMAGE = 1000.0F;
    private static final float MOST_TICKS = 72000.0F;
    private static final float MOST_MULTIPLIER = 100.0F;
    private static final float MOST_SCALE = 16.0F;
    private static final List<String> ICON_KEYS = Collections.unmodifiableList(Arrays.asList("x", "y"));
    private static final List<String> TYPE_KEYS = Collections.unmodifiableList(Arrays.asList("baseName", "effects", "requires"));
    private static final List<String> EFFECT_KEYS = Collections.unmodifiableList(Arrays.asList("potion", "duration", "amplifier", "ambient", "showParticles"));
    private static final Map<ResourceLocation, PotionDef> POTIONS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, PotionTypeDef> TYPES = new LinkedHashMap<>();
    private static boolean loaded;

    private ContentPotions() {}

    public static boolean load() {
        if (loaded) { return wanted(); }
        loaded = true;
        if (!Config.loads(Config.content.potions)) { return false; }
        Json.eachObject(PackManager.POTIONS, "potion file", (key, json) -> {
            if (!ContentOwners.reserved(key)) { readPotion(key, json); }
        });
        Json.eachObject(PackManager.POTION_TYPES, "potion type file", (key, json) -> {
            if (!ContentOwners.reserved(key)) { readType(key, json); }
        });
        Summary.loaded("potions", POTIONS.size(), "potion effect(s) from packs");
        Summary.loaded("potion_types", TYPES.size(), "potion type(s) from packs");
        return wanted();
    }

    public static boolean wanted() { return !POTIONS.isEmpty() || !TYPES.isEmpty(); }

    private static void readPotion(ResourceLocation key, JsonObject json) {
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
        JsonObject icon = Json.getJsonObject(json, "icon", new JsonObject());
        Json.unknownKeys(icon, "icon", ICON_KEYS);
        LastWins.put(POTIONS, "Potion", key, new PotionDef(key,
                Json.getString(json, "name", "effect." + key.getNamespace() + "." + key.getPath()),
                Json.getBoolean(json, "badEffect", false),
                Json.getBoolean(json, "beneficial", false),
                ContentTypes.color(Json.getString(json, "color", "FFFFFF"), key.toString()),
                Json.getInt(icon, "x", 0),
                Json.getInt(icon, "y", 0),
                Json.getString(json, "iconTexture", json.has("icon") ? "" : ResourceDataPackLoader.MOD_ID + ":" + ResourceDataPackLoader.ICON),
                Json.getBoolean(json, "instant", false),
                Json.getFloat(json, "effectiveness", 0.5F),
                Collections.unmodifiableList(attributes),
                strings(json, "requires"),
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

    private static void readType(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", TYPE_KEYS);
        for (JsonElement element : Json.getJsonArray(json, "effects")) {
            if (element.isJsonObject()) { Json.unknownKeys(element.getAsJsonObject(), "effects", EFFECT_KEYS); }
        }
        List<PotionEffectDef> effects = ContentParser.effects(key, Json.getJsonArray(json, "effects"), ContentParser.DEFAULT_EFFECT_TICKS, true);
        if (effects.isEmpty()) {
            ContentLog.LOGGER.error("Potion type {} has no usable effects, ignoring it", key);
            return;
        }
        LastWins.put(TYPES, "Potion type", key, new PotionTypeDef(key,
                Json.getString(json, "baseName", key.getNamespace() + "." + key.getPath()),
                Collections.unmodifiableList(effects),
                strings(json, "requires")));
    }

    @SubscribeEvent public static void registerPotions(RegistryEvent.Register<Potion> event) {
        int count = 0;
        for (PotionDef def : POTIONS.values()) {
            if (!ContentRegistry.available(def.requires, def.registryName)) { continue; }
            if (ForgeRegistries.POTIONS.containsKey(def.registryName)) {
                ContentLog.LOGGER.debug("Potion {} is already registered, leaving it alone", def.registryName);
                continue;
            }
            ContentOwners.as(def.registryName.getNamespace(), () -> {
                ContentPotion potion = new ContentPotion(def);
                event.getRegistry().register(potion);
                PotionBehaviors.add(potion);
            });
            count++;
        }
        if (count > 0) { Summary.info("content_potions", "Registered " + count + " potion effect(s) from packs"); }
    }

    @SubscribeEvent public static void registerPotionTypes(RegistryEvent.Register<PotionType> event) {
        int count = 0;
        for (PotionTypeDef def : TYPES.values()) {
            if (!ContentRegistry.available(def.requires, def.registryName)) { continue; }
            if (ForgeRegistries.POTION_TYPES.containsKey(def.registryName)) {
                ContentLog.LOGGER.debug("Potion type {} is already registered, leaving it alone", def.registryName);
                continue;
            }
            List<PotionEffect> effects = new ArrayList<>();
            for (PotionEffectDef entry : def.effects) {
                Potion potion = Potion.getPotionFromResourceLocation(entry.potion);
                if (potion == null) {
                    ContentLog.LOGGER.error("Potion type {} names potion '{}', which is not registered, skipping that effect", def.registryName, entry.potion);
                    continue;
                }
                effects.add(PotionEffects.build(potion, entry, entry.duration, entry.showParticles));
            }
            if (effects.isEmpty()) {
                ContentLog.LOGGER.error("Potion type {} has no effect whose potion exists, skipping it", def.registryName);
                continue;
            }
            ContentOwners.as(def.registryName.getNamespace(), () -> {
                PotionType type = new PotionType(def.baseName, effects.toArray(new PotionEffect[0]));
                type.setRegistryName(def.registryName);
                event.getRegistry().register(type);
            });
            count++;
        }
        if (count > 0) { Summary.info("content_potion_types", "Registered " + count + " potion type(s) from packs"); }
    }

    public static void registerContainers() {
        int count = 0;
        for (Registered<Item, ItemDef> entry : ContentRegistry.definedItems()) {
            if (!(entry.getValue() instanceof ContentPotionItem)) { continue; }
            ContentPotionItem bottle = (ContentPotionItem) entry.getValue();
            PotionHelper.addContainer(bottle);
            count++;
            count += conversions(entry.getKey(), bottle, entry.def);
        }
        if (count > 0) { Summary.info("content_potion_containers", "Registered " + count + " potion container item(s) from packs"); }
    }

    private static int conversions(ResourceLocation key, ItemPotion bottle, ItemDef def) {
        ItemPotion splash = container(key, "splash", def.splash);
        ItemPotion lingering = container(key, "lingering", def.lingering);
        int count = 0;
        if (splash != null) {
            PotionHelper.addContainerRecipe(bottle, Items.GUNPOWDER, splash);
            count++;
        }
        if (lingering != null && splash == null) { ContentLog.LOGGER.error("Item {} sets lingering without splash, which the lingering form is brewed from, skipping lingering", key); }
        else if (lingering != null) {
            PotionHelper.addContainerRecipe(splash, Items.DRAGON_BREATH, lingering);
            count++;
        }
        return count;
    }

    @Nullable private static ItemPotion container(ResourceLocation key, String what, String name) {
        if (name.isEmpty()) { return null; }
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(name));
        if (item instanceof ItemPotion) { return (ItemPotion) item; }
        ContentLog.LOGGER.error("Item {} names {} '{}', which is not a registered potion item, skipping it", key, what, name);
        return null;
    }

}
