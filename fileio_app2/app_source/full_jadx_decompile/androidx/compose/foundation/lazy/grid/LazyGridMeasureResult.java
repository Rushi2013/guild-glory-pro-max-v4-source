package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasureResult.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BÊ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u00123\u0010\u0012\u001a/\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0013\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\u0006\u0010\u001f\u001a\u00020\b\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020\u0006\u0012\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0002\u0010$J\t\u0010[\u001a\u00020LH\u0096\u0001J\u000e\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u0006R\u0014\u0010\"\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00060(X\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010&R\u0011\u0010.\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00100\"\u0004\b2\u00103R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010&\"\u0004\b?\u0010@R\u0012\u0010A\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010&R\u0014\u0010#\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0014\u0010 \u001a\u00020!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER>\u0010\u0012\u001a/\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bH\u00100R\u0014\u0010\u001f\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u00100R'\u0010J\u001a\u0015\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L\u0018\u00010\u0013¢\u0006\u0002\bM8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010GR\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bO\u0010&R\u0014\u0010\u001e\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010&R\u0014\u0010\u001d\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010&R\u001a\u0010R\u001a\u00020S8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010\u001c\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010&R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0012\u0010Y\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006^"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "firstVisibleLine", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "firstVisibleLineScrollOffset", "", "canScrollForward", "", "consumedScroll", "", "measureResult", "remeasureNeeded", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "density", "Landroidx/compose/ui/unit/Density;", "slotsPerLine", "prefetchInfoRetriever", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "", "Lkotlin/Pair;", "Landroidx/compose/ui/unit/Constraints;", "visibleItemsInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "afterContentPadding", "mainAxisItemSpacing", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;IZFLandroidx/compose/ui/layout/MeasureResult;ZLkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/unit/Density;ILkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/Orientation;II)V", "getAfterContentPadding", "()I", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getAlignmentLines", "()Ljava/util/Map;", "beforeContentPadding", "getBeforeContentPadding", "canScrollBackward", "getCanScrollBackward", "()Z", "getCanScrollForward", "setCanScrollForward", "(Z)V", "getConsumedScroll", "()F", "setConsumedScroll", "(F)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFirstVisibleLine", "()Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "getFirstVisibleLineScrollOffset", "setFirstVisibleLineScrollOffset", "(I)V", "height", "getHeight", "getMainAxisItemSpacing", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getPrefetchInfoRetriever", "()Lkotlin/jvm/functions/Function1;", "getRemeasureNeeded", "getReverseLayout", "rulers", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "getRulers", "getSlotsPerLine", "getTotalItemsCount", "getViewportEndOffset", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", "getViewportSize-YbymL2g", "()J", "getViewportStartOffset", "getVisibleItemsInfo", "()Ljava/util/List;", "width", "getWidth", "placeChildren", "tryToApplyScrollWithoutRemeasure", "delta", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridMeasureResult implements androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo, androidx.compose.ui.layout.MeasureResult {
    public static final int $stable = 8;
    private final /* synthetic */ androidx.compose.ui.layout.MeasureResult $$delegate_0;
    private final int afterContentPadding;
    private boolean canScrollForward;
    private float consumedScroll;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine firstVisibleLine;
    private int firstVisibleLineScrollOffset;
    private final int mainAxisItemSpacing;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> prefetchInfoRetriever;
    private final boolean remeasureNeeded;
    private final boolean reverseLayout;
    private final int slotsPerLine;
    private final int totalItemsCount;
    private final int viewportEndOffset;
    private final int viewportStartOffset;
    private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> visibleItemsInfo;

    static {
            return
    }

    public LazyGridMeasureResult(androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r3, int r4, boolean r5, float r6, androidx.compose.ui.layout.MeasureResult r7, boolean r8, kotlinx.coroutines.CoroutineScope r9, androidx.compose.ui.unit.Density r10, int r11, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> r12, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r13, int r14, int r15, int r16, boolean r17, androidx.compose.foundation.gestures.Orientation r18, int r19, int r20) {
            r2 = this;
            r0 = r2
            r2.<init>()
            r1 = r3
            r0.firstVisibleLine = r1
            r1 = r4
            r0.firstVisibleLineScrollOffset = r1
            r1 = r5
            r0.canScrollForward = r1
            r1 = r6
            r0.consumedScroll = r1
            r1 = r8
            r0.remeasureNeeded = r1
            r1 = r9
            r0.coroutineScope = r1
            r1 = r10
            r0.density = r1
            r1 = r11
            r0.slotsPerLine = r1
            r1 = r12
            r0.prefetchInfoRetriever = r1
            r1 = r13
            r0.visibleItemsInfo = r1
            r1 = r14
            r0.viewportStartOffset = r1
            r1 = r15
            r0.viewportEndOffset = r1
            r1 = r16
            r0.totalItemsCount = r1
            r1 = r17
            r0.reverseLayout = r1
            r1 = r18
            r0.orientation = r1
            r1 = r19
            r0.afterContentPadding = r1
            r1 = r20
            r0.mainAxisItemSpacing = r1
            r1 = r7
            r0.$$delegate_0 = r1
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getAfterContentPadding() {
            r1 = this;
            int r0 = r1.afterContentPadding
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getAlignmentLines() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            java.util.Map r0 = r0.getAlignmentLines()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getBeforeContentPadding() {
            r1 = this;
            int r0 = r1.getViewportStartOffset()
            int r0 = -r0
            return r0
    }

    public final boolean getCanScrollBackward() {
            r2 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r0 = r2.firstVisibleLine
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.getIndex()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L11
            int r0 = r2.firstVisibleLineScrollOffset
            if (r0 == 0) goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final boolean getCanScrollForward() {
            r1 = this;
            boolean r0 = r1.canScrollForward
            return r0
    }

    public final float getConsumedScroll() {
            r1 = this;
            float r0 = r1.consumedScroll
            return r0
    }

    public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.coroutineScope
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine getFirstVisibleLine() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r0 = r1.firstVisibleLine
            return r0
    }

    public final int getFirstVisibleLineScrollOffset() {
            r1 = this;
            int r0 = r1.firstVisibleLineScrollOffset
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getHeight() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getMainAxisItemSpacing() {
            r1 = this;
            int r0 = r1.mainAxisItemSpacing
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Integer, java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> getPrefetchInfoRetriever() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Integer, java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> r0 = r1.prefetchInfoRetriever
            return r0
    }

    public final boolean getRemeasureNeeded() {
            r1 = this;
            boolean r0 = r1.remeasureNeeded
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public boolean getReverseLayout() {
            r1 = this;
            boolean r0 = r1.reverseLayout
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public kotlin.jvm.functions.Function1<androidx.compose.ui.layout.RulerScope, kotlin.Unit> getRulers() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            kotlin.jvm.functions.Function1 r0 = r0.getRulers()
            return r0
    }

    public final int getSlotsPerLine() {
            r1 = this;
            int r0 = r1.slotsPerLine
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getTotalItemsCount() {
            r1 = this;
            int r0 = r1.totalItemsCount
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getViewportEndOffset() {
            r1 = this;
            int r0 = r1.viewportEndOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    /* renamed from: getViewportSize-YbymL2g */
    public long mo821getViewportSizeYbymL2g() {
            r2 = this;
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public int getViewportStartOffset() {
            r1 = this;
            int r0 = r1.viewportStartOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
    public java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> getVisibleItemsInfo() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r0 = r1.visibleItemsInfo
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getWidth() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            int r0 = r0.getWidth()
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public void placeChildren() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            r0.placeChildren()
            return
    }

    public final void setCanScrollForward(boolean r1) {
            r0 = this;
            r0.canScrollForward = r1
            return
    }

    public final void setConsumedScroll(float r1) {
            r0 = this;
            r0.consumedScroll = r1
            return
    }

    public final void setFirstVisibleLineScrollOffset(int r1) {
            r0 = this;
            r0.firstVisibleLineScrollOffset = r1
            return
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int r6) {
            r5 = this;
            boolean r0 = r5.remeasureNeeded
            r1 = 0
            if (r0 != 0) goto Lbf
            java.util.List r0 = r5.getVisibleItemsInfo()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lbf
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r0 = r5.firstVisibleLine
            if (r0 == 0) goto Lbf
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r2 = r5.firstVisibleLineScrollOffset
            int r2 = r2 - r6
            if (r2 < 0) goto Lbf
            if (r2 >= r0) goto Lbf
            java.util.List r0 = r5.getVisibleItemsInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r0
            java.util.List r2 = r5.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r2 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r2
            boolean r3 = r0.getNonScrollableItem()
            if (r3 != 0) goto Lbf
            boolean r3 = r2.getNonScrollableItem()
            if (r3 == 0) goto L40
            goto Lbf
        L40:
            if (r6 >= 0) goto L74
            r3 = r0
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            androidx.compose.foundation.gestures.Orientation r4 = r5.getOrientation()
            int r3 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r3, r4)
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r3 = r3 + r0
            int r0 = r5.getViewportStartOffset()
            int r3 = r3 - r0
            r0 = r2
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r0
            androidx.compose.foundation.gestures.Orientation r4 = r5.getOrientation()
            int r0 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r0, r4)
            int r2 = r2.getMainAxisSizeWithSpacings()
            int r0 = r0 + r2
            int r2 = r5.getViewportEndOffset()
            int r0 = r0 - r2
            int r0 = java.lang.Math.min(r3, r0)
            int r2 = -r6
            if (r0 <= r2) goto Lbf
            goto L98
        L74:
            int r3 = r5.getViewportStartOffset()
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r0
            androidx.compose.foundation.gestures.Orientation r4 = r5.getOrientation()
            int r0 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r0, r4)
            int r3 = r3 - r0
            int r0 = r5.getViewportEndOffset()
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r2 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r2
            androidx.compose.foundation.gestures.Orientation r4 = r5.getOrientation()
            int r2 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r2, r4)
            int r0 = r0 - r2
            int r0 = java.lang.Math.min(r3, r0)
            if (r0 <= r6) goto Lbf
        L98:
            int r0 = r5.firstVisibleLineScrollOffset
            int r0 = r0 - r6
            r5.firstVisibleLineScrollOffset = r0
            java.util.List r0 = r5.getVisibleItemsInfo()
            int r2 = r0.size()
        La5:
            if (r1 >= r2) goto Lb3
            java.lang.Object r3 = r0.get(r1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r3 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r3
            r3.applyScrollDelta(r6)
            int r1 = r1 + 1
            goto La5
        Lb3:
            float r0 = (float) r6
            r5.consumedScroll = r0
            boolean r0 = r5.canScrollForward
            r1 = 1
            if (r0 != 0) goto Lbf
            if (r6 <= 0) goto Lbf
            r5.canScrollForward = r1
        Lbf:
            return r1
    }
}
