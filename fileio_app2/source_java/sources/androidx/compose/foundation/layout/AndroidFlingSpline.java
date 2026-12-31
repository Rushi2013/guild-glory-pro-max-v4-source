package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u001b\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline;", "", "()V", "NbSamples", "", "SplinePositions", "", "SplineTimes", "deceleration", "", "velocity", "", "friction", "flingPosition", "Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", "time", "flingPosition-LfoxSSI", "(F)J", "FlingResult", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidFlingSpline {
    public static final androidx.compose.foundation.layout.AndroidFlingSpline INSTANCE = null;
    private static final int NbSamples = 100;
    private static final float[] SplinePositions = null;
    private static final float[] SplineTimes = null;

    /* compiled from: WindowInsetsConnection.android.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", "", "packedValue", "", "constructor-impl", "(J)J", "distanceCoefficient", "", "getDistanceCoefficient-impl", "(J)F", "velocityCoefficient", "getVelocityCoefficient-impl", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FlingResult {
        private final long packedValue;

        private /* synthetic */ FlingResult(long r1) {
                r0 = this;
                r0.<init>()
                r0.packedValue = r1
                return
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult m552boximpl(long r1) {
                androidx.compose.foundation.layout.AndroidFlingSpline$FlingResult r0 = new androidx.compose.foundation.layout.AndroidFlingSpline$FlingResult
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static long m553constructorimpl(long r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m554equalsimpl(long r4, java.lang.Object r6) {
                boolean r0 = r6 instanceof androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.foundation.layout.AndroidFlingSpline$FlingResult r6 = (androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult) r6
                long r2 = r6.m560unboximpl()
                int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r4 == 0) goto L11
                return r1
            L11:
                r4 = 1
                return r4
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m555equalsimpl0(long r0, long r2) {
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                return r0
        }

        /* renamed from: getDistanceCoefficient-impl  reason: not valid java name */
        public static final float m556getDistanceCoefficientimpl(long r1) {
                r0 = 32
                long r1 = r1 >> r0
                int r1 = (int) r1
                float r1 = java.lang.Float.intBitsToFloat(r1)
                return r1
        }

        /* renamed from: getVelocityCoefficient-impl  reason: not valid java name */
        public static final float m557getVelocityCoefficientimpl(long r2) {
                r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r2 = r2 & r0
                int r2 = (int) r2
                float r2 = java.lang.Float.intBitsToFloat(r2)
                return r2
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m558hashCodeimpl(long r0) {
                int r0 = java.lang.Long.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m559toStringimpl(long r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FlingResult(packedValue="
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r3 = 41
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                return r2
        }

        public boolean equals(java.lang.Object r3) {
                r2 = this;
                long r0 = r2.packedValue
                boolean r3 = m554equalsimpl(r0, r3)
                return r3
        }

        public int hashCode() {
                r2 = this;
                long r0 = r2.packedValue
                int r0 = m558hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                long r0 = r2.packedValue
                java.lang.String r0 = m559toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ long m560unboximpl() {
                r2 = this;
                long r0 = r2.packedValue
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.AndroidFlingSpline r0 = new androidx.compose.foundation.layout.AndroidFlingSpline
            r0.<init>()
            androidx.compose.foundation.layout.AndroidFlingSpline.INSTANCE = r0
            r0 = 101(0x65, float:1.42E-43)
            float[] r1 = new float[r0]
            androidx.compose.foundation.layout.AndroidFlingSpline.SplinePositions = r1
            float[] r0 = new float[r0]
            androidx.compose.foundation.layout.AndroidFlingSpline.SplineTimes = r0
            r0 = 0
            r1 = 0
            r2 = r1
            r1 = r0
        L15:
            r3 = 100
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r2 >= r3) goto L95
            float r5 = (float) r2
            float r3 = (float) r3
            float r5 = r5 / r3
            r3 = r4
        L1f:
            float r6 = r3 - r0
            r7 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r7
            float r6 = r6 + r0
            r8 = 1077936128(0x40400000, float:3.0)
            float r9 = r6 * r8
            float r10 = r4 - r6
            float r9 = r9 * r10
            r11 = 1043542835(0x3e333333, float:0.175)
            float r12 = r10 * r11
            r13 = 1051931444(0x3eb33334, float:0.35000002)
            float r14 = r6 * r13
            float r12 = r12 + r14
            float r12 = r12 * r9
            float r14 = r6 * r6
            float r14 = r14 * r6
            float r12 = r12 + r14
            float r15 = r12 - r5
            float r15 = java.lang.Math.abs(r15)
            double r7 = (double) r15
            r17 = 4532020583610935537(0x3ee4f8b588e368f1, double:1.0E-5)
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r7 < 0) goto L54
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 <= 0) goto L52
            r3 = r6
            goto L1f
        L52:
            r0 = r6
            goto L1f
        L54:
            float[] r3 = androidx.compose.foundation.layout.AndroidFlingSpline.SplinePositions
            r7 = 1056964608(0x3f000000, float:0.5)
            float r10 = r10 * r7
            float r10 = r10 + r6
            float r9 = r9 * r10
            float r9 = r9 + r14
            r3[r2] = r9
            r3 = r4
        L5f:
            float r6 = r3 - r1
            r8 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r8
            float r6 = r6 + r1
            r9 = 1077936128(0x40400000, float:3.0)
            float r10 = r6 * r9
            float r12 = r4 - r6
            float r10 = r10 * r12
            float r14 = r12 * r7
            float r14 = r14 + r6
            float r14 = r14 * r10
            float r15 = r6 * r6
            float r15 = r15 * r6
            float r14 = r14 + r15
            float r16 = r14 - r5
            float r7 = java.lang.Math.abs(r16)
            double r8 = (double) r7
            int r7 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r7 < 0) goto L89
            int r7 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r7 <= 0) goto L85
            r3 = r6
            goto L86
        L85:
            r1 = r6
        L86:
            r7 = 1056964608(0x3f000000, float:0.5)
            goto L5f
        L89:
            float[] r3 = androidx.compose.foundation.layout.AndroidFlingSpline.SplineTimes
            float r12 = r12 * r11
            float r6 = r6 * r13
            float r12 = r12 + r6
            float r10 = r10 * r12
            float r10 = r10 + r15
            r3[r2] = r10
            int r2 = r2 + 1
            goto L15
        L95:
            float[] r0 = androidx.compose.foundation.layout.AndroidFlingSpline.SplineTimes
            r0[r3] = r4
            float[] r0 = androidx.compose.foundation.layout.AndroidFlingSpline.SplinePositions
            r0[r3] = r4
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

    /* renamed from: flingPosition-LfoxSSI  reason: not valid java name */
    public final long m551flingPositionLfoxSSI(float r7) {
            r6 = this;
            r0 = 100
            float r1 = (float) r0
            float r2 = r1 * r7
            int r2 = (int) r2
            if (r2 >= r0) goto L1b
            float r0 = (float) r2
            float r0 = r0 / r1
            int r3 = r2 + 1
            float r4 = (float) r3
            float r4 = r4 / r1
            float[] r1 = androidx.compose.foundation.layout.AndroidFlingSpline.SplinePositions
            r2 = r1[r2]
            r1 = r1[r3]
            float r1 = r1 - r2
            float r4 = r4 - r0
            float r1 = r1 / r4
            float r7 = r7 - r0
            float r7 = r7 * r1
            float r2 = r2 + r7
            goto L1e
        L1b:
            r2 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
        L1e:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r7
            r7 = 32
            long r2 = r2 << r7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            long r0 = androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult.m553constructorimpl(r0)
            return r0
    }
}
