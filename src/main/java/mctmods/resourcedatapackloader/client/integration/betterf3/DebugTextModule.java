package mctmods.resourcedatapackloader.client.integration.betterf3;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;

import me.cominixo.betterf3.config.ModConfigFile;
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
        DebugTextModule left = new DebugTextLeftModule();
        DebugTextModule right = new DebugTextRightModule();
        left.init(PositionEnum.LEFT);
        right.init(PositionEnum.RIGHT);
        ModConfigFile.load(ModConfigFile.FileType.TOML);
        BaseModule.modules.remove(left);
        BaseModule.modulesRight.remove(right);
        if (BaseModule.modules.stream().noneMatch(DebugTextLeftModule.class::isInstance)) { BaseModule.modules.add(0, left); }
        if (BaseModule.modulesRight.stream().noneMatch(DebugTextRightModule.class::isInstance)) { BaseModule.modulesRight.add(0, right); }
    }

    @Override public void update(Minecraft game) {
        lines.clear();
        for (String text : ClientEventRunner.debugLines(right)) {
            DebugLine line = new DebugLine("rdpl", "%s%s", false);
            line.name("");
            line.value(text);
            line.inReducedDebug = true;
            lines.add(line);
        }
    }
}
