package androidx.compose.animation.core;
/* compiled from: FloatAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J \u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J(\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J(\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/FloatTweenSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "duration", "", "delay", "easing", "Landroidx/compose/animation/core/Easing;", "(IILandroidx/compose/animation/core/Easing;)V", "getDelay", "()I", "delayNanos", "", "getDuration", "durationNanos", "clampPlayTimeNanos", "playTimeNanos", "getDurationNanos", "initialValue", "", "targetValue", "initialVelocity", "getValueFromNanos", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatTweenSpec implements androidx.compose.animation.core.FloatAnimationSpec {
    public static final int $stable = 0;
    private final int delay;
    private final long delayNanos;
    private final int duration;
    private final long durationNanos;
    private final androidx.compose.animation.core.Easing easing;

    static {
            return
    }

    public FloatTweenSpec() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public FloatTweenSpec(int r5, int r6, androidx.compose.animation.core.Easing r7) {
            r4 = this;
            r4.<init>()
            r4.duration = r5
            r4.delay = r6
            r4.easing = r7
            long r0 = (long) r5
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            r4.durationNanos = r0
            long r5 = (long) r6
            long r5 = r5 * r2
            r4.delayNanos = r5
            return
    }

    public /* synthetic */ FloatTweenSpec(int r1, int r2, androidx.compose.animation.core.Easing r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            r1 = 300(0x12c, float:4.2E-43)
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = 0
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L13
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
        L13:
            r0.<init>(r1, r2, r3)
            return
    }

    private final long clampPlayTimeNanos(long r9) {
            r8 = this;
            long r0 = r8.delayNanos
            long r2 = r9 - r0
            r4 = 0
            long r6 = r8.durationNanos
            long r9 = kotlin.ranges.RangesKt.coerceIn(r2, r4, r6)
            return r9
    }

    public final int getDelay() {
            r1 = this;
            int r0 = r1.delay
            return r0
    }

    public final int getDuration() {
            r1 = this;
            int r0 = r1.duration
            return r0
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public long getDurationNanos(float r3, float r4, float r5) {
            r2 = this;
            int r3 = r2.delay
            int r4 = r2.duration
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getValueFromNanos(long r4, float r6, float r7, float r8) {
            r3 = this;
            long r4 = r3.clampPlayTimeNanos(r4)
            int r8 = r3.duration
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r8 != 0) goto Lc
            r4 = r0
            goto L11
        Lc:
            float r4 = (float) r4
            long r1 = r3.durationNanos
            float r5 = (float) r1
            float r4 = r4 / r5
        L11:
            androidx.compose.animation.core.Easing r5 = r3.easing
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L19
            r4 = r8
        L19:
            int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r8 <= 0) goto L1e
            goto L1f
        L1e:
            r0 = r4
        L1f:
            float r4 = r5.transform(r0)
            float r4 = androidx.compose.animation.core.VectorConvertersKt.lerp(r6, r7, r4)
            return r4
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getVelocityFromNanos(long r10, float r12, float r13, float r14) {
            r9 = this;
            long r1 = r9.clampPlayTimeNanos(r10)
            r10 = 0
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 >= 0) goto Lc
            r10 = 0
            return r10
        Lc:
            if (r10 != 0) goto Lf
            return r14
        Lf:
            r10 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r1 - r10
            r3 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            float r10 = r3.getValueFromNanos(r4, r6, r7, r8)
            r0 = r9
            r3 = r12
            r4 = r13
            r5 = r14
            float r11 = r0.getValueFromNanos(r1, r3, r4, r5)
            float r11 = r11 - r10
            r10 = 1148846080(0x447a0000, float:1000.0)
            float r11 = r11 * r10
            return r11
    }
}
