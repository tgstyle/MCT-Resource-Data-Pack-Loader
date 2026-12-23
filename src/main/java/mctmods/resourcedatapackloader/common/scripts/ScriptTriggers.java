package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;

public final class ScriptTriggers {
    private static final String CLAIM = "claim";
    private static final String NETWORK = "network";

    private ScriptTriggers() {}

    private static boolean ready(String kind, World world) { return ScriptEvents.has(kind) && world instanceof WorldServer && !world.isRemote; }

    private static void fireAt(String kind, EntityPlayer player, BlockPos pos, ItemStack item, Object... extra) {
        if (ready(kind, player.world)) { ScriptEventHandlers.fireWith(kind, player.world, pos, null, player, item, player, extra); }
    }

    private static void byPlayer(String kind, EntityPlayer player, Object... extra) { fireAt(kind, player, player.getPosition(), ScriptEventHandlers.held(player), extra); }

    public static void claimEntered(EntityPlayer player, String claim) { byPlayer(ScriptEventDef.CLAIM_ENTER, player, CLAIM, claim); }

    public static void claimLeft(EntityPlayer player, String claim, BlockPos left) { fireAt(ScriptEventDef.CLAIM_LEAVE, player, left, ScriptEventHandlers.held(player), CLAIM, claim); }

    public static void claimDenied(EntityPlayer player, String claim, BlockPos at) { fireAt(ScriptEventDef.CLAIM_DENIED, player, at, ScriptEventHandlers.held(player), CLAIM, claim); }

    public static void zoneDenied(EntityPlayer player, String zone) { byPlayer(ScriptEventDef.ZONE_DENIED, player, "zone", zone); }

    public static void itemLockHit(EntityPlayer player, String lock, ItemStack item) { fireAt(ScriptEventDef.ITEM_LOCK_HIT, player, player.getPosition(), item, "lock", lock); }

    public static void carried(EntityPlayer player, ItemStack block, boolean taken) { fireAt(taken ? ScriptEventDef.CARRY_PICKUP : ScriptEventDef.CARRY_PUTDOWN, player, player.getPosition(), block); }

    public static void soulboundKept(EntityPlayer player, ItemStack kept, int slot) { fireAt(ScriptEventDef.SOULBOUND_KEEP, player, player.getPosition(), kept, "slot", slot); }

    public static void sleepStarted(EntityPlayer player, BlockPos bed) { fireAt(ScriptEventDef.SLEEP_START, player, bed, ScriptEventHandlers.held(player)); }

    public static void sleepEnded(EntityPlayer player) { byPlayer(ScriptEventDef.SLEEP_END, player); }

    public static void firstJoined(EntityPlayer player) { byPlayer(ScriptEventDef.FIRST_JOIN, player); }

    public static void dataChanged(EntityPlayer player, String data) { byPlayer(ScriptEventDef.DATA_CHANGE, player, "data", data); }

    public static void gateSpent(EntityPlayer player, String gate) { byPlayer(ScriptEventDef.GATE_SPENT, player, "gate", gate); }

    public static void entered(String kind, EntityPlayer player, String subject, String name) { byPlayer(kind, player, subject, name); }

    public static void portway(EntityPlayer player, String trigger, String block, String network, String reason) {
        if (CardRule.PORTWAY_REFUSED.equals(trigger) || CardRule.PORTWAY_ARRIVE.equals(trigger)) { byPlayer(trigger, player, "portway", block, NETWORK, network, "reason", reason); }
    }

    public static void turned(String kind, String group, List<Entity> members) {
        World world = members.isEmpty() ? DimensionManager.getWorld(0) : members.get(0).world;
        if (world == null || !ready(kind, world)) { return; }
        BlockPos pos = members.isEmpty() ? BlockPos.ORIGIN : members.get(0).getPosition();
        ScriptEventHandlers.fireWith(kind, world, pos, null, null, ItemStack.EMPTY, null, "group", group);
    }

    public static void seasonChanged(int dimension, String from, String to) {
        World world = DimensionManager.getWorld(dimension);
        if (world != null && ready(ScriptEventDef.SEASON_CHANGE, world)) { ScriptEventHandlers.fireWith(ScriptEventDef.SEASON_CHANGE, world, world.getSpawnPoint(), null, null, ItemStack.EMPTY, null, "season", to, ScriptEvents.FROM, from, ScriptEvents.TO, to); }
    }
}
