package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class MagneticraftGrinder extends MagneticraftItemMachine {
    MagneticraftGrinder() { super("Grinder", null, names("input", "output", "secondary", "chance", "ticks"), names("getInput"), names("getPrimaryOutput", "getSecondaryOutput")); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        ItemStack primary = AdapterJson.item(entry, "output", where);
        ItemStack secondary = entry.has("secondary") ? AdapterJson.item(entry, "secondary", where) : ItemStack.EMPTY;
        Float chance = MagneticraftJson.chance(entry, where, 0.0F, 0.0F);
        Float ticks = MagneticraftJson.decimal(entry, "ticks", where);
        if (primary == null || secondary == null || chance == null || ticks == null) { return null; }
        return create(input, primary, secondary, chance, ticks, ore);
    }
}
