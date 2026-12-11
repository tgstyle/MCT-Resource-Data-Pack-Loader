package mctmods.resourcedatapackloader.common.hud;

import java.util.List;

public record HudDef(String id, String anchor, int offsetX, int offsetY, HudShow show, List<HudPart> parts) {}
