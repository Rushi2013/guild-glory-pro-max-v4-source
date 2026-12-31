package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\u0088\u0001\u0002¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/SliderRange;", "", "packedValue", "", "constructor-impl", "(J)J", "endInclusive", "", "getEndInclusive$annotations", "()V", "getEndInclusive-impl", "(J)F", "getPackedValue", "()J", "start", "getStart$annotations", "getStart-impl", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderRange {
    public static final androidx.compose.material3.SliderRange.Companion Companion = null;
    private static final long Unspecified = 0;
    private final long packedValue;

    /* compiled from: Slider.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, d2 = {"Landroidx/compose/material3/SliderRange$Companion;", "", "()V", "Unspecified", "Landroidx/compose/material3/SliderRange;", "getUnspecified-FYbKRX4$annotations", "getUnspecified-FYbKRX4", "()J", "J", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getUnspecified-FYbKRX4$annotations  reason: not valid java name */
        public static /* synthetic */ void m2203getUnspecifiedFYbKRX4$annotations() {
                return
        }

        /* renamed from: getUnspecified-FYbKRX4  reason: not valid java name */
        public final long m2204getUnspecifiedFYbKRX4() {
                r2 = this;
                long r0 = androidx.compose.material3.SliderRange.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.SliderRange$Companion r0 = new androidx.compose.material3.SliderRange$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.SliderRange.Companion = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            long r0 = androidx.compose.material3.SliderKt.SliderRange(r0, r0)
            androidx.compose.material3.SliderRange.Unspecified = r0
            return
    }

    private /* synthetic */ SliderRange(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.material3.SliderRange.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.SliderRange m2194boximpl(long r1) {
            androidx.compose.material3.SliderRange r0 = new androidx.compose.material3.SliderRange
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m2195constructorimpl(long r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m2196equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.material3.SliderRange
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.SliderRange r6 = (androidx.compose.material3.SliderRange) r6
            long r2 = r6.m2202unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m2197equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static /* synthetic */ void getEndInclusive$annotations() {
            return
    }

    /* renamed from: getEndInclusive-impl  reason: not valid java name */
    public static final float m2198getEndInclusiveimpl(long r2) {
            long r0 = androidx.compose.material3.SliderRange.Unspecified
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L12
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
        L12:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "SliderRange is unspecified"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static /* synthetic */ void getStart$annotations() {
            return
    }

    /* renamed from: getStart-impl  reason: not valid java name */
    public static final float m2199getStartimpl(long r2) {
            long r0 = androidx.compose.material3.SliderRange.Unspecified
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Lf
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "SliderRange is unspecified"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m2200hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m2201toStringimpl(long r2) {
            boolean r0 = androidx.compose.material3.SliderKt.m2185isSpecifiedIf1S1O4(r2)
            if (r0 == 0) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = m2199getStartimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".."
            java.lang.StringBuilder r0 = r0.append(r1)
            float r2 = m2198getEndInclusiveimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            goto L28
        L26:
            java.lang.String r2 = "FloatRange.Unspecified"
        L28:
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m2196equalsimpl(r0, r3)
            return r3
    }

    public final long getPackedValue() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m2200hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m2201toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m2202unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
