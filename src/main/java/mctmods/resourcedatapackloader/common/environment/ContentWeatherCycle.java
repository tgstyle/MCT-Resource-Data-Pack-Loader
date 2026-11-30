package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import java.util.Random;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldInfo;

public final class ContentWeatherCycle {
    private static final float STEP = 0.004F;
    private static final float THUNDER_STEP = 0.01F;
    private static final float RAIN_STEP = 0.01F;
    private static final int RAIN_HOLD = 12000;
    private boolean started;
    private boolean raining;
    private boolean thundering;
    private int left;
    private int thunderLeft;
    private int shift;
    private float target;

    public static void clear(World world) {
        world.getWorldInfo().setRainTime(0);
        world.getWorldInfo().setRaining(false);
        world.getWorldInfo().setThunderTime(0);
        world.getWorldInfo().setThundering(false);
        world.prevRainingStrength = 0.0F;
        world.rainingStrength = 0.0F;
        world.prevThunderingStrength = 0.0F;
        world.thunderingStrength = 0.0F;
    }

    public static void pour(World world) {
        if (world.isRemote) { return; }
        world.getWorldInfo().setRaining(true);
        if (world.getWorldInfo().getRainTime() < 2) { world.getWorldInfo().setRainTime(RAIN_HOLD); }
        if (!world.provider.hasSkyLight()) { world.prevRainingStrength = world.rainingStrength; }
        world.rainingStrength = Math.max(world.rainingStrength, MathHelper.clamp(world.prevRainingStrength + RAIN_STEP, 0.0F, 1.0F));
    }

    public static void dry(World world) {
        if (world.isRemote) { return; }
        stepRain(world, -RAIN_STEP);
        stepThunder(world, -THUNDER_STEP, 1.0F);
    }

    private static void stepRain(World world, float delta) {
        world.prevRainingStrength = world.rainingStrength;
        world.rainingStrength = MathHelper.clamp(world.rainingStrength + delta, 0.0F, 1.0F);
    }

    private static void stepThunder(World world, float delta, float top) {
        world.prevThunderingStrength = world.thunderingStrength;
        world.thunderingStrength = MathHelper.clamp(world.thunderingStrength + delta, 0.0F, top);
    }

    public static void force(World world, int kind) {
        if (world.isRemote) { return; }
        if (kind == RuleSwitchDef.CLEAR) {
            dry(world);
            return;
        }
        stepRain(world, RAIN_STEP);
        stepThunder(world, kind == RuleSwitchDef.THUNDER ? THUNDER_STEP : -THUNDER_STEP, 1.0F);
    }

    public static void hurry(World world, int steps, int calm) {
        if (world.isRemote || steps == 1 && calm == 1 || world.provider.getDimension() != 0 || !world.getGameRules().getBoolean("doWeatherCycle")) { return; }
        WorldInfo info = world.getWorldInfo();
        info.setCleanWeatherTime(shifted(info.getCleanWeatherTime(), steps));
        info.setRainTime(shifted(info.getRainTime(), steps));
        info.setThunderTime(shifted(info.getThunderTime(), info.isThundering() ? steps : calm));
    }

    private static int shifted(int time, int steps) {
        if (time <= 0) { return time; }
        return steps == 0 ? time + 1 : Math.max(1, time - (steps - 1));
    }

    public void tick(World world, DimensionTraitsDef.Cycle cycle, int steps, int calm) {
        if (world.isRemote) { return; }
        Random random = world.rand;
        if (!started) {
            started = true;
            left = MathHelper.getInt(random,cycle.clearMin, cycle.clearMax);
        }
        else if ((left -= steps) <= 0) {
            raining = !raining;
            left = raining ? MathHelper.getInt(random,cycle.rainMin, cycle.rainMax) : MathHelper.getInt(random,cycle.clearMin, cycle.clearMax);
        }
        if (cycle.thunderMax <= 0) { thundering = false; }
        else if ((thunderLeft -= thundering ? steps : calm) <= 0) {
            thundering = !thundering;
            thunderLeft = thundering ? MathHelper.getInt(random,cycle.thunderMin, cycle.thunderMax) : MathHelper.getInt(random,cycle.calmMin, cycle.calmMax);
        }
        if (--shift <= 0) {
            target = cycle.strength * (0.25F + random.nextFloat() * 0.75F);
            shift = random.nextInt(200) + 100;
        }
        boolean storming = raining && thundering;
        float aim = storming ? 1.0F : raining ? target : 0.0F;
        stepRain(world, MathHelper.clamp(aim - world.rainingStrength, -STEP, STEP));
        stepThunder(world, storming ? THUNDER_STEP : -THUNDER_STEP, cycle.thunderStrength);
    }
}
