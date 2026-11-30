package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import java.util.Collection;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;

final class DimensionsReport {
    private DimensionsReport() {}

    static void run(CommandSourceStack source) {
        Collection<DimensionDef> defs = ContentDimensions.all();
        if (defs.isEmpty()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.nodims"));
            return;
        }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.dims", defs.size()));
        for (DimensionDef def : defs) {
            boolean live = source.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, def.key())) != null;
            CommandShared.send(source, live ? ChatFormatting.WHITE : ChatFormatting.GRAY, Component.literal("  " + def.key()).append(CommandShared.tr("rdpl.command.dimsline", def.terrain(), def.biomeSource()))
                    .append(CommandShared.tr(live ? "rdpl.command.registered" : "rdpl.command.unregistered")));
            CommandShared.send(source, ChatFormatting.GRAY, Component.literal("    ").append(CommandShared.tr("rdpl.command.dimsdetail", traits(def.traits()), environments(def), CommandShared.tr(ContentDimensions.existing(def.key()) ? "rdpl.command.dimsoverlay" : "rdpl.command.dimsown")))
                    .append(CommandEnvironments.seasonNote(def.key())));
        }
    }

    private static MutableComponent traits(DimensionTraitsDef traits) {
        return CommandShared.tr("rdpl.command.dimstraits", traits.gravity(), traits.fallDamage(), traits.arrowGravity(), traits.dayLength(), traits.precipitation(), traits.snow());
    }

    private static String environments(DimensionDef def) {
        String names = String.join(", ", ContentEnvironments.names(def.key()));
        return names.isEmpty() ? "-" : names + " (" + String.join(" + ", ContentEnvironments.active(def.key())) + ")";
    }
}
