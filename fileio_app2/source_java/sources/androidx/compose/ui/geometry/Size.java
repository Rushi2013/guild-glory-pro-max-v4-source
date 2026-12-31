package androidx.compose.ui.geometry;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0019\u0010\u000bJ'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000b\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"Landroidx/compose/ui/geometry/Size;", "", "packedValue", "", "constructor-impl", "(J)J", "height", "", "getHeight$annotations", "()V", "getHeight-impl", "(J)F", "maxDimension", "getMaxDimension$annotations", "getMaxDimension-impl", "minDimension", "getMinDimension$annotations", "getMinDimension-impl", "getPackedValue$annotations", "width", "getWidth$annotations", "getWidth-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-xjbvk4A", "(JFF)J", "div", "operand", "div-7Ah8Wj8", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "isEmpty", "isEmpty-impl", "(J)Z", "times", "times-7Ah8Wj8", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Size {
    public static final androidx.compose.ui.geometry.Size.Companion Companion = null;
    private static final long Unspecified = 0;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: Size.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/ui/geometry/Size$Companion;", "", "()V", "Unspecified", "Landroidx/compose/ui/geometry/Size;", "getUnspecified-NH-jbRc$annotations", "getUnspecified-NH-jbRc", "()J", "J", "Zero", "getZero-NH-jbRc$annotations", "getZero-NH-jbRc", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: getUnspecified-NH-jbRc$annotations  reason: not valid java name */
        public static /* synthetic */ void m3674getUnspecifiedNHjbRc$annotations() {
                return
        }

        /* renamed from: getZero-NH-jbRc$annotations  reason: not valid java name */
        public static /* synthetic */ void m3675getZeroNHjbRc$annotations() {
                return
        }

        /* renamed from: getUnspecified-NH-jbRc  reason: not valid java name */
        public final long m3676getUnspecifiedNHjbRc() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.Size.access$getUnspecified$cp()
                return r0
        }

        /* renamed from: getZero-NH-jbRc  reason: not valid java name */
        public final long m3677getZeroNHjbRc() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.Size.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.geometry.Size$Companion r0 = new androidx.compose.ui.geometry.Size$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.geometry.Size.Companion = r0
            r0 = 0
            long r0 = m3659constructorimpl(r0)
            androidx.compose.ui.geometry.Size.Zero = r0
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r0 = m3659constructorimpl(r0)
            androidx.compose.ui.geometry.Size.Unspecified = r0
            return
    }

    private /* synthetic */ Size(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.ui.geometry.Size.Unspecified
            return r0
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.geometry.Size.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.geometry.Size m3656boximpl(long r1) {
            androidx.compose.ui.geometry.Size r0 = new androidx.compose.ui.geometry.Size
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final float m3657component1impl(long r0) {
            float r0 = m3668getWidthimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final float m3658component2impl(long r0) {
            float r0 = m3665getHeightimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m3659constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-xjbvk4A  reason: not valid java name */
    public static final long m3660copyxjbvk4A(long r2, float r4, float r5) {
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r0 = 32
            long r2 = r2 << r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m3659constructorimpl(r2)
            return r2
    }

    /* renamed from: copy-xjbvk4A$default  reason: not valid java name */
    public static /* synthetic */ long m3661copyxjbvk4A$default(long r2, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto Ld
            r4 = 32
            long r0 = r2 >> r4
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
        Ld:
            r6 = r6 & 2
            if (r6 == 0) goto L1c
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
        L1c:
            long r2 = m3660copyxjbvk4A(r2, r4, r5)
            return r2
    }

    /* renamed from: div-7Ah8Wj8  reason: not valid java name */
    public static final long m3662div7Ah8Wj8(long r6, float r8) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 / r8
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 / r8
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r0 = r4 & r2
            long r6 = r6 | r0
            long r6 = m3659constructorimpl(r6)
            return r6
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3663equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.geometry.Size
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.geometry.Size r6 = (androidx.compose.ui.geometry.Size) r6
            long r2 = r6.m3673unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3664equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static /* synthetic */ void getHeight$annotations() {
            return
    }

    /* renamed from: getHeight-impl  reason: not valid java name */
    public static final float m3665getHeightimpl(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static /* synthetic */ void getMaxDimension$annotations() {
            return
    }

    /* renamed from: getMaxDimension-impl  reason: not valid java name */
    public static final float m3666getMaxDimensionimpl(long r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r0 = r4 >> r0
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = java.lang.Math.max(r0, r4)
            return r4
    }

    public static /* synthetic */ void getMinDimension$annotations() {
            return
    }

    /* renamed from: getMinDimension-impl  reason: not valid java name */
    public static final float m3667getMinDimensionimpl(long r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r0 = r4 >> r0
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = java.lang.Math.min(r0, r4)
            return r4
    }

    public static /* synthetic */ void getPackedValue$annotations() {
            return
    }

    public static /* synthetic */ void getWidth$annotations() {
            return
    }

    /* renamed from: getWidth-impl  reason: not valid java name */
    public static final float m3668getWidthimpl(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3669hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: isEmpty-impl  reason: not valid java name */
    public static final boolean m3670isEmptyimpl(long r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r0 = r0 & r4
            r2 = 31
            long r0 = r0 >>> r2
            r2 = -1
            long r2 = (long) r2
            long r0 = r0 * r2
            long r0 = ~r0
            long r4 = r4 & r0
            r0 = 32
            long r0 = r4 >>> r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 & r0
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L2f
            r4 = 1
            goto L30
        L2f:
            r4 = 0
        L30:
            return r4
    }

    /* renamed from: times-7Ah8Wj8  reason: not valid java name */
    public static final long m3671times7Ah8Wj8(long r6, float r8) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 * r8
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 * r8
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r0 = r4 & r2
            long r6 = r6 | r0
            long r6 = m3659constructorimpl(r6)
            return r6
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3672toStringimpl(long r3) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L3a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            float r1 = m3668getWidthimpl(r3)
            r2 = 1
            java.lang.String r1 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r3 = m3665getHeightimpl(r3)
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r2)
            java.lang.StringBuilder r3 = r0.append(r3)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L3c
        L3a:
            java.lang.String r3 = "Size.Unspecified"
        L3c:
            return r3
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m3663equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m3669hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m3672toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m3673unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
