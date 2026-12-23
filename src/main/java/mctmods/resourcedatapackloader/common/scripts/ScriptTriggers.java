package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptTriggers {
    private static final String CLAIM = "claim";
    private static final String NETWORK = "network";

    private ScriptTriggers() {}

    private static void fireAt(String kind, Player player, BlockPos pos, ItemStack item, Object... extra) {
        if (ScriptEvents.has(kind) && player.level() instanceof ServerLevel level) { ScriptEventHandlers.fireWith(kind, level, pos, null, player, item, player, extra); }
    }

    private static void byPlayer(String kind, Player player, Object... extra) { fireAt(kind, player, player.blockPosition(), ScriptEventHandlers.held(player), extra); }

    public static void claimEntered(Player player, String claim) { byPlayer(ScriptEventDef.CLAIM_ENTER, player, CLAIM, claim); }

    public static void claimLeft(Player player, String claim, BlockPos left) { fireAt(ScriptEventDef.CLAIM_LEAVE, player, left, ScriptEventHandlers.held(player), CLAIM, claim); }

    public static void claimDenied(Player player, String claim, BlockPos at) { fireAt(ScriptEventDef.CLAIM_DENIED, player, at, ScriptEventHandlers.held(player), CLAIM, claim); }

    public static void zoneDenied(Player player, String zone) { byPlayer(ScriptEventDef.ZONE_DENIED, player, "zone", zone); }

    public static void itemLockHit(Player player, String lock, ItemStack item) { fireAt(ScriptEventDef.ITEM_LOCK_HIT, player, player.blockPosition(), item, "lock", lock); }

    public static void carried(Player player, ItemStack block, boolean taken) { fireAt(taken ? ScriptEventDef.CARRY_PICKUP : ScriptEventDef.CARRY_PUTDOWN, player, player.blockPosition(), block); }

    public static void soulboundKept(Player player, ItemStack kept, int slot) { fireAt(ScriptEventDef.SOULBOUND_KEEP, player, player.blockPosition(), kept, "slot", slot); }

    public static void sleepStarted(Player player, BlockPos bed) { fireAt(ScriptEventDef.SLEEP_START, player, bed, ScriptEventHandlers.held(player)); }

    public static void sleepEnded(Player player) { byPlayer(ScriptEventDef.SLEEP_END, player); }

    public static void firstJoined(Player player) { byPlayer(ScriptEventDef.FIRST_JOIN, player); }

    public static void dataChanged(Player player, String data) { byPlayer(ScriptEventDef.DATA_CHANGE, player, "data", data); }

    public static void gateSpent(Player player, String gate) { byPlayer(ScriptEventDef.GATE_SPENT, player, "gate", gate); }

    public static void entered(String kind, Player player, String subject, String name) { byPlayer(kind, player, subject, name); }

    public static void portway(Player player, String trigger, String block, String network, String reason) {
        if (CardRule.PORTWAY_REFUSED.equals(trigger) || CardRule.PORTWAY_ARRIVE.equals(trigger)) { byPlayer(trigger, player, "portway", block, NETWORK, network, "reason", reason); }
    }

    public static void turned(String kind, String group, List<Entity> members) {
        if (!ScriptEvents.has(kind)) { return; }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (members.isEmpty() && server == null) { return; }
        if ((members.isEmpty() ? server.overworld() : members.getFirst().level()) instanceof ServerLevel level) {
            BlockPos pos = members.isEmpty() ? BlockPos.ZERO : members.getFirst().blockPosition();
            ScriptEventHandlers.fireWith(kind, level, pos, null, null, ItemStack.EMPTY, null, "group", group);
        }
    }

    public static void seasonChanged(MinecraftServer server, ResourceLocation dimension, String from, String to) {
        if (!ScriptEvents.has(ScriptEventDef.SEASON_CHANGE)) { return; }
        ServerLevel level = server.getLevel(ResourceKey.create(Registries.DIMENSION, dimension));
        if (level != null) { ScriptEventHandlers.fireWith(ScriptEventDef.SEASON_CHANGE, level, level.getSharedSpawnPos(), null, null, ItemStack.EMPTY, null, "season", to, ScriptEvents.FROM, from, ScriptEvents.TO, to); }
    }
}
