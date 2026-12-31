package androidx.compose.ui.text;
/* compiled from: TextRange.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010\rJ\u0018\u0010$\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010&\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Landroidx/compose/ui/text/TextRange;", "", "packedValue", "", "constructor-impl", "(J)J", "collapsed", "", "getCollapsed-impl", "(J)Z", "end", "", "getEnd-impl", "(J)I", "length", "getLength-impl", "max", "getMax-impl", "min", "getMin-impl", "reversed", "getReversed-impl", "start", "getStart-impl", "contains", "other", "contains-5zc-tL8", "(JJ)Z", "offset", "contains-impl", "(JI)Z", "equals", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "intersects", "intersects-5zc-tL8", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextRange {
    public static final androidx.compose.ui.text.TextRange.Companion Companion = null;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: TextRange.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/TextRange$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/text/TextRange;", "getZero-d9O1mEE", "()J", "J", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getZero-d9O1mEE  reason: not valid java name */
        public final long m5789getZerod9O1mEE() {
                r2 = this;
                long r0 = androidx.compose.ui.text.TextRange.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.TextRange$Companion r0 = new androidx.compose.ui.text.TextRange$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.TextRange.Companion = r0
            r0 = 0
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0)
            androidx.compose.ui.text.TextRange.Zero = r0
            return
    }

    private /* synthetic */ TextRange(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.text.TextRange.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.TextRange m5772boximpl(long r1) {
            androidx.compose.ui.text.TextRange r0 = new androidx.compose.ui.text.TextRange
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m5773constructorimpl(long r0) {
            return r0
    }

    /* renamed from: contains-5zc-tL8  reason: not valid java name */
    public static final boolean m5774contains5zctL8(long r2, long r4) {
            int r0 = m5782getMinimpl(r2)
            int r1 = m5782getMinimpl(r4)
            if (r0 > r1) goto L16
            int r4 = m5781getMaximpl(r4)
            int r2 = m5781getMaximpl(r2)
            if (r4 > r2) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    /* renamed from: contains-impl  reason: not valid java name */
    public static final boolean m5775containsimpl(long r1, int r3) {
            int r0 = m5782getMinimpl(r1)
            int r1 = m5781getMaximpl(r1)
            r2 = 0
            if (r3 >= r1) goto Le
            if (r0 > r3) goto Le
            r2 = 1
        Le:
            return r2
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5776equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.text.TextRange
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.TextRange r6 = (androidx.compose.ui.text.TextRange) r6
            long r2 = r6.m5788unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5777equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    /* renamed from: getCollapsed-impl  reason: not valid java name */
    public static final boolean m5778getCollapsedimpl(long r1) {
            int r0 = m5784getStartimpl(r1)
            int r1 = m5779getEndimpl(r1)
            if (r0 != r1) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            return r1
    }

    /* renamed from: getEnd-impl  reason: not valid java name */
    public static final int m5779getEndimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    /* renamed from: getLength-impl  reason: not valid java name */
    public static final int m5780getLengthimpl(long r1) {
            int r0 = m5781getMaximpl(r1)
            int r1 = m5782getMinimpl(r1)
            int r0 = r0 - r1
            return r0
    }

    /* renamed from: getMax-impl  reason: not valid java name */
    public static final int m5781getMaximpl(long r2) {
            int r0 = m5784getStartimpl(r2)
            int r1 = m5779getEndimpl(r2)
            if (r0 <= r1) goto Lf
            int r2 = m5784getStartimpl(r2)
            goto L13
        Lf:
            int r2 = m5779getEndimpl(r2)
        L13:
            return r2
    }

    /* renamed from: getMin-impl  reason: not valid java name */
    public static final int m5782getMinimpl(long r2) {
            int r0 = m5784getStartimpl(r2)
            int r1 = m5779getEndimpl(r2)
            if (r0 <= r1) goto Lf
            int r2 = m5779getEndimpl(r2)
            goto L13
        Lf:
            int r2 = m5784getStartimpl(r2)
        L13:
            return r2
    }

    /* renamed from: getReversed-impl  reason: not valid java name */
    public static final boolean m5783getReversedimpl(long r1) {
            int r0 = m5784getStartimpl(r1)
            int r1 = m5779getEndimpl(r1)
            if (r0 <= r1) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            return r1
    }

    /* renamed from: getStart-impl  reason: not valid java name */
    public static final int m5784getStartimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5785hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: intersects-5zc-tL8  reason: not valid java name */
    public static final boolean m5786intersects5zctL8(long r2, long r4) {
            int r0 = m5782getMinimpl(r2)
            int r1 = m5781getMaximpl(r4)
            if (r0 >= r1) goto L16
            int r4 = m5782getMinimpl(r4)
            int r2 = m5781getMaximpl(r2)
            if (r4 >= r2) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5787toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextRange("
            r0.<init>(r1)
            int r1 = m5784getStartimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m5779getEndimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m5776equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m5785hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m5787toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m5788unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
