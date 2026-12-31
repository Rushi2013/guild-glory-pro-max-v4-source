package androidx.compose.ui.input.pointer.util;
/* compiled from: VelocityTracker.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\u0006\u0010\u001e\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019J\u0006\u0010 \u001a\u00020\u0015R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "", "isDataDifferential", "", "(Z)V", "strategy", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "(ZLandroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;)V", "index", "", "()Z", "minSampleSize", "reusableDataPointsArray", "", "reusableTimeArray", "reusableVelocityCoefficients", "samples", "", "Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "[Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "addDataPoint", "", "timeMillis", "", "dataPoint", "", "calculateLeastSquaresVelocity", "dataPoints", "time", "sampleCount", "calculateVelocity", "maximumVelocity", "resetTracking", "Strategy", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VelocityTracker1D {
    public static final int $stable = 8;
    private int index;
    private final boolean isDataDifferential;
    private final int minSampleSize;
    private final float[] reusableDataPointsArray;
    private final float[] reusableTimeArray;
    private final float[] reusableVelocityCoefficients;
    private final androidx.compose.ui.input.pointer.util.DataPointAtTime[] samples;
    private final androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy strategy;

    /* compiled from: VelocityTracker.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "", "(Ljava/lang/String;I)V", "Lsq2", "Impulse", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum Strategy extends java.lang.Enum<androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy> {
        private static final /* synthetic */ androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy[] $VALUES = null;
        public static final androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy Impulse = null;
        public static final androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy Lsq2 = null;

        private static final /* synthetic */ androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy[] $values() {
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r1 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Impulse
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy[] r0 = new androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = new androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy
                java.lang.String r1 = "Lsq2"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2 = r0
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = new androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy
                java.lang.String r1 = "Impulse"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Impulse = r0
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy[] r0 = $values()
                androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.$VALUES = r0
                return
        }

        Strategy(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy> r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r1 = (androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy) r1
                return r1
        }

        public static androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy[] values() {
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy[] r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy[] r0 = (androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy[]) r0
                return r0
        }
    }

    /* compiled from: VelocityTracker.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy[] r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r1 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Impulse     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r1 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.input.pointer.util.VelocityTracker1D.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public VelocityTracker1D() {
            r3 = this;
            r0 = 0
            r1 = 3
            r2 = 0
            r3.<init>(r2, r0, r1, r0)
            return
    }

    public VelocityTracker1D(boolean r2) {
            r1 = this;
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Impulse
            r1.<init>(r2, r0)
            return
    }

    public VelocityTracker1D(boolean r3, androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy r4) {
            r2 = this;
            r2.<init>()
            r2.isDataDifferential = r3
            r2.strategy = r4
            if (r3 == 0) goto L1a
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r3 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Lsq2 not (yet) supported for differential axes"
            r3.<init>(r4)
            throw r3
        L1a:
            int[] r3 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            r0 = 3
            r1 = 2
            if (r3 == r4) goto L31
            if (r3 != r1) goto L2b
            r1 = r0
            goto L31
        L2b:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L31:
            r2.minSampleSize = r1
            r3 = 20
            androidx.compose.ui.input.pointer.util.DataPointAtTime[] r4 = new androidx.compose.ui.input.pointer.util.DataPointAtTime[r3]
            r2.samples = r4
            float[] r4 = new float[r3]
            r2.reusableDataPointsArray = r4
            float[] r3 = new float[r3]
            r2.reusableTimeArray = r3
            float[] r3 = new float[r0]
            r2.reusableVelocityCoefficients = r3
            return
    }

    public /* synthetic */ VelocityTracker1D(boolean r1, androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r2 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2
        Lb:
            r0.<init>(r1, r2)
            return
    }

    private final float calculateLeastSquaresVelocity(float[] r3, float[] r4, int r5) {
            r2 = this;
            float[] r0 = r2.reusableVelocityCoefficients     // Catch: java.lang.IllegalArgumentException -> Lb
            r1 = 2
            float[] r3 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.polyFitLeastSquares(r4, r3, r5, r1, r0)     // Catch: java.lang.IllegalArgumentException -> Lb
            r4 = 1
            r3 = r3[r4]     // Catch: java.lang.IllegalArgumentException -> Lb
            goto Lc
        Lb:
            r3 = 0
        Lc:
            return r3
    }

    public final void addDataPoint(long r3, float r5) {
            r2 = this;
            int r0 = r2.index
            int r0 = r0 + 1
            int r0 = r0 % 20
            r2.index = r0
            androidx.compose.ui.input.pointer.util.DataPointAtTime[] r1 = r2.samples
            androidx.compose.ui.input.pointer.util.VelocityTrackerKt.access$set(r1, r0, r3, r5)
            return
    }

    public final float calculateVelocity() {
            r14 = this;
            float[] r0 = r14.reusableDataPointsArray
            float[] r1 = r14.reusableTimeArray
            int r2 = r14.index
            androidx.compose.ui.input.pointer.util.DataPointAtTime[] r3 = r14.samples
            r3 = r3[r2]
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            r5 = 0
            r6 = r3
        L10:
            androidx.compose.ui.input.pointer.util.DataPointAtTime[] r7 = r14.samples
            r7 = r7[r2]
            r8 = 1
            if (r7 != 0) goto L18
            goto L61
        L18:
            long r9 = r3.getTime()
            long r11 = r7.getTime()
            long r9 = r9 - r11
            float r9 = (float) r9
            long r10 = r7.getTime()
            long r12 = r6.getTime()
            long r10 = r10 - r12
            long r10 = java.lang.Math.abs(r10)
            float r6 = (float) r10
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r10 = r14.strategy
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r11 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2
            if (r10 == r11) goto L3d
            boolean r10 = r14.isDataDifferential
            if (r10 == 0) goto L3b
            goto L3d
        L3b:
            r10 = r3
            goto L3e
        L3d:
            r10 = r7
        L3e:
            r11 = 1120403456(0x42c80000, float:100.0)
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 > 0) goto L61
            r11 = 1109393408(0x42200000, float:40.0)
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 <= 0) goto L4b
            goto L61
        L4b:
            float r6 = r7.getDataPoint()
            r0[r5] = r6
            float r6 = -r9
            r1[r5] = r6
            r6 = 20
            if (r2 != 0) goto L59
            r2 = r6
        L59:
            int r2 = r2 - r8
            int r5 = r5 + 1
            if (r5 < r6) goto L5f
            goto L61
        L5f:
            r6 = r10
            goto L10
        L61:
            int r2 = r14.minSampleSize
            if (r5 < r2) goto L8a
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r2 = r14.strategy
            int[] r3 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r3[r2]
            if (r2 == r8) goto L7f
            r3 = 2
            if (r2 != r3) goto L79
            float r0 = r14.calculateLeastSquaresVelocity(r0, r1, r5)
            goto L85
        L79:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L7f:
            boolean r2 = r14.isDataDifferential
            float r0 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.access$calculateImpulseVelocity(r0, r1, r5, r2)
        L85:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r1 = (float) r1
            float r0 = r0 * r1
            return r0
        L8a:
            return r4
    }

    public final float calculateVelocity(float r4) {
            r3 = this;
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 <= 0) goto L7
            r1 = 1
            goto L8
        L7:
            r1 = 0
        L8:
            if (r1 != 0) goto L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "maximumVelocity should be a positive value. You specified="
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L1c:
            float r1 = r3.calculateVelocity()
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 != 0) goto L25
            goto L3a
        L25:
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L2c
            goto L3a
        L2c:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L35
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r1, r4)
            goto L3a
        L35:
            float r4 = -r4
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r4)
        L3a:
            return r0
    }

    public final boolean isDataDifferential() {
            r1 = this;
            boolean r0 = r1.isDataDifferential
            return r0
    }

    public final void resetTracking() {
            r6 = this;
            androidx.compose.ui.input.pointer.util.DataPointAtTime[] r0 = r6.samples
            r4 = 6
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            kotlin.collections.ArraysKt.fill$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            r6.index = r0
            return
    }
}
