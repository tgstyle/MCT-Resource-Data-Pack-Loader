package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class DigRules {
    public static final DigRules ANY = new DigRules(new ArrayList<>(), new ArrayList<>(), true, false, 0, false);
    private final List<Entry> allowed;
    private final List<Entry> barred;
    private final boolean tileEntities;
    public final boolean whenBlocked;
    public final int repair;
    public final boolean offhand;

    private enum Kind { ID, CLASS, ORE }

    private static final class Entry {
        final Kind kind;
        final String name;
        @Nullable final Block block;

        Entry(Kind kind, String name, @Nullable Block block) {
            this.kind = kind;
            this.name = name;
            this.block = block;
        }

        boolean matches(IBlockState state) {
            Block found = state.getBlock();
            if (kind == Kind.ID) { return found == block; }
            if (kind == Kind.CLASS) { return named(found.getClass()); }
            Item item = Item.getItemFromBlock(found);
            if (item == Items.AIR) { return false; }
            int ore = OreDictionary.getOreID(name);
            for (int id : OreDictionary.getOreIDs(new ItemStack(item, 1, found.damageDropped(state)))) {
                if (id == ore) { return true; }
            }
            return false;
        }

        private boolean named(Class<?> type) {
            for (Class<?> each = type; each != null && each != Object.class; each = each.getSuperclass()) {
                if (name.equals(each.getSimpleName())) { return true; }
            }
            return false;
        }
    }

    private DigRules(List<Entry> allowed, List<Entry> barred, boolean tileEntities, boolean whenBlocked, int repair, boolean offhand) {
        this.allowed = allowed;
        this.barred = barred;
        this.tileEntities = tileEntities;
        this.whenBlocked = whenBlocked;
        this.repair = repair;
        this.offhand = offhand;
    }

    @Nullable public static DigRules compile(ResourceLocation rank, RankBehaviorDef behavior) {
        List<Entry> allowed = new ArrayList<>();
        List<Entry> barred = new ArrayList<>();
        for (String raw : behavior.digBlocks) {
            boolean exclude = raw.startsWith("!");
            String name = (exclude ? raw.substring(1) : raw).trim();
            Entry entry = entry(name);
            if (entry == null) {
                ContentLog.LOGGER.error("Rank {} names digBlocks entry '{}', which is no registered block, block class name or ore dictionary name, ignoring the rank", rank, raw);
                return null;
            }
            (exclude ? barred : allowed).add(entry);
        }
        return new DigRules(allowed, barred, behavior.digTileEntities && behavior.digRepair == 0, behavior.digWhenBlocked, behavior.digRepair, behavior.digOffhand);
    }

    @Nullable private static Entry entry(String name) {
        if (name.isEmpty()) { return null; }
        if (Character.isUpperCase(name.charAt(0))) { return new Entry(Kind.CLASS, name, null); }
        Block block = Registries.find(ForgeRegistries.BLOCKS, new ResourceLocation(name));
        if (block != null) { return new Entry(Kind.ID, name, block); }
        return OreDictionary.doesOreNameExist(name) ? new Entry(Kind.ORE, name, null) : null;
    }

    @SuppressWarnings("deprecation") public boolean allows(IBlockState state) {
        Block block = state.getBlock();
        if (!tileEntities && block.hasTileEntity(state)) { return false; }
        if (repair > 0 && block.getStateFromMeta(block.getMetaFromState(state)) != state) { return false; }
        for (Entry entry : barred) {
            if (entry.matches(state)) { return false; }
        }
        if (allowed.isEmpty()) { return true; }
        for (Entry entry : allowed) {
            if (entry.matches(state)) { return true; }
        }
        return false;
    }
}
