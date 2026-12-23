package mctmods.resourcedatapackloader.common.pack.definitions.containers;

import java.util.Locale;

public enum EnderOwner {
    PLAYER, TEAM, PLACER;

    public static EnderOwner of(String word) { return valueOf(word.toUpperCase(Locale.ROOT)); }
}
