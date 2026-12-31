package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasureResult.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0014\u0012\u0006\u0010\u001c\u001a\u00020\u0014\u0012\u0006\u0010\u001d\u001a\u00020\u0014\u0012\u0006\u0010\u001e\u001a\u00020\u0014\u0012\u0006\u0010\u001f\u001a\u00020 ¢\u0006\u0002\u0010!J\t\u0010\\\u001a\u00020JH\u0096\u0001J\u000e\u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u0014R\u0014\u0010\u001d\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00140%X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010\u001c\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010,\"\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00109\"\u0004\b;\u0010<R\u0012\u0010=\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010#R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010,R\u0014\u0010\u001e\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010#R\u0011\u0010\b\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020CX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bF\u0010,R'\u0010G\u001a\u0015\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J\u0018\u00010H¢\u0006\u0002\bK8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010#R\u0014\u0010\u001b\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010#R\u001c\u0010\u0018\u001a\u00020\u0019X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010V\u001a\u0004\bT\u0010UR\u0014\u0010\u001a\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010#R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0012\u0010Z\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "firstVisibleItemIndices", "", "firstVisibleItemScrollOffsets", "consumedScroll", "", "measureResult", "canScrollForward", "", "isVertical", "remeasureNeeded", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "spanProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "density", "Landroidx/compose/ui/unit/Density;", "totalItemsCount", "", "visibleItemsInfo", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", "viewportStartOffset", "viewportEndOffset", "beforeContentPadding", "afterContentPadding", "mainAxisItemSpacing", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "([I[IFLandroidx/compose/ui/layout/MeasureResult;ZZZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;Landroidx/compose/ui/unit/Density;ILjava/util/List;JIIIIILkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAfterContentPadding", "()I", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getAlignmentLines", "()Ljava/util/Map;", "getBeforeContentPadding", "canScrollBackward", "getCanScrollBackward", "()Z", "getCanScrollForward", "setCanScrollForward", "(Z)V", "getConsumedScroll", "()F", "setConsumedScroll", "(F)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFirstVisibleItemIndices", "()[I", "getFirstVisibleItemScrollOffsets", "setFirstVisibleItemScrollOffsets", "([I)V", "height", "getHeight", "getMainAxisItemSpacing", "getMeasureResult", "()Landroidx/compose/ui/layout/MeasureResult;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getRemeasureNeeded", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "getRulers", "()Lkotlin/jvm/functions/Function1;", "getSlots", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "getSpanProvider", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "getTotalItemsCount", "getViewportEndOffset", "getViewportSize-YbymL2g", "()J", "J", "getViewportStartOffset", "getVisibleItemsInfo", "()Ljava/util/List;", "width", "getWidth", "placeChildren", "tryToApplyScrollWithoutRemeasure", "delta", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasureResult implements androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo, androidx.compose.ui.layout.MeasureResult {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final int beforeContentPadding;
    private boolean canScrollForward;
    private float consumedScroll;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.ui.unit.Density density;
    private final int[] firstVisibleItemIndices;
    private int[] firstVisibleItemScrollOffsets;
    private final boolean isVertical;
    private final int mainAxisItemSpacing;
    private final androidx.compose.ui.layout.MeasureResult measureResult;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final boolean remeasureNeeded;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots slots;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider spanProvider;
    private final int totalItemsCount;
    private final int viewportEndOffset;
    private final long viewportSize;
    private final int viewportStartOffset;
    private final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> visibleItemsInfo;

    static {
            return
    }

    private LazyStaggeredGridMeasureResult(int[] r5, int[] r6, float r7, androidx.compose.ui.layout.MeasureResult r8, boolean r9, boolean r10, boolean r11, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r12, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r13, androidx.compose.ui.unit.Density r14, int r15, java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r16, long r17, int r19, int r20, int r21, int r22, int r23, kotlinx.coroutines.CoroutineScope r24) {
            r4 = this;
            r0 = r4
            r1 = r10
            r4.<init>()
            r2 = r5
            r0.firstVisibleItemIndices = r2
            r2 = r6
            r0.firstVisibleItemScrollOffsets = r2
            r2 = r7
            r0.consumedScroll = r2
            r2 = r8
            r0.measureResult = r2
            r2 = r9
            r0.canScrollForward = r2
            r0.isVertical = r1
            r2 = r11
            r0.remeasureNeeded = r2
            r2 = r12
            r0.slots = r2
            r2 = r13
            r0.spanProvider = r2
            r2 = r14
            r0.density = r2
            r2 = r15
            r0.totalItemsCount = r2
            r2 = r16
            r0.visibleItemsInfo = r2
            r2 = r17
            r0.viewportSize = r2
            r2 = r19
            r0.viewportStartOffset = r2
            r2 = r20
            r0.viewportEndOffset = r2
            r2 = r21
            r0.beforeContentPadding = r2
            r2 = r22
            r0.afterContentPadding = r2
            r2 = r23
            r0.mainAxisItemSpacing = r2
            r2 = r24
            r0.coroutineScope = r2
            if (r1 == 0) goto L4a
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L4c
        L4a:
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L4c:
            r0.orientation = r1
            return
    }

    public /* synthetic */ LazyStaggeredGridMeasureResult(int[] r1, int[] r2, float r3, androidx.compose.ui.layout.MeasureResult r4, boolean r5, boolean r6, boolean r7, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r8, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r9, androidx.compose.ui.unit.Density r10, int r11, java.util.List r12, long r13, int r15, int r16, int r17, int r18, int r19, kotlinx.coroutines.CoroutineScope r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            return
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getAfterContentPadding() {
            r1 = this;
            int r0 = r1.afterContentPadding
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getAlignmentLines() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
            java.util.Map r0 = r0.getAlignmentLines()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getBeforeContentPadding() {
            r1 = this;
            int r0 = r1.beforeContentPadding
            return r0
    }

    public final boolean getCanScrollBackward() {
            r2 = this;
            int[] r0 = r2.firstVisibleItemIndices
            r1 = 0
            r0 = r0[r1]
            if (r0 != 0) goto Ld
            int[] r0 = r2.firstVisibleItemScrollOffsets
            r0 = r0[r1]
            if (r0 <= 0) goto Le
        Ld:
            r1 = 1
        Le:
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

    public final int[] getFirstVisibleItemIndices() {
            r1 = this;
            int[] r0 = r1.firstVisibleItemIndices
            return r0
    }

    public final int[] getFirstVisibleItemScrollOffsets() {
            r1 = this;
            int[] r0 = r1.firstVisibleItemScrollOffsets
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getHeight() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getMainAxisItemSpacing() {
            r1 = this;
            int r0 = r1.mainAxisItemSpacing
            return r0
    }

    public final androidx.compose.ui.layout.MeasureResult getMeasureResult() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final boolean getRemeasureNeeded() {
            r1 = this;
            boolean r0 = r1.remeasureNeeded
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public kotlin.jvm.functions.Function1<androidx.compose.ui.layout.RulerScope, kotlin.Unit> getRulers() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
            kotlin.jvm.functions.Function1 r0 = r0.getRulers()
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots getSlots() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r1.slots
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider getSpanProvider() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r0 = r1.spanProvider
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getTotalItemsCount() {
            r1 = this;
            int r0 = r1.totalItemsCount
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getViewportEndOffset() {
            r1 = this;
            int r0 = r1.viewportEndOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* renamed from: getViewportSize-YbymL2g */
    public long mo883getViewportSizeYbymL2g() {
            r2 = this;
            long r0 = r2.viewportSize
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public int getViewportStartOffset() {
            r1 = this;
            int r0 = r1.viewportStartOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> getVisibleItemsInfo() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r0 = r1.visibleItemsInfo
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getWidth() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
            int r0 = r0.getWidth()
            return r0
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public void placeChildren() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.measureResult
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

    public final void setFirstVisibleItemScrollOffsets(int[] r1) {
            r0 = this;
            r0.firstVisibleItemScrollOffsets = r1
            return
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int r10) {
            r9 = this;
            boolean r0 = r9.remeasureNeeded
            r1 = 0
            if (r0 != 0) goto Le4
            java.util.List r0 = r9.getVisibleItemsInfo()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le4
            int[] r0 = r9.firstVisibleItemIndices
            int r0 = r0.length
            if (r0 != 0) goto L16
            goto Le4
        L16:
            int[] r0 = r9.firstVisibleItemScrollOffsets
            int r0 = r0.length
            if (r0 != 0) goto L1d
            goto Le4
        L1d:
            int r0 = r9.getViewportEndOffset()
            int r2 = r9.getAfterContentPadding()
            int r0 = r0 - r2
            java.util.List r2 = r9.getVisibleItemsInfo()
            int r3 = r2.size()
            r4 = r1
        L2f:
            r5 = 1
            if (r4 >= r3) goto Lae
            java.lang.Object r6 = r2.get(r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r6
            boolean r7 = r6.getNonScrollableItem()
            if (r7 != 0) goto Lad
            int r7 = r6.getMainAxisOffset()
            if (r7 > 0) goto L46
            r7 = r5
            goto L47
        L46:
            r7 = r1
        L47:
            int r8 = r6.getMainAxisOffset()
            int r8 = r8 + r10
            if (r8 > 0) goto L4f
            goto L50
        L4f:
            r5 = r1
        L50:
            if (r7 == r5) goto L53
            goto Lad
        L53:
            int r5 = r6.getMainAxisOffset()
            int r7 = r9.getViewportStartOffset()
            if (r5 > r7) goto L7e
            if (r10 >= 0) goto L71
            int r5 = r6.getMainAxisOffset()
            int r7 = r6.getMainAxisSizeWithSpacings()
            int r5 = r5 + r7
            int r7 = r9.getViewportStartOffset()
            int r5 = r5 - r7
            int r7 = -r10
            if (r5 <= r7) goto L7d
            goto L7e
        L71:
            int r5 = r9.getViewportStartOffset()
            int r7 = r6.getMainAxisOffset()
            int r5 = r5 - r7
            if (r5 <= r10) goto L7d
            goto L7e
        L7d:
            return r1
        L7e:
            int r5 = r6.getMainAxisOffset()
            int r7 = r6.getMainAxisSizeWithSpacings()
            int r5 = r5 + r7
            if (r5 < r0) goto Laa
            if (r10 >= 0) goto L9d
            int r5 = r6.getMainAxisOffset()
            int r6 = r6.getMainAxisSizeWithSpacings()
            int r5 = r5 + r6
            int r6 = r9.getViewportEndOffset()
            int r5 = r5 - r6
            int r6 = -r10
            if (r5 <= r6) goto La9
            goto Laa
        L9d:
            int r5 = r9.getViewportEndOffset()
            int r6 = r6.getMainAxisOffset()
            int r5 = r5 - r6
            if (r5 <= r10) goto La9
            goto Laa
        La9:
            return r1
        Laa:
            int r4 = r4 + 1
            goto L2f
        Lad:
            return r1
        Lae:
            int[] r0 = r9.firstVisibleItemScrollOffsets
            int r0 = r0.length
            int[] r2 = new int[r0]
            r3 = r1
        Lb4:
            if (r3 >= r0) goto Lc0
            int[] r4 = r9.firstVisibleItemScrollOffsets
            r4 = r4[r3]
            int r4 = r4 - r10
            r2[r3] = r4
            int r3 = r3 + 1
            goto Lb4
        Lc0:
            r9.firstVisibleItemScrollOffsets = r2
            java.util.List r0 = r9.getVisibleItemsInfo()
            int r2 = r0.size()
        Lca:
            if (r1 >= r2) goto Ld8
            java.lang.Object r3 = r0.get(r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r3 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r3
            r3.applyScrollDelta(r10)
            int r1 = r1 + 1
            goto Lca
        Ld8:
            float r0 = (float) r10
            r9.consumedScroll = r0
            boolean r0 = r9.canScrollForward
            if (r0 != 0) goto Le3
            if (r10 <= 0) goto Le3
            r9.canScrollForward = r5
        Le3:
            return r5
        Le4:
            return r1
    }
}
