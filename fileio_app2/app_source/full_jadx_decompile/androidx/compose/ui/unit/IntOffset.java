package androidx.compose.ui.unit;
/* compiled from: IntOffset.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0013\u0010\fJ'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010\fJ\u001b\u0010#\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b'\u0010%J\u001e\u0010(\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b,\u0010\u001bJ\u000f\u0010-\u001a\u00020.H\u0017¢\u0006\u0004\b/\u00100J\u0016\u00101\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\f\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"Landroidx/compose/ui/unit/IntOffset;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue$annotations", "()V", "x", "", "getX$annotations", "getX-impl", "(J)I", "y", "getY$annotations", "getY-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-iSbpLlY", "(JII)J", "div", "operand", "", "div-Bjo55l4", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "minus", "minus-qkQi6aY", "(JJ)J", "plus", "plus-qkQi6aY", "rem", "rem-Bjo55l4", "(JI)J", "times", "times-Bjo55l4", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "unaryMinus", "unaryMinus-nOcc-ac", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntOffset {
    public static final androidx.compose.ui.unit.IntOffset.Companion Companion = null;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: IntOffset.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/ui/unit/IntOffset$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/unit/IntOffset;", "getZero-nOcc-ac", "()J", "J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getZero-nOcc-ac  reason: not valid java name */
        public final long m6437getZeronOccac() {
                r2 = this;
                long r0 = androidx.compose.ui.unit.IntOffset.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.unit.IntOffset$Companion r0 = new androidx.compose.ui.unit.IntOffset$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.IntOffset.Companion = r0
            r0 = 0
            long r0 = m6421constructorimpl(r0)
            androidx.compose.ui.unit.IntOffset.Zero = r0
            return
    }

    private /* synthetic */ IntOffset(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.unit.IntOffset.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.unit.IntOffset m6418boximpl(long r1) {
            androidx.compose.ui.unit.IntOffset r0 = new androidx.compose.ui.unit.IntOffset
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final int m6419component1impl(long r0) {
            int r0 = m6427getXimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final int m6420component2impl(long r0) {
            int r0 = m6428getYimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m6421constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-iSbpLlY  reason: not valid java name */
    public static final long m6422copyiSbpLlY(long r2, int r4, int r5) {
            long r2 = (long) r4
            r4 = 32
            long r2 = r2 << r4
            long r4 = (long) r5
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m6421constructorimpl(r2)
            return r2
    }

    /* renamed from: copy-iSbpLlY$default  reason: not valid java name */
    public static /* synthetic */ long m6423copyiSbpLlY$default(long r2, int r4, int r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L9
            r4 = 32
            long r0 = r2 >> r4
            int r4 = (int) r0
        L9:
            r6 = r6 & 2
            if (r6 == 0) goto L14
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
        L14:
            long r2 = m6422copyiSbpLlY(r2, r4, r5)
            return r2
    }

    /* renamed from: div-Bjo55l4  reason: not valid java name */
    public static final long m6424divBjo55l4(long r4, float r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            float r1 = (float) r1
            float r1 = r1 / r6
            int r1 = java.lang.Math.round(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 / r6
            int r4 = java.lang.Math.round(r4)
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6425equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.unit.IntOffset
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.unit.IntOffset r6 = (androidx.compose.ui.unit.IntOffset) r6
            long r2 = r6.m6436unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6426equalsimpl0(long r0, long r2) {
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

    public static /* synthetic */ void getX$annotations() {
            return
    }

    /* renamed from: getX-impl  reason: not valid java name */
    public static final int m6427getXimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    public static /* synthetic */ void getY$annotations() {
            return
    }

    /* renamed from: getY-impl  reason: not valid java name */
    public static final int m6428getYimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6429hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: minus-qkQi6aY  reason: not valid java name */
    public static final long m6430minusqkQi6aY(long r4, long r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            long r2 = r6 >> r0
            int r2 = (int) r2
            int r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            long r5 = r6 & r2
            int r5 = (int) r5
            int r4 = r4 - r5
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: plus-qkQi6aY  reason: not valid java name */
    public static final long m6431plusqkQi6aY(long r4, long r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            long r2 = r6 >> r0
            int r2 = (int) r2
            int r1 = r1 + r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            long r5 = r6 & r2
            int r5 = (int) r5
            int r4 = r4 + r5
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: rem-Bjo55l4  reason: not valid java name */
    public static final long m6432remBjo55l4(long r4, int r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            int r1 = r1 % r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            int r4 = r4 % r6
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: times-Bjo55l4  reason: not valid java name */
    public static final long m6433timesBjo55l4(long r4, float r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            float r1 = (float) r1
            float r1 = r1 * r6
            int r1 = java.lang.Math.round(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 * r6
            int r4 = java.lang.Math.round(r4)
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            long r4 = m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6434toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            int r1 = m6427getXimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m6428getYimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: unaryMinus-nOcc-ac  reason: not valid java name */
    public static final long m6435unaryMinusnOccac(long r6) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            int r1 = -r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            int r6 = -r6
            long r4 = (long) r1
            long r0 = r4 << r0
            long r6 = (long) r6
            long r6 = r6 & r2
            long r6 = r6 | r0
            long r6 = m6421constructorimpl(r6)
            return r6
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m6425equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m6429hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m6434toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m6436unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
