package mctmods.resourcedatapackloader.common.hud;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class HudPart {
    public static final String TEXT = "text";
    public static final String ICON = "icon";
    public static final String BAR = "bar";
    public static final String ITEM = "item";
    public static final String RECTANGLE = "rectangle";
    public static final String GRADIENT = "gradient";
    public static final String LINE = "line";
    public static final String SCRIPT = "script";
    private static final List<String> TYPES = Collections.unmodifiableList(Arrays.asList(TEXT, ICON, BAR, ITEM, RECTANGLE, GRADIENT, LINE, SCRIPT));
    private static final List<String> KEYS = keys();
    public final String type;
    public final HudValue text;
    public final HudValue value;
    public final HudValue max;
    public final int color;
    public final int back;
    public final float alpha;
    @Nullable public final ResourceLocation texture;
    public final ItemStack stack;
    public final int width;
    public final int height;
    public final int x;
    public final int y;
    public final int from;
    public final int to;
    public final boolean horizontal;
    public final int toX;
    public final int toY;
    @Nullable public final ScriptRef script;

    private HudPart(String type, JsonObject json, ResourceLocation key, @Nullable ScriptRef script) {
        String where = "HUD element " + key;
        this.type = type;
        this.script = script;
        this.text = HudValue.of(Json.getString(json, "text", ""));
        this.value = HudValue.of(Json.getString(json, "value", "0"));
        this.max = HudValue.of(Json.getString(json, "max", "100"));
        this.color = ContentTypes.rgb(Json.getString(json, "color", "#FFFFFF"), where);
        this.back = ContentTypes.rgb(Json.getString(json, "back", "#000000"), where);
        this.alpha = Math.max(0.0F, Math.min(1.0F, Json.getFloat(json, "alpha", 1.0F)));
        String texture = Json.trimmed(json, "texture", "");
        this.texture = texture.isEmpty() ? null : new ResourceLocation(texture);
        String item = Json.trimmed(json, "item", "");
        this.stack = item.isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(key, item, 1);
        this.width = Json.atLeast(json, "width", defaultWidth(type), 0);
        this.height = Json.atLeast(json, "height", defaultHeight(type), 0);
        this.x = Json.getInt(json, "x", 0);
        this.y = Json.getInt(json, "y", 0);
        this.from = ContentTypes.rgb(Json.getString(json, "from", "#FFFFFF"), where);
        this.to = ContentTypes.rgb(LINE.equals(type) ? "#000000" : Json.getString(json, "to", "#000000"), where);
        this.horizontal = "horizontal".equals(Json.getLowerString(json, "direction", "vertical"));
        JsonArray end = Json.getJsonArray(json, "to", new JsonArray());
        this.toX = LINE.equals(type) && end.size() == 2 ? end.get(0).getAsInt() : 0;
        this.toY = LINE.equals(type) && end.size() == 2 ? end.get(1).getAsInt() : 0;
    }

    private static List<String> keys() {
        List<String> keys = new ArrayList<>(Arrays.asList("type", "text", "value", "max", "color", "back", "alpha", "texture", "item", "width", "height", "x", "y", "from", "to", "direction"));
        keys.addAll(ScriptRef.KEYS);
        return Collections.unmodifiableList(keys);
    }

    private static int defaultWidth(String type) { return BAR.equals(type) ? 80 : SCRIPT.equals(type) ? 0 : ICON.equals(type) || ITEM.equals(type) ? 16 : LINE.equals(type) ? 1 : 16; }

    private static int defaultHeight(String type) { return BAR.equals(type) ? 8 : SCRIPT.equals(type) ? 0 : 16; }

    public boolean flows() { return !LINE.equals(type) && !SCRIPT.equals(type); }

    @Nullable public static HudPart read(ResourceLocation key, JsonObject json) {
        String type = Json.getLowerString(json, "type", "");
        if (!TYPES.contains(type)) {
            ContentLog.LOGGER.error("A HUD element {} has a part of type '{}', which is not one of {}, skipping the part", key, type, TYPES);
            return null;
        }
        Json.unknownKeys(json, "parts", KEYS);
        if (LINE.equals(type) && !(json.has("to") && json.get("to").isJsonArray() && json.getAsJsonArray("to").size() == 2)) {
            ContentLog.LOGGER.error("A HUD element {} has a line part without a to of two numbers, skipping the part", key);
            return null;
        }
        if (ITEM.equals(type) && Json.trimmed(json, "item", "").isEmpty() || ICON.equals(type) && !json.has("texture")) {
            ContentLog.LOGGER.error("A HUD element {} has a {} part without its {}, skipping the part", key, type, ITEM.equals(type) ? "item" : "texture");
            return null;
        }
        ScriptRef script = SCRIPT.equals(type) ? ScriptRef.read(key, json) : null;
        if (SCRIPT.equals(type) && script == null) {
            ContentLog.LOGGER.error("A HUD element {} has a script part without a usable script or scriptFile, skipping the part", key);
            return null;
        }
        return new HudPart(type, json, key, script);
    }
}
