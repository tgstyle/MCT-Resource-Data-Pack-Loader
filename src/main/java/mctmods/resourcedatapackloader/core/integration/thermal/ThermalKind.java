package mctmods.resourcedatapackloader.core.integration.thermal;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

enum ThermalKind {
    COMPARABLE, ITEM, BLOCK, FLUID;

    Object leaf(Object key) throws ReflectiveOperationException {
        switch (this) {
            case COMPARABLE: return ThermalReflect.call(key, "toItemStack");
            case ITEM: return new ItemStack((Item) ThermalReflect.member(key, "item"), 1, (Integer) ThermalReflect.member(key, "metadata"));
            case BLOCK: return new ItemStack(Item.getItemFromBlock((Block) ThermalReflect.member(key, "block")), 1, (Integer) ThermalReflect.member(key, "metadata"));
            default:
                Fluid fluid = FluidRegistry.getFluid((String) key);
                return fluid == null ? ItemStack.EMPTY : new FluidStack(fluid, 1000);
        }
    }
}
