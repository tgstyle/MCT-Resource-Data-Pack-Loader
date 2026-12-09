package mctmods.resourcedatapackloader.common.loot.compat;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ToggleTooltipsFunction extends LootItemConditionalFunction {
    public static final DeferredRegister<LootItemFunctionType> REGISTER = DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, "minecraft");
    public static final RegistryObject<LootItemFunctionType> TYPE = REGISTER.register("toggle_tooltips", () -> new LootItemFunctionType(new Serializer()));
    private static final String HIDE_FLAGS = "HideFlags";
    private static final String TOGGLES = "toggles";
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

    ToggleTooltipsFunction(LootItemCondition[] conditions, Map<String, Boolean> toggles) {
        super(conditions);
        this.toggles = toggles;
    }

    @Override @Nonnull public LootItemFunctionType getType() { return TYPE.get(); }

    @Override @Nonnull protected ItemStack run(@Nonnull ItemStack stack, @Nonnull LootContext context) {
        CompoundTag tag = stack.getOrCreateTag();
        int flags = tag.getInt(HIDE_FLAGS);
        for (Map.Entry<String, Boolean> toggle : toggles.entrySet()) {
            int bit = BITS.get(toggle.getKey());
            flags = toggle.getValue() ? flags & ~bit : flags | bit;
        }
        tag.putInt(HIDE_FLAGS, flags);
        return stack;
    }

    public static final class Serializer extends LootItemConditionalFunction.Serializer<ToggleTooltipsFunction> {
        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ToggleTooltipsFunction value, @Nonnull JsonSerializationContext context) {
            super.serialize(json, value, context);
            JsonObject toggles = new JsonObject();
            for (Map.Entry<String, Boolean> toggle : value.toggles.entrySet()) { toggles.addProperty(toggle.getKey(), toggle.getValue()); }
            json.add(TOGGLES, toggles);
        }

        @Override @Nonnull public ToggleTooltipsFunction deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context, @Nonnull LootItemCondition[] conditions) {
            JsonObject members = GsonHelper.getAsJsonObject(json, TOGGLES);
            Map<String, Boolean> toggles = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> member : members.entrySet()) {
                if (BITS.containsKey(member.getKey())) {
                    toggles.put(member.getKey(), GsonHelper.convertToBoolean(member.getValue(), member.getKey()));
                } else {
                    ContentLog.LOGGER.warn("toggle_tooltips toggle '{}' is not a known tooltip id, ignoring it", member.getKey());
                }
            }
            return new ToggleTooltipsFunction(conditions, toggles);
        }
    }
}
