package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.entity.monster.AbstractSkeleton;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class MobStats {
    public static final String MONSTER = "#monster";
    private static final String TEAM = "team:";
    private static final String TAG = "tag:";
    private static final String SKELETON = "#skeleton";
    private static final List<String> KINDS = Arrays.asList(MONSTER, "#creature", "#ambient", "#water_creature", SKELETON);

    private MobStats() {}

    public static boolean unknownEntity(String id) { return !IdNames.isTag(id) && !selector(id) && !EntityList.isRegistered(new ResourceLocation(id)); }

    public static boolean knownKind(String id) { return KINDS.contains(id); }

    public static boolean selector(String id) { return id.startsWith(TEAM) || id.startsWith(TAG); }

    public static float health(EntityLivingBase living) { return living.getHealth() / living.getMaxHealth(); }

    @Nullable public static List<String> required(String owner, JsonObject json, String member, String label) {
        List<String> found = json.has(member) ? entities(owner, label, json.get(member)) : null;
        return found == null || found.isEmpty() ? null : found;
    }

    @Nullable public static List<String> list(String owner, String label, JsonElement value) {
        if (!value.isJsonPrimitive()) { return entities(owner, label, value); }
        if (value.getAsString().trim().isEmpty()) { return new ArrayList<>(); }
        JsonArray single = new JsonArray();
        single.add(value);
        return entities(owner, label, single);
    }

    public static String one(String owner, String label, String text) {
        if (text.isEmpty()) { return ""; }
        List<String> found = list(owner, label, new JsonPrimitive(text));
        return found == null || found.isEmpty() ? "" : found.get(0);
    }

    @Nullable public static List<String> entities(String owner, String label, JsonElement value) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives {} that is not a list of entity ids, kinds, teams and tags, ignoring it", owner, label);
            return null;
        }
        List<String> found = new ArrayList<>();
        for (JsonElement entry : value.getAsJsonArray()) {
            if (!Json.isString(entry)) {
                ContentLog.LOGGER.error("{} gives {} an entry {} that is not text, ignoring it", owner, label, entry);
                continue;
            }
            String id = Settings.lower(entry.getAsString());
            if (selector(id)) {
                String name = entry.getAsString().trim().substring(id.indexOf(':') + 1);
                if (name.isEmpty()) { ContentLog.LOGGER.error("{} gives {} the entry '{}' with no name after the colon, ignoring it", owner, label, id); }
                else { found.add(id.substring(0, id.indexOf(':') + 1) + name); }
            }
            else if (IdNames.isTag(id)) {
                if (KINDS.contains(id)) { found.add(id); }
                else { ContentLog.LOGGER.error("{} gives {} the kind '{}', which is not one of #monster, #creature, #ambient, #water_creature or #skeleton, ignoring it", owner, label, id); }
            }
            else { found.add(id.indexOf(':') < 0 ? "minecraft:" + id : id); }
        }
        return found;
    }

    @Nullable public static List<String> except(String owner, JsonObject json, String ignored) {
        if (!json.has("except")) { return Collections.emptyList(); }
        List<String> listed = entities(owner, "except", json.get("except"));
        if (listed != null && listed.size() == json.get("except").getAsJsonArray().size()) { return listed; }
        ContentLog.LOGGER.error("{} gives except entries that are not all entity ids and kinds, ignoring the {}", owner, ignored);
        return null;
    }

    public static boolean targets(List<String> entities, Entity mob) { return targets(entities, mob, false); }

    public static boolean targets(List<String> entities, Entity mob, boolean variants) {
        ResourceLocation key = EntityList.getKey(mob);
        for (String entity : entities) {
            if (matches(entity, mob, key, variants)) { return true; }
        }
        return false;
    }

    private static boolean matches(String entity, Entity mob, @Nullable ResourceLocation key, boolean variants) {
        if (IdNames.isTag(entity)) { return isKind(entity, mob); }
        if (entity.startsWith(TEAM)) {
            Team team = mob.getTeam();
            return team != null && team.getName().equals(entity.substring(TEAM.length()));
        }
        if (entity.startsWith(TAG)) { return mob.getTags().contains(entity.substring(TAG.length())); }
        for (ResourceLocation id = key; id != null; id = variants ? ContentEntities.baseOf(id) : null) {
            if (entity.equals(id.toString())) { return true; }
        }
        return false;
    }

    @Nullable public static Class<? extends EntityLivingBase> livingClass(String name) {
        ResourceLocation location = new ResourceLocation(name);
        if (IdNames.VANILLA.equals(location.getNamespace()) && "player".equals(location.getPath())) { return EntityPlayer.class; }
        EntityEntry entry = Registries.find(ForgeRegistries.ENTITIES, location);
        return entry == null || !EntityLivingBase.class.isAssignableFrom(entry.getEntityClass()) ? null : entry.getEntityClass().asSubclass(EntityLivingBase.class);
    }

    public static boolean kind(String tag) { return KINDS.contains(tag.toLowerCase(Locale.ROOT)); }

    private static boolean isKind(String kind, Entity mob) {
        if (SKELETON.equalsIgnoreCase(kind)) { return mob instanceof AbstractSkeleton; }
        return mob.isCreatureType(EnumCreatureType.valueOf(IdNames.tagPath(kind).toUpperCase(Locale.ROOT)), false);
    }

    public static void scale(EntityLiving mob, IAttribute attribute, UUID id, float multiplier, String name) {
        IAttributeInstance instance = attribute(mob, attribute);
        if (instance == null || multiplier == 1.0F) { return; }
        ContentAttributes.replace(instance, id, name, multiplier - 1.0D, 2, true);
    }

    @Nullable public static IAttributeInstance attribute(EntityLiving mob, IAttribute attribute) { return mob.getAttributeMap().getAttributeInstanceByName(attribute.getName()); }
}
