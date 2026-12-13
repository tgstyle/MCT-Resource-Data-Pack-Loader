package mctmods.resourcedatapackloader.core.integration.enderio;

import java.util.List;

interface EnderIoMachine {
    List<Object> entries() throws ReflectiveOperationException;

    List<Object> inputs(Object entry) throws ReflectiveOperationException;

    List<Object> outputs(Object entry) throws ReflectiveOperationException;

    int remove(Object entry) throws ReflectiveOperationException;

    void restore(Object entry, int index) throws ReflectiveOperationException;
}
