package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.generated.ContentGenerated;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.PriceScaleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeClearDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeStackDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillagerDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

public final class ContentVillagers {
    private static final List<String> VILLAGER_KEYS = List.of("careers", "texture", "zombieTexture", "jobSite", "workSound", "requires");
    private static final List<String> TRADE_FILE_KEYS = List.of("trades", "clear");
    private static final List<String> TRADE_KEYS = List.of("level", "sell", "buy", "buySecondary", "profession", "career", "maxUses", "xp", "requires", "advancement", "scoreAtLeast", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "team", "objective", "priceScale", "dimensions", "environments", "seasons");
    private static final List<String> CLEAR_KEYS = List.of("profession", "career", "level", "requires", "sells", "buys");
    private static final List<String> STACK_KEYS = List.of("item", "min", "max", "nbt");
    private static final List<String> SCALE_KEYS = List.of("objective", "perPoint", "min", "max");
    private static final byte[] PLAIN_SKIN = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAAJ0lEQVR42u3BAQ0AAADCoPdPbQ43oAAAAAAAAAAAAAAAAAAAAIB3A0BAAAGveg7oAAAAAElFTkSuQmCC");
    private static final Map<ResourceLocation, VillagerDef> VILLAGERS = new LinkedHashMap<>();
    private static final List<TradeDef> TRADES = new ArrayList<>();
    private static final List<TradeClearDef> CLEARS = new ArrayList<>();
    private static final Set<ResourceLocation> JOB_SITES = new LinkedHashSet<>();
    private static final Set<VillagerProfession> JOBLESS = new HashSet<>();
    private static final int HIGHEST_LEVEL = 5;
    private static final int KEEPS_PROFESSION_XP = 1;
    private static final Map<String, String> CAREERS = Map.ofEntries(
            Map.entry("minecraft:farmer/farmer", "minecraft:farmer"), Map.entry("minecraft:farmer/fisherman", "minecraft:fisherman"),
            Map.entry("minecraft:farmer/shepherd", "minecraft:shepherd"), Map.entry("minecraft:farmer/fletcher", "minecraft:fletcher"),
            Map.entry("minecraft:librarian/librarian", "minecraft:librarian"), Map.entry("minecraft:librarian/cartographer", "minecraft:cartographer"),
            Map.entry("minecraft:priest/cleric", "minecraft:cleric"), Map.entry("minecraft:smith/armor", "minecraft:armorer"),
            Map.entry("minecraft:smith/weapon", "minecraft:weaponsmith"), Map.entry("minecraft:smith/tool", "minecraft:toolsmith"),
            Map.entry("minecraft:butcher/butcher", "minecraft:butcher"), Map.entry("minecraft:butcher/leather", "minecraft:leatherworker"),
            Map.entry("minecraft:nitwit/nitwit", "minecraft:nitwit"));
    private static final Set<String> CAREERED = Set.of("minecraft:farmer", "minecraft:librarian", "minecraft:priest", "minecraft:smith", "minecraft:butcher", "minecraft:nitwit");
    private static final Set<String> RETIRED = Set.of("minecraft:priest", "minecraft:smith");
    private static boolean loaded;
    private static boolean professionsChecked;

    private ContentVillagers() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (!Config.content.villagers()) { return; }
        if (!Config.contentOff()) {
            Json.eachFile(PackManager.VILLAGERS, "villager file", (key, contents) -> {
                if (!ContentRegistry.reserved(key)) { readVillager(key, contents); }
            });
        }
        Json.eachFile(PackManager.TRADES, "trade file", (key, contents) -> {
            if (!ContentRegistry.reserved(key)) { readTrades(key, contents); }
        });
        if (!VILLAGERS.isEmpty()) { Summary.info("villagers", "Loaded " + VILLAGERS.size() + " villager profession(s) from packs"); }
        if (!TRADES.isEmpty()) { Summary.info("trades", "Loaded " + TRADES.size() + " villager trade(s) from packs"); }
    }

    private static void readVillager(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "villager file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", VILLAGER_KEYS);
        if (json.has("careers")) { ContentLog.LOGGER.warn("Villager profession {} lists careers, which this line does not read. There are no careers now, so give each one its own villager file and name it in the trade's 'profession'", key); }
        skin(key, "villager", Json.getString(json, "texture", "").trim());
        skin(key, "zombie_villager", Json.getString(json, "zombieTexture", "").trim());
        String jobSite = Json.getString(json, "jobSite", "").trim();
        LastWins.put(VILLAGERS, "Villager profession", key, new VillagerDef(key,
                jobSite,
                Json.getString(json, "workSound", "").trim(),
                Json.strings(json, "requires")));
    }

    private static void skin(ResourceLocation key, String entity, String named) {
        String skin = "textures/entity/" + entity + "/profession/" + key.getPath() + ".png";
        if (!PackManager.get().holders(PackType.CLIENT_RESOURCES, key.getNamespace(), skin).isEmpty()) { return; }
        ResourceLocation texture = named.isEmpty() ? null : ResourceLocation.tryParse(named);
        byte[] worn = texture == null ? null : PackManager.get().bytes(PackType.CLIENT_RESOURCES, texture.getNamespace(), texture.getPath());
        if (texture != null && worn == null && !ResourceLocation.DEFAULT_NAMESPACE.equals(texture.getNamespace())) { ContentLog.LOGGER.error("Villager profession {} names the {} texture {}, which no pack provides, so it wears none", key, entity, named); }
        GeneratedResources.put(PackType.CLIENT_RESOURCES, key.getNamespace(), skin, worn == null ? PLAIN_SKIN : worn);
        if (named.isEmpty() && "villager".equals(entity)) { ContentLog.LOGGER.info("Villager profession {} ships no texture, so villagers taking the job wear none. Ship assets/{}/{} to dress them", key, key.getNamespace(), skin); }
    }

    private static void readTrades(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "trade file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", TRADE_FILE_KEYS);
        if (json.has("clear")) {
            for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "clear"), "A clear in {} is not an object, skipping it", key)) { readClear(key, element); }
        }
        if (!json.has("trades")) { return; }
        for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "trades"), "A trade in {} is not an object, skipping it", key)) {
            Json.unknownKeys(element, "trades", TRADE_KEYS);
            TradeDef def = trade(key, element);
            if (def != null) { TRADES.add(def); }
        }
    }

    private static void readClear(ResourceLocation key, JsonObject entry) {
        Json.unknownKeys(entry, "clear", CLEAR_KEYS);
        String profession = Json.getString(entry, "profession", "").trim();
        if (profession.isEmpty()) {
            ContentLog.LOGGER.error("A clear in {} names no profession, skipping it", key);
            return;
        }
        int level = Json.getInt(entry, "level", TradeClearDef.ALL_LEVELS);
        if (entry.has("level") && (level < 1 || level > HIGHEST_LEVEL)) {
            ContentLog.LOGGER.error("A clear in {} has level {}, but levels run from 1 to {}, skipping it", key, level, HIGHEST_LEVEL);
            return;
        }
        List<String> requires = Json.strings(entry, "requires");
        List<String> sells = Json.strings(entry, "sells");
        List<String> buys = Json.strings(entry, "buys");
        for (String target : clearTargets(key, profession, Json.getString(entry, "career", "").trim())) { CLEARS.add(new TradeClearDef(key, target, level, requires, sells, buys)); }
    }

    private static List<String> clearTargets(ResourceLocation key, String profession, String career) {
        if (!CAREERED.contains(profession)) {
            if (!career.isEmpty()) { ContentLog.LOGGER.warn("A clear in {} names a career, which this line does not read. Name the profession itself in 'profession'", key); }
            return List.of(profession);
        }
        List<String> targets = new ArrayList<>();
        for (Map.Entry<String, String> careerEntry : CAREERS.entrySet()) {
            boolean matches = career.isEmpty() ? careerEntry.getKey().startsWith(profession + "/") : careerEntry.getKey().equals(profession + "/" + career);
            if (matches) { targets.add(careerEntry.getValue()); }
        }
        if (targets.isEmpty()) { ContentLog.LOGGER.error("A clear in {} names career '{}' of profession '{}', which has no such career, skipping it", key, career, profession); }
        return targets;
    }

    @Nullable public static TradeDef trade(ResourceLocation key, JsonObject entry) {
        int level = Json.getInt(entry, "level", 1);
        if (level < 1) {
            ContentLog.LOGGER.error("A trade in {} has level {}, but levels start at 1, skipping it", key, level);
            return null;
        }
        if (level > HIGHEST_LEVEL) {
            ContentLog.LOGGER.warn("A trade in {} has level {}, past the highest a villager reaches, so it joins level {}", key, level, HIGHEST_LEVEL);
            level = HIGHEST_LEVEL;
        }
        String profession = Json.getString(entry, "profession", "").trim();
        String career = Json.getString(entry, "career", "").trim();
        if (!career.isEmpty() && CAREERED.contains(profession)) {
            String moved = CAREERS.get(profession + "/" + career);
            if (moved == null) {
                ContentLog.LOGGER.error("A trade in {} names career '{}' of profession '{}', which has no such career, skipping it", key, career, profession);
                return null;
            }
            profession = moved;
        }
        else if (RETIRED.contains(profession)) {
            ContentLog.LOGGER.error("A trade in {} names profession '{}' without a career, and that profession only exists through its careers now, skipping it", key, profession);
            return null;
        }
        else if (!career.isEmpty()) { ContentLog.LOGGER.warn("A trade in {} names a career, which this line does not read. Name the profession itself in 'profession'", key); }
        TradeStackDef sell = stack(entry, "sell");
        TradeStackDef buy = stack(entry, "buy");
        if (sell.isEmpty() || buy.isEmpty()) {
            ContentLog.LOGGER.error("A trade in {} needs both a buy and a sell item, skipping it", key);
            return null;
        }
        return new TradeDef(key, profession,
                level, buy, stack(entry, "buySecondary"), sell,
                Math.max(1, Json.getInt(entry, "maxUses", 12)),
                Math.max(0, Json.getInt(entry, "xp", 2)),
                Json.strings(entry, "requires"),
                Json.getString(entry, "advancement", "").trim(),
                Standing.parse(entry),
                CardPlace.dimensionIds(Json.strings(entry, "dimensions")),
                Json.strings(entry, "environments"),
                Json.strings(entry, "seasons"),
                scale(key, entry));
    }

    @Nullable private static PriceScaleDef scale(ResourceLocation key, JsonObject entry) {
        if (!entry.has("priceScale")) { return null; }
        JsonObject json = Json.getJsonObject(entry, "priceScale");
        Json.unknownKeys(json, "priceScale", SCALE_KEYS);
        String objective = Json.getString(json, "objective", "").trim();
        if (objective.isEmpty() || !json.has("perPoint")) {
            ContentLog.LOGGER.error("A priceScale in {} needs an objective and a perPoint, ignoring it", key);
            return null;
        }
        return new PriceScaleDef(objective, Json.getFloat(json, "perPoint"), Json.getFloat(json, "min", 0.0F), Json.getFloat(json, "max", 10.0F));
    }

    private static TradeStackDef stack(JsonObject json, String name) {
        if (!json.has(name)) { return new TradeStackDef("", 1, 1, ""); }
        JsonObject entry = Json.getJsonObject(json, name);
        Json.unknownKeys(entry, name, STACK_KEYS);
        int min = Math.max(1, Json.getInt(entry, "min", 1));
        return new TradeStackDef(Json.getString(entry, "item", ""), min, Math.max(min, Json.getInt(entry, "max", min)), Json.getString(entry, "nbt", ""));
    }

    public static void registerJobSites(RegisterEvent.RegisterHelper<PoiType> helper) {
        load();
        int count = 0;
        for (VillagerDef def : VILLAGERS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key()) || def.jobSite().isEmpty()) { continue; }
            Block block = block(def);
            if (block == null) { continue; }
            Set<BlockState> states = new LinkedHashSet<>(block.getStateDefinition().getPossibleStates());
            helper.register(def.key(), new PoiType(states, 1, 1));
            JOB_SITES.add(def.key());
            count++;
        }
        ContentGenerated.jobSites(JOB_SITES);
        if (count > 0) { Summary.info("content_job_sites", "Registered " + count + " villager job site(s) from packs"); }
    }

    public static void registerProfessions(RegisterEvent.RegisterHelper<VillagerProfession> helper) {
        load();
        int count = 0;
        for (VillagerDef def : VILLAGERS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            boolean jobless = def.jobSite().isEmpty();
            if (!jobless && block(def) == null) { continue; }
            if (ForgeRegistries.VILLAGER_PROFESSIONS.containsKey(def.key())) {
                ContentLog.LOGGER.debug("Villager profession {} is already registered, leaving it alone", def.key());
                continue;
            }
            ResourceKey<PoiType> site = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, def.key());
            Predicate<Holder<PoiType>> works = jobless ? holder -> false : holder -> holder.is(site);
            VillagerProfession profession = new VillagerProfession(def.key().getPath(), works, works, ImmutableSet.of(), ImmutableSet.of(), workSound(def));
            helper.register(def.key(), profession);
            if (jobless) { JOBLESS.add(profession); }
            count++;
        }
        if (count > 0) { Summary.info("content_villagers", "Registered " + count + " villager profession(s) from packs"); }
    }

    public static void spawned(Villager villager, MobSpawnType type) {
        if (JOBLESS.isEmpty()) { return; }
        VillagerData data = villager.getVillagerData();
        if (data.getProfession() == VillagerProfession.NONE && type != MobSpawnType.STRUCTURE && type != MobSpawnType.CONVERSION) {
            VillagerProfession picked = pick(villager.getRandom());
            if (picked != null && JOBLESS.contains(picked)) { villager.setVillagerData(data.setProfession(picked)); }
        }
        keepsJob(villager);
    }

    private static List<VillagerProfession> professions() {
        List<VillagerProfession> professions = new ArrayList<>();
        for (VillagerProfession profession : ForgeRegistries.VILLAGER_PROFESSIONS.getValues()) {
            if (profession != VillagerProfession.NONE) { professions.add(profession); }
        }
        return professions;
    }

    @Nullable private static VillagerProfession pick(RandomSource random) {
        List<VillagerProfession> professions = professions();
        return professions.isEmpty() ? null : professions.get(random.nextInt(professions.size()));
    }

    public static void professed(Entity made, RandomSource random) {
        VillagerProfession picked = pick(random);
        if (picked == null) { return; }
        if (made instanceof Villager villager) {
            villager.setVillagerData(villager.getVillagerData().setProfession(picked));
            holdsJob(villager);
        }
        else if (made instanceof ZombieVillager zombie) { zombie.setVillagerData(zombie.getVillagerData().setProfession(picked)); }
    }

    public static void traded(Player player, AbstractVillager villager, MerchantOffer offer) {
        if (player.level().isClientSide) { return; }
        if (player instanceof ServerPlayer holder) { CardEvents.traded(holder, offer.getResult()); }
        ScriptEventHandlers.traded(player, villager, offer);
    }

    private static void keepsJob(Villager villager) { if (JOBLESS.contains(villager.getVillagerData().getProfession())) { holdsJob(villager); } }

    public static void holdsJob(Villager villager) { if (villager.getVillagerXp() == 0) { villager.setVillagerXp(KEEPS_PROFESSION_XP); } }

    public static void applyTrades(VillagerTradesEvent event) {
        load();
        if (TRADES.isEmpty() && CLEARS.isEmpty()) { return; }
        checkProfessions();
        ResourceLocation profession = ForgeRegistries.VILLAGER_PROFESSIONS.getKey(event.getType());
        if (profession == null) { return; }
        clearTrades(event, profession);
        int count = 0;
        for (TradeDef def : TRADES) {
            if (!profession.toString().equals(def.profession())) { continue; }
            ContentTrade listing = listing(def);
            if (listing == null) { continue; }
            List<VillagerTrades.ItemListing> listings = event.getTrades().get(def.level());
            if (listings == null) {
                ContentLog.LOGGER.error("Trade in {} asks for level {} of profession '{}', which that profession does not offer, skipping it", def.key(), def.level(), def.profession());
                continue;
            }
            listing.gate("");
            listings.add(listing);
            count++;
        }
        ContentTradeGate.summarize();
        if (count > 0) { Summary.info("content_trades." + profession, "Added " + count + " villager trade(s) from packs to " + profession); }
    }

    private static void clearTrades(VillagerTradesEvent event, ResourceLocation profession) {
        int removed = 0;
        for (TradeClearDef def : CLEARS) {
            if (!profession.toString().equals(def.profession()) || !ContentRegistry.available(def.requires(), def.key())) { continue; }
            ItemSelection sells = ContentTradeFilter.selector(def.key(), "sells", def.sells());
            ItemSelection buys = ContentTradeFilter.selector(def.key(), "buys", def.buys());
            if (sells == null && !def.sells().isEmpty() || buys == null && !def.buys().isEmpty()) { continue; }
            for (int level = 1; level <= HIGHEST_LEVEL; level++) {
                if (def.level() != TradeClearDef.ALL_LEVELS && def.level() != level) { continue; }
                List<VillagerTrades.ItemListing> listings = event.getTrades().get(level);
                if (listings != null) { removed += ContentTradeFilter.apply(listings, sells, buys); }
            }
        }
        if (removed > 0) { Summary.info("content_trade_clears." + profession, "Cleared " + removed + " villager trade list(s) from packs"); }
    }

    @Nullable public static ContentTrade listing(TradeDef def) {
        if (!ContentRegistry.available(def.requires(), def.key())) { return null; }
        ItemStack buy = stack(def.key(), def.buy());
        ItemStack sell = stack(def.key(), def.sell());
        if (buy.isEmpty() || sell.isEmpty()) { return null; }
        ItemStack buySecondary = def.buySecondary().isEmpty() ? ItemStack.EMPTY : stack(def.key(), def.buySecondary());
        return new ContentTrade(def, buy, buySecondary, sell);
    }

    private static ItemStack stack(ResourceLocation key, TradeStackDef def) {
        ItemStack stack = ContentStacks.parse(key, def.item(), def.min());
        String written = def.nbt().trim();
        if (stack.isEmpty() || written.isEmpty()) { return stack; }
        try { stack.getOrCreateTag().merge(TagParser.parseTag(written)); }
        catch (CommandSyntaxException wrong) { ContentLog.LOGGER.error("The item nbt '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage()); }
        return stack;
    }

    public static boolean known(TradeDef def) { return known(def.key(), "Trade", def.profession()); }

    private static boolean known(ResourceLocation key, String what, String profession) {
        ResourceLocation named = ResourceLocation.tryParse(profession);
        if (named != null && named.toString().equals(profession) && ForgeRegistries.VILLAGER_PROFESSIONS.containsKey(named)) { return true; }
        ContentLog.LOGGER.error("{} in {} names profession '{}', which is not registered, skipping it", what, key, profession);
        return false;
    }

    private static void checkProfessions() {
        if (professionsChecked) { return; }
        professionsChecked = true;
        for (TradeDef def : TRADES) {
            if (ContentRegistry.available(def.requires(), def.key())) { known(def); }
        }
        for (TradeClearDef def : CLEARS) {
            if (ContentRegistry.available(def.requires(), def.key())) { known(def.key(), "Clear", def.profession()); }
        }
    }

    @Nullable private static Block block(VillagerDef def) {
        Block block = Registered.block(def.jobSite());
        if (block == null) {
            ContentLog.LOGGER.error("Villager profession {} names job site block '{}', which is not registered, skipping the profession", def.key(), def.jobSite());
            return null;
        }
        return block;
    }

    @Nullable private static SoundEvent workSound(VillagerDef def) {
        if (def.workSound().isEmpty()) { return null; }
        SoundEvent sound = ContentSounds.find(def.workSound());
        if (sound == null) { ContentLog.LOGGER.error("Villager profession {} names work sound '{}', which is not registered, leaving it silent", def.key(), def.workSound()); }
        return sound;
    }
}
