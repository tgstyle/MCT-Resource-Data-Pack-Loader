package mctmods.resourcedatapackloader.core.util;

import com.mojang.serialization.MapCodec;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionSet;
import org.jspecify.annotations.NullMarked;

public final class Gates {
    private Gates() {}

    public static Predicate<CommandSourceStack> when(Predicate<PermissionSet> rule) { return Commands.hasPermission(new Rule(rule)); }

    public static Predicate<CommandSourceStack> byOrigin(BiPredicate<PermissionSet, Boolean> rule) { return when(permissions -> rule.test(permissions, false)); }

    @NullMarked private record Rule(Predicate<PermissionSet> rule) implements PermissionCheck {
        @Override public boolean check(PermissionSet source) { return rule.test(source); }

        @Override public MapCodec<? extends PermissionCheck> codec() { return PermissionCheck.AlwaysPass.MAP_CODEC; }
    }
}
