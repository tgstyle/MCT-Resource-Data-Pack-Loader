package mctmods.resourcedatapackloader.core.integration.inspirations;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class InspirationsAnvilBreaking implements AdapterTarget {
    private Set<Object> store() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(InspirationsNativeAdapter.REGISTRY), "anvilBreaking"))); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(store()); }

    @Override public List<Object> inputs(Object entry) {
        List<Object> blocks = new ArrayList<>();
        for (Block block : ForgeRegistries.BLOCKS) {
            if (block.getDefaultState().getMaterial() == entry) { blocks.add(block); }
        }
        return blocks;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return store().remove(entry) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { store().add(entry); }

    @Override public void add(JsonObject entry, String where) { AdapterJson.fail(where, "anvil_breaking has no add"); }
}
