package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001cJ'\u0010F\u001a\u00020A*\u00020\b2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u0012\u0010@\u001a\u00020\u000e*\u00020\b2\u0006\u0010G\u001a\u00020\u0006R\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u000b\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0019\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010(R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u000e*\u00020A8Æ\u0002¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010-\u001a\u00020\u0006*\u00020A8Æ\u0002¢\u0006\u0006\u001a\u0004\bD\u0010E\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006K"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "", "", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "", "measureScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "mainAxisAvailableSize", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "beforeContentPadding", "afterContentPadding", "reverseLayout", "mainAxisSpacing", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZLandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJIIZILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAfterContentPadding", "()I", "getBeforeContentPadding", "getConstraints-msEJaDk", "()J", "J", "getContentOffset-nOcc-ac", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "()Z", "getItemProvider", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "laneCount", "getLaneCount", "laneInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "getLaneInfo", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "getMainAxisAvailableSize", "getMainAxisSpacing", "getMeasureScope", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "getMeasuredItemProvider", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "getPinnedItems", "()Ljava/util/List;", "getResolvedSlots", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "getReverseLayout", "getState", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "isFullSpan", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "isFullSpan-SZVOQXA", "(J)Z", "getLaneInfo-SZVOQXA", "(J)I", "getSpanRange", "itemIndex", "lane", "getSpanRange-lOCCd4c", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;II)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasureContext {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final int beforeContentPadding;
    private final long constraints;
    private final long contentOffset;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.ui.graphics.GraphicsContext graphicsContext;
    private final boolean isVertical;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider itemProvider;
    private final int laneCount;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo laneInfo;
    private final int mainAxisAvailableSize;
    private final int mainAxisSpacing;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope measureScope;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider measuredItemProvider;
    private final java.util.List<java.lang.Integer> pinnedItems;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots resolvedSlots;
    private final boolean reverseLayout;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState state;

    static {
            return
    }

    private LazyStaggeredGridMeasureContext(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r9, java.util.List<java.lang.Integer> r10, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r11, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r12, long r13, boolean r15, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r16, int r17, long r18, int r20, int r21, boolean r22, int r23, kotlinx.coroutines.CoroutineScope r24, androidx.compose.ui.graphics.GraphicsContext r25) {
            r8 = this;
            r0 = r8
            r8.<init>()
            r1 = r9
            r0.state = r1
            r2 = r10
            r0.pinnedItems = r2
            r2 = r11
            r0.itemProvider = r2
            r3 = r12
            r0.resolvedSlots = r3
            r4 = r13
            r0.constraints = r4
            r4 = r15
            r0.isVertical = r4
            r5 = r16
            r0.measureScope = r5
            r6 = r17
            r0.mainAxisAvailableSize = r6
            r6 = r18
            r0.contentOffset = r6
            r6 = r20
            r0.beforeContentPadding = r6
            r6 = r21
            r0.afterContentPadding = r6
            r6 = r22
            r0.reverseLayout = r6
            r6 = r23
            r0.mainAxisSpacing = r6
            r6 = r24
            r0.coroutineScope = r6
            r6 = r25
            r0.graphicsContext = r6
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext$measuredItemProvider$1 r6 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext$measuredItemProvider$1
            r17 = r6
            r18 = r8
            r19 = r15
            r20 = r11
            r21 = r16
            r22 = r12
            r17.<init>(r18, r19, r20, r21, r22)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider) r6
            r0.measuredItemProvider = r6
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r1 = r9.getLaneInfo$foundation_release()
            r0.laneInfo = r1
            int[] r1 = r12.getSizes()
            int r1 = r1.length
            r0.laneCount = r1
            return
    }

    public /* synthetic */ LazyStaggeredGridMeasureContext(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1, java.util.List r2, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r3, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r4, long r5, boolean r7, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r8, int r9, long r10, int r12, int r13, boolean r14, int r15, kotlinx.coroutines.CoroutineScope r16, androidx.compose.ui.graphics.GraphicsContext r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17)
            return
    }

    public final int getAfterContentPadding() {
            r1 = this;
            int r0 = r1.afterContentPadding
            return r0
    }

    public final int getBeforeContentPadding() {
            r1 = this;
            int r0 = r1.beforeContentPadding
            return r0
    }

    /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
    public final long m884getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    /* renamed from: getContentOffset-nOcc-ac  reason: not valid java name */
    public final long m885getContentOffsetnOccac() {
            r2 = this;
            long r0 = r2.contentOffset
            return r0
    }

    public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.coroutineScope
            return r0
    }

    public final androidx.compose.ui.graphics.GraphicsContext getGraphicsContext() {
            r1 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r1.graphicsContext
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider getItemProvider() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r1.itemProvider
            return r0
    }

    public final int getLaneCount() {
            r1 = this;
            int r0 = r1.laneCount
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo getLaneInfo() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r1.laneInfo
            return r0
    }

    /* renamed from: getLaneInfo-SZVOQXA  reason: not valid java name */
    public final int m886getLaneInfoSZVOQXA(long r3) {
            r2 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = 32
            long r3 = r3 >> r1
            int r3 = (int) r3
            int r0 = r0 - r3
            r4 = 1
            if (r0 == r4) goto L10
            r3 = -2
        L10:
            return r3
    }

    public final int getMainAxisAvailableSize() {
            r1 = this;
            int r0 = r1.mainAxisAvailableSize
            return r0
    }

    public final int getMainAxisSpacing() {
            r1 = this;
            int r0 = r1.mainAxisSpacing
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope getMeasureScope() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0 = r1.measureScope
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider getMeasuredItemProvider() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r0 = r1.measuredItemProvider
            return r0
    }

    public final java.util.List<java.lang.Integer> getPinnedItems() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.pinnedItems
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots getResolvedSlots() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r1.resolvedSlots
            return r0
    }

    public final boolean getReverseLayout() {
            r1 = this;
            boolean r0 = r1.reverseLayout
            return r0
    }

    /* renamed from: getSpanRange-lOCCd4c  reason: not valid java name */
    public final long m887getSpanRangelOCCd4c(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r1, int r2, int r3) {
            r0 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r1 = r1.getSpanProvider()
            boolean r1 = r1.isFullSpan(r2)
            if (r1 == 0) goto Ld
            int r2 = r0.laneCount
            goto Le
        Ld:
            r2 = 1
        Le:
            if (r1 == 0) goto L11
            r3 = 0
        L11:
            long r1 = androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m902constructorimpl(r3, r2)
            return r1
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState getState() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r1.state
            return r0
    }

    public final boolean isFullSpan(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r1, int r2) {
            r0 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r1 = r1.getSpanProvider()
            boolean r1 = r1.isFullSpan(r2)
            return r1
    }

    /* renamed from: isFullSpan-SZVOQXA  reason: not valid java name */
    public final boolean m888isFullSpanSZVOQXA(long r3) {
            r2 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = 32
            long r3 = r3 >> r1
            int r3 = (int) r3
            int r0 = r0 - r3
            r3 = 1
            if (r0 == r3) goto L10
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }
}
