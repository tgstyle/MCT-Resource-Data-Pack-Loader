package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.AmbientParticleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.RandomBecomesDef;
import mctmods.resourcedatapackloader.common.types.ContentBlockTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Particles;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.util.EnumParticleTypes;

public final class ContentParserEffects {
    private static final List<String> CONTACT_KEYS = Collections.unmodifiableList(Arrays.asList("amount", "damageType", "every", "skipsFireImmune", "sneakSafe"));
    private static final List<String> PARTICLE_KEYS = Collections.unmodifiableList(Arrays.asList("type", "chance", "count", "spread"));
    private static final List<String> RANDOM_TICK_KEYS = Collections.unmodifiableList(Arrays.asList("becomes", "chance", "sound"));
    private static final float MAX_DAMAGE = 1000.0F;
    private static final int MAX_COUNT = 16;
    private static final float MAX_SPREAD = 4.0F;
    private static final Pattern DETECTOR_ID = Pattern.compile("[a-z0-9_]+");

    private ContentParserEffects() {}

    @Nullable static ContactDamageDef contact(JsonObject json, String owner) {
        if (!json.has("contactDamage")) { return null; }
        JsonObject held = Json.objectOrNull(json, "contactDamage");
        if (held == null) {
            ContentLog.LOGGER.error("{} gives contactDamage as something other than an object, ignoring it", owner);
            return null;
        }
        Json.unknownKeys(held, "contactDamage", CONTACT_KEYS);
        return new ContactDamageDef(Json.clamped(held, "amount", 1.0F, 0.0F, MAX_DAMAGE), Json.getString(held, "damageType", "hot_floor").trim(),
                Json.atLeast(held, "every", 20, 1), Json.getBoolean(held, "skipsFireImmune", true), Json.getBoolean(held, "sneakSafe", false));
    }

    @Nullable public static RandomBecomesDef randomTick(JsonObject json, String owner) {
        if (!json.has("randomTick")) { return null; }
        JsonObject held = Json.objectOrNull(json, "randomTick");
        if (held == null) {
            ContentLog.LOGGER.error("{} gives randomTick as something other than an object, ignoring it", owner);
            return null;
        }
        Json.unknownKeys(held, "randomTick", RANDOM_TICK_KEYS);
        String becomes = Json.getString(held, "becomes", "").trim();
        if (becomes.isEmpty()) {
            ContentLog.LOGGER.error("{} gives randomTick with no becomes, ignoring it", owner);
            return null;
        }
        return new RandomBecomesDef(becomes, Json.chance(held, "chance", 1.0F), Json.getString(held, "sound", "").trim());
    }

    @Nullable static String detector(JsonObject json, String owner, String type) {
        if (!json.has("detector")) { return null; }
        String name = Json.getString(json, "detector", "").trim();
        if (!DETECTOR_ID.matcher(name).matches()) {
            ContentLog.LOGGER.error("{} gives detector '{}', which is not a name of lowercase letters, digits and underscores, ignoring it", owner, name);
            return null;
        }
        if (!ContentBlockTypes.detects(type)) {
            ContentLog.LOGGER.error("{} gives detector on a {} block; only basic, ore and container blocks report redstone changes, ignoring it", owner, type);
            return null;
        }
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, "variants", new JsonObject()).entrySet()) {
            int meta = entry.getValue().isJsonObject() ? Json.getInt(entry.getValue().getAsJsonObject(), "meta", -1) : -1;
            if (meta < BlockDef.POWERED_META) { continue; }
            ContentLog.LOGGER.error("{} gives detector, but its variant '{}' sits at meta {}; a detector block keeps its variants at meta 0-{}, since meta {} carries the powered state, ignoring detector", owner, entry.getKey(), meta, BlockDef.POWERED_META - 1, BlockDef.POWERED_META);
            return null;
        }
        return name;
    }

    @Nullable static List<AmbientParticleDef> particles(JsonObject json, String owner) {
        if (!json.has("particles")) { return null; }
        JsonElement held = json.get("particles");
        if (!held.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives particles as something other than a list, ignoring it", owner);
            return null;
        }
        List<AmbientParticleDef> list = new ArrayList<>();
        for (JsonElement element : held.getAsJsonArray()) {
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("{} has a particles entry that is not an object, skipping it", owner);
                continue;
            }
            JsonObject each = element.getAsJsonObject();
            Json.unknownKeys(each, "particles", PARTICLE_KEYS);
            String named = Json.getString(each, "type", "").trim();
            EnumParticleTypes type = Particles.simple(named);
            if (type == null) {
                ContentLog.LOGGER.error("{} names the particle '{}' in particles, which is not a particle that needs no arguments, skipping it", owner, named);
                continue;
            }
            list.add(new AmbientParticleDef(type, Json.chance(each, "chance", 0.2F), Json.clamped(each, "count", 1, 1, MAX_COUNT), Json.clamped(each, "spread", 0.5F, 0.0F, MAX_SPREAD)));
        }
        return Collections.unmodifiableList(list);
    }
}
