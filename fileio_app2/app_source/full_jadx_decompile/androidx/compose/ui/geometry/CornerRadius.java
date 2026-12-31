package androidx.compose.ui.geometry;
/* compiled from: CornerRadius.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 12\u00020\u0001:\u00011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\tH\u0087\n¢\u0006\u0004\b\u0013\u0010\fJ'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b(\u0010&J\u001e\u0010)\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0016\u0010/\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\f\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00062"}, d2 = {"Landroidx/compose/ui/geometry/CornerRadius;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue$annotations", "()V", "x", "", "getX$annotations", "getX-impl", "(J)F", "y", "getY$annotations", "getY-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-OHQCggk", "(JFF)J", "div", "operand", "div-Bz7bX_o", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "minus", "minus-vF7b-mM", "(JJ)J", "plus", "plus-vF7b-mM", "times", "times-Bz7bX_o", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "unaryMinus", "unaryMinus-kKHJgLs", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CornerRadius {
    public static final androidx.compose.ui.geometry.CornerRadius.Companion Companion = null;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: CornerRadius.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, d2 = {"Landroidx/compose/ui/geometry/CornerRadius$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/geometry/CornerRadius;", "getZero-kKHJgLs$annotations", "getZero-kKHJgLs", "()J", "J", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getZero-kKHJgLs$annotations  reason: not valid java name */
        public static /* synthetic */ void m3583getZerokKHJgLs$annotations() {
                return
        }

        /* renamed from: getZero-kKHJgLs  reason: not valid java name */
        public final long m3584getZerokKHJgLs() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.CornerRadius.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.geometry.CornerRadius$Companion r0 = new androidx.compose.ui.geometry.CornerRadius$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.geometry.CornerRadius.Companion = r0
            r0 = 0
            r2 = 2
            long r0 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r0, r2, r1)
            androidx.compose.ui.geometry.CornerRadius.Zero = r0
            return
    }

    private /* synthetic */ CornerRadius(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.geometry.CornerRadius.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.geometry.CornerRadius m3565boximpl(long r1) {
            androidx.compose.ui.geometry.CornerRadius r0 = new androidx.compose.ui.geometry.CornerRadius
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final float m3566component1impl(long r0) {
            float r0 = m3574getXimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final float m3567component2impl(long r0) {
            float r0 = m3575getYimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m3568constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-OHQCggk  reason: not valid java name */
    public static final long m3569copyOHQCggk(long r0, float r2, float r3) {
            long r0 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r2, r3)
            return r0
    }

    /* renamed from: copy-OHQCggk$default  reason: not valid java name */
    public static /* synthetic */ long m3570copyOHQCggk$default(long r0, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            float r2 = m3574getXimpl(r0)
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            float r3 = m3575getYimpl(r0)
        L10:
            long r0 = m3569copyOHQCggk(r0, r2, r3)
            return r0
    }

    /* renamed from: div-Bz7bX_o  reason: not valid java name */
    public static final long m3571divBz7bX_o(long r1, float r3) {
            float r0 = m3574getXimpl(r1)
            float r0 = r0 / r3
            float r1 = m3575getYimpl(r1)
            float r1 = r1 / r3
            long r1 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r1)
            return r1
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3572equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.geometry.CornerRadius
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.geometry.CornerRadius r6 = (androidx.compose.ui.geometry.CornerRadius) r6
            long r2 = r6.m3582unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3573equalsimpl0(long r0, long r2) {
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
    public static final float m3574getXimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static /* synthetic */ void getY$annotations() {
            return
    }

    /* renamed from: getY-impl  reason: not valid java name */
    public static final float m3575getYimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3576hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: minus-vF7b-mM  reason: not valid java name */
    public static final long m3577minusvF7bmM(long r2, long r4) {
            float r0 = m3574getXimpl(r2)
            float r1 = m3574getXimpl(r4)
            float r0 = r0 - r1
            float r2 = m3575getYimpl(r2)
            float r3 = m3575getYimpl(r4)
            float r2 = r2 - r3
            long r2 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r2)
            return r2
    }

    /* renamed from: plus-vF7b-mM  reason: not valid java name */
    public static final long m3578plusvF7bmM(long r2, long r4) {
            float r0 = m3574getXimpl(r2)
            float r1 = m3574getXimpl(r4)
            float r0 = r0 + r1
            float r2 = m3575getYimpl(r2)
            float r3 = m3575getYimpl(r4)
            float r2 = r2 + r3
            long r2 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r2)
            return r2
    }

    /* renamed from: times-Bz7bX_o  reason: not valid java name */
    public static final long m3579timesBz7bX_o(long r1, float r3) {
            float r0 = m3574getXimpl(r1)
            float r0 = r0 * r3
            float r1 = m3575getYimpl(r1)
            float r1 = r1 * r3
            long r1 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r1)
            return r1
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3580toStringimpl(long r4) {
            float r0 = m3574getXimpl(r4)
            float r1 = m3575getYimpl(r4)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 41
            r2 = 1
            if (r0 != 0) goto L2b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "CornerRadius.circular("
            r0.<init>(r3)
            float r4 = m3574getXimpl(r4)
            java.lang.String r4 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r4, r2)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            goto L58
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "CornerRadius.elliptical("
            r0.<init>(r3)
            float r3 = m3574getXimpl(r4)
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r2)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = ", "
            java.lang.StringBuilder r0 = r0.append(r3)
            float r4 = m3575getYimpl(r4)
            java.lang.String r4 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r4, r2)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
        L58:
            return r4
    }

    /* renamed from: unaryMinus-kKHJgLs  reason: not valid java name */
    public static final long m3581unaryMinuskKHJgLs(long r1) {
            float r0 = m3574getXimpl(r1)
            float r0 = -r0
            float r1 = m3575getYimpl(r1)
            float r1 = -r1
            long r1 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r1)
            return r1
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m3572equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m3576hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m3580toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m3582unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
