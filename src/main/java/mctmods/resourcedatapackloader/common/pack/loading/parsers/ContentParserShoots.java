package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootKind;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import org.joml.Vector3f;

public final class ContentParserShoots {
    private static final List<String> KEYS = List.of("kind", "damage", "damageType", "range", "cooldown", "chargeTicks", "particles", "color", "sound");
    private static final float MAX_RANGE = 64.0F;
    private static final String DUST = "redstone";

    private ContentParserShoots() {}

    @Nullable public static ShootDef read(String owner, JsonObject json) {
        if (!json.has("shoots")) { return null; }
        JsonObject entry = Json.objectOrNull(json, "shoots");
        if (entry == null) {
            ContentLog.LOGGER.error("{} has a shoots that is not an object, ignoring it", owner);
            return null;
        }
        Json.unknownKeys(entry, "shoots", KEYS);
        String named = Settings.lower(Json.getString(entry, "kind", ShootKind.BEAM.id));
        ShootKind kind = ShootKind.of(named.indexOf(':') < 0 && !named.equals(ShootKind.BEAM.id) ? "minecraft:" + named : named);
        if (kind == null) {
            ContentLog.LOGGER.error("{} shoots kind '{}', which is not one of {}, so it never shoots", owner, named, ShootKind.names());
            return null;
        }
        int color = entry.has("color") ? ContentParser.color(Json.getString(entry, "color", ""), owner + " shoots color") : 0xFFFFFF;
        ParticleOptions particles = particles(owner, entry, color);
        ignored(owner, entry, "damage", kind == ShootKind.SMALL_FIREBALL || kind == ShootKind.SNOWBALL, kind.id);
        ignored(owner, entry, "damageType", kind != ShootKind.BEAM, kind.id);
        ignored(owner, entry, "color", !(particles instanceof DustParticleOptions), "particles other than redstone");
        return new ShootDef(kind, Json.atLeast(entry, "damage", 4.0F, 0.0F), Json.getString(entry, "damageType", "magic"), Json.clamped(entry, "range", 16.0F, 1.0F, MAX_RANGE),
                Json.atLeast(entry, "cooldown", 40, 1), Json.atLeast(entry, "chargeTicks", 0, 0), particles, color, Json.getString(entry, "sound", ""));
    }

    @Nullable private static ParticleOptions particles(String owner, JsonObject entry, int color) {
        String name = Json.getString(entry, "particles", DUST);
        if (name.isEmpty() || name.equals("none")) { return null; }
        if (name.equals(DUST)) { return new DustParticleOptions(new Vector3f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F), 1.0F); }
        ResourceLocation id = ResourceLocation.tryParse(name);
        if (id != null && ForgeRegistries.PARTICLE_TYPES.getValue(id) instanceof SimpleParticleType type) { return type; }
        ContentLog.LOGGER.error("{} shoots particles '{}', which is not a particle name that takes no arguments, so its shots draw nothing", owner, name);
        return null;
    }

    private static void ignored(String owner, JsonObject entry, String key, boolean unread, String why) {
        if (unread && entry.has(key)) { ContentLog.LOGGER.warn("{} sets shoots {} for {}, which does not read it, ignoring it", owner, key, why); }
    }
}
