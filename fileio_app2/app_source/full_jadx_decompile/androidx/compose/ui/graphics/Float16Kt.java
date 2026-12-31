package androidx.compose.ui.graphics;
/* compiled from: Float16.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\r\u001a\u0011\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nH\u0080\b\u001a\u0011\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0017H\u0080\b\u001a\"\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\"\u0010 \u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001f\u001a\u0011\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0017H\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014\"\u0010\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Fp16Combined", "", "Fp16ExponentBias", "Fp16ExponentMask", "Fp16ExponentMax", "Fp16ExponentShift", "Fp16SignMask", "Fp16SignShift", "Fp16SignificandMask", "Fp32DenormalFloat", "", "Fp32DenormalMagic", "Fp32ExponentBias", "Fp32ExponentMask", "Fp32ExponentShift", "Fp32QNaNMask", "Fp32SignShift", "Fp32SignificandMask", "NegativeOne", "Landroidx/compose/ui/graphics/Float16;", "S", "One", "floatToHalf", "", "f", "halfToFloat", "h", "max", "x", "y", "max-AoSsdG0", "(SS)S", "min", "min-AoSsdG0", "toCompareValue", "value", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Float16Kt {
    private static final int Fp16Combined = 32767;
    private static final int Fp16ExponentBias = 15;
    private static final int Fp16ExponentMask = 31;
    private static final int Fp16ExponentMax = 31744;
    private static final int Fp16ExponentShift = 10;
    private static final int Fp16SignMask = 32768;
    private static final int Fp16SignShift = 15;
    private static final int Fp16SignificandMask = 1023;
    private static final float Fp32DenormalFloat = 0.0f;
    private static final int Fp32DenormalMagic = 1056964608;
    private static final int Fp32ExponentBias = 127;
    private static final int Fp32ExponentMask = 255;
    private static final int Fp32ExponentShift = 23;
    private static final int Fp32QNaNMask = 4194304;
    private static final int Fp32SignShift = 31;
    private static final int Fp32SignificandMask = 8388607;
    private static final short NegativeOne = 0;
    private static final short One = 0;

    static {
            r0 = 1065353216(0x3f800000, float:1.0)
            short r0 = androidx.compose.ui.graphics.Float16.m3948constructorimpl(r0)
            androidx.compose.ui.graphics.Float16Kt.One = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            short r0 = androidx.compose.ui.graphics.Float16.m3948constructorimpl(r0)
            androidx.compose.ui.graphics.Float16Kt.NegativeOne = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            androidx.compose.ui.graphics.Float16Kt.Fp32DenormalFloat = r0
            return
    }

    public static final /* synthetic */ float access$getFp32DenormalFloat$p() {
            float r0 = androidx.compose.ui.graphics.Float16Kt.Fp32DenormalFloat
            return r0
    }

    public static final /* synthetic */ short access$getNegativeOne$p() {
            short r0 = androidx.compose.ui.graphics.Float16Kt.NegativeOne
            return r0
    }

    public static final /* synthetic */ short access$getOne$p() {
            short r0 = androidx.compose.ui.graphics.Float16Kt.One
            return r0
    }

    public static final short floatToHalf(float r6) {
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
            if (r3 == 0) goto L4a
            r6 = 512(0x200, float:7.17E-43)
            goto L35
        L19:
            int r1 = r1 + (-112)
            if (r1 < r4) goto L20
            r4 = 49
            goto L4a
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
            goto L4a
        L37:
            r4 = r5
            goto L4a
        L39:
            int r5 = r3 >> 13
            r6 = r6 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L49
            int r6 = r1 << 10
            r6 = r6 | r5
            int r6 = r6 + 1
            int r0 = r0 << 15
            r6 = r6 | r0
        L47:
            short r6 = (short) r6
            return r6
        L49:
            r4 = r1
        L4a:
            int r6 = r0 << 15
            int r0 = r4 << 10
            r6 = r6 | r0
            r6 = r6 | r5
            goto L47
    }

    public static final float halfToFloat(short r4) {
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
            float r0 = access$getFp32DenormalFloat$p()
            float r4 = r4 - r0
            if (r1 != 0) goto L22
            goto L23
        L22:
            float r4 = -r4
        L23:
            return r4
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
            return r4
    }

    /* renamed from: max-AoSsdG0  reason: not valid java name */
    public static final short m3986maxAoSsdG0(short r1, short r2) {
            boolean r0 = androidx.compose.ui.graphics.Float16.m3959isNaNimpl(r1)
            if (r0 != 0) goto L16
            boolean r0 = androidx.compose.ui.graphics.Float16.m3959isNaNimpl(r2)
            if (r0 == 0) goto Ld
            goto L16
        Ld:
            int r0 = androidx.compose.ui.graphics.Float16.m3946compareTo41bOqos(r1, r2)
            if (r0 < 0) goto L14
            goto L15
        L14:
            r1 = r2
        L15:
            return r1
        L16:
            androidx.compose.ui.graphics.Float16$Companion r1 = androidx.compose.ui.graphics.Float16.Companion
            short r1 = r1.m3981getNaNslo4al4()
            return r1
    }

    /* renamed from: min-AoSsdG0  reason: not valid java name */
    public static final short m3987minAoSsdG0(short r1, short r2) {
            boolean r0 = androidx.compose.ui.graphics.Float16.m3959isNaNimpl(r1)
            if (r0 != 0) goto L16
            boolean r0 = androidx.compose.ui.graphics.Float16.m3959isNaNimpl(r2)
            if (r0 == 0) goto Ld
            goto L16
        Ld:
            int r0 = androidx.compose.ui.graphics.Float16.m3946compareTo41bOqos(r1, r2)
            if (r0 > 0) goto L14
            goto L15
        L14:
            r1 = r2
        L15:
            return r1
        L16:
            androidx.compose.ui.graphics.Float16$Companion r1 = androidx.compose.ui.graphics.Float16.Companion
            short r1 = r1.m3981getNaNslo4al4()
            return r1
    }

    private static final int toCompareValue(short r3) {
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r3 & r0
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r1 == 0) goto Ld
            r3 = r3 & r2
            int r0 = r0 - r3
            goto Lf
        Ld:
            r0 = r3 & r2
        Lf:
            return r0
    }
}
