package androidx.compose.animation;
/* compiled from: FlingCalculator.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/animation/FlingCalculator;", "", "friction", "", "density", "Landroidx/compose/ui/unit/Density;", "(FLandroidx/compose/ui/unit/Density;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "magicPhysicalCoefficient", "computeDeceleration", "flingDistance", "velocity", "flingDuration", "", "flingInfo", "Landroidx/compose/animation/FlingCalculator$FlingInfo;", "getSplineDeceleration", "", "FlingInfo", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlingCalculator {
    public static final int $stable = 0;
    private final androidx.compose.ui.unit.Density density;
    private final float friction;
    private final float magicPhysicalCoefficient;

    /* compiled from: FlingCalculator.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/FlingCalculator$FlingInfo;", "", "initialVelocity", "", "distance", "duration", "", "(FFJ)V", "getDistance", "()F", "getDuration", "()J", "getInitialVelocity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "position", "time", "toString", "", "velocity", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FlingInfo {
        public static final int $stable = 0;
        private final float distance;
        private final long duration;
        private final float initialVelocity;

        static {
                return
        }

        public FlingInfo(float r1, float r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.initialVelocity = r1
                r0.distance = r2
                r0.duration = r3
                return
        }

        public static /* synthetic */ androidx.compose.animation.FlingCalculator.FlingInfo copy$default(androidx.compose.animation.FlingCalculator.FlingInfo r0, float r1, float r2, long r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                float r1 = r0.initialVelocity
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                float r2 = r0.distance
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                long r3 = r0.duration
            L12:
                androidx.compose.animation.FlingCalculator$FlingInfo r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.initialVelocity
                return r0
        }

        public final float component2() {
                r1 = this;
                float r0 = r1.distance
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.duration
                return r0
        }

        public final androidx.compose.animation.FlingCalculator.FlingInfo copy(float r2, float r3, long r4) {
                r1 = this;
                androidx.compose.animation.FlingCalculator$FlingInfo r0 = new androidx.compose.animation.FlingCalculator$FlingInfo
                r0.<init>(r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof androidx.compose.animation.FlingCalculator.FlingInfo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.animation.FlingCalculator$FlingInfo r8 = (androidx.compose.animation.FlingCalculator.FlingInfo) r8
                float r1 = r7.initialVelocity
                float r3 = r8.initialVelocity
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r7.distance
                float r3 = r8.distance
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                long r3 = r7.duration
                long r5 = r8.duration
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 == 0) goto L2b
                return r2
            L2b:
                return r0
        }

        public final float getDistance() {
                r1 = this;
                float r0 = r1.distance
                return r0
        }

        public final long getDuration() {
                r2 = this;
                long r0 = r2.duration
                return r0
        }

        public final float getInitialVelocity() {
                r1 = this;
                float r0 = r1.initialVelocity
                return r0
        }

        public int hashCode() {
                r3 = this;
                float r0 = r3.initialVelocity
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r3.distance
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.duration
                int r1 = java.lang.Long.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final float position(long r5) {
                r4 = this;
                long r0 = r4.duration
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto Lc
                float r5 = (float) r5
                float r6 = (float) r0
                float r5 = r5 / r6
                goto Le
            Lc:
                r5 = 1065353216(0x3f800000, float:1.0)
            Le:
                float r6 = r4.distance
                float r0 = r4.initialVelocity
                float r0 = java.lang.Math.signum(r0)
                float r6 = r6 * r0
                androidx.compose.animation.AndroidFlingSpline r0 = androidx.compose.animation.AndroidFlingSpline.INSTANCE
                androidx.compose.animation.AndroidFlingSpline$FlingResult r5 = r0.flingPosition(r5)
                float r5 = r5.getDistanceCoefficient()
                float r6 = r6 * r5
                return r6
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FlingInfo(initialVelocity="
                r0.<init>(r1)
                float r1 = r3.initialVelocity
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", distance="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r3.distance
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", duration="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.duration
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        public final float velocity(long r5) {
                r4 = this;
                long r0 = r4.duration
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto Lc
                float r5 = (float) r5
                float r6 = (float) r0
                float r5 = r5 / r6
                goto Le
            Lc:
                r5 = 1065353216(0x3f800000, float:1.0)
            Le:
                androidx.compose.animation.AndroidFlingSpline r6 = androidx.compose.animation.AndroidFlingSpline.INSTANCE
                androidx.compose.animation.AndroidFlingSpline$FlingResult r5 = r6.flingPosition(r5)
                float r5 = r5.getVelocityCoefficient()
                float r6 = r4.initialVelocity
                float r6 = java.lang.Math.signum(r6)
                float r5 = r5 * r6
                float r6 = r4.distance
                float r5 = r5 * r6
                long r0 = r4.duration
                float r6 = (float) r0
                float r5 = r5 / r6
                r6 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 * r6
                return r5
        }
    }

    static {
            return
    }

    public FlingCalculator(float r1, androidx.compose.ui.unit.Density r2) {
            r0 = this;
            r0.<init>()
            r0.friction = r1
            r0.density = r2
            float r1 = r0.computeDeceleration(r2)
            r0.magicPhysicalCoefficient = r1
            return
    }

    private final float computeDeceleration(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            r0 = 1062668861(0x3f570a3d, float:0.84)
            float r2 = r2.getDensity()
            float r2 = androidx.compose.animation.FlingCalculatorKt.access$computeDeceleration(r0, r2)
            return r2
    }

    private final double getSplineDeceleration(float r4) {
            r3 = this;
            androidx.compose.animation.AndroidFlingSpline r0 = androidx.compose.animation.AndroidFlingSpline.INSTANCE
            float r1 = r3.friction
            float r2 = r3.magicPhysicalCoefficient
            float r1 = r1 * r2
            double r0 = r0.deceleration(r4, r1)
            return r0
    }

    public final float flingDistance(float r9) {
            r8 = this;
            double r0 = r8.getSplineDeceleration(r9)
            float r9 = androidx.compose.animation.FlingCalculatorKt.access$getDecelerationRate$p()
            double r2 = (double) r9
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 - r4
            float r9 = r8.friction
            float r4 = r8.magicPhysicalCoefficient
            float r9 = r9 * r4
            double r4 = (double) r9
            float r9 = androidx.compose.animation.FlingCalculatorKt.access$getDecelerationRate$p()
            double r6 = (double) r9
            double r6 = r6 / r2
            double r6 = r6 * r0
            double r0 = java.lang.Math.exp(r6)
            double r4 = r4 * r0
            float r9 = (float) r4
            return r9
    }

    public final long flingDuration(float r7) {
            r6 = this;
            double r0 = r6.getSplineDeceleration(r7)
            float r7 = androidx.compose.animation.FlingCalculatorKt.access$getDecelerationRate$p()
            double r2 = (double) r7
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 - r4
            double r0 = r0 / r2
            double r0 = java.lang.Math.exp(r0)
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r2
            long r0 = (long) r0
            return r0
    }

    public final androidx.compose.animation.FlingCalculator.FlingInfo flingInfo(float r10) {
            r9 = this;
            double r0 = r9.getSplineDeceleration(r10)
            float r2 = androidx.compose.animation.FlingCalculatorKt.access$getDecelerationRate$p()
            double r2 = (double) r2
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 - r4
            androidx.compose.animation.FlingCalculator$FlingInfo r4 = new androidx.compose.animation.FlingCalculator$FlingInfo
            float r5 = r9.friction
            float r6 = r9.magicPhysicalCoefficient
            float r5 = r5 * r6
            double r5 = (double) r5
            float r7 = androidx.compose.animation.FlingCalculatorKt.access$getDecelerationRate$p()
            double r7 = (double) r7
            double r7 = r7 / r2
            double r7 = r7 * r0
            double r7 = java.lang.Math.exp(r7)
            double r5 = r5 * r7
            float r5 = (float) r5
            double r0 = r0 / r2
            double r0 = java.lang.Math.exp(r0)
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r2
            long r0 = (long) r0
            r4.<init>(r10, r5, r0)
            return r4
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }
}
