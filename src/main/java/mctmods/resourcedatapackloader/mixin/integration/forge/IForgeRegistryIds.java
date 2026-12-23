package mctmods.resourcedatapackloader.mixin.integration.forge;

import java.util.BitSet;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = ForgeRegistry.class, remap = false) public interface IForgeRegistryIds {
    @Accessor("availabilityMap") BitSet rdpl$availability();
    @Invoker("add") int rdpl$add(int id, IForgeRegistryEntry<IRecipe> value, String owner);
}
