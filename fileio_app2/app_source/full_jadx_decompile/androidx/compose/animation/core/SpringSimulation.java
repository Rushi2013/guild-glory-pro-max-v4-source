package androidx.compose.animation.core;
/* compiled from: SpringSimulation.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0002J-\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u0004R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0004\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/SpringSimulation;", "", "finalPosition", "", "(F)V", "dampedFreq", "", "value", "dampingRatio", "getDampingRatio", "()F", "setDampingRatio", "getFinalPosition", "setFinalPosition", "gammaMinus", "gammaPlus", "initialized", "", "naturalFreq", "stiffness", "getStiffness", "setStiffness", "getAcceleration", "lastDisplacement", "lastVelocity", "init", "", "updateValues", "Landroidx/compose/animation/core/Motion;", "timeElapsed", "", "updateValues-IJZedt4$animation_core_release", "(FFJ)J", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpringSimulation {
    public static final int $stable = 8;
    private double dampedFreq;
    private float dampingRatio;
    private float finalPosition;
    private double gammaMinus;
    private double gammaPlus;
    private boolean initialized;
    private double naturalFreq;

    static {
            return
    }

    public SpringSimulation(float r3) {
            r2 = this;
            r2.<init>()
            r2.finalPosition = r3
            r0 = 4632233691727265792(0x4049000000000000, double:50.0)
            double r0 = java.lang.Math.sqrt(r0)
            r2.naturalFreq = r0
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.dampingRatio = r3
            return
    }

    private final void init() {
            r10 = this;
            boolean r0 = r10.initialized
            if (r0 == 0) goto L5
            return
        L5:
            float r0 = r10.finalPosition
            float r1 = androidx.compose.animation.core.SpringSimulationKt.getUNSET()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L51
            float r0 = r10.dampingRatio
            double r1 = (double) r0
            double r3 = (double) r0
            double r1 = r1 * r3
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r5 = 1
            if (r4 <= 0) goto L3a
            float r0 = -r0
            double r3 = (double) r0
            double r6 = r10.naturalFreq
            double r3 = r3 * r6
            double r8 = (double) r5
            double r1 = r1 - r8
            double r8 = java.lang.Math.sqrt(r1)
            double r6 = r6 * r8
            double r3 = r3 + r6
            r10.gammaPlus = r3
            float r0 = r10.dampingRatio
            float r0 = -r0
            double r3 = (double) r0
            double r6 = r10.naturalFreq
            double r3 = r3 * r6
            double r0 = java.lang.Math.sqrt(r1)
            double r6 = r6 * r0
            double r3 = r3 - r6
            r10.gammaMinus = r3
            goto L4e
        L3a:
            r4 = 0
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 < 0) goto L4e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L4e
            double r3 = r10.naturalFreq
            double r6 = (double) r5
            double r6 = r6 - r1
            double r0 = java.lang.Math.sqrt(r6)
            double r3 = r3 * r0
            r10.dampedFreq = r3
        L4e:
            r10.initialized = r5
            return
        L51:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Error: Final position of the spring must be set before the animation starts"
            r0.<init>(r1)
            throw r0
    }

    public final float getAcceleration(float r7, float r8) {
            r6 = this;
            float r0 = r6.finalPosition
            float r7 = r7 - r0
            double r0 = r6.naturalFreq
            double r2 = r0 * r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 * r4
            float r4 = r6.dampingRatio
            double r4 = (double) r4
            double r0 = r0 * r4
            double r2 = -r2
            double r4 = (double) r7
            double r2 = r2 * r4
            double r7 = (double) r8
            double r0 = r0 * r7
            double r2 = r2 - r0
            float r7 = (float) r2
            return r7
    }

    public final float getDampingRatio() {
            r1 = this;
            float r0 = r1.dampingRatio
            return r0
    }

    public final float getFinalPosition() {
            r1 = this;
            float r0 = r1.finalPosition
            return r0
    }

    public final float getStiffness() {
            r2 = this;
            double r0 = r2.naturalFreq
            double r0 = r0 * r0
            float r0 = (float) r0
            return r0
    }

    public final void setDampingRatio(float r2) {
            r1 = this;
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1.dampingRatio = r2
            r2 = 0
            r1.initialized = r2
            return
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Damping ratio must be non-negative"
            r2.<init>(r0)
            throw r2
    }

    public final void setFinalPosition(float r1) {
            r0 = this;
            r0.finalPosition = r1
            return
    }

    public final void setStiffness(float r3) {
            r2 = this;
            float r0 = r2.getStiffness()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L14
            double r0 = (double) r3
            double r0 = java.lang.Math.sqrt(r0)
            r2.naturalFreq = r0
            r3 = 0
            r2.initialized = r3
            return
        L14:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Spring stiffness constant must be positive."
            r3.<init>(r0)
            throw r3
    }

    /* renamed from: updateValues-IJZedt4$animation_core_release  reason: not valid java name */
    public final long m170updateValuesIJZedt4$animation_core_release(float r17, float r18, long r19) {
            r16 = this;
            r0 = r16
            r1 = r18
            r16.init()
            float r2 = r0.finalPosition
            float r2 = r17 - r2
            r3 = r19
            double r3 = (double) r3
            r5 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 / r5
            float r5 = r0.dampingRatio
            r6 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 <= 0) goto L53
            double r5 = (double) r2
            double r7 = r0.gammaMinus
            double r9 = r7 * r5
            double r1 = (double) r1
            double r9 = r9 - r1
            double r11 = r0.gammaPlus
            double r13 = r7 - r11
            double r9 = r9 / r13
            double r9 = r5 - r9
            double r5 = r5 * r7
            double r5 = r5 - r1
            double r1 = r7 - r11
            double r5 = r5 / r1
            double r7 = r7 * r3
            double r1 = java.lang.Math.exp(r7)
            double r1 = r1 * r9
            double r7 = r0.gammaPlus
            double r7 = r7 * r3
            double r7 = java.lang.Math.exp(r7)
            double r7 = r7 * r5
            double r1 = r1 + r7
            double r7 = r0.gammaMinus
            double r9 = r9 * r7
            double r7 = r7 * r3
            double r7 = java.lang.Math.exp(r7)
            double r9 = r9 * r7
            double r7 = r0.gammaPlus
            double r5 = r5 * r7
            double r7 = r7 * r3
            double r3 = java.lang.Math.exp(r7)
            double r5 = r5 * r3
            double r9 = r9 + r5
            goto Ld3
        L53:
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 != 0) goto L80
            double r5 = (double) r1
            double r7 = r0.naturalFreq
            double r1 = (double) r2
            double r9 = r7 * r1
            double r5 = r5 + r9
            double r9 = r5 * r3
            double r1 = r1 + r9
            double r7 = -r7
            double r7 = r7 * r3
            double r7 = java.lang.Math.exp(r7)
            double r7 = r7 * r1
            double r9 = r0.naturalFreq
            double r9 = -r9
            double r9 = r9 * r3
            double r9 = java.lang.Math.exp(r9)
            double r1 = r1 * r9
            double r9 = r0.naturalFreq
            double r11 = -r9
            double r1 = r1 * r11
            double r9 = -r9
            double r9 = r9 * r3
            double r3 = java.lang.Math.exp(r9)
            double r5 = r5 * r3
            double r9 = r1 + r5
            r1 = r7
            goto Ld3
        L80:
            r6 = 1
            double r6 = (double) r6
            double r8 = r0.dampedFreq
            double r6 = r6 / r8
            double r8 = (double) r5
            double r10 = r0.naturalFreq
            double r8 = r8 * r10
            double r12 = (double) r2
            double r8 = r8 * r12
            double r1 = (double) r1
            double r8 = r8 + r1
            double r6 = r6 * r8
            float r1 = -r5
            double r1 = (double) r1
            double r1 = r1 * r10
            double r1 = r1 * r3
            double r1 = java.lang.Math.exp(r1)
            double r8 = r0.dampedFreq
            double r8 = r8 * r3
            double r8 = java.lang.Math.cos(r8)
            double r8 = r8 * r12
            double r10 = r0.dampedFreq
            double r10 = r10 * r3
            double r10 = java.lang.Math.sin(r10)
            double r10 = r10 * r6
            double r8 = r8 + r10
            double r1 = r1 * r8
            double r8 = r0.naturalFreq
            double r10 = -r8
            double r10 = r10 * r1
            float r5 = r0.dampingRatio
            double r14 = (double) r5
            double r10 = r10 * r14
            float r5 = -r5
            double r14 = (double) r5
            double r14 = r14 * r8
            double r14 = r14 * r3
            double r8 = java.lang.Math.exp(r14)
            double r14 = r0.dampedFreq
            r17 = r1
            double r1 = -r14
            double r1 = r1 * r12
            double r14 = r14 * r3
            double r12 = java.lang.Math.sin(r14)
            double r1 = r1 * r12
            double r12 = r0.dampedFreq
            double r6 = r6 * r12
            double r12 = r12 * r3
            double r3 = java.lang.Math.cos(r12)
            double r6 = r6 * r3
            double r1 = r1 + r6
            double r8 = r8 * r1
            double r9 = r10 + r8
            r1 = r17
        Ld3:
            float r3 = r0.finalPosition
            double r3 = (double) r3
            double r1 = r1 + r3
            float r1 = (float) r1
            float r2 = (float) r9
            long r1 = androidx.compose.animation.core.SpringSimulationKt.Motion(r1, r2)
            return r1
    }
}
