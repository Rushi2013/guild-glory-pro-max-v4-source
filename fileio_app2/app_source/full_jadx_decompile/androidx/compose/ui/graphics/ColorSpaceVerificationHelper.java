package androidx.compose.ui.graphics;
/* compiled from: AndroidColorSpace.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0007J\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/ColorSpaceVerificationHelper;", "", "()V", "androidColorSpace", "Landroid/graphics/ColorSpace;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "composeColorSpace", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ColorSpaceVerificationHelper {
    public static final androidx.compose.ui.graphics.ColorSpaceVerificationHelper INSTANCE = null;

    public static /* synthetic */ double $r8$lambda$Irw4oKyb7XtLgnYIGuQJGbarVTU(android.graphics.ColorSpace r0, double r1) {
            double r0 = composeColorSpace$lambda$3(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$MCOmJu2vENBCibZhFN9r_u-vJk0  reason: not valid java name */
    public static /* synthetic */ double m3921$r8$lambda$MCOmJu2vENBCibZhFN9r_uvJk0(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = androidColorSpace$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$YYrMr3f_0vhPsnRJrur1NVokAtM(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = androidColorSpace$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$gD9Boogs5cOtsMRjJW8JLOajuN4(android.graphics.ColorSpace r0, double r1) {
            double r0 = composeColorSpace$lambda$2(r0, r1)
            return r0
    }

    static {
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper r0 = new androidx.compose.ui.graphics.ColorSpaceVerificationHelper
            r0.<init>()
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper.INSTANCE = r0
            return
    }

    private ColorSpaceVerificationHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.graphics.ColorSpace androidColorSpace(androidx.compose.ui.graphics.colorspace.ColorSpace r22) {
            r0 = r22
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSrgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L16
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L16:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getAces()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L2a
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACES
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L2a:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getAcescg()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L3e
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACESCG
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L3e:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getAdobeRgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L52
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ADOBE_RGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L52:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getBt2020()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L66
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT2020
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L66:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getBt709()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L7a
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT709
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L7a:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = r1.getCieLab()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L8e
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_LAB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L8e:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = r1.getCieXyz()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto La2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_XYZ
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        La2:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getDciP3()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lb6
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DCI_P3
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        Lb6:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getDisplayP3()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lca
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DISPLAY_P3
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        Lca:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getExtendedSrgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lde
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.EXTENDED_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        Lde:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getLinearExtendedSrgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lf2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        Lf2:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getLinearSrgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L106
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L106:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getNtsc1953()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L11a
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.NTSC_1953
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L11a:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getProPhotoRgb()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L12e
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.PRO_PHOTO_RGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L12e:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSmpteC()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L142
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SMPTE_C
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L1be
        L142:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.colorspace.Rgb
            if (r1 == 0) goto L1b8
            r1 = r0
            androidx.compose.ui.graphics.colorspace.Rgb r1 = (androidx.compose.ui.graphics.colorspace.Rgb) r1
            androidx.compose.ui.graphics.colorspace.WhitePoint r2 = r1.getWhitePoint()
            float[] r6 = r2.toXyz$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.TransferParameters r2 = r1.getTransferParameters()
            if (r2 == 0) goto L17a
            android.graphics.ColorSpace$Rgb$TransferParameters r3 = new android.graphics.ColorSpace$Rgb$TransferParameters
            double r8 = r2.getA()
            double r10 = r2.getB()
            double r12 = r2.getC()
            double r14 = r2.getD()
            double r16 = r2.getE()
            double r18 = r2.getF()
            double r20 = r2.getGamma()
            r7 = r3
            r7.<init>(r8, r10, r12, r14, r16, r18, r20)
            goto L17b
        L17a:
            r3 = 0
        L17b:
            if (r3 == 0) goto L18b
            android.graphics.ColorSpace$Rgb r2 = new android.graphics.ColorSpace$Rgb
            java.lang.String r0 = r22.getName()
            float[] r1 = r1.getPrimaries$ui_graphics_release()
            r2.<init>(r0, r1, r6, r3)
            goto L1b4
        L18b:
            android.graphics.ColorSpace$Rgb r2 = new android.graphics.ColorSpace$Rgb
            java.lang.String r4 = r22.getName()
            float[] r5 = r1.getPrimaries$ui_graphics_release()
            kotlin.jvm.functions.Function1 r3 = r1.getOetf()
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda0 r7 = new androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda0
            r7.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = r1.getEotf()
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda1 r8 = new androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda1
            r8.<init>(r1)
            r1 = 0
            float r9 = r0.getMinValue(r1)
            float r10 = r0.getMaxValue(r1)
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
        L1b4:
            r0 = r2
            android.graphics.ColorSpace r0 = (android.graphics.ColorSpace) r0
            goto L1be
        L1b8:
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
        L1be:
            return r0
    }

    private static final double androidColorSpace$lambda$0(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    private static final double androidColorSpace$lambda$1(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    @kotlin.jvm.JvmStatic
    public static final androidx.compose.ui.graphics.colorspace.ColorSpace composeColorSpace(android.graphics.ColorSpace r27) {
            r0 = r27
            int r1 = r27.getId()
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.SRGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto L18
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L18:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.ACES
            int r2 = r2.ordinal()
            if (r1 != r2) goto L2a
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getAces()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L2a:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.ACESCG
            int r2 = r2.ordinal()
            if (r1 != r2) goto L3c
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getAcescg()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L3c:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.ADOBE_RGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto L4e
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getAdobeRgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L4e:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.BT2020
            int r2 = r2.ordinal()
            if (r1 != r2) goto L60
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getBt2020()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L60:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.BT709
            int r2 = r2.ordinal()
            if (r1 != r2) goto L72
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getBt709()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L72:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.CIE_LAB
            int r2 = r2.ordinal()
            if (r1 != r2) goto L82
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r0.getCieLab()
            goto L1c1
        L82:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.CIE_XYZ
            int r2 = r2.ordinal()
            if (r1 != r2) goto L92
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r0.getCieXyz()
            goto L1c1
        L92:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.DCI_P3
            int r2 = r2.ordinal()
            if (r1 != r2) goto La4
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getDciP3()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        La4:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.DISPLAY_P3
            int r2 = r2.ordinal()
            if (r1 != r2) goto Lb6
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getDisplayP3()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        Lb6:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.EXTENDED_SRGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto Lc8
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getExtendedSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        Lc8:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto Lda
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getLinearExtendedSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        Lda:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.LINEAR_SRGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto Lec
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getLinearSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        Lec:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.NTSC_1953
            int r2 = r2.ordinal()
            if (r1 != r2) goto Lfe
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getNtsc1953()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        Lfe:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.PRO_PHOTO_RGB
            int r2 = r2.ordinal()
            if (r1 != r2) goto L110
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getProPhotoRgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L110:
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.SMPTE_C
            int r2 = r2.ordinal()
            if (r1 != r2) goto L122
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSmpteC()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            goto L1c1
        L122:
            boolean r1 = r0 instanceof android.graphics.ColorSpace.Rgb
            if (r1 == 0) goto L1b8
            r1 = r0
            android.graphics.ColorSpace$Rgb r1 = (android.graphics.ColorSpace.Rgb) r1
            android.graphics.ColorSpace$Rgb$TransferParameters r2 = r1.getTransferParameters()
            float[] r3 = r1.getWhitePoint()
            int r3 = r3.length
            r4 = 3
            r5 = 1
            r6 = 0
            if (r3 != r4) goto L150
            androidx.compose.ui.graphics.colorspace.WhitePoint r3 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            float[] r4 = r1.getWhitePoint()
            r4 = r4[r6]
            float[] r7 = r1.getWhitePoint()
            r5 = r7[r5]
            float[] r7 = r1.getWhitePoint()
            r8 = 2
            r7 = r7[r8]
            r3.<init>(r4, r5, r7)
            goto L161
        L150:
            androidx.compose.ui.graphics.colorspace.WhitePoint r3 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            float[] r4 = r1.getWhitePoint()
            r4 = r4[r6]
            float[] r7 = r1.getWhitePoint()
            r5 = r7[r5]
            r3.<init>(r4, r5)
        L161:
            r10 = r3
            if (r2 == 0) goto L187
            androidx.compose.ui.graphics.colorspace.TransferParameters r3 = new androidx.compose.ui.graphics.colorspace.TransferParameters
            double r12 = r2.g
            double r14 = r2.a
            double r4 = r2.b
            double r7 = r2.c
            r18 = r7
            double r6 = r2.d
            r26 = r10
            double r9 = r2.e
            r22 = r9
            double r8 = r2.f
            r11 = r3
            r16 = r4
            r20 = r6
            r24 = r8
            r11.<init>(r12, r14, r16, r18, r20, r22, r24)
            r16 = r3
            goto L18c
        L187:
            r26 = r10
            r2 = 0
            r16 = r2
        L18c:
            androidx.compose.ui.graphics.colorspace.Rgb r2 = new androidx.compose.ui.graphics.colorspace.Rgb
            java.lang.String r8 = r1.getName()
            float[] r9 = r1.getPrimaries()
            float[] r11 = r1.getTransform()
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda2 r12 = new androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda2
            r12.<init>(r0)
            androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda3 r13 = new androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda3
            r13.<init>(r0)
            r3 = 0
            float r14 = r0.getMinValue(r3)
            float r15 = r0.getMaxValue(r3)
            int r17 = r1.getId()
            r7 = r2
            r10 = r26
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L1be
        L1b8:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r2 = r0.getSrgb()
        L1be:
            r0 = r2
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
        L1c1:
            return r0
    }

    private static final double composeColorSpace$lambda$2(android.graphics.ColorSpace r0, double r1) {
            android.graphics.ColorSpace$Rgb r0 = (android.graphics.ColorSpace.Rgb) r0
            java.util.function.DoubleUnaryOperator r0 = r0.getOetf()
            double r0 = r0.applyAsDouble(r1)
            return r0
    }

    private static final double composeColorSpace$lambda$3(android.graphics.ColorSpace r0, double r1) {
            android.graphics.ColorSpace$Rgb r0 = (android.graphics.ColorSpace.Rgb) r0
            java.util.function.DoubleUnaryOperator r0 = r0.getEotf()
            double r0 = r0.applyAsDouble(r1)
            return r0
    }
}
