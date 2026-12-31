package androidx.compose.foundation.pager;
/* compiled from: PagerMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002\u001aH\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0015H\u0002\u001a@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0015H\u0002\u001a\u0017\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0082\b\u001a\u008c\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e*\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002\u001aj\u0010\u0014\u001a\u00020\u0004*\u00020\u001f2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010(\u001a\u00020)2\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001añ\u0001\u0010?\u001a\u00020@*\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u0010A\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u0002022\u0006\u0010(\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010:2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010*\u001a\u00020+2\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2/\u0010I\u001a+\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00190\u0015¢\u0006\u0002\bL\u0012\u0004\u0012\u00020M0JH\u0000ø\u0001\u0000¢\u0006\u0004\bN\u0010O\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006P"}, d2 = {"MaxPageOffset", "", "MinPageOffset", "calculateNewCurrentPage", "Landroidx/compose/foundation/pager/MeasuredPage;", "viewportSize", "", "visiblePagesInfo", "", "beforeContentPadding", "afterContentPadding", "itemSize", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageCount", "createPagesAfterList", "currentLastPage", "pagesCount", "beyondViewportPageCount", "pinnedPages", "getAndMeasure", "Lkotlin/Function1;", "createPagesBeforeList", "currentFirstPage", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "calculatePagesOffsets", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseLayout", "", "density", "Landroidx/compose/ui/unit/Density;", "spaceBetweenPages", "pageAvailableSize", "index", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "pagerItemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "visualPageOffset", "Landroidx/compose/ui/unit/IntOffset;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getAndMeasure-SGf7dI0", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "measurePager", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "mainAxisAvailableSize", "currentPage", "currentPageOffset", "constraints", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measurePager-bmk8ZPk", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerMeasureKt {
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    /* renamed from: access$getAndMeasure-SGf7dI0  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.pager.MeasuredPage m921access$getAndMeasureSGf7dI0(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0, int r1, long r2, androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r4, long r5, androidx.compose.foundation.gestures.Orientation r7, androidx.compose.ui.Alignment.Horizontal r8, androidx.compose.ui.Alignment.Vertical r9, androidx.compose.ui.unit.LayoutDirection r10, boolean r11, int r12) {
            androidx.compose.foundation.pager.MeasuredPage r0 = m922getAndMeasureSGf7dI0(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11, r12)
            return r0
    }

    private static final androidx.compose.foundation.pager.MeasuredPage calculateNewCurrentPage(int r15, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r16, int r17, int r18, int r19, androidx.compose.foundation.gestures.snapping.SnapPosition r20, int r21) {
            r0 = r16
            boolean r1 = r16.isEmpty()
            if (r1 == 0) goto La
            r0 = 0
            goto L66
        La:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            r2 = r1
            androidx.compose.foundation.pager.MeasuredPage r2 = (androidx.compose.foundation.pager.MeasuredPage) r2
            int r7 = r2.getOffset()
            int r8 = r2.getIndex()
            r3 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r9 = r20
            r10 = r21
            float r2 = androidx.compose.foundation.gestures.snapping.SnapPositionKt.calculateDistanceToDesiredSnapPosition(r3, r4, r5, r6, r7, r8, r9, r10)
            float r2 = java.lang.Math.abs(r2)
            float r2 = -r2
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r16)
            r4 = 1
            if (r4 > r3) goto L65
        L35:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            androidx.compose.foundation.pager.MeasuredPage r6 = (androidx.compose.foundation.pager.MeasuredPage) r6
            int r11 = r6.getOffset()
            int r12 = r6.getIndex()
            r7 = r15
            r8 = r17
            r9 = r18
            r10 = r19
            r13 = r20
            r14 = r21
            float r6 = androidx.compose.foundation.gestures.snapping.SnapPositionKt.calculateDistanceToDesiredSnapPosition(r7, r8, r9, r10, r11, r12, r13, r14)
            float r6 = java.lang.Math.abs(r6)
            float r6 = -r6
            int r7 = java.lang.Float.compare(r2, r6)
            if (r7 >= 0) goto L60
            r1 = r5
            r2 = r6
        L60:
            if (r4 == r3) goto L65
            int r4 = r4 + 1
            goto L35
        L65:
            r0 = r1
        L66:
            androidx.compose.foundation.pager.MeasuredPage r0 = (androidx.compose.foundation.pager.MeasuredPage) r0
            return r0
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> calculatePagesOffsets(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r16, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r17, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r18, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r19, int r20, int r21, int r22, int r23, int r24, androidx.compose.foundation.gestures.Orientation r25, boolean r26, androidx.compose.ui.unit.Density r27, int r28, int r29) {
            r0 = r17
            r1 = r20
            r2 = r21
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r28
            int r7 = r29 + r6
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r8) goto L18
            r8 = r23
            r14 = r2
            goto L1b
        L18:
            r8 = r23
            r14 = r1
        L1b:
            int r8 = java.lang.Math.min(r14, r8)
            r9 = 0
            r10 = r22
            if (r10 >= r8) goto L26
            r8 = 1
            goto L27
        L26:
            r8 = r9
        L27:
            if (r8 == 0) goto L45
            if (r3 != 0) goto L2c
            goto L45
        L2c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "non-zero pagesScrollOffset="
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L45:
            java.util.ArrayList r15 = new java.util.ArrayList
            int r10 = r17.size()
            int r11 = r18.size()
            int r10 = r10 + r11
            int r11 = r19.size()
            int r10 = r10 + r11
            r15.<init>(r10)
            if (r8 == 0) goto Leb
            boolean r3 = r18.isEmpty()
            if (r3 == 0) goto Ldf
            boolean r3 = r19.isEmpty()
            if (r3 == 0) goto Ldf
            int r3 = r17.size()
            int[] r11 = new int[r3]
            r7 = r9
        L6d:
            if (r7 >= r3) goto L74
            r11[r7] = r29
            int r7 = r7 + 1
            goto L6d
        L74:
            int[] r7 = new int[r3]
            r8 = r9
        L77:
            if (r8 >= r3) goto L7e
            r7[r8] = r9
            int r8 = r8 + 1
            goto L77
        L7e:
            androidx.compose.foundation.layout.Arrangement$Absolute r8 = androidx.compose.foundation.layout.Arrangement.Absolute.INSTANCE
            r9 = r16
            float r6 = r9.mo370toDpu2uoSUM(r6)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r8 = r8.m564spacedBy0680j_4(r6)
            androidx.compose.foundation.gestures.Orientation r6 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r6) goto L94
            r4 = r27
            r8.arrange(r4, r14, r11, r7)
            goto L9f
        L94:
            r4 = r27
            androidx.compose.ui.unit.LayoutDirection r12 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r9 = r27
            r10 = r14
            r13 = r7
            r8.arrange(r9, r10, r11, r12, r13)
        L9f:
            kotlin.ranges.IntRange r4 = kotlin.collections.ArraysKt.getIndices(r7)
            kotlin.ranges.IntProgression r4 = (kotlin.ranges.IntProgression) r4
            if (r5 != 0) goto La8
            goto Lac
        La8:
            kotlin.ranges.IntProgression r4 = kotlin.ranges.RangesKt.reversed(r4)
        Lac:
            int r6 = r4.getFirst()
            int r8 = r4.getLast()
            int r4 = r4.getStep()
            if (r4 <= 0) goto Lbc
            if (r6 <= r8) goto Lc0
        Lbc:
            if (r4 >= 0) goto L134
            if (r8 > r6) goto L134
        Lc0:
            r9 = r7[r6]
            int r10 = calculatePagesOffsets$reverseAware(r6, r5, r3)
            java.lang.Object r10 = r0.get(r10)
            androidx.compose.foundation.pager.MeasuredPage r10 = (androidx.compose.foundation.pager.MeasuredPage) r10
            if (r5 == 0) goto Ld5
            int r9 = r14 - r9
            int r11 = r10.getSize()
            int r9 = r9 - r11
        Ld5:
            r10.position(r9, r1, r2)
            r15.add(r10)
            if (r6 == r8) goto L134
            int r6 = r6 + r4
            goto Lc0
        Ldf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No extra pages"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Leb:
            int r4 = r18.size()
            r6 = r3
            r5 = r9
        Lf1:
            if (r5 >= r4) goto L105
            r8 = r18
            java.lang.Object r10 = r8.get(r5)
            androidx.compose.foundation.pager.MeasuredPage r10 = (androidx.compose.foundation.pager.MeasuredPage) r10
            int r6 = r6 - r7
            r10.position(r6, r1, r2)
            r15.add(r10)
            int r5 = r5 + 1
            goto Lf1
        L105:
            int r4 = r17.size()
            r5 = r9
        L10a:
            if (r5 >= r4) goto L11c
            java.lang.Object r6 = r0.get(r5)
            androidx.compose.foundation.pager.MeasuredPage r6 = (androidx.compose.foundation.pager.MeasuredPage) r6
            r6.position(r3, r1, r2)
            r15.add(r6)
            int r3 = r3 + r7
            int r5 = r5 + 1
            goto L10a
        L11c:
            int r0 = r19.size()
        L120:
            if (r9 >= r0) goto L134
            r4 = r19
            java.lang.Object r5 = r4.get(r9)
            androidx.compose.foundation.pager.MeasuredPage r5 = (androidx.compose.foundation.pager.MeasuredPage) r5
            r5.position(r3, r1, r2)
            r15.add(r5)
            int r3 = r3 + r7
            int r9 = r9 + 1
            goto L120
        L134:
            java.util.List r15 = (java.util.List) r15
            return r15
    }

    private static final int calculatePagesOffsets$reverseAware(int r0, boolean r1, int r2) {
            if (r1 != 0) goto L3
            goto L6
        L3:
            int r2 = r2 - r0
            int r0 = r2 + (-1)
        L6:
            return r0
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> createPagesAfterList(int r4, int r5, int r6, java.util.List<java.lang.Integer> r7, kotlin.jvm.functions.Function1<? super java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage> r8) {
            int r6 = r6 + r4
            int r0 = r5 + (-1)
            int r6 = java.lang.Math.min(r6, r0)
            int r4 = r4 + 1
            r0 = 0
            if (r4 > r6) goto L25
        Lc:
            if (r0 != 0) goto L15
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
        L15:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object r1 = r8.invoke(r1)
            r0.add(r1)
            if (r4 == r6) goto L25
            int r4 = r4 + 1
            goto Lc
        L25:
            int r4 = r7.size()
            r1 = 0
        L2a:
            if (r1 >= r4) goto L53
            java.lang.Object r2 = r7.get(r1)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r3 = r6 + 1
            if (r3 > r2) goto L50
            if (r2 >= r5) goto L50
            if (r0 != 0) goto L45
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
        L45:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r8.invoke(r2)
            r0.add(r2)
        L50:
            int r1 = r1 + 1
            goto L2a
        L53:
            if (r0 != 0) goto L59
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L59:
            return r0
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> createPagesBeforeList(int r3, int r4, java.util.List<java.lang.Integer> r5, kotlin.jvm.functions.Function1<? super java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage> r6) {
            int r4 = r3 - r4
            r0 = 0
            int r4 = java.lang.Math.max(r0, r4)
            int r3 = r3 + (-1)
            r1 = 0
            if (r4 > r3) goto L25
        Lc:
            if (r1 != 0) goto L15
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        L15:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r6.invoke(r2)
            r1.add(r2)
            if (r3 == r4) goto L25
            int r3 = r3 + (-1)
            goto Lc
        L25:
            int r3 = r5.size()
        L29:
            if (r0 >= r3) goto L4e
            java.lang.Object r2 = r5.get(r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 >= r4) goto L4b
            if (r1 != 0) goto L40
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        L40:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r6.invoke(r2)
            r1.add(r2)
        L4b:
            int r0 = r0 + 1
            goto L29
        L4e:
            if (r1 != 0) goto L54
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L54:
            return r1
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    /* renamed from: getAndMeasure-SGf7dI0  reason: not valid java name */
    private static final androidx.compose.foundation.pager.MeasuredPage m922getAndMeasureSGf7dI0(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r14, int r15, long r16, androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r18, long r19, androidx.compose.foundation.gestures.Orientation r21, androidx.compose.ui.Alignment.Horizontal r22, androidx.compose.ui.Alignment.Vertical r23, androidx.compose.ui.unit.LayoutDirection r24, boolean r25, int r26) {
            r1 = r15
            r0 = r18
            java.lang.Object r6 = r0.getKey(r15)
            java.util.List r3 = r14.mo852measure0kLqBqw(r15, r16)
            androidx.compose.foundation.pager.MeasuredPage r13 = new androidx.compose.foundation.pager.MeasuredPage
            r12 = 0
            r0 = r13
            r2 = r26
            r4 = r19
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    /* renamed from: measurePager-bmk8ZPk  reason: not valid java name */
    public static final androidx.compose.foundation.pager.PagerMeasureResult m923measurePagerbmk8ZPk(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r32, int r33, androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r34, int r35, int r36, int r37, int r38, int r39, int r40, long r41, androidx.compose.foundation.gestures.Orientation r43, androidx.compose.ui.Alignment.Vertical r44, androidx.compose.ui.Alignment.Horizontal r45, boolean r46, long r47, int r49, int r50, java.util.List<java.lang.Integer> r51, androidx.compose.foundation.gestures.snapping.SnapPosition r52, androidx.compose.runtime.MutableState<kotlin.Unit> r53, kotlinx.coroutines.CoroutineScope r54, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> r55) {
            r7 = r33
            r6 = r35
            r5 = r36
            r0 = r41
            r4 = r43
            r3 = r50
            r2 = r51
            r15 = r55
            if (r5 < 0) goto L48a
            if (r37 < 0) goto L47e
            int r8 = r49 + r38
            r13 = 0
            int r14 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r13)
            if (r7 > 0) goto L68
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            int r13 = -r5
            int r14 = r6 + r37
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4 r1 = androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4.INSTANCE
            java.lang.Object r0 = r15.invoke(r2, r0, r1)
            r23 = r0
            androidx.compose.ui.layout.MeasureResult r23 = (androidx.compose.ui.layout.MeasureResult) r23
            androidx.compose.foundation.pager.PagerMeasureResult r0 = new androidx.compose.foundation.pager.PagerMeasureResult
            r7 = r0
            r28 = 393216(0x60000, float:5.51013E-40)
            r29 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r9 = r49
            r10 = r38
            r11 = r37
            r12 = r43
            r16 = r50
            r22 = r52
            r27 = r54
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            return r0
        L68:
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r8) goto L73
            int r8 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r41)
            r17 = r8
            goto L75
        L73:
            r17 = r49
        L75:
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 == r8) goto L80
            int r8 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r41)
            r19 = r8
            goto L82
        L80:
            r19 = r49
        L82:
            r20 = 5
            r21 = 0
            r16 = 0
            r18 = 0
            long r21 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r16, r17, r18, r19, r20, r21)
            r8 = r39
            r9 = r40
        L92:
            if (r8 <= 0) goto L9a
            if (r9 <= 0) goto L9a
            int r8 = r8 + (-1)
            int r9 = r9 - r14
            goto L92
        L9a:
            int r9 = r9 * (-1)
            if (r8 < r7) goto La1
            int r8 = r7 + (-1)
            r9 = r13
        La1:
            kotlin.collections.ArrayDeque r12 = new kotlin.collections.ArrayDeque
            r12.<init>()
            int r10 = -r5
            if (r38 >= 0) goto Lac
            r11 = r38
            goto Lad
        Lac:
            r11 = r13
        Lad:
            int r11 = r11 + r10
            int r9 = r9 + r11
            r0 = r13
        Lb0:
            if (r9 >= 0) goto Lfb
            if (r8 <= 0) goto Lfb
            int r1 = r8 + (-1)
            androidx.compose.ui.unit.LayoutDirection r18 = r32.getLayoutDirection()
            r8 = r32
            r4 = r9
            r9 = r1
            r39 = r1
            r23 = r10
            r1 = r11
            r10 = r21
            r2 = r12
            r12 = r34
            r3 = r13
            r30 = r14
            r13 = r47
            r15 = r43
            r16 = r45
            r17 = r44
            r19 = r46
            r20 = r49
            androidx.compose.foundation.pager.MeasuredPage r8 = m922getAndMeasureSGf7dI0(r8, r9, r10, r12, r13, r15, r16, r17, r18, r19, r20)
            r2.add(r3, r8)
            int r8 = r8.getCrossAxisSize()
            int r0 = java.lang.Math.max(r0, r8)
            r15 = r30
            int r9 = r4 + r15
            r8 = r39
            r4 = r43
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r15
            r10 = r23
            r3 = r50
            r2 = r51
            r15 = r55
            goto Lb0
        Lfb:
            r4 = r9
            r23 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r15 = r14
            if (r4 >= r1) goto L106
            r11 = r1
            goto L107
        L106:
            r11 = r4
        L107:
            int r11 = r11 - r1
            int r4 = r6 + r37
            int r13 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r3)
            int r9 = -r11
            r10 = r3
            r12 = r10
            r14 = r8
        L112:
            int r3 = r2.size()
            r25 = 1
            if (r10 >= r3) goto L128
            if (r9 < r13) goto L122
            r2.remove(r10)
            r12 = r25
            goto L112
        L122:
            int r14 = r14 + 1
            int r9 = r9 + r15
            int r10 = r10 + 1
            goto L112
        L128:
            r3 = r8
            r26 = r11
            r27 = r12
            r12 = r14
            r14 = r9
        L12f:
            if (r12 >= r7) goto L18b
            if (r14 < r13) goto L13b
            if (r14 <= 0) goto L13b
            boolean r8 = r2.isEmpty()
            if (r8 == 0) goto L18b
        L13b:
            androidx.compose.ui.unit.LayoutDirection r18 = r32.getLayoutDirection()
            r8 = r32
            r9 = r12
            r10 = r21
            r39 = r4
            r4 = r12
            r12 = r34
            r40 = r3
            r28 = r13
            r3 = r14
            r13 = r47
            r5 = r15
            r15 = r43
            r16 = r45
            r17 = r44
            r19 = r46
            r20 = r49
            androidx.compose.foundation.pager.MeasuredPage r8 = m922getAndMeasureSGf7dI0(r8, r9, r10, r12, r13, r15, r16, r17, r18, r19, r20)
            int r9 = r7 + (-1)
            if (r4 != r9) goto L166
            r14 = r49
            goto L167
        L166:
            r14 = r5
        L167:
            int r14 = r14 + r3
            if (r14 > r1) goto L174
            if (r4 == r9) goto L174
            int r12 = r4 + 1
            int r26 = r26 - r5
            r3 = r12
            r27 = r25
            goto L181
        L174:
            int r3 = r8.getCrossAxisSize()
            int r0 = java.lang.Math.max(r0, r3)
            r2.add(r8)
            r3 = r40
        L181:
            int r12 = r4 + 1
            r4 = r39
            r15 = r5
            r13 = r28
            r5 = r36
            goto L12f
        L18b:
            r40 = r3
            r39 = r4
            r4 = r12
            r3 = r14
            r5 = r15
            if (r3 >= r6) goto L1e1
            int r1 = r6 - r3
            int r26 = r26 - r1
            int r1 = r1 + r3
            r15 = r36
            r3 = r40
            r13 = r5
            r5 = r26
        L1a0:
            if (r5 >= r15) goto L1d5
            if (r3 <= 0) goto L1d5
            int r3 = r3 + (-1)
            androidx.compose.ui.unit.LayoutDirection r18 = r32.getLayoutDirection()
            r8 = r32
            r9 = r3
            r10 = r21
            r12 = r34
            r6 = r13
            r13 = r47
            r15 = r43
            r16 = r45
            r17 = r44
            r19 = r46
            r20 = r49
            androidx.compose.foundation.pager.MeasuredPage r8 = m922getAndMeasureSGf7dI0(r8, r9, r10, r12, r13, r15, r16, r17, r18, r19, r20)
            r15 = 0
            r2.add(r15, r8)
            int r8 = r8.getCrossAxisSize()
            int r0 = java.lang.Math.max(r0, r8)
            int r5 = r5 + r6
            r15 = r36
            r13 = r6
            r6 = r35
            goto L1a0
        L1d5:
            r6 = r13
            r15 = 0
            if (r5 >= 0) goto L1de
            int r14 = r1 + r5
            r5 = r14
            r13 = r15
            goto L1e8
        L1de:
            r13 = r5
            r5 = r1
            goto L1e8
        L1e1:
            r6 = r5
            r15 = 0
            r5 = r3
            r13 = r26
            r3 = r40
        L1e8:
            if (r13 < 0) goto L472
            int r1 = -r13
            java.lang.Object r8 = r2.first()
            androidx.compose.foundation.pager.MeasuredPage r8 = (androidx.compose.foundation.pager.MeasuredPage) r8
            if (r36 > 0) goto L1fa
            if (r38 >= 0) goto L1f6
            goto L1fa
        L1f6:
            r24 = r13
            r13 = r8
            goto L21c
        L1fa:
            int r9 = r2.size()
            r10 = r13
            r13 = r15
        L200:
            if (r13 >= r9) goto L219
            if (r10 == 0) goto L219
            if (r6 > r10) goto L219
            r12 = r2
            java.util.List r12 = (java.util.List) r12
            int r11 = kotlin.collections.CollectionsKt.getLastIndex(r12)
            if (r13 == r11) goto L219
            int r10 = r10 - r6
            int r13 = r13 + 1
            java.lang.Object r8 = r2.get(r13)
            androidx.compose.foundation.pager.MeasuredPage r8 = (androidx.compose.foundation.pager.MeasuredPage) r8
            goto L200
        L219:
            r13 = r8
            r24 = r10
        L21c:
            androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1 r20 = new androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
            r8 = r20
            r9 = r32
            r10 = r21
            r12 = r34
            r26 = r4
            r4 = r13
            r13 = r47
            r28 = r15
            r15 = r43
            r16 = r45
            r17 = r44
            r18 = r46
            r19 = r49
            r8.<init>(r9, r10, r12, r13, r15, r16, r17, r18, r19)
            r8 = r20
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r15 = r51
            r29 = r28
            r28 = r2
            r2 = r50
            java.util.List r3 = createPagesBeforeList(r3, r2, r15, r8)
            int r8 = r3.size()
            r13 = r29
        L250:
            if (r13 >= r8) goto L263
            java.lang.Object r9 = r3.get(r13)
            androidx.compose.foundation.pager.MeasuredPage r9 = (androidx.compose.foundation.pager.MeasuredPage) r9
            int r9 = r9.getCrossAxisSize()
            int r0 = java.lang.Math.max(r0, r9)
            int r13 = r13 + 1
            goto L250
        L263:
            java.lang.Object r8 = r28.last()
            androidx.compose.foundation.pager.MeasuredPage r8 = (androidx.compose.foundation.pager.MeasuredPage) r8
            int r13 = r8.getIndex()
            androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1 r20 = new androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
            r8 = r20
            r9 = r32
            r10 = r21
            r12 = r34
            r21 = r0
            r0 = r13
            r13 = r47
            r30 = r6
            r6 = r15
            r15 = r43
            r16 = r45
            r17 = r44
            r18 = r46
            r19 = r49
            r8.<init>(r9, r10, r12, r13, r15, r16, r17, r18, r19)
            r8 = r20
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.util.List r0 = createPagesAfterList(r0, r7, r2, r6, r8)
            int r6 = r0.size()
            r8 = r21
            r13 = r29
        L29c:
            if (r13 >= r6) goto L2af
            java.lang.Object r9 = r0.get(r13)
            androidx.compose.foundation.pager.MeasuredPage r9 = (androidx.compose.foundation.pager.MeasuredPage) r9
            int r9 = r9.getCrossAxisSize()
            int r8 = java.lang.Math.max(r8, r9)
            int r13 = r13 + 1
            goto L29c
        L2af:
            java.lang.Object r6 = r28.first()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r6 == 0) goto L2c8
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L2c8
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L2c8
            r6 = r25
            goto L2ca
        L2c8:
            r6 = r29
        L2ca:
            androidx.compose.foundation.gestures.Orientation r9 = androidx.compose.foundation.gestures.Orientation.Vertical
            r15 = r43
            if (r15 != r9) goto L2d4
            r9 = r41
            r11 = r8
            goto L2d7
        L2d4:
            r9 = r41
            r11 = r5
        L2d7:
            int r22 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r9, r11)
            androidx.compose.foundation.gestures.Orientation r11 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r15 != r11) goto L2e0
            r8 = r5
        L2e0:
            int r31 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r9, r8)
            r9 = r28
            java.util.List r9 = (java.util.List) r9
            r19 = r32
            androidx.compose.ui.unit.Density r19 = (androidx.compose.ui.unit.Density) r19
            r8 = r32
            r10 = r3
            r11 = r0
            r12 = r22
            r13 = r31
            r14 = r5
            r40 = r4
            r4 = r15
            r15 = r35
            r16 = r1
            r17 = r43
            r18 = r46
            r20 = r38
            r21 = r49
            java.util.List r8 = calculatePagesOffsets(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            if (r6 == 0) goto L30c
            r9 = r8
            goto L350
        L30c:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = r8.size()
            r1.<init>(r6)
            int r6 = r8.size()
            r13 = r29
        L31b:
            if (r13 >= r6) goto L34d
            java.lang.Object r9 = r8.get(r13)
            r10 = r9
            androidx.compose.foundation.pager.MeasuredPage r10 = (androidx.compose.foundation.pager.MeasuredPage) r10
            int r11 = r10.getIndex()
            java.lang.Object r12 = r28.first()
            androidx.compose.foundation.pager.MeasuredPage r12 = (androidx.compose.foundation.pager.MeasuredPage) r12
            int r12 = r12.getIndex()
            if (r11 < r12) goto L34a
            int r10 = r10.getIndex()
            java.lang.Object r11 = r28.last()
            androidx.compose.foundation.pager.MeasuredPage r11 = (androidx.compose.foundation.pager.MeasuredPage) r11
            int r11 = r11.getIndex()
            if (r10 > r11) goto L34a
            r10 = r1
            java.util.Collection r10 = (java.util.Collection) r10
            r10.add(r9)
        L34a:
            int r13 = r13 + 1
            goto L31b
        L34d:
            java.util.List r1 = (java.util.List) r1
            r9 = r1
        L350:
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L35d
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L35a:
            r18 = r1
            goto L391
        L35d:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r8.size()
            r1.<init>(r3)
            int r3 = r8.size()
            r13 = r29
        L36c:
            if (r13 >= r3) goto L38e
            java.lang.Object r6 = r8.get(r13)
            r10 = r6
            androidx.compose.foundation.pager.MeasuredPage r10 = (androidx.compose.foundation.pager.MeasuredPage) r10
            int r10 = r10.getIndex()
            java.lang.Object r11 = r28.first()
            androidx.compose.foundation.pager.MeasuredPage r11 = (androidx.compose.foundation.pager.MeasuredPage) r11
            int r11 = r11.getIndex()
            if (r10 >= r11) goto L38b
            r10 = r1
            java.util.Collection r10 = (java.util.Collection) r10
            r10.add(r6)
        L38b:
            int r13 = r13 + 1
            goto L36c
        L38e:
            java.util.List r1 = (java.util.List) r1
            goto L35a
        L391:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L39e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L39b:
            r19 = r0
            goto L3d2
        L39e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            int r1 = r8.size()
            r13 = r29
        L3ad:
            if (r13 >= r1) goto L3cf
            java.lang.Object r3 = r8.get(r13)
            r6 = r3
            androidx.compose.foundation.pager.MeasuredPage r6 = (androidx.compose.foundation.pager.MeasuredPage) r6
            int r6 = r6.getIndex()
            java.lang.Object r10 = r28.last()
            androidx.compose.foundation.pager.MeasuredPage r10 = (androidx.compose.foundation.pager.MeasuredPage) r10
            int r10 = r10.getIndex()
            if (r6 <= r10) goto L3cc
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r3)
        L3cc:
            int r13 = r13 + 1
            goto L3ad
        L3cf:
            java.util.List r0 = (java.util.List) r0
            goto L39b
        L3d2:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r0) goto L3d9
            r0 = r31
            goto L3db
        L3d9:
            r0 = r22
        L3db:
            r1 = r9
            r2 = r36
            r3 = r37
            r10 = r39
            r11 = r40
            r12 = r26
            r4 = r30
            r14 = r5
            r5 = r52
            r13 = r35
            r15 = r30
            r6 = r33
            androidx.compose.foundation.pager.MeasuredPage r16 = calculateNewCurrentPage(r0, r1, r2, r3, r4, r5, r6)
            if (r16 == 0) goto L3fd
            int r0 = r16.getIndex()
            r5 = r0
            goto L3ff
        L3fd:
            r5 = r29
        L3ff:
            r0 = r52
            r1 = r35
            r2 = r49
            r3 = r36
            r4 = r37
            r6 = r33
            int r0 = r0.position(r1, r2, r3, r4, r5, r6)
            if (r16 == 0) goto L416
            int r1 = r16.getOffset()
            goto L418
        L416:
            r1 = r29
        L418:
            if (r15 != 0) goto L41c
            r0 = 0
            goto L428
        L41c:
            int r0 = r0 - r1
            float r0 = (float) r0
            float r1 = (float) r15
            float r0 = r0 / r1
            r1 = -1090519040(0xffffffffbf000000, float:-0.5)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
        L428:
            r15 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r22)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r31)
            androidx.compose.foundation.pager.PagerMeasureKt$measurePager$14 r2 = new androidx.compose.foundation.pager.PagerMeasureKt$measurePager$14
            r3 = r53
            r2.<init>(r8, r3)
            r3 = r55
            java.lang.Object r0 = r3.invoke(r0, r1, r2)
            r17 = r0
            androidx.compose.ui.layout.MeasureResult r17 = (androidx.compose.ui.layout.MeasureResult) r17
            if (r12 < r7) goto L44a
            if (r14 <= r13) goto L447
            goto L44a
        L447:
            r14 = r29
            goto L44c
        L44a:
            r14 = r25
        L44c:
            androidx.compose.foundation.pager.PagerMeasureResult r21 = new androidx.compose.foundation.pager.PagerMeasureResult
            r0 = r21
            r1 = r9
            r2 = r49
            r3 = r38
            r4 = r37
            r5 = r43
            r6 = r23
            r7 = r10
            r8 = r46
            r9 = r50
            r10 = r11
            r11 = r16
            r12 = r15
            r13 = r24
            r15 = r52
            r16 = r17
            r17 = r27
            r20 = r54
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r21
        L472:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid currentFirstPageScrollOffset"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L47e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative afterContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L48a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative beforeContentPadding"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
