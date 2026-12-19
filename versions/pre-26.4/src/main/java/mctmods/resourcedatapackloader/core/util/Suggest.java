package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public final class Suggest {
    private Suggest() {}

    public static SuggestionProvider<CommandSourceStack> provider(SuggestionProvider<CommandSourceStack> logic) {
        return logic;
    }

    public static SuggestionProvider<CommandSourceStack> shared(boolean server, SuggestionProvider<CommandSourceStack> logic) {
        return server ? provider(logic) : logic;
    }

    public static CompletableFuture<Suggestions> of(Iterable<String> values, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> of(Stream<String> values, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> of(String[] values, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggest(values, builder);
    }

    public static CompletableFuture<Suggestions> complete(MinecraftServer server, ServerPlayer player, String typed) {
        CommandDispatcher<CommandSourceStack> dispatcher = server.getCommands().getDispatcher();
        return CompletableFuture.supplyAsync(() -> dispatcher.parse(typed, player.createCommandSourceStack()), server).thenCompose(dispatcher::getCompletionSuggestions);
    }

    public static CompletableFuture<Suggestions> resource(Iterable<Identifier> values, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggestResource(values, builder);
    }
}
