package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;

import java.util.List;
import javax.annotation.Nullable;

public final class CommandDef {
    final int permission;
    public final List<CommandArg> args;
    @Nullable final String runs;
    @Nullable public final ScriptRef script;
    @Nullable final String keybind;
    public final String usage;
    @Nullable public final ClientCommandActions actions;

    CommandDef(String name, int permission, List<CommandArg> args, @Nullable String runs, @Nullable ScriptRef script, @Nullable String keybind) { this(name, permission, args, runs, script, keybind, null); }

    CommandDef(String name, int permission, List<CommandArg> args, @Nullable String runs, @Nullable ScriptRef script, @Nullable String keybind, @Nullable ClientCommandActions actions) {
        this.actions = actions;
        this.permission = permission;
        this.args = args;
        this.runs = runs;
        this.script = script;
        this.keybind = keybind;
        StringBuilder text = new StringBuilder("/").append(name);
        for (CommandArg arg : args) { text.append(arg.optional ? " [" : " <").append(arg.name).append(arg.optional ? "]" : ">"); }
        this.usage = text.toString();
    }

    @Nullable public CommandArg at(int index) {
        if (index < 0 || args.isEmpty()) { return null; }
        CommandArg last = args.get(args.size() - 1);
        if (index < args.size()) { return args.get(index); }
        return last.text() ? last : null;
    }
}
