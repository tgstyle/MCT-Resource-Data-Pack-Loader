package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface TableKind {
    int size() throws ReflectiveOperationException;

    boolean tiered();

    default boolean timed() { return false; }

    default boolean defaultMirrored() { return true; }

    List<Object> recipes() throws ReflectiveOperationException;

    int remove(Object recipe) throws ReflectiveOperationException;

    void restore(Object recipe, int index) throws ReflectiveOperationException;

    void put(Object recipe) throws ReflectiveOperationException;

    Object build(TableRecipe recipe) throws ReflectiveOperationException;

    ItemStack output(Object recipe) throws ReflectiveOperationException;

    List<Object> inputs(Object recipe) throws ReflectiveOperationException;
}
