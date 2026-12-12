package mctmods.resourcedatapackloader.client.integration.betterf3;

import mctmods.resourcedatapackloader.client.events.DebugLines;

import javax.annotation.Nonnull;
import me.cominixo.betterf3.modules.EmptyModule;
import me.cominixo.betterf3.utils.DebugLine;
import me.cominixo.betterf3.utils.PositionEnum;
import net.minecraft.client.Minecraft;

public abstract class DebugTextModule extends EmptyModule {
    private final boolean right;

    DebugTextModule(boolean right) {
        super(true);
        this.right = right;
    }

    public static void register() {
        new DebugTextLeftModule().init(PositionEnum.LEFT);
        new DebugTextRightModule().init(PositionEnum.RIGHT);
    }

    @Override public boolean updatesEveryFrame() { return true; }

    @Override public void update(@Nonnull Minecraft game) {
        lines.clear();
        for (String text : DebugLines.lines(right)) {
            DebugLine line = new DebugLine("");
            line.value(text);
            line.inReducedDebug = true;
            lines.add(line);
        }
    }
}
