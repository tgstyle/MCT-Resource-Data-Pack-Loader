package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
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
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.Team;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class MobStats {
    public static final String MONSTER = "monster";
    private static final String TEAM = "team:";
    private static final String TAG = "tag:";
    private static final String SKELETON = "skeleton";
    private static final List<String> KINDS = List.of(MONSTER, "creature", "ambient", "water_creature", SKELETON);

    private MobStats() {}

    public static boolean knownKind(String id) { return id.startsWith("#") && KINDS.contains(id.substring(1)); }

    public static boolean selector(String id) { return id.startsWith(TEAM) || id.startsWith(TAG); }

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
            if (!item.isJsonPrimitive()) {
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
                if (knownKind(id) || Identifier.tryParse(id.substring(1)) != null && id.indexOf(':') > 0) { listed.add(id); }
                else { ContentLog.LOGGER.error("{} gives {} '{}', which is not a kind or an entity tag, ignoring it", owner, label, id); }
            }
            else { listed.add(id.indexOf(':') < 0 ? IdNames.MINECRAFT + id : id); }
        }
        return listed;
    }

    public static boolean entities(String owner, String label, JsonElement element, Collection<Identifier> ids, Collection<String> kinds) {
        List<String> listed = entities(owner, label, element);
        if (listed == null) { return false; }
        for (String entry : listed) {
            if (entry.startsWith("#") && entry.indexOf(':') < 0) { kinds.add(entry.substring(1)); }
            else if (entry.startsWith("#") || selector(entry)) { kinds.add(entry); }
            else {
                Identifier id = Identifier.tryParse(entry);
                if (id == null) { ContentLog.LOGGER.error("{} gives {} '{}', which is not an entity id, ignoring it", owner, label, entry); }
                else { ids.add(id); }
            }
        }
        return true;
    }

    @Nullable public static List<String> except(String owner, JsonObject json, String ignored) {
        if (!json.has("except")) { return List.of(); }
        List<String> listed = entities(owner, "except", json.get("except"));
        if (listed != null && listed.size() == json.get("except").getAsJsonArray().size()) { return listed; }
        ContentLog.LOGGER.error("{} gives except entries that are not all entity ids and kinds, ignoring the {}", owner, ignored);
        return null;
    }

    public static boolean targets(Collection<Identifier> ids, Collection<String> kinds, Entity entity) {
        if (ids.contains(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()))) { return true; }
        for (String kind : kinds) {
            if (selector(kind) ? matches(kind, entity, false) : kind.startsWith("#") ? tagged(kind, entity) : kind.equals(entity.getType().getCategory().getName()) || SKELETON.equals(kind) && entity instanceof AbstractSkeleton) { return true; }
        }
        return false;
    }

    public static boolean targets(List<String> entities, Entity mob) { return targets(entities, mob, false); }

    public static boolean targets(List<String> entities, Entity mob, boolean variants) {
        if (entities.isEmpty()) { return false; }
        String kind = "#" + mob.getType().getCategory().getName();
        if (entities.contains(kind) || entities.contains("#" + SKELETON) && mob instanceof AbstractSkeleton) { return true; }
        for (String entry : entities) {
            if (entry.startsWith("#") ? entry.indexOf(':') > 0 && tagged(entry, mob) : matches(entry, mob, variants)) { return true; }
        }
        return false;
    }

    private static boolean matches(String entry, Entity mob, boolean variants) {
        if (entry.startsWith(TEAM)) {
            Team team = mob.getTeam();
            return team != null && team.getName().equals(entry.substring(TEAM.length()));
        }
        if (entry.startsWith(TAG)) { return mob.entityTags().contains(entry.substring(TAG.length())); }
        for (EntityType<?> type = mob.getType(); type != null; type = variants ? ContentEntities.base(type) : null) {
            if (entry.equals(String.valueOf(BuiltInRegistries.ENTITY_TYPE.getKey(type)))) { return true; }
        }
        return false;
    }

    private static boolean tagged(String entry, Entity mob) {
        Identifier tag = Identifier.tryParse(entry.substring(1));
        if (tag == null) { return false; }
        TagKey<EntityType<?>> entityTag = TagKey.create(Registries.ENTITY_TYPE, tag);
        return BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(mob.getType()).is(entityTag);
    }

    @Nullable public static Class<? extends LivingEntity> livingClass(String name) {
        Identifier location = Identifier.tryParse(name);
        if (location == null) { return null; }
        if (IdNames.NAMESPACE.equals(location.getNamespace()) && "player".equals(location.getPath())) { return Player.class; }
        EntityType<?> type = Registered.find(BuiltInRegistries.ENTITY_TYPE, location);
        if (type == null) { return null; }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) { return ContentTasks.held(type, server.overworld()); }
        @SuppressWarnings("unchecked") EntityType<? extends LivingEntity> living = (EntityType<? extends LivingEntity>) type;
        return DefaultAttributes.hasSupplier(living) ? LivingEntity.class : null;
    }

    public static boolean scale(Mob mob, Holder<Attribute> attribute, Identifier id, float multiplier) {
        AttributeInstance instance = mob.getAttribute(attribute);
        if (instance == null || multiplier == 1.0F) { return false; }
        instance.addOrReplacePermanentModifier(new AttributeModifier(id, multiplier - 1.0D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        return true;
    }
}
