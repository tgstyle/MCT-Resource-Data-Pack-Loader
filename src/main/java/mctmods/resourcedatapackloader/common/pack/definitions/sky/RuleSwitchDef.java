package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.world.EnumDifficulty;
import javax.annotation.Nullable;

public final class RuleSwitchDef {
    public static final int UNSET = -1;
    public static final int CLEAR = 0;
    public static final int RAIN = 1;
    public static final int THUNDER = 2;
    public static final int NEVER_RAINS = 1;
    public static final int ALWAYS_RAINS = 2;
    public static final List<String> RAINS = Collections.unmodifiableList(Arrays.asList("default", "never", "always"));
    public static final RuleSwitchDef NONE = new RuleSwitchDef(-1L, UNSET, 1.0F, 1.0F, null, -1.0F, true, -1, SnowRuleDef.NONE, 0, Collections.emptyMap(), 1.0F);
    public final long dayLength;
    public final int weather;
    public final float weatherSpeed;
    public final float thunderSpeed;
    @Nullable public final EnumDifficulty difficulty;
    public final float localDifficulty;
    public final boolean sleep;
    public final int wakeAt;
    public final SnowRuleDef snow;
    public final int rain;
    public final Map<String, String> gameRules;
    public final float daylight;

    public RuleSwitchDef(long dayLength, int weather, float weatherSpeed, float thunderSpeed, @Nullable EnumDifficulty difficulty, float localDifficulty, boolean sleep, int wakeAt, SnowRuleDef snow, int rain, Map<String, String> gameRules, float daylight) {
        this.dayLength = dayLength;
        this.weather = weather;
        this.weatherSpeed = weatherSpeed;
        this.thunderSpeed = thunderSpeed;
        this.difficulty = difficulty;
        this.localDifficulty = localDifficulty;
        this.sleep = sleep;
        this.wakeAt = wakeAt;
        this.snow = snow;
        this.rain = rain;
        this.gameRules = gameRules;
        this.daylight = daylight;
    }
}
