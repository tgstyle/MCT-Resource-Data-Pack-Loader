package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.board.ContentTurns;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.DataText;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.network.CardMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;

public final class CardSend {
    private static final int FADE_IN = 10;
    private static final int FADE_OUT = 20;
    private static final String TEXT = "{text}";
    private static final Pattern SCORE = Pattern.compile("\\{score:([^}]+)}");
    private static final Map<UUID, List<CardLook>> HELD = PlayerLogout.track(new HashMap<>());

    private CardSend() {}

    static void dress(CardLook look, CardRule rule, ServerPlayer subject, Map<String, String> args) {
        List<String> said = look.lines;
        look.title = fill(rule.title != null ? rule.title : look.title, subject, said, args);
        if (!rule.sound.isEmpty()) { look.sound = rule.sound; }
        if (rule.lines != null) {
            List<String> lines = new ArrayList<>();
            for (String line : rule.lines) {
                if (TEXT.equals(line.trim())) { lines.addAll(said); }
                else { lines.add(fill(line, subject, said, args)); }
            }
            look.lines = lines;
        }
        if (rule.icon != null) { look.icon = rule.icon.isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(ResourceLocation.tryParse(rule.key), rule.icon, 1); }
        if (rule.color != null && !rule.color.isEmpty()) { look.background = ContentParser.color(rule.color, "card rule " + rule.key) & 0xFFFFFF; }
        if (rule.image != null) { look.image = rule.image; }
        if (rule.background != null) { look.panel = rule.background; }
        if (rule.font != null) { look.font = rule.font; }
        if (rule.style != null) { look.style = rule.style; }
        if (rule.ticks > 0) { look.ticks = rule.ticks; }
    }

    public static String fill(String line, ServerPlayer subject, List<String> said) { return fill(line, subject, said, Map.of()); }

    private static String fill(String line, ServerPlayer subject, List<String> said, Map<String, String> args) {
        if (line.indexOf('{') < 0) { return line; }
        String given = line;
        for (Map.Entry<String, String> arg : args.entrySet()) { given = given.replace("{" + arg.getKey() + "}", arg.getValue()); }
        String team = Standing.teamOf(subject);
        String done = scores(given, subject).replace(TEXT, String.join(" ", said))
                .replace("{player}", subject.getName().getString())
                .replace("{team}", team)
                .replace("{teamName}", ContentTurns.shown(team))
                .replace("{winner}", "")
                .replace("{dim}", CardPlace.dimensionName(subject))
                .replace("{biome}", CardPlace.biomeName(subject))
                .replace("{day}", Long.toString(CardPlace.day(subject.level())));
        return done.contains(DataText.OPEN) ? DataText.fill(done, DataReader.server(subject)) : done;
    }

    private static String scores(String line, ServerPlayer subject) {
        Matcher found = SCORE.matcher(line);
        StringBuilder out = new StringBuilder();
        while (found.find()) {
            Integer points = Standing.score(subject, found.group(1).trim());
            found.appendReplacement(out, Integer.toString(points == null ? 0 : points));
        }
        found.appendTail(out);
        return out.toString();
    }

    static List<ServerPlayer> audience(CardRule rule, ServerPlayer subject) {
        if (CardRule.PLAYER.equals(rule.audience)) { return List.of(subject); }
        List<ServerPlayer> shown = new ArrayList<>();
        String team = Standing.teamOf(subject);
        for (ServerPlayer player : subject.server.getPlayerList().getPlayers()) {
            if (CardRule.DIMENSION.equals(rule.audience) && player.level() != subject.level()) { continue; }
            if (CardRule.TEAM.equals(rule.audience) && (team.isEmpty() ? player != subject : !team.equals(Standing.teamOf(player)))) { continue; }
            shown.add(player);
        }
        return shown;
    }

    static void send(CardLook look, ServerPlayer player) {
        if (ContentIntroPlay.reading(player.getUUID())) {
            HELD.computeIfAbsent(player.getUUID(), k -> new ArrayList<>()).add(look);
            return;
        }
        if (!look.sound.isEmpty()) { ContentSounds.play(player, look.sound, SoundSource.MASTER); }
        switch (look.style) {
            case CardLook.CHAT -> chat(look, player);
            case CardLook.BAR -> player.displayClientMessage(Says.marked(String.join(" ", all(look)), look.chat), true);
            case CardLook.CENTER -> {
                if (RDPLNetwork.reaches(player)) { RDPLNetwork.sendCard(player, message(look, true)); }
                else { titles(look, player); }
            }
            default -> {
                if (Says.card() && RDPLNetwork.reaches(player)) { RDPLNetwork.sendCard(player, message(look, false)); }
                else { chat(look, player); }
            }
        }
    }

    private static CardMessage message(CardLook look, boolean center) { return new CardMessage(look.title, look.lines, look.icon, look.image, look.background, look.text, look.ticks, center, look.panel, look.font); }

    private static List<String> all(CardLook look) {
        List<String> all = new ArrayList<>();
        if (!look.title.isEmpty()) { all.add(look.title); }
        all.addAll(look.lines);
        return all;
    }

    private static void chat(CardLook look, ServerPlayer player) { for (String line : all(look)) { Says.line(player, look.chat, line); } }

    private static void titles(CardLook look, ServerPlayer player) {
        String subtitle = look.lines.isEmpty() ? "" : look.lines.getFirst();
        Says.title(player, FADE_IN, Math.max(1, look.ticks - FADE_IN - FADE_OUT), FADE_OUT, look.title, subtitle, look.chat);
    }

    static void release(ServerPlayer player) {
        List<CardLook> held = HELD.remove(player.getUUID());
        if (held == null) { return; }
        for (CardLook look : held) { send(look, player); }
    }
}
