package mctmods.resourcedatapackloader.common.affixes;

import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.anvils.AnvilRules;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AffixDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AffixEntry;
import mctmods.resourcedatapackloader.common.pack.definitions.items.GemDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.stacks.StackModifiers;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentAffixes {
    public static final String TAG = "rdplAffix";
    public static final String AFFIXES = "Affixes";
    public static final String SOCKETS = "Sockets";
    public static final String NAME = "Name";
    public static final String GEM = "Gem";
    public static final String META = "GemMeta";
    private static final String ID = "Id";
    private static final String ROLLED = "Rolled";
    private static final String ATTRIBUTE = "Attribute";
    private static final String AMOUNT = "Amount";
    private static final String OPERATION = "Operation";
    private static final String WORN_PREFIX = "rdpl:worn:";
    private static final int COMPOUND = 10;
    private static final int POLL = 20;
    private static final int NO_SOCKET = -1;
    private static final List<String> AFFIX_KEYS = Collections.unmodifiableList(Arrays.asList("item", "affixes", "rolls", "sockets"));
    private static final List<String> RANGE_KEYS = Collections.unmodifiableList(Arrays.asList("min", "max"));
    private static final List<String> ENTRY_KEYS = Collections.unmodifiableList(Arrays.asList("attribute", "slot", "operation", "min", "max", "name", "weight"));
    private static final List<String> GEM_KEYS = Collections.unmodifiableList(Arrays.asList("item", "attribute", "slot", "operation", "name", "amount", "levels"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<AffixDef> DEFS = new ArrayList<>();
    private static final List<GemDef> GEMS = new ArrayList<>();

    private ContentAffixes() {}

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty(); }
        DEFS.clear();
        GEMS.clear();
        if (!Config.data.affixes) { return false; }
        Json.eachObject(PackManager.AFFIXES, "affix file", ContentAffixes::readAffix);
        Json.eachObject(PackManager.GEMS, "gem file", ContentAffixes::readGem);
        if (!DEFS.isEmpty() || !GEMS.isEmpty()) {
            Summary.info("affixes", "Loaded " + DEFS.size() + " affix file(s) and " + GEMS.size() + " gem(s)");
            VanillaClients.clientDrawn("The affix and gem content", "affix and socket names");
        }
        return !DEFS.isEmpty();
    }

    public static boolean sockets() { return !GEMS.isEmpty(); }

    private static void readAffix(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", AFFIX_KEYS);
        String item = Json.text(json, "item", "");
        ItemStack stack = ContentStacks.parse(key, item, 1);
        if (stack.isEmpty()) { return; }
        if (stack.getMaxStackSize() > 1) {
            ContentLog.LOGGER.error("Affix file {} names {}, which stacks, and a stack cannot carry rolled values, skipping it", key, item);
            return;
        }
        List<AffixEntry> entries = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, "affixes", new JsonArray())) {
            AffixEntry entry = element.isJsonObject() ? readEntry(key, element.getAsJsonObject()) : null;
            if (entry != null) { entries.add(entry); }
        }
        if (entries.isEmpty()) {
            ContentLog.LOGGER.error("Affix file {} lists no usable affix, skipping it", key);
            return;
        }
        DEFS.add(new AffixDef(stack, range(json, "rolls", 1), range(json, "sockets", 0), entries));
    }

    @Nullable private static AffixEntry readEntry(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "affixes", ENTRY_KEYS);
        IAttribute attribute = ContentAttributes.find(Json.text(json, "attribute", ""), key);
        List<EntityEquipmentSlot> slots = StackModifiers.slots(key, Json.text(json, "slot", StackModifiers.ANY));
        int operation = StackModifiers.operation(key, json, "Affix", "that affix");
        if (operation < 0) { return null; }
        if (attribute == null || slots == null) { return null; }
        double min = number(json, "min", 0.0D);
        double max = Math.max(min, number(json, "max", min));
        return new AffixEntry(Json.text(json, "name", ""), attribute, min, max, operation, slots, Json.atLeast(json, "weight", 1, 1));
    }

    private static void readGem(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", GEM_KEYS);
        String item = Json.text(json, "item", "");
        ItemStack stack = ContentStacks.parse(key, item, 1);
        IAttribute attribute = ContentAttributes.find(Json.text(json, "attribute", ""), key);
        List<EntityEquipmentSlot> slots = StackModifiers.slots(key, Json.text(json, "slot", StackModifiers.ANY));
        int operation = StackModifiers.operation(key, json, "Gem", "it");
        if (operation < 0) { return; }
        if (stack.isEmpty() || attribute == null || slots == null) { return; }
        GEMS.add(new GemDef(stack, Json.text(json, "name", ""), attribute, number(json, "amount", 0.0D), operation, slots, Json.atLeast(json, "levels", 1, 1)));
    }

    private static double number(JsonObject json, String member, double fallback) { return json.has(member) ? Json.asDouble(json.get(member), member, fallback) : fallback; }

    private static int[] range(JsonObject json, String member, int fallback) {
        JsonObject held = Json.object(json, member);
        Json.unknownKeys(held, member, RANGE_KEYS);
        int min = Json.atLeast(held, "min", fallback, 0);
        return new int[] {min, Math.max(min, Json.getInt(held, "max", min))};
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player == null || player.world == null || player.world.isRemote || player.ticksExisted % POLL != 0 || DEFS.isEmpty()) { return; }
        roll(player.inventory.mainInventory, player.getRNG());
        roll(player.inventory.armorInventory, player.getRNG());
        roll(player.inventory.offHandInventory, player.getRNG());
        roll(Worn.baubles(player), player.getRNG());
    }

    public static void syncWorn(EntityPlayer player, List<ItemStack> baubles) {
        if (DEFS.isEmpty() && GEMS.isEmpty()) { return; }
        Set<UUID> wanted = new HashSet<>();
        for (int at = 0; at < baubles.size(); at++) {
            NBTTagCompound mark = baubles.get(at).getSubCompound(TAG);
            if (mark == null) { continue; }
            applyWorn(player, mark.getTagList(AFFIXES, COMPOUND), "affix", at, wanted);
            applyWorn(player, mark.getTagList(SOCKETS, COMPOUND), "socket", at, wanted);
        }
        for (IAttributeInstance instance : player.getAttributeMap().getAllAttributes()) {
            for (AttributeModifier modifier : new ArrayList<>(instance.getModifiers())) {
                if (!modifier.getName().startsWith(WORN_PREFIX) || wanted.contains(modifier.getID())) { continue; }
                instance.removeModifier(modifier);
                if (instance.getAttribute() == SharedMonsterAttributes.MAX_HEALTH && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
            }
        }
    }

    private static void applyWorn(EntityPlayer player, NBTTagList held, String kind, int worn, Set<UUID> wanted) {
        for (int at = 0; at < held.tagCount(); at++) {
            NBTTagCompound entry = held.getCompoundTagAt(at);
            IAttributeInstance instance = entry.hasKey(ATTRIBUTE) ? player.getAttributeMap().getAttributeInstanceByName(entry.getString(ATTRIBUTE)) : null;
            if (instance == null) { continue; }
            String name = WORN_PREFIX + kind + ":" + worn + ":" + at;
            UUID id = UUID.nameUUIDFromBytes((name + ":" + entry.getString(ATTRIBUTE)).getBytes(StandardCharsets.UTF_8));
            wanted.add(id);
            if (instance.getModifier(id) == null) { instance.applyModifier(new AttributeModifier(id, name, entry.getDouble(AMOUNT), entry.getInteger(OPERATION)).setSaved(false)); }
        }
    }

    private static void remember(NBTTagCompound held, IAttribute attribute, double amount, int operation) {
        held.setString(ATTRIBUTE, attribute.getName());
        held.setDouble(AMOUNT, amount);
        held.setInteger(OPERATION, operation);
    }

    private static void roll(List<ItemStack> stacks, Random random) {
        for (ItemStack stack : stacks) {
            if (stack.isEmpty() || stack.getSubCompound(TAG) != null) { continue; }
            for (AffixDef def : DEFS) {
                if (!ContentStacks.matches(stack, def.item.getItem(), def.item.getMetadata())) { continue; }
                rollOn(stack, def, random);
                break;
            }
        }
    }

    private static void rollOn(ItemStack stack, AffixDef def, Random random) {
        List<AffixEntry> pool = new ArrayList<>(def.affixes);
        int rolls = Math.min(pool.size(), def.minRolls + random.nextInt(def.maxRolls - def.minRolls + 1));
        int sockets = def.minSockets + random.nextInt(def.maxSockets - def.minSockets + 1);
        NBTTagList chosen = new NBTTagList();
        for (int at = 0; at < rolls; at++) {
            AffixEntry entry = pick(pool, random);
            pool.remove(entry);
            String id = "rdpl_affix_" + at;
            double amount = Math.round((entry.min + random.nextDouble() * (entry.max - entry.min)) * 100.0D) / 100.0D;
            StackModifiers.add(stack, id, entry.attribute, amount, entry.operation, entry.slots, "rdpl:affix:" + at);
            NBTTagCompound held = new NBTTagCompound();
            held.setString(NAME, entry.name);
            held.setString(ID, id);
            if (entry.slots.isEmpty()) { remember(held, entry.attribute, amount, entry.operation); }
            chosen.appendTag(held);
        }
        NBTTagList open = new NBTTagList();
        for (int at = 0; at < sockets; at++) {
            NBTTagCompound held = new NBTTagCompound();
            held.setString(GEM, "");
            held.setString(NAME, "");
            open.appendTag(held);
        }
        NBTTagCompound mark = new NBTTagCompound();
        mark.setBoolean(ROLLED, true);
        mark.setTag(AFFIXES, chosen);
        mark.setTag(SOCKETS, open);
        stack.setTagInfo(TAG, mark);
        ContentLog.LOGGER.info("Rolled {} affix(es) and {} socket(s) on {}", rolls, sockets, stack);
    }

    private static AffixEntry pick(List<AffixEntry> pool, Random random) {
        return WeightedPicks.raw(pool, entry -> entry.weight, random, pool.get(pool.size() - 1));
    }

    @Nullable private static GemDef gemOf(ItemStack right) {
        for (GemDef gem : GEMS) {
            if (ContentStacks.matches(right, gem.item.getItem(), gem.item.getMetadata())) { return gem; }
        }
        return null;
    }

    public static boolean socket(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        if (GEMS.isEmpty() || left.isEmpty() || right.isEmpty()) { return false; }
        NBTTagCompound mark = left.getSubCompound(TAG);
        GemDef gem = mark == null ? null : gemOf(right);
        if (gem == null) { return false; }
        int open = emptySocket(mark.getTagList(SOCKETS, COMPOUND));
        if (open == NO_SOCKET) { return false; }
        ItemStack output = left.copy();
        NBTTagCompound filled = mark.copy();
        NBTTagCompound socket = filled.getTagList(SOCKETS, COMPOUND).getCompoundTagAt(open);
        socket.setString(GEM, String.valueOf(right.getItem().getRegistryName()));
        socket.setString(NAME, gem.name);
        if (gem.name.isEmpty()) { socket.setInteger(META, right.getMetadata()); }
        if (gem.slots.isEmpty()) { remember(socket, gem.attribute, gem.amount, gem.operation); }
        output.setTagInfo(TAG, filled);
        StackModifiers.add(output, "rdpl_socket_" + open, gem.attribute, gem.amount, gem.operation, gem.slots, "rdpl:socket:" + open);
        EntityPlayer worker = AnvilRules.worker();
        int cap = AnvilCosts.cap(worker != null && worker.world.isRemote);
        AnvilRules.offer(event, output, MathHelper.clamp(gem.levels, 1, Math.max(1, cap - 1)), 1);
        return true;
    }

    private static int emptySocket(NBTTagList sockets) {
        for (int at = 0; at < sockets.tagCount(); at++) {
            if (sockets.getCompoundTagAt(at).getString(GEM).isEmpty()) { return at; }
        }
        return NO_SOCKET;
    }
}
