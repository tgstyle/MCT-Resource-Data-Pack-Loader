package mctmods.resourcedatapackloader.client.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class ClientRecipeLocks {
    private static Set<String> barred = Collections.emptySet();
    @Nullable private static Runnable listing;

    private ClientRecipeLocks() {}

    public static void receive(List<String> ids) {
        barred = new HashSet<>(ids);
        refresh();
    }

    public static boolean hides(ResourceLocation id) { return barred.contains(id.toString()); }

    public static void listing(Runnable apply) { listing = apply; }

    public static void clear() {
        if (barred.isEmpty()) { return; }
        barred = Collections.emptySet();
        refresh();
    }

    private static void refresh() {
        if (listing != null) { listing.run(); }
    }
}
