package mctmods.resourcedatapackloader.core.network;

import java.util.Collection;
import java.util.List;

public class StructureHereMessage extends AbstractStringListMessage {
    public final List<String> names = values;

    public StructureHereMessage() {}

    public StructureHereMessage(Collection<String> names) { super(names); }
}
