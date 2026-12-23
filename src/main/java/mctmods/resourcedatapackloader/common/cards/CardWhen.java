package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.hud.HudFiles;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.portways.Portways;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.tooltips.ContentTooltips;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.WornCheck;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;

import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class CardWhen {
    public List<String> biomes = Collections.emptyList();
    public List<String> environments = Collections.emptyList();
    public List<String> seasons = Collections.emptyList();
    public List<String> structures = Collections.emptyList();
    public List<ResourceLocation> caveRegions = Collections.emptyList();
    public List<String> gate = Collections.emptyList();
    public List<String> dimensionIs = Collections.emptyList();
    public List<String> tag = Collections.emptyList();
    public List<String> noTag = Collections.emptyList();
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

    public boolean needsDiet() { return standing.needsDiet(); }

    public boolean needsStructureEnvironments() { return ContentEnvironments.structureBound(environments); }

    public static boolean anyClientWhen(Predicate<CardWhen> test) { return HudFiles.anyWhen(test) || ClientEvents.anyWhen(test) || ContentTooltips.anyWhen(test) || Keybinds.anyWhen(test); }

    public boolean fails(EntityPlayerMP player) { return fails(player, player.getPosition()); }

    public boolean fails(EntityPlayerMP player, BlockPos place) {
        World world = player.world;
        if (worldFails(world, place)) { return true; }
        if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return true; }
        if (!gameMode.isEmpty() && !gameMode.equalsIgnoreCase(player.interactionManager.getGameType().getName())) { return true; }
        if ((!portway.isEmpty() || !network.isEmpty()) && Portways.unknown(player, portway, network)) { return true; }
        if (playerFails(player)) { return true; }
        if (!worn.met(player)) { return true; }
        if (!DataCheck.met(data, DataReader.server(player))) { return true; }
        if (!standing.met(player)) { return true; }
        return script != null && ScriptCall.holdsBack(script, world, player, place, Collections.emptyMap());
    }

    public boolean needsPlayer() { return !advancement.isEmpty() || !gameMode.isEmpty() || !portway.isEmpty() || !network.isEmpty() || !gate.isEmpty() || !holds.isEmpty() || worn != WornCheck.NONE || standing.any(); }

    public boolean failsForMob(Entity entity) {
        World world = entity.world;
        if (worldFails(world, entity.getPosition()) || tagsFail(entity) || !DataCheck.met(data, DataReader.world(world))) { return true; }
        return script != null && ScriptCall.holdsBack(script, world, null, entity.getPosition(), Collections.singletonMap(ScriptEvents.ENTITY, entity));
    }

    public boolean failsAt(World world, BlockPos place) {
        return worldFails(world, place) || script != null && ScriptCall.holdsBack(script, world, null, place, Collections.emptyMap());
    }

    public boolean failsPlace(World world, BlockPos place) { return worldFails(world, place); }

    private boolean worldFails(World world, BlockPos place) {
        if (placeFails(world, place)) { return true; }
        if (!seasons.isEmpty() && WorldWhere.outsideSeasons(world, dimension, seasons)) { return true; }
        return clockFails(world);
    }

    public boolean clockFails(World world) { return timeFrom >= 0 && timeTo >= 0 && !CardPlace.within(CardPlace.timeOfDay(world), timeFrom, timeTo) || dayAtLeast >= 0L && CardPlace.day(world) < dayAtLeast; }

    private boolean tagsFail(Entity entity) { return !entity.getTags().containsAll(tag) || !Collections.disjoint(entity.getTags(), noTag); }

    private boolean placeFails(World world, BlockPos pos) {
        if (!biomes.isEmpty() && WorldWhere.outsideBiomes(world, pos, biomes)) { return true; }
        if (!environments.isEmpty() && WorldWhere.outsideEnvironments(world, pos, environments)) { return true; }
        if (!dimensionIs.isEmpty() && !WorldWhere.inDimensions(world, dimensionIs)) { return true; }
        if (!structures.isEmpty() && !WorldWhere.inStructures(world, pos, structures, radius)) { return true; }
        return !caveRegions.isEmpty() && !WorldWhere.inCaveRegions(world, pos, caveRegions);
    }

    private boolean playerFails(EntityPlayerMP player) {
        for (String key : gate) {
            GateDef def = ContentGates.find(key);
            if (def == null || ContentGates.bars(player, def)) { return true; }
        }
        if (tagsFail(player)) { return true; }
        return !holds.isEmpty() && !holding(player);
    }

    public boolean holding(EntityPlayer player) {
        return held(holds, player.getHeldItemMainhand()) || held(holds, player.getHeldItemOffhand());
    }

    private static boolean held(ItemStack wanted, ItemStack hand) { return Stacks.matches(wanted, hand) && hand.getCount() >= wanted.getCount(); }
}
