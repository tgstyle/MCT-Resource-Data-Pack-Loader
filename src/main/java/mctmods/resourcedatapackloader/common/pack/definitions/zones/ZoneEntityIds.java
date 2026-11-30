package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class ZoneEntityIds {
    @Nullable private final List<String> allow;
    @Nullable private final List<String> deny;

    public ZoneEntityIds(@Nullable List<String> allow, @Nullable List<String> deny) {
        this.allow = allow;
        this.deny = deny;
    }

    public boolean refuses(ResourceLocation id, boolean denyAll) { return denyAll || (allow != null && !listed(allow, id)) || (deny != null && listed(deny, id)); }

    private static boolean listed(List<String> entries, ResourceLocation id) {
        String name = id.toString();
        for (String entry : entries) {
            if (entry.endsWith("*") ? name.startsWith(entry.substring(0, entry.length() - 1)) : entry.equals(name)) { return true; }
        }
        return false;
    }
}
