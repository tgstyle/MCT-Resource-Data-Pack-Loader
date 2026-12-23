package mctmods.resourcedatapackloader.core.config;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ConfigPacks {
    private final ModConfigSpec.ConfigValue<String> rootDirectory;
    private final ModConfigSpec.BooleanValue overrideResourcePacks;
    private final ModConfigSpec.BooleanValue warnOnCaseMismatch;
    private final ModConfigSpec.BooleanValue logContents;
    private final ModConfigSpec.BooleanValue traceUnresolvedVariables;
    private final ModConfigSpec.BooleanValue tellOpsWarnings;

    ConfigPacks(ModConfigSpec.Builder builder) {
        builder.comment("How pack folders are found and served").push("packs");
        rootDirectory = builder.comment("Folder packs are loaded from, relative to the .minecraft directory. An absolute path also works. Requires a restart [Default=rdploader]").worldRestart().define("rootDirectory", PackManager.ROOT_DIRECTORY);
        overrideResourcePacks = builder.comment("True inserts the asset pack above the player's selected resource packs and the world's own data packs. A pack named RDPLO... always overrides, RDPLN... never does. False does not insert it above them [Default=true]").define("overrideResourcePacks", true);
        warnOnCaseMismatch = builder.comment("True warns when a file only matches because the filesystem is case-insensitive. Such packs break on Linux. False gives no warning [Default=true]").define("warnOnCaseMismatch", true);
        logContents = builder.comment("True logs every pack found and how many files it provides. False logs nothing [Default=false]").define("logContents", false);
        traceUnresolvedVariables = builder.comment("True logs a stack trace the first time a file with a '#' in its name is requested, naming whatever asked for it. False logs no trace [Default=false]").define("traceUnresolvedVariables", false);
        tellOpsWarnings = builder.comment("True also tells ops in game about a pack's warnings, the way errors already are; false tells them errors only [Default=false]").define("tellOpsWarnings", false);
        builder.pop();
    }

    public boolean tellOpsWarnings() { return Config.loaded() ? tellOpsWarnings.get() : ConfigCore.flag("packs.tellOpsWarnings", false); }

    public String rootDirectory() { return Config.loaded() ? rootDirectory.get() : ConfigCore.text("packs.rootDirectory", PackManager.ROOT_DIRECTORY); }

    public boolean overrideResourcePacks() { return Config.loaded() ? overrideResourcePacks.get() : ConfigCore.flag("packs.overrideResourcePacks", true); }

    public boolean warnOnCaseMismatch() { return Config.loaded() ? warnOnCaseMismatch.get() : ConfigCore.flag("packs.warnOnCaseMismatch", true); }

    public boolean logContents() { return Config.loaded() ? logContents.get() : ConfigCore.flag("packs.logContents", false); }

    public boolean traceUnresolvedVariables() { return Config.loaded() ? traceUnresolvedVariables.get() : ConfigCore.flag("packs.traceUnresolvedVariables", false); }
}
