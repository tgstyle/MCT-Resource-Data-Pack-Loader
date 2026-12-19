package mctmods.resourcedatapackloader.core.util;

import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionSet;

public final class Gates {
    private Gates() {}

    public static Predicate<CommandSourceStack> when(Predicate<PermissionSet> rule) { return source -> rule.test(source.permissions()); }

    public static Predicate<CommandSourceStack> byOrigin(BiPredicate<PermissionSet, Boolean> rule) { return source -> rule.test(source.permissions(), source.source instanceof ServerPlayer); }
}
