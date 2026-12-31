package androidx.compose.ui.unit;
/* compiled from: Dp.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\"H\u0017¢\u0006\u0004\b#\u0010$R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u00020\t8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u00020\t8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\f\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/ui/unit/DpOffset;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue$annotations", "()V", "x", "Landroidx/compose/ui/unit/Dp;", "getX-D9Ej5fM$annotations", "getX-D9Ej5fM", "(J)F", "y", "getY-D9Ej5fM$annotations", "getY-D9Ej5fM", "copy", "copy-tPigGR8", "(JFF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "minus", "minus-CB-Mgk4", "(JJ)J", "plus", "plus-CB-Mgk4", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DpOffset {
    public static final androidx.compose.ui.unit.DpOffset.Companion Companion = null;
    private static final long Unspecified = 0;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: Dp.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Landroidx/compose/ui/unit/DpOffset$Companion;", "", "()V", "Unspecified", "Landroidx/compose/ui/unit/DpOffset;", "getUnspecified-RKDOV3M", "()J", "J", "Zero", "getZero-RKDOV3M", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getUnspecified-RKDOV3M  reason: not valid java name */
        public final long m6369getUnspecifiedRKDOV3M() {
                r2 = this;
                long r0 = androidx.compose.ui.unit.DpOffset.access$getUnspecified$cp()
                return r0
        }

        /* renamed from: getZero-RKDOV3M  reason: not valid java name */
        public final long m6370getZeroRKDOV3M() {
                r2 = this;
                long r0 = androidx.compose.ui.unit.DpOffset.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.unit.DpOffset$Companion r0 = new androidx.compose.ui.unit.DpOffset$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.DpOffset.Companion = r0
            r0 = 0
            long r0 = m6355constructorimpl(r0)
            androidx.compose.ui.unit.DpOffset.Zero = r0
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r0 = m6355constructorimpl(r0)
            androidx.compose.ui.unit.DpOffset.Unspecified = r0
            return
    }

    private /* synthetic */ DpOffset(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.ui.unit.DpOffset.Unspecified
            return r0
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.unit.DpOffset.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.unit.DpOffset m6354boximpl(long r1) {
            androidx.compose.ui.unit.DpOffset r0 = new androidx.compose.ui.unit.DpOffset
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m6355constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-tPigGR8  reason: not valid java name */
    public static final long m6356copytPigGR8(long r2, float r4, float r5) {
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r0 = 32
            long r2 = r2 << r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m6355constructorimpl(r2)
            return r2
    }

    /* renamed from: copy-tPigGR8$default  reason: not valid java name */
    public static /* synthetic */ long m6357copytPigGR8$default(long r0, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            float r2 = m6360getXD9Ej5fM(r0)
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            float r3 = m6362getYD9Ej5fM(r0)
        L10:
            long r0 = m6356copytPigGR8(r0, r2, r3)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6358equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.unit.DpOffset
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.unit.DpOffset r6 = (androidx.compose.ui.unit.DpOffset) r6
            long r2 = r6.m6368unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6359equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static /* synthetic */ void getPackedValue$annotations() {
            return
    }

    /* renamed from: getX-D9Ej5fM  reason: not valid java name */
    public static final float m6360getXD9Ej5fM(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            return r1
    }

    /* renamed from: getX-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6361getXD9Ej5fM$annotations() {
            return
    }

    /* renamed from: getY-D9Ej5fM  reason: not valid java name */
    public static final float m6362getYD9Ej5fM(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            return r2
    }

    /* renamed from: getY-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6363getYD9Ej5fM$annotations() {
            return
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6364hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: minus-CB-Mgk4  reason: not valid java name */
    public static final long m6365minusCBMgk4(long r2, long r4) {
            float r0 = m6360getXD9Ej5fM(r2)
            float r1 = m6360getXD9Ej5fM(r4)
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r2 = m6362getYD9Ej5fM(r2)
            float r3 = m6362getYD9Ej5fM(r4)
            float r2 = r2 - r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r3 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m6355constructorimpl(r2)
            return r2
    }

    /* renamed from: plus-CB-Mgk4  reason: not valid java name */
    public static final long m6366plusCBMgk4(long r2, long r4) {
            float r0 = m6360getXD9Ej5fM(r2)
            float r1 = m6360getXD9Ej5fM(r4)
            float r0 = r0 + r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r2 = m6362getYD9Ej5fM(r2)
            float r3 = m6362getYD9Ej5fM(r4)
            float r2 = r2 + r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r3 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m6355constructorimpl(r2)
            return r2
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6367toStringimpl(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            float r1 = m6360getXD9Ej5fM(r2)
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r2 = m6362getYD9Ej5fM(r2)
            java.lang.String r2 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto L3b
        L39:
            java.lang.String r2 = "DpOffset.Unspecified"
        L3b:
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m6358equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m6364hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m6367toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m6368unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
