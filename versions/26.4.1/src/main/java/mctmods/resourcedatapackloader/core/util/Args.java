package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.arguments.ArgumentType;
import net.minecraft.commands.arguments.DoubleArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;

public final class Args {
    private Args() {}

    public static ArgumentType<String> word() { return StringArgument.word(); }

    public static ArgumentType<String> string() { return StringArgument.string(); }

    public static ArgumentType<String> greedyString() { return StringArgument.greedyString(); }

    public static ArgumentType<Integer> integer() { return IntegerArgument.integer(); }

    public static ArgumentType<Integer> integer(int min) { return IntegerArgument.integer(min); }

    public static ArgumentType<Integer> integer(int min, int max) { return IntegerArgument.integer(min, max); }

    public static ArgumentType<Double> doubleArg() { return DoubleArgument.doubleArg(); }
}
