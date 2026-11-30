package mctmods.resourcedatapackloader.common.pack.definitions.entities;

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

    public static String names() {
        StringBuilder names = new StringBuilder();
        for (ShootKind each : values()) { names.append(names.length() == 0 ? "" : ", ").append(each.id); }
        return names.toString();
    }
}
