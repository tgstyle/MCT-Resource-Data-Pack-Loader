package mctmods.resourcedatapackloader.client.integration.betterf3;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;

import me.cominixo.betterf3.modules.BaseModule;
import me.cominixo.betterf3.utils.DebugLine;
import me.cominixo.betterf3.utils.PositionEnum;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.TextColor;

public abstract class DebugTextModule extends BaseModule {
    private final boolean right;

    DebugTextModule(boolean right) {
        this.right = right;
        defaultNameColor = TextColor.fromRgb(0xFFFFFF);
        defaultValueColor = TextColor.fromRgb(0xFFFFFF);
        nameColor = defaultNameColor;
        valueColor = defaultValueColor;
    }

    public static void register() {
        new DebugTextLeftModule().init(PositionEnum.LEFT);
        new DebugTextRightModule().init(PositionEnum.RIGHT);
    }

    @Override public void update(Minecraft game) {
        lines.clear();
        for (String text : ClientEventRunner.debugLines(right)) {
            DebugLine line = new DebugLine("");
            line.value(text);
            line.inReducedDebug = true;
            lines.add(line);
        }
    }
}
