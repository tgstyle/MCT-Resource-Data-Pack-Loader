package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import java.util.List;
import net.minecraft.resources.Identifier;

public record TradeClearDef(Identifier key, String profession, int level, List<String> requires, List<String> sells, List<String> buys) {
    public static final int ALL_LEVELS = 0;
}
