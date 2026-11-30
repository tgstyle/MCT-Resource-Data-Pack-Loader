package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.PlayerTeam;

public final class Immunity {
    private final Identifier owner;
    private final String effect;
    private final List<String> items;
    private final Set<String> teams;
    private boolean effectKnown;
    @Nullable private Holder<MobEffect> resolvedEffect;
    @Nullable private List<ItemMatch> matches;

    public Immunity(Identifier owner, String effect, Set<String> items, Set<String> teams) {
        this.owner = owner;
        this.effect = effect;
        this.items = new ArrayList<>(items);
        this.teams = teams;
    }

    public static Immunity parse(Identifier owner, JsonObject json) {
        return new Immunity(owner, Json.getString(json, "immunity", "").trim(), named(json, "immuneItems"), named(json, "immuneTeams"));
    }

    private static Set<String> named(JsonObject json, String key) {
        Set<String> found = new LinkedHashSet<>();
        for (String name : Json.strings(json, key)) {
            if (!name.trim().isEmpty()) { found.add(name.trim()); }
        }
        return found;
    }

    public boolean covers(LivingEntity entity) {
        if (!effect.isEmpty()) {
            Holder<MobEffect> immune = effect();
            if (immune != null && entity.hasEffect(immune)) { return true; }
        }
        return wears(entity) || onTeam(entity);
    }

    @Nullable private Holder<MobEffect> effect() {
        if (!effectKnown) {
            resolvedEffect = Registered.holder(BuiltInRegistries.MOB_EFFECT, Identifier.tryParse(effect));
            effectKnown = true;
        }
        return resolvedEffect;
    }

    private boolean wears(LivingEntity entity) {
        if (items.isEmpty()) { return false; }
        List<ItemMatch> immune = matches();
        for (EquipmentSlot slot : EquipmentSlot.VALUES) {
            if ((slot.getType() == EquipmentSlot.Type.HAND || slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) && anyMatches(immune, entity.getItemBySlot(slot))) { return true; }
        }
        for (ItemStack stack : ContentCurios.worn(entity, held -> !held.isEmpty())) {
            if (anyMatches(immune, stack)) { return true; }
        }
        return false;
    }

    private static boolean anyMatches(List<ItemMatch> immune, ItemStack stack) {
        for (ItemMatch match : immune) {
            if (match.matches(stack)) { return true; }
        }
        return false;
    }

    private List<ItemMatch> matches() {
        if (matches == null) {
            List<ItemMatch> parsed = new ArrayList<>();
            for (String text : items) {
                ItemMatch match = ItemMatch.parse(owner, text);
                if (match != null) { parsed.add(match); }
            }
            matches = Collections.unmodifiableList(parsed);
        }
        return matches;
    }

    private boolean onTeam(LivingEntity entity) {
        if (teams.isEmpty()) { return false; }
        PlayerTeam team = Scores.teamOf(entity);
        return team != null && teams.contains(team.getName());
    }
}
