package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\u001aA\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0083\b\u001a\u008c\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a¸\u0002\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010.\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020423\u00105\u001a/\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+090\u00010\n2/\u0010:\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0\n¢\u0006\u0002\b>\u0012\u0004\u0012\u00020?0;H\u0000ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a+\u0010B\u001a\u00020=\"\u0004\b\u0000\u0010C*\b\u0012\u0004\u0012\u0002HC0\r2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0EH\u0002¢\u0006\u0002\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G"}, d2 = {"calculateExtraItems", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "pinnedItems", "", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "filter", "Lkotlin/Function1;", "", "calculateItemsOffsets", "", "lines", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "isVertical", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "measureLazyGrid", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "itemsCount", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "slotsPerLine", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "prefetchInfoRetriever", "Lkotlin/ParameterName;", "name", "line", "Lkotlin/Pair;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyGrid-OZKpZRA", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "addAllFromArray", "T", "arr", "", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridMeasureKt {
    private static final <T> void addAllFromArray(java.util.List<T> r3, T[] r4) {
            int r0 = r4.length
            r1 = 0
        L2:
            if (r1 >= r0) goto Lc
            r2 = r4[r1]
            r3.add(r2)
            int r1 = r1 + 1
            goto L2
        Lc:
            return
    }

    private static final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> calculateExtraItems(java.util.List<java.lang.Integer> r11, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r12, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider r13, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r14) {
            int r0 = r11.size()
            r1 = 0
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r0) goto L40
            java.lang.Object r4 = r11.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r6 = r4.intValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object r4 = r14.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L3d
            int r8 = r13.spanOf(r6)
            long r9 = r13.m826childConstraintsJhjzzOo$foundation_release(r2, r8)
            r7 = 0
            r5 = r12
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r4 = r5.mo795getAndMeasurehBUhpc(r6, r7, r8, r9)
            if (r1 != 0) goto L3a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        L3a:
            r1.add(r4)
        L3d:
            int r3 = r3 + 1
            goto L7
        L40:
            if (r1 != 0) goto L46
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L46:
            return r1
    }

    private static final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> calculateItemsOffsets(java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine> r14, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r15, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r16, int r17, int r18, int r19, int r20, int r21, boolean r22, androidx.compose.foundation.layout.Arrangement.Vertical r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, boolean r25, androidx.compose.ui.unit.Density r26) {
            r0 = r14
            r1 = r17
            r2 = r18
            r3 = r23
            r4 = r25
            r5 = r20
            if (r22 == 0) goto Lf
            r6 = r2
            goto L10
        Lf:
            r6 = r1
        L10:
            int r5 = java.lang.Math.min(r6, r5)
            r7 = 0
            r8 = r19
            if (r8 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = r7
        L1c:
            if (r5 == 0) goto L2d
            if (r21 != 0) goto L21
            goto L2d
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "non-zero firstLineScrollOffset"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2d:
            int r8 = r14.size()
            r9 = r7
            r10 = r9
        L33:
            if (r9 >= r8) goto L44
            java.lang.Object r11 = r14.get(r9)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r11 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r11
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r11 = r11.getItems()
            int r11 = r11.length
            int r10 = r10 + r11
            int r9 = r9 + 1
            goto L33
        L44:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r10)
            if (r5 == 0) goto L103
            boolean r5 = r15.isEmpty()
            if (r5 == 0) goto Lf7
            boolean r5 = r16.isEmpty()
            if (r5 == 0) goto Lf7
            int r5 = r14.size()
            int[] r9 = new int[r5]
            r10 = r7
        L5e:
            if (r10 >= r5) goto L73
            int r11 = calculateItemsOffsets$reverseAware(r10, r4, r5)
            java.lang.Object r11 = r14.get(r11)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r11 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r11
            int r11 = r11.getMainAxisSize()
            r9[r10] = r11
            int r10 = r10 + 1
            goto L5e
        L73:
            int[] r10 = new int[r5]
            r11 = r7
        L76:
            if (r11 >= r5) goto L7d
            r10[r11] = r7
            int r11 = r11 + 1
            goto L76
        L7d:
            if (r22 == 0) goto L93
            if (r3 == 0) goto L87
            r7 = r26
            r3.arrange(r7, r6, r9, r10)
            goto La8
        L87:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null verticalArrangement"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            r7 = r26
            if (r24 == 0) goto Leb
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r19 = r24
            r20 = r26
            r21 = r6
            r22 = r9
            r23 = r3
            r24 = r10
            r19.arrange(r20, r21, r22, r23, r24)
        La8:
            kotlin.ranges.IntRange r3 = kotlin.collections.ArraysKt.getIndices(r10)
            kotlin.ranges.IntProgression r3 = (kotlin.ranges.IntProgression) r3
            if (r4 == 0) goto Lb4
            kotlin.ranges.IntProgression r3 = kotlin.ranges.RangesKt.reversed(r3)
        Lb4:
            int r7 = r3.getFirst()
            int r9 = r3.getLast()
            int r3 = r3.getStep()
            if (r3 <= 0) goto Lc4
            if (r7 <= r9) goto Lc8
        Lc4:
            if (r3 >= 0) goto L164
            if (r9 > r7) goto L164
        Lc8:
            r11 = r10[r7]
            int r12 = calculateItemsOffsets$reverseAware(r7, r4, r5)
            java.lang.Object r12 = r14.get(r12)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r12 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r12
            if (r4 == 0) goto Ldd
            int r11 = r6 - r11
            int r13 = r12.getMainAxisSize()
            int r11 = r11 - r13
        Ldd:
            r13 = r8
            java.util.List r13 = (java.util.List) r13
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r11 = r12.position(r11, r1, r2)
            addAllFromArray(r13, r11)
            if (r7 == r9) goto L164
            int r7 = r7 + r3
            goto Lc8
        Leb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null horizontalArrangement"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lf7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "no items"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L103:
            int r3 = r15.size()
            int r3 = r3 + (-1)
            if (r3 < 0) goto L126
            r4 = r21
        L10d:
            int r5 = r3 + (-1)
            r6 = r15
            java.lang.Object r3 = r15.get(r3)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r3 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r3
            int r9 = r3.getMainAxisSizeWithSpacings()
            int r4 = r4 - r9
            r3.position(r4, r7, r1, r2)
            r8.add(r3)
            if (r5 >= 0) goto L124
            goto L126
        L124:
            r3 = r5
            goto L10d
        L126:
            int r3 = r14.size()
            r4 = r21
            r5 = r7
        L12d:
            if (r5 >= r3) goto L147
            java.lang.Object r6 = r14.get(r5)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r6 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r6
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r10 = r6.position(r4, r1, r2)
            addAllFromArray(r9, r10)
            int r6 = r6.getMainAxisSizeWithSpacings()
            int r4 = r4 + r6
            int r5 = r5 + 1
            goto L12d
        L147:
            int r0 = r16.size()
            r3 = r7
        L14c:
            if (r3 >= r0) goto L164
            r5 = r16
            java.lang.Object r6 = r5.get(r3)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r6 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r6
            r6.position(r4, r7, r1, r2)
            r8.add(r6)
            int r6 = r6.getMainAxisSizeWithSpacings()
            int r4 = r4 + r6
            int r3 = r3 + 1
            goto L14c
        L164:
            java.util.List r8 = (java.util.List) r8
            return r8
    }

    private static final int calculateItemsOffsets$reverseAware(int r0, boolean r1, int r2) {
            if (r1 != 0) goto L3
            goto L6
        L3:
            int r2 = r2 - r0
            int r0 = r2 + (-1)
        L6:
            return r0
    }

    /* renamed from: measureLazyGrid-OZKpZRA  reason: not valid java name */
    public static final androidx.compose.foundation.lazy.grid.LazyGridMeasureResult m822measureLazyGridOZKpZRA(int r40, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider r41, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r42, int r43, int r44, int r45, int r46, int r47, int r48, float r49, long r50, boolean r52, androidx.compose.foundation.layout.Arrangement.Vertical r53, androidx.compose.foundation.layout.Arrangement.Horizontal r54, boolean r55, androidx.compose.ui.unit.Density r56, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r57, int r58, java.util.List<java.lang.Integer> r59, kotlinx.coroutines.CoroutineScope r60, androidx.compose.runtime.MutableState<kotlin.Unit> r61, androidx.compose.ui.graphics.GraphicsContext r62, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> r63, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> r64) {
            r14 = r40
            r0 = r41
            r13 = r43
            r7 = r44
            r11 = r50
            r8 = r59
            r10 = r64
            if (r7 < 0) goto L46f
            if (r45 < 0) goto L463
            if (r14 > 0) goto La4
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r50)
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r50)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r18 = r2
            java.util.List r18 = (java.util.List) r18
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r19 = r42.getKeyIndexMap()
            r20 = r42
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r20 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r20
            r25 = 0
            r26 = 0
            r15 = 0
            r22 = 0
            r24 = 0
            r14 = r57
            r16 = r0
            r17 = r1
            r21 = r52
            r23 = r58
            r27 = r60
            r28 = r62
            r14.onMeasured(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            long r2 = r57.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            boolean r4 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r4 != 0) goto L67
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r11, r0)
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r11, r1)
        L67:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3 r2 = androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3.INSTANCE
            java.lang.Object r0 = r10.invoke(r0, r1, r2)
            r5 = r0
            androidx.compose.ui.layout.MeasureResult r5 = (androidx.compose.ui.layout.MeasureResult) r5
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
            int r12 = -r7
            int r13 = r13 + r45
            if (r52 == 0) goto L84
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L86
        L84:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L86:
            r16 = r0
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r19 = new androidx.compose.foundation.lazy.grid.LazyGridMeasureResult
            r0 = r19
            r6 = 0
            r14 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = r60
            r8 = r56
            r9 = r58
            r10 = r63
            r15 = r55
            r17 = r45
            r18 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r19
        La4:
            int r1 = java.lang.Math.round(r49)
            int r2 = r48 - r1
            r15 = 0
            if (r47 != 0) goto Lb1
            if (r2 >= 0) goto Lb1
            int r1 = r1 + r2
            r2 = r15
        Lb1:
            kotlin.collections.ArrayDeque r9 = new kotlin.collections.ArrayDeque
            r9.<init>()
            int r5 = -r7
            if (r46 >= 0) goto Lbc
            r3 = r46
            goto Lbd
        Lbc:
            r3 = r15
        Lbd:
            int r3 = r3 + r5
            int r2 = r2 + r3
            r4 = r2
            r2 = r47
        Lc2:
            if (r4 >= 0) goto Ld5
            if (r2 <= 0) goto Ld5
            int r2 = r2 + (-1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r6 = r0.getAndMeasure(r2)
            r9.add(r15, r6)
            int r6 = r6.getMainAxisSizeWithSpacings()
            int r4 = r4 + r6
            goto Lc2
        Ld5:
            if (r4 >= r3) goto Ld9
            int r1 = r1 + r4
            r4 = r3
        Ld9:
            int r4 = r4 - r3
            int r6 = r13 + r45
            r47 = r2
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r15)
            int r15 = -r4
            r18 = r47
            r17 = r4
            r19 = r5
            r4 = r15
            r15 = 0
            r16 = 0
        Led:
            int r5 = r9.size()
            r30 = 1
            if (r15 >= r5) goto L10d
            if (r4 < r2) goto Lfd
            r9.remove(r15)
            r16 = r30
            goto Led
        Lfd:
            int r18 = r18 + 1
            java.lang.Object r5 = r9.get(r15)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r5 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r5
            int r5 = r5.getMainAxisSizeWithSpacings()
            int r4 = r4 + r5
            int r15 = r15 + 1
            goto Led
        L10d:
            r5 = r4
            r31 = r16
            r15 = r18
            r4 = r47
        L114:
            if (r15 >= r14) goto L167
            if (r5 < r2) goto L120
            if (r5 <= 0) goto L120
            boolean r16 = r9.isEmpty()
            if (r16 == 0) goto L167
        L120:
            r47 = r2
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r2 = r0.getAndMeasure(r15)
            boolean r16 = r2.isEmpty()
            if (r16 == 0) goto L12d
            goto L167
        L12d:
            int r16 = r2.getMainAxisSizeWithSpacings()
            int r5 = r5 + r16
            if (r5 > r3) goto L157
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r16 = r2.getItems()
            java.lang.Object r16 = kotlin.collections.ArraysKt.last(r16)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r16 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r16
            r18 = r3
            int r3 = r16.getIndex()
            r16 = r4
            int r4 = r14 + (-1)
            if (r3 == r4) goto L15b
            int r3 = r15 + 1
            int r2 = r2.getMainAxisSizeWithSpacings()
            int r17 = r17 - r2
            r4 = r3
            r31 = r30
            goto L160
        L157:
            r18 = r3
            r16 = r4
        L15b:
            r9.add(r2)
            r4 = r16
        L160:
            int r15 = r15 + 1
            r2 = r47
            r3 = r18
            goto L114
        L167:
            r16 = r4
            if (r5 >= r13) goto L197
            int r2 = r13 - r5
            int r17 = r17 - r2
            int r5 = r5 + r2
            r4 = r16
            r3 = r17
        L174:
            if (r3 >= r7) goto L18c
            if (r4 <= 0) goto L18c
            int r4 = r4 + (-1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r15 = r0.getAndMeasure(r4)
            r47 = r4
            r4 = 0
            r9.add(r4, r15)
            int r4 = r15.getMainAxisSizeWithSpacings()
            int r3 = r3 + r4
            r4 = r47
            goto L174
        L18c:
            int r1 = r1 + r2
            if (r3 >= 0) goto L194
            int r1 = r1 + r3
            int r5 = r5 + r3
            r15 = r5
            r5 = 0
            goto L19a
        L194:
            r15 = r5
            r5 = r3
            goto L19a
        L197:
            r15 = r5
            r5 = r17
        L19a:
            int r2 = java.lang.Math.round(r49)
            int r2 = kotlin.math.MathKt.getSign(r2)
            int r3 = kotlin.math.MathKt.getSign(r1)
            if (r2 != r3) goto L1b9
            int r2 = java.lang.Math.round(r49)
            int r2 = java.lang.Math.abs(r2)
            int r3 = java.lang.Math.abs(r1)
            if (r2 < r3) goto L1b9
            float r1 = (float) r1
            r4 = r1
            goto L1bb
        L1b9:
            r4 = r49
        L1bb:
            if (r5 < 0) goto L457
            int r3 = -r5
            java.lang.Object r1 = r9.first()
            r16 = r1
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r16 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r16
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r1 = r16.getItems()
            java.lang.Object r1 = kotlin.collections.ArraysKt.firstOrNull(r1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r1 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r1
            if (r1 == 0) goto L1d8
            int r1 = r1.getIndex()
            r2 = r1
            goto L1d9
        L1d8:
            r2 = 0
        L1d9:
            java.lang.Object r1 = r9.lastOrNull()
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r1 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r1
            if (r1 == 0) goto L1f6
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r1 = r1.getItems()
            if (r1 == 0) goto L1f6
            java.lang.Object r1 = kotlin.collections.ArraysKt.lastOrNull(r1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r1 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r1
            if (r1 == 0) goto L1f6
            int r1 = r1.getIndex()
            r17 = r3
            goto L1f9
        L1f6:
            r17 = r3
            r1 = 0
        L1f9:
            int r3 = r59.size()
            r18 = 0
            r20 = r18
            r10 = 0
        L202:
            if (r10 >= r3) goto L26d
            java.lang.Object r21 = r8.get(r10)
            java.lang.Number r21 = (java.lang.Number) r21
            r47 = r3
            int r3 = r21.intValue()
            if (r3 < 0) goto L24e
            if (r3 >= r2) goto L24e
            r49 = r4
            int r4 = r0.spanOf(r3)
            r21 = r1
            r1 = 0
            long r22 = r0.m826childConstraintsJhjzzOo$foundation_release(r1, r4)
            r24 = 0
            r13 = r21
            r1 = r42
            r32 = r2
            r2 = r3
            r21 = r47
            r3 = r24
            r33 = r49
            r35 = r6
            r34 = r19
            r19 = r5
            r5 = r22
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r1 = r1.mo795getAndMeasurehBUhpc(r2, r3, r4, r5)
            if (r20 != 0) goto L246
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            goto L248
        L246:
            r2 = r20
        L248:
            r2.add(r1)
            r20 = r2
            goto L25b
        L24e:
            r21 = r47
            r13 = r1
            r32 = r2
            r33 = r4
            r35 = r6
            r34 = r19
            r19 = r5
        L25b:
            int r10 = r10 + 1
            r1 = r13
            r5 = r19
            r3 = r21
            r2 = r32
            r4 = r33
            r19 = r34
            r6 = r35
            r13 = r43
            goto L202
        L26d:
            r13 = r1
            r32 = r2
            r33 = r4
            r35 = r6
            r34 = r19
            r19 = r5
            if (r20 != 0) goto L27e
            java.util.List r20 = kotlin.collections.CollectionsKt.emptyList()
        L27e:
            r36 = r20
            int r10 = r59.size()
            r5 = 0
        L285:
            if (r5 >= r10) goto L2c7
            java.lang.Object r1 = r8.get(r5)
            java.lang.Number r1 = (java.lang.Number) r1
            int r2 = r1.intValue()
            int r1 = r13 + 1
            if (r1 > r2) goto L2c0
            if (r2 >= r14) goto L2c0
            int r4 = r0.spanOf(r2)
            r6 = 0
            long r20 = r0.m826childConstraintsJhjzzOo$foundation_release(r6, r4)
            r3 = 0
            r1 = r42
            r22 = r5
            r23 = r6
            r5 = r20
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r1 = r1.mo795getAndMeasurehBUhpc(r2, r3, r4, r5)
            if (r18 != 0) goto L2b8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r18 = r2
            java.util.List r18 = (java.util.List) r18
        L2b8:
            r2 = r18
            r2.add(r1)
            r18 = r2
            goto L2c4
        L2c0:
            r22 = r5
            r23 = 0
        L2c4:
            int r5 = r22 + 1
            goto L285
        L2c7:
            r23 = 0
            if (r18 != 0) goto L2cf
            java.util.List r18 = kotlin.collections.CollectionsKt.emptyList()
        L2cf:
            r37 = r18
            if (r7 > 0) goto L2db
            if (r46 >= 0) goto L2d6
            goto L2db
        L2d6:
            r38 = r16
            r39 = r19
            goto L30c
        L2db:
            int r0 = r9.size()
            r5 = r19
            r4 = r23
        L2e3:
            if (r4 >= r0) goto L308
            java.lang.Object r1 = r9.get(r4)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r1 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r1
            int r1 = r1.getMainAxisSizeWithSpacings()
            if (r5 == 0) goto L308
            if (r1 > r5) goto L308
            r2 = r9
            java.util.List r2 = (java.util.List) r2
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            if (r4 == r2) goto L308
            int r5 = r5 - r1
            int r4 = r4 + 1
            java.lang.Object r1 = r9.get(r4)
            r16 = r1
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r16 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) r16
            goto L2e3
        L308:
            r39 = r5
            r38 = r16
        L30c:
            if (r52 == 0) goto L313
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r50)
            goto L317
        L313:
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r11, r15)
        L317:
            r10 = r0
            if (r52 == 0) goto L31f
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r11, r15)
            goto L323
        L31f:
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r50)
        L323:
            r8 = r0
            r0 = r9
            java.util.List r0 = (java.util.List) r0
            r1 = r36
            r2 = r37
            r3 = r10
            r4 = r8
            r5 = r15
            r6 = r43
            r7 = r17
            r9 = r8
            r8 = r52
            r41 = r9
            r9 = r53
            r44 = r10
            r10 = r54
            r47 = r13
            r13 = r11
            r11 = r55
            r12 = r56
            java.util.List r0 = calculateItemsOffsets(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r4 = r33
            int r1 = (int) r4
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r20 = r42.getKeyIndexMap()
            r21 = r42
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r21 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r21
            r2 = 0
            r25 = 0
            r3 = r23
            r15 = r57
            r16 = r1
            r17 = r44
            r18 = r41
            r19 = r0
            r22 = r52
            r23 = r2
            r24 = r58
            r26 = r39
            r27 = r5
            r28 = r60
            r29 = r62
            r15.onMeasured(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            long r1 = r57.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r6 = androidx.compose.ui.unit.IntSize.Companion
            long r6 = r6.m6474getZeroYbymL2g()
            boolean r6 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r1, r6)
            if (r6 != 0) goto L3c2
            if (r52 == 0) goto L388
            r10 = r41
            goto L38a
        L388:
            r10 = r44
        L38a:
            int r6 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            r7 = r44
            int r6 = java.lang.Math.max(r7, r6)
            int r6 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r13, r6)
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            r2 = r41
            int r1 = java.lang.Math.max(r2, r1)
            int r8 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r13, r1)
            if (r52 == 0) goto L3aa
            r1 = r8
            goto L3ab
        L3aa:
            r1 = r6
        L3ab:
            if (r1 == r10) goto L3c0
            int r2 = r0.size()
            r15 = r3
        L3b2:
            if (r15 >= r2) goto L3c0
            java.lang.Object r7 = r0.get(r15)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r7 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r7
            r7.updateMainAxisLayoutSize(r1)
            int r15 = r15 + 1
            goto L3b2
        L3c0:
            r10 = r6
            goto L3c8
        L3c2:
            r2 = r41
            r7 = r44
            r8 = r2
            r10 = r7
        L3c8:
            int r1 = r40 + (-1)
            r2 = r47
            if (r2 != r1) goto L3d5
            r1 = r43
            if (r5 <= r1) goto L3d3
            goto L3d5
        L3d3:
            r30 = r3
        L3d5:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$6 r6 = new androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$6
            r7 = r61
            r6.<init>(r0, r7)
            r7 = r64
            java.lang.Object r1 = r7.invoke(r1, r5, r6)
            r5 = r1
            androidx.compose.ui.layout.MeasureResult r5 = (androidx.compose.ui.layout.MeasureResult) r5
            boolean r1 = r36.isEmpty()
            if (r1 == 0) goto L3fb
            boolean r1 = r37.isEmpty()
            if (r1 == 0) goto L3fb
            r11 = r0
            goto L42a
        L3fb:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = r0.size()
            r1.<init>(r6)
            int r6 = r0.size()
            r15 = r3
        L409:
            if (r15 >= r6) goto L427
            java.lang.Object r3 = r0.get(r15)
            r7 = r3
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r7 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r7
            int r7 = r7.getIndex()
            r8 = r32
            if (r8 > r7) goto L422
            if (r7 > r2) goto L422
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r3)
        L422:
            int r15 = r15 + 1
            r32 = r8
            goto L409
        L427:
            java.util.List r1 = (java.util.List) r1
            r11 = r1
        L42a:
            if (r52 == 0) goto L42f
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L431
        L42f:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L431:
            r16 = r0
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r19 = new androidx.compose.foundation.lazy.grid.LazyGridMeasureResult
            r0 = r19
            r1 = r38
            r2 = r39
            r3 = r30
            r6 = r31
            r7 = r60
            r8 = r56
            r9 = r58
            r10 = r63
            r12 = r34
            r13 = r35
            r14 = r40
            r15 = r55
            r17 = r45
            r18 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r19
        L457:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative initial offset"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L463:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative afterContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L46f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative beforeContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
