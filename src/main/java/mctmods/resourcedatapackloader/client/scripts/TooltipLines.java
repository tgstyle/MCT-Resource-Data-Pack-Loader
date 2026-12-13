package mctmods.resourcedatapackloader.client.scripts;

import java.util.AbstractList;
import java.util.List;
import net.minecraft.network.chat.Component;

final class TooltipLines extends AbstractList<String> {
    private final List<Component> source;

    TooltipLines(List<Component> source) { this.source = source; }

    @Override public String get(int index) { return source.get(index).getString(); }

    @Override public int size() { return source.size(); }

    @Override public String set(int index, String line) {
        String old = source.get(index).getString();
        if (!old.equals(line)) { source.set(index, Component.literal(line)); }
        return old;
    }

    @Override public void add(int index, String line) {
        source.add(index, Component.literal(line));
        modCount++;
    }

    @Override public String remove(int index) {
        modCount++;
        return source.remove(index).getString();
    }
}
