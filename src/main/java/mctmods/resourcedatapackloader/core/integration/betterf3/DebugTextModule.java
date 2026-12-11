package mctmods.resourcedatapackloader.core.integration.betterf3;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;

import com.worador.f3hud.InfoModule;
import com.worador.f3hud.ModConfig;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class DebugTextModule extends InfoModule {
    private final boolean right;

    private DebugTextModule(boolean right) { this.right = right; }

    public static void addTo(List<InfoModule> left, List<InfoModule> right) {
        left.add(new DebugTextModule(false));
        right.add(new DebugTextModule(true));
    }

    @Override public List<InfoLine> getLines() {
        List<InfoLine> lines = new ArrayList<>();
        for (String text : ClientEventRunner.debugLines(right)) { lines.add(new InfoLine("", text, ModConfig.colors.colorDefault)); }
        return lines;
    }

    @Override public String getName() { return "Resource Data Pack Loader"; }
}
