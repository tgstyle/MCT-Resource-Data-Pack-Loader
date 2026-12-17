package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import java.util.ArrayList;
import java.util.List;

abstract class AstralResearchChange {
    abstract void apply() throws ReflectiveOperationException;

    abstract void revert() throws ReflectiveOperationException;

    abstract String describe() throws ReflectiveOperationException;

    static final class Move extends AstralResearchChange {
        private final Object node;
        private final int fromX;
        private final int fromZ;
        private final int toX;
        private final int toZ;

        Move(Object node, int fromX, int fromZ, int toX, int toZ) {
            this.node = node;
            this.fromX = fromX;
            this.fromZ = fromZ;
            this.toX = toX;
            this.toZ = toZ;
        }

        @Override void apply() throws ReflectiveOperationException { AstralResearchNodes.place(node, toX, toZ); }

        @Override void revert() throws ReflectiveOperationException { AstralResearchNodes.place(node, fromX, fromZ); }

        @Override String describe() throws ReflectiveOperationException { return AstralResearchNodes.nameOf(node) + " to " + toX + ", " + toZ; }
    }

    static final class Link extends AstralResearchChange {
        private final Object from;
        private final Object to;
        private final boolean joins;
        private List<Object> fromOther;
        private List<Object> toOther;

        Link(Object from, Object to, boolean joins) {
            this.from = from;
            this.to = to;
            this.joins = joins;
        }

        @Override void apply() throws ReflectiveOperationException {
            if (fromOther != null) {
                swap();
                return;
            }
            List<Object> fromLinks = AstralResearchNodes.links(from);
            List<Object> toLinks = AstralResearchNodes.links(to);
            fromOther = new ArrayList<>(fromLinks);
            toOther = new ArrayList<>(toLinks);
            if (joins) {
                toLinks.add(from);
                return;
            }
            fromLinks.removeIf(to::equals);
            toLinks.removeIf(from::equals);
        }

        @Override void revert() throws ReflectiveOperationException { swap(); }

        private void swap() throws ReflectiveOperationException {
            List<Object> fromLinks = AstralResearchNodes.links(from);
            List<Object> toLinks = AstralResearchNodes.links(to);
            fromOther = exchange(fromLinks, fromOther);
            toOther = exchange(toLinks, toOther);
        }

        private static List<Object> exchange(List<Object> live, List<Object> other) {
            List<Object> was = new ArrayList<>(live);
            live.clear();
            live.addAll(other);
            return was;
        }

        @Override String describe() throws ReflectiveOperationException { return AstralResearchNodes.nameOf(from) + " and " + AstralResearchNodes.nameOf(to); }
    }
}
