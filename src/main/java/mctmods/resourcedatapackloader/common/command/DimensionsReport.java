package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.Map;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.DimensionManager;

final class DimensionsReport {
    private DimensionsReport() {}

    static void run(ICommandSender sender) {
        Map<ResourceLocation, DimensionDef> defs = ContentDimensions.all();
        if (defs.isEmpty()) {
            CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.nodims"));
            return;
        }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.dims", defs.size()));
        for (Map.Entry<ResourceLocation, DimensionDef> entry : defs.entrySet()) {
            DimensionDef def = entry.getValue();
            boolean live = DimensionManager.isDimensionRegistered(def.id);
            CommandShared.send(sender, live ? TextFormatting.WHITE : TextFormatting.GRAY, "  " + entry.getKey() + TextFormatting.GRAY
                    + Lang.tr(sender, "rdpl.command.dimsline", def.id, def.terrain, def.biomeSource)
                    + Lang.tr(sender, live ? "rdpl.command.registered" : "rdpl.command.unregistered"));
            CommandShared.send(sender, TextFormatting.GRAY, "    " + Lang.tr(sender, "rdpl.command.dimsdetail", traits(sender, def.traits), environments(def), ContentDimensions.overlay(def.id) == null ? Lang.tr(sender, "rdpl.command.dimsown") : Lang.tr(sender, "rdpl.command.dimsoverlay")) + EnvironmentCommand.seasonNote(sender, def.id));
        }
    }

    private static String traits(ICommandSender sender, DimensionTraitsDef traits) {
        return Lang.tr(sender, "rdpl.command.dimstraits", traits.gravity, traits.fallDamage, traits.arrowGravity, traits.dayLength, traits.precipitation, traits.snow);
    }

    private static String environments(DimensionDef def) {
        String names = String.join(", ", ContentEnvironments.names(def));
        return names.isEmpty() ? "-" : names + " (" + String.join(" + ", ContentEnvironments.active(def.id)) + ")";
    }
}
