package androidx.compose.ui.unit;
/* compiled from: IntSize.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0013\u0010\u000bJ\u001e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u001e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010 \u001a\u00020!H\u0017¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"Landroidx/compose/ui/unit/IntSize;", "", "packedValue", "", "constructor-impl", "(J)J", "height", "", "getHeight$annotations", "()V", "getHeight-impl", "(J)I", "getPackedValue$annotations", "width", "getWidth$annotations", "getWidth-impl", "component1", "component1-impl", "component2", "component2-impl", "div", "other", "div-YEO4UFw", "(JI)J", "equals", "", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "times", "times-YEO4UFw", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntSize {
    public static final androidx.compose.ui.unit.IntSize.Companion Companion = null;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: IntSize.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/ui/unit/IntSize$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/unit/IntSize;", "getZero-YbymL2g", "()J", "J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getZero-YbymL2g  reason: not valid java name */
        public final long m6474getZeroYbymL2g() {
                r2 = this;
                long r0 = androidx.compose.ui.unit.IntSize.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.unit.IntSize$Companion r0 = new androidx.compose.ui.unit.IntSize$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.IntSize.Companion = r0
            r0 = 0
            long r0 = m6464constructorimpl(r0)
            androidx.compose.ui.unit.IntSize.Zero = r0
            return
    }

    private /* synthetic */ IntSize(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.unit.IntSize.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.unit.IntSize m6461boximpl(long r1) {
            androidx.compose.ui.unit.IntSize r0 = new androidx.compose.ui.unit.IntSize
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final int m6462component1impl(long r0) {
            int r0 = m6469getWidthimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final int m6463component2impl(long r0) {
            int r0 = m6468getHeightimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m6464constructorimpl(long r0) {
            return r0
    }

    /* renamed from: div-YEO4UFw  reason: not valid java name */
    public static final long m6465divYEO4UFw(long r4, int r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            int r1 = r1 / r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            int r4 = r4 / r6
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6464constructorimpl(r4)
            return r4
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6466equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.unit.IntSize
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.unit.IntSize r6 = (androidx.compose.ui.unit.IntSize) r6
            long r2 = r6.m6473unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6467equalsimpl0(long r0, long r2) {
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
    public static final int m6468getHeightimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    public static /* synthetic */ void getPackedValue$annotations() {
            return
    }

    public static /* synthetic */ void getWidth$annotations() {
            return
    }

    /* renamed from: getWidth-impl  reason: not valid java name */
    public static final int m6469getWidthimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6470hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: times-YEO4UFw  reason: not valid java name */
    public static final long m6471timesYEO4UFw(long r4, int r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            int r1 = r1 * r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            int r4 = r4 * r6
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6464constructorimpl(r4)
            return r4
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6472toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = m6469getWidthimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " x "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m6468getHeightimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m6466equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m6470hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m6472toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m6473unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
