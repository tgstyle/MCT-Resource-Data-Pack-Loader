package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.ServerPlayerSuggestionContext;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public final class Suggest {
    private Suggest() {}

    public static SuggestionProvider<CommandSourceStack> provider(SuggestionProvider<CommandSourceStack> logic) {
        ServerOnlyCustomSuggestion suggestion = (server, context, builder) -> logic.getSuggestions(stacked(server, context), builder);
        return suggestion.toBrigadier();
    }

    public static SuggestionProvider<CommandSourceStack> shared(boolean server, SuggestionProvider<CommandSourceStack> logic) {
        return server ? provider(logic) : new ClientSuggestion(logic).toBrigadier();
    }

    private static CommandContext<CommandSourceStack> stacked(MinecraftServer server, CommandContext<? extends SuggestionContext> context) {
        return withSource(context, context.getSource().entity() instanceof ServerPlayer player ? player.createCommandSourceStack() : server.createCommandSourceStack(server.overworld()));
    }

    @SuppressWarnings("unchecked") static CommandContext<CommandSourceStack> withSource(CommandContext<? extends SuggestionContext> context, CommandSourceStack source) {
        CommandContext<?> copy = ((CommandContext<Object>) (CommandContext<?>) context).copyFor(source);
        return (CommandContext<CommandSourceStack>) copy;
    }

    public static CompletableFuture<Suggestions> of(Iterable<String> values, SuggestionsBuilder builder) {
        return SuggestionContext.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> of(Stream<String> values, SuggestionsBuilder builder) {
        return SuggestionContext.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> of(String[] values, SuggestionsBuilder builder) {
        return SuggestionContext.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> complete(MinecraftServer server, ServerPlayer player, String typed) {
        SuggestionBox box = server.getCommands().suggestionBox();
        return CompletableFuture.supplyAsync(() -> box.parse(typed, new ServerPlayerSuggestionContext(player)), server).thenCompose(SuggestionBox.Result::computeSuggestions);
    }

    public static CompletableFuture<Suggestions> resource(Iterable<Identifier> values, SuggestionsBuilder builder) {
        return SuggestionContext.suggestResource(values, builder);
    }
}
