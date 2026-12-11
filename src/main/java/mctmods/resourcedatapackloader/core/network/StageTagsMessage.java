package mctmods.resourcedatapackloader.core.network;

import java.util.Collection;
import java.util.List;

public class StageTagsMessage extends AbstractStringListMessage {
    public final List<String> tags = values;

    public StageTagsMessage() {}

    public StageTagsMessage(Collection<String> tags) { super(tags); }
}
