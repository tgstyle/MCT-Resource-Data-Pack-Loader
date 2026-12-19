package mctmods.resourcedatapackloader.core.util.bridge;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class TableAdapter implements AdapterTarget {
    private final TableKind kind;

    public TableAdapter(TableKind kind) { this.kind = kind; }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(kind.recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return kind.inputs(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(kind.output(entry)); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return kind.remove(entry); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { kind.restore(entry, index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        TableRecipe recipe = TableJson.read(entry, where, kind.size(), kind.tiered(), kind.timed());
        if (recipe == null) { return; }
        kind.put(kind.build(entry.has("mirrored") ? recipe : recipe.withMirrored(kind.defaultMirrored())));
    }
}
