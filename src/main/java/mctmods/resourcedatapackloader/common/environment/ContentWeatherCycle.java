package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.saveddata.WeatherData;

public final class ContentWeatherCycle {
    private static final float STEP = 0.004F;
    private static final float THUNDER_STEP = 0.01F;
    private static final int RAIN_HOLD = 12000;
    private boolean started;
    private boolean raining;
    private boolean thundering;
    private int left;
    private int thunderLeft;
    private int shift;
    private float target;

    public static void clear(Level level) {
        level.oRainLevel = 0.0F;
        level.rainLevel = 0.0F;
        level.oThunderLevel = 0.0F;
        level.thunderLevel = 0.0F;
    }

    public static boolean pour(ServerLevel level, boolean skyLit) {
        if (skyLit && level.dimension() == Level.OVERWORLD) {
            WeatherData data = level.getWeatherData();
            data.setClearWeatherTime(0);
            data.setRaining(true);
            if (data.getRainTime() < 2) { data.setRainTime(RAIN_HOLD); }
            return true;
        }
        stepRain(level, THUNDER_STEP);
        stepThunder(level, level.getWeatherData().isThundering() ? THUNDER_STEP : -THUNDER_STEP, 1.0F);
        return false;
    }

    public static void dry(Level level) {
        if (level.isClientSide()) { return; }
        level.oRainLevel = level.rainLevel;
        level.rainLevel = Math.max(0.0F, level.rainLevel - THUNDER_STEP);
        level.oThunderLevel = level.thunderLevel;
        level.thunderLevel = Math.max(0.0F, level.thunderLevel - THUNDER_STEP);
    }

    private static void stepRain(Level level, float delta) {
        level.oRainLevel = level.rainLevel;
        level.rainLevel = Math.clamp(level.rainLevel + delta, 0.0F, 1.0F);
    }

    private static void stepThunder(Level level, float delta, float top) {
        level.oThunderLevel = level.thunderLevel;
        level.thunderLevel = Math.clamp(level.thunderLevel + delta, 0.0F, top);
    }

    public static void force(Level level, int kind) {
        if (kind == RuleSwitchDef.CLEAR) {
            dry(level);
            return;
        }
        stepRain(level, THUNDER_STEP);
        stepThunder(level, kind == RuleSwitchDef.THUNDER ? THUNDER_STEP : -THUNDER_STEP, 1.0F);
    }

    public static void hurry(ServerLevel level, int steps, int calm) {
        if (steps == 1 && calm == 1 || level.dimension() != Level.OVERWORLD || !level.getGameRules().get(GameRules.ADVANCE_WEATHER)) { return; }
        WeatherData data = level.getWeatherData();
        data.setClearWeatherTime(hurried(data.getClearWeatherTime(), steps));
        data.setRainTime(hurried(data.getRainTime(), steps));
        data.setThunderTime(hurried(data.getThunderTime(), data.isThundering() ? steps : calm));
    }

    private static int hurried(int time, int steps) {
        if (time <= 0) { return time; }
        return steps == 0 ? time + 1 : Math.max(1, time - (steps - 1));
    }

    private int thunderSteps(int steps, int calm) { return thundering ? steps : calm; }

    public void tick(Level level, DimensionTraitsDef.Cycle cycle, int steps, int calm) {
        if (level.isClientSide()) { return; }
        RandomSource random = level.getRandom();
        if (!started) {
            started = true;
            left = Mth.randomBetweenInclusive(random, cycle.clearMin(), cycle.clearMax());
        }
        else if (steps > 0 && (left -= steps) <= 0) {
            raining = !raining;
            left = raining ? Mth.randomBetweenInclusive(random, cycle.rainMin(), cycle.rainMax()) : Mth.randomBetweenInclusive(random, cycle.clearMin(), cycle.clearMax());
        }
        if (cycle.thunderMax() <= 0) { thundering = false; }
        else if (thunderSteps(steps, calm) > 0 && (thunderLeft -= thunderSteps(steps, calm)) <= 0) {
            thundering = !thundering;
            thunderLeft = thundering ? Mth.randomBetweenInclusive(random, cycle.thunderMin(), cycle.thunderMax()) : Mth.randomBetweenInclusive(random, cycle.calmMin(), cycle.calmMax());
        }
        if (--shift <= 0) {
            target = cycle.strength() * (0.25F + random.nextFloat() * 0.75F);
            shift = random.nextInt(200) + 100;
        }
        boolean storming = raining && thundering;
        float aim = storming ? 1.0F : raining ? target : 0.0F;
        stepRain(level, Math.clamp(aim - level.rainLevel, -STEP, STEP));
        stepThunder(level, storming ? THUNDER_STEP : -THUNDER_STEP, cycle.thunderStrength());
    }
}
