package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.syncdata.DataSets;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public final class DialogDef {
    public final String key;
    public final String start;
    @Nullable public final String title;
    @Nullable public final String icon;
    @Nullable public final String color;
    @Nullable public final String image;
    @Nullable public final Boolean background;
    @Nullable public final String font;
    @Nullable public final String titleColor;
    @Nullable public final String textColor;
    @Nullable public final String replyColor;
    @Nullable public final String hoverColor;
    @Nullable public final String hoverBackground;
    @Nullable public final Boolean history;
    public final List<String> requires;
    public final Map<String, Node> nodes;
    public final List<Start> starts;
    public final RunSpec opens;
    public final RunSpec closes;

    public DialogDef(String key, String start, @Nullable String title, @Nullable String icon, @Nullable String color, @Nullable String image, @Nullable Boolean background, @Nullable String font, @Nullable String titleColor, @Nullable String textColor, @Nullable String replyColor, @Nullable String hoverColor, @Nullable String hoverBackground, @Nullable Boolean history, List<String> requires, Map<String, Node> nodes, List<Start> starts, RunSpec opens, RunSpec closes) {
        this.starts = starts;
        this.opens = opens;
        this.closes = closes;
        this.key = key;
        this.start = start;
        this.title = title;
        this.icon = icon;
        this.color = color;
        this.image = image;
        this.background = background;
        this.font = font;
        this.titleColor = titleColor;
        this.textColor = textColor;
        this.replyColor = replyColor;
        this.hoverColor = hoverColor;
        this.hoverBackground = hoverBackground;
        this.history = history;
        this.requires = requires;
        this.nodes = nodes;
    }

    public static final class Start {
        public final String node;
        @Nullable public final CardWhen when;

        public Start(String node, @Nullable CardWhen when) {
            this.node = node;
            this.when = when;
        }
    }

    public static final class Node {
        @Nullable public final String title;
        public final List<String> lines;
        public final List<Reply> replies;

        public Node(@Nullable String title, List<String> lines, List<Reply> replies) {
            this.title = title;
            this.lines = lines;
            this.replies = replies;
        }
    }

    public static final class Reply {
        public final String text;
        public final String target;
        public final String card;
        public final RunSpec runs;
        @Nullable public final CardWhen when;
        public final boolean close;
        public final boolean trade;
        public final DataSets sets;
        public final ItemStack takes;
        public final String loot;

        public Reply(String text, String target, String card, RunSpec runs, @Nullable CardWhen when, boolean close, boolean trade, DataSets sets, ItemStack takes, String loot) {
            this.takes = takes;
            this.loot = loot;
            this.text = text;
            this.target = target;
            this.card = card;
            this.runs = runs;
            this.when = when;
            this.close = close;
            this.trade = trade;
            this.sets = sets;
        }
    }
}
