package mctmods.resourcedatapackloader.common.anvils;

import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.entities.ai.MobGriefing;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentMobExperience;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AnvilDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemNeeds;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.common.recipes.SwapEntry;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.ItemUseGate;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

public final class ContentAnvils {
    private static final Map<ItemStack, AnvilDef> OFFERED = Collections.synchronizedMap(new WeakHashMap<>());
    private static final String TOO_EXPENSIVE = "tooExpensive";
    private static final int TOLD_EVERY = 40;
    private static final float BREAK_CHANCE = 0.12F;
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean unselected;
    private static final List<AnvilDef> DEFS = new ArrayList<>();
    private static final int MOST_LEVEL = 255;
    private static final Map<AnvilDef, List<ItemMatch>> ITEMS = new IdentityHashMap<>();
    private static final Map<AnvilDef, List<ItemMatch>> WITH = new IdentityHashMap<>();
    private static final Map<AnvilDef, ItemStack> RESULTS = Collections.synchronizedMap(new IdentityHashMap<>());
    private static final Set<String> UNKNOWN = new HashSet<>();
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);
    private static final List<String> ANVIL_KEYS = anvilKeys();
    private static final List<String> STACK_KEYS = List.of("item", "count");

    private ContentAnvils() {}

    private static List<String> anvilKeys() {
        List<String> keys = new ArrayList<>(List.of("requires", "match", "repairWith", "repairPerUnit", "repairCost", "combineCost", "bookCost", "penalty", "repair", "combine", TOO_EXPENSIVE, "item", "with", "result", "levels", "enchantments", "grants", "locks"));
        keys.addAll(ContentParserItemNeeds.GATE_KEYS);
        return List.copyOf(keys);
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        ITEMS.clear();
        WITH.clear();
        RESULTS.clear();
        UNKNOWN.clear();
        unselected = true;
        AnvilCosts.resetAnvil();
        AnvilRules.reset();
        if (Config.data.anvilsOff()) { return; }
        Json.eachFile(PackManager.ANVILS, "anvil file", (key, contents) -> {
            JsonObject json = Json.object(key, contents, "anvil work");
            if (json != null) { Json.unknownKeys(json, "the top level", ANVIL_KEYS); }
            if (json == null || !ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
            if (AnvilRules.names(json)) {
                AnvilRules.read(key, json);
                return;
            }
            if (settings(key, json) && !json.has("item")) { return; }
            AnvilDef def = read(key, json);
            if (def == null) { return; }
            List<ItemMatch> stack = matches(key, def.item());
            List<ItemMatch> with = matches(key, def.with());
            if (stack.isEmpty() || with.isEmpty()) { return; }
            if (!def.result().isEmpty() && ContentStacks.find(key, resultItem(def.result())) == null) { return; }
            DEFS.add(def);
            ITEMS.put(def, stack);
            WITH.put(def, with);
        });
        if (!DEFS.isEmpty()) { Summary.info("anvils", "Loaded " + DEFS.size() + " piece(s) of anvil work"); }
        if (AnvilRules.count() > 0) { Summary.info("anvils", "Loaded " + AnvilRules.count() + " anvil rule(s)"); }
        if (AnvilCosts.servedCap() != AnvilCosts.VANILLA_CAP) { Summary.info("anvils", "Anvil work costing " + AnvilCosts.servedCap() + " level(s) or more is too expensive"); }
    }

    public static void select() { select(ContentStacks.registries()); }

    public static void selectOnClient(HolderLookup.Provider registries) {
        RecipeSwaps.clientTags();
        select(registries);
    }

    private static void select(HolderLookup.Provider registries) {
        if (!unselected) { return; }
        unselected = false;
        RecipeRemovals.reload();
        removeSelected();
        swapSelected(registries);
    }

    private static List<ItemStack> inputsOf(AnvilDef def) {
        List<ItemStack> inputs = new ArrayList<>(lefts(def));
        inputs.addAll(rights(def));
        return inputs;
    }

    private static List<ItemStack> outputsOf(AnvilDef def) {
        ItemStack result = resolved(def);
        return result == null || result.isEmpty() ? List.of() : List.of(result);
    }

    private static void removeSelected() {
        int before = DEFS.size();
        DEFS.removeIf(def -> RecipeRemovals.removesNamed(RecipeSelector.ANVIL, inputsOf(def), outputsOf(def)));
        if (DEFS.size() < before) { Summary.info("recipes.removed.anvil", "Removed " + (before - DEFS.size()) + " piece(s) of anvil work"); }
    }

    private static void swapSelected(HolderLookup.Provider registries) {
        int swapped = 0;
        for (SwapEntry entry : SwapEntry.naming(RecipeSelector.ANVIL)) {
            for (AnvilDef def : DEFS) {
                List<ItemStack> outputs = outputsOf(def);
                if (!entry.reaches(RecipeSelector.ANVIL, inputsOf(def), outputs)) { continue; }
                List<ItemMatch> item = ITEMS.get(def).stream().map(entry::swapped).toList();
                List<ItemMatch> with = WITH.get(def).stream().map(entry::swapped).toList();
                boolean changed = !item.equals(ITEMS.put(def, item));
                changed |= !with.equals(WITH.put(def, with));
                if (!outputs.isEmpty()) {
                    ItemStack made = entry.result(outputs.getFirst(), registries);
                    if (made != outputs.getFirst()) {
                        RESULTS.put(def, made);
                        changed = true;
                    }
                }
                if (changed) { swapped++; }
            }
        }
        if (swapped > 0) { Summary.info("recipes.swapped.anvil", "Replaced items in " + swapped + " piece(s) of anvil work"); }
    }

    private static boolean settings(Identifier key, JsonObject json) {
        if (!json.has(TOO_EXPENSIVE)) { return false; }
        int cap = Json.getInt(json, TOO_EXPENSIVE, AnvilCosts.VANILLA_CAP);
        if (cap < 1 || cap > AnvilCosts.HIGHEST) { ContentLog.LOGGER.error("Anvil file {} sets {} to {}, outside 1 to {}, ignoring it", key, TOO_EXPENSIVE, cap, AnvilCosts.HIGHEST); }
        else {
            AnvilCosts.serveCap(cap);
            VanillaClients.clientDrawn("Anvil file " + key, TOO_EXPENSIVE);
        }
        return true;
    }

    @Nullable private static AnvilDef read(Identifier key, JsonObject json) {
        List<String> item = itemsOf(json, "item");
        if (item.isEmpty()) {
            ContentLog.LOGGER.error("Anvil work {} names no item, ignoring it", key);
            return null;
        }
        List<String> with = itemsOf(json, "with");
        if (with.isEmpty()) {
            ContentLog.LOGGER.error("Anvil work {} names nothing for the right slot under with, and an anvil only answers to a pair, ignoring it", key);
            return null;
        }
        Map<String, Integer> enchantments = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, "enchantments", new JsonObject()).entrySet()) {
            if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isNumber()) {
                ContentLog.LOGGER.error("Anvil work {} gives the enchantment {} something that is not a level, skipping it", key, entry.getKey());
                continue;
            }
            enchantments.put(Settings.lower(entry.getKey()),Math.clamp(Json.asInt(entry.getValue(), entry.getKey(), 1), 1, MOST_LEVEL));
        }
        return new AnvilDef(key, item, countOf(json, "item"), with, countOf(json, "with"), resultOf(json), countOf(json, "result"), Json.atLeast(json, "levels", 1, 1),
                enchantments, Json.getString(json, "grants", "").trim(), Json.getBoolean(json, "locks", false), ContentParserItemNeeds.gate("Anvil work " + key, json));
    }

    private static String resultOf(JsonObject json) {
        if (GsonHelper.isObjectNode(json, "result")) { return Json.getString(Json.getJsonObject(json, "result"), "item", "").trim(); }
        return Json.getString(json, "result", "").trim();
    }

    private static List<String> itemsOf(JsonObject json, String name) {
        JsonObject holder = GsonHelper.isObjectNode(json, name) ? Json.getJsonObject(json, name) : json;
        String field = holder == json ? name : "item";
        if (GsonHelper.isArrayNode(holder, field)) {
            List<String> names = new ArrayList<>();
            for (String each : Json.strings(holder, field)) {
                if (!each.trim().isEmpty()) { names.add(each.trim()); }
            }
            return names;
        }
        String single = Json.getString(holder, field, "").trim();
        return single.isEmpty() ? List.of() : List.of(single);
    }

    private static List<ItemMatch> matches(Identifier key, List<String> names) {
        List<ItemMatch> found = new ArrayList<>();
        for (String name : names) {
            ItemMatch match = ItemMatch.parse(key, name);
            if (match == null) { return List.of(); }
            found.add(match);
        }
        return found;
    }

    private static boolean any(ItemStack held, List<ItemMatch> wanted) {
        for (ItemMatch each : wanted) {
            if (each.matches(held)) { return true; }
        }
        return false;
    }

    private static List<ItemStack> stacksOf(List<ItemMatch> matches) {
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemMatch each : matches) { stacks.addAll(each.stacks()); }
        return stacks;
    }

    public static List<AnvilDef> defs() { return Collections.unmodifiableList(DEFS); }

    public static List<ItemStack> lefts(AnvilDef def) { return stacksOf(ITEMS.get(def)); }

    public static List<ItemStack> rights(AnvilDef def) { return stacksOf(WITH.get(def)); }

    public static ItemStack shown(Level level, AnvilDef def, ItemStack left) {
        ItemStack output = worked(level, def, left);
        if (!output.isEmpty() || !def.enchantments().isEmpty() || def.grants().isEmpty()) { return output; }
        return left.copyWithCount(def.itemCount());
    }

    public static boolean anvil(BlockState state) { return state.is(Blocks.ANVIL) || state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL); }

    private static int countOf(JsonObject json, String name) {
        if (!GsonHelper.isObjectNode(json, name)) { return 1; }
        Json.unknownKeys(Json.getJsonObject(json, name), name, STACK_KEYS);
        return Json.atLeast(Json.getJsonObject(json, name), "count", 1, 1);
    }

    @Nullable private static AnvilDef holding(ItemStack held) {
        if (held.isEmpty()) { return null; }
        for (AnvilDef def : DEFS) {
            if (any(held, ITEMS.get(def))) { return def; }
        }
        return null;
    }

    private static boolean pairs(AnvilDef def, ItemStack left, ItemStack right) { return any(left, ITEMS.get(def)) && left.getCount() >= def.itemCount() && any(right, WITH.get(def)) && right.getCount() >= def.withCount(); }

    private static String resultItem(String result) {
        int brace = result.indexOf('{');
        return brace < 0 ? result : result.substring(0, brace).trim();
    }

    @Nullable private static ItemStack resolved(AnvilDef def) {
        if (def.result().isEmpty()) { return null; }
        return RESULTS.computeIfAbsent(def, wanted -> ContentStacks.parse(wanted.key(), wanted.result(), wanted.resultCount()));
    }

    private static ItemStack worked(Level level, AnvilDef def, ItemStack left) {
        ItemStack output = left.copy();
        output.setCount(def.itemCount());
        ItemStack result = resolved(def);
        if (result != null && result.isEmpty()) { return ItemStack.EMPTY; }
        if (result != null) {
            output = result.copy();
            if (!left.getComponentsPatch().isEmpty()) {
                output = new ItemStack(result.typeHolder(), result.getCount(), left.getComponentsPatch());
                if (result.has(DataComponents.DAMAGE)) { output.set(DataComponents.DAMAGE, result.getDamageValue()); }
                else { output.remove(DataComponents.DAMAGE); }
            }
        }
        ItemEnchantments.Mutable held = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(output));
        boolean rises = false;
        for (Map.Entry<String, Integer> entry : def.enchantments().entrySet()) {
            Holder<Enchantment> enchantment = enchantment(level, def, entry.getKey());
            if (enchantment == null || held.getLevel(enchantment) >= entry.getValue()) { continue; }
            held.set(enchantment, entry.getValue());
            rises = true;
        }
        if (!rises && result == null) { return ItemStack.EMPTY; }
        if (rises) { EnchantmentHelper.setEnchantments(output, held.toImmutable()); }
        return output;
    }

    public static void onAnvil(AnvilUpdateEvent event) {
        if (offerWork(event)) { return; }
        if (ContentAffixes.socket(event)) { return; }
        AnvilRules.apply(event);
    }

    private static boolean offerWork(AnvilUpdateEvent event) {
        if (DEFS.isEmpty() || event.getRight().isEmpty()) { return false; }
        AnvilDef def = holding(event.getLeft());
        if (def == null || !pairs(def, event.getLeft(), event.getRight())) { return false; }
        if (def.needs() != null && !(event.getPlayer() instanceof ServerPlayer worker && def.needs().met(worker))) { return false; }
        ItemStack output = worked(event.getPlayer().level(), def, event.getLeft());
        if (output.isEmpty()) {
            if (resolvesAny(event.getPlayer().level(), def) || def.grants().isEmpty()) { return false; }
            output = event.getLeft().copy();
            output.setCount(def.itemCount());
        }
        OFFERED.put(output, def);
        AnvilRules.offer(event, output, def.levels(), def.withCount());
        return true;
    }

    private static boolean resolvesAny(Level level, AnvilDef def) {
        for (String name : def.enchantments().keySet()) {
            if (enchantment(level, def, name) != null) { return true; }
        }
        return false;
    }

    public static void onServerStarted(ServerStartedEvent event) {
        select();
        for (AnvilDef def : DEFS) {
            for (String name : def.enchantments().keySet()) { enchantment(event.getServer().overworld(), def, name); }
        }
    }

    @Nullable private static Holder<Enchantment> enchantment(Level level, AnvilDef def, String name) {
        Identifier id = ContentParser.location(name);
        Holder<Enchantment> found = id == null ? null : level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(ResourceKey.create(Registries.ENCHANTMENT, id)).orElse(null);
        if (found == null) { ContentLog.LOGGER.errorOnce(UNKNOWN, def.key() + " " + name, "Anvil work {} names the enchantment {}, which nothing registers, skipping it", def.key(), name); }
        return found;
    }

    @Nullable public static AnvilDef affordable(Mob mob, int level) {
        ItemStack left = mob.getMainHandItem();
        ItemStack right = mob.getOffhandItem();
        if (DEFS.isEmpty() || left.isEmpty() || right.isEmpty()) { return null; }
        for (AnvilDef def : DEFS) {
            if (def.levels() <= level && pairs(def, left, right) && !worked(mob.level(), def, left).isEmpty()) { return def; }
        }
        return null;
    }

    public static void gather(Mob mob) {
        if (DEFS.isEmpty()) { return; }
        for (ItemEntity dropped : mob.level().getEntitiesOfClass(ItemEntity.class, mob.getBoundingBox().inflate(1.0D, 0.5D, 1.0D))) {
            if (!dropped.isAlive() || dropped.hasPickUpDelay() || !MobGriefing.allowed(mob, dropped.blockPosition())) { continue; }
            ItemStack stack = dropped.getItem();
            if (paysNothing(stack)) { continue; }
            ItemStack right = mob.getOffhandItem();
            int room = right.isEmpty() ? stack.getMaxStackSize() : ItemStack.isSameItemSameComponents(right, stack) ? right.getMaxStackSize() - right.getCount() : 0;
            int taken = Math.min(room, stack.getCount());
            if (taken <= 0) { continue; }
            mob.take(dropped, taken);
            if (right.isEmpty()) { mob.setItemSlot(EquipmentSlot.OFFHAND, stack.copyWithCount(taken)); }
            else { right.grow(taken); }
            stack.shrink(taken);
            if (stack.isEmpty()) { dropped.discard(); }
            else { dropped.setItem(stack); }
        }
    }

    private static boolean paysNothing(ItemStack stack) {
        for (AnvilDef def : DEFS) {
            if (any(stack, WITH.get(def))) { return false; }
        }
        return true;
    }

    public static void work(Mob mob, AnvilDef def, BlockPos anvil) {
        ItemStack left = mob.getMainHandItem();
        ItemStack right = mob.getOffhandItem();
        Level level = mob.level();
        BlockState state = level.getBlockState(anvil);
        if (!anvil(state) || !MobGriefing.allowed(mob, anvil) || def.levels() > ContentMobExperience.level(mob) || !pairs(def, left, right)) { return; }
        ItemStack output = worked(level, def, left);
        if (output.isEmpty()) { return; }
        ContentMobExperience.addLevels(mob, -def.levels());
        ItemStack kept = left.getCount() > def.itemCount() ? left.copyWithCount(left.getCount() - def.itemCount()) : ItemStack.EMPTY;
        mob.setItemSlot(EquipmentSlot.MAINHAND, output);
        if (!kept.isEmpty() && level instanceof ServerLevel serverLevel) { mob.spawnAtLocation(serverLevel, kept, 0.5F); }
        right.shrink(def.withCount());
        if (right.isEmpty()) { mob.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY); }
        if (mob.getRandom().nextFloat() < BREAK_CHANCE) {
            BlockState worn = AnvilBlock.damage(state);
            if (worn == null) {
                level.removeBlock(anvil, false);
                level.levelEvent(LevelEvent.SOUND_ANVIL_BROKEN, anvil, 0);
            }
            else {
                level.setBlock(anvil, worn, Block.UPDATE_CLIENTS);
                level.levelEvent(LevelEvent.SOUND_ANVIL_USED, anvil, 0);
            }
        }
        else { level.levelEvent(LevelEvent.SOUND_ANVIL_USED, anvil, 0); }
        ContentLog.LOGGER.info("{} worked {} at the anvil at {}, {}, {}: spent {} level(s) and {} {}, and holds {}", mob.getName().getString(), def.key(), anvil.getX(), anvil.getY(), anvil.getZ(), def.levels(), def.withCount(), String.join(" or ", def.with()), output);
        if (!def.grants().isEmpty()) { ContentLog.LOGGER.debug("Anvil work {} also grants {}, which only a player can earn, so {} earns nothing more", def.key(), def.grants(), mob.getName().getString()); }
    }

    public static void onTaken(Player player, ItemStack taken) {
        AnvilDef def = OFFERED.get(taken);
        if (def == null || def.grants().isEmpty() || !(player instanceof ServerPlayer server)) { return; }
        Advancements.grant(server, def.grants(), "Anvil work " + def.key());
    }

    public static ItemStack leftAfterWork(AnvilMenu menu, ItemStack taken) {
        AnvilDef def = OFFERED.get(taken);
        return def == null ? ItemStack.EMPTY : rest(menu.getSlot(0).getItem(), def.itemCount());
    }

    public static ItemStack rightAfterWork(AnvilMenu menu, ItemStack taken) {
        AnvilDef def = OFFERED.get(taken);
        return def == null ? ItemStack.EMPTY : rest(menu.getSlot(1).getItem(), def.withCount());
    }

    private static ItemStack rest(ItemStack held, int spent) {
        if (held.getCount() <= spent) { return ItemStack.EMPTY; }
        ItemStack kept = held.copy();
        kept.shrink(spent);
        return kept;
    }

    public static void onHeld(LivingEquipmentChangeEvent event) {
        if (DEFS.isEmpty() || event.getSlot() != EquipmentSlot.MAINHAND || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        locked(player, event.getTo());
    }

    public static void onAttack(AttackEntityEvent event) { ItemUseGate.cancel(event, locked(event.getEntity(), event.getEntity().getMainHandItem())); }

    public static void onUse(PlayerInteractEvent.RightClickItem event) { ItemUseGate.cancel(event, locked(event.getEntity(), event.getItemStack())); }

    public static void onUseOn(PlayerInteractEvent.RightClickBlock event) { ItemUseGate.denyUse(event, locked(event.getEntity(), event.getItemStack())); }

    public static void onUseOnEntity(PlayerInteractEvent.EntityInteract event) { ItemUseGate.cancel(event, locked(event.getEntity(), event.getItemStack())); }

    public static void onDig(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, locked(event.getEntity(), event.getItemStack())); }

    public static boolean locked(Player player, ItemStack held) {
        if (DEFS.isEmpty()) { return false; }
        AnvilDef def = holding(held);
        if (def == null || !def.locks() || def.grants().isEmpty() || Advancements.has(player, def.grants())) { return false; }
        if (player instanceof ServerPlayer server) { tell(server, def); }
        return true;
    }

    private static void tell(ServerPlayer player, AnvilDef def) {
        long now = player.level().getGameTime();
        String name = player.getGameProfile().name();
        if (!TOLD.ready(name, now)) { return; }
        TOLD.mark(name, now);
        Says.tell(player, CardIds.ANVIL_WAITS, ChatFormatting.RED, "That waits on " + Advancements.title(player.level().getServer(), def.grants()));
    }
}
