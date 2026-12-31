package androidx.compose.ui.graphics.colorspace;
/* compiled from: Connector.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u001f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0007J\u0012\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\fH\u0017J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0010ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector;", "", "source", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "destination", "intent", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "transformSource", "transformDestination", "renderIntent", "transform", "", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDestination", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "getRenderIntent-uksYyKA", "()I", "I", "getSource", "r", "", "g", "b", "v", "transformToColor", "Landroidx/compose/ui/graphics/Color;", "color", "transformToColor-l2rxGTc$ui_graphics_release", "(J)J", "Companion", "RgbConnector", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class Connector {
    public static final androidx.compose.ui.graphics.colorspace.Connector.Companion Companion = null;
    private final androidx.compose.ui.graphics.colorspace.ColorSpace destination;
    private final int renderIntent;
    private final androidx.compose.ui.graphics.colorspace.ColorSpace source;
    private final float[] transform;
    private final androidx.compose.ui.graphics.colorspace.ColorSpace transformDestination;
    private final androidx.compose.ui.graphics.colorspace.ColorSpace transformSource;

    /* compiled from: Connector.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$Companion;", "", "()V", "computeTransform", "", "source", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "destination", "intent", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "computeTransform-YBCOT_4", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I)[F", "identity", "Landroidx/compose/ui/graphics/colorspace/Connector;", "identity$ui_graphics_release", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: access$computeTransform-YBCOT_4  reason: not valid java name */
        public static final /* synthetic */ float[] m4263access$computeTransformYBCOT_4(androidx.compose.ui.graphics.colorspace.Connector.Companion r0, androidx.compose.ui.graphics.colorspace.ColorSpace r1, androidx.compose.ui.graphics.colorspace.ColorSpace r2, int r3) {
                float[] r0 = r0.m4264computeTransformYBCOT_4(r1, r2, r3)
                return r0
        }

        /* renamed from: computeTransform-YBCOT_4  reason: not valid java name */
        private final float[] m4264computeTransformYBCOT_4(androidx.compose.ui.graphics.colorspace.ColorSpace r6, androidx.compose.ui.graphics.colorspace.ColorSpace r7, int r8) {
                r5 = this;
                androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r0 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
                int r0 = r0.m4274getAbsoluteuksYyKA()
                boolean r8 = androidx.compose.ui.graphics.colorspace.RenderIntent.m4270equalsimpl0(r8, r0)
                r0 = 0
                if (r8 != 0) goto Le
                return r0
            Le:
                long r1 = r6.m4256getModelxdoWZVw()
                androidx.compose.ui.graphics.colorspace.ColorModel$Companion r8 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
                long r3 = r8.m4254getRgbxdoWZVw()
                boolean r8 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r1, r3)
                long r1 = r7.m4256getModelxdoWZVw()
                androidx.compose.ui.graphics.colorspace.ColorModel$Companion r3 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
                long r3 = r3.m4254getRgbxdoWZVw()
                boolean r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r1, r3)
                if (r8 == 0) goto L2f
                if (r1 == 0) goto L2f
                return r0
            L2f:
                if (r8 != 0) goto L35
                if (r1 == 0) goto L34
                goto L35
            L34:
                return r0
            L35:
                if (r8 == 0) goto L38
                goto L39
            L38:
                r6 = r7
            L39:
                java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
                androidx.compose.ui.graphics.colorspace.Rgb r6 = (androidx.compose.ui.graphics.colorspace.Rgb) r6
                if (r8 == 0) goto L4b
                androidx.compose.ui.graphics.colorspace.WhitePoint r7 = r6.getWhitePoint()
                float[] r7 = r7.toXyz$ui_graphics_release()
                goto L51
            L4b:
                androidx.compose.ui.graphics.colorspace.Illuminant r7 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                float[] r7 = r7.getD50Xyz$ui_graphics_release()
            L51:
                if (r1 == 0) goto L5c
                androidx.compose.ui.graphics.colorspace.WhitePoint r6 = r6.getWhitePoint()
                float[] r6 = r6.toXyz$ui_graphics_release()
                goto L62
            L5c:
                androidx.compose.ui.graphics.colorspace.Illuminant r6 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                float[] r6 = r6.getD50Xyz$ui_graphics_release()
            L62:
                r8 = 0
                r0 = r7[r8]
                r1 = r6[r8]
                float r0 = r0 / r1
                r1 = 1
                r2 = r7[r1]
                r3 = r6[r1]
                float r2 = r2 / r3
                r3 = 2
                r7 = r7[r3]
                r6 = r6[r3]
                float r7 = r7 / r6
                r6 = 3
                float[] r6 = new float[r6]
                r6[r8] = r0
                r6[r1] = r2
                r6[r3] = r7
                return r6
        }

        public final androidx.compose.ui.graphics.colorspace.Connector identity$ui_graphics_release(androidx.compose.ui.graphics.colorspace.ColorSpace r3) {
                r2 = this;
                androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r0 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
                int r0 = r0.m4276getRelativeuksYyKA()
                androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1 r1 = new androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1
                r1.<init>(r3, r0)
                androidx.compose.ui.graphics.colorspace.Connector r1 = (androidx.compose.ui.graphics.colorspace.Connector) r1
                return r1
        }
    }

    /* compiled from: Connector.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J*\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0010ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$RgbConnector;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "mSource", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "mDestination", "intent", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "(Landroidx/compose/ui/graphics/colorspace/Rgb;Landroidx/compose/ui/graphics/colorspace/Rgb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "mTransform", "", "computeTransform", "source", "destination", "computeTransform-YBCOT_4", "(Landroidx/compose/ui/graphics/colorspace/Rgb;Landroidx/compose/ui/graphics/colorspace/Rgb;I)[F", "transform", "v", "transformToColor", "Landroidx/compose/ui/graphics/Color;", "color", "transformToColor-l2rxGTc$ui_graphics_release", "(J)J", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RgbConnector extends androidx.compose.ui.graphics.colorspace.Connector {
        private final androidx.compose.ui.graphics.colorspace.Rgb mDestination;
        private final androidx.compose.ui.graphics.colorspace.Rgb mSource;
        private final float[] mTransform;

        private RgbConnector(androidx.compose.ui.graphics.colorspace.Rgb r9, androidx.compose.ui.graphics.colorspace.Rgb r10, int r11) {
                r8 = this;
                r3 = r9
                androidx.compose.ui.graphics.colorspace.ColorSpace r3 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r3
                r4 = r10
                androidx.compose.ui.graphics.colorspace.ColorSpace r4 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r4
                r6 = 0
                r7 = 0
                r0 = r8
                r1 = r3
                r2 = r4
                r5 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r8.mSource = r9
                r8.mDestination = r10
                float[] r9 = r8.m4265computeTransformYBCOT_4(r9, r10, r11)
                r8.mTransform = r9
                return
        }

        public /* synthetic */ RgbConnector(androidx.compose.ui.graphics.colorspace.Rgb r1, androidx.compose.ui.graphics.colorspace.Rgb r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                return
        }

        /* renamed from: computeTransform-YBCOT_4  reason: not valid java name */
        private final float[] m4265computeTransformYBCOT_4(androidx.compose.ui.graphics.colorspace.Rgb r8, androidx.compose.ui.graphics.colorspace.Rgb r9, int r10) {
                r7 = this;
                androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r8.getWhitePoint()
                androidx.compose.ui.graphics.colorspace.WhitePoint r1 = r9.getWhitePoint()
                boolean r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.compare(r0, r1)
                if (r0 == 0) goto L1b
                float[] r9 = r9.getInverseTransform$ui_graphics_release()
                float[] r8 = r8.getTransform$ui_graphics_release()
                float[] r8 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3(r9, r8)
                return r8
            L1b:
                float[] r0 = r8.getTransform$ui_graphics_release()
                float[] r1 = r9.getInverseTransform$ui_graphics_release()
                androidx.compose.ui.graphics.colorspace.WhitePoint r2 = r8.getWhitePoint()
                float[] r2 = r2.toXyz$ui_graphics_release()
                androidx.compose.ui.graphics.colorspace.WhitePoint r3 = r9.getWhitePoint()
                float[] r3 = r3.toXyz$ui_graphics_release()
                androidx.compose.ui.graphics.colorspace.WhitePoint r4 = r8.getWhitePoint()
                androidx.compose.ui.graphics.colorspace.Illuminant r5 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                androidx.compose.ui.graphics.colorspace.WhitePoint r5 = r5.getD50()
                boolean r4 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.compare(r4, r5)
                java.lang.String r5 = "copyOf(this, size)"
                if (r4 != 0) goto L69
                androidx.compose.ui.graphics.colorspace.Adaptation$Companion r0 = androidx.compose.ui.graphics.colorspace.Adaptation.Companion
                androidx.compose.ui.graphics.colorspace.Adaptation r0 = r0.getBradford()
                float[] r0 = r0.getTransform$ui_graphics_release()
                androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                float[] r4 = r4.getD50Xyz$ui_graphics_release()
                int r6 = r4.length
                float[] r4 = java.util.Arrays.copyOf(r4, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
                float[] r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.chromaticAdaptation(r0, r2, r4)
                float[] r8 = r8.getTransform$ui_graphics_release()
                float[] r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3(r0, r8)
            L69:
                androidx.compose.ui.graphics.colorspace.WhitePoint r8 = r9.getWhitePoint()
                androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                androidx.compose.ui.graphics.colorspace.WhitePoint r4 = r4.getD50()
                boolean r8 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.compare(r8, r4)
                if (r8 != 0) goto La1
                androidx.compose.ui.graphics.colorspace.Adaptation$Companion r8 = androidx.compose.ui.graphics.colorspace.Adaptation.Companion
                androidx.compose.ui.graphics.colorspace.Adaptation r8 = r8.getBradford()
                float[] r8 = r8.getTransform$ui_graphics_release()
                androidx.compose.ui.graphics.colorspace.Illuminant r1 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                float[] r1 = r1.getD50Xyz$ui_graphics_release()
                int r4 = r1.length
                float[] r1 = java.util.Arrays.copyOf(r1, r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                float[] r8 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.chromaticAdaptation(r8, r3, r1)
                float[] r9 = r9.getTransform$ui_graphics_release()
                float[] r8 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3(r8, r9)
                float[] r1 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.inverse3x3(r8)
            La1:
                androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r8 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
                int r8 = r8.m4274getAbsoluteuksYyKA()
                boolean r8 = androidx.compose.ui.graphics.colorspace.RenderIntent.m4270equalsimpl0(r10, r8)
                if (r8 == 0) goto Lcc
                r8 = 0
                r9 = r2[r8]
                r10 = r3[r8]
                float r9 = r9 / r10
                r10 = 1
                r4 = r2[r10]
                r5 = r3[r10]
                float r4 = r4 / r5
                r5 = 2
                r2 = r2[r5]
                r3 = r3[r5]
                float r2 = r2 / r3
                r3 = 3
                float[] r3 = new float[r3]
                r3[r8] = r9
                r3[r10] = r4
                r3[r5] = r2
                float[] r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Diag(r3, r0)
            Lcc:
                float[] r8 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3(r1, r0)
                return r8
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        public float[] transform(float[] r7) {
                r6 = this;
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getEotfFunc$ui_graphics_release()
                r1 = 0
                r2 = r7[r1]
                double r2 = (double) r2
                double r2 = r0.invoke(r2)
                float r0 = (float) r2
                r7[r1] = r0
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getEotfFunc$ui_graphics_release()
                r2 = 1
                r3 = r7[r2]
                double r3 = (double) r3
                double r3 = r0.invoke(r3)
                float r0 = (float) r3
                r7[r2] = r0
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getEotfFunc$ui_graphics_release()
                r3 = 2
                r4 = r7[r3]
                double r4 = (double) r4
                double r4 = r0.invoke(r4)
                float r0 = (float) r4
                r7[r3] = r0
                float[] r0 = r6.mTransform
                androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r7)
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getOetfFunc$ui_graphics_release()
                r4 = r7[r1]
                double r4 = (double) r4
                double r4 = r0.invoke(r4)
                float r0 = (float) r4
                r7[r1] = r0
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getOetfFunc$ui_graphics_release()
                r1 = r7[r2]
                double r4 = (double) r1
                double r0 = r0.invoke(r4)
                float r0 = (float) r0
                r7[r2] = r0
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getOetfFunc$ui_graphics_release()
                r1 = r7[r3]
                double r1 = (double) r1
                double r0 = r0.invoke(r1)
                float r0 = (float) r0
                r7[r3] = r0
                return r7
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        /* renamed from: transformToColor-l2rxGTc$ui_graphics_release */
        public long mo4262transformToColorl2rxGTc$ui_graphics_release(long r7) {
                r6 = this;
                float r0 = androidx.compose.ui.graphics.Color.m3846getRedimpl(r7)
                float r1 = androidx.compose.ui.graphics.Color.m3845getGreenimpl(r7)
                float r2 = androidx.compose.ui.graphics.Color.m3843getBlueimpl(r7)
                float r7 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r7)
                androidx.compose.ui.graphics.colorspace.Rgb r8 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r8 = r8.getEotfFunc$ui_graphics_release()
                double r3 = (double) r0
                double r3 = r8.invoke(r3)
                float r8 = (float) r3
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getEotfFunc$ui_graphics_release()
                double r3 = (double) r1
                double r0 = r0.invoke(r3)
                float r0 = (float) r0
                androidx.compose.ui.graphics.colorspace.Rgb r1 = r6.mSource
                androidx.compose.ui.graphics.colorspace.DoubleFunction r1 = r1.getEotfFunc$ui_graphics_release()
                double r2 = (double) r2
                double r1 = r1.invoke(r2)
                float r1 = (float) r1
                float[] r2 = r6.mTransform
                r3 = 0
                r3 = r2[r3]
                float r3 = r3 * r8
                r4 = 3
                r4 = r2[r4]
                float r4 = r4 * r0
                float r3 = r3 + r4
                r4 = 6
                r4 = r2[r4]
                float r4 = r4 * r1
                float r3 = r3 + r4
                r4 = 1
                r4 = r2[r4]
                float r4 = r4 * r8
                r5 = 4
                r5 = r2[r5]
                float r5 = r5 * r0
                float r4 = r4 + r5
                r5 = 7
                r5 = r2[r5]
                float r5 = r5 * r1
                float r4 = r4 + r5
                r5 = 2
                r5 = r2[r5]
                float r5 = r5 * r8
                r8 = 5
                r8 = r2[r8]
                float r8 = r8 * r0
                float r5 = r5 + r8
                r8 = 8
                r8 = r2[r8]
                float r8 = r8 * r1
                float r5 = r5 + r8
                androidx.compose.ui.graphics.colorspace.Rgb r8 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r8 = r8.getOetfFunc$ui_graphics_release()
                double r0 = (double) r3
                double r0 = r8.invoke(r0)
                float r8 = (float) r0
                androidx.compose.ui.graphics.colorspace.Rgb r0 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r0.getOetfFunc$ui_graphics_release()
                double r1 = (double) r4
                double r0 = r0.invoke(r1)
                float r0 = (float) r0
                androidx.compose.ui.graphics.colorspace.Rgb r1 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.DoubleFunction r1 = r1.getOetfFunc$ui_graphics_release()
                double r2 = (double) r5
                double r1 = r1.invoke(r2)
                float r1 = (float) r1
                androidx.compose.ui.graphics.colorspace.Rgb r2 = r6.mDestination
                androidx.compose.ui.graphics.colorspace.ColorSpace r2 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r2
                long r7 = androidx.compose.ui.graphics.ColorKt.Color(r8, r0, r1, r7, r2)
                return r7
        }
    }

    static {
            androidx.compose.ui.graphics.colorspace.Connector$Companion r0 = new androidx.compose.ui.graphics.colorspace.Connector$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Connector.Companion = r0
            return
    }

    private Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r12, androidx.compose.ui.graphics.colorspace.ColorSpace r13, int r14) {
            r11 = this;
            long r0 = r12.m4256getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r2 = r2.m4254getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r0, r2)
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L1e
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.getD50()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r12, r0, r2, r1, r2)
            r6 = r0
            goto L1f
        L1e:
            r6 = r12
        L1f:
            long r3 = r13.m4256getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r7 = r0.m4254getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r3, r7)
            if (r0 == 0) goto L3b
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.getD50()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r13, r0, r2, r1, r2)
            r7 = r0
            goto L3c
        L3b:
            r7 = r13
        L3c:
            androidx.compose.ui.graphics.colorspace.Connector$Companion r0 = androidx.compose.ui.graphics.colorspace.Connector.Companion
            float[] r9 = androidx.compose.ui.graphics.colorspace.Connector.Companion.m4263access$computeTransformYBCOT_4(r0, r12, r13, r14)
            r10 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public /* synthetic */ Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r1, androidx.compose.ui.graphics.colorspace.ColorSpace r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r1, androidx.compose.ui.graphics.colorspace.ColorSpace r2, androidx.compose.ui.graphics.colorspace.ColorSpace r3, androidx.compose.ui.graphics.colorspace.ColorSpace r4, int r5, float[] r6) {
            r0 = this;
            r0.<init>()
            r0.source = r1
            r0.destination = r2
            r0.transformSource = r3
            r0.transformDestination = r4
            r0.renderIntent = r5
            r0.transform = r6
            return
    }

    public /* synthetic */ Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r1, androidx.compose.ui.graphics.colorspace.ColorSpace r2, androidx.compose.ui.graphics.colorspace.ColorSpace r3, androidx.compose.ui.graphics.colorspace.ColorSpace r4, int r5, float[] r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public final androidx.compose.ui.graphics.colorspace.ColorSpace getDestination() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r1.destination
            return r0
    }

    /* renamed from: getRenderIntent-uksYyKA  reason: not valid java name */
    public final int m4261getRenderIntentuksYyKA() {
            r1 = this;
            int r0 = r1.renderIntent
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.ColorSpace getSource() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r1.source
            return r0
    }

    public final float[] transform(float r3, float r4, float r5) {
            r2 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r3 = 2
            r0[r3] = r5
            float[] r3 = r2.transform(r0)
            return r3
    }

    public float[] transform(float[] r5) {
            r4 = this;
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r4.transformSource
            float[] r5 = r0.toXyz(r5)
            float[] r0 = r4.transform
            if (r0 == 0) goto L22
            r1 = 0
            r2 = r5[r1]
            r3 = r0[r1]
            float r2 = r2 * r3
            r5[r1] = r2
            r1 = 1
            r2 = r5[r1]
            r3 = r0[r1]
            float r2 = r2 * r3
            r5[r1] = r2
            r1 = 2
            r2 = r5[r1]
            r0 = r0[r1]
            float r2 = r2 * r0
            r5[r1] = r2
        L22:
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r4.transformDestination
            float[] r5 = r0.fromXyz(r5)
            return r5
    }

    /* renamed from: transformToColor-l2rxGTc$ui_graphics_release  reason: not valid java name */
    public long mo4262transformToColorl2rxGTc$ui_graphics_release(long r10) {
            r9 = this;
            float r0 = androidx.compose.ui.graphics.Color.m3846getRedimpl(r10)
            float r1 = androidx.compose.ui.graphics.Color.m3845getGreenimpl(r10)
            float r2 = androidx.compose.ui.graphics.Color.m3843getBlueimpl(r10)
            float r7 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r10)
            androidx.compose.ui.graphics.colorspace.ColorSpace r10 = r9.transformSource
            long r10 = r10.toXy$ui_graphics_release(r0, r1, r2)
            r3 = 32
            long r3 = r10 >> r3
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r4
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            androidx.compose.ui.graphics.colorspace.ColorSpace r11 = r9.transformSource
            float r11 = r11.toZ$ui_graphics_release(r0, r1, r2)
            float[] r0 = r9.transform
            if (r0 == 0) goto L40
            r1 = 0
            r1 = r0[r1]
            float r3 = r3 * r1
            r1 = 1
            r1 = r0[r1]
            float r10 = r10 * r1
            r1 = 2
            r0 = r0[r1]
            float r11 = r11 * r0
        L40:
            r5 = r10
            r6 = r11
            r4 = r3
            androidx.compose.ui.graphics.colorspace.ColorSpace r3 = r9.transformDestination
            androidx.compose.ui.graphics.colorspace.ColorSpace r8 = r9.destination
            long r10 = r3.mo4257xyzaToColorJlNiLsg$ui_graphics_release(r4, r5, r6, r7, r8)
            return r10
    }
}
