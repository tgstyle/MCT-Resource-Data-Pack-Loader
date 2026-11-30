package mctmods.resourcedatapackloader.core.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.List;

public final class ConfigCommands {
    private final ModConfigSpec.IntValue gotoLevel;
    private final ModConfigSpec.IntValue gotoNextLevel;
    private final ModConfigSpec.IntValue gotoBackLevel;
    private final ModConfigSpec.ConfigValue<List<? extends String>> gotoPlaceLevels;
    private final ModConfigSpec.IntValue locateLevel;
    private final ModConfigSpec.ConfigValue<List<? extends String>> gameLevels;
    private final ModConfigSpec.ConfigValue<List<? extends String>> commandLevels;
    private final ModConfigSpec.IntValue scriptLevel;

    ConfigCommands(ModConfigSpec.Builder builder) {
        builder.comment("Who may run which parts of the mod's own commands").push("commands");
        gotoLevel = builder.comment("The permission level needed for /rdplserver goto <name>, which carries the sender to the nearest one. 3 is an operator, the level every other part of the command sits at. 2 also lets a command block run it, so a pack can put the jump on a button or a pressure plate without handing anybody the rest of the command. 0 lets any player type it. The other parts of /rdplserver stay at 3 whatever this says [Default=3]").defineInRange("gotoLevel", 3, 0, 4);
        gotoNextLevel = builder.comment("The permission level for /rdplserver goto <name> next, which passes over the one it last carried the sender to and finds another. Same scale as gotoLevel [Default=3]").defineInRange("gotoNextLevel", 3, 0, 4);
        gotoBackLevel = builder.comment("The permission level for /rdplserver goto <name> back, which returns the sender to the one before. Same scale as gotoLevel [Default=3]").defineInRange("gotoBackLevel", 3, 0, 4);
        gotoPlaceLevels = builder.comment("Permission levels for single places, as name=level entries, one per line, overriding the three settings above for that place alone and in all three of its forms. The name is what you would type after goto, so a vanilla one such as Village or Mansion, or a name a pack registered for its own structures with locateAs. Same scale: 3 an operator, 2 also a command block, 0 anybody. A pack can then open the way to its own ruins while every vanilla structure stays shut, or the other way about. A name nothing has registered is ignored with a note in the log [Default=[]]").defineListAllowEmpty("gotoPlaceLevels", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        locateLevel = builder.comment("The permission level a sender needs to run the vanilla /locate command. 2 is vanilla's own level and leaves the command as it is. 3 or 4 keeps it to operators, and 0 lets any player type it. A pack can set it for its own world, so a pack that hands out a locator compass can close /locate to everybody else [Default=2]").defineInRange("locateLevel", 2, 0, 4);
        gameLevels = builder.comment("Permission levels for the parts of /rdplserver game, as name=level entries, one per line. The name is the part as typed after game: coin, die, dice, advantage, disadvantage, pick, deck draw, deck shuffle, deck left, teamroll, tiebreak or last. Same scale: 3 an operator, 2 also a command block, 0 anybody. A part not listed keeps its own level: 2 for deck shuffle and tiebreak, 0 for every other [Default=[]]").defineListAllowEmpty("gameLevels", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        commandLevels = builder.comment("Permission levels for the parts of /rdplserver, as name=level entries, one per line. The name is the part as typed after /rdplserver, such as gate, card or portal, plus the two forms with a level of their own: weight own, which is plain /rdplserver weight reading your own weight, and talk open. Same scale: 4 closes a part to everyone, 3 an operator, 2 also a command block, 0 anybody. A part not listed keeps its own level: 2 for card, data, portway, environment, season, portal and talk open, 0 for intro, team, round, game, sneak, talk and weight own, the claims file's level for claim, unclaim and claims, and 3 for every other. goto has its own settings above and game its own in gameLevels [Default=[]]").defineListAllowEmpty("commandLevels", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        scriptLevel = builder.comment("The permission level a command a script runs with rdpl.runCommand has, so a script can run a command of that level and below. 2 lets it run what a command block can; 4 lets it run anything [Default=2]").defineInRange("scriptLevel", 2, 0, 4);
        builder.pop();
    }

    public int gotoLevel() { return Config.loaded() ? gotoLevel.get() : 3; }

    public int gotoNextLevel() { return Config.loaded() ? gotoNextLevel.get() : 3; }

    public int gotoBackLevel() { return Config.loaded() ? gotoBackLevel.get() : 3; }

    public List<String> gotoPlaceLevels() { return Config.loaded() ? List.copyOf(gotoPlaceLevels.get()) : List.of(); }

    public int locateLevel() { return Config.loaded() ? locateLevel.get() : 2; }

    public List<String> gameLevels() { return Config.loaded() ? List.copyOf(gameLevels.get()) : List.of(); }

    public List<String> commandLevels() { return Config.loaded() ? List.copyOf(commandLevels.get()) : List.of(); }

    public int scriptLevel() { return Config.loaded() ? scriptLevel.get() : 2; }
}
