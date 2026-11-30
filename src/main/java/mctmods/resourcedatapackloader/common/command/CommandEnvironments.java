package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.config.Settings;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

final class CommandEnvironments {
    private CommandEnvironments() {}

    static LiteralArgumentBuilder<CommandSourceStack> environment(String name) {
        return Commands.literal("environment").requires(source -> source.hasPermission(CommandShared.MODERATOR)).executes(context -> list(context, name))
                .then(Commands.argument("dimension", ResourceLocationArgument.id()).suggests((context, suggestions) -> SharedSuggestionProvider.suggestResource(ContentEnvironments.dimensions(), suggestions))
                        .then(Commands.argument("name", StringArgumentType.word()).suggests((context, suggestions) -> SharedSuggestionProvider.suggest(choices(ResourceLocationArgument.getId(context, "dimension")), suggestions))
                                .executes(context -> set(context, name, true))
                                .then(Commands.literal("off").executes(context -> set(context, name, false)))));
    }

    private static List<String> choices(ResourceLocation dimension) {
        List<String> names = new ArrayList<>(ContentEnvironments.names(dimension));
        names.add(ContentEnvironments.DEFAULT);
        return names;
    }

    private static int set(CommandContext<CommandSourceStack> context, String name, boolean on) {
        CommandSourceStack source = context.getSource();
        ResourceLocation dimension = ResourceLocationArgument.getId(context, "dimension");
        String asked = Settings.lower(StringArgumentType.getString(context, "name"));
        CommandShared.ran(source, name, "environment " + dimension + " " + asked + (on ? "" : " off"));
        if (!choices(dimension).contains(asked)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noenvironment", dimension.toString(), asked)); }
        ContentEnvironments.set(source.getServer(), dimension, asked, on);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(on ? "rdpl.command.environmentset" : "rdpl.command.environmentoff", dimension.toString(), asked));
        return 1;
    }

    private static int list(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "environment");
        if (ContentEnvironments.dimensions().isEmpty()) { CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.noenvironments")); }
        for (ResourceLocation dimension : ContentEnvironments.dimensions()) { CommandShared.send(source, ChatFormatting.WHITE, CommandShared.tr("rdpl.command.environments", dimension.toString(), String.join(" + ", ContentEnvironments.active(dimension)), String.join(", ", ContentEnvironments.names(dimension))).append(seasonNote(dimension))); }
        return ContentEnvironments.dimensions().size();
    }

    static MutableComponent seasonNote(ResourceLocation dimension) {
        SeasonState state = ContentSeasons.state(dimension);
        return state == null ? Component.empty() : CommandShared.tr("rdpl.command.seasonnote", state.name(), state.dayInSeason() + 1, state.daysPerSeason());
    }

    static LiteralArgumentBuilder<CommandSourceStack> season(String name) {
        return Commands.literal("season").requires(source -> source.hasPermission(CommandShared.MODERATOR))
                .then(Commands.argument("dimension", ResourceLocationArgument.id()).suggests((context, suggestions) -> SharedSuggestionProvider.suggestResource(seasonal(), suggestions))
                        .executes(context -> season(context, name, null))
                        .then(Commands.argument("season", StringArgumentType.word()).suggests((context, suggestions) -> SharedSuggestionProvider.suggest(seasonNames(ResourceLocationArgument.getId(context, "dimension")), suggestions))
                                .executes(context -> season(context, name, StringArgumentType.getString(context, "season")))));
    }

    private static List<ResourceLocation> seasonal() {
        List<ResourceLocation> found = new ArrayList<>();
        for (DimensionDef def : ContentDimensions.all()) {
            if (ContentSeasons.def(def.key()) != null) { found.add(def.key()); }
        }
        return found;
    }

    private static List<String> seasonNames(ResourceLocation dimension) {
        List<String> names = new ArrayList<>();
        SeasonDef def = ContentSeasons.def(dimension);
        if (def != null) {
            for (List<String> group : def.order()) { names.add(group.getFirst()); }
        }
        return names;
    }

    private static int season(CommandContext<CommandSourceStack> context, String name, @Nullable String asked) {
        CommandSourceStack source = context.getSource();
        ResourceLocation dimension = ResourceLocationArgument.getId(context, "dimension");
        CommandShared.ran(source, name, "season " + dimension + (asked == null ? "" : " " + asked));
        SeasonDef def = ContentSeasons.def(dimension);
        if (def == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noseasons", dimension.toString())); }
        if (asked != null) {
            int index = def.indexOf(asked);
            if (index < 0) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noseason", dimension.toString(), asked)); }
            if (!ContentSeasons.set(source.getServer(), dimension, index)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.seasonfixed", dimension.toString())); }
        }
        SeasonState state = ContentSeasons.state(dimension);
        if (state == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noseasons", dimension.toString())); }
        CommandShared.send(source, asked == null ? ChatFormatting.WHITE : ChatFormatting.GREEN, CommandShared.tr(asked == null ? "rdpl.command.season" : "rdpl.command.seasonset", dimension.toString(), state.name(), state.dayInSeason() + 1, state.daysPerSeason(), state.index() + 1, state.count()));
        return 1;
    }
}
