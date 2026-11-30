package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.Arrays;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public enum ShootKind {
    BEAM("beam"),
    SMALL_FIREBALL("minecraft:small_fireball"),
    SNOWBALL("minecraft:snowball"),
    ARROW("minecraft:arrow");

    public final String id;

    ShootKind(String id) { this.id = id; }

    @Nullable public static ShootKind of(String id) {
        for (ShootKind each : values()) {
            if (each.id.equals(id)) { return each; }
        }
        return null;
    }

    public static String names() { return Arrays.stream(values()).map(each -> each.id).collect(Collectors.joining(", ")); }
}
