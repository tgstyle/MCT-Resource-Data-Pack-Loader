package mctmods.resourcedatapackloader.core.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ConfigCommands {
    private final ForgeConfigSpec.IntValue scriptLevel;

    ConfigCommands(ForgeConfigSpec.Builder builder) {
        builder.comment("The permission level of the commands scripts run").push("commands");
        scriptLevel = builder.comment("The permission level a command a script runs with rdpl.runCommand has, so a script can run a command of that level and below. 2 lets it run what a command block can; 4 lets it run anything [Default=2]").defineInRange("scriptLevel", 2, 0, 4);
        builder.pop();
    }

    public int scriptLevel() { return Config.loaded() ? scriptLevel.get() : 2; }
}
