package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.syncdata.DataSets;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;

public record DialogDef(String key, String start, @Nullable String title, @Nullable String icon, @Nullable String color, @Nullable String image, @Nullable Boolean background, @Nullable String font, @Nullable String titleColor, @Nullable String textColor, @Nullable String replyColor, @Nullable String hoverColor, @Nullable String hoverBackground, @Nullable Boolean history, List<String> requires, Map<String, Node> nodes, List<Start> starts, RunSpec opens, RunSpec closes) {
    public record Start(String node, @Nullable CardWhen when) {}

    public record Node(@Nullable String title, List<String> lines, List<Reply> replies) {}

    public record Reply(String text, String target, String card, RunSpec runs, @Nullable CardWhen when, boolean close, boolean trade, DataSets sets, ItemStack takes, String loot) {}
}
