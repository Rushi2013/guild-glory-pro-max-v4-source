package androidx.compose.ui.geometry;
/* compiled from: Offset.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 92\u00020\u0001:\u00019B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b\u0012\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\"\u0010\u000bJ\u0010\u0010#\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001bH\u0007¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b.\u0010,J\u001e\u0010/\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u0010\u0019J\u001e\u00101\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u0010\u0019J\u000f\u00103\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0016\u00107\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b8\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006:"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "", "packedValue", "", "constructor-impl", "(J)J", "x", "", "getX$annotations", "()V", "getX-impl", "(J)F", "y", "getY$annotations", "getY-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-dBAh8RU", "(JFF)J", "div", "operand", "div-tuRUvjQ", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "getDistance", "getDistance-impl", "getDistanceSquared", "getDistanceSquared-impl", "hashCode", "", "hashCode-impl", "(J)I", "isValid", "isValid-impl", "(J)Z", "minus", "minus-MK-Hz9U", "(JJ)J", "plus", "plus-MK-Hz9U", "rem", "rem-tuRUvjQ", "times", "times-tuRUvjQ", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "unaryMinus", "unaryMinus-F1C5BW0", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Offset {
    public static final androidx.compose.ui.geometry.Offset.Companion Companion = null;
    private static final long Infinite = 0;
    private static final long Unspecified = 0;
    private static final long Zero = 0;
    private final long packedValue;

    /* compiled from: Offset.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/geometry/Offset$Companion;", "", "()V", "Infinite", "Landroidx/compose/ui/geometry/Offset;", "getInfinite-F1C5BW0$annotations", "getInfinite-F1C5BW0", "()J", "J", "Unspecified", "getUnspecified-F1C5BW0$annotations", "getUnspecified-F1C5BW0", "Zero", "getZero-F1C5BW0$annotations", "getZero-F1C5BW0", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getInfinite-F1C5BW0$annotations  reason: not valid java name */
        public static /* synthetic */ void m3610getInfiniteF1C5BW0$annotations() {
                return
        }

        /* renamed from: getUnspecified-F1C5BW0$annotations  reason: not valid java name */
        public static /* synthetic */ void m3611getUnspecifiedF1C5BW0$annotations() {
                return
        }

        /* renamed from: getZero-F1C5BW0$annotations  reason: not valid java name */
        public static /* synthetic */ void m3612getZeroF1C5BW0$annotations() {
                return
        }

        /* renamed from: getInfinite-F1C5BW0  reason: not valid java name */
        public final long m3613getInfiniteF1C5BW0() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.Offset.access$getInfinite$cp()
                return r0
        }

        /* renamed from: getUnspecified-F1C5BW0  reason: not valid java name */
        public final long m3614getUnspecifiedF1C5BW0() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.Offset.access$getUnspecified$cp()
                return r0
        }

        /* renamed from: getZero-F1C5BW0  reason: not valid java name */
        public final long m3615getZeroF1C5BW0() {
                r2 = this;
                long r0 = androidx.compose.ui.geometry.Offset.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.geometry.Offset$Companion r0 = new androidx.compose.ui.geometry.Offset$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.geometry.Offset.Companion = r0
            r0 = 0
            long r0 = m3591constructorimpl(r0)
            androidx.compose.ui.geometry.Offset.Zero = r0
            r0 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            long r0 = m3591constructorimpl(r0)
            androidx.compose.ui.geometry.Offset.Infinite = r0
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r0 = m3591constructorimpl(r0)
            androidx.compose.ui.geometry.Offset.Unspecified = r0
            return
    }

    private /* synthetic */ Offset(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getInfinite$cp() {
            long r0 = androidx.compose.ui.geometry.Offset.Infinite
            return r0
    }

    public static final /* synthetic */ long access$getUnspecified$cp() {
            long r0 = androidx.compose.ui.geometry.Offset.Unspecified
            return r0
    }

    public static final /* synthetic */ long access$getZero$cp() {
            long r0 = androidx.compose.ui.geometry.Offset.Zero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.geometry.Offset m3588boximpl(long r1) {
            androidx.compose.ui.geometry.Offset r0 = new androidx.compose.ui.geometry.Offset
            r0.<init>(r1)
            return r0
    }

    /* renamed from: component1-impl  reason: not valid java name */
    public static final float m3589component1impl(long r0) {
            float r0 = m3599getXimpl(r0)
            return r0
    }

    /* renamed from: component2-impl  reason: not valid java name */
    public static final float m3590component2impl(long r0) {
            float r0 = m3600getYimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m3591constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-dBAh8RU  reason: not valid java name */
    public static final long m3592copydBAh8RU(long r2, float r4, float r5) {
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r0 = 32
            long r2 = r2 << r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            long r2 = m3591constructorimpl(r2)
            return r2
    }

    /* renamed from: copy-dBAh8RU$default  reason: not valid java name */
    public static /* synthetic */ long m3593copydBAh8RU$default(long r2, float r4, float r5, int r6, java.lang.Object r7) {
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
            long r2 = m3592copydBAh8RU(r2, r4, r5)
            return r2
    }

    /* renamed from: div-tuRUvjQ  reason: not valid java name */
    public static final long m3594divtuRUvjQ(long r6, float r8) {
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
            long r6 = m3591constructorimpl(r6)
            return r6
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3595equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.geometry.Offset
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.geometry.Offset r6 = (androidx.compose.ui.geometry.Offset) r6
            long r2 = r6.m3609unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3596equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    /* renamed from: getDistance-impl  reason: not valid java name */
    public static final float m3597getDistanceimpl(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r0 = r0 + r3
            double r3 = (double) r0
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            return r3
    }

    /* renamed from: getDistanceSquared-impl  reason: not valid java name */
    public static final float m3598getDistanceSquaredimpl(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r0 = r0 + r3
            return r0
    }

    public static /* synthetic */ void getX$annotations() {
            return
    }

    /* renamed from: getX-impl  reason: not valid java name */
    public static final float m3599getXimpl(long r1) {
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
    public static final float m3600getYimpl(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3601hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: isValid-impl  reason: not valid java name */
    public static final boolean m3602isValidimpl(long r2) {
            r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r0 = 9187343246269874177(0x7f8000017f800001, double:1.4044497680738353E306)
            long r0 = r2 - r0
            long r2 = ~r2
            long r2 = r2 & r0
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r2 = r2 & r0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    /* renamed from: minus-MK-Hz9U  reason: not valid java name */
    public static final long m3603minusMKHz9U(long r6, long r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r8 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r7 = r8 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r6 = r6 - r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r8 = r4 & r2
            long r6 = r6 | r8
            long r6 = m3591constructorimpl(r6)
            return r6
    }

    /* renamed from: plus-MK-Hz9U  reason: not valid java name */
    public static final long m3604plusMKHz9U(long r6, long r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r8 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = r1 + r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r7 = r8 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r6 = r6 + r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r8 = r4 & r2
            long r6 = r6 | r8
            long r6 = m3591constructorimpl(r6)
            return r6
    }

    /* renamed from: rem-tuRUvjQ  reason: not valid java name */
    public static final long m3605remtuRUvjQ(long r6, float r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 % r8
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 % r8
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r0 = r4 & r2
            long r6 = r6 | r0
            long r6 = m3591constructorimpl(r6)
            return r6
    }

    /* renamed from: times-tuRUvjQ  reason: not valid java name */
    public static final long m3606timestuRUvjQ(long r6, float r8) {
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
            long r6 = m3591constructorimpl(r6)
            return r6
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3607toStringimpl(long r3) {
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r3)
            if (r0 == 0) goto L37
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Offset("
            r0.<init>(r1)
            float r1 = m3599getXimpl(r3)
            r2 = 1
            java.lang.String r1 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r3 = m3600getYimpl(r3)
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r2)
            java.lang.StringBuilder r3 = r0.append(r3)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L39
        L37:
            java.lang.String r3 = "Offset.Unspecified"
        L39:
            return r3
    }

    /* renamed from: unaryMinus-F1C5BW0  reason: not valid java name */
    public static final long m3608unaryMinusF1C5BW0(long r2) {
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r2 = r2 ^ r0
            long r2 = m3591constructorimpl(r2)
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m3595equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m3601hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m3607toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m3609unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
