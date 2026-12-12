package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;

final class CraftRule {
    static final List<String> FILE_KEYS = Lists.plus(List.of("requires", "recipes", "when", "result", "remainders", "deny"), ScriptRef.KEYS);
    private static final List<String> WHEN_KEYS = Lists.plus(LockCondition.keys("advancement", "dimensions"), ScriptRef.KEYS);
    private static final List<String> RESULT_KEYS = List.of("count", "copy", "from", "set");
    private static final String KIND = "Craft rule";
    final RecipeSelector selector;
    final List<RecipeRemainders.Remainder> remainders;
    @Nullable final ScriptRef script;
    @Nullable final ScriptRef whenScript;
    private final String id;
    private final String advancement;
    private final LockCondition condition;
    private final List<String> dimensions;
    private final String deny;
    @Nullable private final Transfer copy;
    @Nullable private final CompoundTag set;
    private final int count;

    private CraftRule(String id, RecipeSelector selector, String advancement, LockCondition condition, List<String> dimensions, String deny, @Nullable Transfer copy, @Nullable CompoundTag set, int count, List<RecipeRemainders.Remainder> remainders, @Nullable ScriptRef script, @Nullable ScriptRef whenScript) {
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
        CraftRule rule = new CraftRule(key.toString(), selector, Json.getString(when, "advancement", "").trim(), LockCondition.parse(when, key, KIND), Json.names(when, "dimensions"), Json.getString(json, "deny", "").trim(), copying(key, result), setting(key, Json.getString(result, "set", "").trim()), Math.max(0, Json.getInt(result, "count", 0)), RecipeRemainders.parse(key, json.get("remainders")), ScriptRef.read(key, json), ScriptRef.read(key, when));
        if (rule.acts()) { return rule; }
        ContentLog.LOGGER.error("{} file {} sets no condition, result, remainder or script, ignoring it", KIND, key);
        return null;
    }

    @Nullable private static Transfer copying(ResourceLocation key, JsonObject result) {
        List<String> parts = Json.strings(result, "copy");
        if (parts.isEmpty()) { return null; }
        Transfer copy = RecipeTransfer.copying(key, Json.getString(result, "from", ""), parts);
        if (copy == null) { ContentLog.LOGGER.error("The result of {} file {} needs a from and a copy list of enchantments, name, damage or nbt, ignoring the copy", KIND, key); }
        return copy;
    }

    @Nullable private static CompoundTag setting(ResourceLocation key, String written) {
        if (written.isEmpty()) { return null; }
        try { return TagParser.parseTag(written); }
        catch (CommandSyntaxException wrong) {
            ContentLog.LOGGER.error("The result set '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage());
            return null;
        }
    }

    private boolean acts() { return !advancement.isEmpty() || condition.any() || !dimensions.isEmpty() || copy != null || set != null || count > 0 || !remainders.isEmpty() || script != null || whenScript != null; }

    boolean barred(ServerPlayer player) { return condition.bars(player, advancement) || !dimensions.isEmpty() && !CardPlace.inAny(dimensions, player.level()); }

    String id() { return id; }

    boolean shapes() { return copy != null || set != null || count > 0; }

    void shape(CraftingContainer matrix, ItemStack result) {
        if (result.isEmpty()) { return; }
        if (copy != null) { copy.carryFrom(matrix, result); }
        if (set != null) {
            CompoundTag tag = result.getTag();
            if (tag == null) { result.setTag(set.copy()); }
            else { tag.merge(set); }
        }
        if (count > 0) { result.setCount(Math.min(count, result.getMaxStackSize())); }
    }

    void checkCard() { Denials.checkCard(KIND, id, deny); }

    void refuse(ServerPlayer player) { Denials.show(player, id, deny); }
}
