package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import java.util.List;
import net.minecraft.resources.Identifier;

public record WandererClearDef(Identifier key, int pools, List<String> requires, List<String> sells, List<String> buys) {
    public static final int GENERIC = 1;
    public static final int RARE = 2;
    public static final int BOTH = GENERIC | RARE;
}
