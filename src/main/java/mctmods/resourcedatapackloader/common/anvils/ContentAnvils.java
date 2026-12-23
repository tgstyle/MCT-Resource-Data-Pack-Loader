package mctmods.resourcedatapackloader.common.anvils;

import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.enchantments.ContentEnchanting;
import mctmods.resourcedatapackloader.common.entities.ai.MobGriefing;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentMobExperience;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AnvilDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemNeeds;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.recipes.SwapEntry;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.ItemUseGate;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.items.ItemHandlerHelper;

public final class ContentAnvils {
    private static final Map<ItemStack, AnvilDef> OFFERED = Collections.synchronizedMap(new WeakHashMap<>());
    private static final String CATEGORY = "anvils";
    private static final String ANVIL_TYPE = "minecraft:anvil";
    private static final String TOO_EXPENSIVE = "tooExpensive";
    private static final int TOLD_EVERY = 40;
    private static final float BREAK_CHANCE = 0.12F;
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<AnvilDef> DEFS = new ArrayList<>();
    private static final Map<AnvilDef, Resolved> RESOLVED = new IdentityHashMap<>();
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);
    private static final List<String> ANVIL_KEYS = anvilKeys();
    private static final List<String> STACK_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count"));

    private ContentAnvils() {}

    private static List<String> anvilKeys() {
        List<String> keys = new ArrayList<>(Arrays.asList("requires", "match", "repairWith", "repairPerUnit", "repairCost", "combineCost", "bookCost", "penalty", "repair", "combine", TOO_EXPENSIVE, "item", "with", "result", "levels", "enchantments", "grants", "locks"));
        keys.addAll(ContentParserItemNeeds.GATE_KEYS);
        return Collections.unmodifiableList(keys);
    }

    private static final class Resolved {
        private final ItemMatch item;
        private final ItemMatch with;
        @Nullable private final ItemStack result;
        private final Map<Enchantment, Integer> enchantments;

        private Resolved(ItemMatch item, ItemMatch with, @Nullable ItemStack result, Map<Enchantment, Integer> enchantments) {
            this.item = item;
            this.with = with;
            this.result = result;
            this.enchantments = enchantments;
        }
    }

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty() || AnvilRules.count() > 0; }
        DEFS.clear();
        RESOLVED.clear();
        AnvilCosts.resetAnvil();
        AnvilRules.reset();
        if (!Config.data.anvils) { return false; }
        Json.eachObject(PackManager.ANVILS, "anvil file", "anvil work", (key, json) -> {
            Json.unknownKeys(json, "the top level", ANVIL_KEYS);
            if (!ContentRegistry.available(json, key)) { return; }
            if (AnvilRules.names(json)) {
                AnvilRules.read(key, json);
                return;
            }
            if (settings(key, json) && !json.has("item")) { return; }
            AnvilDef def = read(key, json);
            if (def == null) { return; }
            ItemMatch stack = ItemMatch.parse(key, def.item);
            ItemMatch with = ItemMatch.parse(key, def.with);
            if (stack == null || with == null) { return; }
            ItemStack result = null;
            if (!def.result.isEmpty()) {
                result = ContentStacks.parse(key, def.result, def.resultCount);
                if (result.isEmpty()) { return; }
            }
            Map<Enchantment, Integer> found = new LinkedHashMap<>();
            for (Map.Entry<String, Integer> entry : def.enchantments.entrySet()) {
                Enchantment enchantment = ContentEnchanting.enchantment(entry.getKey());
                if (enchantment == null) {
                    ContentLog.LOGGER.error("Anvil work {} names the enchantment {}, which nothing registers, skipping it", key, entry.getKey());
                    continue;
                }
                found.put(enchantment, entry.getValue());
            }
            DEFS.add(def);
            RESOLVED.put(def, new Resolved(stack, with, result, found));
        });
        Summary.loaded(CATEGORY, DEFS.size(), "piece(s) of anvil work");
        Summary.loaded(CATEGORY, AnvilRules.count(), "anvil rule(s)");
        if (AnvilCosts.servedCap() != AnvilCosts.VANILLA_CAP) { Summary.info(CATEGORY, "Anvil work costing " + AnvilCosts.servedCap() + " level(s) or more is too expensive"); }
        removeSelected(RecipeRemovals.selectors());
        swapSelected();
        return !DEFS.isEmpty() || AnvilRules.count() > 0;
    }

    public static int removeSelected(List<RecipeSelector> selectors) {
        int removed = 0;
        for (AnvilDef def : new ArrayList<>(DEFS)) {
            Resolved resolved = RESOLVED.get(def);
            List<ItemStack> inputs = new ArrayList<>(resolved.item.stacks());
            inputs.addAll(resolved.with.stacks());
            List<ItemStack> outputs = resolved.result == null ? Collections.emptyList() : Collections.singletonList(resolved.result);
            for (RecipeSelector selector : selectors) {
                if (!selector.selectsNamedEntry(ANVIL_TYPE, inputs, outputs)) { continue; }
                DEFS.remove(def);
                RESOLVED.remove(def);
                removed++;
                break;
            }
        }
        return removed;
    }

    public static void swapSelected() {
        List<SwapEntry> entries = new ArrayList<>();
        for (SwapEntry entry : SwapEntry.all()) {
            if (entry.names(ANVIL_TYPE)) { entries.add(entry); }
        }
        int swapped = 0;
        for (SwapEntry entry : entries) {
            for (AnvilDef def : DEFS) {
                Resolved resolved = RESOLVED.get(def);
                List<ItemStack> inputs = new ArrayList<>(resolved.item.stacks());
                inputs.addAll(resolved.with.stacks());
                List<ItemStack> outputs = resolved.result == null ? Collections.emptyList() : Collections.singletonList(resolved.result);
                if (!entry.reaches(ANVIL_TYPE, inputs, outputs)) { continue; }
                ItemMatch item = swapped(entry, resolved.item);
                ItemMatch with = swapped(entry, resolved.with);
                ItemStack result = resolved.result;
                if (result != null && entry.output() && entry.ore() == null && entry.matches(result)) { result = entry.result(result.getCount()); }
                if (item == resolved.item && with == resolved.with && result == resolved.result) { continue; }
                RESOLVED.put(def, new Resolved(item, with, result, resolved.enchantments));
                swapped++;
            }
        }
        if (swapped > 0) { Summary.info("recipes.swapped.anvil", "Replaced items in " + swapped + " piece(s) of anvil work"); }
    }

    private static ItemMatch swapped(SwapEntry entry, ItemMatch match) {
        if (!match.isItem() || !entry.matches(match.stacks().get(0))) { return match; }
        return entry.ore() != null ? ItemMatch.ofOre(entry.ore()) : ItemMatch.of(entry.result(1));
    }

    private static boolean settings(ResourceLocation key, JsonObject json) {
        if (!json.has(TOO_EXPENSIVE)) { return false; }
        int cap = Json.getInt(json, TOO_EXPENSIVE, AnvilCosts.VANILLA_CAP);
        if (cap < 1 || cap > AnvilCosts.HIGHEST) { ContentLog.LOGGER.error("Anvil file {} sets {} to {}, outside 1 to {}, ignoring it", key, TOO_EXPENSIVE, cap, AnvilCosts.HIGHEST); }
        else {
            AnvilCosts.serveCap(cap);
            VanillaClients.clientDrawn("Anvil file " + key, "tooExpensive");
        }
        return true;
    }

    @Nullable private static AnvilDef read(ResourceLocation key, JsonObject json) {
        String item = itemOf(json, "item");
        if (item.isEmpty()) {
            ContentLog.LOGGER.error("Anvil work {} names no item, ignoring it", key);
            return null;
        }
        String with = itemOf(json, "with");
        if (with.isEmpty()) {
            ContentLog.LOGGER.error("Anvil work {} names nothing for the right slot under with, and an anvil only answers to a pair, ignoring it", key);
            return null;
        }
        Map<String, Integer> enchantments = new LinkedHashMap<>();
        if (json.has("enchantments")) {
            for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, "enchantments").entrySet()) {
                if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isNumber()) {
                    ContentLog.LOGGER.error("Anvil work {} gives the enchantment {} something that is not a level, skipping it", key, entry.getKey());
                    continue;
                }
                enchantments.put(entry.getKey(), Math.max(1, Json.asInt(entry.getValue(), entry.getKey(), 1)));
            }
        }
        return new AnvilDef(key, item, countOf(json, "item"), with, countOf(json, "with"), itemOf(json, "result"), countOf(json, "result"), Json.atLeast(json, "levels", 1, 1), enchantments, Json.getString(json, "grants", "").trim(), Json.getBoolean(json, "locks", false), ContentParserItemNeeds.gate("Anvil work " + key, json));
    }

    @Nullable private static JsonObject spec(JsonObject json, String name) { return json.has(name) && json.get(name).isJsonObject() ? Json.getJsonObject(json, name) : null; }

    private static String itemOf(JsonObject json, String name) {
        JsonObject spec = spec(json, name);
        if (spec != null) {
            Json.unknownKeys(spec, name, STACK_KEYS);
            return Json.getString(spec, "item", "").trim();
        }
        return Json.getString(json, name, "").trim();
    }

    private static int countOf(JsonObject json, String name) {
        JsonObject spec = spec(json, name);
        return spec == null ? 1 : Json.atLeast(spec, "count", 1, 1);
    }

    public static List<AnvilDef> defs() { return Collections.unmodifiableList(DEFS); }

    public static List<ItemStack> lefts(AnvilDef def) { return RESOLVED.get(def).item.stacks(); }

    public static List<ItemStack> rights(AnvilDef def) { return RESOLVED.get(def).with.stacks(); }

    public static ItemStack shown(AnvilDef def, ItemStack left) {
        ItemStack output = worked(def, left);
        if (!output.isEmpty() || !RESOLVED.get(def).enchantments.isEmpty() || def.grants.isEmpty()) { return output; }
        return ItemHandlerHelper.copyStackWithSize(left, def.itemCount);
    }

    @Nullable private static AnvilDef holding(ItemStack held) {
        if (held.isEmpty()) { return null; }
        for (AnvilDef def : DEFS) {
            if (RESOLVED.get(def).item.matches(held)) { return def; }
        }
        return null;
    }

    private static boolean pairs(AnvilDef def, ItemStack left, ItemStack right) {
        Resolved resolved = RESOLVED.get(def);
        return resolved.item.matches(left) && left.getCount() >= def.itemCount && resolved.with.matches(right) && right.getCount() >= def.withCount;
    }

    private static ItemStack worked(AnvilDef def, ItemStack left) {
        ItemStack output = left.copy();
        output.setCount(def.itemCount);
        Resolved resolved = RESOLVED.get(def);
        ItemStack result = resolved.result;
        if (result != null) {
            output = result.copy();
            NBTTagCompound carried = left.getTagCompound();
            if (carried != null) { output.setTagCompound(carried.copy()); }
        }
        Map<Enchantment, Integer> held = EnchantmentHelper.getEnchantments(output);
        boolean rises = false;
        for (Map.Entry<Enchantment, Integer> entry : resolved.enchantments.entrySet()) {
            Integer already = held.get(entry.getKey());
            if (already != null && already >= entry.getValue()) { continue; }
            held.put(entry.getKey(), entry.getValue());
            rises = true;
        }
        if (!rises && result == null) { return ItemStack.EMPTY; }
        if (rises) { EnchantmentHelper.setEnchantments(held, output); }
        return output;
    }

    @SubscribeEvent public static void onAnvil(AnvilUpdateEvent event) {
        if (offerWork(event)) { return; }
        if (ContentAffixes.socket(event)) { return; }
        AnvilRules.apply(event);
    }

    private static boolean offerWork(AnvilUpdateEvent event) {
        if (DEFS.isEmpty() || event.getRight().isEmpty()) { return false; }
        AnvilDef def = holding(event.getLeft());
        if (def == null || !pairs(def, event.getLeft(), event.getRight())) { return false; }
        EntityPlayer worker = AnvilRules.worker();
        if (def.needs != null && (worker == null || !def.needs.met(worker))) { return false; }
        ItemStack output = worked(def, event.getLeft());
        if (output.isEmpty()) {
            if (!RESOLVED.get(def).enchantments.isEmpty() || def.grants.isEmpty()) { return false; }
            output = event.getLeft().copy();
            output.setCount(def.itemCount);
        }
        OFFERED.put(output, def);
        AnvilRules.offer(event, output, def.levels, def.withCount);
        return true;
    }

    @Nullable public static AnvilDef affordable(EntityLiving mob, int level) {
        ItemStack left = mob.getHeldItemMainhand();
        ItemStack right = mob.getHeldItemOffhand();
        if (DEFS.isEmpty() || left.isEmpty() || right.isEmpty()) { return null; }
        for (AnvilDef def : DEFS) {
            if (def.levels <= level && pairs(def, left, right) && !worked(def, left).isEmpty()) { return def; }
        }
        return null;
    }

    public static void gather(EntityLiving mob) {
        if (DEFS.isEmpty()) { return; }
        for (EntityItem dropped : mob.world.getEntitiesWithinAABB(EntityItem.class, mob.getEntityBoundingBox().grow(1.0D, 0.5D, 1.0D))) {
            if (dropped.isDead || dropped.cannotPickup() || !MobGriefing.allowed(mob, dropped.getPosition())) { continue; }
            ItemStack stack = dropped.getItem();
            if (paysNothing(stack)) { continue; }
            ItemStack right = mob.getHeldItemOffhand();
            int room = right.isEmpty() ? stack.getMaxStackSize() : ItemHandlerHelper.canItemStacksStack(right, stack) ? right.getMaxStackSize() - right.getCount() : 0;
            int taken = Math.min(room, stack.getCount());
            if (taken <= 0) { continue; }
            mob.onItemPickup(dropped, taken);
            if (right.isEmpty()) { mob.setItemStackToSlot(EntityEquipmentSlot.OFFHAND, ItemHandlerHelper.copyStackWithSize(stack, taken)); }
            else { right.grow(taken); }
            stack.shrink(taken);
            if (stack.isEmpty()) { dropped.setDead(); }
            else { dropped.setItem(stack); }
        }
    }

    private static boolean paysNothing(ItemStack stack) {
        for (AnvilDef def : DEFS) {
            if (RESOLVED.get(def).with.matches(stack)) { return false; }
        }
        return true;
    }

    public static void work(EntityLiving mob, AnvilDef def, BlockPos anvil) {
        ItemStack left = mob.getHeldItemMainhand();
        ItemStack right = mob.getHeldItemOffhand();
        IBlockState state = mob.world.getBlockState(anvil);
        if (state.getBlock() != Blocks.ANVIL || !MobGriefing.allowed(mob, anvil) || def.levels > ContentMobExperience.level(mob) || !pairs(def, left, right)) { return; }
        ItemStack output = worked(def, left);
        if (output.isEmpty()) { return; }
        ContentMobExperience.addLevels(mob, -def.levels);
        ItemStack kept = left.getCount() > def.itemCount ? ItemHandlerHelper.copyStackWithSize(left, left.getCount() - def.itemCount) : ItemStack.EMPTY;
        mob.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, output);
        if (!kept.isEmpty()) { mob.entityDropItem(kept, 0.5F); }
        right.shrink(def.withCount);
        if (right.isEmpty()) { mob.setItemStackToSlot(EntityEquipmentSlot.OFFHAND, ItemStack.EMPTY); }
        if (mob.getRNG().nextFloat() < BREAK_CHANCE) {
            int damage = state.getValue(BlockAnvil.DAMAGE) + 1;
            if (damage > 2) {
                mob.world.setBlockToAir(anvil);
                mob.world.playEvent(1029, anvil, 0);
            }
            else {
                mob.world.setBlockState(anvil, state.withProperty(BlockAnvil.DAMAGE, damage), BlockFlags.UPDATE_CLIENTS);
                mob.world.playEvent(1030, anvil, 0);
            }
        }
        else { mob.world.playEvent(1030, anvil, 0); }
        ContentLog.LOGGER.info("{} worked {} at the anvil at {}, {}, {}: spent {} level(s) and {} {}, and holds {}", mob.getName(), def.registryName, anvil.getX(), anvil.getY(), anvil.getZ(), def.levels, def.withCount, def.with, output);
        if (!def.grants.isEmpty()) { ContentLog.LOGGER.debug("Anvil work {} also grants {}, which only a player can earn, so {} earns nothing more", def.registryName, def.grants, mob.getName()); }
    }

    @SubscribeEvent public static void onTaken(AnvilRepairEvent event) {
        AnvilDef def = OFFERED.get(event.getItemResult());
        if (def == null || def.grants.isEmpty() || !(event.getEntityPlayer() instanceof EntityPlayerMP)) { return; }
        Advancements.grant((EntityPlayerMP) event.getEntityPlayer(), def.grants, "Anvil work " + def.registryName);
    }

    public static ItemStack leftAfterWork(EntityPlayer player, ItemStack taken) {
        AnvilDef def = OFFERED.get(taken);
        if (def == null || !(player.openContainer instanceof ContainerRepair)) { return ItemStack.EMPTY; }
        ItemStack left = player.openContainer.getSlot(0).getStack();
        if (left.getCount() <= def.itemCount) { return ItemStack.EMPTY; }
        ItemStack kept = left.copy();
        kept.shrink(def.itemCount);
        return kept;
    }

    @SubscribeEvent public static void onHeld(LivingEquipmentChangeEvent event) {
        if (DEFS.isEmpty() || event.getSlot() != EntityEquipmentSlot.MAINHAND || !(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        locked((EntityPlayer) event.getEntityLiving(), event.getTo());
    }

    @SubscribeEvent public static void onAttack(AttackEntityEvent event) { ItemUseGate.cancel(event, locked(event.getEntityPlayer(), event.getEntityPlayer().getHeldItemMainhand())); }

    @SubscribeEvent public static void onUse(PlayerInteractEvent.RightClickItem event) { ItemUseGate.cancel(event, locked(event.getEntityPlayer(), event.getItemStack())); }

    @SubscribeEvent public static void onUseOn(PlayerInteractEvent.RightClickBlock event) { ItemUseGate.denyUse(event, locked(event.getEntityPlayer(), event.getItemStack())); }

    @SubscribeEvent public static void onUseOnEntity(PlayerInteractEvent.EntityInteract event) { ItemUseGate.cancel(event, locked(event.getEntityPlayer(), event.getItemStack())); }

    @SubscribeEvent public static void onUseOnEntitySpecific(PlayerInteractEvent.EntityInteractSpecific event) { ItemUseGate.cancel(event, locked(event.getEntityPlayer(), event.getItemStack())); }

    @SubscribeEvent public static void onDig(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, locked(event.getEntityPlayer(), event.getItemStack())); }

    private static boolean locked(EntityPlayer player, ItemStack held) {
        if (DEFS.isEmpty()) { return false; }
        AnvilDef def = holding(held);
        if (def == null || !def.locks || def.grants.isEmpty() || Advancements.has(player, def.grants)) { return false; }
        if (player instanceof EntityPlayerMP) { tell((EntityPlayerMP) player, def); }
        return true;
    }

    private static void tell(EntityPlayerMP player, AnvilDef def) {
        long now = player.world.getTotalWorldTime();
        if (!TOLD.ready(player.getName(), now)) { return; }
        TOLD.mark(player.getName(), now);
        Says.tell(player, CardIds.ANVIL_WAITS, TextFormatting.RED, "That waits on " + title(player, def.grants));
    }

    private static String title(EntityPlayerMP player, String name) {
        MinecraftServer server = player.getServer();
        Advancement advancement = server == null ? null : Advancements.find(server, name);
        return advancement == null || advancement.getDisplay() == null ? name : advancement.getDisplay().getTitle().getUnformattedText();
    }
}
