package androidx.compose.ui.graphics.colorspace;
/* compiled from: ColorSpace.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a8\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0000\u001a\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0010H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\nH\u0000\u001a*\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0000\u001a\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0000\u001a\u0018\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0000\u001a\u0018\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0000\u001a)\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0080\b\u001a)\u0010'\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0080\b\u001a)\u0010(\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0080\b\u001a8\u0010)\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001aH\u0010)\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a8\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001aH\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u001e\u0010-\u001a\u00020\u0015*\u00020\u00152\u0006\u0010.\u001a\u00020\u00112\b\b\u0002\u0010/\u001a\u000200H\u0007\u001a(\u00101\u001a\u00020\u0013*\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b2\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, d2 = {"absRcpResponse", "", "x", "a", "b", "c", "d", "g", "absResponse", "chromaticAdaptation", "", "matrix", "srcWhitePoint", "dstWhitePoint", "compare", "", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "createConnector", "Landroidx/compose/ui/graphics/colorspace/Connector;", "source", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "destination", "intent", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "createConnector-YBCOT_4", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I)Landroidx/compose/ui/graphics/colorspace/Connector;", "inverse3x3", "m", "mul3x3", "lhs", "rhs", "mul3x3Diag", "mul3x3Float3", "mul3x3Float3_0", "", "r0", "r1", "r2", "mul3x3Float3_1", "mul3x3Float3_2", "rcpResponse", "e", "f", "response", "adapt", "whitePoint", "adaptation", "Landroidx/compose/ui/graphics/colorspace/Adaptation;", "connect", "connect-YBCOT_4", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorSpaceKt {
    public static final double absRcpResponse(double r16, double r18, double r20, double r22, double r24, double r26) {
            r0 = r16
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lb
            double r2 = -r0
            r4 = r2
            goto Lc
        Lb:
            r4 = r0
        Lc:
            r6 = r18
            r8 = r20
            r10 = r22
            r12 = r24
            r14 = r26
            double r2 = rcpResponse(r4, r6, r8, r10, r12, r14)
            double r0 = java.lang.Math.copySign(r2, r0)
            return r0
    }

    public static final double absResponse(double r16, double r18, double r20, double r22, double r24, double r26) {
            r0 = r16
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lb
            double r2 = -r0
            r4 = r2
            goto Lc
        Lb:
            r4 = r0
        Lc:
            r6 = r18
            r8 = r20
            r10 = r22
            r12 = r24
            r14 = r26
            double r2 = response(r4, r6, r8, r10, r12, r14)
            double r0 = java.lang.Math.copySign(r2, r0)
            return r0
    }

    public static final androidx.compose.ui.graphics.colorspace.ColorSpace adapt(androidx.compose.ui.graphics.colorspace.ColorSpace r2, androidx.compose.ui.graphics.colorspace.WhitePoint r3) {
            r0 = 0
            r1 = 2
            androidx.compose.ui.graphics.colorspace.ColorSpace r2 = adapt$default(r2, r3, r0, r1, r0)
            return r2
    }

    public static final androidx.compose.ui.graphics.colorspace.ColorSpace adapt(androidx.compose.ui.graphics.colorspace.ColorSpace r4, androidx.compose.ui.graphics.colorspace.WhitePoint r5, androidx.compose.ui.graphics.colorspace.Adaptation r6) {
            long r0 = r4.m4256getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r2 = r2.m4254getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r0, r2)
            if (r0 == 0) goto L47
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            r0 = r4
            androidx.compose.ui.graphics.colorspace.Rgb r0 = (androidx.compose.ui.graphics.colorspace.Rgb) r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r1 = r0.getWhitePoint()
            boolean r1 = compare(r1, r5)
            if (r1 == 0) goto L23
            return r4
        L23:
            float[] r4 = r5.toXyz$ui_graphics_release()
            float[] r6 = r6.getTransform$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.WhitePoint r1 = r0.getWhitePoint()
            float[] r1 = r1.toXyz$ui_graphics_release()
            float[] r4 = chromaticAdaptation(r6, r1, r4)
            float[] r6 = r0.getTransform$ui_graphics_release()
            float[] r4 = mul3x3(r4, r6)
            androidx.compose.ui.graphics.colorspace.Rgb r6 = new androidx.compose.ui.graphics.colorspace.Rgb
            r6.<init>(r0, r4, r5)
            androidx.compose.ui.graphics.colorspace.ColorSpace r6 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r6
            return r6
        L47:
            return r4
    }

    public static /* synthetic */ androidx.compose.ui.graphics.colorspace.ColorSpace adapt$default(androidx.compose.ui.graphics.colorspace.ColorSpace r0, androidx.compose.ui.graphics.colorspace.WhitePoint r1, androidx.compose.ui.graphics.colorspace.Adaptation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto La
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion r2 = androidx.compose.ui.graphics.colorspace.Adaptation.Companion
            androidx.compose.ui.graphics.colorspace.Adaptation r2 = r2.getBradford()
        La:
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = adapt(r0, r1, r2)
            return r0
    }

    public static final float[] chromaticAdaptation(float[] r5, float[] r6, float[] r7) {
            float[] r6 = mul3x3Float3(r5, r6)
            float[] r7 = mul3x3Float3(r5, r7)
            r0 = 0
            r1 = r7[r0]
            r2 = r6[r0]
            float r1 = r1 / r2
            r2 = 1
            r3 = r7[r2]
            r4 = r6[r2]
            float r3 = r3 / r4
            r4 = 2
            r7 = r7[r4]
            r6 = r6[r4]
            float r7 = r7 / r6
            r6 = 3
            float[] r6 = new float[r6]
            r6[r0] = r1
            r6[r2] = r3
            r6[r4] = r7
            float[] r7 = inverse3x3(r5)
            float[] r5 = mul3x3Diag(r6, r5)
            float[] r5 = mul3x3(r7, r5)
            return r5
    }

    public static final boolean compare(androidx.compose.ui.graphics.colorspace.TransferParameters r6, androidx.compose.ui.graphics.colorspace.TransferParameters r7) {
            if (r7 == 0) goto L85
            double r0 = r6.getA()
            double r2 = r7.getA()
            double r0 = r0 - r2
            double r0 = java.lang.Math.abs(r0)
            r2 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getB()
            double r4 = r7.getB()
            double r0 = r0 - r4
            double r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getC()
            double r4 = r7.getC()
            double r0 = r0 - r4
            double r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getD()
            double r4 = r7.getD()
            double r0 = r0 - r4
            double r0 = java.lang.Math.abs(r0)
            r4 = 4566758108544739836(0x3f60624dd2f1a9fc, double:0.002)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getE()
            double r4 = r7.getE()
            double r0 = r0 - r4
            double r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getF()
            double r4 = r7.getF()
            double r0 = r0 - r4
            double r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L85
            double r0 = r6.getGamma()
            double r6 = r7.getGamma()
            double r0 = r0 - r6
            double r6 = java.lang.Math.abs(r0)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 >= 0) goto L85
            r6 = 1
            goto L86
        L85:
            r6 = 0
        L86:
            return r6
    }

    public static final boolean compare(androidx.compose.ui.graphics.colorspace.WhitePoint r3, androidx.compose.ui.graphics.colorspace.WhitePoint r4) {
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            float r1 = r3.getX()
            float r2 = r4.getX()
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 981668463(0x3a83126f, float:0.001)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L2a
            float r3 = r3.getY()
            float r4 = r4.getY()
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L2a
            goto L2b
        L2a:
            r0 = 0
        L2b:
            return r0
    }

    public static final boolean compare(float[] r6, float[] r7) {
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.length
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r1) goto L27
            r4 = r6[r3]
            r5 = r7[r3]
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L24
            r4 = r6[r3]
            r5 = r7[r3]
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            r5 = 981668463(0x3a83126f, float:0.001)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L24
            return r2
        L24:
            int r3 = r3 + 1
            goto L7
        L27:
            return r0
    }

    /* renamed from: connect-YBCOT_4  reason: not valid java name */
    public static final androidx.compose.ui.graphics.colorspace.Connector m4258connectYBCOT_4(androidx.compose.ui.graphics.colorspace.ColorSpace r3, androidx.compose.ui.graphics.colorspace.ColorSpace r4, int r5) {
            int r0 = r3.getId$ui_graphics_release()
            int r1 = r4.getId$ui_graphics_release()
            r2 = r0 | r1
            if (r2 >= 0) goto L11
            androidx.compose.ui.graphics.colorspace.Connector r3 = m4260createConnectorYBCOT_4(r3, r4, r5)
            goto L2b
        L11:
            androidx.collection.MutableIntObjectMap r2 = androidx.compose.ui.graphics.colorspace.ConnectorKt.getConnectors()
            int r1 = r1 << 6
            r0 = r0 | r1
            int r1 = r5 << 12
            r0 = r0 | r1
            java.lang.Object r1 = r2.get(r0)
            if (r1 != 0) goto L28
            androidx.compose.ui.graphics.colorspace.Connector r1 = m4260createConnectorYBCOT_4(r3, r4, r5)
            r2.set(r0, r1)
        L28:
            r3 = r1
            androidx.compose.ui.graphics.colorspace.Connector r3 = (androidx.compose.ui.graphics.colorspace.Connector) r3
        L2b:
            return r3
    }

    /* renamed from: connect-YBCOT_4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.colorspace.Connector m4259connectYBCOT_4$default(androidx.compose.ui.graphics.colorspace.ColorSpace r0, androidx.compose.ui.graphics.colorspace.ColorSpace r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto Lc
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r1
        Lc:
            r3 = r3 & 2
            if (r3 == 0) goto L16
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r2 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r2 = r2.m4275getPerceptualuksYyKA()
        L16:
            androidx.compose.ui.graphics.colorspace.Connector r0 = m4258connectYBCOT_4(r0, r1, r2)
            return r0
    }

    /* renamed from: createConnector-YBCOT_4  reason: not valid java name */
    private static final androidx.compose.ui.graphics.colorspace.Connector m4260createConnectorYBCOT_4(androidx.compose.ui.graphics.colorspace.ColorSpace r6, androidx.compose.ui.graphics.colorspace.ColorSpace r7, int r8) {
            if (r6 != r7) goto L9
            androidx.compose.ui.graphics.colorspace.Connector$Companion r7 = androidx.compose.ui.graphics.colorspace.Connector.Companion
            androidx.compose.ui.graphics.colorspace.Connector r6 = r7.identity$ui_graphics_release(r6)
            goto L45
        L9:
            long r0 = r6.m4256getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r2 = r2.m4254getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r0, r2)
            r1 = 0
            if (r0 == 0) goto L3f
            long r2 = r7.m4256getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r4 = r0.m4254getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r2, r4)
            if (r0 == 0) goto L3f
            androidx.compose.ui.graphics.colorspace.Connector$RgbConnector r0 = new androidx.compose.ui.graphics.colorspace.Connector$RgbConnector
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            androidx.compose.ui.graphics.colorspace.Rgb r6 = (androidx.compose.ui.graphics.colorspace.Rgb) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r2)
            androidx.compose.ui.graphics.colorspace.Rgb r7 = (androidx.compose.ui.graphics.colorspace.Rgb) r7
            r0.<init>(r6, r7, r8, r1)
            r6 = r0
            androidx.compose.ui.graphics.colorspace.Connector r6 = (androidx.compose.ui.graphics.colorspace.Connector) r6
            goto L45
        L3f:
            androidx.compose.ui.graphics.colorspace.Connector r0 = new androidx.compose.ui.graphics.colorspace.Connector
            r0.<init>(r6, r7, r8, r1)
            r6 = r0
        L45:
            return r6
    }

    public static final float[] inverse3x3(float[] r24) {
            r0 = r24
            r1 = 0
            r2 = r0[r1]
            r3 = 3
            r4 = r0[r3]
            r5 = 6
            r6 = r0[r5]
            r7 = 1
            r8 = r0[r7]
            r9 = 4
            r10 = r0[r9]
            r11 = 7
            r12 = r0[r11]
            r13 = 2
            r14 = r0[r13]
            r15 = 5
            r16 = r0[r15]
            r17 = 8
            r18 = r0[r17]
            float r19 = r10 * r18
            float r20 = r12 * r16
            float r19 = r19 - r20
            float r20 = r12 * r14
            float r21 = r8 * r18
            float r20 = r20 - r21
            float r21 = r8 * r16
            float r22 = r10 * r14
            float r21 = r21 - r22
            float r22 = r2 * r19
            float r23 = r4 * r20
            float r22 = r22 + r23
            float r23 = r6 * r21
            float r22 = r22 + r23
            int r0 = r0.length
            float[] r0 = new float[r0]
            float r19 = r19 / r22
            r0[r1] = r19
            float r20 = r20 / r22
            r0[r7] = r20
            float r21 = r21 / r22
            r0[r13] = r21
            float r1 = r6 * r16
            float r7 = r4 * r18
            float r1 = r1 - r7
            float r1 = r1 / r22
            r0[r3] = r1
            float r18 = r18 * r2
            float r1 = r6 * r14
            float r18 = r18 - r1
            float r18 = r18 / r22
            r0[r9] = r18
            float r14 = r14 * r4
            float r16 = r16 * r2
            float r14 = r14 - r16
            float r14 = r14 / r22
            r0[r15] = r14
            float r1 = r4 * r12
            float r3 = r6 * r10
            float r1 = r1 - r3
            float r1 = r1 / r22
            r0[r5] = r1
            float r6 = r6 * r8
            float r12 = r12 * r2
            float r6 = r6 - r12
            float r6 = r6 / r22
            r0[r11] = r6
            float r2 = r2 * r10
            float r4 = r4 * r8
            float r2 = r2 - r4
            float r2 = r2 / r22
            r0[r17] = r2
            return r0
    }

    public static final float[] mul3x3(float[] r27, float[] r28) {
            r0 = 0
            r1 = r27[r0]
            r2 = r28[r0]
            float r3 = r1 * r2
            r4 = 3
            r5 = r27[r4]
            r6 = 1
            r7 = r28[r6]
            float r8 = r5 * r7
            float r3 = r3 + r8
            r8 = 6
            r9 = r27[r8]
            r10 = 2
            r11 = r28[r10]
            float r12 = r9 * r11
            float r3 = r3 + r12
            r12 = r27[r6]
            float r13 = r12 * r2
            r14 = 4
            r15 = r27[r14]
            float r16 = r15 * r7
            float r13 = r13 + r16
            r16 = 7
            r17 = r27[r16]
            float r18 = r17 * r11
            float r13 = r13 + r18
            r18 = r27[r10]
            float r2 = r2 * r18
            r19 = 5
            r20 = r27[r19]
            float r7 = r7 * r20
            float r2 = r2 + r7
            r7 = 8
            r21 = r27[r7]
            float r11 = r11 * r21
            float r2 = r2 + r11
            r11 = r28[r4]
            float r22 = r1 * r11
            r23 = r28[r14]
            float r24 = r5 * r23
            float r22 = r22 + r24
            r24 = r28[r19]
            float r25 = r9 * r24
            float r22 = r22 + r25
            float r25 = r12 * r11
            float r26 = r15 * r23
            float r25 = r25 + r26
            float r26 = r17 * r24
            float r25 = r25 + r26
            float r11 = r11 * r18
            float r23 = r23 * r20
            float r11 = r11 + r23
            float r24 = r24 * r21
            float r11 = r11 + r24
            r23 = r28[r8]
            float r1 = r1 * r23
            r24 = r28[r16]
            float r5 = r5 * r24
            float r1 = r1 + r5
            r5 = r28[r7]
            float r9 = r9 * r5
            float r1 = r1 + r9
            float r12 = r12 * r23
            float r15 = r15 * r24
            float r12 = r12 + r15
            float r17 = r17 * r5
            float r12 = r12 + r17
            float r18 = r18 * r23
            float r20 = r20 * r24
            float r18 = r18 + r20
            float r21 = r21 * r5
            float r18 = r18 + r21
            r5 = 9
            float[] r5 = new float[r5]
            r5[r0] = r3
            r5[r6] = r13
            r5[r10] = r2
            r5[r4] = r22
            r5[r14] = r25
            r5[r19] = r11
            r5[r8] = r1
            r5[r16] = r12
            r5[r7] = r18
            return r5
    }

    public static final float[] mul3x3Diag(float[] r19, float[] r20) {
            r0 = 0
            r1 = r19[r0]
            r2 = r20[r0]
            float r2 = r2 * r1
            r3 = 1
            r4 = r19[r3]
            r5 = r20[r3]
            float r5 = r5 * r4
            r6 = 2
            r7 = r19[r6]
            r8 = r20[r6]
            float r8 = r8 * r7
            r9 = 3
            r10 = r20[r9]
            float r10 = r10 * r1
            r11 = 4
            r12 = r20[r11]
            float r12 = r12 * r4
            r13 = 5
            r14 = r20[r13]
            float r14 = r14 * r7
            r15 = 6
            r16 = r20[r15]
            float r1 = r1 * r16
            r16 = 7
            r17 = r20[r16]
            float r4 = r4 * r17
            r17 = 8
            r18 = r20[r17]
            float r7 = r7 * r18
            r15 = 9
            float[] r15 = new float[r15]
            r15[r0] = r2
            r15[r3] = r5
            r15[r6] = r8
            r15[r9] = r10
            r15[r11] = r12
            r15[r13] = r14
            r0 = 6
            r15[r0] = r1
            r15[r16] = r4
            r15[r17] = r7
            return r15
    }

    public static final float[] mul3x3Float3(float[] r8, float[] r9) {
            r0 = 0
            r1 = r9[r0]
            r2 = 1
            r3 = r9[r2]
            r4 = 2
            r5 = r9[r4]
            r6 = r8[r0]
            float r6 = r6 * r1
            r7 = 3
            r7 = r8[r7]
            float r7 = r7 * r3
            float r6 = r6 + r7
            r7 = 6
            r7 = r8[r7]
            float r7 = r7 * r5
            float r6 = r6 + r7
            r9[r0] = r6
            r0 = r8[r2]
            float r0 = r0 * r1
            r6 = 4
            r6 = r8[r6]
            float r6 = r6 * r3
            float r0 = r0 + r6
            r6 = 7
            r6 = r8[r6]
            float r6 = r6 * r5
            float r0 = r0 + r6
            r9[r2] = r0
            r0 = r8[r4]
            float r0 = r0 * r1
            r1 = 5
            r1 = r8[r1]
            float r1 = r1 * r3
            float r0 = r0 + r1
            r1 = 8
            r8 = r8[r1]
            float r8 = r8 * r5
            float r0 = r0 + r8
            r9[r4] = r0
            return r9
    }

    public static final float mul3x3Float3_0(float[] r1, float r2, float r3, float r4) {
            r0 = 0
            r0 = r1[r0]
            float r0 = r0 * r2
            r2 = 3
            r2 = r1[r2]
            float r2 = r2 * r3
            float r0 = r0 + r2
            r2 = 6
            r1 = r1[r2]
            float r1 = r1 * r4
            float r0 = r0 + r1
            return r0
    }

    public static final float mul3x3Float3_1(float[] r1, float r2, float r3, float r4) {
            r0 = 1
            r0 = r1[r0]
            float r0 = r0 * r2
            r2 = 4
            r2 = r1[r2]
            float r2 = r2 * r3
            float r0 = r0 + r2
            r2 = 7
            r1 = r1[r2]
            float r1 = r1 * r4
            float r0 = r0 + r1
            return r0
    }

    public static final float mul3x3Float3_2(float[] r1, float r2, float r3, float r4) {
            r0 = 2
            r0 = r1[r0]
            float r0 = r0 * r2
            r2 = 5
            r2 = r1[r2]
            float r2 = r2 * r3
            float r0 = r0 + r2
            r2 = 8
            r1 = r1[r2]
            float r1 = r1 * r4
            float r0 = r0 + r1
            return r0
    }

    public static final double rcpResponse(double r0, double r2, double r4, double r6, double r8, double r10) {
            double r8 = r8 * r6
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto Lf
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r6 = r6 / r10
            double r0 = java.lang.Math.pow(r0, r6)
            double r0 = r0 - r4
            double r0 = r0 / r2
            goto L10
        Lf:
            double r0 = r0 / r6
        L10:
            return r0
    }

    public static final double rcpResponse(double r0, double r2, double r4, double r6, double r8, double r10, double r12, double r14) {
            double r8 = r8 * r6
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto L10
            double r0 = r0 - r10
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r6 = r6 / r14
            double r0 = java.lang.Math.pow(r0, r6)
            double r0 = r0 - r4
            double r0 = r0 / r2
            goto L12
        L10:
            double r0 = r0 - r12
            double r0 = r0 / r6
        L12:
            return r0
    }

    public static final double response(double r0, double r2, double r4, double r6, double r8, double r10) {
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto Lb
            double r2 = r2 * r0
            double r2 = r2 + r4
            double r0 = java.lang.Math.pow(r2, r10)
            goto Lc
        Lb:
            double r0 = r0 * r6
        Lc:
            return r0
    }

    public static final double response(double r0, double r2, double r4, double r6, double r8, double r10, double r12, double r14) {
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto Lc
            double r2 = r2 * r0
            double r2 = r2 + r4
            double r0 = java.lang.Math.pow(r2, r14)
            double r0 = r0 + r10
            goto Lf
        Lc:
            double r6 = r6 * r0
            double r0 = r6 + r12
        Lf:
            return r0
    }
}
