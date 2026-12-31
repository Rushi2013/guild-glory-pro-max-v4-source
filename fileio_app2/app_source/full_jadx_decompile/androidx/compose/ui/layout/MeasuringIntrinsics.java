package androidx.compose.ui.layout;
/* compiled from: LayoutModifier.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004J&\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004J&\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004J&\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics;", "", "()V", "maxHeight", "", "modifier", "Landroidx/compose/ui/layout/LayoutModifier;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "intrinsicMeasurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "w", "maxWidth", "h", "minHeight", "minWidth", "DefaultIntrinsicMeasurable", "EmptyPlaceable", "IntrinsicMinMax", "IntrinsicWidthHeight", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MeasuringIntrinsics {
    public static final androidx.compose.ui.layout.MeasuringIntrinsics INSTANCE = null;

    /* compiled from: LayoutModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "minMax", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "widthHeight", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;)V", "getMeasurable", "()Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getMinMax", "()Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "parentData", "", "getParentData", "()Ljava/lang/Object;", "getWidthHeight", "()Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "maxIntrinsicHeight", "", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class DefaultIntrinsicMeasurable implements androidx.compose.ui.layout.Measurable {
        private final androidx.compose.ui.layout.IntrinsicMeasurable measurable;
        private final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax minMax;
        private final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight widthHeight;

        public DefaultIntrinsicMeasurable(androidx.compose.ui.layout.IntrinsicMeasurable r1, androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax r2, androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight r3) {
                r0 = this;
                r0.<init>()
                r0.measurable = r1
                r0.minMax = r2
                r0.widthHeight = r3
                return
        }

        public final androidx.compose.ui.layout.IntrinsicMeasurable getMeasurable() {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                return r0
        }

        public final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax getMinMax() {
                r1 = this;
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = r1.minMax
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public java.lang.Object getParentData() {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                java.lang.Object r0 = r0.getParentData()
                return r0
        }

        public final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight getWidthHeight() {
                r1 = this;
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r0 = r1.widthHeight
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicHeight(int r2) {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                int r2 = r0.maxIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicWidth(int r2) {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                int r2 = r0.maxIntrinsicWidth(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r4) {
                r3 = this;
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r0 = r3.widthHeight
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Width
                r2 = 32767(0x7fff, float:4.5916E-41)
                if (r0 != r1) goto L35
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = r3.minMax
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max
                if (r0 != r1) goto L19
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
                int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
                int r0 = r0.maxIntrinsicWidth(r1)
                goto L23
            L19:
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
                int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
                int r0 = r0.minIntrinsicWidth(r1)
            L23:
                boolean r1 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r4)
                if (r1 == 0) goto L2d
                int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            L2d:
                androidx.compose.ui.layout.MeasuringIntrinsics$EmptyPlaceable r4 = new androidx.compose.ui.layout.MeasuringIntrinsics$EmptyPlaceable
                r4.<init>(r0, r2)
                androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
                return r4
            L35:
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = r3.minMax
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max
                if (r0 != r1) goto L46
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
                int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
                int r0 = r0.maxIntrinsicHeight(r1)
                goto L50
            L46:
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
                int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
                int r0 = r0.minIntrinsicHeight(r1)
            L50:
                boolean r1 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r4)
                if (r1 == 0) goto L5a
                int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            L5a:
                androidx.compose.ui.layout.MeasuringIntrinsics$EmptyPlaceable r4 = new androidx.compose.ui.layout.MeasuringIntrinsics$EmptyPlaceable
                r4.<init>(r2, r0)
                androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
                return r4
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicHeight(int r2) {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                int r2 = r0.minIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicWidth(int r2) {
                r1 = this;
                androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
                int r2 = r0.minIntrinsicWidth(r2)
                return r2
        }
    }

    /* compiled from: LayoutModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002J=\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0019\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0014ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$EmptyPlaceable;", "Landroidx/compose/ui/layout/Placeable;", "width", "", "height", "(II)V", "get", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "placeAt", "", "position", "Landroidx/compose/ui/unit/IntOffset;", "zIndex", "", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class EmptyPlaceable extends androidx.compose.ui.layout.Placeable {
        public EmptyPlaceable(int r1, int r2) {
                r0 = this;
                r0.<init>()
                long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r2)
                r0.m5237setMeasuredSizeozmzZPI(r1)
                return
        }

        @Override // androidx.compose.ui.layout.Measured
        public int get(androidx.compose.ui.layout.AlignmentLine r1) {
                r0 = this;
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                return r1
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* renamed from: placeAt-f8xVGno */
        protected void mo5176placeAtf8xVGno(long r1, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r4) {
                r0 = this;
                return
        }
    }

    /* compiled from: LayoutModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private enum IntrinsicMinMax extends java.lang.Enum<androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax> {
        private static final /* synthetic */ androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax[] $VALUES = null;
        public static final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax Max = null;
        public static final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax Min = null;

        private static final /* synthetic */ androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax[] $values() {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Min
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax[] r0 = new androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax
                java.lang.String r1 = "Min"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Min = r0
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax
                java.lang.String r1 = "Max"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max = r0
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax[] r0 = $values()
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.$VALUES = r0
                return
        }

        IntrinsicMinMax(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax> r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = (androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax) r1
                return r1
        }

        public static androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax[] values() {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax[] r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax[] r0 = (androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax[]) r0
                return r0
        }
    }

    /* compiled from: LayoutModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private enum IntrinsicWidthHeight extends java.lang.Enum<androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight> {
        private static final /* synthetic */ androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight[] $VALUES = null;
        public static final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight Height = null;
        public static final androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight Width = null;

        private static final /* synthetic */ androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight[] $values() {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Width
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Height
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight[] r0 = new androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight
                java.lang.String r1 = "Width"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Width = r0
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight
                java.lang.String r1 = "Height"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Height = r0
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight[] r0 = $values()
                androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.$VALUES = r0
                return
        }

        IntrinsicWidthHeight(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight> r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r1 = (androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight) r1
                return r1
        }

        public static androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight[] values() {
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight[] r0 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight[] r0 = (androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight[]) r0
                return r0
        }
    }

    static {
            androidx.compose.ui.layout.MeasuringIntrinsics r0 = new androidx.compose.ui.layout.MeasuringIntrinsics
            r0.<init>()
            androidx.compose.ui.layout.MeasuringIntrinsics.INSTANCE = r0
            return
    }

    private MeasuringIntrinsics() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int maxHeight(androidx.compose.ui.layout.LayoutModifier r10, androidx.compose.ui.layout.IntrinsicMeasureScope r11, androidx.compose.ui.layout.IntrinsicMeasurable r12, int r13) {
            r9 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r2 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Height
            r0.<init>(r12, r1, r2)
            r7 = 13
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r4 = r13
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            r1.<init>(r11, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            androidx.compose.ui.layout.MeasureResult r10 = r10.mo64measure3p2s80s(r1, r0, r12)
            int r10 = r10.getHeight()
            return r10
    }

    public final int maxWidth(androidx.compose.ui.layout.LayoutModifier r10, androidx.compose.ui.layout.IntrinsicMeasureScope r11, androidx.compose.ui.layout.IntrinsicMeasurable r12, int r13) {
            r9 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Max
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r2 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Width
            r0.<init>(r12, r1, r2)
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = r13
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            r1.<init>(r11, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            androidx.compose.ui.layout.MeasureResult r10 = r10.mo64measure3p2s80s(r1, r0, r12)
            int r10 = r10.getWidth()
            return r10
    }

    public final int minHeight(androidx.compose.ui.layout.LayoutModifier r10, androidx.compose.ui.layout.IntrinsicMeasureScope r11, androidx.compose.ui.layout.IntrinsicMeasurable r12, int r13) {
            r9 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Min
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r2 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Height
            r0.<init>(r12, r1, r2)
            r7 = 13
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r4 = r13
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            r1.<init>(r11, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            androidx.compose.ui.layout.MeasureResult r10 = r10.mo64measure3p2s80s(r1, r0, r12)
            int r10 = r10.getHeight()
            return r10
    }

    public final int minWidth(androidx.compose.ui.layout.LayoutModifier r10, androidx.compose.ui.layout.IntrinsicMeasureScope r11, androidx.compose.ui.layout.IntrinsicMeasurable r12, int r13) {
            r9 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable r0 = new androidx.compose.ui.layout.MeasuringIntrinsics$DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicMinMax r1 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicMinMax.Min
            androidx.compose.ui.layout.MeasuringIntrinsics$IntrinsicWidthHeight r2 = androidx.compose.ui.layout.MeasuringIntrinsics.IntrinsicWidthHeight.Width
            r0.<init>(r12, r1, r2)
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = r13
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            r1.<init>(r11, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            androidx.compose.ui.layout.MeasureResult r10 = r10.mo64measure3p2s80s(r1, r0, r12)
            int r10 = r10.getWidth()
            return r10
    }
}
