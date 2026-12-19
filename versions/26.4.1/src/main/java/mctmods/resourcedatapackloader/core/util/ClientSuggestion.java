package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SerializableCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.neoforged.neoforge.client.ClientCommandHandler;
import org.jspecify.annotations.NullMarked;

@NullMarked final class ClientSuggestion implements SerializableCustomSuggestion {
    private final SuggestionProvider<CommandSourceStack> logic;
    private final SerializableCustomSuggestion.Type<ClientSuggestion> type = SerializableCustomSuggestion.singletonType(this);

    ClientSuggestion(SuggestionProvider<CommandSourceStack> logic) {
        this.logic = logic;
    }

    @Override public SerializableCustomSuggestion.Type<ClientSuggestion> type() {
        return type;
    }

    @Override public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        return logic.getSuggestions(Suggest.withSource(context, ClientCommandHandler.getSource()), builder);
    }
}
