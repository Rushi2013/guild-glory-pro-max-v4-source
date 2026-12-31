package androidx.compose.ui.graphics;
/* compiled from: ColorMatrix.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJP\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u000f26\u0010&\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\t0'H\u0082\b¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b0\u00101J(\u0010.\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u000f¢\u0006\u0004\b9\u00107J\u0015\u0010:\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u000f¢\u0006\u0004\b;\u00107J\u0015\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\b>\u00107J-\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\u000f¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\bH\u00101J\u0010\u0010I\u001a\u00020JHÖ\u0001¢\u0006\u0004\bK\u0010LR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrix;", "", "values", "", "constructor-impl", "([F)[F", "getValues", "()[F", "convertRgbToYuv", "", "convertRgbToYuv-impl", "([F)V", "convertYuvToRgb", "convertYuvToRgb-impl", "dot", "", "m1", "row", "", "m2", "column", "dot-Me4OoYI", "([F[FI[FI)F", "equals", "", "other", "equals-impl", "([FLjava/lang/Object;)Z", "get", "get-impl", "([FII)F", "hashCode", "hashCode-impl", "([F)I", "reset", "reset-impl", "rotateInternal", "degrees", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "cosine", "sine", "rotateInternal-impl", "([FFLkotlin/jvm/functions/Function2;)V", "set", "src", "set-jHG-Opc", "([F[F)V", "v", "set-impl", "([FIIF)V", "setToRotateBlue", "setToRotateBlue-impl", "([FF)V", "setToRotateGreen", "setToRotateGreen-impl", "setToRotateRed", "setToRotateRed-impl", "setToSaturation", "sat", "setToSaturation-impl", "setToScale", "redScale", "greenScale", "blueScale", "alphaScale", "setToScale-impl", "([FFFFF)V", "timesAssign", "colorMatrix", "timesAssign-jHG-Opc", "toString", "", "toString-impl", "([F)Ljava/lang/String;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorMatrix {
    private final float[] values;

    private /* synthetic */ ColorMatrix(float[] r1) {
            r0 = this;
            r0.<init>()
            r0.values = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.ColorMatrix m3895boximpl(float[] r1) {
            androidx.compose.ui.graphics.ColorMatrix r0 = new androidx.compose.ui.graphics.ColorMatrix
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static float[] m3896constructorimpl(float[] r0) {
            return r0
    }

    /* renamed from: constructor-impl$default  reason: not valid java name */
    public static /* synthetic */ float[] m3897constructorimpl$default(float[] r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L52
            r1 = 20
            float[] r1 = new float[r1]
            r2 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1[r2] = r0
            r2 = 0
            r1[r3] = r2
            r3 = 2
            r1[r3] = r2
            r3 = 3
            r1[r3] = r2
            r3 = 4
            r1[r3] = r2
            r3 = 5
            r1[r3] = r2
            r3 = 6
            r1[r3] = r0
            r3 = 7
            r1[r3] = r2
            r3 = 8
            r1[r3] = r2
            r3 = 9
            r1[r3] = r2
            r3 = 10
            r1[r3] = r2
            r3 = 11
            r1[r3] = r2
            r3 = 12
            r1[r3] = r0
            r3 = 13
            r1[r3] = r2
            r3 = 14
            r1[r3] = r2
            r3 = 15
            r1[r3] = r2
            r3 = 16
            r1[r3] = r2
            r3 = 17
            r1[r3] = r2
            r3 = 18
            r1[r3] = r0
            r3 = 19
            r1[r3] = r2
        L52:
            float[] r1 = m3896constructorimpl(r1)
            return r1
    }

    /* renamed from: convertRgbToYuv-impl  reason: not valid java name */
    public static final void m3898convertRgbToYuvimpl(float[] r2) {
            m3905resetimpl(r2)
            r0 = 1050220167(0x3e991687, float:0.299)
            r1 = 0
            r2[r1] = r0
            r0 = 1058424226(0x3f1645a2, float:0.587)
            r1 = 1
            r2[r1] = r0
            r0 = 1038710997(0x3de978d5, float:0.114)
            r1 = 2
            r2[r1] = r0
            r0 = -1104360914(0xffffffffbe2cca2e, float:-0.16874)
            r1 = 5
            r2[r1] = r0
            r0 = -1096181015(0xffffffffbea99ae9, float:-0.33126)
            r1 = 6
            r2[r1] = r0
            r0 = 7
            r1 = 1056964608(0x3f000000, float:0.5)
            r2[r0] = r1
            r0 = 10
            r2[r0] = r1
            r0 = -1093247351(0xffffffffbed65e89, float:-0.41869)
            r1 = 11
            r2[r1] = r0
            r0 = -1113160229(0xffffffffbda685db, float:-0.08131)
            r1 = 12
            r2[r1] = r0
            return
    }

    /* renamed from: convertYuvToRgb-impl  reason: not valid java name */
    public static final void m3899convertYuvToRgbimpl(float[] r3) {
            m3905resetimpl(r3)
            r0 = 1068725436(0x3fb374bc, float:1.402)
            r1 = 2
            r3[r1] = r0
            r0 = 5
            r1 = 1065353216(0x3f800000, float:1.0)
            r3[r0] = r1
            r0 = -1095748834(0xffffffffbeb0331e, float:-0.34414)
            r2 = 6
            r3[r2] = r0
            r0 = -1086926367(0xffffffffbf36d1e1, float:-0.71414)
            r2 = 7
            r3[r2] = r0
            r0 = 10
            r3[r0] = r1
            r0 = 1071829221(0x3fe2d0e5, float:1.772)
            r1 = 11
            r3[r1] = r0
            r0 = 0
            r1 = 12
            r3[r1] = r0
            return
    }

    /* renamed from: dot-Me4OoYI  reason: not valid java name */
    private static final float m3900dotMe4OoYI(float[] r2, float[] r3, int r4, float[] r5, int r6) {
            r2 = 5
            int r4 = r4 * r2
            r0 = r3[r4]
            r1 = r5[r6]
            float r0 = r0 * r1
            int r1 = r4 + 1
            r1 = r3[r1]
            int r2 = r2 + r6
            r2 = r5[r2]
            float r1 = r1 * r2
            float r0 = r0 + r1
            int r2 = r4 + 2
            r2 = r3[r2]
            r1 = 10
            int r1 = r1 + r6
            r1 = r5[r1]
            float r2 = r2 * r1
            float r0 = r0 + r2
            int r4 = r4 + 3
            r2 = r3[r4]
            r3 = 15
            int r3 = r3 + r6
            r3 = r5[r3]
            float r2 = r2 * r3
            float r0 = r0 + r2
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3901equalsimpl(float[] r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.ColorMatrix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.ColorMatrix r3 = (androidx.compose.ui.graphics.ColorMatrix) r3
            float[] r3 = r3.m3916unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3902equalsimpl0(float[] r0, float[] r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: get-impl  reason: not valid java name */
    public static final float m3903getimpl(float[] r0, int r1, int r2) {
            int r1 = r1 * 5
            int r1 = r1 + r2
            r0 = r0[r1]
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3904hashCodeimpl(float[] r0) {
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    /* renamed from: reset-impl  reason: not valid java name */
    public static final void m3905resetimpl(float[] r6) {
            r4 = 6
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            kotlin.collections.ArraysKt.fill$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r6[r0] = r1
            r0 = 12
            r6[r0] = r1
            r0 = 6
            r6[r0] = r1
            r0 = 18
            r6[r0] = r1
            return
    }

    /* renamed from: rotateInternal-impl  reason: not valid java name */
    private static final void m3906rotateInternalimpl(float[] r2, float r3, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r4) {
            m3905resetimpl(r2)
            double r2 = (double) r3
            r0 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r2 = r2 * r0
            r0 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r2 = r2 / r0
            double r0 = java.lang.Math.cos(r2)
            float r0 = (float) r0
            double r2 = java.lang.Math.sin(r2)
            float r2 = (float) r2
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r4.invoke(r3, r2)
            return
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final void m3907setimpl(float[] r0, int r1, int r2, float r3) {
            int r1 = r1 * 5
            int r1 = r1 + r2
            r0[r1] = r3
            return
    }

    /* renamed from: set-jHG-Opc  reason: not valid java name */
    public static final void m3908setjHGOpc(float[] r7, float[] r8) {
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r1 = r7
            kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    /* renamed from: setToRotateBlue-impl  reason: not valid java name */
    public static final void m3909setToRotateBlueimpl(float[] r4, float r5) {
            m3905resetimpl(r4)
            double r0 = (double) r5
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r5 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 6
            r4[r1] = r5
            r1 = 0
            r4[r1] = r5
            r5 = 1
            r4[r5] = r0
            float r5 = -r0
            r0 = 5
            r4[r0] = r5
            return
    }

    /* renamed from: setToRotateGreen-impl  reason: not valid java name */
    public static final void m3910setToRotateGreenimpl(float[] r4, float r5) {
            m3905resetimpl(r4)
            double r0 = (double) r5
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r5 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 12
            r4[r1] = r5
            r1 = 0
            r4[r1] = r5
            float r5 = -r0
            r1 = 2
            r4[r1] = r5
            r5 = 10
            r4[r5] = r0
            return
    }

    /* renamed from: setToRotateRed-impl  reason: not valid java name */
    public static final void m3911setToRotateRedimpl(float[] r4, float r5) {
            m3905resetimpl(r4)
            double r0 = (double) r5
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r5 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 12
            r4[r1] = r5
            r1 = 6
            r4[r1] = r5
            r5 = 7
            r4[r5] = r0
            float r5 = -r0
            r0 = 11
            r4[r0] = r5
            return
    }

    /* renamed from: setToSaturation-impl  reason: not valid java name */
    public static final void m3912setToSaturationimpl(float[] r6, float r7) {
            m3905resetimpl(r6)
            r0 = 1
            float r1 = (float) r0
            float r1 = r1 - r7
            r2 = 1046092972(0x3e5a1cac, float:0.213)
            float r2 = r2 * r1
            r3 = 1060571709(0x3f370a3d, float:0.715)
            float r3 = r3 * r1
            r4 = 1033073852(0x3d9374bc, float:0.072)
            float r1 = r1 * r4
            float r4 = r2 + r7
            r5 = 0
            r6[r5] = r4
            r6[r0] = r3
            r0 = 2
            r6[r0] = r1
            r0 = 5
            r6[r0] = r2
            float r0 = r3 + r7
            r4 = 6
            r6[r4] = r0
            r0 = 7
            r6[r0] = r1
            r0 = 10
            r6[r0] = r2
            r0 = 11
            r6[r0] = r3
            float r1 = r1 + r7
            r7 = 12
            r6[r7] = r1
            return
    }

    /* renamed from: setToScale-impl  reason: not valid java name */
    public static final void m3913setToScaleimpl(float[] r1, float r2, float r3, float r4, float r5) {
            m3905resetimpl(r1)
            r0 = 0
            r1[r0] = r2
            r2 = 6
            r1[r2] = r3
            r2 = 12
            r1[r2] = r4
            r2 = 18
            r1[r2] = r5
            return
    }

    /* renamed from: timesAssign-jHG-Opc  reason: not valid java name */
    public static final void m3914timesAssignjHGOpc(float[] r43, float[] r44) {
            r0 = r43
            r1 = r44
            r2 = 0
            float r3 = m3900dotMe4OoYI(r0, r0, r2, r1, r2)
            r4 = 1
            float r5 = m3900dotMe4OoYI(r0, r0, r2, r1, r4)
            r6 = 2
            float r7 = m3900dotMe4OoYI(r0, r0, r2, r1, r6)
            r8 = 3
            float r9 = m3900dotMe4OoYI(r0, r0, r2, r1, r8)
            r10 = r0[r2]
            r11 = 4
            r12 = r1[r11]
            float r10 = r10 * r12
            r12 = r0[r4]
            r13 = 9
            r14 = r1[r13]
            float r12 = r12 * r14
            float r10 = r10 + r12
            r12 = r0[r6]
            r14 = 14
            r15 = r1[r14]
            float r12 = r12 * r15
            float r10 = r10 + r12
            r12 = r0[r8]
            r15 = 19
            r16 = r1[r15]
            float r12 = r12 * r16
            float r10 = r10 + r12
            r12 = r0[r11]
            float r10 = r10 + r12
            float r12 = m3900dotMe4OoYI(r0, r0, r4, r1, r2)
            float r16 = m3900dotMe4OoYI(r0, r0, r4, r1, r4)
            float r17 = m3900dotMe4OoYI(r0, r0, r4, r1, r6)
            float r18 = m3900dotMe4OoYI(r0, r0, r4, r1, r8)
            r19 = 5
            r20 = r0[r19]
            r21 = r1[r11]
            float r20 = r20 * r21
            r21 = 6
            r22 = r0[r21]
            r23 = r1[r13]
            float r22 = r22 * r23
            float r20 = r20 + r22
            r22 = 7
            r23 = r0[r22]
            r24 = r1[r14]
            float r23 = r23 * r24
            float r20 = r20 + r23
            r23 = 8
            r24 = r0[r23]
            r25 = r1[r15]
            float r24 = r24 * r25
            float r20 = r20 + r24
            r24 = r0[r13]
            float r20 = r20 + r24
            float r24 = m3900dotMe4OoYI(r0, r0, r6, r1, r2)
            float r25 = m3900dotMe4OoYI(r0, r0, r6, r1, r4)
            float r26 = m3900dotMe4OoYI(r0, r0, r6, r1, r6)
            float r27 = m3900dotMe4OoYI(r0, r0, r6, r1, r8)
            r28 = 10
            r29 = r0[r28]
            r30 = r1[r11]
            float r29 = r29 * r30
            r30 = 11
            r31 = r0[r30]
            r32 = r1[r13]
            float r31 = r31 * r32
            float r29 = r29 + r31
            r31 = 12
            r32 = r0[r31]
            r33 = r1[r14]
            float r32 = r32 * r33
            float r29 = r29 + r32
            r32 = 13
            r33 = r0[r32]
            r34 = r1[r15]
            float r33 = r33 * r34
            float r29 = r29 + r33
            r33 = r0[r14]
            float r29 = r29 + r33
            float r33 = m3900dotMe4OoYI(r0, r0, r8, r1, r2)
            float r34 = m3900dotMe4OoYI(r0, r0, r8, r1, r4)
            float r35 = m3900dotMe4OoYI(r0, r0, r8, r1, r6)
            float r36 = m3900dotMe4OoYI(r0, r0, r8, r1, r8)
            r37 = 15
            r38 = r0[r37]
            r39 = r1[r11]
            float r38 = r38 * r39
            r39 = 16
            r40 = r0[r39]
            r41 = r1[r13]
            float r40 = r40 * r41
            float r38 = r38 + r40
            r40 = 17
            r41 = r0[r40]
            r42 = r1[r14]
            float r41 = r41 * r42
            float r38 = r38 + r41
            r41 = 18
            r42 = r0[r41]
            r1 = r1[r15]
            float r42 = r42 * r1
            float r38 = r38 + r42
            r1 = r0[r15]
            float r38 = r38 + r1
            r0[r2] = r3
            r0[r4] = r5
            r0[r6] = r7
            r0[r8] = r9
            r0[r11] = r10
            r0[r19] = r12
            r0[r21] = r16
            r0[r22] = r17
            r0[r23] = r18
            r0[r13] = r20
            r0[r28] = r24
            r0[r30] = r25
            r0[r31] = r26
            r0[r32] = r27
            r0[r14] = r29
            r0[r37] = r33
            r0[r39] = r34
            r0[r40] = r35
            r0[r41] = r36
            r0[r15] = r38
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3915toStringimpl(float[] r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorMatrix(values="
            r0.<init>(r1)
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            float[] r0 = r1.values
            boolean r2 = m3901equalsimpl(r0, r2)
            return r2
    }

    public final float[] getValues() {
            r1 = this;
            float[] r0 = r1.values
            return r0
    }

    public int hashCode() {
            r1 = this;
            float[] r0 = r1.values
            int r0 = m3904hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            float[] r0 = r1.values
            java.lang.String r0 = m3915toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ float[] m3916unboximpl() {
            r1 = this;
            float[] r0 = r1.values
            return r0
    }
}
