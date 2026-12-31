package androidx.compose.ui.graphics.colorspace;
/* compiled from: Oklab.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0010¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J%\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0010¢\u0006\u0002\b\u0019J=\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "name", "", "id", "", "(Ljava/lang/String;I)V", "isWideGamut", "", "()Z", "fromXyz", "", "v", "getMaxValue", "", "component", "getMinValue", "toXy", "", "v0", "v1", "v2", "toXy$ui_graphics_release", "toXyz", "toZ", "toZ$ui_graphics_release", "xyzaToColor", "Landroidx/compose/ui/graphics/Color;", "x", "y", "z", "a", "colorSpace", "xyzaToColor-JlNiLsg$ui_graphics_release", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Oklab extends androidx.compose.ui.graphics.colorspace.ColorSpace {
    public static final androidx.compose.ui.graphics.colorspace.Oklab.Companion Companion = null;
    private static final float[] InverseM1 = null;
    private static final float[] InverseM2 = null;
    private static final float[] M1 = null;
    private static final float[] M2 = null;

    /* compiled from: Oklab.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab$Companion;", "", "()V", "InverseM1", "", "InverseM2", "M1", "M2", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.ui.graphics.colorspace.Oklab$Companion r0 = new androidx.compose.ui.graphics.colorspace.Oklab$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Oklab.Companion = r0
            r0 = 9
            float[] r1 = new float[r0]
            r1 = {x004c: FILL_ARRAY_DATA  , data: [1062315416, 1023875789, 1027960238, 1052329625, 1064167266, 1049058052, -1107037235, 1024724339, 1059210267} // fill-array
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion r2 = androidx.compose.ui.graphics.colorspace.Adaptation.Companion
            androidx.compose.ui.graphics.colorspace.Adaptation r2 = r2.getBradford()
            float[] r2 = r2.getTransform$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.Illuminant r3 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r3 = r3.getD50()
            float[] r3 = r3.toXyz$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r4 = r4.getD65()
            float[] r4 = r4.toXyz$ui_graphics_release()
            float[] r2 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.chromaticAdaptation(r2, r3, r4)
            float[] r1 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3(r1, r2)
            androidx.compose.ui.graphics.colorspace.Oklab.M1 = r1
            float[] r0 = new float[r0]
            r0 = {x0062: FILL_ARRAY_DATA  , data: [1045922130, 1073557262, 1020540084, 1061890697, -1071944178, 1061708731, -1148883250, 1055306808, -1085340320} // fill-array
            androidx.compose.ui.graphics.colorspace.Oklab.M2 = r0
            float[] r1 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.inverse3x3(r1)
            androidx.compose.ui.graphics.colorspace.Oklab.InverseM1 = r1
            float[] r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.inverse3x3(r0)
            androidx.compose.ui.graphics.colorspace.Oklab.InverseM2 = r0
            return
    }

    public Oklab(java.lang.String r8, int r9) {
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
    public float[] fromXyz(float[] r3) {
            r2 = this;
            float[] r0 = androidx.compose.ui.graphics.colorspace.Oklab.M1
            androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r3)
            r0 = 0
            r1 = r3[r0]
            float r1 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r1)
            r3[r0] = r1
            r0 = 1
            r1 = r3[r0]
            float r1 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r1)
            r3[r0] = r1
            r0 = 2
            r1 = r3[r0]
            float r1 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r1)
            r3[r0] = r1
            float[] r0 = androidx.compose.ui.graphics.colorspace.Oklab.M2
            androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r3)
            return r3
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMaxValue(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L7
        L5:
            r1 = 1056964608(0x3f000000, float:0.5)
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
            r1 = -1090519040(0xffffffffbf000000, float:-0.5)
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
    public long toXy$ui_graphics_release(float r11, float r12, float r13) {
            r10 = this;
            r0 = 0
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 >= 0) goto L6
            r11 = r0
        L6:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 <= 0) goto Ld
            r11 = r0
        Ld:
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r1 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r1 >= 0) goto L14
            r12 = r0
        L14:
            r1 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r2 <= 0) goto L1b
            r12 = r1
        L1b:
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 >= 0) goto L20
            r13 = r0
        L20:
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 <= 0) goto L25
            goto L26
        L25:
            r1 = r13
        L26:
            float[] r13 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM2
            r0 = 0
            r2 = r13[r0]
            float r2 = r2 * r11
            r3 = 3
            r4 = r13[r3]
            float r4 = r4 * r12
            float r2 = r2 + r4
            r4 = 6
            r5 = r13[r4]
            float r5 = r5 * r1
            float r2 = r2 + r5
            r5 = 1
            r6 = r13[r5]
            float r6 = r6 * r11
            r7 = 4
            r8 = r13[r7]
            float r8 = r8 * r12
            float r6 = r6 + r8
            r8 = 7
            r9 = r13[r8]
            float r9 = r9 * r1
            float r6 = r6 + r9
            r9 = 2
            r9 = r13[r9]
            float r9 = r9 * r11
            r11 = 5
            r11 = r13[r11]
            float r11 = r11 * r12
            float r9 = r9 + r11
            r11 = 8
            r11 = r13[r11]
            float r11 = r11 * r1
            float r9 = r9 + r11
            float r11 = r2 * r2
            float r11 = r11 * r2
            float r12 = r6 * r6
            float r12 = r12 * r6
            float r13 = r9 * r9
            float r13 = r13 * r9
            float[] r1 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM1
            r0 = r1[r0]
            float r0 = r0 * r11
            r2 = r1[r3]
            float r2 = r2 * r12
            float r0 = r0 + r2
            r2 = r1[r4]
            float r2 = r2 * r13
            float r0 = r0 + r2
            r2 = r1[r5]
            float r2 = r2 * r11
            r11 = r1[r7]
            float r11 = r11 * r12
            float r2 = r2 + r11
            r11 = r1[r8]
            float r11 = r11 * r13
            float r2 = r2 + r11
            int r11 = java.lang.Float.floatToRawIntBits(r0)
            long r11 = (long) r11
            int r13 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r13
            r13 = 32
            long r11 = r11 << r13
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r11 = r11 | r0
            return r11
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] r8) {
            r7 = this;
            r0 = 0
            r1 = r8[r0]
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L9
            r1 = r2
        L9:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L10
            r1 = r2
        L10:
            r8[r0] = r1
            r1 = 1
            r2 = r8[r1]
            r3 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 >= 0) goto L1c
            r2 = r3
        L1c:
            r4 = 1056964608(0x3f000000, float:0.5)
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 <= 0) goto L23
            r2 = r4
        L23:
            r8[r1] = r2
            r2 = 2
            r5 = r8[r2]
            int r6 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r6 >= 0) goto L2d
            goto L2e
        L2d:
            r3 = r5
        L2e:
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 <= 0) goto L33
            goto L34
        L33:
            r4 = r3
        L34:
            r8[r2] = r4
            float[] r3 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM2
            androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r3, r8)
            r3 = r8[r0]
            float r4 = r3 * r3
            float r4 = r4 * r3
            r8[r0] = r4
            r0 = r8[r1]
            float r3 = r0 * r0
            float r3 = r3 * r0
            r8[r1] = r3
            r0 = r8[r2]
            float r1 = r0 * r0
            float r1 = r1 * r0
            r8[r2] = r1
            float[] r0 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM1
            androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r8)
            return r8
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float toZ$ui_graphics_release(float r7, float r8, float r9) {
            r6 = this;
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 >= 0) goto L6
            r7 = r0
        L6:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 <= 0) goto Ld
            r7 = r0
        Ld:
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 >= 0) goto L14
            r8 = r0
        L14:
            r1 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r2 <= 0) goto L1b
            r8 = r1
        L1b:
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 >= 0) goto L20
            r9 = r0
        L20:
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 <= 0) goto L25
            goto L26
        L25:
            r1 = r9
        L26:
            float[] r9 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM2
            r0 = 0
            r0 = r9[r0]
            float r0 = r0 * r7
            r2 = 3
            r2 = r9[r2]
            float r2 = r2 * r8
            float r0 = r0 + r2
            r2 = 6
            r2 = r9[r2]
            float r2 = r2 * r1
            float r0 = r0 + r2
            r2 = 1
            r2 = r9[r2]
            float r2 = r2 * r7
            r3 = 4
            r3 = r9[r3]
            float r3 = r3 * r8
            float r2 = r2 + r3
            r3 = 7
            r3 = r9[r3]
            float r3 = r3 * r1
            float r2 = r2 + r3
            r3 = 2
            r4 = r9[r3]
            float r4 = r4 * r7
            r7 = 5
            r5 = r9[r7]
            float r5 = r5 * r8
            float r4 = r4 + r5
            r8 = 8
            r9 = r9[r8]
            float r9 = r9 * r1
            float r4 = r4 + r9
            float r9 = r0 * r0
            float r9 = r9 * r0
            float r0 = r2 * r2
            float r0 = r0 * r2
            float r1 = r4 * r4
            float r1 = r1 * r4
            float[] r2 = androidx.compose.ui.graphics.colorspace.Oklab.InverseM1
            r3 = r2[r3]
            float r3 = r3 * r9
            r7 = r2[r7]
            float r7 = r7 * r0
            float r3 = r3 + r7
            r7 = r2[r8]
            float r7 = r7 * r1
            float r3 = r3 + r7
            return r3
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo4257xyzaToColorJlNiLsg$ui_graphics_release(float r14, float r15, float r16, float r17, androidx.compose.ui.graphics.colorspace.ColorSpace r18) {
            r13 = this;
            float[] r0 = androidx.compose.ui.graphics.colorspace.Oklab.M1
            r1 = 0
            r2 = r0[r1]
            float r2 = r2 * r14
            r3 = 3
            r4 = r0[r3]
            float r4 = r4 * r15
            float r2 = r2 + r4
            r4 = 6
            r5 = r0[r4]
            float r5 = r5 * r16
            float r2 = r2 + r5
            r5 = 1
            r6 = r0[r5]
            float r6 = r6 * r14
            r7 = 4
            r8 = r0[r7]
            float r8 = r8 * r15
            float r6 = r6 + r8
            r8 = 7
            r9 = r0[r8]
            float r9 = r9 * r16
            float r6 = r6 + r9
            r9 = 2
            r10 = r0[r9]
            float r10 = r10 * r14
            r11 = 5
            r12 = r0[r11]
            float r12 = r12 * r15
            float r10 = r10 + r12
            r12 = 8
            r0 = r0[r12]
            float r0 = r0 * r16
            float r10 = r10 + r0
            float r0 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r2)
            float r2 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r6)
            float r6 = androidx.compose.ui.util.MathHelpersKt.fastCbrt(r10)
            float[] r10 = androidx.compose.ui.graphics.colorspace.Oklab.M2
            r1 = r10[r1]
            float r1 = r1 * r0
            r3 = r10[r3]
            float r3 = r3 * r2
            float r1 = r1 + r3
            r3 = r10[r4]
            float r3 = r3 * r6
            float r1 = r1 + r3
            r3 = r10[r5]
            float r3 = r3 * r0
            r4 = r10[r7]
            float r4 = r4 * r2
            float r3 = r3 + r4
            r4 = r10[r8]
            float r4 = r4 * r6
            float r3 = r3 + r4
            r4 = r10[r9]
            float r4 = r4 * r0
            r0 = r10[r11]
            float r0 = r0 * r2
            float r4 = r4 + r0
            r0 = r10[r12]
            float r0 = r0 * r6
            float r4 = r4 + r0
            r0 = r17
            r2 = r18
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r1, r3, r4, r0, r2)
            return r0
    }
}
