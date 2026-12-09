package mctmods.resourcedatapackloader.common.loot.compat;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class ToggleTooltipsFunction extends LootFunction {
    private static final String HIDE_FLAGS = "HideFlags";
    private static final Map<String, Integer> BITS = new LinkedHashMap<>();
    static {
        BITS.put("minecraft:enchantments", 1);
        BITS.put("minecraft:attribute_modifiers", 2);
        BITS.put("minecraft:unbreakable", 4);
        BITS.put("minecraft:can_destroy", 8);
        BITS.put("minecraft:can_place_on", 16);
        BITS.put("minecraft:stored_enchantments", 32);
        BITS.put("minecraft:dyed_color", 32);
        BITS.put("minecraft:potion_contents", 32);
        BITS.put("minecraft:jukebox_playable", 32);
    }
    private final Map<String, Boolean> toggles;

    public ToggleTooltipsFunction(LootCondition[] conditions, Map<String, Boolean> toggles) {
        super(conditions);
        this.toggles = toggles;
    }

    @Override @Nonnull public ItemStack apply(@Nonnull ItemStack stack, @Nonnull Random rand, @Nonnull LootContext context) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        int flags = tag.getInteger(HIDE_FLAGS);
        for (Map.Entry<String, Boolean> toggle : toggles.entrySet()) {
            int bit = BITS.get(toggle.getKey());
            flags = toggle.getValue() ? flags & ~bit : flags | bit;
        }
        tag.setInteger(HIDE_FLAGS, flags);
        return stack;
    }

    public static class Serializer extends LootFunction.Serializer<ToggleTooltipsFunction> {
        public Serializer() { super(new ResourceLocation("toggle_tooltips"), ToggleTooltipsFunction.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ToggleTooltipsFunction value, @Nonnull JsonSerializationContext context) {
            JsonObject toggles = new JsonObject();
            for (Map.Entry<String, Boolean> toggle : value.toggles.entrySet()) { toggles.addProperty(toggle.getKey(), toggle.getValue()); }
            json.add("toggles", toggles);
        }

        @Override @Nonnull public ToggleTooltipsFunction deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context, @Nonnull LootCondition[] conditions) {
            JsonObject members = JsonUtils.getJsonObject(json, "toggles");
            Map<String, Boolean> toggles = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> member : members.entrySet()) {
                if (BITS.containsKey(member.getKey())) {
                    toggles.put(member.getKey(), JsonUtils.getBoolean(member.getValue(), member.getKey()));
                } else {
                    ContentLog.LOGGER.warn("toggle_tooltips toggle '{}' is not a known tooltip id, ignoring it", member.getKey());
                }
            }
            return new ToggleTooltipsFunction(conditions, toggles);
        }
    }
}
