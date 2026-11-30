package mctmods.resourcedatapackloader.common.pack.definitions.containers;

import java.util.List;

public record ContainerUpgradeDef(List<Path> paths, boolean consume, boolean carryLoot) {
    public static final ContainerUpgradeDef PLAIN = new ContainerUpgradeDef(List.of(), true, false);

    public enum Contents { CONTAINER, SLOTS, NBT }

    public record Path(String from, String to, String fromItem, String toItem, Contents contents, boolean linkedHalf, boolean fit, boolean strict, boolean carryState, String advancement, String gate) {
        public boolean item() { return !fromItem.isEmpty(); }
    }
}
