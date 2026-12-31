package androidx.compose.animation.core;
/* compiled from: Easing.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/CubicBezierEasing;", "Landroidx/compose/animation/core/Easing;", "a", "", "b", "c", "d", "(FFFF)V", "max", "min", "equals", "", "other", "", "hashCode", "", "throwNoSolution", "", "fraction", "toString", "", "transform", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CubicBezierEasing implements androidx.compose.animation.core.Easing {
    public static final int $stable = 0;
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float max;
    private final float min;

    static {
            return
    }

    public CubicBezierEasing(float r7, float r8, float r9, float r10) {
            r6 = this;
            r6.<init>()
            r6.a = r7
            r6.b = r8
            r6.c = r9
            r6.d = r10
            boolean r0 = java.lang.Float.isNaN(r7)
            if (r0 != 0) goto L25
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L25
            boolean r0 = java.lang.Float.isNaN(r9)
            if (r0 != 0) goto L25
            boolean r0 = java.lang.Float.isNaN(r10)
            if (r0 != 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 != 0) goto L5a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: "
            r0.<init>(r1)
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r0 = ", "
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.StringBuilder r7 = r7.append(r10)
            r9 = 46
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.String r7 = r7.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalArgumentException(r7)
        L5a:
            r7 = 5
            float[] r4 = new float[r7]
            r3 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r0 = 0
            r1 = r8
            r2 = r10
            long r7 = androidx.compose.ui.graphics.BezierKt.computeCubicVerticalBounds(r0, r1, r2, r3, r4, r5)
            r9 = 32
            long r9 = r7 >> r9
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            r6.min = r9
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            r6.max = r7
            return
    }

    private final void throwNoSolution(float r5) {
            r4 = this;
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The cubic curve with parameters ("
            r1.<init>(r2)
            float r2 = r4.a
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", "
            java.lang.StringBuilder r1 = r1.append(r2)
            float r3 = r4.b
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            float r3 = r4.c
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.d
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") has no solution at "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.animation.core.CubicBezierEasing
            if (r0 == 0) goto L28
            float r0 = r2.a
            androidx.compose.animation.core.CubicBezierEasing r3 = (androidx.compose.animation.core.CubicBezierEasing) r3
            float r1 = r3.a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r2.b
            float r1 = r3.b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r2.c
            float r1 = r3.c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r2.d
            float r3 = r3.d
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            return r3
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.b
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.c
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.d
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CubicBezierEasing(a="
            r0.<init>(r1)
            float r1 = r2.a
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", b="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.b
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", c="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.c
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", d="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.d
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.animation.core.Easing
    public float transform(float r5) {
            r4 = this;
            r0 = 0
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 <= 0) goto L36
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r2 >= 0) goto L36
            float r0 = r0 - r5
            float r2 = r4.a
            float r2 = r2 - r5
            float r3 = r4.c
            float r3 = r3 - r5
            float r1 = r1 - r5
            float r0 = androidx.compose.ui.graphics.BezierKt.findFirstCubicRoot(r0, r2, r3, r1)
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 == 0) goto L20
            r4.throwNoSolution(r5)
        L20:
            float r5 = r4.b
            float r1 = r4.d
            float r5 = androidx.compose.ui.graphics.BezierKt.evaluateCubic(r5, r1, r0)
            float r0 = r4.min
            float r1 = r4.max
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L31
            r5 = r0
        L31:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L36
            r5 = r1
        L36:
            return r5
    }
}
