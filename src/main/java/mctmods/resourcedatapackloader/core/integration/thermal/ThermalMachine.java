package mctmods.resourcedatapackloader.core.integration.thermal;

import com.google.gson.JsonObject;
import java.util.List;

interface ThermalMachine {
    List<Object> entries() throws ReflectiveOperationException;

    List<Object> inputs(Object entry) throws ReflectiveOperationException;

    List<Object> outputs(Object entry) throws ReflectiveOperationException;

    int remove(Object entry) throws ReflectiveOperationException;

    void restore(Object entry, int index) throws ReflectiveOperationException;

    void add(JsonObject entry, String where) throws ReflectiveOperationException;
}
