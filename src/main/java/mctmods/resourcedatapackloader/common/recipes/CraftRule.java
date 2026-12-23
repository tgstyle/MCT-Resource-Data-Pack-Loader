package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

final class CraftRule {
    static final List<String> FILE_KEYS = Lists.plus(Arrays.asList("requires", "recipes", "when", "result", "remainders", "deny", "ingredients", "includeScripted", "hideInViewer", "tooltip", "hide"), ScriptRef.KEYS);
    private static final List<String> WHEN_KEYS = Lists.plus(LockCondition.keys("advancement", "dimensions"), ScriptRef.KEYS);
    private static final List<String> RESULT_KEYS = Collections.unmodifiableList(Arrays.asList("count", "copy", "from", "set"));
    private static final String KIND = "Craft rule";

    final RecipeSelector selector;
    final List<RecipeRemainders.Remainder> remainders;
    final boolean scripted;
    private final List<CraftIngredient> ingredients;
    @Nullable final ScriptRef script;
    @Nullable final ScriptRef whenScript;
    private final String id;
    private final String advancement;
    private final LockCondition condition;
    private final List<String> dimensions;
    private final String deny;
    @Nullable private final RecipeTransfer.Transfer copy;
    @Nullable private final NBTTagCompound set;
    private final int count;
    private final boolean hideInViewer;
    private final boolean hide;
    private final String tooltip;

    private CraftRule(String id, RecipeSelector selector, String advancement, LockCondition condition, List<String> dimensions, String deny, @Nullable RecipeTransfer.Transfer copy, @Nullable NBTTagCompound set, int count, List<RecipeRemainders.Remainder> remainders, @Nullable ScriptRef script, @Nullable ScriptRef whenScript, boolean scripted, List<CraftIngredient> ingredients, boolean hideInViewer, boolean hide, String tooltip) {
        this.hideInViewer = hideInViewer;
        this.hide = hide;
        this.tooltip = tooltip;
        this.ingredients = ingredients;
        this.scripted = scripted;
        this.whenScript = whenScript;
        this.id = id;
        this.selector = selector;
        this.advancement = advancement;
        this.condition = condition;
        this.dimensions = dimensions;
        this.deny = deny;
        this.copy = copy;
        this.set = set;
        this.count = count;
        this.remainders = remainders;
        this.script = script;
    }

    @Nullable static CraftRule read(ResourceLocation key, JsonObject json, RecipeSelector selector) {
        JsonObject when = Json.object(json, "when");
        Json.unknownKeys(when, "when", WHEN_KEYS);
        JsonObject result = Json.object(json, "result");
        Json.unknownKeys(result, "result", RESULT_KEYS);
        String written = Json.getString(result, "set", "").trim();
        NBTTagCompound set = written.isEmpty() ? null : ContentStates.parseTag(written, null, key.toString(), "The result set '{}' in {} is not valid, so it is ignored: {}", written, key);
        CraftRule rule = new CraftRule(key.toString(), selector, Json.getString(when, "advancement", "").trim(), LockCondition.parse(when, key, KIND), Standing.names(when, "dimensions"), Json.getString(json, "deny", "").trim(), copying(key, result), set, Math.max(0, Json.getInt(result, "count", 0)), RecipeRemainders.parse(key, json.get("remainders")), ScriptRef.read(key, json), ScriptRef.read(key, when), Json.getBoolean(json, "includeScripted", false), CraftIngredient.parse(key, json.get("ingredients")), Json.getBoolean(json, "hideInViewer", false), Json.getBoolean(json, "hide", false), Json.getString(json, "tooltip", "").trim());
        if (rule.acts()) {
            rule.checkViewer(json, key);
            return rule;
        }
        ContentLog.LOGGER.error("{} file {} sets no condition, result, remainder or script, ignoring it", KIND, key);
        return null;
    }

    private void checkViewer(JsonObject json, ResourceLocation key) {
        for (String member : Arrays.asList("hideInViewer", "tooltip", "hide")) {
            if (json.has(member)) { VanillaClients.clientDrawn(KIND + " file " + key, member); }
        }
        if ((hideInViewer || hide) && !judgedAhead()) { ContentLog.LOGGER.warn("{} file {} has no when key that can be judged before a craft, so hideInViewer and hide do nothing", KIND, key); }
    }

    private boolean judgedAhead() { return !advancement.isEmpty() || condition.any() || !dimensions.isEmpty(); }

    boolean listed() { return (hideInViewer || hide) && judgedAhead(); }

    boolean hidesOutput() { return hide; }

    @Nullable String tooltipFor(ItemStack stack, EntityPlayer player) { return !tooltip.isEmpty() && selector.selectsResultOf(stack) && (condition.standingFails(player) || outside(player)) ? tooltip : null; }

    @Nullable private static RecipeTransfer.Transfer copying(ResourceLocation key, JsonObject result) {
        List<String> parts = Json.strings(result, "copy");
        if (parts.isEmpty()) { return null; }
        RecipeTransfer.Transfer copy = RecipeTransfer.copying(key, Json.getString(result, "from", ""), parts);
        if (copy == null) { ContentLog.LOGGER.error("The result of {} file {} needs a from and a copy list of enchantments, name, damage or nbt, ignoring the copy", KIND, key); }
        return copy;
    }

    private boolean acts() { return judgedAhead() || copy != null || set != null || count > 0 || !remainders.isEmpty() || script != null || whenScript != null || !ingredients.isEmpty(); }

    boolean barred(EntityPlayer player) { return condition.bars(player, advancement) || outside(player); }

    private boolean outside(EntityPlayer player) { return !dimensions.isEmpty() && !CardPlace.inAny(dimensions, player.dimension); }

    void shape(IInventory matrix, ItemStack result) {
        if (result.isEmpty()) { return; }
        if (copy != null) { copy.carryFrom(matrix, result); }
        if (set != null) {
            NBTTagCompound tag = result.getTagCompound();
            if (tag == null) { result.setTagCompound(set.copy()); }
            else { tag.merge(set); }
        }
        if (count > 0) { result.setCount(Math.min(count, result.getMaxStackSize())); }
    }

    boolean accepts(IInventory matrix) { return CraftIngredient.allHold(ingredients, matrix); }

    void take(IInventory matrix) { CraftIngredient.consumeExtra(ingredients, matrix); }

    boolean judges() { return !ingredients.isEmpty() || script != null || whenScript != null; }

    String id() { return id; }

    void checkCard() { Denials.checkCard(KIND, id, deny); }

    void refuse(EntityPlayer player, ItemStack output) {
        Denials.show(player, id, deny);
        ScriptEventHandlers.craftDenied(player, id, output.copy());
    }
}
