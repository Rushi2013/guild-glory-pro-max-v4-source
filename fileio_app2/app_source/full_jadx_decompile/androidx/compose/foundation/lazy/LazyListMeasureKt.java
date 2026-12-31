package androidx.compose.foundation.lazy;
/* compiled from: LazyListMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\\\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002\u001a4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002\u001a£\u0002\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u0002012\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u00102\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010!2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092/\u0010:\u001a+\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>0<¢\u0006\u0002\b?\u0012\u0004\u0012\u00020@0;H\u0000ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, d2 = {"calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "items", "", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "createItemsAfterList", "visibleItems", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemsCount", "beyondBoundsItemCount", "pinnedItems", "consumedScroll", "", "isLookingAhead", "lastPostLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "createItemsBeforeList", "currentFirstItemIndex", "measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "constraints", "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "hasLookaheadPassOccurred", "postLookaheadLayoutInfo", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-x0Ok8Vo", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListMeasureKt {
    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> calculateItemsOffsets(java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r14, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r15, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r16, int r17, int r18, int r19, int r20, int r21, boolean r22, androidx.compose.foundation.layout.Arrangement.Vertical r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, boolean r25, androidx.compose.ui.unit.Density r26) {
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
            java.lang.String r1 = "non-zero itemsScrollOffset"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2d:
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r14.size()
            int r10 = r15.size()
            int r9 = r9 + r10
            int r10 = r16.size()
            int r9 = r9 + r10
            r8.<init>(r9)
            if (r5 == 0) goto Lf7
            boolean r5 = r15.isEmpty()
            if (r5 == 0) goto Leb
            boolean r5 = r16.isEmpty()
            if (r5 == 0) goto Leb
            int r5 = r14.size()
            int[] r9 = new int[r5]
            r10 = r7
        L55:
            if (r10 >= r5) goto L6a
            int r11 = calculateItemsOffsets$reverseAware(r10, r4, r5)
            java.lang.Object r11 = r14.get(r11)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r11 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r11
            int r11 = r11.getSize()
            r9[r10] = r11
            int r10 = r10 + 1
            goto L55
        L6a:
            int[] r10 = new int[r5]
            r11 = r7
        L6d:
            if (r11 >= r5) goto L74
            r10[r11] = r7
            int r11 = r11 + 1
            goto L6d
        L74:
            if (r22 == 0) goto L8a
            if (r3 == 0) goto L7e
            r7 = r26
            r3.arrange(r7, r6, r9, r10)
            goto L9f
        L7e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null verticalArrangement when isVertical == true"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L8a:
            r7 = r26
            if (r24 == 0) goto Ldf
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r19 = r24
            r20 = r26
            r21 = r6
            r22 = r9
            r23 = r3
            r24 = r10
            r19.arrange(r20, r21, r22, r23, r24)
        L9f:
            kotlin.ranges.IntRange r3 = kotlin.collections.ArraysKt.getIndices(r10)
            kotlin.ranges.IntProgression r3 = (kotlin.ranges.IntProgression) r3
            if (r4 != 0) goto La8
            goto Lac
        La8:
            kotlin.ranges.IntProgression r3 = kotlin.ranges.RangesKt.reversed(r3)
        Lac:
            int r7 = r3.getFirst()
            int r9 = r3.getLast()
            int r3 = r3.getStep()
            if (r3 <= 0) goto Lbc
            if (r7 <= r9) goto Lc0
        Lbc:
            if (r3 >= 0) goto L14e
            if (r9 > r7) goto L14e
        Lc0:
            r11 = r10[r7]
            int r12 = calculateItemsOffsets$reverseAware(r7, r4, r5)
            java.lang.Object r12 = r14.get(r12)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r12 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r12
            if (r4 == 0) goto Ld5
            int r11 = r6 - r11
            int r13 = r12.getSize()
            int r11 = r11 - r13
        Ld5:
            r12.position(r11, r1, r2)
            r8.add(r12)
            if (r7 == r9) goto L14e
            int r7 = r7 + r3
            goto Lc0
        Ldf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null horizontalArrangement when isVertical == false"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Leb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "no extra items"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lf7:
            int r3 = r15.size()
            r5 = r21
            r4 = r7
        Lfe:
            if (r4 >= r3) goto L115
            r6 = r15
            java.lang.Object r9 = r15.get(r4)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r9 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r9
            int r10 = r9.getMainAxisSizeWithSpacings()
            int r5 = r5 - r10
            r9.position(r5, r1, r2)
            r8.add(r9)
            int r4 = r4 + 1
            goto Lfe
        L115:
            int r3 = r14.size()
            r4 = r21
            r5 = r7
        L11c:
            if (r5 >= r3) goto L132
            java.lang.Object r6 = r14.get(r5)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r6 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r6
            r6.position(r4, r1, r2)
            r8.add(r6)
            int r6 = r6.getMainAxisSizeWithSpacings()
            int r4 = r4 + r6
            int r5 = r5 + 1
            goto L11c
        L132:
            int r0 = r16.size()
        L136:
            if (r7 >= r0) goto L14e
            r3 = r16
            java.lang.Object r5 = r3.get(r7)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r5 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r5
            r5.position(r4, r1, r2)
            r8.add(r5)
            int r5 = r5.getMainAxisSizeWithSpacings()
            int r4 = r4 + r5
            int r7 = r7 + 1
            goto L136
        L14e:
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

    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> createItemsAfterList(java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r18, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r19, int r20, int r21, java.util.List<java.lang.Integer> r22, float r23, boolean r24, androidx.compose.foundation.lazy.LazyListLayoutInfo r25) {
            r0 = r20
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r18)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r1 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r1
            int r1 = r1.getIndex()
            int r1 = r1 + r21
            int r2 = r0 + (-1)
            int r1 = java.lang.Math.min(r1, r2)
            java.lang.Object r3 = kotlin.collections.CollectionsKt.last(r18)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r3 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r3
            int r3 = r3.getIndex()
            int r3 = r3 + 1
            r4 = 0
            if (r3 > r1) goto L42
            r5 = r4
        L24:
            if (r5 != 0) goto L2d
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
        L2d:
            r11 = r5
            r9 = 2
            r10 = 0
            r7 = 0
            r5 = r19
            r6 = r3
            androidx.compose.foundation.lazy.LazyListMeasuredItem r5 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r5, r6, r7, r9, r10)
            r11.add(r5)
            if (r3 == r1) goto L43
            int r3 = r3 + 1
            r5 = r11
            goto L24
        L42:
            r11 = r4
        L43:
            r3 = 0
            if (r24 == 0) goto L17a
            if (r25 == 0) goto L17a
            java.util.List r5 = r25.getVisibleItemsInfo()
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L17a
            java.util.List r5 = r25.getVisibleItemsInfo()
            int r6 = r5.size()
            int r6 = r6 + (-1)
        L5e:
            r7 = -1
            if (r7 >= r6) goto L87
            java.lang.Object r7 = r5.get(r6)
            androidx.compose.foundation.lazy.LazyListItemInfo r7 = (androidx.compose.foundation.lazy.LazyListItemInfo) r7
            int r7 = r7.getIndex()
            if (r7 <= r1) goto L84
            if (r6 == 0) goto L7d
            int r7 = r6 + (-1)
            java.lang.Object r7 = r5.get(r7)
            androidx.compose.foundation.lazy.LazyListItemInfo r7 = (androidx.compose.foundation.lazy.LazyListItemInfo) r7
            int r7 = r7.getIndex()
            if (r7 > r1) goto L84
        L7d:
            java.lang.Object r5 = r5.get(r6)
            androidx.compose.foundation.lazy.LazyListItemInfo r5 = (androidx.compose.foundation.lazy.LazyListItemInfo) r5
            goto L88
        L84:
            int r6 = r6 + (-1)
            goto L5e
        L87:
            r5 = r4
        L88:
            java.util.List r6 = r25.getVisibleItemsInfo()
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r6)
            androidx.compose.foundation.lazy.LazyListItemInfo r6 = (androidx.compose.foundation.lazy.LazyListItemInfo) r6
            if (r5 == 0) goto Le2
            int r5 = r5.getIndex()
            int r7 = r6.getIndex()
            int r2 = java.lang.Math.min(r7, r2)
            if (r5 > r2) goto Le2
        La2:
            if (r11 == 0) goto Lc0
            int r7 = r11.size()
            r8 = r3
        La9:
            if (r8 >= r7) goto Lbc
            java.lang.Object r9 = r11.get(r8)
            r10 = r9
            androidx.compose.foundation.lazy.LazyListMeasuredItem r10 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r10
            int r10 = r10.getIndex()
            if (r10 != r5) goto Lb9
            goto Lbd
        Lb9:
            int r8 = r8 + 1
            goto La9
        Lbc:
            r9 = r4
        Lbd:
            androidx.compose.foundation.lazy.LazyListMeasuredItem r9 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r9
            goto Lc1
        Lc0:
            r9 = r4
        Lc1:
            if (r9 != 0) goto Ldd
            if (r11 != 0) goto Lcd
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11 = r7
            java.util.List r11 = (java.util.List) r11
        Lcd:
            r16 = 2
            r17 = 0
            r14 = 0
            r12 = r19
            r13 = r5
            androidx.compose.foundation.lazy.LazyListMeasuredItem r7 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r12, r13, r14, r16, r17)
            r11.add(r7)
        Ldd:
            if (r5 == r2) goto Le2
            int r5 = r5 + 1
            goto La2
        Le2:
            int r2 = r25.getViewportEndOffset()
            int r5 = r6.getOffset()
            int r2 = r2 - r5
            int r5 = r6.getSize()
            int r2 = r2 - r5
            float r2 = (float) r2
            float r2 = r2 - r23
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 <= 0) goto L17a
            int r5 = r6.getIndex()
            int r5 = r5 + 1
            r6 = r3
        Lff:
            if (r5 >= r0) goto L17a
            float r7 = (float) r6
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 >= 0) goto L17a
            if (r5 > r1) goto L128
            int r7 = r18.size()
            r8 = r3
        L10d:
            if (r8 >= r7) goto L122
            r9 = r18
            java.lang.Object r10 = r9.get(r8)
            r12 = r10
            androidx.compose.foundation.lazy.LazyListMeasuredItem r12 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r12
            int r12 = r12.getIndex()
            if (r12 != r5) goto L11f
            goto L125
        L11f:
            int r8 = r8 + 1
            goto L10d
        L122:
            r9 = r18
            r10 = r4
        L125:
            androidx.compose.foundation.lazy.LazyListMeasuredItem r10 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r10
            goto L149
        L128:
            r9 = r18
            if (r11 == 0) goto L148
            int r7 = r11.size()
            r8 = r3
        L131:
            if (r8 >= r7) goto L144
            java.lang.Object r10 = r11.get(r8)
            r12 = r10
            androidx.compose.foundation.lazy.LazyListMeasuredItem r12 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r12
            int r12 = r12.getIndex()
            if (r12 != r5) goto L141
            goto L145
        L141:
            int r8 = r8 + 1
            goto L131
        L144:
            r10 = r4
        L145:
            androidx.compose.foundation.lazy.LazyListMeasuredItem r10 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r10
            goto L149
        L148:
            r10 = r4
        L149:
            if (r10 == 0) goto L153
            int r5 = r5 + 1
            int r7 = r10.getMainAxisSizeWithSpacings()
        L151:
            int r6 = r6 + r7
            goto Lff
        L153:
            if (r11 != 0) goto L15d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11 = r7
            java.util.List r11 = (java.util.List) r11
        L15d:
            r16 = 2
            r17 = 0
            r14 = 0
            r12 = r19
            r13 = r5
            androidx.compose.foundation.lazy.LazyListMeasuredItem r7 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r12, r13, r14, r16, r17)
            r11.add(r7)
            int r5 = r5 + 1
            java.lang.Object r7 = kotlin.collections.CollectionsKt.last(r11)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r7 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r7
            int r7 = r7.getMainAxisSizeWithSpacings()
            goto L151
        L17a:
            if (r11 == 0) goto L192
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r11)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r0
            int r0 = r0.getIndex()
            if (r0 <= r1) goto L192
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r11)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r0
            int r1 = r0.getIndex()
        L192:
            int r0 = r22.size()
        L196:
            if (r3 >= r0) goto L1c0
            r2 = r22
            java.lang.Object r4 = r2.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r6 = r4.intValue()
            if (r6 <= r1) goto L1bd
            if (r11 != 0) goto L1b0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r11 = r4
            java.util.List r11 = (java.util.List) r11
        L1b0:
            r9 = 2
            r10 = 0
            r7 = 0
            r5 = r19
            androidx.compose.foundation.lazy.LazyListMeasuredItem r4 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r5, r6, r7, r9, r10)
            r11.add(r4)
        L1bd:
            int r3 = r3 + 1
            goto L196
        L1c0:
            if (r11 != 0) goto L1c6
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
        L1c6:
            return r11
    }

    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> createItemsBeforeList(int r8, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r9, int r10, java.util.List<java.lang.Integer> r11) {
            r0 = 0
            int r10 = r8 - r10
            int r10 = java.lang.Math.max(r0, r10)
            int r8 = r8 + (-1)
            r0 = 0
            if (r10 > r8) goto L27
        Lc:
            if (r0 != 0) goto L15
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
        L15:
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r9
            r2 = r8
            androidx.compose.foundation.lazy.LazyListMeasuredItem r1 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r1, r2, r3, r5, r6)
            r0.add(r1)
            if (r8 == r10) goto L27
            int r8 = r8 + (-1)
            goto Lc
        L27:
            int r8 = r11.size()
            int r8 = r8 + (-1)
            if (r8 < 0) goto L58
        L2f:
            int r1 = r8 + (-1)
            java.lang.Object r8 = r11.get(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r3 = r8.intValue()
            if (r3 >= r10) goto L53
            if (r0 != 0) goto L47
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r0 = r8
            java.util.List r0 = (java.util.List) r0
        L47:
            r6 = 2
            r7 = 0
            r4 = 0
            r2 = r9
            androidx.compose.foundation.lazy.LazyListMeasuredItem r8 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r2, r3, r4, r6, r7)
            r0.add(r8)
        L53:
            if (r1 >= 0) goto L56
            goto L58
        L56:
            r8 = r1
            goto L2f
        L58:
            if (r0 != 0) goto L5e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L5e:
            return r0
    }

    /* renamed from: measureLazyList-x0Ok8Vo  reason: not valid java name */
    public static final androidx.compose.foundation.lazy.LazyListMeasureResult m788measureLazyListx0Ok8Vo(int r39, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r40, int r41, int r42, int r43, int r44, int r45, int r46, float r47, long r48, boolean r50, java.util.List<java.lang.Integer> r51, androidx.compose.foundation.layout.Arrangement.Vertical r52, androidx.compose.foundation.layout.Arrangement.Horizontal r53, boolean r54, androidx.compose.ui.unit.Density r55, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r56, int r57, java.util.List<java.lang.Integer> r58, boolean r59, boolean r60, androidx.compose.foundation.lazy.LazyListLayoutInfo r61, kotlinx.coroutines.CoroutineScope r62, androidx.compose.runtime.MutableState<kotlin.Unit> r63, androidx.compose.ui.graphics.GraphicsContext r64, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> r65) {
            r15 = r39
            r8 = r40
            r9 = r41
            r10 = r42
            r11 = r48
            r7 = r60
            r6 = r65
            if (r10 < 0) goto L4a0
            if (r43 < 0) goto L494
            if (r15 > 0) goto La8
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r48)
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r48)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r17 = r2
            java.util.List r17 = (java.util.List) r17
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r18 = r40.getKeyIndexMap()
            r19 = r8
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r19 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r19
            r24 = 0
            r25 = 0
            r14 = 0
            r22 = 1
            r13 = r56
            r15 = r0
            r16 = r1
            r20 = r50
            r21 = r60
            r23 = r59
            r26 = r62
            r27 = r64
            r13.onMeasured(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            if (r7 != 0) goto L68
            long r2 = r56.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            boolean r4 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r4 != 0) goto L68
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r11, r0)
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r11, r1)
        L68:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3 r2 = androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3.INSTANCE
            java.lang.Object r0 = r6.invoke(r0, r1, r2)
            r5 = r0
            androidx.compose.ui.layout.MeasureResult r5 = (androidx.compose.ui.layout.MeasureResult) r5
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
            int r13 = -r10
            int r14 = r9 + r43
            if (r50 == 0) goto L85
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L87
        L85:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L87:
            r17 = r0
            long r10 = r40.m797getChildConstraintsmsEJaDk()
            androidx.compose.foundation.lazy.LazyListMeasureResult r21 = new androidx.compose.foundation.lazy.LazyListMeasureResult
            r0 = r21
            r15 = 0
            r20 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = r62
            r9 = r55
            r16 = r54
            r18 = r43
            r19 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r21
        La8:
            r13 = 0
            r0 = r45
            if (r0 < r15) goto Lb1
            int r0 = r15 + (-1)
            r1 = r13
            goto Lb3
        Lb1:
            r1 = r46
        Lb3:
            int r2 = java.lang.Math.round(r47)
            int r1 = r1 - r2
            if (r0 != 0) goto Lc0
            if (r1 >= 0) goto Lc0
            int r2 = r2 + r1
            r14 = r2
            r1 = r13
            goto Lc1
        Lc0:
            r14 = r2
        Lc1:
            kotlin.collections.ArrayDeque r5 = new kotlin.collections.ArrayDeque
            r5.<init>()
            int r4 = -r10
            if (r44 >= 0) goto Lcc
            r2 = r44
            goto Lcd
        Lcc:
            r2 = r13
        Lcd:
            int r2 = r2 + r4
            int r1 = r1 + r2
            r3 = r1
            r1 = r13
        Ld1:
            if (r3 >= 0) goto L112
            if (r0 <= 0) goto L112
            int r16 = r0 + (-1)
            r17 = 2
            r18 = 0
            r19 = 0
            r0 = r40
            r31 = r1
            r1 = r16
            r32 = r2
            r33 = r3
            r2 = r19
            r34 = r4
            r4 = r17
            r11 = r5
            r5 = r18
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r0, r1, r2, r4, r5)
            r11.add(r13, r0)
            int r1 = r0.getCrossAxisSize()
            r2 = r31
            int r1 = java.lang.Math.max(r2, r1)
            int r0 = r0.getMainAxisSizeWithSpacings()
            r3 = r33
            int r3 = r3 + r0
            r5 = r11
            r0 = r16
            r2 = r32
            r4 = r34
            r11 = r48
            goto Ld1
        L112:
            r32 = r2
            r34 = r4
            r11 = r5
            r2 = r1
            r12 = r32
            if (r3 >= r12) goto L11e
            int r14 = r14 + r3
            r3 = r12
        L11e:
            int r3 = r3 - r12
            int r5 = r9 + r43
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r13)
            int r1 = -r3
            r45 = r0
            r16 = r45
            r17 = r13
        L12c:
            int r0 = r11.size()
            r32 = 1
            if (r13 >= r0) goto L14c
            if (r1 < r4) goto L13c
            r11.remove(r13)
            r17 = r32
            goto L12c
        L13c:
            int r16 = r16 + 1
            java.lang.Object r0 = r11.get(r13)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r0
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r1 = r1 + r0
            int r13 = r13 + 1
            goto L12c
        L14c:
            r13 = r45
            r33 = r17
            r38 = r2
            r2 = r1
            r1 = r16
            r16 = r3
            r3 = r38
        L159:
            if (r1 >= r15) goto L1b5
            if (r2 < r4) goto L165
            if (r2 <= 0) goto L165
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L1b5
        L165:
            r17 = 2
            r18 = 0
            r19 = 0
            r0 = r40
            r45 = r1
            r35 = r2
            r36 = r3
            r2 = r19
            r19 = r4
            r4 = r17
            r37 = r5
            r5 = r18
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r0, r1, r2, r4, r5)
            int r1 = r0.getMainAxisSizeWithSpacings()
            r2 = r35
            int r2 = r2 + r1
            if (r2 > r12) goto L19e
            int r1 = r15 + (-1)
            r5 = r45
            if (r5 == r1) goto L1a0
            int r1 = r5 + 1
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r16 = r16 - r0
            r13 = r1
            r33 = r32
            r3 = r36
            goto L1ae
        L19e:
            r5 = r45
        L1a0:
            int r1 = r0.getCrossAxisSize()
            r3 = r36
            int r1 = java.lang.Math.max(r3, r1)
            r11.add(r0)
            r3 = r1
        L1ae:
            int r1 = r5 + 1
            r4 = r19
            r5 = r37
            goto L159
        L1b5:
            r37 = r5
            r5 = r1
            if (r2 >= r9) goto L210
            int r12 = r9 - r2
            int r16 = r16 - r12
            int r17 = r2 + r12
            r0 = r13
            r4 = r16
            r13 = r3
        L1c4:
            if (r4 >= r10) goto L1f7
            if (r0 <= 0) goto L1f7
            int r16 = r0 + (-1)
            r18 = 2
            r19 = 0
            r2 = 0
            r0 = r40
            r1 = r16
            r20 = r4
            r4 = r18
            r9 = r5
            r5 = r19
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r0, r1, r2, r4, r5)
            r5 = 0
            r11.add(r5, r0)
            int r1 = r0.getCrossAxisSize()
            int r13 = java.lang.Math.max(r13, r1)
            int r0 = r0.getMainAxisSizeWithSpacings()
            int r4 = r20 + r0
            r5 = r9
            r0 = r16
            r9 = r41
            goto L1c4
        L1f7:
            r20 = r4
            r9 = r5
            r5 = 0
            int r12 = r12 + r14
            if (r20 >= 0) goto L208
            int r12 = r12 + r20
            int r2 = r17 + r20
            r1 = r5
            r3 = r13
            r13 = r0
            r0 = r12
            r12 = r2
            goto L216
        L208:
            r3 = r13
            r1 = r20
            r13 = r0
            r0 = r12
            r12 = r17
            goto L216
        L210:
            r9 = r5
            r5 = 0
            r12 = r2
            r0 = r14
            r1 = r16
        L216:
            int r2 = java.lang.Math.round(r47)
            int r2 = kotlin.math.MathKt.getSign(r2)
            int r4 = kotlin.math.MathKt.getSign(r0)
            if (r2 != r4) goto L235
            int r2 = java.lang.Math.round(r47)
            int r2 = java.lang.Math.abs(r2)
            int r4 = java.lang.Math.abs(r0)
            if (r2 < r4) goto L235
            float r2 = (float) r0
            r4 = r2
            goto L237
        L235:
            r4 = r47
        L237:
            float r2 = r47 - r4
            r16 = 0
            if (r7 == 0) goto L248
            if (r0 <= r14) goto L248
            int r17 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r17 > 0) goto L248
            int r0 = r0 - r14
            float r0 = (float) r0
            float r0 = r0 + r2
            r14 = r0
            goto L24a
        L248:
            r14 = r16
        L24a:
            if (r1 < 0) goto L488
            int r2 = -r1
            java.lang.Object r0 = r11.first()
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r0
            if (r10 > 0) goto L264
            if (r44 >= 0) goto L258
            goto L264
        L258:
            r5 = r0
            r35 = r1
            r17 = r2
            r46 = r3
            r3 = r57
            r2 = r58
            goto L2a5
        L264:
            int r5 = r11.size()
            r45 = r0
            r0 = 0
        L26b:
            if (r0 >= r5) goto L299
            java.lang.Object r16 = r11.get(r0)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r16 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r16
            r17 = r2
            int r2 = r16.getMainAxisSizeWithSpacings()
            if (r1 == 0) goto L29b
            if (r2 > r1) goto L29b
            r16 = r11
            java.util.List r16 = (java.util.List) r16
            r46 = r3
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r16)
            if (r0 == r3) goto L29d
            int r1 = r1 - r2
            int r0 = r0 + 1
            java.lang.Object r2 = r11.get(r0)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r2 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r2
            r3 = r46
            r45 = r2
            r2 = r17
            goto L26b
        L299:
            r17 = r2
        L29b:
            r46 = r3
        L29d:
            r5 = r45
            r3 = r57
            r2 = r58
            r35 = r1
        L2a5:
            java.util.List r13 = createItemsBeforeList(r13, r8, r3, r2)
            int r0 = r13.size()
            r1 = r46
            r2 = 0
        L2b0:
            if (r2 >= r0) goto L2c7
            java.lang.Object r16 = r13.get(r2)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r16 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r16
            r45 = r0
            int r0 = r16.getCrossAxisSize()
            int r1 = java.lang.Math.max(r1, r0)
            int r2 = r2 + 1
            r0 = r45
            goto L2b0
        L2c7:
            r16 = r11
            java.util.List r16 = (java.util.List) r16
            r0 = r16
            r18 = r1
            r1 = r40
            r23 = r17
            r2 = r39
            r3 = r57
            r45 = r4
            r4 = r58
            r46 = r14
            r31 = 0
            r14 = r5
            r5 = r45
            r10 = r6
            r6 = r60
            r10 = r7
            r7 = r61
            java.util.List r0 = createItemsAfterList(r0, r1, r2, r3, r4, r5, r6, r7)
            int r1 = r0.size()
            r2 = r18
            r5 = r31
        L2f4:
            if (r5 >= r1) goto L307
            java.lang.Object r3 = r0.get(r5)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r3 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r3
            int r3 = r3.getCrossAxisSize()
            int r2 = java.lang.Math.max(r2, r3)
            int r5 = r5 + 1
            goto L2f4
        L307:
            java.lang.Object r1 = r11.first()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r1)
            if (r1 == 0) goto L320
            boolean r1 = r13.isEmpty()
            if (r1 == 0) goto L320
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L320
            r6 = r32
            goto L322
        L320:
            r6 = r31
        L322:
            r3 = r48
            if (r50 == 0) goto L329
            r1 = r2
            r7 = r11
            goto L32b
        L329:
            r7 = r11
            r1 = r12
        L32b:
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r3, r1)
            if (r50 == 0) goto L332
            r2 = r12
        L332:
            int r2 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r3, r2)
            r17 = r13
            r18 = r0
            r19 = r1
            r20 = r2
            r21 = r12
            r22 = r41
            r24 = r50
            r25 = r52
            r26 = r53
            r27 = r54
            r28 = r55
            java.util.List r11 = calculateItemsOffsets(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r13 = r45
            int r0 = (int) r13
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r21 = r40.getKeyIndexMap()
            r22 = r8
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider r22 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider) r22
            r25 = 1
            r16 = r56
            r17 = r0
            r18 = r1
            r19 = r2
            r20 = r11
            r23 = r50
            r24 = r60
            r26 = r59
            r27 = r35
            r28 = r12
            r29 = r62
            r30 = r64
            r16.onMeasured(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            if (r10 != 0) goto L3c8
            r45 = r13
            r16 = r14
            long r13 = r56.m846getMinSizeToFitDisappearingItemsYbymL2g()
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            r47 = r7
            long r7 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r13, r7)
            if (r0 != 0) goto L3ce
            if (r50 == 0) goto L394
            r0 = r2
            goto L395
        L394:
            r0 = r1
        L395:
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r13)
            int r1 = java.lang.Math.max(r1, r5)
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r3, r1)
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r13)
            int r2 = java.lang.Math.max(r2, r5)
            int r2 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r3, r2)
            if (r50 == 0) goto L3b1
            r3 = r2
            goto L3b2
        L3b1:
            r3 = r1
        L3b2:
            if (r3 == r0) goto L3ce
            int r0 = r11.size()
            r5 = r31
        L3ba:
            if (r5 >= r0) goto L3ce
            java.lang.Object r4 = r11.get(r5)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r4 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r4
            r4.updateMainAxisLayoutSize(r3)
            int r5 = r5 + 1
            goto L3ba
        L3c8:
            r47 = r7
            r45 = r13
            r16 = r14
        L3ce:
            r7 = r1
            r8 = r2
            r0 = r51
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3e8
            r0 = r11
            r1 = r40
            r2 = r51
            r3 = r42
            r4 = r7
            r5 = r8
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = androidx.compose.foundation.lazy.LazyListHeadersKt.findOrComposeLazyListHeader(r0, r1, r2, r3, r4, r5)
            goto L3e9
        L3e8:
            r0 = 0
        L3e9:
            if (r9 < r15) goto L3f3
            r1 = r41
            if (r12 <= r1) goto L3f0
            goto L3f3
        L3f0:
            r3 = r31
            goto L3f5
        L3f3:
            r3 = r32
        L3f5:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8 r4 = new androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8
            r5 = r63
            r4.<init>(r11, r0, r10, r5)
            r5 = r65
            java.lang.Object r1 = r5.invoke(r1, r2, r4)
            r5 = r1
            androidx.compose.ui.layout.MeasureResult r5 = (androidx.compose.ui.layout.MeasureResult) r5
            if (r6 == 0) goto L411
            r12 = r11
            goto L457
        L411:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r11.size()
            r1.<init>(r2)
            int r2 = r11.size()
            r13 = r31
        L420:
            if (r13 >= r2) goto L454
            java.lang.Object r4 = r11.get(r13)
            r6 = r4
            androidx.compose.foundation.lazy.LazyListMeasuredItem r6 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r6
            int r7 = r6.getIndex()
            java.lang.Object r8 = r47.first()
            androidx.compose.foundation.lazy.LazyListMeasuredItem r8 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r8
            int r8 = r8.getIndex()
            if (r7 < r8) goto L449
            int r7 = r6.getIndex()
            java.lang.Object r8 = r47.last()
            androidx.compose.foundation.lazy.LazyListMeasuredItem r8 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r8
            int r8 = r8.getIndex()
            if (r7 <= r8) goto L44b
        L449:
            if (r6 != r0) goto L451
        L44b:
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r4)
        L451:
            int r13 = r13 + 1
            goto L420
        L454:
            java.util.List r1 = (java.util.List) r1
            r12 = r1
        L457:
            if (r50 == 0) goto L45c
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L45e
        L45c:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L45e:
            r17 = r0
            long r10 = r40.m797getChildConstraintsmsEJaDk()
            androidx.compose.foundation.lazy.LazyListMeasureResult r21 = new androidx.compose.foundation.lazy.LazyListMeasureResult
            r0 = r21
            r20 = 0
            r1 = r16
            r2 = r35
            r4 = r45
            r6 = r46
            r7 = r33
            r8 = r62
            r9 = r55
            r13 = r34
            r14 = r37
            r15 = r39
            r16 = r54
            r18 = r43
            r19 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r21
        L488:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative currentFirstItemScrollOffset"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L494:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid afterContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L4a0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid beforeContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
