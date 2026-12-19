package mctmods.resourcedatapackloader.core.integration.bewitchment;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.items.ItemStackHandler;

final class BewitchmentAltarUpgrades implements AdapterTarget {
    private static final String API = "com.bewitchment.api.BewitchmentAPI";
    private static final String UPGRADE = "com.bewitchment.api.registry.AltarUpgrade";
    private static final String OBJECTS = "com.bewitchment.registry.ModObjects";
    private static final String PLACED = "com.bewitchment.common.block.tile.entity.TileEntityPlacedItem";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("type", "state", "item", "gain", "multiplier"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, List<Object>> probed = new HashMap<>();

    private static final class Probe extends BlockWorldState {
        private final IBlockState state;
        @Nullable private final TileEntity tile;

        @SuppressWarnings("ConstantConditions") Probe(IBlockState state, @Nullable TileEntity tile) {
            super(null, null, false);
            this.state = state;
            this.tile = tile;
        }

        @Override @Nonnull public IBlockState getBlockState() { return state; }

        @Override @Nullable public TileEntity getTileEntity() { return tile; }
    }

    private static Map<Predicate<BlockWorldState>, Object> upgrades() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(API), "ALTAR_UPGRADES")); }

    private static Block placedBlock() throws ReflectiveOperationException { return (Block) AdapterReflect.field(AdapterReflect.type(OBJECTS), "placed_item"); }

    private static ItemStack held(Method inventories, @Nullable TileEntity tile) {
        try { return ((ItemStackHandler[]) inventories.invoke(tile))[0].getStackInSlot(0); }
        catch (ReflectiveOperationException | RuntimeException ex) {
            ContentLog.LOGGER.error("Could not read the item held by a Bewitchment placed item: {}", ex.toString());
            return ItemStack.EMPTY;
        }
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Predicate<BlockWorldState>, Object> each : upgrades().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        if (probed.isEmpty()) { probe(); }
        List<Object> found = probed.get(((AdapterEntry) entry).key);
        return found == null ? Collections.emptyList() : found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Enum<?> type = (Enum<?>) AdapterReflect.access(AdapterReflect.type(UPGRADE), "type").get(((AdapterEntry) entry).values[0]);
        return Collections.singletonList(type.name().toLowerCase(Locale.ROOT));
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        probed.clear();
        Predicate<BlockWorldState> key = ReflectionUtil.cast(((AdapterEntry) entry).key);
        upgrades().remove(key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        probed.clear();
        AdapterEntry held = (AdapterEntry) entry;
        upgrades().put(ReflectionUtil.cast(held.key), held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object type = type(entry, where);
        Integer gain = AdapterJson.wholeOr(entry, "gain", where, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        Double multiplier = multiplier(entry, where);
        Predicate<BlockWorldState> test = predicate(entry, where);
        if (type == null || gain == null || multiplier == null || test == null) { return; }
        String name = ((Enum<?>) type).name();
        if ("PENTACLE".equals(name) && multiplier != 0.0D) { AdapterJson.fail(where, "multiplier has no use for type pentacle"); return; }
        if (("SWORD".equals(name) || "WAND".equals(name)) && gain != 0) { AdapterJson.fail(where, "gain has no use for type " + name.toLowerCase(Locale.ROOT)); return; }
        Object upgrade = AdapterReflect.createExact(AdapterReflect.type(UPGRADE), new Class<?>[] {AdapterReflect.type(UPGRADE + "$Type"), int.class, double.class}, type, gain, multiplier);
        probed.clear();
        upgrades().put(test, upgrade);
    }

    private void probe() throws ReflectiveOperationException {
        Map<Predicate<BlockWorldState>, Object> map = upgrades();
        Block placed = placedBlock();
        Class<?> tileType = AdapterReflect.type(PLACED);
        Method inventories = tileType.getMethod("getInventories");
        for (Block block : ForgeRegistries.BLOCKS.getValuesCollection()) {
            for (IBlockState state : block.getBlockState().getValidStates()) { match(map, new Probe(state, null), state); }
        }
        for (Item item : ForgeRegistries.ITEMS.getValuesCollection()) {
            ItemStack stack = new ItemStack(item);
            TileEntity tile = (TileEntity) AdapterReflect.create(tileType);
            ((ItemStackHandler[]) inventories.invoke(tile))[0].setStackInSlot(0, stack);
            match(map, new Probe(placed.getDefaultState(), tile), stack);
        }
        for (Predicate<BlockWorldState> key : map.keySet()) { probed.computeIfAbsent(key, ignored -> new ArrayList<>()); }
    }

    private void match(Map<Predicate<BlockWorldState>, Object> map, BlockWorldState world, Object found) {
        for (Predicate<BlockWorldState> key : map.keySet()) {
            if (passes(key, world)) { probed.computeIfAbsent(key, ignored -> new ArrayList<>()).add(found); }
        }
    }

    private static boolean passes(Predicate<BlockWorldState> key, BlockWorldState world) {
        try { return key.test(world); }
        catch (RuntimeException ex) { return false; }
    }

    @Nullable private static Object type(JsonObject entry, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get("type"));
        if (text == null) { return AdapterJson.fail(where, "type must be cup, pentacle, sword or wand"); }
        for (Object constant : AdapterReflect.type(UPGRADE + "$Type").getEnumConstants()) {
            if (((Enum<?>) constant).name().equalsIgnoreCase(text.trim())) { return constant; }
        }
        return AdapterJson.fail(where, "type " + text + " is unknown, use cup, pentacle, sword or wand");
    }

    @Nullable private static Double multiplier(JsonObject entry, String where) {
        JsonElement value = entry.get("multiplier");
        if (value == null) { return 0.0D; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return AdapterJson.fail(where, "multiplier must be a number"); }
        double number = value.getAsDouble();
        return Double.isNaN(number) || Double.isInfinite(number) ? AdapterJson.<Double>fail(where, "multiplier must be a finite number") : Double.valueOf(number);
    }

    @Nullable private static Predicate<BlockWorldState> predicate(JsonObject entry, String where) throws ReflectiveOperationException {
        String state = Json.text(entry.get("state"));
        String item = Json.text(entry.get("item"));
        if ((state == null) == (item == null)) { return AdapterJson.fail(where, "give exactly one of state or item"); }
        if (state != null) {
            IBlockState wanted = ContentStates.parse(state, where);
            return wanted == null ? null : world -> world.getBlockState().equals(wanted);
        }
        Ingredient wanted = AdapterIngredients.ingredient(item, where);
        if (wanted == null) { return null; }
        Block placed = placedBlock();
        Class<?> tileType = AdapterReflect.type(PLACED);
        Method inventories = tileType.getMethod("getInventories");
        return world -> world.getBlockState().getBlock() == placed && tileType.isInstance(world.getTileEntity()) && wanted.apply(held(inventories, world.getTileEntity()));
    }
}
