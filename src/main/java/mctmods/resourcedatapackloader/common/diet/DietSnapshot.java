package mctmods.resourcedatapackloader.common.diet;

import java.util.Objects;
import java.util.Set;

public final class DietSnapshot {
    public final Set<String> eaten;
    public final int recent;

    public DietSnapshot(Set<String> eaten, int recent) {
        this.eaten = eaten;
        this.recent = recent;
    }

    @Override public boolean equals(Object other) { return other instanceof DietSnapshot && ((DietSnapshot) other).recent == recent && ((DietSnapshot) other).eaten.equals(eaten); }

    @Override public int hashCode() { return Objects.hash(eaten, recent); }
}
