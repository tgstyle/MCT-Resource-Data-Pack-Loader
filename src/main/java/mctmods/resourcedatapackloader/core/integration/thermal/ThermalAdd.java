package mctmods.resourcedatapackloader.core.integration.thermal;

import com.google.gson.JsonObject;

interface ThermalAdd {
    void add(JsonObject entry, String where) throws ReflectiveOperationException;
}
