package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

final class AdapterRun {
    private AdapterRun() {}

    static void apply(RecipeBridge bridge, BridgeLedger ledger, List<MachineRecipeFile> files) {
        BridgeAdapters.BridgeAdapter handler = bridge.handler();
        if (handler == null) { return; }
        for (MachineRecipeFile file : files) { removeEntries(bridge, handler, ledger, file); }
        for (MachineRecipeFile file : files) { addEntries(handler, ledger, file); }
    }

    static int removedBy(RecipeBridge bridge, RecipeSelector selector, BridgeLedger ledger) {
        BridgeAdapters.BridgeAdapter handler = bridge.handler();
        if (handler == null) { return 0; }
        List<Object> hits = new ArrayList<>();
        for (Object entry : handler.entries()) {
            if (entry != null && BridgeMatch.matches(bridge, entry, selector)) { hits.add(entry); }
        }
        return drop(handler, ledger, hits);
    }

    static void undo(RecipeBridge bridge, List<BridgeLedger.Record> journal) {
        BridgeAdapters.BridgeAdapter handler = bridge.handler();
        if (handler == null) { return; }
        for (int i = journal.size() - 1; i >= 0; i--) {
            BridgeLedger.Record record = journal.get(i);
            if (record instanceof BridgeLedger.Added) { handler.remove(((BridgeLedger.Added) record).entry()); }
            else if (record instanceof BridgeLedger.Removed) {
                BridgeLedger.Removed removed = (BridgeLedger.Removed) record;
                handler.restore(removed.entry(), removed.index());
            }
        }
    }

    private static void removeEntries(RecipeBridge bridge, BridgeAdapters.BridgeAdapter handler, BridgeLedger ledger, MachineRecipeFile file) {
        String where = "Machine recipes " + file.key();
        if (file.removeAll()) {
            List<Object> everything = new ArrayList<>();
            for (Object entry : handler.entries()) {
                if (entry != null) { everything.add(entry); }
            }
            drop(handler, ledger, everything);
        }
        for (JsonObject json : file.remove()) {
            BridgeMatch.Remove remove = BridgeMatch.Remove.read(json, where, handler.removeKeys());
            if (remove == null) { continue; }
            List<Object> hits = new ArrayList<>();
            for (Object entry : handler.entries()) {
                if (entry != null && BridgeMatch.matches(bridge, entry, remove) && handler.removeMatches(entry, json)) { hits.add(entry); }
            }
            drop(handler, ledger, hits);
        }
    }

    private static int drop(BridgeAdapters.BridgeAdapter handler, BridgeLedger ledger, List<Object> hits) {
        int dropped = 0;
        for (Object hit : hits) {
            int index = handler.remove(hit);
            if (index < 0) { continue; }
            ledger.record(new BridgeLedger.Removed(hit, null, index));
            dropped++;
        }
        return dropped;
    }

    private static void addEntries(BridgeAdapters.BridgeAdapter handler, BridgeLedger ledger, MachineRecipeFile file) {
        int index = 0;
        for (JsonObject entry : file.add()) {
            List<Object> before = handler.entries();
            Set<Object> seen = Collections.newSetFromMap(new IdentityHashMap<>());
            seen.addAll(before);
            handler.add(entry, "Machine recipes " + file.key() + " entry " + ++index);
            List<Object> after = handler.entries();
            Set<Object> kept = Collections.newSetFromMap(new IdentityHashMap<>());
            kept.addAll(after);
            for (int i = 0; i < before.size(); i++) {
                if (!kept.contains(before.get(i))) { ledger.record(new BridgeLedger.Removed(before.get(i), null, i)); }
            }
            for (Object now : after) {
                if (!seen.contains(now)) { ledger.record(new BridgeLedger.Added(now, null, 0)); }
            }
        }
    }
}
