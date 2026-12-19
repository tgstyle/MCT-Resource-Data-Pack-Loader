package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

public final class Args {
    private Args() {}

    public static ArgumentType<String> word() { return StringArgumentType.word(); }

    public static ArgumentType<String> string() { return StringArgumentType.string(); }

    public static ArgumentType<String> greedyString() { return StringArgumentType.greedyString(); }

    public static ArgumentType<Integer> integer() { return IntegerArgumentType.integer(); }

    public static ArgumentType<Integer> integer(int min) { return IntegerArgumentType.integer(min); }

    public static ArgumentType<Integer> integer(int min, int max) { return IntegerArgumentType.integer(min, max); }

    public static ArgumentType<Double> doubleArg() { return DoubleArgumentType.doubleArg(); }
}
