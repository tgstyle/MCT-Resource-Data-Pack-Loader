package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraftforge.common.MinecraftForge;

final class AstralPerk implements AdapterTarget {
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, AstralPerkLinks> removed = new IdentityHashMap<>();
    @Nullable private AstralPerkOp pending;

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object perk : AstralPerkTree.perks()) { fresh.add(new AdapterEntry(perk)); }
        if (pending != null) { fresh.add(new AdapterEntry(pending)); }
        pending = null;
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object key = ((AdapterEntry) entry).key;
        return key instanceof AstralPerkOp ? Collections.emptyList() : Collections.singletonList(AstralPerkTree.id(key).replace(':', '.'));
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object key = ((AdapterEntry) entry).key;
        if (key instanceof AstralPerkOp) { return Collections.emptyList(); }
        return Arrays.asList(AstralPerkTree.id(key).replace(':', '.'), AdapterReflect.call(AdapterReflect.call(key, "getCategory"), "getUnlocalizedName"));
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object key = ((AdapterEntry) entry).key;
        if (key instanceof AstralPerkOp) {
            ((AstralPerkOp) key).revert();
            return 0;
        }
        if (AstralPerkTree.perk(AstralPerkTree.id(key)) != key) { return -1; }
        AstralPerkLinks links = new AstralPerkLinks();
        try { AstralPerkTree.unregister(key); }
        catch (ReflectiveOperationException | RuntimeException ex) {
            links.restore();
            MinecraftForge.EVENT_BUS.register(key);
            throw ex;
        }
        removed.put(entry, links);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AstralPerkLinks links = removed.remove(entry);
        if (links == null) { return; }
        links.restore();
        MinecraftForge.EVENT_BUS.register(((AdapterEntry) entry).key);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        AstralPerkOp made = AstralPerkOps.read(entry, where);
        if (made == null) { return; }
        try { made.apply(); }
        catch (ReflectiveOperationException | RuntimeException ex) {
            made.revert();
            Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
            throw new IllegalStateException(cause.toString(), cause);
        }
        pending = made;
    }
}
