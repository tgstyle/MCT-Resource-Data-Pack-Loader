package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class DigRules {
    public static final DigRules ANY = new DigRules(List.of(), List.of(), true, false, 0, false);
    private final List<Entry> allowed;
    private final List<Entry> barred;
    private final boolean blockEntities;
    private final boolean whenBlocked;
    private final int repair;
    private final boolean offhand;

    private record Entry(Predicate<BlockState> test) {
        private boolean matches(BlockState state) { return test.test(state); }
    }

    private static boolean named(String name, Class<?> type) {
        for (Class<?> each = type; each != null && each != Object.class; each = each.getSuperclass()) {
            if (name.equals(each.getSimpleName())) { return true; }
        }
        return false;
    }

    private DigRules(List<Entry> allowed, List<Entry> barred, boolean blockEntities, boolean whenBlocked, int repair, boolean offhand) {
        this.offhand = offhand;
        this.allowed = allowed;
        this.barred = barred;
        this.blockEntities = blockEntities;
        this.whenBlocked = whenBlocked;
        this.repair = repair;
    }

    public boolean whenBlocked() { return whenBlocked; }

    public int repair() { return repair; }

    public boolean offhand() { return offhand; }

    @Nullable public static DigRules compile(ResourceLocation rank, List<String> digBlocks, boolean digBlockEntities, boolean digWhenBlocked, int digRepair, boolean digOffhand) {
        List<Entry> allowed = new ArrayList<>();
        List<Entry> barred = new ArrayList<>();
        for (String raw : digBlocks) {
            boolean exclude = raw.startsWith("!");
            Entry entry = entry((exclude ? raw.substring(1) : raw).trim());
            if (entry == null) {
                ContentLog.LOGGER.error("Rank {} names digBlocks entry '{}', which is no registered block, block class name or block tag, ignoring the rank", rank, raw);
                return null;
            }
            (exclude ? barred : allowed).add(entry);
        }
        return new DigRules(List.copyOf(allowed), List.copyOf(barred), digBlockEntities && digRepair == 0, digWhenBlocked, digRepair, digOffhand);
    }

    @Nullable private static Entry entry(String name) {
        if (name.isEmpty()) { return null; }
        if (name.startsWith("#")) {
            ResourceLocation id = Registered.tagId(name);
            if (id == null) { return null; }
            TagKey<Block> tag = TagKey.create(Registries.BLOCK, id);
            return new Entry(state -> state.is(tag));
        }
        if (Character.isUpperCase(name.charAt(0))) { return new Entry(state -> named(name, state.getBlock().getClass())); }
        Block block = Registered.find(BuiltInRegistries.BLOCK, ResourceLocation.tryParse(Settings.lower(name)));
        return block == null ? null : new Entry(state -> state.is(block));
    }

    public boolean allows(BlockState state) {
        if (!blockEntities && state.hasBlockEntity()) { return false; }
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
