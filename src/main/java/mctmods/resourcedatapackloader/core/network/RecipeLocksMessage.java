package mctmods.resourcedatapackloader.core.network;

import java.util.Collection;
import java.util.List;

public class RecipeLocksMessage extends AbstractStringListMessage {
    public final List<String> barred = values;

    public RecipeLocksMessage() {}

    public RecipeLocksMessage(Collection<String> barred, boolean more) { super(barred, more); }
}
