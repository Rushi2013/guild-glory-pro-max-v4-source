package androidx.compose.ui.layout;
/* compiled from: ScaleFactor.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0013\u0010\fJ'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001e\u0010$\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010\u001aJ\u000f\u0010&\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\f\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Landroidx/compose/ui/layout/ScaleFactor;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue$annotations", "()V", "scaleX", "", "getScaleX$annotations", "getScaleX-impl", "(J)F", "scaleY", "getScaleY$annotations", "getScaleY-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-8GGzs04", "(JFF)J", "div", "operand", "div-44nBxM0", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "times", "times-44nBxM0", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScaleFactor {
    public static final androidx.compose.ui.layout.ScaleFactor.Companion Companion = null;
    private static final long Unspecified = 0;
    private final long packedValue;

    /* compiled from: ScaleFactor.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, d2 = {"Landroidx/compose/ui/layout/ScaleFactor$Companion;", "", "()V", "Unspecified", "Landroidx/compose/ui/layout/ScaleFactor;", "getUnspecified-_hLwfpc$annotations", "getUnspecified-_hLwfpc", "()J", "J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getUnspecified-_hLwfpc$annotations  reason: not valid java name */
        public static /* synthetic */ void m5270getUnspecified_hLwfpc$annotations() {
                return
        }

        /* renamed from: getUnspecified-_hLwfpc  reason: not valid java name */
        public final long m5271getUnspecified_hLwfpc() {
                r2 = this;
                long r0 = androidx.compose.ui.layout.ScaleFactor.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.layout.ScaleFactor$Companion r0 = new androidx.compose.ui.layout.ScaleFactor$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.layout.ScaleFactor.Companion = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            long r0 = androidx.compose.ui.layout.ScaleFactorKt.ScaleFactor(r0, r0)
            androidx.compose.ui.layout.ScaleFactor.Unspecified = r0
            return
    }

    private /* synthetic */ ScaleFactor(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.ui.layout.ScaleFactor.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.ScaleFactor m5255boximpl(long r1) {
            androidx.compose.ui.layout.ScaleFactor r0 = new androidx.compose.ui.layout.ScaleFactor
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final float m5256component1impl(long r0) {
            float r0 = m5264getScaleXimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final float m5257component2impl(long r0) {
            float r0 = m5265getScaleYimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m5258constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-8GGzs04  reason: not valid java name */
    public static final long m5259copy8GGzs04(long r0, float r2, float r3) {
            long r0 = androidx.compose.ui.layout.ScaleFactorKt.ScaleFactor(r2, r3)
            return r0
    }

    /* renamed from: copy-8GGzs04$default  reason: not valid java name */
    public static /* synthetic */ long m5260copy8GGzs04$default(long r0, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            float r2 = m5264getScaleXimpl(r0)
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            float r3 = m5265getScaleYimpl(r0)
        L10:
            long r0 = m5259copy8GGzs04(r0, r2, r3)
            return r0
    }

    /* renamed from: div-44nBxM0  reason: not valid java name */
    public static final long m5261div44nBxM0(long r1, float r3) {
            float r0 = m5264getScaleXimpl(r1)
            float r0 = r0 / r3
            float r1 = m5265getScaleYimpl(r1)
            float r1 = r1 / r3
            long r1 = androidx.compose.ui.layout.ScaleFactorKt.ScaleFactor(r0, r1)
            return r1
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5262equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.layout.ScaleFactor
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.layout.ScaleFactor r6 = (androidx.compose.ui.layout.ScaleFactor) r6
            long r2 = r6.m5269unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5263equalsimpl0(long r0, long r2) {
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

    public static /* synthetic */ void getScaleX$annotations() {
            return
    }

    /* renamed from: getScaleX-impl  reason: not valid java name */
    public static final float m5264getScaleXimpl(long r2) {
            long r0 = androidx.compose.ui.layout.ScaleFactor.Unspecified
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "ScaleFactor is unspecified"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static /* synthetic */ void getScaleY$annotations() {
            return
    }

    /* renamed from: getScaleY-impl  reason: not valid java name */
    public static final float m5265getScaleYimpl(long r2) {
            long r0 = androidx.compose.ui.layout.ScaleFactor.Unspecified
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "ScaleFactor is unspecified"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5266hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: times-44nBxM0  reason: not valid java name */
    public static final long m5267times44nBxM0(long r1, float r3) {
            float r0 = m5264getScaleXimpl(r1)
            float r0 = r0 * r3
            float r1 = m5265getScaleYimpl(r1)
            float r1 = r1 * r3
            long r1 = androidx.compose.ui.layout.ScaleFactorKt.ScaleFactor(r0, r1)
            return r1
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5268toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScaleFactor("
            r0.<init>(r1)
            float r1 = m5264getScaleXimpl(r2)
            float r1 = androidx.compose.ui.layout.ScaleFactorKt.access$roundToTenths(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r2 = m5265getScaleYimpl(r2)
            float r2 = androidx.compose.ui.layout.ScaleFactorKt.access$roundToTenths(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m5262equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m5266hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m5268toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m5269unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
