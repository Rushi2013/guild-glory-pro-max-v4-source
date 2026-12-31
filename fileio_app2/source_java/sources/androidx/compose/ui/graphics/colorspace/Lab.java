package androidx.compose.ui.graphics.colorspace;
/* compiled from: Lab.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0010¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J%\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0010¢\u0006\u0002\b\u0019J=\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "name", "", "id", "", "(Ljava/lang/String;I)V", "isWideGamut", "", "()Z", "fromXyz", "", "v", "getMaxValue", "", "component", "getMinValue", "toXy", "", "v0", "v1", "v2", "toXy$ui_graphics_release", "toXyz", "toZ", "toZ$ui_graphics_release", "xyzaToColor", "Landroidx/compose/ui/graphics/Color;", "x", "y", "z", "a", "colorSpace", "xyzaToColor-JlNiLsg$ui_graphics_release", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Lab extends androidx.compose.ui.graphics.colorspace.ColorSpace {
    private static final float A = 0.008856452f;
    private static final float B = 7.787037f;
    private static final float C = 0.13793103f;
    public static final androidx.compose.ui.graphics.colorspace.Lab.Companion Companion = null;
    private static final float D = 0.20689656f;

    /* compiled from: Lab.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab$Companion;", "", "()V", "A", "", "B", "C", "D", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    static {
            androidx.compose.ui.graphics.colorspace.Lab$Companion r0 = new androidx.compose.ui.graphics.colorspace.Lab$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Lab.Companion = r0
            return
    }

    public Lab(java.lang.String r8, int r9) {
            r7 = this;
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r3 = r0.m4253getLabxdoWZVw()
            r6 = 0
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] fromXyz(float[] r13) {
            r12 = this;
            r0 = 0
            r1 = r13[r0]
            androidx.compose.ui.graphics.colorspace.Illuminant r2 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r2 = r2.getD50Xyz$ui_graphics_release()
            r2 = r2[r0]
            float r1 = r1 / r2
            r2 = 1
            r3 = r13[r2]
            androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r4 = r4.getD50Xyz$ui_graphics_release()
            r4 = r4[r2]
            float r3 = r3 / r4
            r4 = 2
            r5 = r13[r4]
            androidx.compose.ui.graphics.colorspace.Illuminant r6 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r6 = r6.getD50Xyz$ui_graphics_release()
            r6 = r6[r4]
            float r5 = r5 / r6
            r6 = 1007753895(0x3c111aa7, float:0.008856452)
            int r7 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            r8 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r9 = 1090072424(0x40f92f68, float:7.787037)
            if (r7 <= 0) goto L38
            double r10 = (double) r1
            double r10 = java.lang.Math.cbrt(r10)
            float r1 = (float) r10
            goto L3a
        L38:
            float r1 = r1 * r9
            float r1 = r1 + r8
        L3a:
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 <= 0) goto L45
            double r10 = (double) r3
            double r10 = java.lang.Math.cbrt(r10)
            float r3 = (float) r10
            goto L47
        L45:
            float r3 = r3 * r9
            float r3 = r3 + r8
        L47:
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 <= 0) goto L52
            double r5 = (double) r5
            double r5 = java.lang.Math.cbrt(r5)
            float r5 = (float) r5
            goto L54
        L52:
            float r5 = r5 * r9
            float r5 = r5 + r8
        L54:
            r6 = 1122500608(0x42e80000, float:116.0)
            float r6 = r6 * r3
            r7 = 1098907648(0x41800000, float:16.0)
            float r6 = r6 - r7
            r7 = 1140457472(0x43fa0000, float:500.0)
            float r1 = r1 - r3
            float r1 = r1 * r7
            r7 = 1128792064(0x43480000, float:200.0)
            float r3 = r3 - r5
            float r3 = r3 * r7
            r5 = 0
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 >= 0) goto L68
            r6 = r5
        L68:
            r5 = 1120403456(0x42c80000, float:100.0)
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 <= 0) goto L6f
            r6 = r5
        L6f:
            r13[r0] = r6
            r0 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r5 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r5 >= 0) goto L78
            r1 = r0
        L78:
            r5 = 1124073472(0x43000000, float:128.0)
            int r6 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r6 <= 0) goto L7f
            r1 = r5
        L7f:
            r13[r2] = r1
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L86
            r3 = r0
        L86:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8b
            goto L8c
        L8b:
            r5 = r3
        L8c:
            r13[r4] = r5
            return r13
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMaxValue(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            r1 = 1120403456(0x42c80000, float:100.0)
            goto L7
        L5:
            r1 = 1124073472(0x43000000, float:128.0)
        L7:
            return r1
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMinValue(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r1 = 0
            goto L6
        L4:
            r1 = -1023410176(0xffffffffc3000000, float:-128.0)
        L6:
            return r1
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean isWideGamut() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public long toXy$ui_graphics_release(float r5, float r6, float r7) {
            r4 = this;
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L6
            r5 = r7
        L6:
            r7 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto Ld
            r5 = r7
        Ld:
            r7 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L14
            r6 = r7
        L14:
            r7 = 1124073472(0x43000000, float:128.0)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 <= 0) goto L1b
            r6 = r7
        L1b:
            r7 = 1098907648(0x41800000, float:16.0)
            float r5 = r5 + r7
            r7 = 1122500608(0x42e80000, float:116.0)
            float r5 = r5 / r7
            r7 = 990057071(0x3b03126f, float:0.002)
            float r6 = r6 * r7
            float r6 = r6 + r5
            r7 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            r1 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r2 = 1040416807(0x3e038027, float:0.12841855)
            if (r0 <= 0) goto L37
            float r0 = r6 * r6
            float r0 = r0 * r6
            goto L3a
        L37:
            float r6 = r6 - r1
            float r0 = r6 * r2
        L3a:
            int r6 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r6 <= 0) goto L42
            float r6 = r5 * r5
            float r6 = r6 * r5
            goto L45
        L42:
            float r5 = r5 - r1
            float r6 = r5 * r2
        L45:
            androidx.compose.ui.graphics.colorspace.Illuminant r5 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r5 = r5.getD50Xyz$ui_graphics_release()
            r7 = 0
            r5 = r5[r7]
            float r0 = r0 * r5
            androidx.compose.ui.graphics.colorspace.Illuminant r5 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r5 = r5.getD50Xyz$ui_graphics_release()
            r7 = 1
            r5 = r5[r7]
            float r6 = r6 * r5
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            r7 = 32
            long r0 = r0 << r7
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            long r5 = r5 | r0
            return r5
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] r11) {
            r10 = this;
            r0 = 0
            r1 = r11[r0]
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L9
            r1 = r2
        L9:
            r2 = 1120403456(0x42c80000, float:100.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L10
            r1 = r2
        L10:
            r11[r0] = r1
            r2 = 1
            r3 = r11[r2]
            r4 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 >= 0) goto L1c
            r3 = r4
        L1c:
            r5 = 1124073472(0x43000000, float:128.0)
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 <= 0) goto L23
            r3 = r5
        L23:
            r11[r2] = r3
            r6 = 2
            r7 = r11[r6]
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 >= 0) goto L2d
            goto L2e
        L2d:
            r4 = r7
        L2e:
            int r7 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r7 <= 0) goto L33
            goto L34
        L33:
            r5 = r4
        L34:
            r11[r6] = r5
            r4 = 1098907648(0x41800000, float:16.0)
            float r1 = r1 + r4
            r4 = 1122500608(0x42e80000, float:116.0)
            float r1 = r1 / r4
            r4 = 990057071(0x3b03126f, float:0.002)
            float r3 = r3 * r4
            float r3 = r3 + r1
            r4 = 1000593162(0x3ba3d70a, float:0.005)
            float r5 = r5 * r4
            float r4 = r1 - r5
            r5 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r8 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r9 = 1040416807(0x3e038027, float:0.12841855)
            if (r7 <= 0) goto L58
            float r7 = r3 * r3
            float r7 = r7 * r3
            goto L5b
        L58:
            float r3 = r3 - r8
            float r7 = r3 * r9
        L5b:
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 <= 0) goto L63
            float r3 = r1 * r1
            float r3 = r3 * r1
            goto L66
        L63:
            float r1 = r1 - r8
            float r3 = r1 * r9
        L66:
            int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r1 <= 0) goto L6e
            float r1 = r4 * r4
            float r1 = r1 * r4
            goto L71
        L6e:
            float r4 = r4 - r8
            float r1 = r4 * r9
        L71:
            androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r4 = r4.getD50Xyz$ui_graphics_release()
            r4 = r4[r0]
            float r7 = r7 * r4
            r11[r0] = r7
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics_release()
            r0 = r0[r2]
            float r3 = r3 * r0
            r11[r2] = r3
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics_release()
            r0 = r0[r6]
            float r1 = r1 * r0
            r11[r6] = r1
            return r11
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float toZ$ui_graphics_release(float r2, float r3, float r4) {
            r1 = this;
            r3 = 0
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 >= 0) goto L6
            r2 = r3
        L6:
            r3 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto Ld
            r2 = r3
        Ld:
            r3 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L14
            r4 = r3
        L14:
            r3 = 1124073472(0x43000000, float:128.0)
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1b
            r4 = r3
        L1b:
            r3 = 1098907648(0x41800000, float:16.0)
            float r2 = r2 + r3
            r3 = 1122500608(0x42e80000, float:116.0)
            float r2 = r2 / r3
            r3 = 1000593162(0x3ba3d70a, float:0.005)
            float r4 = r4 * r3
            float r2 = r2 - r4
            r3 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L31
            float r3 = r2 * r2
            float r3 = r3 * r2
            goto L39
        L31:
            r3 = 1041055179(0x3e0d3dcb, float:0.13793103)
            float r2 = r2 - r3
            r3 = 1040416807(0x3e038027, float:0.12841855)
            float r3 = r3 * r2
        L39:
            androidx.compose.ui.graphics.colorspace.Illuminant r2 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r2 = r2.getD50Xyz$ui_graphics_release()
            r4 = 2
            r2 = r2[r4]
            float r3 = r3 * r2
            return r3
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo4257xyzaToColorJlNiLsg$ui_graphics_release(float r7, float r8, float r9, float r10, androidx.compose.ui.graphics.colorspace.ColorSpace r11) {
            r6 = this;
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics_release()
            r1 = 0
            r0 = r0[r1]
            float r7 = r7 / r0
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics_release()
            r1 = 1
            r0 = r0[r1]
            float r8 = r8 / r0
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics_release()
            r1 = 2
            r0 = r0[r1]
            float r9 = r9 / r0
            r0 = 1007753895(0x3c111aa7, float:0.008856452)
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r2 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r3 = 1090072424(0x40f92f68, float:7.787037)
            if (r1 <= 0) goto L32
            double r4 = (double) r7
            double r4 = java.lang.Math.cbrt(r4)
            float r7 = (float) r4
            goto L34
        L32:
            float r7 = r7 * r3
            float r7 = r7 + r2
        L34:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3f
            double r4 = (double) r8
            double r4 = java.lang.Math.cbrt(r4)
            float r8 = (float) r4
            goto L41
        L3f:
            float r8 = r8 * r3
            float r8 = r8 + r2
        L41:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4c
            double r0 = (double) r9
            double r0 = java.lang.Math.cbrt(r0)
            float r9 = (float) r0
            goto L4e
        L4c:
            float r9 = r9 * r3
            float r9 = r9 + r2
        L4e:
            r0 = 1122500608(0x42e80000, float:116.0)
            float r0 = r0 * r8
            r1 = 1098907648(0x41800000, float:16.0)
            float r0 = r0 - r1
            r1 = 1140457472(0x43fa0000, float:500.0)
            float r7 = r7 - r8
            float r7 = r7 * r1
            r1 = 1128792064(0x43480000, float:200.0)
            float r8 = r8 - r9
            float r8 = r8 * r1
            r9 = 0
            int r1 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r1 >= 0) goto L62
            r0 = r9
        L62:
            r9 = 1120403456(0x42c80000, float:100.0)
            int r1 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r1 <= 0) goto L69
            r0 = r9
        L69:
            r9 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 >= 0) goto L70
            r7 = r9
        L70:
            r1 = 1124073472(0x43000000, float:128.0)
            int r2 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r2 <= 0) goto L77
            r7 = r1
        L77:
            int r2 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r2 >= 0) goto L7c
            r8 = r9
        L7c:
            int r9 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r9 <= 0) goto L81
            goto L82
        L81:
            r1 = r8
        L82:
            long r7 = androidx.compose.ui.graphics.ColorKt.Color(r0, r7, r1, r10, r11)
            return r7
    }
}
