package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.hud.HudFiles;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.tooltips.ContentTooltips;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.portways.Portways;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.WornCheck;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;

import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class CardWhen {
    public List<String> biomes = List.of();
    public List<String> environments = List.of();
    public List<String> seasons = List.of();
    public List<String> structures = List.of();
    public List<ResourceLocation> caveRegions = List.of();
    public List<String> gate = List.of();
    public List<String> dimensionIs = List.of();
    public List<String> tag = List.of();
    public List<String> noTag = List.of();
    public ItemStack holds = ItemStack.EMPTY;
    public int radius = CardPlace.NEAR;
    public String dimension = "";
    public int timeFrom = -1;
    public int timeTo = -1;
    public long dayAtLeast = -1L;
    public String advancement = "";
    public String gameMode = "";
    public String portway = "";
    public String network = "";
    public String via = "";
    public Standing standing = Standing.NONE;
    public WornCheck worn = WornCheck.NONE;
    public List<DataCheck> data = Collections.emptyList();
    @Nullable public ScriptRef script;

    public boolean needsPlayer() { return !advancement.isEmpty() || !gameMode.isEmpty() || !portway.isEmpty() || !network.isEmpty() || !gate.isEmpty() || !holds.isEmpty() || worn != WornCheck.NONE || standing.any(); }

    public boolean needsDiet() { return standing.needsDiet(); }

    public boolean needsStructureEnvironments() { return ContentEnvironments.structureBound(environments); }

    public static boolean anyClientWhen(Predicate<CardWhen> test) { return HudFiles.anyWhen(test) || ClientEvents.anyWhen(test) || ContentTooltips.anyWhen(test) || Keybinds.anyWhen(test); }

    public boolean fails(ServerPlayer player) { return fails(player, player.blockPosition()); }

    public boolean fails(ServerPlayer player, BlockPos place) {
        Level level = player.level();
        if (worldFails(level, place)) { return true; }
        if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return true; }
        if (!gameMode.isEmpty() && !gameMode.equalsIgnoreCase(player.gameMode.getGameModeForPlayer().getName())) { return true; }
        if ((!portway.isEmpty() || !network.isEmpty()) && Portways.unknown(player, portway, network)) { return true; }
        if (playerFails(player)) { return true; }
        if (!worn.met(player)) { return true; }
        if (!DataCheck.met(data, DataReader.server(player))) { return true; }
        if (!standing.met(player)) { return true; }
        return script != null && ScriptCall.holdsBack(script, level, player, place, Collections.emptyMap());
    }

    public boolean failsForMob(Entity entity) {
        Level level = entity.level();
        if (worldFails(level, entity.blockPosition()) || tagsFail(entity) || !DataCheck.met(data, DataReader.world(level))) { return true; }
        return script != null && ScriptCall.holdsBack(script, level, null, entity.blockPosition(), Collections.singletonMap(ScriptEvents.ENTITY, entity));
    }

    public boolean failsAt(Level level, BlockPos place) { return worldFails(level, place) || script != null && ScriptCall.holdsBack(script, level, null, place, Collections.emptyMap()); }

    public boolean failsPlace(Level level, BlockPos place) { return worldFails(level, place); }

    private boolean worldFails(Level level, BlockPos place) {
        if (placeFails(level, place)) { return true; }
        if (!seasons.isEmpty() && WorldWhere.outsideSeasons(level, dimension, seasons)) { return true; }
        return clockFails(level);
    }

    public boolean clockFails(Level level) { return timeFrom >= 0 && timeTo >= 0 && !CardPlace.within(CardPlace.timeOfDay(level), timeFrom, timeTo) || dayAtLeast >= 0L && CardPlace.day(level) < dayAtLeast; }

    private boolean tagsFail(Entity entity) { return !entity.getTags().containsAll(tag) || !Collections.disjoint(entity.getTags(), noTag); }

    private boolean placeFails(Level level, BlockPos pos) {
        if (!biomes.isEmpty() && WorldWhere.outsideBiomes(level, pos, biomes)) { return true; }
        if (!environments.isEmpty() && WorldWhere.outsideEnvironments(level, pos, environments)) { return true; }
        if (!dimensionIs.isEmpty() && WorldWhere.outsideDimensions(level, dimensionIs)) { return true; }
        if (!structures.isEmpty() && !WorldWhere.inStructures(level, pos, structures, radius)) { return true; }
        return !caveRegions.isEmpty() && !(level instanceof ServerLevel server && WorldWhere.inCaveRegions(server, pos, caveRegions));
    }

    private boolean playerFails(ServerPlayer player) {
        for (String key : gate) {
            GateDef def = ContentGates.find(key);
            if (def == null || ContentGates.bars(player, def)) { return true; }
        }
        if (tagsFail(player)) { return true; }
        return !holds.isEmpty() && !holding(player);
    }

    public boolean holding(Player player) { return held(player.registryAccess(), holds, player.getMainHandItem()) || held(player.registryAccess(), holds, player.getOffhandItem()); }

    private static boolean held(HolderLookup.Provider registries, ItemStack wanted, ItemStack hand) { return Stacks.matches(registries, wanted, hand) && hand.getCount() >= wanted.getCount(); }
}
