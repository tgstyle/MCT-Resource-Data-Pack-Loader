package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import mctmods.resourcedatapackloader.common.pack.io.bedrock.Molang;

public final class BedrockChannel {
    public static final int AXES = 3;
    public final Keyframe[] frames;

    public BedrockChannel(Keyframe[] frames) { this.frames = frames; }

    public float lastTime() { return frames[frames.length - 1].time; }

    public void sample(float t, Molang.Context ctx, float[] out) {
        Keyframe first = frames[0];
        Keyframe last = frames[frames.length - 1];
        if (t <= first.time) {
            fill(first.pre, ctx, out);
            return;
        }
        if (t >= last.time) {
            fill(last.post, ctx, out);
            return;
        }
        int at = 0;
        while (frames[at + 1].time <= t) { at++; }
        Keyframe a = frames[at];
        Keyframe b = frames[at + 1];
        float u = (t - a.time) / (b.time - a.time);
        boolean smooth = a.catmull || b.catmull;
        for (int axis = 0; axis < AXES; axis++) {
            float p1 = (float) a.post[axis].eval(ctx);
            float p2 = (float) b.pre[axis].eval(ctx);
            if (!smooth) {
                out[axis] = p1 + (p2 - p1) * u;
                continue;
            }
            float p0 = at > 0 ? (float) frames[at - 1].post[axis].eval(ctx) : p1;
            float p3 = at + 2 < frames.length ? (float) frames[at + 2].pre[axis].eval(ctx) : p2;
            out[axis] = 0.5F * (2.0F * p1 + (p2 - p0) * u + (2.0F * p0 - 5.0F * p1 + 4.0F * p2 - p3) * u * u + (3.0F * p1 - p0 - 3.0F * p2 + p3) * u * u * u);
        }
    }

    private static void fill(Molang.Expr[] values, Molang.Context ctx, float[] out) {
        for (int axis = 0; axis < AXES; axis++) { out[axis] = (float) values[axis].eval(ctx); }
    }

    public static final class Keyframe {
        public final float time;
        public final Molang.Expr[] pre;
        public final Molang.Expr[] post;
        public final boolean catmull;

        public Keyframe(float time, Molang.Expr[] pre, Molang.Expr[] post, boolean catmull) {
            this.time = time;
            this.pre = pre;
            this.post = post;
            this.catmull = catmull;
        }
    }
}
