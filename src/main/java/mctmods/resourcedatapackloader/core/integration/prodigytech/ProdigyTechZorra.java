package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class ProdigyTechZorra extends ProdigyTechListTarget {
    private static final String MANAGER = ProdigyTechItemMap.PACKAGE + "ZorraAltarManager";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("enchantment", "level"));
    private final String slot;

    ProdigyTechZorra(String slot) { this.slot = slot; }

    private Object manager() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MANAGER), slot)); }

    @Override protected List<Object> live() throws ReflectiveOperationException {
        Object manager = manager();
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(manager.getClass(), "enchants").get(manager)));
    }

    @Override public List<Object> inputs(Object entry) {
        ResourceLocation name = ((EnchantmentData) entry).enchantment.getRegistryName();
        return name == null ? Collections.emptyList() : Collections.singletonList(name.toString());
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("enchantment"));
        Integer level = AdapterJson.whole(entry, "level", where, 1, Short.MAX_VALUE);
        if (name == null) { AdapterJson.fail(where, "enchantment must be a registry name"); return; }
        Enchantment enchantment = ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation(name.trim()));
        if (enchantment == null) { AdapterJson.fail(where, "enchantment " + name + " is not registered"); return; }
        if (level == null) { return; }
        AdapterReflect.call(manager(), "addEnchant", enchantment, level);
    }
}
