package androidx.compose.animation;
/* compiled from: SplineBasedDecay.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/AndroidFlingSpline;", "", "()V", "NbSamples", "", "SplinePositions", "", "SplineTimes", "deceleration", "", "velocity", "", "friction", "flingPosition", "Landroidx/compose/animation/AndroidFlingSpline$FlingResult;", "time", "FlingResult", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFlingSpline {
    public static final int $stable = 0;
    public static final androidx.compose.animation.AndroidFlingSpline INSTANCE = null;
    private static final int NbSamples = 100;
    private static final float[] SplinePositions = null;
    private static final float[] SplineTimes = null;

    /* compiled from: SplineBasedDecay.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Landroidx/compose/animation/AndroidFlingSpline$FlingResult;", "", "distanceCoefficient", "", "velocityCoefficient", "(FF)V", "getDistanceCoefficient", "()F", "getVelocityCoefficient", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FlingResult {
        public static final int $stable = 0;
        private final float distanceCoefficient;
        private final float velocityCoefficient;

        static {
                return
        }

        public FlingResult(float r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.distanceCoefficient = r1
                r0.velocityCoefficient = r2
                return
        }

        public static /* synthetic */ androidx.compose.animation.AndroidFlingSpline.FlingResult copy$default(androidx.compose.animation.AndroidFlingSpline.FlingResult r0, float r1, float r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.distanceCoefficient
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                float r2 = r0.velocityCoefficient
            Lc:
                androidx.compose.animation.AndroidFlingSpline$FlingResult r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.distanceCoefficient
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.velocityCoefficient
                return r0
        }

        public final androidx.compose.animation.AndroidFlingSpline.FlingResult copy(float r2, float r3) {
                r1 = this;
                androidx.compose.animation.AndroidFlingSpline$FlingResult r0 = new androidx.compose.animation.AndroidFlingSpline$FlingResult
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.animation.AndroidFlingSpline.FlingResult
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.animation.AndroidFlingSpline$FlingResult r5 = (androidx.compose.animation.AndroidFlingSpline.FlingResult) r5
                float r1 = r4.distanceCoefficient
                float r3 = r5.distanceCoefficient
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.velocityCoefficient
                float r5 = r5.velocityCoefficient
                int r5 = java.lang.Float.compare(r1, r5)
                if (r5 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final float getDistanceCoefficient() {
                r1 = this;
                float r0 = r1.distanceCoefficient
                return r0
        }

        public final float getVelocityCoefficient() {
                r1 = this;
                float r0 = r1.velocityCoefficient
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.distanceCoefficient
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r2.velocityCoefficient
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FlingResult(distanceCoefficient="
                r0.<init>(r1)
                float r1 = r2.distanceCoefficient
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", velocityCoefficient="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.velocityCoefficient
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.animation.AndroidFlingSpline r0 = new androidx.compose.animation.AndroidFlingSpline
            r0.<init>()
            androidx.compose.animation.AndroidFlingSpline.INSTANCE = r0
            r0 = 101(0x65, float:1.42E-43)
            float[] r1 = new float[r0]
            androidx.compose.animation.AndroidFlingSpline.SplinePositions = r1
            float[] r0 = new float[r0]
            androidx.compose.animation.AndroidFlingSpline.SplineTimes = r0
            r2 = 100
            androidx.compose.animation.SplineBasedDecayKt.access$computeSplineInfo(r1, r0, r2)
            r0 = 8
            androidx.compose.animation.AndroidFlingSpline.$stable = r0
            return
    }

    private AndroidFlingSpline() {
            r0 = this;
            r0.<init>()
            return
    }

    public final double deceleration(float r3, float r4) {
            r2 = this;
            r0 = 1051931443(0x3eb33333, float:0.35)
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 * r0
            double r0 = (double) r3
            double r3 = (double) r4
            double r0 = r0 / r3
            double r3 = java.lang.Math.log(r0)
            return r3
    }

    public final androidx.compose.animation.AndroidFlingSpline.FlingResult flingPosition(float r6) {
            r5 = this;
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r6 = kotlin.ranges.RangesKt.coerceIn(r6, r0, r1)
            r2 = 100
            float r3 = (float) r2
            float r4 = r3 * r6
            int r4 = (int) r4
            if (r4 >= r2) goto L23
            float r0 = (float) r4
            float r0 = r0 / r3
            int r1 = r4 + 1
            float r2 = (float) r1
            float r2 = r2 / r3
            float[] r3 = androidx.compose.animation.AndroidFlingSpline.SplinePositions
            r4 = r3[r4]
            r1 = r3[r1]
            float r1 = r1 - r4
            float r2 = r2 - r0
            float r1 = r1 / r2
            float r6 = r6 - r0
            float r6 = r6 * r1
            float r6 = r6 + r4
            r0 = r1
            r1 = r6
        L23:
            androidx.compose.animation.AndroidFlingSpline$FlingResult r6 = new androidx.compose.animation.AndroidFlingSpline$FlingResult
            r6.<init>(r1, r0)
            return r6
    }
}
