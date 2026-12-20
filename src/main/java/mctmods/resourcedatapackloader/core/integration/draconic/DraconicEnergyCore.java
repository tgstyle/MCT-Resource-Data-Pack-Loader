package mctmods.resourcedatapackloader.core.integration.draconic;

import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class DraconicEnergyCore implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("tier", "inner", "outer"));
    private static final int LAST_TIER = 8;
    private final AdapterIssued issued = new AdapterIssued();

    @Override public List<Object> entries() {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, String> edit : EnergyCoreEdits.snapshot()) { fresh.add(new AdapterEntry(edit.getKey(), edit.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        String[] slot = ((String) ((AdapterEntry) entry).key).split(":");
        EnergyCoreEdits.set(Integer.parseInt(slot[0]), slot[1], null);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        String[] slot = ((String) held.key).split(":");
        EnergyCoreEdits.set(Integer.parseInt(slot[0]), slot[1], (String) held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Integer tier = AdapterJson.whole(entry, "tier", where, 1, LAST_TIER);
        if (tier == null) { return; }
        if (!entry.has(EnergyCoreEdits.INNER) && !entry.has(EnergyCoreEdits.OUTER)) {
            AdapterJson.fail(where, "give inner, outer or both");
            return;
        }
        String inner = name(entry, EnergyCoreEdits.INNER, tier, where);
        String outer = name(entry, EnergyCoreEdits.OUTER, tier, where);
        if (entry.has(EnergyCoreEdits.INNER) && inner == null || entry.has(EnergyCoreEdits.OUTER) && outer == null) { return; }
        if (inner != null) { EnergyCoreEdits.set(tier, EnergyCoreEdits.INNER, inner); }
        if (outer != null) { EnergyCoreEdits.set(tier, EnergyCoreEdits.OUTER, outer); }
    }

    @Nullable private static String name(JsonObject entry, String role, int tier, String where) {
        if (!entry.has(role)) { return null; }
        if (!EnergyCoreEdits.has(tier, role)) { return AdapterJson.fail(where, "tier " + tier + " has no " + role + " blocks"); }
        String text = Json.text(entry.get(role));
        Block block = text == null ? null : Registries.find(ForgeRegistries.BLOCKS, text.trim());
        if (block == null || block == Blocks.AIR || block.getRegistryName() == null) { return AdapterJson.fail(where, role + " must be a registered block"); }
        return block.getRegistryName().toString();
    }
}
