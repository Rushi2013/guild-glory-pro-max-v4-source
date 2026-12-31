package androidx.compose.foundation.text.modifiers;
/* compiled from: InlineDensity.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0011\b\u0002\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\t\u0092\u0001\u00020\n¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/modifiers/InlineDensity;", "", "density", "", "fontScale", "constructor-impl", "(FF)J", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)J", "packedValue", "", "(J)J", "getDensity-impl", "(J)F", "getFontScale-impl", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InlineDensity {
    public static final androidx.compose.foundation.text.modifiers.InlineDensity.Companion Companion = null;
    private static final long Unspecified = 0;
    private final long packedValue;

    /* compiled from: InlineDensity.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/modifiers/InlineDensity$Companion;", "", "()V", "Unspecified", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "getUnspecified-L26CHvs", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getUnspecified-L26CHvs  reason: not valid java name */
        public final long m1298getUnspecifiedL26CHvs() {
                r2 = this;
                long r0 = androidx.compose.foundation.text.modifiers.InlineDensity.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.modifiers.InlineDensity$Companion r0 = new androidx.compose.foundation.text.modifiers.InlineDensity$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.modifiers.InlineDensity.Companion = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            long r0 = m1288constructorimpl(r0, r0)
            androidx.compose.foundation.text.modifiers.InlineDensity.Unspecified = r0
            return
    }

    private /* synthetic */ InlineDensity(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.foundation.text.modifiers.InlineDensity.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.InlineDensity m1287boximpl(long r1) {
            androidx.compose.foundation.text.modifiers.InlineDensity r0 = new androidx.compose.foundation.text.modifiers.InlineDensity
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m1288constructorimpl(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = m1289constructorimpl(r4)
            return r4
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static long m1289constructorimpl(long r0) {
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m1290constructorimpl(androidx.compose.ui.unit.Density r2) {
            float r0 = r2.getDensity()
            float r2 = r2.getFontScale()
            long r0 = m1288constructorimpl(r0, r2)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1291equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.foundation.text.modifiers.InlineDensity
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.text.modifiers.InlineDensity r6 = (androidx.compose.foundation.text.modifiers.InlineDensity) r6
            long r2 = r6.m1297unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1292equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    /* renamed from: getDensity-impl  reason: not valid java name */
    public static final float m1293getDensityimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    /* renamed from: getFontScale-impl  reason: not valid java name */
    public static final float m1294getFontScaleimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1295hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1296toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InlineDensity(density="
            r0.<init>(r1)
            float r1 = m1293getDensityimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontScale="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r2 = m1294getFontScaleimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m1291equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m1295hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m1296toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m1297unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
