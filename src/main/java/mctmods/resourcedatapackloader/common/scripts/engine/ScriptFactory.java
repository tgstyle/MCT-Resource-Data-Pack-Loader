package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.ContextFactory;
import mctmods.resourcedatapackloader.core.rhino.WrapFactory;

public class ScriptFactory extends ContextFactory {
    private static final int OBSERVER_THRESHOLD = 10000;
    private static final int MAX_STACK_DEPTH = 200;
    private static final WrapFactory WRAP_FACTORY = new ScriptWrapFactory();

    private static final class TimedContext extends Context {
        private long deadline;

        private TimedContext(ContextFactory factory) {
            super(factory);
        }
    }

    static long limitMs() { return Math.max(1, Config.scripts.timeLimitMs); }

    public static void arm(Context cx) {
        ((TimedContext) cx).deadline = System.nanoTime() + limitMs() * 1_000_000L;
    }

    @Override
    protected Context makeContext() {
        TimedContext cx = new TimedContext(this);
        cx.setInterpretedMode(true);
        cx.setInstructionObserverThreshold(OBSERVER_THRESHOLD);
        cx.setMaximumInterpreterStackDepth(MAX_STACK_DEPTH);
        cx.setWrapFactory(WRAP_FACTORY);
        return cx;
    }

    @Override
    protected void observeInstructionCount(Context cx, int instructionCount) {
        if (System.nanoTime() > ((TimedContext) cx).deadline) {
            throw ScriptTimeout.INSTANCE;
        }
    }
}
