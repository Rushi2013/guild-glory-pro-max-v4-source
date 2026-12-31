package androidx.compose.foundation.lazy;
/* compiled from: LazyListMeasureResult.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u009d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0002\u0010\u001eJ\t\u0010W\u001a\u00020HH\u0096\u0001J\u0016\u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\bR\u0014\u0010\u001c\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00060\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010 R\u0011\u0010(\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010*\"\u0004\b,\u0010-R\u0019\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010 \"\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b?\u0010 R\u0014\u0010\u001d\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010 R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010*R\u0014\u0010\u0019\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010*R'\u0010E\u001a\u0015\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H\u0018\u00010F¢\u0006\u0002\bI8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bL\u00102R\u0014\u0010\u0018\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010 R\u0014\u0010\u0017\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010 R\u001a\u0010O\u001a\u00020P8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bQ\u0010/R\u0014\u0010\u0016\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010 R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0012\u0010U\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "firstVisibleItem", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "firstVisibleItemScrollOffset", "", "canScrollForward", "", "consumedScroll", "", "measureResult", "scrollBackAmount", "remeasureNeeded", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "density", "Landroidx/compose/ui/unit/Density;", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "visibleItemsInfo", "", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "afterContentPadding", "mainAxisItemSpacing", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;IZFLandroidx/compose/ui/layout/MeasureResult;FZLkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/unit/Density;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/Orientation;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAfterContentPadding", "()I", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getAlignmentLines", "()Ljava/util/Map;", "beforeContentPadding", "getBeforeContentPadding", "canScrollBackward", "getCanScrollBackward", "()Z", "getCanScrollForward", "setCanScrollForward", "(Z)V", "getChildConstraints-msEJaDk", "()J", "J", "getConsumedScroll", "()F", "setConsumedScroll", "(F)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFirstVisibleItem", "()Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "getFirstVisibleItemScrollOffset", "setFirstVisibleItemScrollOffset", "(I)V", "height", "getHeight", "getMainAxisItemSpacing", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getRemeasureNeeded", "getReverseLayout", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "getRulers", "()Lkotlin/jvm/functions/Function1;", "getScrollBackAmount", "getTotalItemsCount", "getViewportEndOffset", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", "getViewportSize-YbymL2g", "getViewportStartOffset", "getVisibleItemsInfo", "()Ljava/util/List;", "width", "getWidth", "placeChildren", "tryToApplyScrollWithoutRemeasure", "delta", "updateAnimations", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListMeasureResult implements androidx.compose.foundation.lazy.LazyListLayoutInfo, androidx.compose.ui.layout.MeasureResult {
    public static final int $stable = 8;
    private final /* synthetic */ androidx.compose.ui.layout.MeasureResult $$delegate_0;
    private final int afterContentPadding;
    private boolean canScrollForward;
    private final long childConstraints;
    private float consumedScroll;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.foundation.lazy.LazyListMeasuredItem firstVisibleItem;
    private int firstVisibleItemScrollOffset;
    private final int mainAxisItemSpacing;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final boolean remeasureNeeded;
    private final boolean reverseLayout;
    private final float scrollBackAmount;
    private final int totalItemsCount;
    private final int viewportEndOffset;
    private final int viewportStartOffset;
    private final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> visibleItemsInfo;

    static {
            return
    }

    private LazyListMeasureResult(androidx.compose.foundation.lazy.LazyListMeasuredItem r4, int r5, boolean r6, float r7, androidx.compose.ui.layout.MeasureResult r8, float r9, boolean r10, kotlinx.coroutines.CoroutineScope r11, androidx.compose.ui.unit.Density r12, long r13, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r15, int r16, int r17, int r18, boolean r19, androidx.compose.foundation.gestures.Orientation r20, int r21, int r22) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.firstVisibleItem = r1
            r1 = r5
            r0.firstVisibleItemScrollOffset = r1
            r1 = r6
            r0.canScrollForward = r1
            r1 = r7
            r0.consumedScroll = r1
            r1 = r9
            r0.scrollBackAmount = r1
            r1 = r10
            r0.remeasureNeeded = r1
            r1 = r11
            r0.coroutineScope = r1
            r1 = r12
            r0.density = r1
            r1 = r13
            r0.childConstraints = r1
            r1 = r15
            r0.visibleItemsInfo = r1
            r1 = r16
            r0.viewportStartOffset = r1
            r1 = r17
            r0.viewportEndOffset = r1
            r1 = r18
            r0.totalItemsCount = r1
            r1 = r19
            r0.reverseLayout = r1
            r1 = r20
            r0.orientation = r1
            r1 = r21
            r0.afterContentPadding = r1
            r1 = r22
            r0.mainAxisItemSpacing = r1
            r1 = r8
            r0.$$delegate_0 = r1
            return
    }

    public /* synthetic */ LazyListMeasureResult(androidx.compose.foundation.lazy.LazyListMeasuredItem r1, int r2, boolean r3, float r4, androidx.compose.ui.layout.MeasureResult r5, float r6, boolean r7, kotlinx.coroutines.CoroutineScope r8, androidx.compose.ui.unit.Density r9, long r10, java.util.List r12, int r13, int r14, int r15, boolean r16, androidx.compose.foundation.gestures.Orientation r17, int r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19)
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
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

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public int getBeforeContentPadding() {
            r1 = this;
            int r0 = r1.getViewportStartOffset()
            int r0 = -r0
            return r0
    }

    public final boolean getCanScrollBackward() {
            r2 = this;
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = r2.firstVisibleItem
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.getIndex()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L11
            int r0 = r2.firstVisibleItemScrollOffset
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

    /* renamed from: getChildConstraints-msEJaDk  reason: not valid java name */
    public final long m789getChildConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.childConstraints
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

    public final androidx.compose.foundation.lazy.LazyListMeasuredItem getFirstVisibleItem() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = r1.firstVisibleItem
            return r0
    }

    public final int getFirstVisibleItemScrollOffset() {
            r1 = this;
            int r0 = r1.firstVisibleItemScrollOffset
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getHeight() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public int getMainAxisItemSpacing() {
            r1 = this;
            int r0 = r1.mainAxisItemSpacing
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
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

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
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

    public final float getScrollBackAmount() {
            r1 = this;
            float r0 = r1.scrollBackAmount
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public int getTotalItemsCount() {
            r1 = this;
            int r0 = r1.totalItemsCount
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public int getViewportEndOffset() {
            r1 = this;
            int r0 = r1.viewportEndOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* renamed from: getViewportSize-YbymL2g */
    public long mo786getViewportSizeYbymL2g() {
            r2 = this;
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public int getViewportStartOffset() {
            r1 = this;
            int r0 = r1.viewportStartOffset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> getVisibleItemsInfo() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r0 = r1.visibleItemsInfo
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

    public final void setFirstVisibleItemScrollOffset(int r1) {
            r0 = this;
            r0.firstVisibleItemScrollOffset = r1
            return
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int r5, boolean r6) {
            r4 = this;
            boolean r0 = r4.remeasureNeeded
            r1 = 0
            if (r0 != 0) goto La4
            java.util.List r0 = r4.getVisibleItemsInfo()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La4
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = r4.firstVisibleItem
            if (r0 == 0) goto La4
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r2 = r4.firstVisibleItemScrollOffset
            int r2 = r2 - r5
            if (r2 < 0) goto La4
            if (r2 >= r0) goto La4
            java.util.List r0 = r4.getVisibleItemsInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r0
            java.util.List r2 = r4.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r2 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r2
            boolean r3 = r0.getNonScrollableItem()
            if (r3 != 0) goto La4
            boolean r3 = r2.getNonScrollableItem()
            if (r3 == 0) goto L3f
            goto La4
        L3f:
            if (r5 >= 0) goto L65
            int r3 = r0.getOffset()
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r3 = r3 + r0
            int r0 = r4.getViewportStartOffset()
            int r3 = r3 - r0
            int r0 = r2.getOffset()
            int r2 = r2.getMainAxisSizeWithSpacings()
            int r0 = r0 + r2
            int r2 = r4.getViewportEndOffset()
            int r0 = r0 - r2
            int r0 = java.lang.Math.min(r3, r0)
            int r2 = -r5
            if (r0 <= r2) goto La4
            goto L7d
        L65:
            int r3 = r4.getViewportStartOffset()
            int r0 = r0.getOffset()
            int r3 = r3 - r0
            int r0 = r4.getViewportEndOffset()
            int r2 = r2.getOffset()
            int r0 = r0 - r2
            int r0 = java.lang.Math.min(r3, r0)
            if (r0 <= r5) goto La4
        L7d:
            int r0 = r4.firstVisibleItemScrollOffset
            int r0 = r0 - r5
            r4.firstVisibleItemScrollOffset = r0
            java.util.List r0 = r4.getVisibleItemsInfo()
            int r2 = r0.size()
        L8a:
            if (r1 >= r2) goto L98
            java.lang.Object r3 = r0.get(r1)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r3 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r3
            r3.applyScrollDelta(r5, r6)
            int r1 = r1 + 1
            goto L8a
        L98:
            float r6 = (float) r5
            r4.consumedScroll = r6
            boolean r6 = r4.canScrollForward
            r1 = 1
            if (r6 != 0) goto La4
            if (r5 <= 0) goto La4
            r4.canScrollForward = r1
        La4:
            return r1
    }
}
