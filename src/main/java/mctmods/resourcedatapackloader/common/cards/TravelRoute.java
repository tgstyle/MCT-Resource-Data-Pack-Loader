package mctmods.resourcedatapackloader.common.cards;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class TravelRoute {
    public static final String ROCKET = "rocket";
    public static final String PORTAL = "portal";
    public static final String PORTWAY = "portway";
    public static final String COMMAND = "command";
    public static final List<String> ROUTES = Collections.unmodifiableList(Arrays.asList(ROCKET, PORTAL, PORTWAY, COMMAND));
    private static final ThreadLocal<String> CURRENT = new ThreadLocal<>();

    private TravelRoute() {}

    @Nullable public static String enter(String route) {
        String before = CURRENT.get();
        CURRENT.set(route);
        return before;
    }

    public static void leave(@Nullable String before) {
        if (before == null) { CURRENT.remove(); }
        else { CURRENT.set(before); }
    }

    public static String take() {
        String route = CURRENT.get();
        CURRENT.remove();
        return route == null ? COMMAND : route;
    }
}
