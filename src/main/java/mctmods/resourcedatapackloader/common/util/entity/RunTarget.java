package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class RunTarget {
    private static final String CARD = "card:";
    private static final String DIALOG = "dialog:";
    private static final String COMMAND = "command:";
    private static final Pattern FUNCTION = Pattern.compile("[a-z0-9_.-]+:[a-z0-9_./-]+");
    private final String kind;
    private final String value;
    private final String owner;

    private final String audience;
    private final boolean asEntity;

    private RunTarget(String kind, String value, String owner, String audience, boolean asEntity) {
        this.kind = kind;
        this.value = value;
        this.owner = owner;
        this.audience = audience;
        this.asEntity = asEntity;
    }

    public RunTarget reaching(String audience, boolean asEntity) { return new RunTarget(kind, value, owner, audience, asEntity); }

    public String audience() { return audience; }

    @Nullable public static RunTarget parse(@Nullable String text, Identifier owner) {
        if (text == null || text.trim().isEmpty()) { return null; }
        String trimmed = text.trim();
        String kind = trimmed.startsWith(CARD) ? CARD : trimmed.startsWith(DIALOG) ? DIALOG : trimmed.startsWith(COMMAND) ? COMMAND : "";
        String value = trimmed.substring(kind.length()).trim();
        boolean good = kind.isEmpty() ? FUNCTION.matcher(value).matches() : !value.isEmpty();
        if (!good) {
            ContentLog.LOGGER.error("{} has the runs value '{}', which is not a function like mypack:fn, card:<id>, dialog:<id> or command:<command>, so it runs nothing", owner, text);
            return null;
        }
        return new RunTarget(kind, value, owner.toString(), Audiences.PLAYER, false);
    }

    public void start(@Nullable Player player, ServerLevel level, BlockPos pos) { start(player, null, level, pos); }

    public void start(@Nullable Player player, @Nullable Entity actor, ServerLevel level, BlockPos pos) {
        if (asEntity && actor != null && !needsPlayer()) {
            run(null, actor, level, pos);
            return;
        }
        if (Audiences.PLAYER.equals(audience)) {
            run(player, asEntity ? actor : null, level, pos);
            return;
        }
        for (ServerPlayer each : Audiences.of(audience, player instanceof ServerPlayer subject ? subject : null, level, pos)) { run(each, asEntity ? actor : null, level, pos); }
    }

    private void run(@Nullable Player player, @Nullable Entity actor, ServerLevel level, BlockPos pos) {
        Entity as = actor != null ? actor : player;
        if (kind.equals(CARD)) {
            CardRule card = CardRules.find(value);
            if (card != null && player instanceof ServerPlayer shown) { CardFire.show(card, shown); }
        }
        else if (kind.equals(DIALOG)) {
            DialogDef def = ContentDialogs.find(value);
            if (def != null && player instanceof ServerPlayer shown) { DialogTalk.open(shown, def); }
        }
        else if (kind.equals(COMMAND)) { Functions.command(level, as, pos, value); }
        else if (as instanceof ServerPlayer shown) { Functions.runAs(shown, value, owner); }
        else if (as != null) { Functions.runAs(as, value, owner); }
        else { Functions.runAt(level, pos, value, owner); }
    }

    @Nullable public String function() { return kind.isEmpty() ? value : null; }

    public boolean needsPlayer() { return kind.equals(CARD) || kind.equals(DIALOG); }

    public void check(String named) {
        if (kind.equals(CARD) && CardRules.find(value) == null) { ContentLog.LOGGER.error("{} runs the card {}, which no pack defines, so it shows nothing", named, value); }
        if (kind.equals(DIALOG) && ContentDialogs.find(value) == null) { ContentLog.LOGGER.error("{} runs the dialog {}, which no pack provides, so it opens nothing", named, value); }
    }
}
