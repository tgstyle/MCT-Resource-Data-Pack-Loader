package mctmods.resourcedatapackloader.common.keybinds;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.util.entity.RunTarget;

import javax.annotation.Nullable;

public final class KeybindDef {
    public final String id;
    public final String key;
    public final String name;
    public final String category;
    @Nullable public final RunTarget runs;
    public final int cooldown;
    @Nullable public final String command;
    @Nullable public final CardWhen when;

    KeybindDef(String id, String key, String name, String category, @Nullable RunTarget runs, int cooldown, @Nullable String command, @Nullable CardWhen when) {
        this.when = when;
        this.id = id;
        this.key = key;
        this.name = name;
        this.category = category;
        this.runs = runs;
        this.cooldown = cooldown;
        this.command = command;
    }
}
