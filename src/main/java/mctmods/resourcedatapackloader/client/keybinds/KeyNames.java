package mctmods.resourcedatapackloader.client.keybinds;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT) public final class KeyNames {
    private static final String PREFIX = "key.keyboard.";
    private static final Map<String, String> ALIASES = new HashMap<>();

    static {
        ALIASES.put("left.shift", "LSHIFT");
        ALIASES.put("right.shift", "RSHIFT");
        ALIASES.put("left.control", "LCONTROL");
        ALIASES.put("right.control", "RCONTROL");
        ALIASES.put("left.alt", "LMENU");
        ALIASES.put("right.alt", "RMENU");
        ALIASES.put("enter", "RETURN");
        ALIASES.put("backspace", "BACK");
        ALIASES.put("page.up", "PRIOR");
        ALIASES.put("page.down", "NEXT");
        ALIASES.put("caps.lock", "CAPITAL");
        ALIASES.put("grave.accent", "GRAVE");
        ALIASES.put("left.bracket", "LBRACKET");
        ALIASES.put("right.bracket", "RBRACKET");
        ALIASES.put("equal", "EQUALS");
        ALIASES.put("keypad.enter", "NUMPADENTER");
    }

    private KeyNames() {}

    public static int code(String key) {
        if (!key.startsWith(PREFIX)) { return Keyboard.KEY_NONE; }
        String name = key.substring(PREFIX.length());
        String alias = ALIASES.get(name);
        if (alias != null) { return Keyboard.getKeyIndex(alias); }
        String plain = name.startsWith("keypad.") ? "NUMPAD" + name.substring("keypad.".length()) : name;
        return Keyboard.getKeyIndex(plain.replace('.', '_').toUpperCase(Locale.ROOT));
    }
}
