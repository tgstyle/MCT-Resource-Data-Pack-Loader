package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class LockCondition {
    public static final List<String> KEYS = List.of("team", "objective", "scoreAtLeast", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "data", "worn", "gate");
    private final Standing standing;
    private final List<DataCheck> data;
    private final WornCheck worn;
    private final String gate;

    private LockCondition(Standing standing, List<DataCheck> data, WornCheck worn, String gate) {
        this.standing = standing;
        this.data = data;
        this.worn = worn;
        this.gate = gate;
    }

    public static List<String> keys(String... own) {
        List<String> all = new ArrayList<>(List.of(own));
        all.addAll(KEYS);
        return List.copyOf(all);
    }

    public static LockCondition parse(JsonObject json, ResourceLocation key, String kind) {
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("{} file {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", kind, key);
            standing = standing.withoutScore();
        }
        List<DataCheck> data = json.has("data") ? DataCheck.parse(json.get("data"), kind, "data", key) : List.of();
        return new LockCondition(standing, data, WornCheck.parse(json, key, kind), Json.getString(json, "gate", "").trim());
    }

    public boolean any() { return standing.any() || !data.isEmpty() || worn.present() || !gate.isEmpty(); }

    public boolean met(ServerPlayer player) { return standing.met(player) && DataCheck.met(data, DataReader.server(player)) && worn.met(player) && SpawnGateDef.opens(gate, player); }

    public boolean standingFails(Player player) { return standing.failsKnown(player); }

    public boolean bars(Player player, String advancement) { return !advancement.isEmpty() && !Advancements.has(player, advancement) || player instanceof ServerPlayer served && !met(served); }
}
