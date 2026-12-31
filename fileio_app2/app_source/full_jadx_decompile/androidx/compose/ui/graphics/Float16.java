package androidx.compose.ui.graphics;
/* compiled from: Float16.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b\u0081@\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001RB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007B\u000f\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0013\u0010\u0015\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\nJ\u0013\u0010\u0017\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\nJ\u001b\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010\nJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010\u000eJ\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u001e¢\u0006\u0004\b*\u0010(J\r\u0010+\u001a\u00020\u001e¢\u0006\u0004\b,\u0010(J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b.\u0010(J\u0013\u0010/\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010\nJ\r\u00101\u001a\u00020\f¢\u0006\u0004\b2\u0010\u000eJ\r\u00103\u001a\u000204¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0003¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020>¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\f¢\u0006\u0004\bB\u0010\u000eJ\r\u0010C\u001a\u00020D¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\f¢\u0006\u0004\bH\u0010\u000eJ\r\u0010I\u001a\u00020\t¢\u0006\u0004\bJ\u0010\nJ\u000f\u0010K\u001a\u00020>H\u0016¢\u0006\u0004\bL\u0010@J\u0013\u0010M\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010\nJ\u0018\u0010O\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\bP\u0010QR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00008Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\u0088\u0001\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006S"}, d2 = {"Landroidx/compose/ui/graphics/Float16;", "", "value", "", "constructor-impl", "(F)S", "", "(D)S", "halfValue", "", "(S)S", "exponent", "", "getExponent-impl", "(S)I", "getHalfValue", "()S", "sign", "getSign-slo4al4", "significand", "getSignificand-impl", "absoluteValue", "absoluteValue-slo4al4", "ceil", "ceil-slo4al4", "compareTo", "other", "compareTo-41bOqos", "(SS)I", "equals", "", "", "equals-impl", "(SLjava/lang/Object;)Z", "floor", "floor-slo4al4", "hashCode", "hashCode-impl", "isFinite", "isFinite-impl", "(S)Z", "isInfinite", "isInfinite-impl", "isNaN", "isNaN-impl", "isNormalized", "isNormalized-impl", "round", "round-slo4al4", "toBits", "toBits-impl", "toByte", "", "toByte-impl", "(S)B", "toDouble", "toDouble-impl", "(S)D", "toFloat", "toFloat-impl", "(S)F", "toHexString", "", "toHexString-impl", "(S)Ljava/lang/String;", "toInt", "toInt-impl", "toLong", "", "toLong-impl", "(S)J", "toRawBits", "toRawBits-impl", "toShort", "toShort-impl", "toString", "toString-impl", "trunc", "trunc-slo4al4", "withSign", "withSign-qCeQghg", "(SS)S", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Float16 implements java.lang.Comparable<androidx.compose.ui.graphics.Float16> {
    public static final androidx.compose.ui.graphics.Float16.Companion Companion = null;
    private static final short Epsilon = 0;
    private static final short LowestValue = 0;
    public static final int MaxExponent = 15;
    private static final short MaxValue = 0;
    public static final int MinExponent = -14;
    private static final short MinNormal = 0;
    private static final short MinValue = 0;
    private static final short NaN = 0;
    private static final short NegativeInfinity = 0;
    private static final short NegativeZero = 0;
    private static final short PositiveInfinity = 0;
    private static final short PositiveZero = 0;
    public static final int Size = 16;
    private final short halfValue;

    /* compiled from: Float16.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0010\u0010\u0006R\u0019\u0010\u0011\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0012\u0010\u0006R\u0019\u0010\u0013\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0014\u0010\u0006R\u0019\u0010\u0015\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0016\u0010\u0006R\u0019\u0010\u0017\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0018\u0010\u0006R\u0019\u0010\u0019\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001a\u0010\u0006R\u0019\u0010\u001b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001c\u0010\u0006R\u000e\u0010\u001d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/graphics/Float16$Companion;", "", "()V", "Epsilon", "Landroidx/compose/ui/graphics/Float16;", "getEpsilon-slo4al4", "()S", "S", "LowestValue", "getLowestValue-slo4al4", "MaxExponent", "", "MaxValue", "getMaxValue-slo4al4", "MinExponent", "MinNormal", "getMinNormal-slo4al4", "MinValue", "getMinValue-slo4al4", "NaN", "getNaN-slo4al4", "NegativeInfinity", "getNegativeInfinity-slo4al4", "NegativeZero", "getNegativeZero-slo4al4", "PositiveInfinity", "getPositiveInfinity-slo4al4", "PositiveZero", "getPositiveZero-slo4al4", "Size", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getEpsilon-slo4al4  reason: not valid java name */
        public final short m3976getEpsilonslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getEpsilon$cp()
                return r0
        }

        /* renamed from: getLowestValue-slo4al4  reason: not valid java name */
        public final short m3977getLowestValueslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getLowestValue$cp()
                return r0
        }

        /* renamed from: getMaxValue-slo4al4  reason: not valid java name */
        public final short m3978getMaxValueslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getMaxValue$cp()
                return r0
        }

        /* renamed from: getMinNormal-slo4al4  reason: not valid java name */
        public final short m3979getMinNormalslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getMinNormal$cp()
                return r0
        }

        /* renamed from: getMinValue-slo4al4  reason: not valid java name */
        public final short m3980getMinValueslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getMinValue$cp()
                return r0
        }

        /* renamed from: getNaN-slo4al4  reason: not valid java name */
        public final short m3981getNaNslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getNaN$cp()
                return r0
        }

        /* renamed from: getNegativeInfinity-slo4al4  reason: not valid java name */
        public final short m3982getNegativeInfinityslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getNegativeInfinity$cp()
                return r0
        }

        /* renamed from: getNegativeZero-slo4al4  reason: not valid java name */
        public final short m3983getNegativeZeroslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getNegativeZero$cp()
                return r0
        }

        /* renamed from: getPositiveInfinity-slo4al4  reason: not valid java name */
        public final short m3984getPositiveInfinityslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getPositiveInfinity$cp()
                return r0
        }

        /* renamed from: getPositiveZero-slo4al4  reason: not valid java name */
        public final short m3985getPositiveZeroslo4al4() {
                r1 = this;
                short r0 = androidx.compose.ui.graphics.Float16.access$getPositiveZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.Float16$Companion r0 = new androidx.compose.ui.graphics.Float16$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.Float16.Companion = r0
            r0 = 5120(0x1400, float:7.175E-42)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.Epsilon = r0
            r0 = -1025(0xfffffffffffffbff, float:NaN)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.LowestValue = r0
            r0 = 31743(0x7bff, float:4.4481E-41)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.MaxValue = r0
            r0 = 1024(0x400, float:1.435E-42)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.MinNormal = r0
            r0 = 1
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.MinValue = r0
            r0 = 32256(0x7e00, float:4.52E-41)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.NaN = r0
            r0 = -1024(0xfffffffffffffc00, float:NaN)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.NegativeInfinity = r0
            r0 = -32768(0xffffffffffff8000, float:NaN)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.NegativeZero = r0
            r0 = 31744(0x7c00, float:4.4483E-41)
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.PositiveInfinity = r0
            r0 = 0
            short r0 = m3949constructorimpl(r0)
            androidx.compose.ui.graphics.Float16.PositiveZero = r0
            return
    }

    private /* synthetic */ Float16(short r1) {
            r0 = this;
            r0.<init>()
            r0.halfValue = r1
            return
    }

    /* renamed from: absoluteValue-slo4al4  reason: not valid java name */
    public static final short m3943absoluteValueslo4al4(short r0) {
            r0 = r0 & 32767(0x7fff, float:4.5916E-41)
            short r0 = (short) r0
            short r0 = m3949constructorimpl(r0)
            return r0
    }

    public static final /* synthetic */ short access$getEpsilon$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.Epsilon
            return r0
    }

    public static final /* synthetic */ short access$getLowestValue$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.LowestValue
            return r0
    }

    public static final /* synthetic */ short access$getMaxValue$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.MaxValue
            return r0
    }

    public static final /* synthetic */ short access$getMinNormal$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.MinNormal
            return r0
    }

    public static final /* synthetic */ short access$getMinValue$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.MinValue
            return r0
    }

    public static final /* synthetic */ short access$getNaN$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.NaN
            return r0
    }

    public static final /* synthetic */ short access$getNegativeInfinity$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.NegativeInfinity
            return r0
    }

    public static final /* synthetic */ short access$getNegativeZero$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.NegativeZero
            return r0
    }

    public static final /* synthetic */ short access$getPositiveInfinity$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.PositiveInfinity
            return r0
    }

    public static final /* synthetic */ short access$getPositiveZero$cp() {
            short r0 = androidx.compose.ui.graphics.Float16.PositiveZero
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.Float16 m3944boximpl(short r1) {
            androidx.compose.ui.graphics.Float16 r0 = new androidx.compose.ui.graphics.Float16
            r0.<init>(r1)
            return r0
    }

    /* renamed from: ceil-slo4al4  reason: not valid java name */
    public static final short m3945ceilslo4al4(short r5) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r5
            r1 = r5 & 32767(0x7fff, float:4.5916E-41)
            r2 = 1
            r3 = 15360(0x3c00, float:2.1524E-41)
            if (r1 >= r3) goto L1b
            r4 = 32768(0x8000, float:4.5918E-41)
            r5 = r5 & r4
            int r0 = r0 >> 15
            int r0 = ~r0
            if (r1 == 0) goto L15
            goto L16
        L15:
            r2 = 0
        L16:
            r0 = r0 & r2
            int r0 = -r0
            r0 = r0 & r3
            r0 = r0 | r5
            goto L2d
        L1b:
            r5 = 25600(0x6400, float:3.5873E-41)
            if (r1 >= r5) goto L2d
            int r5 = r1 >> 10
            int r5 = 25 - r5
            int r5 = r2 << r5
            int r5 = r5 - r2
            int r1 = r0 >> 15
            int r1 = r1 - r2
            r1 = r1 & r5
            int r0 = r0 + r1
            int r5 = ~r5
            r0 = r0 & r5
        L2d:
            short r5 = (short) r0
            short r5 = m3949constructorimpl(r5)
            return r5
    }

    /* renamed from: compareTo-41bOqos  reason: not valid java name */
    public static int m3946compareTo41bOqos(short r3, short r4) {
            boolean r0 = m3959isNaNimpl(r3)
            if (r0 == 0) goto Ld
            boolean r3 = m3959isNaNimpl(r4)
            r3 = r3 ^ 1
            return r3
        Ld:
            boolean r0 = m3959isNaNimpl(r4)
            if (r0 == 0) goto L15
            r3 = -1
            return r3
        L15:
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r3 & r0
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r1 == 0) goto L23
            r3 = r3 & r2
            int r3 = r0 - r3
            goto L24
        L23:
            r3 = r3 & r2
        L24:
            r1 = r4 & r0
            if (r1 == 0) goto L2b
            r4 = r4 & r2
            int r0 = r0 - r4
            goto L2d
        L2b:
            r0 = r4 & r2
        L2d:
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r0)
            return r3
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static short m3947constructorimpl(double r0) {
            float r0 = (float) r0
            short r0 = m3948constructorimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static short m3948constructorimpl(float r6) {
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            int r0 = r6 >>> 31
            int r1 = r6 >>> 23
            r2 = 255(0xff, float:3.57E-43)
            r1 = r1 & r2
            r3 = 8388607(0x7fffff, float:1.1754942E-38)
            r3 = r3 & r6
            r4 = 31
            r5 = 0
            if (r1 != r2) goto L19
            if (r3 == 0) goto L49
            r6 = 512(0x200, float:7.17E-43)
            goto L35
        L19:
            int r1 = r1 + (-112)
            if (r1 < r4) goto L20
            r4 = 49
            goto L49
        L20:
            if (r1 > 0) goto L39
            r6 = -10
            if (r1 < r6) goto L37
            r6 = 8388608(0x800000, float:1.1754944E-38)
            r6 = r6 | r3
            int r1 = 1 - r1
            int r6 = r6 >> r1
            r1 = r6 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L32
            int r6 = r6 + 8192
        L32:
            int r6 = r6 >> 13
            r4 = r5
        L35:
            r5 = r6
            goto L49
        L37:
            r4 = r5
            goto L49
        L39:
            int r5 = r3 >> 13
            r6 = r6 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L48
            int r6 = r1 << 10
            r6 = r6 | r5
            int r6 = r6 + 1
            int r0 = r0 << 15
            r6 = r6 | r0
            goto L4f
        L48:
            r4 = r1
        L49:
            int r6 = r0 << 15
            int r0 = r4 << 10
            r6 = r6 | r0
            r6 = r6 | r5
        L4f:
            short r6 = (short) r6
            short r6 = m3949constructorimpl(r6)
            return r6
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static short m3949constructorimpl(short r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3950equalsimpl(short r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.Float16
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.Float16 r3 = (androidx.compose.ui.graphics.Float16) r3
            short r3 = r3.m3975unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3951equalsimpl0(short r0, short r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: floor-slo4al4  reason: not valid java name */
    public static final short m3952floorslo4al4(short r4) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r4 & r0
            r2 = r4 & 32767(0x7fff, float:4.5916E-41)
            r3 = 15360(0x3c00, float:2.1524E-41)
            if (r2 >= r3) goto L17
            r2 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r2
            if (r1 <= r2) goto L12
            goto L13
        L12:
            r0 = 0
        L13:
            r0 = r0 & r3
            r1 = r4 | r0
            goto L2a
        L17:
            r4 = 25600(0x6400, float:3.5873E-41)
            if (r2 >= r4) goto L2a
            int r4 = r2 >> 10
            int r4 = 25 - r4
            r0 = 1
            int r4 = r0 << r4
            int r4 = r4 - r0
            int r0 = r1 >> 15
            int r0 = -r0
            r0 = r0 & r4
            int r1 = r1 + r0
            int r4 = ~r4
            r1 = r1 & r4
        L2a:
            short r4 = (short) r1
            short r4 = m3949constructorimpl(r4)
            return r4
    }

    /* renamed from: getExponent-impl  reason: not valid java name */
    public static final int m3953getExponentimpl(short r0) {
            int r0 = r0 >>> 10
            r0 = r0 & 31
            int r0 = r0 + (-15)
            return r0
    }

    /* renamed from: getSign-slo4al4  reason: not valid java name */
    public static final short m3954getSignslo4al4(short r1) {
            boolean r0 = m3959isNaNimpl(r1)
            if (r0 == 0) goto L9
            short r1 = androidx.compose.ui.graphics.Float16.NaN
            goto L22
        L9:
            short r0 = androidx.compose.ui.graphics.Float16.NegativeZero
            int r0 = m3946compareTo41bOqos(r1, r0)
            if (r0 >= 0) goto L16
            short r1 = androidx.compose.ui.graphics.Float16Kt.access$getNegativeOne$p()
            goto L22
        L16:
            short r0 = androidx.compose.ui.graphics.Float16.PositiveZero
            int r0 = m3946compareTo41bOqos(r1, r0)
            if (r0 <= 0) goto L22
            short r1 = androidx.compose.ui.graphics.Float16Kt.access$getOne$p()
        L22:
            return r1
    }

    /* renamed from: getSignificand-impl  reason: not valid java name */
    public static final int m3955getSignificandimpl(short r0) {
            r0 = r0 & 1023(0x3ff, float:1.434E-42)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3956hashCodeimpl(short r0) {
            int r0 = java.lang.Short.hashCode(r0)
            return r0
    }

    /* renamed from: isFinite-impl  reason: not valid java name */
    public static final boolean m3957isFiniteimpl(short r1) {
            r1 = r1 & 32767(0x7fff, float:4.5916E-41)
            r0 = 31744(0x7c00, float:4.4483E-41)
            if (r1 == r0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    /* renamed from: isInfinite-impl  reason: not valid java name */
    public static final boolean m3958isInfiniteimpl(short r1) {
            r1 = r1 & 32767(0x7fff, float:4.5916E-41)
            r0 = 31744(0x7c00, float:4.4483E-41)
            if (r1 != r0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    /* renamed from: isNaN-impl  reason: not valid java name */
    public static final boolean m3959isNaNimpl(short r1) {
            r1 = r1 & 32767(0x7fff, float:4.5916E-41)
            r0 = 31744(0x7c00, float:4.4483E-41)
            if (r1 <= r0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    /* renamed from: isNormalized-impl  reason: not valid java name */
    public static final boolean m3960isNormalizedimpl(short r1) {
            r0 = 31744(0x7c00, float:4.4483E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            if (r1 == r0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            return r1
    }

    /* renamed from: round-slo4al4  reason: not valid java name */
    public static final short m3961roundslo4al4(short r4) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r4 & r0
            r2 = r4 & 32767(0x7fff, float:4.5916E-41)
            r3 = 15360(0x3c00, float:2.1524E-41)
            if (r2 >= r3) goto L19
            r1 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r1
            r1 = 14336(0x3800, float:2.0089E-41)
            if (r2 < r1) goto L14
            goto L15
        L14:
            r0 = 0
        L15:
            r0 = r0 & r3
            r1 = r4 | r0
            goto L2c
        L19:
            r4 = 25600(0x6400, float:3.5873E-41)
            if (r2 >= r4) goto L2c
            int r4 = r2 >> 10
            int r0 = 25 - r4
            r2 = 1
            int r0 = r2 << r0
            int r0 = r0 - r2
            int r4 = 24 - r4
            int r4 = r2 << r4
            int r1 = r1 + r4
            int r4 = ~r0
            r1 = r1 & r4
        L2c:
            short r4 = (short) r1
            short r4 = m3949constructorimpl(r4)
            return r4
    }

    /* renamed from: toBits-impl  reason: not valid java name */
    public static final int m3962toBitsimpl(short r1) {
            boolean r0 = m3959isNaNimpl(r1)
            if (r0 == 0) goto L9
            short r1 = androidx.compose.ui.graphics.Float16.NaN
            goto Ld
        L9:
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
        Ld:
            return r1
    }

    /* renamed from: toByte-impl  reason: not valid java name */
    public static final byte m3963toByteimpl(short r0) {
            float r0 = m3965toFloatimpl(r0)
            int r0 = (int) r0
            byte r0 = (byte) r0
            return r0
    }

    /* renamed from: toDouble-impl  reason: not valid java name */
    public static final double m3964toDoubleimpl(short r2) {
            float r2 = m3965toFloatimpl(r2)
            double r0 = (double) r2
            return r0
    }

    /* renamed from: toFloat-impl  reason: not valid java name */
    public static final float m3965toFloatimpl(short r4) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r4
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r4
            int r0 = r0 >>> 10
            r2 = 31
            r0 = r0 & r2
            r4 = r4 & 1023(0x3ff, float:1.434E-42)
            if (r0 != 0) goto L27
            if (r4 == 0) goto L24
            r0 = 1056964608(0x3f000000, float:0.5)
            int r4 = r4 + r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r0 = androidx.compose.ui.graphics.Float16Kt.access$getFp32DenormalFloat$p()
            float r4 = r4 - r0
            if (r1 != 0) goto L22
            goto L42
        L22:
            float r4 = -r4
            goto L42
        L24:
            r4 = 0
            r0 = r4
            goto L38
        L27:
            int r4 = r4 << 13
            if (r0 != r2) goto L33
            r0 = 255(0xff, float:3.57E-43)
            if (r4 == 0) goto L35
            r2 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 | r2
            goto L35
        L33:
            int r0 = r0 + 112
        L35:
            r3 = r0
            r0 = r4
            r4 = r3
        L38:
            int r1 = r1 << 16
            int r4 = r4 << 23
            r4 = r4 | r1
            r4 = r4 | r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
        L42:
            return r4
    }

    /* renamed from: toHexString-impl  reason: not valid java name */
    public static final java.lang.String m3966toHexStringimpl(short r7) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r7
            int r2 = r1 >>> 15
            int r1 = r1 >>> 10
            r3 = 31
            r1 = r1 & r3
            r7 = r7 & 1023(0x3ff, float:1.434E-42)
            r4 = 45
            if (r1 != r3) goto L29
            if (r7 != 0) goto L23
            if (r2 == 0) goto L1d
            r0.append(r4)
        L1d:
            java.lang.String r7 = "Infinity"
            r0.append(r7)
            goto L92
        L23:
            java.lang.String r7 = "NaN"
            r0.append(r7)
            goto L92
        L29:
            r3 = 1
            if (r2 != r3) goto L2f
            r0.append(r4)
        L2f:
            java.lang.String r2 = ""
            java.lang.String r3 = "0{2,}$"
            java.lang.String r4 = "toString(this, checkRadix(radix))"
            r5 = 16
            if (r1 != 0) goto L66
            if (r7 != 0) goto L42
            java.lang.String r7 = "0x0.0p0"
            r0.append(r7)
            goto L92
        L42:
            java.lang.String r1 = "0x0."
            r0.append(r1)
            int r1 = kotlin.text.CharsKt.checkRadix(r5)
            java.lang.String r7 = java.lang.Integer.toString(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            kotlin.text.Regex r1 = new kotlin.text.Regex
            r1.<init>(r3)
            java.lang.String r7 = r1.replaceFirst(r7, r2)
            r0.append(r7)
            java.lang.String r7 = "p-14"
            r0.append(r7)
            goto L92
        L66:
            java.lang.String r6 = "0x1."
            r0.append(r6)
            int r5 = kotlin.text.CharsKt.checkRadix(r5)
            java.lang.String r7 = java.lang.Integer.toString(r7, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            kotlin.text.Regex r4 = new kotlin.text.Regex
            r4.<init>(r3)
            java.lang.String r7 = r4.replaceFirst(r7, r2)
            r0.append(r7)
            r7 = 112(0x70, float:1.57E-43)
            r0.append(r7)
            int r1 = r1 + (-15)
            java.lang.String r7 = java.lang.String.valueOf(r1)
            r0.append(r7)
        L92:
            java.lang.String r7 = r0.toString()
            return r7
    }

    /* renamed from: toInt-impl  reason: not valid java name */
    public static final int m3967toIntimpl(short r0) {
            float r0 = m3965toFloatimpl(r0)
            int r0 = (int) r0
            return r0
    }

    /* renamed from: toLong-impl  reason: not valid java name */
    public static final long m3968toLongimpl(short r2) {
            float r2 = m3965toFloatimpl(r2)
            long r0 = (long) r2
            return r0
    }

    /* renamed from: toRawBits-impl  reason: not valid java name */
    public static final int m3969toRawBitsimpl(short r1) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            return r1
    }

    /* renamed from: toShort-impl  reason: not valid java name */
    public static final short m3970toShortimpl(short r0) {
            float r0 = m3965toFloatimpl(r0)
            int r0 = (int) r0
            short r0 = (short) r0
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3971toStringimpl(short r0) {
            float r0 = m3965toFloatimpl(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    /* renamed from: trunc-slo4al4  reason: not valid java name */
    public static final short m3972truncslo4al4(short r3) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r3
            r1 = r3 & 32767(0x7fff, float:4.5916E-41)
            r2 = 15360(0x3c00, float:2.1524E-41)
            if (r1 >= r2) goto Lf
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r3
            goto L1d
        Lf:
            r3 = 25600(0x6400, float:3.5873E-41)
            if (r1 >= r3) goto L1d
            int r3 = r1 >> 10
            int r3 = 25 - r3
            r1 = 1
            int r3 = r1 << r3
            int r3 = r3 - r1
            int r3 = ~r3
            r0 = r0 & r3
        L1d:
            short r3 = (short) r0
            short r3 = m3949constructorimpl(r3)
            return r3
    }

    /* renamed from: withSign-qCeQghg  reason: not valid java name */
    public static final short m3973withSignqCeQghg(short r1, short r2) {
            r0 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r0
            r1 = r1 & 32767(0x7fff, float:4.5916E-41)
            r1 = r1 | r2
            short r1 = (short) r1
            short r1 = m3949constructorimpl(r1)
            return r1
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.compose.ui.graphics.Float16 r1) {
            r0 = this;
            androidx.compose.ui.graphics.Float16 r1 = (androidx.compose.ui.graphics.Float16) r1
            short r1 = r1.m3975unboximpl()
            int r1 = r0.m3974compareTo41bOqos(r1)
            return r1
    }

    /* renamed from: compareTo-41bOqos  reason: not valid java name */
    public int m3974compareTo41bOqos(short r2) {
            r1 = this;
            short r0 = r1.halfValue
            int r2 = m3946compareTo41bOqos(r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            short r0 = r1.halfValue
            boolean r2 = m3950equalsimpl(r0, r2)
            return r2
    }

    public final short getHalfValue() {
            r1 = this;
            short r0 = r1.halfValue
            return r0
    }

    public int hashCode() {
            r1 = this;
            short r0 = r1.halfValue
            int r0 = m3956hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            short r0 = r1.halfValue
            java.lang.String r0 = m3971toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ short m3975unboximpl() {
            r1 = this;
            short r0 = r1.halfValue
            return r0
    }
}
