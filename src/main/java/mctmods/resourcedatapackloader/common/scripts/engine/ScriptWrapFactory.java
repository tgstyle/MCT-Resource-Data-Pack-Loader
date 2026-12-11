package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.WrapFactory;
import mctmods.resourcedatapackloader.core.rhino.lc.type.TypeInfo;

import net.minecraft.item.ItemStack;

public final class ScriptWrapFactory extends WrapFactory {
    public ScriptWrapFactory() {
        setJavaPrimitiveWrap(false);
    }

    @Override public Scriptable wrapAsJavaObject(Context cx, Scriptable scope, Object javaObject, TypeInfo staticType) {
        if (javaObject instanceof ItemStack) { return new ScriptStackWrapper(scope, (ItemStack) javaObject, staticType); }
        return super.wrapAsJavaObject(cx, scope, javaObject, staticType);
    }
}
