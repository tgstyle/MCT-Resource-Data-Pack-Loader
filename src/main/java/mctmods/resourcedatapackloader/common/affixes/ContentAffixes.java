package mctmods.resourcedatapackloader.common.affixes;

import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AffixDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AffixEntry;
import mctmods.resourcedatapackloader.common.pack.definitions.items.GemDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.stacks.StackModifiers;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentAffixes {
    public static final String TAG = "rdplAffix";
    public static final String AFFIXES = "Affixes";
    public static final String SOCKETS = "Sockets";
    public static final String NAME = "Name";
    public static final String GEM = "Gem";
    private static final String ID = "Id";
    private static final String ROLLED = "Rolled";
    private static final String AFFIX_KIND = "affix";
    private static final String SOCKET_KIND = "socket";
    private static final String ATTRIBUTE = "Attribute";
    private static final String AMOUNT = "Amount";
    private static final String OPERATION = "Operation";
    private static final String WORN_PREFIX = "worn/";
    private static final List<EquipmentSlot> CARRIED = List.of(EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET);
    private static final int POLL = 20;
    private static final int NO_SOCKET = -1;
    private static final List<String> AFFIX_KEYS = List.of("item", "affixes", "rolls", "sockets");
    private static final List<String> RANGE_KEYS = List.of("min", "max");
    private static final List<String> ENTRY_KEYS = List.of("attribute", "slot", "operation", "min", "max", "name", "weight");
    private static final List<String> GEM_KEYS = List.of("item", "attribute", "slot", "operation", "name", "amount", "levels");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<AffixDef> DEFS = new ArrayList<>();
    private static final List<GemDef> GEMS = new ArrayList<>();

    private ContentAffixes() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        GEMS.clear();
        if (Config.data.affixesOff()) { return; }
        Json.eachObject(PackManager.AFFIXES, "affix file", ContentAffixes::readAffix);
        Json.eachObject(PackManager.GEMS, "gem file", ContentAffixes::readGem);
        if (!DEFS.isEmpty() || !GEMS.isEmpty()) {
            Summary.info("affixes", "Loaded " + DEFS.size() + " affix file(s) and " + GEMS.size() + " gem(s)");
            VanillaClients.clientDrawn("The affix and gem content", "affix and socket names");
        }
    }

    private static void readAffix(Identifier key, JsonObject json) {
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
        int[] rolls = range(json, "rolls", 1);
        int[] sockets = range(json, "sockets", 0);
        DEFS.add(new AffixDef(stack, rolls[0], rolls[1], sockets[0], sockets[1], entries));
    }

    @Nullable private static AffixEntry readEntry(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "affixes", ENTRY_KEYS);
        Holder<Attribute> attribute = ContentAttributes.find(Json.text(json, "attribute", ""), key);
        List<EquipmentSlot> slots = StackModifiers.slots(key, Json.text(json, "slot", StackModifiers.ANY));
        int operation = StackModifiers.operation(key, json, "Affix", "that affix");
        if (operation < 0) { return null; }
        if (attribute == null || slots == null) { return null; }
        double min = number(json, "min", 0.0D);
        double max = Math.max(min, number(json, "max", min));
        return new AffixEntry(Json.text(json, "name", ""), attribute, min, max, operation, slots, Json.atLeast(json, "weight", 1, 1));
    }

    private static void readGem(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", GEM_KEYS);
        String item = Json.text(json, "item", "");
        ItemStack stack = ContentStacks.parse(key, item, 1);
        Holder<Attribute> attribute = ContentAttributes.find(Json.text(json, "attribute", ""), key);
        List<EquipmentSlot> slots = StackModifiers.slots(key, Json.text(json, "slot", StackModifiers.ANY));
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

    @Nullable public static CompoundTag mark(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? null : data.copyTag().getCompound(TAG).orElse(null);
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.tickCount % POLL != 0 || DEFS.isEmpty()) { return; }
        roll(player.getInventory().getNonEquipmentItems(), player.getRandom());
        for (EquipmentSlot slot : CARRIED) { roll(List.of(player.getItemBySlot(slot)), player.getRandom()); }
        roll(ContentCurios.worn(player, stack -> !stack.isEmpty()), player.getRandom());
    }

    public static void syncWorn(Player player, List<ItemStack> worn) {
        if (DEFS.isEmpty() && GEMS.isEmpty()) { return; }
        Set<Identifier> wanted = new HashSet<>();
        for (int at = 0; at < worn.size(); at++) {
            CompoundTag mark = mark(worn.get(at));
            if (mark == null) { continue; }
            applyWorn(player, mark.getListOrEmpty(AFFIXES), AFFIX_KIND, at, wanted);
            applyWorn(player, mark.getListOrEmpty(SOCKETS), SOCKET_KIND, at, wanted);
        }
        BuiltInRegistries.ATTRIBUTE.listElements().forEach(attribute -> {
            AttributeInstance instance = player.getAttribute(attribute);
            if (instance == null) { return; }
            for (AttributeModifier modifier : List.copyOf(instance.getModifiers())) {
                if (!modifier.id().getPath().startsWith(WORN_PREFIX) || wanted.contains(modifier.id())) { continue; }
                instance.removeModifier(modifier);
                if (attribute.is(Attributes.MAX_HEALTH) && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
            }
        });
    }

    private static void applyWorn(Player player, ListTag held, String kind, int worn, Set<Identifier> wanted) {
        for (int at = 0; at < held.size(); at++) {
            CompoundTag entry = held.getCompoundOrEmpty(at);
            Holder<Attribute> attribute = entry.contains(ATTRIBUTE) ? ContentAttributes.lookup(entry.getStringOr(ATTRIBUTE, "")) : null;
            AttributeInstance instance = attribute == null ? null : player.getAttribute(attribute);
            if (instance == null) { continue; }
            Identifier id = Identifier.fromNamespaceAndPath("rdpl", WORN_PREFIX + kind + "/" + worn + "/" + at + "/" + entry.getStringOr(ATTRIBUTE, "").replace(':', '/'));
            wanted.add(id);
            if (instance.getModifier(id) == null) { instance.addTransientModifier(new AttributeModifier(id, entry.getDoubleOr(AMOUNT, 0.0D), AttributeModifier.Operation.BY_ID.apply(entry.getIntOr(OPERATION, 0)))); }
        }
    }

    private static void remember(CompoundTag held, Holder<Attribute> attribute, double amount, int operation) {
        held.putString(ATTRIBUTE, attribute.unwrapKey().map(found -> found.identifier().toString()).orElse(""));
        held.putDouble(AMOUNT, amount);
        held.putInt(OPERATION, operation);
    }

    private static void roll(List<ItemStack> stacks, RandomSource random) {
        for (ItemStack stack : stacks) {
            if (stack.isEmpty() || mark(stack) != null) { continue; }
            for (AffixDef def : DEFS) {
                if (!ContentStacks.matches(stack, def.item())) { continue; }
                rollOn(stack, def, random);
                break;
            }
        }
    }

    private static void rollOn(ItemStack stack, AffixDef def, RandomSource random) {
        List<AffixEntry> pool = new ArrayList<>(def.affixes());
        int rolls = Math.min(pool.size(), def.minRolls() + random.nextInt(def.maxRolls() - def.minRolls() + 1));
        int sockets = def.minSockets() + random.nextInt(def.maxSockets() - def.minSockets() + 1);
        ListTag chosen = new ListTag();
        for (int at = 0; at < rolls; at++) {
            AffixEntry entry = pick(pool, random);
            pool.remove(entry);
            double amount = Math.round((entry.min() + random.nextDouble() * (entry.max() - entry.min())) * 100.0D) / 100.0D;
            StackModifiers.add(stack, AFFIX_KIND, at, entry.attribute(), amount, entry.operation(), entry.slots());
            CompoundTag held = new CompoundTag();
            held.putString(NAME, entry.name());
            held.putString(ID, AFFIX_KIND + "/" + at);
            if (entry.slots().isEmpty()) { remember(held, entry.attribute(), amount, entry.operation()); }
            chosen.add(held);
        }
        ListTag open = new ListTag();
        for (int at = 0; at < sockets; at++) {
            CompoundTag held = new CompoundTag();
            held.putString(GEM, "");
            held.putString(NAME, "");
            open.add(held);
        }
        CompoundTag mark = new CompoundTag();
        mark.putBoolean(ROLLED, true);
        mark.put(AFFIXES, chosen);
        mark.put(SOCKETS, open);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put(TAG, mark));
        ContentLog.LOGGER.info("Rolled {} affix(es) and {} socket(s) on {}", rolls, sockets, stack);
    }

    private static AffixEntry pick(List<AffixEntry> pool, RandomSource random) {
        return WeightedPicks.raw(pool, AffixEntry::weight, random, pool.getLast());
    }

    @Nullable private static GemDef gemOf(ItemStack right) {
        for (GemDef gem : GEMS) {
            if (ContentStacks.matches(right, gem.item())) { return gem; }
        }
        return null;
    }

    public static boolean socket(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        if (GEMS.isEmpty() || left.isEmpty() || right.isEmpty()) { return false; }
        CompoundTag mark = mark(left);
        GemDef gem = mark == null ? null : gemOf(right);
        if (gem == null) { return false; }
        int open = emptySocket(mark.getListOrEmpty(SOCKETS));
        if (open == NO_SOCKET) { return false; }
        ItemStack output = left.copy();
        CompoundTag filled = mark.copy();
        CompoundTag socket = filled.getListOrEmpty(SOCKETS).getCompoundOrEmpty(open);
        socket.putString(GEM, ContentStacks.id(right.getItem()));
        socket.putString(NAME, gem.name());
        if (gem.slots().isEmpty()) { remember(socket, gem.attribute(), gem.amount(), gem.operation()); }
        CustomData.update(DataComponents.CUSTOM_DATA, output, tag -> tag.put(TAG, filled));
        StackModifiers.add(output, SOCKET_KIND, open, gem.attribute(), gem.amount(), gem.operation(), gem.slots());
        int cap = AnvilCosts.cap(event.getPlayer().level().isClientSide());
        event.setOutput(output);
        event.setXpCost(Mth.clamp(gem.levels(), 1, Math.max(1, cap - 1)));
        event.setMaterialCost(1);
        return true;
    }

    private static int emptySocket(ListTag sockets) {
        for (int at = 0; at < sockets.size(); at++) {
            if (sockets.getCompoundOrEmpty(at).getStringOr(GEM, "").isEmpty()) { return at; }
        }
        return NO_SOCKET;
    }
}
