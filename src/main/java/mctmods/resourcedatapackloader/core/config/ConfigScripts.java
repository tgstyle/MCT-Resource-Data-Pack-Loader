package mctmods.resourcedatapackloader.core.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.List;

public final class ConfigScripts {
    private final ModConfigSpec.ConfigValue<List<? extends String>> disableOnError;
    private final ModConfigSpec.IntValue errorLogLimit;
    private final ModConfigSpec.IntValue timeLimitMs;
    private final ModConfigSpec.IntValue tickBudgetMs;
    private final ModConfigSpec.IntValue maxScheduledPerScript;
    private final ModConfigSpec.BooleanValue respectClaims;
    private final ModConfigSpec.BooleanValue stopOnCancel;

    ConfigScripts(ModConfigSpec.Builder builder) {
        builder.comment("How the scripts packs ship are limited and when they are turned off").push("scripts");
        disableOnError = builder.comment("The script event kinds that turn a script off until the next reload when it fails or runs too long three times in a row, one per line, such as player_tick or item_use. Write none to turn no script off. Empty keeps today's behavior: every kind turns its script off except block_place, block_break, entity_hurt, entity_spawn, entity_despawn and player_login [Default=[]]").defineListAllowEmpty("disableOnError", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        errorLogLimit = builder.comment("How many times the log names the errors of one script before it goes quiet about that script until the next reload. 0 never limits [Default=0]").defineInRange("errorLogLimit", 0, 0, Integer.MAX_VALUE);
        timeLimitMs = builder.comment("How many milliseconds one script run may take before it is stopped [Default=50]").defineInRange("timeLimitMs", 50, 1, Integer.MAX_VALUE);
        tickBudgetMs = builder.comment("How many milliseconds all scripts together may use in one server tick; a script that would start after that is skipped until the next tick. 0 never limits [Default=0]").defineInRange("tickBudgetMs", 0, 0, Integer.MAX_VALUE);
        maxScheduledPerScript = builder.comment("How many scheduled functions one script may have waiting at once; more are dropped. 0 never limits [Default=0]").defineInRange("maxScheduledPerScript", 0, 0, Integer.MAX_VALUE);
        respectClaims = builder.comment("True makes the script calls placeStructure, summon, capability and scanAt at a position refuse a position inside a claim its player may not build in; false lets them ignore claims [Default=false]").define("respectClaims", false);
        stopOnCancel = builder.comment("True makes a mod_event or hook entry that cancels stop the entries after it, as every other script event does; false runs them all and cancels when any entry cancelled [Default=true]").define("stopOnCancel", true);
        builder.pop();
    }

    public List<String> disableOnError() { return ConfigCore.strings(disableOnError); }

    public int errorLogLimit() { return ConfigCore.number(errorLogLimit); }

    public int timeLimitMs() { return ConfigCore.number(timeLimitMs); }

    public int tickBudgetMs() { return ConfigCore.number(tickBudgetMs); }

    public int maxScheduledPerScript() { return ConfigCore.number(maxScheduledPerScript); }

    public boolean respectClaims() { return ConfigCore.flag(respectClaims); }

    public boolean stopOnCancel() { return ConfigCore.flag(stopOnCancel); }
}
