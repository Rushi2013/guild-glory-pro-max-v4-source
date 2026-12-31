package androidx.compose.foundation.text.selection;
/* compiled from: SelectionManager.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u00012\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0001\u001a\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0000\u001a\u001e\u0010\u001a\u001a\u00020\u001b*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H 0\u0011\"\u0004\b\u0000\u0010 *\b\u0012\u0004\u0012\u0002H 0\u0011H\u0002\u001a\f\u0010!\u001a\u00020\u0001*\u00020\u0016H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"invertedInfiniteRect", "Landroidx/compose/ui/geometry/Rect;", "calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "manager", "Landroidx/compose/foundation/text/selection/SelectionManager;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-O0kMr_c", "(Landroidx/compose/foundation/text/selection/SelectionManager;J)J", "getMagnifierCenter", "anchor", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "getMagnifierCenter-JVtK1S4", "(Landroidx/compose/foundation/text/selection/SelectionManager;JLandroidx/compose/foundation/text/selection/Selection$AnchorInfo;)J", "getSelectedRegionRect", "selectableSubSelectionPairs", "", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/Selectable;", "Landroidx/compose/foundation/text/selection/Selection;", "containerCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "merge", "lhs", "rhs", "containsInclusive", "", "offset", "containsInclusive-Uv8p0NA", "(Landroidx/compose/ui/geometry/Rect;J)Z", "firstAndLast", "T", "visibleBounds", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionManagerKt {
    private static final androidx.compose.ui.geometry.Rect invertedInfiniteRect = null;

    /* compiled from: SelectionManager.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.Handle[] r0 = androidx.compose.foundation.text.Handle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionStart     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionEnd     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.Cursor     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.selection.SelectionManagerKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r1 = 2139095040(0x7f800000, float:Infinity)
            r2 = -8388608(0xffffffffff800000, float:-Infinity)
            r0.<init>(r1, r1, r2, r2)
            androidx.compose.foundation.text.selection.SelectionManagerKt.invertedInfiniteRect = r0
            return
    }

    public static final /* synthetic */ java.util.List access$firstAndLast(java.util.List r0) {
            java.util.List r0 = firstAndLast(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getInvertedInfiniteRect$p() {
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.invertedInfiniteRect
            return r0
    }

    /* renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c  reason: not valid java name */
    public static final long m1379calculateSelectionMagnifierCenterAndroidO0kMr_c(androidx.compose.foundation.text.selection.SelectionManager r4, long r5) {
            androidx.compose.foundation.text.selection.Selection r0 = r4.getSelection()
            if (r0 != 0) goto Ld
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r4.m3614getUnspecifiedF1C5BW0()
            return r4
        Ld:
            androidx.compose.foundation.text.Handle r1 = r4.getDraggingHandle()
            r2 = -1
            if (r1 != 0) goto L16
            r1 = r2
            goto L1e
        L16:
            int[] r3 = androidx.compose.foundation.text.selection.SelectionManagerKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L1e:
            if (r1 == r2) goto L4d
            r2 = 1
            if (r1 == r2) goto L44
            r2 = 2
            if (r1 == r2) goto L3b
            r4 = 3
            if (r1 == r4) goto L2f
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "SelectionContainer does not support cursor"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L3b:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getEnd()
            long r4 = m1381getMagnifierCenterJVtK1S4(r4, r5, r0)
            goto L4c
        L44:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getStart()
            long r4 = m1381getMagnifierCenterJVtK1S4(r4, r5, r0)
        L4c:
            return r4
        L4d:
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r4.m3614getUnspecifiedF1C5BW0()
            return r4
    }

    /* renamed from: containsInclusive-Uv8p0NA  reason: not valid java name */
    public static final boolean m1380containsInclusiveUv8p0NA(androidx.compose.ui.geometry.Rect r3, long r4) {
            float r0 = r3.getLeft()
            float r1 = r3.getRight()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L2a
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L2a
            float r0 = r3.getTop()
            float r3 = r3.getBottom()
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 > 0) goto L2a
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L2a
            r3 = 1
            goto L2b
        L2a:
            r3 = 0
        L2b:
            return r3
    }

    private static final <T> java.util.List<T> firstAndLast(java.util.List<? extends T> r2) {
            int r0 = r2.size()
            if (r0 == 0) goto L19
            r1 = 1
            if (r0 == r1) goto L19
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
        L19:
            return r2
    }

    /* renamed from: getMagnifierCenter-JVtK1S4  reason: not valid java name */
    private static final long m1381getMagnifierCenterJVtK1S4(androidx.compose.foundation.text.selection.SelectionManager r7, long r8, androidx.compose.foundation.text.selection.Selection.AnchorInfo r10) {
            androidx.compose.foundation.text.selection.Selectable r0 = r7.getAnchorSelectable$foundation_release(r10)
            if (r0 != 0) goto Ld
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Ld:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r7.getContainerLayoutCoordinates()
            if (r1 != 0) goto L1a
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        L1a:
            androidx.compose.ui.layout.LayoutCoordinates r2 = r0.getLayoutCoordinates()
            if (r2 != 0) goto L27
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        L27:
            int r10 = r10.getOffset()
            int r3 = r0.getLastVisibleOffset()
            if (r10 <= r3) goto L38
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        L38:
            androidx.compose.ui.geometry.Offset r7 = r7.m1368getCurrentDragPosition_m7T9E()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            long r3 = r7.m3609unboximpl()
            long r3 = r2.mo5184localPositionOfR5De75A(r1, r3)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            long r3 = r0.mo1329getRangeOfLineContainingjx7JFs(r10)
            boolean r5 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r5 == 0) goto L5a
            float r3 = r0.getLineLeft(r10)
            goto L78
        L5a:
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            float r5 = r0.getLineLeft(r5)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r3 = r3 + (-1)
            float r3 = r0.getLineRight(r3)
            float r4 = java.lang.Math.min(r5, r3)
            float r3 = java.lang.Math.max(r5, r3)
            float r3 = kotlin.ranges.RangesKt.coerceIn(r7, r4, r3)
        L78:
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 != 0) goto L85
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        L85:
            androidx.compose.ui.unit.IntSize$Companion r5 = androidx.compose.ui.unit.IntSize.Companion
            long r5 = r5.m6474getZeroYbymL2g()
            boolean r5 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r8, r5)
            if (r5 != 0) goto La8
            float r7 = r7 - r3
            float r7 = java.lang.Math.abs(r7)
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            int r8 = r8 / 2
            float r8 = (float) r8
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto La8
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        La8:
            float r7 = r0.getCenterYForOffset(r10)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto Lb7
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Lb7:
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r7)
            long r7 = r1.mo5184localPositionOfR5De75A(r2, r7)
            return r7
    }

    public static final androidx.compose.ui.geometry.Rect getSelectedRegionRect(java.util.List<? extends kotlin.Pair<? extends androidx.compose.foundation.text.selection.Selectable, androidx.compose.foundation.text.selection.Selection>> r18, androidx.compose.ui.layout.LayoutCoordinates r19) {
            r0 = r19
            boolean r1 = r18.isEmpty()
            if (r1 == 0) goto Lb
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.invertedInfiniteRect
            return r0
        Lb:
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.invertedInfiniteRect
            float r2 = r1.component1()
            float r3 = r1.component2()
            float r4 = r1.component3()
            float r1 = r1.component4()
            int r5 = r18.size()
            r6 = 0
            r7 = r6
        L23:
            if (r7 >= r5) goto Led
            r8 = r18
            java.lang.Object r9 = r8.get(r7)
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r10 = r9.component1()
            androidx.compose.foundation.text.selection.Selectable r10 = (androidx.compose.foundation.text.selection.Selectable) r10
            java.lang.Object r9 = r9.component2()
            androidx.compose.foundation.text.selection.Selection r9 = (androidx.compose.foundation.text.selection.Selection) r9
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r11 = r9.getStart()
            int r11 = r11.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r9 = r9.getEnd()
            int r9 = r9.getOffset()
            if (r11 == r9) goto Le4
            androidx.compose.ui.layout.LayoutCoordinates r12 = r10.getLayoutCoordinates()
            if (r12 != 0) goto L53
            goto Le4
        L53:
            int r13 = java.lang.Math.min(r11, r9)
            int r9 = java.lang.Math.max(r11, r9)
            r11 = 1
            int r9 = r9 - r11
            if (r13 != r9) goto L64
            int[] r9 = new int[r11]
            r9[r6] = r13
            goto L6c
        L64:
            r14 = 2
            int[] r14 = new int[r14]
            r14[r6] = r13
            r14[r11] = r9
            r9 = r14
        L6c:
            androidx.compose.ui.geometry.Rect r11 = androidx.compose.foundation.text.selection.SelectionManagerKt.invertedInfiniteRect
            float r13 = r11.component1()
            float r14 = r11.component2()
            float r15 = r11.component3()
            float r11 = r11.component4()
            int r6 = r9.length
            r16 = r5
            r5 = 0
        L82:
            if (r5 >= r6) goto Lb3
            r17 = r6
            r6 = r9[r5]
            androidx.compose.ui.geometry.Rect r6 = r10.getBoundingBox(r6)
            float r8 = r6.getLeft()
            float r13 = java.lang.Math.min(r13, r8)
            float r8 = r6.getTop()
            float r14 = java.lang.Math.min(r14, r8)
            float r8 = r6.getRight()
            float r15 = java.lang.Math.max(r15, r8)
            float r6 = r6.getBottom()
            float r11 = java.lang.Math.max(r11, r6)
            int r5 = r5 + 1
            r8 = r18
            r6 = r17
            goto L82
        Lb3:
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r14)
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r15, r11)
            long r5 = r0.mo5184localPositionOfR5De75A(r12, r5)
            long r8 = r0.mo5184localPositionOfR5De75A(r12, r8)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r2 = java.lang.Math.min(r2, r10)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r3 = java.lang.Math.min(r3, r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = java.lang.Math.max(r4, r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r1 = java.lang.Math.max(r1, r5)
            goto Le6
        Le4:
            r16 = r5
        Le6:
            int r7 = r7 + 1
            r5 = r16
            r6 = 0
            goto L23
        Led:
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    public static final androidx.compose.foundation.text.selection.Selection merge(androidx.compose.foundation.text.selection.Selection r0, androidx.compose.foundation.text.selection.Selection r1) {
            if (r0 == 0) goto La
            androidx.compose.foundation.text.selection.Selection r0 = r0.merge(r1)
            if (r0 != 0) goto L9
            goto La
        L9:
            r1 = r0
        La:
            return r1
    }

    public static final androidx.compose.ui.geometry.Rect visibleBounds(androidx.compose.ui.layout.LayoutCoordinates r5) {
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(r5)
            long r1 = r0.m3634getTopLeftF1C5BW0()
            long r1 = r5.mo5192windowToLocalMKHz9U(r1)
            long r3 = r0.m3628getBottomRightF1C5BW0()
            long r3 = r5.mo5192windowToLocalMKHz9U(r3)
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.ui.geometry.RectKt.m3637Rect0a9Yr6o(r1, r3)
            return r5
    }
}
