package mctmods.resourcedatapackloader.core.util.bridge;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;

public interface AdapterTarget {
    List<Object> entries() throws ReflectiveOperationException;

    List<Object> inputs(Object entry) throws ReflectiveOperationException;

    List<Object> outputs(Object entry) throws ReflectiveOperationException;

    int remove(Object entry) throws ReflectiveOperationException;

    void restore(Object entry, int index) throws ReflectiveOperationException;

    void add(JsonObject entry, String where) throws ReflectiveOperationException;

    default List<String> removeKeys() { return Collections.emptyList(); }

    default boolean removeMatches(Object entry, JsonObject remove) throws ReflectiveOperationException { return true; }
}
