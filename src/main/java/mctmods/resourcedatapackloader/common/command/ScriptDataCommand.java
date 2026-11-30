package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.level.ServerPlayer;

final class ScriptDataCommand {
    static final String WORLD = "world";
    static final String PLAYER = "player";
    static final String TEAM = "team";
    static final String GET = "get";
    static final String CLEAR = "clear";
    static final String SUBJECT = "subject";
    private static final String TEAM_SCOPE = "team:";

    private ScriptDataCommand() {}

    static CompletableFuture<Suggestions> suggestSubjects(CommandSourceStack source, String scope, SuggestionsBuilder suggestions) {
        if (PLAYER.equals(scope)) { return SharedSuggestionProvider.suggest(source.getServer().getPlayerList().getPlayers().stream().map(found -> found.getGameProfile().getName()), suggestions); }
        return TEAM.equals(scope) ? SharedSuggestionProvider.suggest(ContentTeams.all().keySet(), suggestions) : suggestions.buildFuture();
    }

    static CompletableFuture<Suggestions> suggestKeys(CommandContext<CommandSourceStack> context, String scope, SuggestionsBuilder suggestions) {
        ScriptData data = ScriptData.get(context.getSource().getLevel());
        if (data == null) { return suggestions.buildFuture(); }
        ScriptData.View view = view(context.getSource(), data, scope, WORLD.equals(scope) ? "" : StringArgumentType.getString(context, SUBJECT));
        return view == null ? suggestions.buildFuture() : SharedSuggestionProvider.suggest(view.keys(), suggestions);
    }

    @Nullable private static ScriptData.View view(CommandSourceStack source, ScriptData data, String scope, String subject) {
        if (WORLD.equals(scope)) { return data.world(); }
        if (TEAM.equals(scope)) { return data.team(subject); }
        ServerPlayer found = source.getServer().getPlayerList().getPlayerByName(subject);
        return found == null ? null : data.player(found);
    }

    static int run(CommandContext<CommandSourceStack> context, String name, String verb, String scope, String subject, @Nullable String key) {
        CommandSourceStack source = context.getSource();
        boolean named = !WORLD.equals(scope);
        String label = named ? scope + " " + subject : scope;
        CommandShared.ran(source, name, "scriptdata " + verb + " " + label + (key == null ? "" : " " + key));
        ScriptData data = ScriptData.get(source.getLevel());
        if (data == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.scriptdata.nodata")); }
        ServerPlayer player = PLAYER.equals(scope) ? source.getServer().getPlayerList().getPlayerByName(subject) : null;
        if (PLAYER.equals(scope) && player == null) { return CommandShared.refuse(source, CommandShared.tr("argument.player.notfound")); }
        if (TEAM.equals(scope) && ContentTeams.named(subject) == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.team.join.unknown", subject)); }
        if (CLEAR.equals(verb)) {
            data.clear(TEAM.equals(scope) ? TEAM_SCOPE + subject : scope, player);
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.scriptdata.cleared", label));
            return 1;
        }
        ScriptData.View view = view(source, data, scope, subject);
        if (view == null) { return CommandShared.refuse(source, CommandShared.tr("argument.player.notfound")); }
        if (key == null) {
            List<String> keys = view.keys();
            if (keys.isEmpty()) { CommandShared.send(source, ChatFormatting.GRAY, CommandShared.tr("rdpl.command.scriptdata.none", label)); }
            else { CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.scriptdata.keys", label, keys.size(), String.join(", ", keys))); }
            return keys.size();
        }
        if (!view.has(key)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.scriptdata.missing", key, label)); }
        if (GET.equals(verb)) {
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.scriptdata.value", key, label, String.valueOf(view.get(key))));
            return 1;
        }
        view.remove(key);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.scriptdata.removed", key, label));
        return 1;
    }
}
