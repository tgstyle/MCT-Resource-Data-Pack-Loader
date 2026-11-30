package mctmods.resourcedatapackloader.common.hearts;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.HeartReward;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.HeartsDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentHearts {
    public static final int[] DEFAULT_COLORS = {0xE8C33A, 0x3AA8E8, 0x5FD35F, 0xB05FE8};
    private static final String SECTION = "rdplHearts";
    private static final String NAME = "RDPL hearts";
    private static final String ROUNDS = "rdpl:heartrounds";
    private static final UUID ID = UUID.nameUUIDFromBytes("rdpl:hearts".getBytes(StandardCharsets.UTF_8));
    private static final int POLL = 100;
    private static final String CHAT = "chat";
    private static final List<HeartReward> REWARDS = new ArrayList<>();
    private static final Map<String, ResourceLocation> OWNERS = new LinkedHashMap<>();
    private static final Map<UUID, Set<String>> MET = PlayerLogout.track(new HashMap<>());
    private static float start = HeartsDef.VANILLA;
    @Nullable private static Float cap;
    private static float floor = 0.5F;
    private static boolean keep = true;
    private static boolean keepRound = true;
    private static boolean debt;
    private static boolean kills;
    private static boolean scale;
    private static String style = "bar";
    private static String sound = "";
    private static String particle = "";
    private static String lossSound = "";
    private static String lossParticle = "";
    private static int[] colors = DEFAULT_COLORS;
    private static boolean polled;

    private ContentHearts() {}

    public static void load() {
        REWARDS.clear();
        OWNERS.clear();
        MET.clear();
        start = HeartsDef.VANILLA;
        cap = null;
        floor = 0.5F;
        keep = true;
        keepRound = true;
        debt = false;
        kills = false;
        scale = false;
        style = "bar";
        sound = "";
        particle = "";
        lossSound = "";
        lossParticle = "";
        colors = DEFAULT_COLORS;
        Json.eachObject(PackManager.HEARTS, "hearts file", ContentHearts::read);
        Float least = cap;
        if (least != null && least < start) {
            ContentLog.LOGGER.error("Hearts cap {} is below startHearts {}, so there is no cap", least, start);
            cap = null;
            least = null;
        }
        if (least != null && floor > least) {
            ContentLog.LOGGER.error("Hearts floor {} is above cap {}, so the floor is 0.5", floor, least);
            floor = 0.5F;
        }
        polled = false;
        int losses = 0;
        for (HeartReward reward : REWARDS) {
            polled |= reward.trigger == HeartReward.Trigger.CONDITION;
            if (reward.loss) { losses++; }
        }
        if (!REWARDS.isEmpty() || start != HeartsDef.VANILLA) { Summary.info("hearts", "Loaded " + (REWARDS.size() - losses) + " hearts reward(s), starting at " + start + " heart(s)" + (losses > 0 ? ", with " + losses + " way(s) to lose them" : "")); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        HeartsDef def = HeartsDef.parse(key, json);
        take("startHearts", key, def.startHearts, value -> start = value);
        take("cap", key, def.cap, value -> cap = value);
        take("floor", key, def.floor, value -> floor = value);
        take("keepOnDeath", key, def.keepOnDeath, value -> keep = value);
        take("keepOnRound", key, def.keepOnRound, value -> keepRound = value);
        take("floorDebt", key, def.floorDebt, value -> debt = value);
        take("floorKills", key, def.floorKills, value -> kills = value);
        take("lossHealth", key, def.lossHealth, value -> scale = "scale".equals(value));
        take("style", key, def.style, value -> style = value);
        take("sound", key, def.sound, value -> sound = value);
        take("particle", key, def.particle, value -> particle = value);
        take("lossSound", key, def.lossSound, value -> lossSound = value);
        take("lossParticle", key, def.lossParticle, value -> lossParticle = value);
        take("heartColors", key, def.colors, value -> {
            colors = value;
            VanillaClients.clientDrawn("Hearts file " + key, "heartColors");
        });
        for (HeartReward reward : def.rewards) {
            if (ContentRegistry.available(reward.requires, key)) { REWARDS.add(reward); }
        }
        for (HeartReward reward : def.losses) {
            if (ContentRegistry.available(reward.requires, key)) { REWARDS.add(reward); }
        }
    }

    private static <T> void take(String name, ResourceLocation key, @Nullable T value, Consumer<T> set) {
        if (value == null) { return; }
        LastWins.claim(OWNERS, "Hearts setting", name, key);
        set.accept(value);
    }

    public static int[] colors() { return colors.clone(); }

    public static void refresh(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { sync(player); }
    }

    public static void forgetAll(MinecraftServer server) {
        if (keepRound) { return; }
        int count = GateStorage.tallyGlobally(server, ROUNDS);
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            forget(player);
            apply(player, true);
            GateStorage.noteFor(player, ROUNDS, count);
        }
    }

    public static void reset(ServerPlayer player) {
        forget(player);
        apply(player, true);
    }

    private static void forgetMissed(ServerPlayer player) {
        MinecraftServer server = player.getServer();
        if (server == null) { return; }
        int count = GateStorage.countGlobally(server, ROUNDS);
        if (count <= 0 || GateStorage.notedFor(player, ROUNDS) >= count) { return; }
        GateStorage.noteFor(player, ROUNDS, count);
        forget(player);
    }

    private static void sync(ServerPlayer player) {
        catchUp(player);
        apply(player, REWARDS.stream().noneMatch(r -> r.whileMet));
        RDPLNetwork.sendHeartColors(player);
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        forgetMissed(player);
        sync(player);
    }

    public static void onClone(PlayerEvent.Clone event) {
        if (!(event.getEntity() instanceof ServerPlayer next)) { return; }
        if (event.isWasDeath()) {
            if (!keep) { forget(next); }
            clearLosses(next);
        }
        apply(next, true);
        if (!event.isWasDeath()) { next.setHealth(Math.min(event.getOriginal().getHealth(), next.getMaxHealth())); }
    }

    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { if (!event.isEndConquered()) { event.getEntity().setHealth(event.getEntity().getMaxHealth()); } }

    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        ResourceLocation earned = event.getAdvancement().getId();
        for (HeartReward reward : REWARDS) {
            if (reward.trigger == HeartReward.Trigger.ADVANCEMENT && earned.equals(reward.advancement)) { grant(player, reward); }
        }
    }

    public static void onDeath(LivingDeathEvent event) {
        if (event.isCanceled() || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        for (HeartReward reward : REWARDS) {
            if (reward.trigger == HeartReward.Trigger.DEATH && reward.diedTo(player, event.getSource())) { grant(player, reward); }
        }
    }

    public static void onFinish(LivingEntityUseItemEvent.Finish event) {
        if (REWARDS.isEmpty() || !(event.getEntity() instanceof ServerPlayer player) || !event.getItem().isEdible()) { return; }
        for (HeartReward reward : REWARDS) {
            if (reward.trigger == HeartReward.Trigger.FOODS && mark(player, reward, event.getItem())) {
                grant(player, reward);
                if (reward.limit > 1) { PlayerPersisted.section(player, SECTION).remove(reward.eatenKey); }
            }
        }
    }

    public static void onTick(TickEvent.PlayerTickEvent event) {
        if (!polled || event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % POLL != 0) { return; }
        Set<String> met = MET.computeIfAbsent(player.getUUID(), id -> new HashSet<>());
        for (HeartReward reward : REWARDS) {
            if (reward.trigger != HeartReward.Trigger.CONDITION) { continue; }
            if (reward.invert && !reward.whileMet && reward.standing.unreadable(player)) {
                met.add(reward.key);
                continue;
            }
            if (!reward.met(player)) {
                if (met.remove(reward.key) && reward.whileMet) { apply(player, false); }
            }
            else if (!met.contains(reward.key)) {
                double before = hearts(player);
                met.add(reward.key);
                if (!reward.whileMet || hearts(player) != before) { grant(player, reward); }
            }
        }
    }

    public static void onMeal(ServerPlayer player, int distinctBefore, int distinctAfter, int everBefore, int everAfter) {
        for (HeartReward reward : REWARDS) {
            if (reward.trigger != HeartReward.Trigger.DIET) { continue; }
            int before = reward.lifetime ? everBefore : distinctBefore;
            int after = reward.lifetime ? everAfter : distinctAfter;
            if (before < reward.diet && after >= reward.diet) { grant(player, reward); }
        }
    }

    private static boolean mark(ServerPlayer player, HeartReward reward, ItemStack eaten) {
        CompoundTag section = PlayerPersisted.section(player, SECTION);
        Set<String> marked = marked(section, reward);
        boolean changed = false;
        for (int i = 0; i < reward.foods.size(); i++) {
            if (reward.matches.get(i).matches(eaten) && marked.add(reward.foods.get(i))) { changed = true; }
        }
        if (!changed) { return false; }
        ListTag written = new ListTag();
        for (String entry : marked) { written.add(StringTag.valueOf(entry)); }
        section.put(reward.eatenKey, written);
        return marked.size() >= reward.need;
    }

    private static Set<String> marked(CompoundTag section, HeartReward reward) {
        ListTag stored = section.getList(reward.eatenKey, Tag.TAG_STRING);
        Set<String> marked = new LinkedHashSet<>();
        for (int i = 0; i < stored.size(); i++) { marked.add(stored.getString(i)); }
        return marked;
    }

    private static void forget(Player player) {
        CompoundTag section = PlayerPersisted.read(player, SECTION);
        for (String name : new ArrayList<>(section.getAllKeys())) {
            if (name.startsWith(HeartReward.LOST) || name.startsWith(HeartReward.EATEN + HeartReward.LOST)) { continue; }
            if (name.startsWith(HeartReward.EATEN)) { section.remove(name); }
            else { section.putInt(name, 0); }
        }
    }

    private static void clearLosses(Player player) {
        CompoundTag section = PlayerPersisted.read(player, SECTION);
        for (HeartReward reward : REWARDS) {
            if (reward.clearFoodsOnDeath) { section.remove(reward.eatenKey); }
            if (!reward.clearOnDeath) { continue; }
            if (section.contains(reward.key)) { section.putInt(reward.key, 0); }
            section.remove(reward.eatenKey);
        }
    }

    private static void catchUp(ServerPlayer player) {
        Set<String> met = MET.computeIfAbsent(player.getUUID(), id -> new HashSet<>());
        for (HeartReward reward : REWARDS) {
            CompoundTag section = PlayerPersisted.read(player, SECTION);
            boolean absent = !section.contains(reward.key);
            boolean reached;
            switch (reward.trigger) {
                case ADVANCEMENT: reached = done(player, reward.advancement); break;
                case DIET: reached = (reward.lifetime ? ContentDiet.eatenEver(player) : ContentDiet.distinct(player)) >= reward.diet; break;
                case FOODS: reached = marked(section, reward).size() >= reward.need; break;
                case DEATH: reached = false; break;
                default:
                    reached = reward.met(player);
                    if (reached) { met.add(reward.key); }
                    else { met.remove(reward.key); }
                    break;
            }
            if (absent && reached && !reward.invert && !reward.whileMet && !reward.refused(player)) { award(player, reward); }
        }
    }

    private static boolean done(ServerPlayer player, @Nullable ResourceLocation id) {
        MinecraftServer server = player.getServer();
        Advancement advancement = server == null || id == null ? null : server.getAdvancements().getAdvancement(id);
        return advancement != null && player.getAdvancements().getOrStartProgress(advancement).isDone();
    }

    private static boolean award(ServerPlayer player, HeartReward reward) {
        CompoundTag section = PlayerPersisted.section(player, SECTION);
        int held = section.getInt(reward.key);
        if (held >= reward.limit) { return false; }
        if (reward.loss && !debt && hearts(player) <= floor) {
            section.putInt(reward.key, held);
            return false;
        }
        section.putInt(reward.key, held + 1);
        return true;
    }

    private static boolean fatal(ServerPlayer player, HeartReward reward) {
        return kills && reward.loss && !reward.whileMet && reward.trigger != HeartReward.Trigger.DEATH
            && PlayerPersisted.read(player, SECTION).getInt(reward.key) < reward.limit
            && hearts(player) - reward.hearts < floor;
    }

    public static boolean grantById(ServerPlayer player, String id) {
        for (HeartReward reward : REWARDS) {
            if (!reward.whileMet && (reward.id.equals(id) || reward.key.equals(id))) { return give(player, reward); }
        }
        return false;
    }

    private static void grant(ServerPlayer player, HeartReward reward) {
        if (reward.trigger == HeartReward.Trigger.CONDITION || !reward.refused(player)) { give(player, reward); }
    }

    private static boolean give(ServerPlayer player, HeartReward reward) {
        boolean fatal = fatal(player, reward);
        if (!reward.whileMet && !award(player, reward)) {
            if (fatal) { player.kill(); }
            return false;
        }
        apply(player, true);
        if (!reward.message.isEmpty()) { player.displayClientMessage(Component.literal(Lang.tr(player, reward.message)), !CHAT.equals(style)); }
        String heardName = reward.loss ? lossSound : sound;
        String shownName = reward.loss ? lossParticle : particle;
        SoundEvent heard = heardName.isEmpty() ? null : Registered.find(ForgeRegistries.SOUND_EVENTS, ResourceLocation.tryParse(heardName));
        if (heard != null) { player.level().playSound(null, player.getX(), player.getY(), player.getZ(), heard, SoundSource.PLAYERS, 1.0F, 1.0F); }
        if (!shownName.isEmpty() && ForgeRegistries.PARTICLE_TYPES.getValue(ResourceLocation.tryParse(shownName)) instanceof SimpleParticleType shown) { ((ServerLevel) player.level()).sendParticles(shown, player.getX(), player.getY() + 1.0D, player.getZ(), 8, 0.4D, 0.5D, 0.4D, 0.0D); }
        CardEvents.heartsChanged(player, reward.id, reward.loss);
        if (fatal) { player.kill(); }
        return true;
    }

    public static double hearts(Player player) {
        CompoundTag section = PlayerPersisted.read(player, SECTION);
        Set<String> met = MET.get(player.getUUID());
        double earned = start;
        double lost = 0.0D;
        for (HeartReward reward : REWARDS) {
            if (!reward.loss) { earned += section.getInt(reward.key) * (double) reward.hearts; }
            else if (reward.whileMet) { lost += met != null && met.contains(reward.key) ? reward.hearts : 0.0D; }
            else { lost += section.getInt(reward.key) * (double) reward.hearts; }
        }
        Float least = cap;
        if (least != null) { earned = Math.min(least, earned); }
        return Math.max(Math.min(floor, earned), earned - lost);
    }

    private static double extra(Player player) { return 2.0D * (hearts(player) - HeartsDef.VANILLA); }

    private static void apply(Player player, boolean lift) {
        AttributeInstance max = player.getAttribute(Attributes.MAX_HEALTH);
        if (max == null) { return; }
        double amount = extra(player);
        AttributeModifier held = max.getModifier(ID);
        if (held == null ? amount == 0.0D : held.getAmount() == amount) { return; }
        float oldMax = player.getMaxHealth();
        if (held != null) { max.removeModifier(ID); }
        if (amount != 0.0D) { max.addPermanentModifier(new AttributeModifier(ID, NAME, amount, AttributeModifier.Operation.ADDITION)); }
        float newMax = player.getMaxHealth();
        float health = player.getHealth();
        if (lift && newMax > oldMax || scale && newMax < oldMax) { player.setHealth(health * newMax / oldMax); }
        else if (health > newMax) { player.setHealth(newMax); }
    }
}
