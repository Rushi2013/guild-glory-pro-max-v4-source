package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b\u001a5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\n0\u000e¢\u0006\u0002\b\u000fH\u0083\b¢\u0006\u0002\u0010\u0010\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0001H\u0083\b\u001a;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001dH\u0002¢\u0006\u0002\u0010$\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\u00142\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a7\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\b\b\u0002\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\b\u001a\u001c\u0010+\u001a\u00020\u0003*\u00020\u00142\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002\u001a+\u0010.\u001a\u00020\u0005*\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\f\u00102\u001a\u00020\u0003*\u00020 H\u0002\u001a2\u00103\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b¢\u0006\u0002\u00104\u001a\u0016\u00105\u001a\u00020\u0003*\u00020 2\b\b\u0002\u00106\u001a\u00020\u0003H\u0000\u001a\u001e\u00107\u001a\u00020\u0003*\u00020 2\u0006\u00108\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a,\u0010;\u001a\u00020<*\u00020\u00142\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0001H\u0003\u001a\u008c\u0001\u0010A\u001a\u00020<*\u00020\f2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001ø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a\u0014\u0010Y\u001a\u00020\u0005*\u00020 2\u0006\u0010Z\u001a\u00020\u0003H\u0002\u001a!\u0010[\u001a\u00020 *\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, d2 = {"DebugLoggingEnabled", "", "Unset", "", "debugLog", "", "message", "Lkotlin/Function0;", "", "withDebugLogging", "T", "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "calculateExtraItems", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "filter", "Lkotlin/ParameterName;", "name", "itemIndex", "beforeVisibleBounds", "calculateVisibleItems", "measuredItems", "", "Lkotlin/collections/ArrayDeque;", "itemScrollOffsets", "", "mainAxisLayoutSize", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "debugRender", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "ensureIndicesInRange", "indices", "itemCount", "fastForEach", "reverse", "action", "findPreviousItemIndex", "item", "lane", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "indexOfMaxValue", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMinValue", "minBound", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "initialScrollDelta", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "measureStaggeredGrid", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "measureStaggeredGrid-XtK8cYQ", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "offsetBy", "delta", "transform", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    private static final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> calculateExtraItems(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r8, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem, kotlin.Unit> r9, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r10, boolean r11) {
            java.util.List r0 = r8.getPinnedItems()
            r1 = 0
            r2 = 0
            if (r11 == 0) goto L50
            int r11 = r0.size()
            int r11 = r11 + (-1)
            if (r11 < 0) goto L93
        L10:
            int r3 = r11 + (-1)
            java.lang.Object r11 = r0.get(r11)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
            java.lang.Object r4 = r10.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L4b
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r4 = r8.getItemProvider()
            long r4 = r8.m887getSpanRangelOCCd4c(r4, r11, r1)
            if (r2 != 0) goto L3d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
        L3d:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r6 = r8.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r11 = r6.m896getAndMeasurejy6DScQ(r11, r4)
            r9.invoke(r11)
            r2.add(r11)
        L4b:
            if (r3 >= 0) goto L4e
            goto L93
        L4e:
            r11 = r3
            goto L10
        L50:
            int r11 = r0.size()
            r3 = r1
        L55:
            if (r3 >= r11) goto L93
            java.lang.Object r4 = r0.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object r5 = r10.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L90
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r5 = r8.getItemProvider()
            long r5 = r8.m887getSpanRangelOCCd4c(r5, r4, r1)
            if (r2 != 0) goto L82
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
        L82:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r7 = r8.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r4 = r7.m896getAndMeasurejy6DScQ(r4, r5)
            r9.invoke(r4)
            r2.add(r4)
        L90:
            int r3 = r3 + 1
            goto L55
        L93:
            if (r2 != 0) goto L99
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L99:
            return r2
    }

    private static final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> calculateVisibleItems(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r9, kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem>[] r10, int[] r11, int r12) {
            int r0 = r10.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto L10
            r4 = r10[r2]
            int r4 = r4.size()
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        L10:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
        L15:
            int r2 = r10.length
            r3 = r1
        L17:
            if (r3 >= r2) goto L90
            r4 = r10[r3]
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L8d
            int r2 = r10.length
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = -1
            r5 = r1
            r6 = r3
        L2a:
            if (r5 >= r2) goto L43
            r7 = r10[r5]
            java.lang.Object r7 = r7.firstOrNull()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r7 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r7
            if (r7 == 0) goto L3b
            int r7 = r7.getIndex()
            goto L3c
        L3b:
            r7 = r3
        L3c:
            if (r6 <= r7) goto L40
            r4 = r5
            r6 = r7
        L40:
            int r5 = r5 + 1
            goto L2a
        L43:
            r2 = r10[r4]
            java.lang.Object r2 = r2.removeFirst()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r2
            int r3 = r2.getLane()
            if (r3 == r4) goto L52
            goto L15
        L52:
            int r3 = r2.getLane()
            int r5 = r2.getSpan()
            long r5 = androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m902constructorimpl(r3, r5)
            int r3 = m891maxInRangejy6DScQ(r11, r5)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r7 = r9.getResolvedSlots()
            int[] r7 = r7.getPositions()
            r4 = r7[r4]
            r2.position(r3, r4, r12)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r2)
            r4 = 32
            long r7 = r5 >> r4
            int r4 = (int) r7
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            int r5 = (int) r5
        L81:
            if (r4 >= r5) goto L15
            int r6 = r2.getMainAxisSizeWithSpacings()
            int r6 = r6 + r3
            r11[r4] = r6
            int r4 = r4 + 1
            goto L81
        L8d:
            int r3 = r3 + 1
            goto L17
        L90:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    private static final java.lang.String debugRender(kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem>[] r0) {
            java.lang.String r0 = ""
            return r0
    }

    private static final void ensureIndicesInRange(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r4, int[] r5, int r6) {
            int r0 = r5.length
            int r0 = r0 + (-1)
            if (r0 < 0) goto L3f
        L5:
            int r1 = r0 + (-1)
        L7:
            r2 = r5[r0]
            if (r2 >= r6) goto L36
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r2 = r4.getLaneInfo()
            r3 = r5[r0]
            boolean r2 = r2.assignedToLane(r3, r0)
            if (r2 != 0) goto L18
            goto L36
        L18:
            r2 = r5[r0]
            if (r2 < 0) goto L31
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r2 = r4.getItemProvider()
            r3 = r5[r0]
            boolean r2 = r4.isFullSpan(r2, r3)
            if (r2 != 0) goto L31
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r2 = r4.getLaneInfo()
            r3 = r5[r0]
            r2.setLane(r3, r0)
        L31:
            if (r1 >= 0) goto L34
            goto L3f
        L34:
            r0 = r1
            goto L5
        L36:
            r2 = r5[r0]
            int r2 = findPreviousItemIndex(r4, r2, r0)
            r5[r0] = r2
            goto L7
        L3f:
            return
    }

    private static final <T> void fastForEach(java.util.List<? extends T> r2, boolean r3, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r4) {
            if (r3 == 0) goto L18
            int r3 = r2.size()
            int r3 = r3 + (-1)
            if (r3 < 0) goto L29
        La:
            int r0 = r3 + (-1)
            java.lang.Object r3 = r2.get(r3)
            r4.invoke(r3)
            if (r0 >= 0) goto L16
            goto L29
        L16:
            r3 = r0
            goto La
        L18:
            int r3 = r2.size()
            r0 = 0
        L1d:
            if (r0 >= r3) goto L29
            java.lang.Object r1 = r2.get(r0)
            r4.invoke(r1)
            int r0 = r0 + 1
            goto L1d
        L29:
            return
    }

    static /* synthetic */ void fastForEach$default(java.util.List r0, boolean r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            r4 = 0
            if (r3 == 0) goto L6
            r1 = r4
        L6:
            if (r1 == 0) goto L1e
            int r1 = r0.size()
            int r1 = r1 + (-1)
            if (r1 < 0) goto L2e
        L10:
            int r3 = r1 + (-1)
            java.lang.Object r1 = r0.get(r1)
            r2.invoke(r1)
            if (r3 >= 0) goto L1c
            goto L2e
        L1c:
            r1 = r3
            goto L10
        L1e:
            int r1 = r0.size()
        L22:
            if (r4 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r4)
            r2.invoke(r3)
            int r4 = r4 + 1
            goto L22
        L2e:
            return
    }

    private static final int findPreviousItemIndex(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r0, int r1, int r2) {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r0.getLaneInfo()
            int r0 = r0.findPreviousItemIndex(r1, r2)
            return r0
    }

    /* renamed from: forEach-nIS5qE8  reason: not valid java name */
    private static final void m890forEachnIS5qE8(long r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r5) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
        Lc:
            if (r0 >= r3) goto L18
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r5.invoke(r4)
            int r0 = r0 + 1
            goto Lc
        L18:
            return
    }

    private static final int indexOfMaxValue(int[] r5) {
            int r0 = r5.length
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
        L5:
            if (r3 >= r0) goto L10
            r4 = r5[r3]
            if (r2 >= r4) goto Ld
            r1 = r3
            r2 = r4
        Ld:
            int r3 = r3 + 1
            goto L5
        L10:
            return r1
    }

    private static final <T> int indexOfMinBy(T[] r5, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r6) {
            int r0 = r5.length
            r1 = -1
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
        L6:
            if (r3 >= r0) goto L1b
            r4 = r5[r3]
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r2 <= r4) goto L18
            r1 = r3
            r2 = r4
        L18:
            int r3 = r3 + 1
            goto L6
        L1b:
            return r1
    }

    public static final int indexOfMinValue(int[] r6, int r7) {
            int r0 = r6.length
            r1 = -1
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
        L6:
            if (r3 >= r0) goto L15
            int r4 = r7 + 1
            r5 = r6[r3]
            if (r4 > r5) goto L12
            if (r5 >= r2) goto L12
            r1 = r3
            r2 = r5
        L12:
            int r3 = r3 + 1
            goto L6
        L15:
            return r1
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L6:
            int r0 = indexOfMinValue(r0, r1)
            return r0
    }

    /* renamed from: maxInRange-jy6DScQ  reason: not valid java name */
    private static final int m891maxInRangejy6DScQ(int[] r3, long r4) {
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
        Le:
            if (r0 >= r4) goto L19
            r1 = r3[r0]
            int r5 = java.lang.Math.max(r5, r1)
            int r0 = r0 + 1
            goto Le
        L19:
            return r5
    }

    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult measure(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r46, int r47, int[] r48, int[] r49, boolean r50) {
            r0 = r46
            r1 = r47
            r2 = r48
            r3 = r49
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r4 = r46.getMeasureScope()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r5 = r46.getItemProvider()
            int r5 = r5.getItemCount()
            if (r5 <= 0) goto L849
            int r6 = r46.getLaneCount()
            if (r6 != 0) goto L1e
            goto L849
        L1e:
            int r6 = r2.length
            int[] r7 = java.util.Arrays.copyOf(r2, r6)
            java.lang.String r6 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            int r2 = r3.length
            int[] r8 = java.util.Arrays.copyOf(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r6)
            ensureIndicesInRange(r0, r7, r5)
            int r2 = -r1
            offsetBy(r8, r2)
            int r9 = r46.getLaneCount()
            kotlin.collections.ArrayDeque[] r10 = new kotlin.collections.ArrayDeque[r9]
            r2 = 0
        L3e:
            if (r2 >= r9) goto L4c
            kotlin.collections.ArrayDeque r3 = new kotlin.collections.ArrayDeque
            r12 = 16
            r3.<init>(r12)
            r10[r2] = r3
            int r2 = r2 + 1
            goto L3e
        L4c:
            int r2 = r46.getBeforeContentPadding()
            int r2 = -r2
            offsetBy(r8, r2)
            r2 = 0
        L55:
            boolean r3 = measure$lambda$38$hasSpaceBeforeFirst(r7, r8, r0)
            if (r3 == 0) goto Le5
            int r3 = indexOfMaxValue(r7)
            r11 = r7[r3]
            int r15 = r8.length
            r12 = 0
        L63:
            if (r12 >= r15) goto L76
            r13 = r7[r12]
            r14 = r7[r3]
            if (r13 == r14) goto L73
            r13 = r8[r12]
            r14 = r8[r3]
            if (r13 >= r14) goto L73
            r8[r12] = r14
        L73:
            int r12 = r12 + 1
            goto L63
        L76:
            int r11 = findPreviousItemIndex(r0, r11, r3)
            if (r11 >= 0) goto L82
            r27 = r4
            r28 = r5
            goto Lea
        L82:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r12 = r46.getItemProvider()
            long r12 = r0.m887getSpanRangelOCCd4c(r12, r11, r3)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r3 = r46.getLaneInfo()
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r12
            int r14 = (int) r14
            r27 = r4
            r28 = r5
            r15 = 32
            long r4 = r12 >> r15
            int r4 = (int) r4
            int r5 = r14 - r4
            r15 = 1
            if (r5 == r15) goto La5
            r15 = -2
            goto La6
        La5:
            r15 = r4
        La6:
            r3.setLane(r11, r15)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r3 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r3 = r3.m896getAndMeasurejy6DScQ(r11, r12)
            int r12 = m891maxInRangejy6DScQ(r8, r12)
            r13 = 1
            if (r5 == r13) goto Lc1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r5 = r46.getLaneInfo()
            int[] r15 = r5.getGaps(r11)
            goto Lc2
        Lc1:
            r15 = 0
        Lc2:
            if (r4 >= r14) goto Ldf
            r7[r4] = r11
            if (r15 != 0) goto Lca
            r5 = 0
            goto Lcc
        Lca:
            r5 = r15[r4]
        Lcc:
            int r13 = r3.getMainAxisSizeWithSpacings()
            int r13 = r13 + r12
            int r13 = r13 + r5
            r8[r4] = r13
            int r5 = r46.getMainAxisAvailableSize()
            int r5 = r5 + r13
            if (r5 > 0) goto Ldc
            r2 = 1
        Ldc:
            int r4 = r4 + 1
            goto Lc2
        Ldf:
            r4 = r27
            r5 = r28
            goto L55
        Le5:
            r27 = r4
            r28 = r5
            r3 = -1
        Lea:
            int r4 = r46.getBeforeContentPadding()
            int r4 = -r4
            r5 = 0
            r11 = r8[r5]
            if (r11 >= r4) goto Lfa
            int r1 = r1 + r11
            int r11 = r4 - r11
            offsetBy(r8, r11)
        Lfa:
            int r11 = r46.getBeforeContentPadding()
            offsetBy(r8, r11)
            r11 = -1
            if (r3 != r11) goto L108
            int r3 = kotlin.collections.ArraysKt.indexOf(r7, r5)
        L108:
            if (r3 == r11) goto L138
            boolean r5 = measure$lambda$38$misalignedStart(r7, r0, r8, r3)
            if (r5 == 0) goto L138
            if (r50 == 0) goto L138
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r2 = r46.getLaneInfo()
            r2.reset()
            int r2 = r7.length
            int[] r4 = new int[r2]
            r5 = 0
        L11d:
            if (r5 >= r2) goto L125
            r4[r5] = r11
            int r5 = r5 + 1
            r11 = -1
            goto L11d
        L125:
            int r2 = r8.length
            int[] r5 = new int[r2]
            r6 = 0
        L129:
            if (r6 >= r2) goto L132
            r7 = r8[r3]
            r5[r6] = r7
            int r6 = r6 + 1
            goto L129
        L132:
            r6 = 0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = measure(r0, r1, r4, r5, r6)
            return r0
        L138:
            int r3 = r7.length
            int[] r5 = java.util.Arrays.copyOf(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r11 = r8.length
            int[] r12 = new int[r11]
            r3 = 0
        L144:
            if (r3 >= r11) goto L14e
            r13 = r8[r3]
            int r13 = -r13
            r12[r3] = r13
            int r3 = r3 + 1
            goto L144
        L14e:
            int r3 = r46.getMainAxisSpacing()
            int r13 = r4 + r3
            int r3 = r46.getMainAxisAvailableSize()
            int r14 = r46.getAfterContentPadding()
            int r3 = r3 + r14
            r14 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r14)
            r48 = r2
            r2 = 1
            r15 = 0
            int r24 = indexOfMinValue$default(r5, r14, r2, r15)
            r29 = r48
            r14 = r24
            r2 = 0
        L16f:
            r15 = -1
            if (r14 == r15) goto L200
            int r15 = r46.getLaneCount()
            if (r2 >= r15) goto L200
            r15 = r5[r14]
            int r24 = indexOfMinValue(r5, r15)
            int r2 = r2 + 1
            r47 = r2
            if (r15 < 0) goto L1fc
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r2 = r46.getItemProvider()
            r25 = r1
            long r1 = r0.m887getSpanRangelOCCd4c(r2, r15, r14)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r14 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r14 = r14.m896getAndMeasurejy6DScQ(r15, r1)
            r30 = r4
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r4 = r46.getLaneInfo()
            r26 = r6
            r31 = r7
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r1 & r22
            int r6 = (int) r6
            r33 = r8
            r32 = r9
            r7 = 32
            long r8 = r1 >> r7
            int r7 = (int) r8
            int r8 = r6 - r7
            r9 = 1
            if (r8 == r9) goto L1b8
            r9 = -2
            goto L1b9
        L1b8:
            r9 = r7
        L1b9:
            r4.setLane(r15, r9)
            int r1 = m891maxInRangejy6DScQ(r12, r1)
            r2 = r7
        L1c1:
            if (r2 >= r6) goto L1d4
            int r4 = r14.getMainAxisSizeWithSpacings()
            int r4 = r4 + r1
            r12[r2] = r4
            r5[r2] = r15
            r4 = r10[r2]
            r4.addLast(r14)
            int r2 = r2 + 1
            goto L1c1
        L1d4:
            if (r1 >= r13) goto L1e2
            r1 = r12[r7]
            if (r1 > r13) goto L1e2
            r1 = 0
            r14.setVisible(r1)
            r1 = 1
            r29 = 1
            goto L1e3
        L1e2:
            r1 = 1
        L1e3:
            if (r8 == r1) goto L1ea
            int r2 = r46.getLaneCount()
            goto L1ec
        L1ea:
            r2 = r47
        L1ec:
            r14 = r24
            r1 = r25
            r6 = r26
            r4 = r30
            r7 = r31
            r9 = r32
            r8 = r33
            goto L16f
        L1fc:
            r14 = r24
            goto L16f
        L200:
            r25 = r1
            r30 = r4
            r26 = r6
            r31 = r7
            r33 = r8
            r32 = r9
        L20c:
            r1 = 0
        L20d:
            if (r1 >= r11) goto L21f
            r2 = r12[r1]
            if (r2 < r3) goto L219
            if (r2 > 0) goto L216
            goto L219
        L216:
            int r1 = r1 + 1
            goto L20d
        L219:
            r4 = r32
        L21b:
            r1 = 0
            r2 = 1
            r6 = 0
            goto L233
        L21f:
            r4 = r32
            r1 = 0
        L222:
            if (r1 >= r4) goto L21b
            r2 = r10[r1]
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L230
            r9 = r28
            r2 = 1
            goto L240
        L230:
            int r1 = r1 + 1
            goto L222
        L233:
            int r7 = indexOfMinValue$default(r12, r6, r2, r1)
            int r1 = kotlin.collections.ArraysKt.maxOrThrow(r5)
            int r1 = r1 + r2
            r9 = r28
            if (r1 < r9) goto L7bf
        L240:
            r1 = 0
        L241:
            if (r1 >= r4) goto L297
            r6 = r10[r1]
        L245:
            int r7 = r6.size()
            if (r7 <= r2) goto L283
            java.lang.Object r7 = r6.first()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r7 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r7
            boolean r7 = r7.isVisible()
            if (r7 != 0) goto L283
            java.lang.Object r7 = r6.removeFirst()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r7 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r7
            int r8 = r7.getSpan()
            if (r8 == r2) goto L270
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r2 = r46.getLaneInfo()
            int r8 = r7.getIndex()
            int[] r2 = r2.getGaps(r8)
            goto L271
        L270:
            r2 = 0
        L271:
            r8 = r33[r1]
            int r7 = r7.getMainAxisSizeWithSpacings()
            if (r2 != 0) goto L27b
            r2 = 0
            goto L27d
        L27b:
            r2 = r2[r1]
        L27d:
            int r7 = r7 + r2
            int r8 = r8 - r7
            r33[r1] = r8
            r2 = 1
            goto L245
        L283:
            java.lang.Object r2 = r6.firstOrNull()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r2
            if (r2 == 0) goto L290
            int r2 = r2.getIndex()
            goto L291
        L290:
            r2 = -1
        L291:
            r31[r1] = r2
            int r1 = r1 + 1
            r2 = 1
            goto L241
        L297:
            int r1 = r5.length
            r2 = 0
        L299:
            if (r2 >= r1) goto L2ad
            r6 = r5[r2]
            int r7 = r9 + (-1)
            if (r6 != r7) goto L2aa
            int r1 = r46.getMainAxisSpacing()
            int r1 = -r1
            offsetBy(r12, r1)
            goto L2ad
        L2aa:
            int r2 = r2 + 1
            goto L299
        L2ad:
            r1 = 0
        L2ae:
            if (r1 >= r11) goto L2cd
            r2 = r12[r1]
            int r6 = r46.getMainAxisAvailableSize()
            if (r2 >= r6) goto L2bb
            int r1 = r1 + 1
            goto L2ae
        L2bb:
            r48 = r3
            r32 = r4
            r47 = r5
            r24 = r11
            r4 = r12
            r1 = r25
            r13 = r31
            r8 = r33
            r15 = 0
            goto L428
        L2cd:
            int r1 = indexOfMaxValue(r12)
            int r2 = r46.getMainAxisAvailableSize()
            r1 = r12[r1]
            int r2 = r2 - r1
            int r1 = -r2
            r8 = r33
            offsetBy(r8, r1)
            offsetBy(r12, r2)
            r1 = 0
        L2e2:
            int r6 = r8.length
            r7 = 0
        L2e4:
            if (r7 >= r6) goto L3ef
            r13 = r8[r7]
            int r14 = r46.getBeforeContentPadding()
            if (r13 >= r14) goto L2f0
            r13 = 1
            goto L2f1
        L2f0:
            r13 = 0
        L2f1:
            if (r13 == 0) goto L3db
            r13 = 0
            r14 = 1
            r15 = 0
            int r6 = indexOfMinValue$default(r8, r15, r14, r13)
            int r7 = indexOfMaxValue(r31)
            if (r6 == r7) goto L309
            r13 = r8[r6]
            r14 = r8[r7]
            if (r13 != r14) goto L308
            r6 = r7
            goto L309
        L308:
            r1 = 1
        L309:
            r7 = r31[r6]
            r13 = -1
            if (r7 != r13) goto L30f
            r7 = r9
        L30f:
            int r7 = findPreviousItemIndex(r0, r7, r6)
            if (r7 >= 0) goto L355
            r13 = r31
            if (r1 != 0) goto L31f
            boolean r7 = measure$lambda$38$misalignedStart(r13, r0, r8, r6)
            if (r7 == 0) goto L349
        L31f:
            if (r50 == 0) goto L349
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r1 = r46.getLaneInfo()
            r1.reset()
            int r1 = r13.length
            int[] r2 = new int[r1]
            r3 = 0
        L32c:
            if (r3 >= r1) goto L334
            r4 = -1
            r2[r3] = r4
            int r3 = r3 + 1
            goto L32c
        L334:
            int r1 = r8.length
            int[] r3 = new int[r1]
            r4 = 0
        L338:
            if (r4 >= r1) goto L341
            r5 = r8[r6]
            r3[r4] = r5
            int r4 = r4 + 1
            goto L338
        L341:
            r14 = r25
            r4 = 0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = measure(r0, r14, r2, r3, r4)
            return r0
        L349:
            r14 = r25
            r48 = r3
            r32 = r4
            r47 = r5
            r24 = r11
            goto L3fb
        L355:
            r14 = r25
            r13 = r31
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r15 = r46.getItemProvider()
            r47 = r5
            long r5 = r0.m887getSpanRangelOCCd4c(r15, r7, r6)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r15 = r46.getLaneInfo()
            r48 = r3
            r32 = r4
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r5 & r22
            int r3 = (int) r3
            r24 = r11
            r25 = r12
            r4 = 32
            long r11 = r5 >> r4
            int r4 = (int) r11
            int r11 = r3 - r4
            r12 = 1
            if (r11 == r12) goto L384
            r20 = r12
            goto L386
        L384:
            r20 = 0
        L386:
            if (r20 == 0) goto L38a
            r12 = -2
            goto L38b
        L38a:
            r12 = r4
        L38b:
            r15.setLane(r7, r12)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r12 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r12 = r12.m896getAndMeasurejy6DScQ(r7, r5)
            int r5 = m891maxInRangejy6DScQ(r8, r5)
            r6 = 1
            if (r11 == r6) goto L39f
            r6 = 1
            goto L3a0
        L39f:
            r6 = 0
        L3a0:
            if (r6 == 0) goto L3ab
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r6 = r46.getLaneInfo()
            int[] r15 = r6.getGaps(r7)
            goto L3ac
        L3ab:
            r15 = 0
        L3ac:
            if (r4 >= r3) goto L3cb
            r6 = r8[r4]
            if (r6 == r5) goto L3b3
            r1 = 1
        L3b3:
            r6 = r10[r4]
            r6.addFirst(r12)
            r13[r4] = r7
            if (r15 != 0) goto L3be
            r6 = 0
            goto L3c0
        L3be:
            r6 = r15[r4]
        L3c0:
            int r11 = r12.getMainAxisSizeWithSpacings()
            int r11 = r11 + r5
            int r11 = r11 + r6
            r8[r4] = r11
            int r4 = r4 + 1
            goto L3ac
        L3cb:
            r5 = r47
            r3 = r48
            r31 = r13
            r11 = r24
            r12 = r25
            r4 = r32
            r25 = r14
            goto L2e2
        L3db:
            r48 = r3
            r32 = r4
            r47 = r5
            r24 = r11
            r14 = r25
            r13 = r31
            r25 = r12
            int r7 = r7 + 1
            r25 = r14
            goto L2e4
        L3ef:
            r48 = r3
            r32 = r4
            r47 = r5
            r24 = r11
            r14 = r25
            r13 = r31
        L3fb:
            r25 = r12
            if (r1 == 0) goto L40e
            if (r50 == 0) goto L40e
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r1 = r46.getLaneInfo()
            r1.reset()
            r1 = 0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = measure(r0, r14, r13, r8, r1)
            return r0
        L40e:
            r1 = 0
            int r2 = r2 + r14
            r3 = 1
            r15 = 0
            int r4 = indexOfMinValue$default(r8, r1, r3, r15)
            r1 = r8[r4]
            if (r1 >= 0) goto L425
            int r2 = r2 + r1
            r4 = r25
            offsetBy(r4, r1)
            int r1 = -r1
            offsetBy(r8, r1)
            goto L427
        L425:
            r4 = r25
        L427:
            r1 = r2
        L428:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = r46.getState()
            float r2 = r2.getScrollToBeConsumed$foundation_release()
            int r2 = java.lang.Math.round(r2)
            int r2 = kotlin.math.MathKt.getSign(r2)
            int r3 = kotlin.math.MathKt.getSign(r1)
            if (r2 != r3) goto L456
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = r46.getState()
            float r2 = r2.getScrollToBeConsumed$foundation_release()
            int r2 = java.lang.Math.round(r2)
            int r2 = java.lang.Math.abs(r2)
            int r3 = java.lang.Math.abs(r1)
            if (r2 < r3) goto L456
            float r1 = (float) r1
            goto L45e
        L456:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1 = r46.getState()
            float r1 = r1.getScrollToBeConsumed$foundation_release()
        L45e:
            int r2 = r8.length
            int[] r2 = java.util.Arrays.copyOf(r8, r2)
            r5 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            int r3 = r2.length
            r5 = 0
        L46a:
            if (r5 >= r3) goto L474
            r6 = r2[r5]
            int r6 = -r6
            r2[r5] = r6
            int r5 = r5 + 1
            goto L46a
        L474:
            int r3 = r46.getBeforeContentPadding()
            int r5 = r46.getMainAxisSpacing()
            if (r3 <= r5) goto L4cf
            r6 = r32
            r3 = 0
        L481:
            if (r3 >= r6) goto L4cf
            r5 = r10[r3]
            int r7 = r5.size()
            r11 = 0
        L48a:
            if (r11 >= r7) goto L4cb
            java.lang.Object r12 = r5.get(r11)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r12 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r12
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r14 = r46.getLaneInfo()
            int r15 = r12.getIndex()
            int[] r14 = r14.getGaps(r15)
            int r12 = r12.getMainAxisSizeWithSpacings()
            if (r14 != 0) goto L4a6
            r14 = 0
            goto L4a8
        L4a6:
            r14 = r14[r3]
        L4a8:
            int r12 = r12 + r14
            r14 = r5
            java.util.List r14 = (java.util.List) r14
            int r14 = kotlin.collections.CollectionsKt.getLastIndex(r14)
            if (r11 == r14) goto L4cb
            r14 = r8[r3]
            if (r14 == 0) goto L4cb
            if (r14 < r12) goto L4cb
            int r14 = r14 - r12
            r8[r3] = r14
            int r11 = r11 + 1
            java.lang.Object r12 = r5.get(r11)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r12 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r12
            int r12 = r12.getIndex()
            r13[r3] = r12
            r15 = 0
            goto L48a
        L4cb:
            int r3 = r3 + 1
            r15 = 0
            goto L481
        L4cf:
            int r3 = r46.getBeforeContentPadding()
            int r5 = r46.getAfterContentPadding()
            int r3 = r3 + r5
            boolean r5 = r46.isVertical()
            if (r5 == 0) goto L4e7
            long r5 = r46.m884getConstraintsmsEJaDk()
            int r5 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r5)
            goto L4f4
        L4e7:
            long r5 = r46.m884getConstraintsmsEJaDk()
            int r7 = kotlin.collections.ArraysKt.maxOrThrow(r4)
            int r7 = r7 + r3
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r5, r7)
        L4f4:
            boolean r6 = r46.isVertical()
            if (r6 == 0) goto L508
            long r6 = r46.m884getConstraintsmsEJaDk()
            int r11 = kotlin.collections.ArraysKt.maxOrThrow(r4)
            int r11 = r11 + r3
            int r6 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r6, r11)
            goto L510
        L508:
            long r6 = r46.m884getConstraintsmsEJaDk()
            int r6 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r6)
        L510:
            boolean r7 = r46.isVertical()
            if (r7 == 0) goto L518
            r7 = r6
            goto L519
        L518:
            r7 = r5
        L519:
            int r11 = r46.getMainAxisAvailableSize()
            int r7 = java.lang.Math.min(r7, r11)
            int r11 = r46.getBeforeContentPadding()
            int r7 = r7 - r11
            int r11 = r46.getAfterContentPadding()
            int r7 = r7 + r11
            r11 = 0
            r12 = r2[r11]
            java.util.List r11 = r46.getPinnedItems()
            int r14 = r11.size()
            r15 = -1
            int r14 = r14 + r15
            if (r14 < 0) goto L5af
            r15 = 0
        L53b:
            int r21 = r14 + (-1)
            java.lang.Object r14 = r11.get(r14)
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r49 = r11
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r11 = r46.getLaneInfo()
            int r11 = r11.getLane(r14)
            r50 = r6
            r6 = -2
            if (r11 == r6) goto L561
            r6 = -1
            if (r11 == r6) goto L561
            r6 = r13[r11]
            if (r6 <= r14) goto L55f
        L55d:
            r6 = 1
            goto L576
        L55f:
            r6 = 0
            goto L576
        L561:
            int r6 = r13.length
            r11 = 0
        L563:
            if (r11 >= r6) goto L55d
            r22 = r6
            r6 = r13[r11]
            if (r6 <= r14) goto L56d
            r6 = 1
            goto L56e
        L56d:
            r6 = 0
        L56e:
            if (r6 != 0) goto L571
            goto L55f
        L571:
            int r11 = r11 + 1
            r6 = r22
            goto L563
        L576:
            if (r6 == 0) goto L5a1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r6 = r46.getItemProvider()
            r22 = r5
            r11 = 0
            long r5 = r0.m887getSpanRangelOCCd4c(r6, r14, r11)
            if (r15 != 0) goto L58c
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.List r15 = (java.util.List) r15
        L58c:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r11 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r5 = r11.m896getAndMeasurejy6DScQ(r14, r5)
            int r6 = r5.getMainAxisSizeWithSpacings()
            int r12 = r12 - r6
            r6 = 0
            r5.position(r12, r6, r7)
            r15.add(r5)
            goto L5a3
        L5a1:
            r22 = r5
        L5a3:
            if (r21 >= 0) goto L5a6
            goto L5b4
        L5a6:
            r11 = r49
            r6 = r50
            r14 = r21
            r5 = r22
            goto L53b
        L5af:
            r22 = r5
            r50 = r6
            r15 = 0
        L5b4:
            if (r15 != 0) goto L5ba
            java.util.List r15 = kotlin.collections.CollectionsKt.emptyList()
        L5ba:
            java.util.List r5 = calculateVisibleItems(r0, r10, r2, r7)
            r6 = 0
            r2 = r2[r6]
            java.util.List r6 = r46.getPinnedItems()
            int r10 = r6.size()
            r11 = 0
            r17 = 0
        L5cc:
            if (r11 >= r10) goto L65c
            java.lang.Object r12 = r6.get(r11)
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            if (r12 < r9) goto L5e2
            r14 = r47
            r49 = r6
        L5de:
            r47 = r10
        L5e0:
            r6 = 0
            goto L618
        L5e2:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r14 = r46.getLaneInfo()
            int r14 = r14.getLane(r12)
            r49 = r6
            r6 = -2
            if (r14 == r6) goto L5ff
            r6 = -1
            if (r14 == r6) goto L5ff
            r14 = r47[r14]
            if (r14 >= r12) goto L5fc
            r14 = r47
            r47 = r10
        L5fa:
            r6 = 1
            goto L618
        L5fc:
            r14 = r47
            goto L5de
        L5ff:
            r14 = r47
            int r6 = r14.length
            r47 = r10
            r10 = 0
        L605:
            if (r10 >= r6) goto L5fa
            r21 = r6
            r6 = r14[r10]
            if (r6 >= r12) goto L60f
            r6 = 1
            goto L610
        L60f:
            r6 = 0
        L610:
            if (r6 != 0) goto L613
            goto L5e0
        L613:
            int r10 = r10 + 1
            r6 = r21
            goto L605
        L618:
            if (r6 == 0) goto L64a
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r6 = r46.getItemProvider()
            r28 = r13
            r21 = r14
            r10 = 0
            long r13 = r0.m887getSpanRangelOCCd4c(r6, r12, r10)
            if (r17 != 0) goto L632
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r17 = r6
            java.util.List r17 = (java.util.List) r17
        L632:
            r6 = r17
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r0 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r0 = r0.m896getAndMeasurejy6DScQ(r12, r13)
            r0.position(r2, r10, r7)
            int r10 = r0.getMainAxisSizeWithSpacings()
            int r2 = r2 + r10
            r6.add(r0)
            r17 = r6
            goto L64e
        L64a:
            r28 = r13
            r21 = r14
        L64e:
            int r11 = r11 + 1
            r0 = r46
            r10 = r47
            r6 = r49
            r47 = r21
            r13 = r28
            goto L5cc
        L65c:
            r21 = r47
            r28 = r13
            if (r17 != 0) goto L666
            java.util.List r17 = kotlin.collections.CollectionsKt.emptyList()
        L666:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r15 = (java.util.Collection) r15
            r0.addAll(r15)
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            r2 = r17
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = r46.getState()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r31 = r2.getItemAnimator$foundation_release()
            int r2 = (int) r1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r6 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r36 = r6.getKeyIndexMap()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r6 = r46.getMeasuredItemProvider()
            boolean r38 = r46.isVertical()
            int r40 = r46.getLaneCount()
            int r42 = kotlin.collections.ArraysKt.minOrThrow(r8)
            int r7 = kotlin.collections.ArraysKt.maxOrThrow(r4)
            int r43 = r7 + r3
            kotlinx.coroutines.CoroutineScope r44 = r46.getCoroutineScope()
            androidx.compose.ui.graphics.GraphicsContext r45 = r46.getGraphicsContext()
            r37 = r6
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r37 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r37
            r39 = 0
            r41 = 0
            r32 = r2
            r33 = r22
            r34 = r50
            r35 = r0
            r31.onMeasured(r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = r46.getState()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r2 = r2.getItemAnimator$foundation_release()
            long r2 = r2.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r6 = androidx.compose.ui.unit.IntSize.Companion
            long r6 = r6.m6474getZeroYbymL2g()
            boolean r6 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r6)
            if (r6 != 0) goto L728
            boolean r6 = r46.isVertical()
            if (r6 == 0) goto L6e2
            r6 = r50
            goto L6e4
        L6e2:
            r6 = r22
        L6e4:
            long r10 = r46.m884getConstraintsmsEJaDk()
            int r7 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            r12 = r22
            int r7 = java.lang.Math.max(r12, r7)
            int r7 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r10, r7)
            long r10 = r46.m884getConstraintsmsEJaDk()
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            r3 = r50
            int r2 = java.lang.Math.max(r3, r2)
            int r2 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r10, r2)
            boolean r3 = r46.isVertical()
            if (r3 == 0) goto L710
            r3 = r2
            goto L711
        L710:
            r3 = r7
        L711:
            if (r3 == r6) goto L726
            int r6 = r0.size()
            r10 = 0
        L718:
            if (r10 >= r6) goto L726
            java.lang.Object r11 = r0.get(r10)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r11 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r11
            r11.updateMainAxisLayoutSize(r3)
            int r10 = r10 + 1
            goto L718
        L726:
            r6 = r2
            goto L72e
        L728:
            r3 = r50
            r12 = r22
            r6 = r3
            r7 = r12
        L72e:
            r11 = r24
            r2 = 0
        L731:
            if (r2 >= r11) goto L745
            r3 = r4[r2]
            int r10 = r46.getMainAxisAvailableSize()
            if (r3 <= r10) goto L73d
            r15 = 1
            goto L73e
        L73d:
            r15 = 0
        L73e:
            if (r15 == 0) goto L742
            r15 = 1
            goto L746
        L742:
            int r2 = r2 + 1
            goto L731
        L745:
            r15 = 0
        L746:
            if (r15 != 0) goto L764
            r2 = r21
            int r3 = r2.length
            r4 = 0
        L74c:
            if (r4 >= r3) goto L75e
            r10 = r2[r4]
            int r11 = r9 + (-1)
            if (r10 >= r11) goto L756
            r15 = 1
            goto L757
        L756:
            r15 = 0
        L757:
            if (r15 != 0) goto L75b
            r15 = 0
            goto L75f
        L75b:
            int r4 = r4 + 1
            goto L74c
        L75e:
            r15 = 1
        L75f:
            if (r15 == 0) goto L762
            goto L764
        L762:
            r2 = 0
            goto L765
        L764:
            r2 = 1
        L765:
            r11 = r27
            androidx.compose.ui.layout.MeasureScope r11 = (androidx.compose.ui.layout.MeasureScope) r11
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$30 r3 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$30
            r4 = r46
            r3.<init>(r0, r4)
            r15 = r3
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            r16 = 4
            r17 = 0
            r14 = 0
            r12 = r7
            r13 = r6
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r11, r12, r13, r14, r15, r16, r17)
            boolean r12 = r46.isVertical()
            long r19 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r6)
            int r23 = r46.getBeforeContentPadding()
            int r24 = r46.getAfterContentPadding()
            int r25 = r46.getMainAxisSpacing()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r14 = r46.getResolvedSlots()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r46.getItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r15 = r0.getSpanProvider()
            kotlinx.coroutines.CoroutineScope r26 = r46.getCoroutineScope()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult
            r6 = r0
            r16 = r27
            androidx.compose.ui.unit.Density r16 = (androidx.compose.ui.unit.Density) r16
            r27 = 0
            r7 = r28
            r28 = r9
            r9 = r1
            r11 = r2
            r13 = r29
            r17 = r28
            r18 = r5
            r21 = r30
            r22 = r48
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27)
            return r0
        L7bf:
            r48 = r3
            r28 = r9
            r14 = r25
            r6 = r31
            r8 = r33
            r9 = r4
            r4 = r12
            r12 = r5
            r5 = r26
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r2 = r46.getItemProvider()
            long r2 = r0.m887getSpanRangelOCCd4c(r2, r1, r7)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r7 = r46.getLaneInfo()
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r2 & r22
            int r5 = (int) r5
            r32 = r9
            r6 = 32
            long r8 = r2 >> r6
            int r8 = (int) r8
            int r9 = r5 - r8
            r15 = 1
            if (r9 == r15) goto L7f0
            r6 = -2
            goto L7f1
        L7f0:
            r6 = r8
        L7f1:
            r7.setLane(r1, r6)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r6 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r6 = r6.m896getAndMeasurejy6DScQ(r1, r2)
            int r2 = m891maxInRangejy6DScQ(r4, r2)
            if (r9 == r15) goto L813
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r3 = r46.getLaneInfo()
            int[] r3 = r3.getGaps(r1)
            if (r3 != 0) goto L814
            int r3 = r46.getLaneCount()
            int[] r3 = new int[r3]
            goto L814
        L813:
            r3 = 0
        L814:
            r7 = r8
        L815:
            if (r7 >= r5) goto L830
            if (r3 == 0) goto L81f
            r9 = r4[r7]
            int r9 = r2 - r9
            r3[r7] = r9
        L81f:
            r12[r7] = r1
            int r9 = r6.getMainAxisSizeWithSpacings()
            int r9 = r9 + r2
            r4[r7] = r9
            r9 = r10[r7]
            r9.addLast(r6)
            int r7 = r7 + 1
            goto L815
        L830:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r5 = r46.getLaneInfo()
            r5.setGaps(r1, r3)
            if (r2 >= r13) goto L841
            r1 = r4[r8]
            if (r1 > r13) goto L841
            r1 = 0
            r6.setVisible(r1)
        L841:
            r3 = r48
            r5 = r12
            r25 = r14
            r12 = r4
            goto L20c
        L849:
            r27 = r4
            r28 = r5
            long r4 = r46.m884getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r4)
            long r4 = r46.m884getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r5 = r46.getState()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r6 = r5.getItemAnimator$foundation_release()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r10 = r5
            java.util.List r10 = (java.util.List) r10
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r5 = r46.getMeasuredItemProvider()
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r11 = r5.getKeyIndexMap()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider r5 = r46.getMeasuredItemProvider()
            int r15 = r46.getLaneCount()
            boolean r13 = r46.isVertical()
            kotlinx.coroutines.CoroutineScope r19 = r46.getCoroutineScope()
            androidx.compose.ui.graphics.GraphicsContext r20 = r46.getGraphicsContext()
            r12 = r5
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r12 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r12
            r17 = 0
            r18 = 0
            r7 = 0
            r14 = 0
            r16 = 0
            r8 = r1
            r9 = r4
            r6.onMeasured(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r5 = r46.getState()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r5 = r5.getItemAnimator$foundation_release()
            long r5 = r5.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r7 = androidx.compose.ui.unit.IntSize.Companion
            long r7 = r7.m6474getZeroYbymL2g()
            boolean r7 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r5, r7)
            if (r7 != 0) goto L8c9
            long r7 = r46.m884getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r7, r1)
            long r7 = r46.m884getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            int r4 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r7, r4)
        L8c9:
            r6 = r1
            r7 = r4
            r5 = r27
            androidx.compose.ui.layout.MeasureScope r5 = (androidx.compose.ui.layout.MeasureScope) r5
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1 r1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1.INSTANCE
            r9 = r1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r10 = 4
            r11 = 0
            r8 = 0
            androidx.compose.ui.layout.MeasureResult r5 = androidx.compose.ui.layout.MeasureScope.layout$default(r5, r6, r7, r8, r9, r10, r11)
            r12 = r28
            boolean r7 = r46.isVertical()
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            long r8 = r46.m884getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r8)
            long r8 = r46.m884getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r8)
            long r14 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r4)
            int r1 = r46.getBeforeContentPadding()
            int r1 = -r1
            r16 = r1
            int r1 = r46.getMainAxisAvailableSize()
            int r4 = r46.getAfterContentPadding()
            int r17 = r1 + r4
            int r18 = r46.getBeforeContentPadding()
            int r19 = r46.getAfterContentPadding()
            int r20 = r46.getMainAxisSpacing()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r9 = r46.getResolvedSlots()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r1 = r46.getItemProvider()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r10 = r1.getSpanProvider()
            kotlinx.coroutines.CoroutineScope r21 = r46.getCoroutineScope()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult
            r1 = r0
            r11 = r27
            androidx.compose.ui.unit.Density r11 = (androidx.compose.ui.unit.Density) r11
            r22 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r2 = r48
            r3 = r49
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22)
            return r0
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] r6, int[] r7, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r8) {
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L1b
            r3 = r6[r2]
            r4 = r7[r2]
            int r5 = r8.getMainAxisSpacing()
            int r5 = -r5
            int r5 = java.lang.Math.max(r5, r1)
            if (r4 >= r5) goto L18
            if (r3 <= 0) goto L18
            r6 = 1
            return r6
        L18:
            int r2 = r2 + 1
            goto L3
        L1b:
            return r1
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] r7, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r8, int[] r9, int r10) {
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L3:
            r3 = -1
            r4 = 1
            if (r2 >= r0) goto L19
            r5 = r7[r2]
            int r5 = findPreviousItemIndex(r8, r5, r2)
            if (r5 != r3) goto L16
            r3 = r9[r2]
            r5 = r9[r10]
            if (r3 == r5) goto L16
            return r4
        L16:
            int r2 = r2 + 1
            goto L3
        L19:
            int r0 = r7.length
            r2 = r1
        L1b:
            if (r2 >= r0) goto L2f
            r5 = r7[r2]
            int r5 = findPreviousItemIndex(r8, r5, r2)
            if (r5 == r3) goto L2c
            r5 = r9[r2]
            r6 = r9[r10]
            if (r5 < r6) goto L2c
            return r4
        L2c:
            int r2 = r2 + 1
            goto L1b
        L2f:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r7 = r8.getLaneInfo()
            int r7 = r7.getLane(r1)
            if (r7 == 0) goto L3f
            if (r7 == r3) goto L3f
            r8 = -2
            if (r7 == r8) goto L3f
            r1 = r4
        L3f:
            return r1
    }

    /* renamed from: measureStaggeredGrid-XtK8cYQ  reason: not valid java name */
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult m892measureStaggeredGridXtK8cYQ(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r19, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r20, java.util.List<java.lang.Integer> r21, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r22, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r23, long r24, boolean r26, boolean r27, long r28, int r30, int r31, int r32, int r33, kotlinx.coroutines.CoroutineScope r34, androidx.compose.ui.graphics.GraphicsContext r35) {
            r8 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r7 = r26
            r14 = r27
            r10 = r28
            r9 = r30
            r15 = r31
            r12 = r32
            r13 = r33
            r16 = r34
            r17 = r35
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext
            r19 = r0
            r18 = 0
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18)
            r0 = r22
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r1 = r20.getScrollPosition$foundation_release()
            int[] r1 = r1.getIndices()
            r2 = r20
            int[] r0 = r2.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(r0, r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r1 = r20.getScrollPosition$foundation_release()
            int[] r1 = r1.getScrollOffsets()
            int r3 = r0.length
            int r4 = r19.getLaneCount()
            r5 = 1
            r6 = 0
            if (r3 != r4) goto L4b
            goto L80
        L4b:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r3 = r19.getLaneInfo()
            r3.reset()
            int r3 = r19.getLaneCount()
            int[] r4 = new int[r3]
            r7 = r6
        L59:
            if (r7 >= r3) goto L7f
            int r8 = r0.length
            if (r7 >= r8) goto L64
            r8 = r0[r7]
            r9 = -1
            if (r8 == r9) goto L64
            goto L71
        L64:
            if (r7 != 0) goto L68
            r8 = r6
            goto L71
        L68:
            long r8 = androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m902constructorimpl(r6, r7)
            int r8 = m891maxInRangejy6DScQ(r4, r8)
            int r8 = r8 + r5
        L71:
            r4[r7] = r8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r8 = r19.getLaneInfo()
            r9 = r4[r7]
            r8.setLane(r9, r7)
            int r7 = r7 + 1
            goto L59
        L7f:
            r0 = r4
        L80:
            int r3 = r1.length
            int r4 = r19.getLaneCount()
            if (r3 != r4) goto L88
            goto La5
        L88:
            int r3 = r19.getLaneCount()
            int[] r4 = new int[r3]
            r7 = r6
        L8f:
            if (r7 >= r3) goto La4
            int r8 = r1.length
            if (r7 >= r8) goto L97
            r8 = r1[r7]
            goto L9f
        L97:
            if (r7 != 0) goto L9b
            r8 = r6
            goto L9f
        L9b:
            int r8 = r7 + (-1)
            r8 = r4[r8]
        L9f:
            r4[r7] = r8
            int r7 = r7 + 1
            goto L8f
        La4:
            r1 = r4
        La5:
            float r2 = r20.getScrollToBeConsumed$foundation_release()
            int r2 = java.lang.Math.round(r2)
            r3 = r19
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = measure(r3, r2, r0, r1, r5)
            return r0
    }

    private static final void offsetBy(int[] r3, int r4) {
            int r0 = r3.length
            r1 = 0
        L2:
            if (r1 >= r0) goto Lc
            r2 = r3[r1]
            int r2 = r2 + r4
            r3[r1] = r2
            int r1 = r1 + 1
            goto L2
        Lc:
            return
    }

    private static final int[] transform(int[] r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            int r0 = r3.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L19
            r2 = r3[r1]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r4.invoke(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3[r1] = r2
            int r1 = r1 + 1
            goto L2
        L19:
            return r3
    }

    private static final <T> T withDebugLogging(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, ? extends T> r1) {
            java.lang.Object r0 = r1.invoke(r0)
            return r0
    }
}
