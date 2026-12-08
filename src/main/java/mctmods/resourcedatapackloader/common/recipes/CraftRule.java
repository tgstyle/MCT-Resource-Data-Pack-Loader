package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;

final class CraftRule {
    static final List<String> FILE_KEYS = List.of("requires", "recipes", "when", "result", "remainders", "deny", "scriptFile");
    private static final List<String> WHEN_KEYS = LockCondition.keys("advancement", "dimensions");
    private static final List<String> RESULT_KEYS = List.of("count", "copy", "from", "set");
    private static final String CARD = "card:";
    private static final String KIND = "Craft rule";
    final RecipeSelector selector;
    final List<RecipeRemainders.Remainder> remainders;
    @Nullable final ScriptRef script;
    private final String id;
    private final String advancement;
    private final LockCondition condition;
    private final List<String> dimensions;
    private final String deny;
    @Nullable private final RecipeTransfer.Transfer copy;
    @Nullable private final CompoundTag set;
    private final int count;

    private CraftRule(String id, RecipeSelector selector, String advancement, LockCondition condition, List<String> dimensions, String deny, @Nullable RecipeTransfer.Transfer copy, @Nullable CompoundTag set, int count, List<RecipeRemainders.Remainder> remainders, @Nullable ScriptRef script) {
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

    @Nullable static CraftRule read(Identifier key, JsonObject json, RecipeSelector selector) {
        JsonObject when = Json.object(json, "when");
        Json.unknownKeys(when, "when", WHEN_KEYS);
        JsonObject result = Json.object(json, "result");
        Json.unknownKeys(result, "result", RESULT_KEYS);
        CraftRule rule = new CraftRule(key.toString(), selector, Json.getString(when, "advancement", "").trim(), LockCondition.parse(when, key, KIND), Json.names(when, "dimensions"), Json.getString(json, "deny", "").trim(), copying(key, result), setting(key, Json.getString(result, "set", "").trim()), Math.max(0, Json.getInt(result, "count", 0)), RecipeRemainders.parse(key, Json.object(json, "remainders")), ScriptRef.read(key, json));
        if (rule.acts()) { return rule; }
        ContentLog.LOGGER.error("{} file {} sets no condition, result, remainder or script, ignoring it", KIND, key);
        return null;
    }

    @Nullable private static RecipeTransfer.Transfer copying(Identifier key, JsonObject result) {
        List<String> parts = Json.strings(result, "copy");
        if (parts.isEmpty()) { return null; }
        RecipeTransfer.Transfer copy = RecipeTransfer.copying(key, Json.getString(result, "from", ""), parts);
        if (copy == null) { ContentLog.LOGGER.error("The result of {} file {} needs a from and a copy list of enchantments, name, damage or nbt, ignoring the copy", KIND, key); }
        return copy;
    }

    @Nullable private static CompoundTag setting(Identifier key, String written) {
        if (written.isEmpty()) { return null; }
        try { return TagParser.parseCompoundFully(written); }
        catch (CommandSyntaxException wrong) {
            ContentLog.LOGGER.error("The result set '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage());
            return null;
        }
    }

    private boolean acts() { return !advancement.isEmpty() || condition.any() || !dimensions.isEmpty() || shapes() || !remainders.isEmpty() || script != null; }

    boolean shapes() { return copy != null || set != null || count > 0; }

    boolean barred(ServerPlayer player) { return condition.bars(player, advancement) || !dimensions.isEmpty() && !CardPlace.inAny(dimensions, player.level()); }

    void shape(CraftingInput input, ItemStack result) {
        if (result.isEmpty()) { return; }
        if (copy != null) { copy.carryFrom(input, result); }
        if (set != null) { place(result, set); }
        if (count > 0) { result.setCount(Math.min(count, result.getMaxStackSize())); }
    }

    private static void place(ItemStack result, CompoundTag set) {
        ItemStack given = ContentStacks.tagged(new ItemStack(result.getItem()), set);
        CustomData kept = result.get(DataComponents.CUSTOM_DATA);
        CustomData added = given.get(DataComponents.CUSTOM_DATA);
        result.applyComponents(given.getComponentsPatch());
        if (kept != null && added != null) { result.set(DataComponents.CUSTOM_DATA, CustomData.of(kept.copyTag().merge(added.copyTag()))); }
    }

    void checkCard() {
        if (deny.startsWith(CARD) && CardRules.find(deny.substring(CARD.length())) == null) { ContentLog.LOGGER.error("{} file {} denies with the card {}, which no pack defines, so its deny shows nothing", KIND, id, deny.substring(CARD.length())); }
    }

    void refuse(ServerPlayer player) {
        if (deny.isEmpty() || !RecipeLocks.due(player, id)) { return; }
        if (!deny.startsWith(CARD)) {
            Says.bar(player, "", ChatFormatting.RED, deny);
            return;
        }
        CardRule card = CardRules.find(deny.substring(CARD.length()));
        if (card != null) { CardFire.show(card, player); }
    }
}
