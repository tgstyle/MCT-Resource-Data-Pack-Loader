package mctmods.resourcedatapackloader.common.hud;

import java.util.List;

public final class HudDef {
    public final String id;
    public final String anchor;
    public final int offsetX;
    public final int offsetY;
    public final HudShow show;
    public final List<HudPart> parts;

    public HudDef(String id, String anchor, int offsetX, int offsetY, HudShow show, List<HudPart> parts) {
        this.id = id;
        this.anchor = anchor;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.show = show;
        this.parts = parts;
    }
}
