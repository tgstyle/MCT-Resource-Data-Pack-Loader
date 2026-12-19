package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import java.lang.reflect.Field;
import net.minecraft.commands.CommandSourceStack;

final class CommandLocateLock {
    private CommandLocateLock() {}

    static void apply(CommandDispatcher<CommandSourceStack> dispatcher) {
        CommandNode<CommandSourceStack> locate = dispatcher.getRoot().getChild("locate");
        if (locate == null) { return; }
        try {
            Field requirement = CommandNode.class.getDeclaredField("requirement");
            requirement.setAccessible(true);
            requirement.set(locate, CommandShared.needs(CommandLocateLock::level));
        }
        catch (ReflectiveOperationException failed) { ContentLog.LOGGER.error("Could not put the locateLevel setting on /locate, so it stays at its vanilla level", failed); }
    }

    private static int level() { return Math.clamp(ContentControl.number(ContentControl.COMMANDS, "locateLevel", 2), 0, CommandShared.OPERATOR + 1); }
}
