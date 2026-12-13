package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.common.scripts.ClientMessages;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptDrive;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientSend {
    private static final Pattern NAME = Pattern.compile("[a-z0-9_.-]+:[a-z0-9_./-]+");

    private ClientSend() {}

    public static void send(String name, @Nullable Object values) {
        if (name.length() > ClientMessages.MAX_NAME || !NAME.matcher(name).matches()) { throw new IllegalArgumentException("rdpl.send: the name " + name + " must be <namespace>:<path> in lower case and at most " + ClientMessages.MAX_NAME + " characters, so nothing is sent"); }
        JsonObject json = new JsonObject();
        for (Map.Entry<String, Object> entry : ScriptDrive.plain(values).entrySet()) { json.add(entry.getKey(), primitive(name, entry.getKey(), entry.getValue())); }
        String text = json.toString();
        if (text.getBytes(StandardCharsets.UTF_8).length > ClientMessages.MAX_JSON) { throw new IllegalArgumentException("rdpl.send: the values of " + name + " are over " + ClientMessages.MAX_JSON + " bytes, so nothing is sent"); }
        RDPLNetwork.sendScript(name, text);
    }

    private static JsonPrimitive primitive(String name, String key, Object value) {
        if (value instanceof Boolean) { return new JsonPrimitive((Boolean) value); }
        if (value instanceof Number) {
            double number = ((Number) value).doubleValue();
            return number == Math.rint(number) && Math.abs(number) < 1.0E15D ? new JsonPrimitive((long) number) : new JsonPrimitive(number);
        }
        if (value instanceof CharSequence) { return new JsonPrimitive(value.toString()); }
        throw new IllegalArgumentException("rdpl.send: " + key + " of " + name + " is a " + value.getClass().getSimpleName() + "; a message holds text, numbers and true/false only, so nothing is sent");
    }
}
