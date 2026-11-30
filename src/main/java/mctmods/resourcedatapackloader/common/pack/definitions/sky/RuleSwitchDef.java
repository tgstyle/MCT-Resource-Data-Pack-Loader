package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.Map;
import net.minecraft.world.Difficulty;
import javax.annotation.Nullable;

public record RuleSwitchDef(long dayLength, int weather, float weatherSpeed, float thunderSpeed, @Nullable Difficulty difficulty, float localDifficulty, boolean sleep, int wakeAt, SnowRuleDef snow, Map<String, String> gameRules, float daylight) {
    public static final int UNSET = -1;
    public static final int CLEAR = 0;
    public static final int THUNDER = 2;
    public static final RuleSwitchDef NONE = new RuleSwitchDef(-1L, UNSET, 1.0F, 1.0F, null, -1.0F, true, -1, SnowRuleDef.NONE, Map.of(), 1.0F);
}
