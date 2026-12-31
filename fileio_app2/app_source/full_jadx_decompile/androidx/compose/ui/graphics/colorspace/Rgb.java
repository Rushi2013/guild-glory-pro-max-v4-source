package androidx.compose.ui.graphics.colorspace;
/* compiled from: Rgb.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ^2\u00020\u0001:\u0001^BC\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\nB[\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0002\u0010\u0011B#\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014B+\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0015B/\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018B#\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0002\u0010\u001aB+\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0002\u0010\u001bB?\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cB\u001f\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u0000\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u001fB[\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020 \u0012\u0006\u0010\t\u001a\u00020 \u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\"J\u0013\u0010<\u001a\u00020.2\b\u0010=\u001a\u0004\u0018\u00010>H\u0096\u0002J \u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000fH\u0007J\u0012\u0010?\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u0005H\u0007J\u0010\u0010D\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005H\u0016J\b\u0010E\u001a\u00020\u0005H\u0007J\u0012\u0010E\u001a\u00020\u00052\b\b\u0001\u0010*\u001a\u00020\u0005H\u0007J\u0010\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u0017H\u0016J\u0010\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u0017H\u0016J\b\u0010I\u001a\u00020\u0005H\u0007J\u0012\u0010I\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u0005H\u0007J\b\u0010J\u001a\u00020\u0005H\u0007J\u0012\u0010J\u001a\u00020\u00052\b\b\u0001\u0010\u001e\u001a\u00020\u0005H\u0007J\b\u0010K\u001a\u00020\u0017H\u0016J \u0010L\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000fH\u0007J\u0012\u0010L\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u0005H\u0007J%\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000fH\u0010¢\u0006\u0002\bRJ\u0010\u0010S\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005H\u0016J%\u0010T\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000fH\u0010¢\u0006\u0002\bUJ=\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f2\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\\\u0010]R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010/R\u0014\u00100\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0014\u00102\u001a\u00020 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0014\u00104\u001a\u00020 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0014\u0010\u000b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0013\u0010!\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u0010\u001e\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010,R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006_"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "name", "", "toXYZ", "", "oetf", "Lkotlin/Function1;", "", "eotf", "(Ljava/lang/String;[FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "primaries", "whitePoint", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "min", "", "max", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FF)V", "function", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/TransferParameters;)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/TransferParameters;)V", "id", "", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "gamma", "(Ljava/lang/String;[FD)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;D)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;DFFI)V", "colorSpace", "transform", "(Landroidx/compose/ui/graphics/colorspace/Rgb;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;)V", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "transferParameters", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;[FLandroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;FFLandroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "getEotf", "()Lkotlin/jvm/functions/Function1;", "eotfFunc", "getEotfFunc$ui_graphics_release", "()Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "eotfOrig", "getEotfOrig$ui_graphics_release", "inverseTransform", "getInverseTransform$ui_graphics_release", "()[F", "isSrgb", "", "()Z", "isWideGamut", "getOetf", "oetfFunc", "getOetfFunc$ui_graphics_release", "oetfOrig", "getOetfOrig$ui_graphics_release", "getPrimaries$ui_graphics_release", "getTransferParameters", "()Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "getTransform$ui_graphics_release", "getWhitePoint", "()Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "equals", "other", "", "fromLinear", "r", "g", "b", "v", "fromXyz", "getInverseTransform", "getMaxValue", "component", "getMinValue", "getPrimaries", "getTransform", "hashCode", "toLinear", "toXy", "", "v0", "v1", "v2", "toXy$ui_graphics_release", "toXyz", "toZ", "toZ$ui_graphics_release", "xyzaToColor", "Landroidx/compose/ui/graphics/Color;", "x", "y", "z", "a", "xyzaToColor-JlNiLsg$ui_graphics_release", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Rgb extends androidx.compose.ui.graphics.colorspace.ColorSpace {
    public static final androidx.compose.ui.graphics.colorspace.Rgb.Companion Companion = null;
    private static final androidx.compose.ui.graphics.colorspace.DoubleFunction DoubleIdentity = null;
    private final kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> eotf;
    private final androidx.compose.ui.graphics.colorspace.DoubleFunction eotfFunc;
    private final androidx.compose.ui.graphics.colorspace.DoubleFunction eotfOrig;
    private final float[] inverseTransform;
    private final boolean isSrgb;
    private final boolean isWideGamut;
    private final float max;
    private final float min;
    private final kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> oetf;
    private final androidx.compose.ui.graphics.colorspace.DoubleFunction oetfFunc;
    private final androidx.compose.ui.graphics.colorspace.DoubleFunction oetfOrig;
    private final float[] primaries;
    private final androidx.compose.ui.graphics.colorspace.TransferParameters transferParameters;
    private final float[] transform;
    private final androidx.compose.ui.graphics.colorspace.WhitePoint whitePoint;

    /* compiled from: Rgb.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0002J(\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J@\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$H\u0002J \u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb$Companion;", "", "()V", "DoubleIdentity", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "area", "", "primaries", "", "compare", "", "point", "", "a", "b", "computePrimaries", "toXYZ", "computePrimaries$ui_graphics_release", "computeWhitePoint", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "computeXYZMatrix", "whitePoint", "contains", "p1", "p2", "cross", "ax", "ay", "bx", "by", "isSrgb", "OETF", "EOTF", "min", "max", "id", "", "isWideGamut", "xyPrimaries", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ androidx.compose.ui.graphics.colorspace.WhitePoint access$computeWhitePoint(androidx.compose.ui.graphics.colorspace.Rgb.Companion r0, float[] r1) {
                androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.computeWhitePoint(r1)
                return r0
        }

        public static final /* synthetic */ float[] access$computeXYZMatrix(androidx.compose.ui.graphics.colorspace.Rgb.Companion r0, float[] r1, androidx.compose.ui.graphics.colorspace.WhitePoint r2) {
                float[] r0 = r0.computeXYZMatrix(r1, r2)
                return r0
        }

        public static final /* synthetic */ boolean access$isSrgb(androidx.compose.ui.graphics.colorspace.Rgb.Companion r0, float[] r1, androidx.compose.ui.graphics.colorspace.WhitePoint r2, androidx.compose.ui.graphics.colorspace.DoubleFunction r3, androidx.compose.ui.graphics.colorspace.DoubleFunction r4, float r5, float r6, int r7) {
                boolean r0 = r0.isSrgb(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        public static final /* synthetic */ boolean access$isWideGamut(androidx.compose.ui.graphics.colorspace.Rgb.Companion r0, float[] r1, float r2, float r3) {
                boolean r0 = r0.isWideGamut(r1, r2, r3)
                return r0
        }

        public static final /* synthetic */ float[] access$xyPrimaries(androidx.compose.ui.graphics.colorspace.Rgb.Companion r0, float[] r1) {
                float[] r0 = r0.xyPrimaries(r1)
                return r0
        }

        private final float area(float[] r8) {
                r7 = this;
                r0 = 0
                r0 = r8[r0]
                r1 = 1
                r1 = r8[r1]
                r2 = 2
                r2 = r8[r2]
                r3 = 3
                r3 = r8[r3]
                r4 = 4
                r4 = r8[r4]
                r5 = 5
                r8 = r8[r5]
                float r5 = r0 * r3
                float r6 = r1 * r4
                float r5 = r5 + r6
                float r6 = r2 * r8
                float r5 = r5 + r6
                float r3 = r3 * r4
                float r5 = r5 - r3
                float r1 = r1 * r2
                float r5 = r5 - r1
                float r0 = r0 * r8
                float r5 = r5 - r0
                r8 = 1056964608(0x3f000000, float:0.5)
                float r5 = r5 * r8
                r8 = 0
                int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                if (r8 >= 0) goto L29
                float r5 = -r5
            L29:
                return r5
        }

        private final boolean compare(double r3, androidx.compose.ui.graphics.colorspace.DoubleFunction r5, androidx.compose.ui.graphics.colorspace.DoubleFunction r6) {
                r2 = this;
                double r0 = r5.invoke(r3)
                double r3 = r6.invoke(r3)
                double r0 = r0 - r3
                double r3 = java.lang.Math.abs(r0)
                r5 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 > 0) goto L18
                r3 = 1
                goto L19
            L18:
                r3 = 0
            L19:
                return r3
        }

        private final androidx.compose.ui.graphics.colorspace.WhitePoint computeWhitePoint(float[] r5) {
                r4 = this;
                r0 = 3
                float[] r0 = new float[r0]
                r0 = {x0022: FILL_ARRAY_DATA  , data: [1065353216, 1065353216, 1065353216} // fill-array
                float[] r5 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r5, r0)
                r0 = 0
                r1 = r5[r0]
                r2 = 1
                r3 = r5[r2]
                float r1 = r1 + r3
                r3 = 2
                r3 = r5[r3]
                float r1 = r1 + r3
                androidx.compose.ui.graphics.colorspace.WhitePoint r3 = new androidx.compose.ui.graphics.colorspace.WhitePoint
                r0 = r5[r0]
                float r0 = r0 / r1
                r5 = r5[r2]
                float r5 = r5 / r1
                r3.<init>(r0, r5)
                return r3
        }

        private final float[] computeXYZMatrix(float[] r22, androidx.compose.ui.graphics.colorspace.WhitePoint r23) {
                r21 = this;
                r0 = 0
                r1 = r22[r0]
                r2 = 1
                r3 = r22[r2]
                r4 = 2
                r5 = r22[r4]
                r6 = 3
                r7 = r22[r6]
                r8 = 4
                r9 = r22[r8]
                r10 = 5
                r11 = r22[r10]
                float r12 = r23.getX()
                float r13 = r23.getY()
                float r14 = (float) r2
                float r15 = r14 - r1
                float r15 = r15 / r3
                float r16 = r14 - r5
                float r16 = r16 / r7
                float r17 = r14 - r9
                float r17 = r17 / r11
                float r14 = r14 - r12
                float r14 = r14 / r13
                float r18 = r1 / r3
                float r19 = r5 / r7
                float r20 = r9 / r11
                float r12 = r12 / r13
                float r14 = r14 - r15
                float r19 = r19 - r18
                float r14 = r14 * r19
                float r12 = r12 - r18
                float r16 = r16 - r15
                float r13 = r12 * r16
                float r14 = r14 - r13
                float r17 = r17 - r15
                float r17 = r17 * r19
                float r20 = r20 - r18
                float r16 = r16 * r20
                float r17 = r17 - r16
                float r14 = r14 / r17
                float r20 = r20 * r14
                float r12 = r12 - r20
                float r12 = r12 / r19
                r13 = 1065353216(0x3f800000, float:1.0)
                float r15 = r13 - r12
                float r15 = r15 - r14
                float r16 = r15 / r3
                float r17 = r12 / r7
                float r18 = r14 / r11
                float r19 = r16 * r1
                float r1 = r13 - r1
                float r1 = r1 - r3
                float r16 = r16 * r1
                float r1 = r17 * r5
                float r3 = r13 - r5
                float r3 = r3 - r7
                float r17 = r17 * r3
                float r3 = r18 * r9
                float r13 = r13 - r9
                float r13 = r13 - r11
                float r18 = r18 * r13
                r5 = 9
                float[] r5 = new float[r5]
                r5[r0] = r19
                r5[r2] = r15
                r5[r4] = r16
                r5[r6] = r1
                r5[r8] = r12
                r5[r10] = r17
                r0 = 6
                r5[r0] = r3
                r0 = 7
                r5[r0] = r14
                r0 = 8
                r5[r0] = r18
                return r5
        }

        private final boolean contains(float[] r18, float[] r19) {
                r17 = this;
                r0 = r17
                r1 = 0
                r2 = r18[r1]
                r3 = r19[r1]
                float r2 = r2 - r3
                r4 = 1
                r5 = r18[r4]
                r6 = r19[r4]
                float r5 = r5 - r6
                r7 = 2
                r8 = r18[r7]
                r9 = r19[r7]
                float r8 = r8 - r9
                r9 = 3
                r10 = r18[r9]
                r11 = r19[r9]
                float r10 = r10 - r11
                r11 = 4
                r12 = r18[r11]
                r13 = r19[r11]
                float r12 = r12 - r13
                r14 = 5
                r15 = r18[r14]
                r16 = r19[r14]
                float r15 = r15 - r16
                r14 = 6
                float[] r14 = new float[r14]
                r14[r1] = r2
                r14[r4] = r5
                r14[r7] = r8
                r14[r9] = r10
                r14[r11] = r12
                r2 = 5
                r14[r2] = r15
                r2 = r14[r1]
                r5 = r14[r4]
                float r3 = r3 - r13
                float r6 = r6 - r16
                float r2 = r0.cross(r2, r5, r3, r6)
                r3 = 0
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto Lb9
                r2 = r19[r1]
                r5 = r19[r7]
                float r2 = r2 - r5
                r5 = r19[r4]
                r6 = r19[r9]
                float r5 = r5 - r6
                r6 = r14[r1]
                r8 = r14[r4]
                float r2 = r0.cross(r2, r5, r6, r8)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 >= 0) goto L5e
                goto Lb9
            L5e:
                r2 = r14[r7]
                r5 = r14[r9]
                r6 = r19[r7]
                r8 = r19[r1]
                float r6 = r6 - r8
                r8 = r19[r9]
                r10 = r19[r4]
                float r8 = r8 - r10
                float r2 = r0.cross(r2, r5, r6, r8)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto Lb9
                r2 = r19[r7]
                r5 = r19[r11]
                float r2 = r2 - r5
                r5 = r19[r9]
                r6 = 5
                r8 = r19[r6]
                float r5 = r5 - r8
                r8 = r14[r7]
                r10 = r14[r9]
                float r2 = r0.cross(r2, r5, r8, r10)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 >= 0) goto L8c
                goto Lb9
            L8c:
                r2 = r14[r11]
                r5 = r14[r6]
                r8 = r19[r11]
                r7 = r19[r7]
                float r8 = r8 - r7
                r7 = r19[r6]
                r9 = r19[r9]
                float r7 = r7 - r9
                float r2 = r0.cross(r2, r5, r8, r7)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto Lb9
                r2 = r19[r11]
                r5 = r19[r1]
                float r2 = r2 - r5
                r5 = r19[r6]
                r7 = r19[r4]
                float r5 = r5 - r7
                r7 = r14[r11]
                r6 = r14[r6]
                float r2 = r0.cross(r2, r5, r7, r6)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto Lb9
                r1 = r4
            Lb9:
                return r1
        }

        private final float cross(float r1, float r2, float r3, float r4) {
                r0 = this;
                float r1 = r1 * r4
                float r2 = r2 * r3
                float r1 = r1 - r2
                return r1
        }

        private final boolean isSrgb(float[] r4, androidx.compose.ui.graphics.colorspace.WhitePoint r5, androidx.compose.ui.graphics.colorspace.DoubleFunction r6, androidx.compose.ui.graphics.colorspace.DoubleFunction r7, float r8, float r9, int r10) {
                r3 = this;
                r0 = 1
                if (r10 != 0) goto L4
                return r0
            L4:
                androidx.compose.ui.graphics.colorspace.ColorSpaces r10 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
                float[] r10 = r10.getSrgbPrimaries$ui_graphics_release()
                boolean r4 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.compare(r4, r10)
                r10 = 0
                if (r4 != 0) goto L12
                return r10
            L12:
                androidx.compose.ui.graphics.colorspace.Illuminant r4 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
                androidx.compose.ui.graphics.colorspace.WhitePoint r4 = r4.getD65()
                boolean r4 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.compare(r5, r4)
                if (r4 != 0) goto L1f
                return r10
            L1f:
                r4 = 0
                int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r4 != 0) goto L56
                r4 = 1065353216(0x3f800000, float:1.0)
                int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                if (r4 != 0) goto L56
                androidx.compose.ui.graphics.colorspace.ColorSpaces r4 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
                androidx.compose.ui.graphics.colorspace.Rgb r4 = r4.getSrgb()
                r8 = 0
            L32:
                r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r5 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r5 > 0) goto L55
                androidx.compose.ui.graphics.colorspace.DoubleFunction r5 = r4.getOetfOrig$ui_graphics_release()
                boolean r5 = r3.compare(r8, r6, r5)
                if (r5 != 0) goto L43
                return r10
            L43:
                androidx.compose.ui.graphics.colorspace.DoubleFunction r5 = r4.getEotfOrig$ui_graphics_release()
                boolean r5 = r3.compare(r8, r7, r5)
                if (r5 != 0) goto L4e
                return r10
            L4e:
                r1 = 4571171282956062736(0x3f70101010101010, double:0.00392156862745098)
                double r8 = r8 + r1
                goto L32
            L55:
                return r0
            L56:
                return r10
        }

        private final boolean isWideGamut(float[] r3, float r4, float r5) {
                r2 = this;
                float r0 = r2.area(r3)
                androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
                float[] r1 = r1.getNtsc1953Primaries$ui_graphics_release()
                float r1 = r2.area(r1)
                float r0 = r0 / r1
                r1 = 1063675494(0x3f666666, float:0.9)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 <= 0) goto L22
                androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
                float[] r0 = r0.getSrgbPrimaries$ui_graphics_release()
                boolean r3 = r2.contains(r3, r0)
                if (r3 != 0) goto L2d
            L22:
                r3 = 0
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r3 >= 0) goto L2f
                r3 = 1065353216(0x3f800000, float:1.0)
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r3 <= 0) goto L2f
            L2d:
                r3 = 1
                goto L30
            L2f:
                r3 = 0
            L30:
                return r3
        }

        private final float[] xyPrimaries(float[] r11) {
                r10 = this;
                r0 = 6
                float[] r8 = new float[r0]
                int r1 = r11.length
                r2 = 9
                if (r1 != r2) goto L3f
                r1 = 0
                r2 = r11[r1]
                r3 = 1
                r4 = r11[r3]
                float r5 = r2 + r4
                r6 = 2
                r7 = r11[r6]
                float r5 = r5 + r7
                float r2 = r2 / r5
                r8[r1] = r2
                float r4 = r4 / r5
                r8[r3] = r4
                r1 = 3
                r2 = r11[r1]
                r3 = 4
                r4 = r11[r3]
                float r5 = r2 + r4
                r7 = 5
                r9 = r11[r7]
                float r5 = r5 + r9
                float r2 = r2 / r5
                r8[r6] = r2
                float r4 = r4 / r5
                r8[r1] = r4
                r0 = r11[r0]
                r1 = 7
                r1 = r11[r1]
                float r2 = r0 + r1
                r4 = 8
                r11 = r11[r4]
                float r2 = r2 + r11
                float r0 = r0 / r2
                r8[r3] = r0
                float r1 = r1 / r2
                r8[r7] = r1
                goto L49
            L3f:
                r6 = 6
                r7 = 0
                r3 = 0
                r4 = 0
                r5 = 6
                r1 = r11
                r2 = r8
                kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            L49:
                return r8
        }

        public final float[] computePrimaries$ui_graphics_release(float[] r14) {
                r13 = this;
                r0 = 3
                float[] r1 = new float[r0]
                r1 = {x0052: FILL_ARRAY_DATA  , data: [1065353216, 0, 0} // fill-array
                float[] r1 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r14, r1)
                float[] r2 = new float[r0]
                r2 = {x005c: FILL_ARRAY_DATA  , data: [0, 1065353216, 0} // fill-array
                float[] r2 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r14, r2)
                float[] r3 = new float[r0]
                r3 = {x0066: FILL_ARRAY_DATA  , data: [0, 0, 1065353216} // fill-array
                float[] r14 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r14, r3)
                r3 = 0
                r4 = r1[r3]
                r5 = 1
                r6 = r1[r5]
                float r7 = r4 + r6
                r8 = 2
                r1 = r1[r8]
                float r7 = r7 + r1
                r1 = r2[r3]
                r9 = r2[r5]
                float r10 = r1 + r9
                r2 = r2[r8]
                float r10 = r10 + r2
                r2 = r14[r3]
                r11 = r14[r5]
                float r12 = r2 + r11
                r14 = r14[r8]
                float r12 = r12 + r14
                float r4 = r4 / r7
                float r6 = r6 / r7
                float r1 = r1 / r10
                float r9 = r9 / r10
                float r2 = r2 / r12
                float r11 = r11 / r12
                r14 = 6
                float[] r14 = new float[r14]
                r14[r3] = r4
                r14[r5] = r6
                r14[r8] = r1
                r14[r0] = r9
                r0 = 4
                r14[r0] = r2
                r0 = 5
                r14[r0] = r11
                return r14
        }
    }

    /* renamed from: $r8$lambda$-dnaBie4LWY14HMiVYPEW1zVyJ0  reason: not valid java name */
    public static /* synthetic */ double m4278$r8$lambda$dnaBie4LWY14HMiVYPEW1zVyJ0(androidx.compose.ui.graphics.colorspace.Rgb r0, double r1) {
            double r0 = eotfFunc$lambda$1(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$0VnaReYaJMb11m2G7-Mh0wuBaWA  reason: not valid java name */
    public static /* synthetic */ double m4279$r8$lambda$0VnaReYaJMb11m2G7Mh0wuBaWA(androidx.compose.ui.graphics.colorspace.Rgb r0, double r1) {
            double r0 = oetfFunc$lambda$0(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$4B3Mjo5CGxeec3-DWxI9_rR2CpE  reason: not valid java name */
    public static /* synthetic */ double m4280$r8$lambda$4B3Mjo5CGxeec3DWxI9_rR2CpE(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = _init_$lambda$5(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$GJALvqGg75YDwjBAsDOf0UE6v5A(androidx.compose.ui.graphics.colorspace.TransferParameters r0, double r1) {
            double r0 = _init_$lambda$9(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$IntSl_jJJrniYA6DFCtcEZiKFa4(androidx.compose.ui.graphics.colorspace.TransferParameters r0, double r1) {
            double r0 = _init_$lambda$8(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$LOvDXKeBCWVMEVqkoYOT9dw91J4(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = _init_$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$Mbf_x4s2comCdC8Y9VioiAZ0drY(androidx.compose.ui.graphics.colorspace.TransferParameters r0, double r1) {
            double r0 = _init_$lambda$7(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$NBAtvciw6pO7qi1pZQhckAj5hfk(double r0) {
            double r0 = DoubleIdentity$lambda$12(r0)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$Re7xw3aJmdVA8XGvDpOzDTnMqwA(androidx.compose.ui.graphics.colorspace.TransferParameters r0, double r1) {
            double r0 = _init_$lambda$6(r0, r1)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$Y4_0Z8BcQ1jwFsIirYybkdCHk2o(double r0, double r2) {
            double r0 = _init_$lambda$11(r0, r2)
            return r0
    }

    /* renamed from: $r8$lambda$fQ-NxHYBbQei_ep6070iYk6_yIE  reason: not valid java name */
    public static /* synthetic */ double m4281$r8$lambda$fQNxHYBbQei_ep6070iYk6_yIE(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = _init_$lambda$3(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$lKCEZgZqPByZ-lZ_EptzW9A350w  reason: not valid java name */
    public static /* synthetic */ double m4282$r8$lambda$lKCEZgZqPByZlZ_EptzW9A350w(double r0, double r2) {
            double r0 = _init_$lambda$10(r0, r2)
            return r0
    }

    public static /* synthetic */ double $r8$lambda$odGRB3RlKNA6dRFB404DG7BV1Q8(kotlin.jvm.functions.Function1 r0, double r1) {
            double r0 = _init_$lambda$4(r0, r1)
            return r0
    }

    static {
            androidx.compose.ui.graphics.colorspace.Rgb$Companion r0 = new androidx.compose.ui.graphics.colorspace.Rgb$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Rgb.Companion = r0
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5
            r0.<init>()
            androidx.compose.ui.graphics.colorspace.Rgb.DoubleIdentity = r0
            return
    }

    public Rgb(androidx.compose.ui.graphics.colorspace.Rgb r12, float[] r13, androidx.compose.ui.graphics.colorspace.WhitePoint r14) {
            r11 = this;
            java.lang.String r1 = r12.getName()
            float[] r2 = r12.primaries
            androidx.compose.ui.graphics.colorspace.DoubleFunction r5 = r12.oetfOrig
            androidx.compose.ui.graphics.colorspace.DoubleFunction r6 = r12.eotfOrig
            float r7 = r12.min
            float r8 = r12.max
            androidx.compose.ui.graphics.colorspace.TransferParameters r9 = r12.transferParameters
            r10 = -1
            r0 = r11
            r3 = r14
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public Rgb(java.lang.String r11, float[] r12, double r13) {
            r10 = this;
            androidx.compose.ui.graphics.colorspace.Rgb$Companion r0 = androidx.compose.ui.graphics.colorspace.Rgb.Companion
            float[] r3 = r0.computePrimaries$ui_graphics_release(r12)
            androidx.compose.ui.graphics.colorspace.WhitePoint r4 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$computeWhitePoint(r0, r12)
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = -1
            r7 = 0
            r1 = r10
            r2 = r11
            r5 = r13
            r1.<init>(r2, r3, r4, r5, r7, r8, r9)
            return
    }

    public Rgb(java.lang.String r8, float[] r9, androidx.compose.ui.graphics.colorspace.TransferParameters r10) {
            r7 = this;
            androidx.compose.ui.graphics.colorspace.Rgb$Companion r0 = androidx.compose.ui.graphics.colorspace.Rgb.Companion
            float[] r3 = r0.computePrimaries$ui_graphics_release(r9)
            androidx.compose.ui.graphics.colorspace.WhitePoint r4 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$computeWhitePoint(r0, r9)
            r6 = -1
            r1 = r7
            r2 = r8
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public Rgb(java.lang.String r10, float[] r11, androidx.compose.ui.graphics.colorspace.WhitePoint r12, double r13) {
            r9 = this;
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = -1
            r6 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            return
    }

    public Rgb(java.lang.String r21, float[] r22, androidx.compose.ui.graphics.colorspace.WhitePoint r23, double r24, float r26, float r27, int r28) {
            r20 = this;
            r1 = r24
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto Lb
            androidx.compose.ui.graphics.colorspace.DoubleFunction r3 = androidx.compose.ui.graphics.colorspace.Rgb.DoubleIdentity
            goto L10
        Lb:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda8 r3 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda8
            r3.<init>(r1)
        L10:
            r17 = r3
            if (r0 != 0) goto L17
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = androidx.compose.ui.graphics.colorspace.Rgb.DoubleIdentity
            goto L1c
        L17:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda9 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda9
            r0.<init>(r1)
        L1c:
            r18 = r0
            androidx.compose.ui.graphics.colorspace.TransferParameters r19 = new androidx.compose.ui.graphics.colorspace.TransferParameters
            r0 = r19
            r15 = 96
            r16 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r1 = r24
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r16)
            r8 = 0
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r9 = r17
            r10 = r18
            r11 = r26
            r12 = r27
            r13 = r19
            r14 = r28
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
    }

    public Rgb(java.lang.String r7, float[] r8, androidx.compose.ui.graphics.colorspace.WhitePoint r9, androidx.compose.ui.graphics.colorspace.TransferParameters r10) {
            r6 = this;
            r5 = -1
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public Rgb(java.lang.String r12, float[] r13, androidx.compose.ui.graphics.colorspace.WhitePoint r14, androidx.compose.ui.graphics.colorspace.TransferParameters r15, int r16) {
            r11 = this;
            r9 = r15
            double r0 = r15.getE()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L19
            double r0 = r15.getF()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L19
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda12 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda12
            r0.<init>(r15)
            goto L1e
        L19:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1
            r0.<init>(r15)
        L1e:
            r5 = r0
            double r0 = r15.getE()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L35
            double r0 = r15.getF()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L35
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda2 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda2
            r0.<init>(r15)
            goto L3a
        L35:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3
            r0.<init>(r15)
        L3a:
            r6 = r0
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r9 = r15
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public Rgb(java.lang.String r12, float[] r13, androidx.compose.ui.graphics.colorspace.WhitePoint r14, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r15, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r16, float r17, float r18) {
            r11 = this;
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda10 r5 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda10
            r0 = r15
            r5.<init>(r15)
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda11 r6 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda11
            r0 = r16
            r6.<init>(r0)
            r9 = 0
            r10 = -1
            r4 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public Rgb(java.lang.String r16, float[] r17, androidx.compose.ui.graphics.colorspace.WhitePoint r18, float[] r19, androidx.compose.ui.graphics.colorspace.DoubleFunction r20, androidx.compose.ui.graphics.colorspace.DoubleFunction r21, float r22, float r23, androidx.compose.ui.graphics.colorspace.TransferParameters r24, int r25) {
            r15 = this;
            r6 = r15
            r7 = r17
            r9 = r18
            r8 = r19
            r12 = r22
            r13 = r23
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r2 = r0.m4254getRgbxdoWZVw()
            r5 = 0
            r0 = r15
            r1 = r16
            r4 = r25
            r0.<init>(r1, r2, r4, r5)
            r6.whitePoint = r9
            r6.min = r12
            r6.max = r13
            r0 = r24
            r6.transferParameters = r0
            r0 = r20
            r6.oetfOrig = r0
            androidx.compose.ui.graphics.colorspace.Rgb$oetf$1 r1 = new androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            r1.<init>(r15)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r6.oetf = r1
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0
            r1.<init>(r15)
            r6.oetfFunc = r1
            r1 = r21
            r6.eotfOrig = r1
            androidx.compose.ui.graphics.colorspace.Rgb$eotf$1 r2 = new androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            r2.<init>(r15)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r6.eotf = r2
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda4 r2 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda4
            r2.<init>(r15)
            r6.eotfFunc = r2
            int r2 = r7.length
            r3 = 6
            r4 = 9
            if (r2 == r3) goto L5e
            int r2 = r7.length
            if (r2 != r4) goto L56
            goto L5e
        L56:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ"
            r0.<init>(r1)
            throw r0
        L5e:
            int r2 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r2 >= 0) goto Lb1
            androidx.compose.ui.graphics.colorspace.Rgb$Companion r2 = androidx.compose.ui.graphics.colorspace.Rgb.Companion
            float[] r3 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$xyPrimaries(r2, r7)
            r6.primaries = r3
            if (r8 != 0) goto L73
            float[] r4 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$computeXYZMatrix(r2, r3, r9)
            r6.transform = r4
            goto L78
        L73:
            int r5 = r8.length
            if (r5 != r4) goto L9b
            r6.transform = r8
        L78:
            float[] r4 = r6.transform
            float[] r4 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.inverse3x3(r4)
            r6.inverseTransform = r4
            boolean r4 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$isWideGamut(r2, r3, r12, r13)
            r6.isWideGamut = r4
            r7 = r2
            r8 = r3
            r9 = r18
            r10 = r20
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r25
            boolean r0 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$isSrgb(r7, r8, r9, r10, r11, r12, r13, r14)
            r6.isSrgb = r0
            return
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Transform must have 9 entries! Has "
            r1.<init>(r2)
            int r2 = r8.length
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lb1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid range: min="
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r12)
            java.lang.String r2 = ", max="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r13)
            java.lang.String r2 = "; min must be strictly < max"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public Rgb(java.lang.String r14, float[] r15, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r16, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r17) {
            r13 = this;
            r0 = r15
            androidx.compose.ui.graphics.colorspace.Rgb$Companion r1 = androidx.compose.ui.graphics.colorspace.Rgb.Companion
            float[] r4 = r1.computePrimaries$ui_graphics_release(r15)
            androidx.compose.ui.graphics.colorspace.WhitePoint r5 = androidx.compose.ui.graphics.colorspace.Rgb.Companion.access$computeWhitePoint(r1, r15)
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda6 r7 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda6
            r0 = r16
            r7.<init>(r0)
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda7 r8 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda7
            r0 = r17
            r8.<init>(r0)
            r11 = 0
            r12 = -1
            r6 = 0
            r9 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r2 = r13
            r3 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    private static final double DoubleIdentity$lambda$12(double r0) {
            return r0
    }

    private static final double _init_$lambda$10(double r3, double r5) {
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            r5 = r0
        L7:
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 / r3
            double r3 = java.lang.Math.pow(r5, r0)
            return r3
    }

    private static final double _init_$lambda$11(double r3, double r5) {
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            r5 = r0
        L7:
            double r3 = java.lang.Math.pow(r5, r3)
            return r3
    }

    private static final double _init_$lambda$2(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    private static final double _init_$lambda$3(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    private static final double _init_$lambda$4(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    private static final double _init_$lambda$5(kotlin.jvm.functions.Function1 r0, double r1) {
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            return r0
    }

    private static final double _init_$lambda$6(androidx.compose.ui.graphics.colorspace.TransferParameters r12, double r13) {
            double r2 = r12.getA()
            double r4 = r12.getB()
            double r6 = r12.getC()
            double r8 = r12.getD()
            double r10 = r12.getGamma()
            r0 = r13
            double r12 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.rcpResponse(r0, r2, r4, r6, r8, r10)
            return r12
    }

    private static final double _init_$lambda$7(androidx.compose.ui.graphics.colorspace.TransferParameters r16, double r17) {
            double r2 = r16.getA()
            double r4 = r16.getB()
            double r6 = r16.getC()
            double r8 = r16.getD()
            double r10 = r16.getE()
            double r12 = r16.getF()
            double r14 = r16.getGamma()
            r0 = r17
            double r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.rcpResponse(r0, r2, r4, r6, r8, r10, r12, r14)
            return r0
    }

    private static final double _init_$lambda$8(androidx.compose.ui.graphics.colorspace.TransferParameters r12, double r13) {
            double r2 = r12.getA()
            double r4 = r12.getB()
            double r6 = r12.getC()
            double r8 = r12.getD()
            double r10 = r12.getGamma()
            r0 = r13
            double r12 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.response(r0, r2, r4, r6, r8, r10)
            return r12
    }

    private static final double _init_$lambda$9(androidx.compose.ui.graphics.colorspace.TransferParameters r16, double r17) {
            double r2 = r16.getA()
            double r4 = r16.getB()
            double r6 = r16.getC()
            double r8 = r16.getD()
            double r10 = r16.getE()
            double r12 = r16.getF()
            double r14 = r16.getGamma()
            r0 = r17
            double r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.response(r0, r2, r4, r6, r8, r10, r12, r14)
            return r0
    }

    public static final /* synthetic */ float access$getMax$p(androidx.compose.ui.graphics.colorspace.Rgb r0) {
            float r0 = r0.max
            return r0
    }

    public static final /* synthetic */ float access$getMin$p(androidx.compose.ui.graphics.colorspace.Rgb r0) {
            float r0 = r0.min
            return r0
    }

    private static final double eotfFunc$lambda$1(androidx.compose.ui.graphics.colorspace.Rgb r8, double r9) {
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r8.eotfOrig
            float r1 = r8.min
            double r4 = (double) r1
            float r8 = r8.max
            double r6 = (double) r8
            r2 = r9
            double r8 = kotlin.ranges.RangesKt.coerceIn(r2, r4, r6)
            double r8 = r0.invoke(r8)
            return r8
    }

    private static final double oetfFunc$lambda$0(androidx.compose.ui.graphics.colorspace.Rgb r7, double r8) {
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r7.oetfOrig
            double r1 = r0.invoke(r8)
            float r8 = r7.min
            double r3 = (double) r8
            float r7 = r7.max
            double r5 = (double) r7
            double r7 = kotlin.ranges.RangesKt.coerceIn(r1, r3, r5)
            return r7
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L6a
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L12
            goto L6a
        L12:
            boolean r2 = super.equals(r5)
            if (r2 != 0) goto L19
            return r1
        L19:
            androidx.compose.ui.graphics.colorspace.Rgb r5 = (androidx.compose.ui.graphics.colorspace.Rgb) r5
            float r2 = r5.min
            float r3 = r4.min
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L26
            return r1
        L26:
            float r2 = r5.max
            float r3 = r4.max
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L31
            return r1
        L31:
            androidx.compose.ui.graphics.colorspace.WhitePoint r2 = r4.whitePoint
            androidx.compose.ui.graphics.colorspace.WhitePoint r3 = r5.whitePoint
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L3c
            return r1
        L3c:
            float[] r2 = r4.primaries
            float[] r3 = r5.primaries
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L47
            return r1
        L47:
            androidx.compose.ui.graphics.colorspace.TransferParameters r2 = r4.transferParameters
            if (r2 == 0) goto L52
            androidx.compose.ui.graphics.colorspace.TransferParameters r5 = r5.transferParameters
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            return r5
        L52:
            androidx.compose.ui.graphics.colorspace.TransferParameters r2 = r5.transferParameters
            if (r2 != 0) goto L57
            return r0
        L57:
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfOrig
            androidx.compose.ui.graphics.colorspace.DoubleFunction r2 = r5.oetfOrig
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L62
            goto L6a
        L62:
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfOrig
            androidx.compose.ui.graphics.colorspace.DoubleFunction r5 = r5.eotfOrig
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
        L6a:
            return r1
    }

    public final float[] fromLinear(float r3, float r4, float r5) {
            r2 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r3 = 2
            r0[r3] = r5
            float[] r3 = r2.fromLinear(r0)
            return r3
    }

    public final float[] fromLinear(float[] r5) {
            r4 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 0
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 1
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 2
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            return r5
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] fromXyz(float[] r5) {
            r4 = this;
            float[] r0 = r4.inverseTransform
            androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r5)
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 0
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 1
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.oetfFunc
            r1 = 2
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            return r5
    }

    public final kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> getEotf() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r0 = r1.eotf
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.DoubleFunction getEotfFunc$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r1.eotfFunc
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.DoubleFunction getEotfOrig$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r1.eotfOrig
            return r0
    }

    public final float[] getInverseTransform() {
            r2 = this;
            float[] r0 = r2.inverseTransform
            int r1 = r0.length
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final float[] getInverseTransform(float[] r8) {
            r7 = this;
            float[] r0 = r7.inverseTransform
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            float[] r8 = kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public final float[] getInverseTransform$ui_graphics_release() {
            r1 = this;
            float[] r0 = r1.inverseTransform
            return r0
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMaxValue(int r1) {
            r0 = this;
            float r1 = r0.max
            return r1
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMinValue(int r1) {
            r0 = this;
            float r1 = r0.min
            return r1
    }

    public final kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> getOetf() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r0 = r1.oetf
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.DoubleFunction getOetfFunc$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r1.oetfFunc
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.DoubleFunction getOetfOrig$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r1.oetfOrig
            return r0
    }

    public final float[] getPrimaries() {
            r2 = this;
            float[] r0 = r2.primaries
            int r1 = r0.length
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final float[] getPrimaries(float[] r8) {
            r7 = this;
            float[] r0 = r7.primaries
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            float[] r8 = kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public final float[] getPrimaries$ui_graphics_release() {
            r1 = this;
            float[] r0 = r1.primaries
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.TransferParameters getTransferParameters() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.TransferParameters r0 = r1.transferParameters
            return r0
    }

    public final float[] getTransform() {
            r2 = this;
            float[] r0 = r2.transform
            int r1 = r0.length
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final float[] getTransform(float[] r8) {
            r7 = this;
            float[] r0 = r7.transform
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            float[] r8 = kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public final float[] getTransform$ui_graphics_release() {
            r1 = this;
            float[] r0 = r1.transform
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getWhitePoint() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r1.whitePoint
            return r0
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public int hashCode() {
            r5 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.graphics.colorspace.WhitePoint r1 = r5.whitePoint
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float[] r1 = r5.primaries
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.min
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L22
            r1 = r4
            goto L26
        L22:
            int r1 = java.lang.Float.floatToIntBits(r1)
        L26:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.max
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L31
            r1 = r4
            goto L35
        L31:
            int r1 = java.lang.Float.floatToIntBits(r1)
        L35:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.colorspace.TransferParameters r1 = r5.transferParameters
            if (r1 == 0) goto L40
            int r4 = r1.hashCode()
        L40:
            int r0 = r0 + r4
            androidx.compose.ui.graphics.colorspace.TransferParameters r1 = r5.transferParameters
            if (r1 != 0) goto L57
            int r0 = r0 * 31
            androidx.compose.ui.graphics.colorspace.DoubleFunction r1 = r5.oetfOrig
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.colorspace.DoubleFunction r1 = r5.eotfOrig
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L57:
            return r0
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean isSrgb() {
            r1 = this;
            boolean r0 = r1.isSrgb
            return r0
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean isWideGamut() {
            r1 = this;
            boolean r0 = r1.isWideGamut
            return r0
    }

    public final float[] toLinear(float r3, float r4, float r5) {
            r2 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r3 = 2
            r0[r3] = r5
            float[] r3 = r2.toLinear(r0)
            return r3
    }

    public final float[] toLinear(float[] r5) {
            r4 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 0
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 1
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 2
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            return r5
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public long toXy$ui_graphics_release(float r5, float r6, float r7) {
            r4 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            double r1 = (double) r5
            double r0 = r0.invoke(r1)
            float r5 = (float) r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            double r1 = (double) r6
            double r0 = r0.invoke(r1)
            float r6 = (float) r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            double r1 = (double) r7
            double r0 = r0.invoke(r1)
            float r7 = (float) r0
            float[] r0 = r4.transform
            r1 = 0
            r1 = r0[r1]
            float r1 = r1 * r5
            r2 = 3
            r2 = r0[r2]
            float r2 = r2 * r6
            float r1 = r1 + r2
            r2 = 6
            r2 = r0[r2]
            float r2 = r2 * r7
            float r1 = r1 + r2
            r2 = 1
            r2 = r0[r2]
            float r2 = r2 * r5
            r5 = 4
            r5 = r0[r5]
            float r5 = r5 * r6
            float r2 = r2 + r5
            r5 = 7
            r5 = r0[r5]
            float r5 = r5 * r7
            float r2 = r2 + r5
            int r5 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r5
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r7
            r7 = 32
            long r5 = r5 << r7
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r5 = r5 | r0
            return r5
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] r5) {
            r4 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 0
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 1
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r4.eotfFunc
            r1 = 2
            r2 = r5[r1]
            double r2 = (double) r2
            double r2 = r0.invoke(r2)
            float r0 = (float) r2
            r5[r1] = r0
            float[] r0 = r4.transform
            float[] r5 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.mul3x3Float3(r0, r5)
            return r5
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float toZ$ui_graphics_release(float r4, float r5, float r6) {
            r3 = this;
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r3.eotfFunc
            double r1 = (double) r4
            double r0 = r0.invoke(r1)
            float r4 = (float) r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r3.eotfFunc
            double r1 = (double) r5
            double r0 = r0.invoke(r1)
            float r5 = (float) r0
            androidx.compose.ui.graphics.colorspace.DoubleFunction r0 = r3.eotfFunc
            double r1 = (double) r6
            double r0 = r0.invoke(r1)
            float r6 = (float) r0
            float[] r0 = r3.transform
            r1 = 2
            r1 = r0[r1]
            float r1 = r1 * r4
            r4 = 5
            r4 = r0[r4]
            float r4 = r4 * r5
            float r1 = r1 + r4
            r4 = 8
            r4 = r0[r4]
            float r4 = r4 * r6
            float r1 = r1 + r4
            return r1
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo4257xyzaToColorJlNiLsg$ui_graphics_release(float r5, float r6, float r7, float r8, androidx.compose.ui.graphics.colorspace.ColorSpace r9) {
            r4 = this;
            float[] r0 = r4.inverseTransform
            r1 = 0
            r1 = r0[r1]
            float r1 = r1 * r5
            r2 = 3
            r2 = r0[r2]
            float r2 = r2 * r6
            float r1 = r1 + r2
            r2 = 6
            r2 = r0[r2]
            float r2 = r2 * r7
            float r1 = r1 + r2
            r2 = 1
            r2 = r0[r2]
            float r2 = r2 * r5
            r3 = 4
            r3 = r0[r3]
            float r3 = r3 * r6
            float r2 = r2 + r3
            r3 = 7
            r3 = r0[r3]
            float r3 = r3 * r7
            float r2 = r2 + r3
            r3 = 2
            r3 = r0[r3]
            float r3 = r3 * r5
            r5 = 5
            r5 = r0[r5]
            float r5 = r5 * r6
            float r3 = r3 + r5
            r5 = 8
            r5 = r0[r5]
            float r5 = r5 * r7
            float r3 = r3 + r5
            androidx.compose.ui.graphics.colorspace.DoubleFunction r5 = r4.oetfFunc
            double r6 = (double) r1
            double r5 = r5.invoke(r6)
            float r5 = (float) r5
            androidx.compose.ui.graphics.colorspace.DoubleFunction r6 = r4.oetfFunc
            double r0 = (double) r2
            double r6 = r6.invoke(r0)
            float r6 = (float) r6
            androidx.compose.ui.graphics.colorspace.DoubleFunction r7 = r4.oetfFunc
            double r0 = (double) r3
            double r0 = r7.invoke(r0)
            float r7 = (float) r0
            long r5 = androidx.compose.ui.graphics.ColorKt.Color(r5, r6, r7, r8, r9)
            return r5
    }
}
