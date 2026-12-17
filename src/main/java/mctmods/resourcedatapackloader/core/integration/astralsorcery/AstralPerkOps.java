package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Point;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

final class AstralPerkOps {
    private static final String NAMES = "add, disable, modify, move, connect, disconnect, levels";
    private static final List<String> MOVE_KEYS = Collections.unmodifiableList(Arrays.asList("op", "perk", "x", "y"));
    private static final List<String> LINK_KEYS = Collections.unmodifiableList(Arrays.asList("op", "perk", "to"));
    private static final List<String> MODIFY_KEYS = Collections.unmodifiableList(Arrays.asList("op", "perk", "multiplier"));

    private AstralPerkOps() {}

    @Nullable static AstralPerkOp read(JsonObject entry, String where) throws ReflectiveOperationException {
        String name = name(entry);
        if (name == null) { return AdapterJson.fail(where, "op must be one of " + NAMES); }
        switch (name) {
            case "add": return AstralPerkBuild.read(entry, where);
            case "disable": return AstralPerkDisable.read(entry, where);
            case "levels": return AstralPerkLevels.read(entry, where);
            case "move": return move(entry, where);
            case "modify": return modify(entry, where);
            case "connect": return link(entry, where, true);
            case "disconnect": return link(entry, where, false);
            default: return AdapterJson.fail(where, "op " + name + " is unknown, use one of " + NAMES);
        }
    }

    @Nullable static Object perkOf(JsonObject entry, String member, String where) throws ReflectiveOperationException {
        String id = Json.text(entry.get(member));
        Object perk = id == null ? null : AstralPerkTree.perk(id);
        return perk == null ? AdapterJson.fail(where, member + " " + id + " is not a perk in the tree") : perk;
    }

    @Nullable static Double decimal(JsonObject entry, String member, String where, double low) {
        JsonElement value = entry.get(member);
        if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
            double number = value.getAsDouble();
            if (number >= low && number <= 1000.0) { return number; }
        }
        return AdapterJson.fail(where, member + " must be a number from " + low + " to 1000.0");
    }

    @Nullable private static String name(JsonObject entry) {
        String text = Json.text(entry.get("op"));
        return text == null ? null : text.trim();
    }

    @Nullable private static AstralPerkOp move(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, MOVE_KEYS);
        Object perk = perkOf(entry, "perk", where);
        Integer x = AdapterJson.whole(entry, "x", where, -1000, 1000);
        Integer y = AdapterJson.whole(entry, "y", where, -1000, 1000);
        if (perk == null || x == null || y == null) { return null; }
        Point to = new Point(x, y);
        Object holder = AstralPerkTree.occupant(to, perk);
        if (holder != null) { return AdapterJson.fail(where, "point " + x + "," + y + " is taken by " + AstralPerkTree.id(holder)); }
        return new Move(perk, to);
    }

    @Nullable private static AstralPerkOp modify(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, MODIFY_KEYS);
        Object perk = perkOf(entry, "perk", where);
        Double factor = decimal(entry, "multiplier", where, 0.001);
        return perk == null || factor == null ? null : new Modify(perk, factor);
    }

    @Nullable private static AstralPerkOp link(JsonObject entry, String where, boolean join) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, LINK_KEYS);
        Object from = perkOf(entry, "perk", where);
        Object to = perkOf(entry, "to", where);
        if (from == null || to == null) { return null; }
        if (from == to) { return AdapterJson.fail(where, "perk and to name the same perk"); }
        return new Link(from, to, join);
    }

    private static final class Move implements AstralPerkOp {
        private final Object perk;
        private final Point to;
        @Nullable private Point from;

        Move(Object perk, Point to) {
            this.perk = perk;
            this.to = to;
        }

        @Override public void apply() throws ReflectiveOperationException {
            Point at = AstralPerkTree.offset(perk);
            from = new Point(at);
            at.setLocation(to);
        }

        @Override public void revert() throws ReflectiveOperationException {
            if (from != null) { AstralPerkTree.offset(perk).setLocation(from); }
        }
    }

    private static final class Modify implements AstralPerkOp {
        private final Object perk;
        private final double factor;
        @Nullable private AstralPerkState before;

        Modify(Object perk, double factor) {
            this.perk = perk;
            this.factor = factor;
        }

        @Override public void apply() throws ReflectiveOperationException {
            before = AstralPerkState.of(perk);
            AstralPerkPlayers.around(() -> {
                AstralPerkState.scale(perk, factor);
                AstralPerkState.forgetConverted(perk);
                AstralPerkTree.refresh(perk);
            });
        }

        @Override public void revert() throws ReflectiveOperationException {
            AstralPerkState saved = before;
            if (saved == null) { return; }
            AstralPerkPlayers.around(() -> {
                saved.restore();
                AstralPerkState.forgetConverted(perk);
                AstralPerkTree.refresh(perk);
            });
        }
    }

    private static final class Link implements AstralPerkOp {
        private final Object from;
        private final Object to;
        private final boolean join;
        @Nullable private AstralPerkLinks before;

        Link(Object from, Object to, boolean join) {
            this.from = from;
            this.to = to;
            this.join = join;
        }

        @Override public void apply() throws ReflectiveOperationException {
            before = new AstralPerkLinks();
            if (join) { AstralPerkTree.connect(from, to); }
            else { AstralPerkTree.disconnect(from, to); }
        }

        @Override public void revert() throws ReflectiveOperationException {
            if (before != null) { before.restore(); }
        }
    }
}
