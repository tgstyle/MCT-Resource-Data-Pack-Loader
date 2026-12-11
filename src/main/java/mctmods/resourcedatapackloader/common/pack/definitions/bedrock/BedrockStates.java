package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class BedrockStates {
    public static final String IDLE = "idle";
    public static final String WALK = "walk";
    public static final String ATTACK = "attack";
    public static final String HURT = "hurt";
    public static final String DEATH = "death";
    public static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList(IDLE, WALK, ATTACK, HURT, DEATH));

    private BedrockStates() {}
}
