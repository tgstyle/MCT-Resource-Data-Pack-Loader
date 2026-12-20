package mctmods.resourcedatapackloader.core.integration.thermal;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

final class ThermalMobs extends ThermalRecipes {
    ThermalMobs() { super("machine.CentrifugeManager", new String[] {"recipeMapMobs"}, new String[] {"recipeMap"}, new String[] {"getInput"}, new String[] {"getOutput", "getFluid"}, ThermalAdders.centrifugeMobs()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> out = super.inputs(entry);
        ItemStack morb = (ItemStack) ThermalReflect.call(entry, "getInput");
        NBTTagCompound tag = morb.getTagCompound();
        if (tag != null && tag.hasKey("id")) { out.add(tag.getString("id")); }
        return out;
    }
}
