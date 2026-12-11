package mctmods.resourcedatapackloader.common.hud;

import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.DataText;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;

import javax.annotation.Nullable;

public final class HudValue {
    private static final String BARE = "\\{([^{}:|]+)(\\|[^{}]*)?}";
    private final String text;
    @Nullable private final String single;

    private HudValue(String text, @Nullable String single) {
        this.text = text;
        this.single = single;
    }

    public static HudValue of(String raw) {
        String text = raw.trim().replaceAll(BARE, DataText.OPEN + "$1$2}");
        boolean whole = text.startsWith(DataText.OPEN) && text.indexOf('}') == text.length() - 1;
        return new HudValue(text, whole ? text.substring(DataText.OPEN.length(), text.length() - 1) : null);
    }

    public String text(DataReader reader) { return DataText.fill(text, reader); }

    public double number(DataReader reader) {
        if (single == null) { return parse(text(reader)); }
        SyncValue held = reader.known() ? reader.get(DataText.name(single)) : null;
        if (held == null) { return parse(DataText.fallback(single)); }
        return held.kind == SyncValue.NUMBER ? held.number : parse(held.display);
    }

    private static double parse(String value) {
        try { return Double.parseDouble(value.trim()); }
        catch (NumberFormatException ex) { return 0.0D; }
    }
}
