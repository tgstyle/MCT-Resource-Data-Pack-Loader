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
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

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

    @Nullable public static RunTarget parse(@Nullable String text, ResourceLocation owner) {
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

    public void start(@Nullable EntityPlayer player, World world, BlockPos pos) { start(player, null, world, pos); }

    public void start(@Nullable EntityPlayer player, @Nullable Entity actor, World world, BlockPos pos) {
        if (asEntity && actor != null && !needsPlayer()) {
            run(null, actor, world, pos);
            return;
        }
        if (Audiences.PLAYER.equals(audience)) {
            run(player, asEntity ? actor : null, world, pos);
            return;
        }
        for (EntityPlayerMP each : Audiences.of(audience, player instanceof EntityPlayerMP ? (EntityPlayerMP) player : null, world, pos)) { run(each, asEntity ? actor : null, world, pos); }
    }

    private void run(@Nullable EntityPlayer player, @Nullable Entity actor, World world, BlockPos pos) {
        Entity as = actor != null ? actor : player;
        if (kind.equals(CARD)) {
            CardRule card = CardRules.find(value);
            if (card != null && player instanceof EntityPlayerMP) { CardFire.show(card, (EntityPlayerMP) player); }
        } else if (kind.equals(DIALOG)) {
            DialogDef def = ContentDialogs.find(value);
            if (def != null && player instanceof EntityPlayerMP) { DialogTalk.open((EntityPlayerMP) player, def); }
        } else if (kind.equals(COMMAND)) { Functions.command(world, as, pos, value); }
        else if (as != null) { Functions.runAs(as, value, owner); }
        else { Functions.runAt(world, pos, value, owner); }
    }

    public boolean needsPlayer() { return kind.equals(CARD) || kind.equals(DIALOG); }

    @Nullable public String function() { return kind.isEmpty() ? value : null; }

    public void check(String named) {
        if (kind.equals(CARD) && CardRules.find(value) == null) { ContentLog.LOGGER.error("{} runs the card {}, which no pack defines, so it shows nothing", named, value); }
        if (kind.equals(DIALOG) && ContentDialogs.find(value) == null) { ContentLog.LOGGER.error("{} runs the dialog {}, which no pack provides, so it opens nothing", named, value); }
    }
}
