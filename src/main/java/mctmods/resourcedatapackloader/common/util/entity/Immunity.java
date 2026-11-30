package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.util.ItemMatch;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ResourceLocation;

public final class Immunity {
    private final ResourceLocation owner;
    private final String potion;
    private final List<String> items;
    private final Set<String> teams;
    private boolean potionKnown;
    @Nullable private Potion resolvedPotion;
    @Nullable private List<ItemMatch> matches;

    public Immunity(ResourceLocation owner, String potion, Set<String> items, Set<String> teams) {
        this.owner = owner;
        this.potion = potion;
        this.items = new ArrayList<>(items);
        this.teams = teams;
    }

    public static Immunity parse(ResourceLocation owner, JsonObject json) {
        Set<String> items = new LinkedHashSet<>();
        for (String named : Json.strings(json, "immuneItems")) {
            if (!named.trim().isEmpty()) { items.add(named.trim()); }
        }
        Set<String> teams = new LinkedHashSet<>();
        for (String named : Json.strings(json, "immuneTeams")) {
            if (!named.trim().isEmpty()) { teams.add(named.trim()); }
        }
        return new Immunity(owner, Json.getString(json, "immunity", "").trim(), items, teams);
    }

    public boolean covers(EntityLivingBase entity) {
        if (!potion.isEmpty()) {
            Potion immune = potion();
            if (immune != null && entity.isPotionActive(immune)) { return true; }
        }
        return wears(entity) || onTeam(entity);
    }

    @Nullable private Potion potion() {
        if (!potionKnown) {
            resolvedPotion = Potion.getPotionFromResourceLocation(potion);
            potionKnown = true;
        }
        return resolvedPotion;
    }

    private boolean wears(EntityLivingBase entity) {
        if (items.isEmpty()) { return false; }
        List<ItemMatch> immune = matches();
        for (ItemStack stack : entity.getEquipmentAndArmor()) {
            if (anyMatches(immune, stack)) { return true; }
        }
        if (entity instanceof EntityPlayer) {
            for (ItemStack stack : Worn.baubles((EntityPlayer) entity)) {
                if (anyMatches(immune, stack)) { return true; }
            }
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

    private boolean onTeam(EntityLivingBase entity) {
        if (teams.isEmpty()) { return false; }
        ScorePlayerTeam team = ContentTeams.teamOf(entity.world, ContentTeams.memberName(entity));
        return team != null && teams.contains(team.getName());
    }
}
