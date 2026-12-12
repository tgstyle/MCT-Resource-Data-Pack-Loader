package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBarDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.raids.RaidTarget;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;

public record RaidDef(ResourceLocation key, String omen, String name, BossEvent.BossBarColor color, List<List<Group>> waves, int waveDelay, int spawnDistance, int reach, int timeout,
        String sound, RunSpec wins, RunSpec loses, List<String> bells, int points, String loot, boolean anywhere, @Nullable BossBarDef bossBar,
        List<RaidTarget.Kind> target, @Nullable BaseDef base, RunSpec starts, RunSpec onWave, String waveLoot, @Nullable CardWhen when) {
    public String title() { return bossBar != null && !bossBar.name().isEmpty() ? bossBar.name() : name; }

    public record Group(String entity, AmountDef count) {}
}
