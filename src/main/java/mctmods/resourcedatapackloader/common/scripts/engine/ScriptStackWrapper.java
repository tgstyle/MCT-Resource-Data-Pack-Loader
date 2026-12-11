package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.common.scripts.ScriptValues;
import mctmods.resourcedatapackloader.core.rhino.BaseFunction;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.NativeJavaObject;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.lc.type.TypeInfo;

import java.io.Serial;
import net.minecraft.world.item.ItemStack;

public final class ScriptStackWrapper extends NativeJavaObject {
    @Serial private static final long serialVersionUID = 1L;
    private static final String SAVE = "save";

    public ScriptStackWrapper(Scriptable scope, ItemStack stack, TypeInfo staticType) { super(scope, stack, staticType); }

    @Override public boolean has(String name, Scriptable start) { return SAVE.equals(name) || super.has(name, start); }

    @Override public Object get(String name, Scriptable start) {
        if (!SAVE.equals(name)) { return super.get(name, start); }
        return new Save((ItemStack) javaObject, parent);
    }

    private static final class Save extends BaseFunction {
        @Serial private static final long serialVersionUID = 1L;
        private final transient ItemStack stack;

        private Save(ItemStack stack, Scriptable scope) {
            super(scope, ScriptableObject.getFunctionPrototype(scope));
            this.stack = stack;
        }

        @Override public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
            return Context.javaToJS(stack.saveOptional(ScriptValues.registries("stack.save()")), scope);
        }
    }
}
