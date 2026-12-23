package mctmods.resourcedatapackloader.common.diet;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.DietDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.NbtStrings;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.PlayerValueSync;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCake;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlockSpecial;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.FoodStats;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentDiet {
    private static final String SECTION = "rdplDiet";
    private static final String MEALS = "meals";
    private static final String EATEN = "eaten";
    private static final String MEMORY = "memory";
    private static final String LIFETIME = "lifetime";
    private static final List<String> COUNTS = Arrays.asList(MEMORY, LIFETIME);
    private static final List<String> DIET_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "keepOnDeath", "memory", "repeat", "variety", "exempt", "groups", "messages", "tooltip"));
    private static final List<String> KEEP_KEYS = Collections.unmodifiableList(Arrays.asList("hunger", "saturation"));
    private static final PlayerValueSync<DietSnapshot> SYNC = new PlayerValueSync<>(player -> new DietSnapshot(eaten(player), distinct(player)), ContentDiet::watched, RDPLNetwork::sendEaten);
    private static final Map<UUID, float[]> BEFORE = PlayerLogout.track(new HashMap<>());
    private static final Map<UUID, ItemStack> CAKES = PlayerLogout.track(new HashMap<>());
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final String KEEP_ON_DEATH = "keepOnDeath";
    private static final float FULL = 20.0F;
    private static DietDef diet;
    private static ResourceLocation source;
    private static ResourceLocation keepSource;
    private static float[] keepFood;
    private static float[] keepSaturation;

    private ContentDiet() {}

    public static void load() {
        BEFORE.clear();
        CAKES.clear();
        reload();
    }

    private static void reload() {
        diet = null;
        source = null;
        keepFood = null;
        keepSaturation = null;
        GENERATION.stale();
        Json.eachObject(PackManager.DIETS, "diet file", ContentDiet::read);
        if (diet != null) { Summary.info("diet", "Food variety from " + source + ": remembers " + diet.memory + " meal(s)"); }
        if (keepFood != null) { Summary.info("dietKeep", "A death respawn keeps hunger " + keepFood[0] + " to " + keepFood[1] + " and saturation " + keepSaturation[0] + " to " + keepSaturation[1]); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", DIET_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (json.has(KEEP_ON_DEATH)) { readKeep(key, json); }
        if (onlyKeep(json)) { return; }
        try {
            DietDef parsed = DietDef.parse(key, json);
            if (diet != null) { LastWins.replaced("Diet", "diet", source, key); }
            diet = parsed;
            source = key;
            if (diet.tooltip) { VanillaClients.clientDrawn("Diet file " + key, "tooltip"); }
        }
        catch (IllegalArgumentException ex) { ContentLog.LOGGER.error("Diet file {} is skipped: {}", key, ex.getMessage()); }
    }

    private static boolean onlyKeep(JsonObject json) {
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) { if (!KEEP_ON_DEATH.equals(entry.getKey()) && !ContentRegistry.REQUIRES.equals(entry.getKey())) { return false; } }
        return true;
    }

    private static void readKeep(ResourceLocation key, JsonObject json) {
        if (!json.get(KEEP_ON_DEATH).isJsonObject()) {
            ContentLog.LOGGER.error("Diet file {} has a keepOnDeath that is not an object, so it is ignored", key);
            return;
        }
        JsonObject keep = json.getAsJsonObject(KEEP_ON_DEATH);
        Json.unknownKeys(keep, KEEP_ON_DEATH, KEEP_KEYS);
        if (keepFood != null) { LastWins.replaced("Diet", KEEP_ON_DEATH, keepSource, key); }
        keepFood = range(keep, "hunger", key);
        keepSaturation = range(keep, "saturation", key);
        keepSource = key;
    }

    private static float[] range(JsonObject keep, String member, ResourceLocation owner) {
        float[] full = {0.0F, FULL};
        if (!keep.has(member)) { return full; }
        JsonArray pair = Json.getJsonArray(keep, member, new JsonArray());
        if (pair.size() == 2) {
            float low = Json.asFloat(pair.get(0), member, -1.0F);
            float high = Json.asFloat(pair.get(1), member, -1.0F);
            if (low >= 0.0F && low <= high && high <= FULL) { return new float[] {low, high}; }
        }
        ContentLog.LOGGER.error("Diet file {} keepOnDeath {} must be [min, max] within 0 to {}, so the full range is used", owner, member, (int) FULL);
        return full;
    }

    @SubscribeEvent public static void onClone(net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        if (!event.isWasDeath() || !(event.getEntityPlayer() instanceof EntityPlayerMP)) { return; }
        if (GENERATION.stale()) { reload(); }
        if (keepFood == null) { return; }
        FoodStats old = event.getOriginal().getFoodStats();
        int level = Math.round(MathHelper.clamp(old.getFoodLevel(), keepFood[0], keepFood[1]));
        float saturation = Math.min(level, MathHelper.clamp(old.getSaturationLevel(), keepSaturation[0], keepSaturation[1]));
        FoodStats food = event.getEntityPlayer().getFoodStats();
        NBTTagCompound stats = new NBTTagCompound();
        food.writeNBT(stats);
        stats.setInteger("foodLevel", level);
        stats.setFloat("foodSaturationLevel", saturation);
        food.readNBT(stats);
    }

    @SubscribeEvent(receiveCanceled = true) public static void onTick(LivingEntityUseItemEvent.Tick event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        if (GENERATION.stale()) { reload(); }
        if (diet == null) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        FoodStats food = player.getFoodStats();
        float[] seen = BEFORE.computeIfAbsent(player.getUniqueID(), id -> new float[2]);
        seen[0] = food.getFoodLevel();
        seen[1] = food.getSaturationLevel();
    }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) { return; }
        if (GENERATION.stale()) { reload(); }
        SYNC.fresh((EntityPlayerMP) event.player);
    }

    public static void refresh(MinecraftServer server) {
        if (GENERATION.stale()) { reload(); }
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { SYNC.fresh(player); }
    }

    public static void reset(EntityPlayerMP player) {
        NBTTagCompound section = PlayerPersisted.section(player, SECTION);
        section.removeTag(MEALS);
        section.removeTag(EATEN);
        SYNC.push(player);
    }

    @SubscribeEvent public static void onFinish(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        ItemStack stack = event.getItem();
        if (stack.getItem() instanceof ItemFood) { CardEvents.ate(player, stack); }
        if (GENERATION.stale()) { reload(); }
        if (diet == null) { return; }
        float[] seen = BEFORE.remove(player.getUniqueID());
        if (seen != null) { meal(player, stack, seen); }
    }

    @SubscribeEvent public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerMP) || event.getUseBlock() == Event.Result.DENY) { return; }
        World world = event.getWorld();
        IBlockState state = world.getBlockState(event.getPos());
        if (!(state.getBlock() instanceof BlockCake)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityPlayer();
        if (GENERATION.stale()) { reload(); }
        boolean held = !player.getHeldItemMainhand().isEmpty() || !player.getHeldItemOffhand().isEmpty();
        if (diet == null || !player.canEat(false) || player.isSneaking() && held && event.getUseBlock() != Event.Result.ALLOW) { return; }
        FoodStats food = player.getFoodStats();
        BEFORE.put(player.getUniqueID(), new float[] {food.getFoodLevel(), food.getSaturationLevel()});
        Vec3d hit = event.getHitVec() == null ? new Vec3d(event.getPos()) : event.getHitVec();
        CAKES.put(player.getUniqueID(), state.getBlock().getPickBlock(state, new RayTraceResult(hit, EnumFacing.UP, event.getPos()), world, event.getPos(), player));
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP) || CAKES.isEmpty()) { return; }
        ItemStack cake = CAKES.remove(event.player.getUniqueID());
        float[] seen = cake == null ? null : BEFORE.remove(event.player.getUniqueID());
        if (seen != null) { meal((EntityPlayerMP) event.player, cake, seen); }
    }

    private static void meal(EntityPlayerMP player, ItemStack stack, float[] seen) {
        if (diet == null || inedible(stack) || diet.exempts(stack)) { return; }
        FoodStats food = player.getFoodStats();
        int foodBefore = (int) seen[0];
        float foodGain = food.getFoodLevel() - seen[0];
        float satGain = food.getSaturationLevel() - seen[1];
        if (foodGain <= 0 && satGain <= 0 && notFood(stack)) { return; }
        NBTTagCompound section = PlayerPersisted.section(player, SECTION);
        List<String> meals = meals(section);
        Set<String> eaten = eaten(section, meals);
        String key = diet.kind(stack, key(stack));
        int count = 0;
        for (String meal : meals) { if (meal.equals(key)) { count++; } }
        int distinctBefore = distinct(meals);
        meals.add(key);
        while (meals.size() > diet.memory) { meals.remove(0); }
        int distinctAfter = distinct(meals);
        int everBefore = eaten.size();
        eaten.add(key);
        section.setTag(EATEN, NbtStrings.write(eaten));
        float repeat = diet.repeatMultiplier(count);
        float variety = diet.varietyMultiplier(distinctAfter);
        float multiplier = repeat * variety;
        String message = variety > 1.0F ? diet.varietyMessage : repeat < 1.0F ? diet.repeatMessage : "";
        if (!message.isEmpty()) { player.sendStatusMessage(new TextComponentString(Lang.tr(player, message)), true); }
        int level = MathHelper.clamp(foodBefore + Math.round(Math.max(0, foodGain) * multiplier), 0, (int) FULL);
        float saturation = MathHelper.clamp(seen[1] + Math.max(0, satGain) * multiplier, 0, level);
        NBTTagCompound stats = new NBTTagCompound();
        food.writeNBT(stats);
        stats.setInteger("foodLevel", level);
        stats.setFloat("foodSaturationLevel", saturation);
        food.readNBT(stats);
        section.setTag(MEALS, NbtStrings.write(meals));
        SYNC.push(player);
        ContentHearts.onMeal(player, distinctBefore, distinctAfter, everBefore, eaten.size());
        reward(player, diet.bestTier(distinctBefore), diet.bestTier(distinctAfter));
    }

    private static void reward(EntityPlayerMP player, @Nullable DietDef.Tier before, @Nullable DietDef.Tier after) {
        if (after == null) { return; }
        for (PotionEffectDef effect : after.effects) {
            PotionEffect built = PotionEffects.resolve(effect, effect.duration, effect.showParticles);
            if (built != null) { player.addPotionEffect(built); }
        }
        if (after.runs != RunSpec.empty() && (before == null || after.distinct > before.distinct)) {
            Map<String, Object> bindings = new HashMap<>();
            bindings.put("player", player);
            bindings.put("tier", after.distinct);
            after.runs.runAs(player, "Diet tier " + after.distinct + " in " + source, bindings);
        }
    }

    public static boolean loaded() { return diet != null; }

    public static boolean hasTier(int distinct) { return diet != null && diet.hasTier(distinct); }

    public static int distinct(EntityPlayer player) { return diet == null ? 0 : distinct(meals(PlayerPersisted.section(player, SECTION))); }

    private static int distinct(List<String> meals) { return new HashSet<>(meals).size(); }

    public static int eatenEver(EntityPlayer player) { return diet == null ? 0 : eaten(player).size(); }

    public static boolean tooltip() {
        DietDef rules = diet;
        return rules != null && rules.tooltip;
    }

    private static boolean watched() { return tooltip() || CardWhen.anyClientWhen(CardWhen::needsDiet); }

    public static String counted(ItemStack stack) {
        DietDef rules = diet;
        return rules == null || rules.exempts(stack) || notFood(stack) ? "" : rules.kind(stack, key(stack));
    }

    public static boolean lifetime(JsonObject json, Object owner) { return Json.choiceIs(json, "dietCount", MEMORY, owner, COUNTS, LIFETIME); }

    private static Set<String> eaten(EntityPlayer player) {
        NBTTagCompound section = PlayerPersisted.read(player, SECTION);
        return eaten(section, meals(section));
    }

    private static Set<String> eaten(NBTTagCompound section, List<String> meals) {
        Set<String> eaten = new LinkedHashSet<>();
        if (!section.hasKey(EATEN)) { eaten.addAll(meals); }
        NbtStrings.read(section.getTagList(EATEN, Constants.NBT.TAG_STRING), eaten);
        return eaten;
    }

    public static boolean inedible(ItemStack stack) { return !(stack.getItem() instanceof ItemFood || ContentOverrides.edible(stack.getItem()) != null || cake(stack.getItem())); }

    private static boolean cake(Item item) { return Block.getBlockFromItem(item) instanceof BlockCake || item instanceof ItemBlockSpecial && ((ItemBlockSpecial) item).getBlock() instanceof BlockCake; }

    private static boolean notFood(ItemStack stack) {
        Item item = stack.getItem();
        if (item instanceof ItemFood) { return ((ItemFood) item).getHealAmount(stack) < 1; }
        OverrideDef.FoodDef edible = ContentOverrides.edible(item);
        return edible != null ? edible.heal < 1 : inedible(stack);
    }

    private static List<String> meals(NBTTagCompound section) {
        List<String> meals = new ArrayList<>();
        NbtStrings.read(section.getTagList(MEALS, Constants.NBT.TAG_STRING), meals);
        return meals;
    }

    private static String key(ItemStack stack) {
        Item item = stack.getItem();
        return item.getRegistryName() + (item.getHasSubtypes() ? "@" + stack.getMetadata() : "");
    }
}
