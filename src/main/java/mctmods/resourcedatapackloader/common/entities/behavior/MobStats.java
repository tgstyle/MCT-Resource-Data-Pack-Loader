package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.Team;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class MobStats {
    public static final String MONSTER = "#monster";
    private static final String TEAM = "team:";
    private static final String TAG = "tag:";
    private static final String SKELETON = "#skeleton";
    private static final List<String> KINDS = List.of("#monster", "#creature", "#ambient", "#water_creature", SKELETON);

    public static boolean unknownKind(String entry) {
        return entry.startsWith("#") && entry.indexOf(':') < 0 && !KINDS.contains(entry);
    }

    public static boolean knownKind(String id) { return KINDS.contains(id); }

    public static boolean selector(String id) { return id.startsWith(TEAM) || id.startsWith(TAG); }

    private MobStats() {}

    public static float health(LivingEntity living) { return living.getHealth() / living.getMaxHealth(); }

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
        return found == null || found.isEmpty() ? "" : found.getFirst();
    }

    @Nullable public static List<String> entities(String owner, String label, JsonElement element) {
        if (!element.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives {} that is not a list of entity ids, kinds, teams and tags, ignoring it", owner, label);
            return null;
        }
        List<String> listed = new ArrayList<>();
        for (JsonElement item : element.getAsJsonArray()) {
            if (!Json.isString(item)) {
                ContentLog.LOGGER.error("{} gives a {} entry that is not text, ignoring it", owner, label);
                continue;
            }
            String id = Settings.lower(item.getAsString());
            if (selector(id)) {
                String name = item.getAsString().trim().substring(id.indexOf(':') + 1);
                if (name.isEmpty()) { ContentLog.LOGGER.error("{} gives {} the entry '{}' with no name after the colon, ignoring it", owner, label, id); }
                else { listed.add(id.substring(0, id.indexOf(':') + 1) + name); }
            }
            else if (id.startsWith("#")) {
                if (KINDS.contains(id) || ResourceLocation.tryParse(id.substring(1)) != null) { listed.add(id); }
                else { ContentLog.LOGGER.error("{} gives {} '{}', which is not a kind, ignoring it", owner, label, id); }
            }
            else { listed.add(id.indexOf(':') < 0 ? "minecraft:" + id : id); }
        }
        return listed;
    }

    @Nullable public static List<String> except(String owner, JsonObject json, String ignored) {
        if (!json.has("except")) { return List.of(); }
        List<String> listed = entities(owner, "except", json.get("except"));
        if (listed != null && listed.size() == json.get("except").getAsJsonArray().size()) { return listed; }
        ContentLog.LOGGER.error("{} gives except entries that are not all entity ids and kinds, ignoring the {}", owner, ignored);
        return null;
    }

    public static boolean targets(List<String> entities, Entity mob) { return targets(entities, mob, false); }

    public static boolean targets(List<String> entities, Entity mob, boolean variants) {
        if (entities.isEmpty()) { return false; }
        String kind = "#" + mob.getType().getCategory().getName();
        if (entities.contains(kind) || entities.contains(SKELETON) && mob instanceof AbstractSkeleton || tagged(entities, mob)) { return true; }
        for (String entry : entities) {
            if (matches(entry, mob, variants)) { return true; }
        }
        return false;
    }

    private static boolean matches(String entry, Entity mob, boolean variants) {
        if (entry.startsWith(TEAM)) {
            Team team = mob.getTeam();
            return team != null && team.getName().equals(entry.substring(TEAM.length()));
        }
        if (entry.startsWith(TAG)) { return mob.getTags().contains(entry.substring(TAG.length())); }
        if (entry.startsWith("#")) { return false; }
        for (EntityType<?> type = mob.getType(); type != null; type = variants ? ContentEntities.base(type) : null) {
            if (entry.equals(String.valueOf(BuiltInRegistries.ENTITY_TYPE.getKey(type)))) { return true; }
        }
        return false;
    }

    @Nullable public static Class<? extends LivingEntity> livingClass(String name) {
        ResourceLocation location = ResourceLocation.tryParse(name);
        if (location == null) { return null; }
        if (IdNames.NAMESPACE.equals(location.getNamespace()) && "player".equals(location.getPath())) { return Player.class; }
        EntityType<?> type = Registered.find(BuiltInRegistries.ENTITY_TYPE, location);
        if (type == null) { return null; }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) { return ContentTasks.held(type, server.overworld()); }
        @SuppressWarnings("unchecked") EntityType<? extends LivingEntity> living = (EntityType<? extends LivingEntity>) type;
        return DefaultAttributes.hasSupplier(living) ? LivingEntity.class : null;
    }

    private static boolean tagged(List<String> entities, Entity mob) {
        for (String entry : entities) {
            if (entry.startsWith("#") && !KINDS.contains(entry)) {
                ResourceLocation tag = ResourceLocation.tryParse(entry.substring(1));
                if (tag != null && mob.getType().is(TagKey.create(Registries.ENTITY_TYPE, tag))) { return true; }
            }
        }
        return false;
    }

    public static boolean scale(Mob mob, Holder<Attribute> attribute, ResourceLocation id, float multiplier) {
        AttributeInstance instance = mob.getAttribute(attribute);
        if (instance == null || multiplier == 1.0F) { return false; }
        instance.removeModifier(id);
        instance.addPermanentModifier(new AttributeModifier(id, multiplier - 1.0F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        return true;
    }
}
