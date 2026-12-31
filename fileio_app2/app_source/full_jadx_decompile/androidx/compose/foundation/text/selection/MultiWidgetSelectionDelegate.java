package androidx.compose.foundation.text.selection;
/* compiled from: MultiWidgetSelectionDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u001d\u0010&\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b(\u0010)J\n\u0010*\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010+\u001a\u00020,H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u000b*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate;", "Landroidx/compose/foundation/text/selection/Selectable;", "selectableId", "", "coordinatesCallback", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutResultCallback", "Landroidx/compose/ui/text/TextLayoutResult;", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "_previousLastVisibleOffset", "", "_previousTextLayoutResult", "getSelectableId", "()J", "lastVisibleOffset", "getLastVisibleOffset", "(Landroidx/compose/ui/text/TextLayoutResult;)I", "appendSelectableInfoToBuilder", "", "builder", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "getBoundingBox", "Landroidx/compose/ui/geometry/Rect;", "offset", "getCenterYForOffset", "", "getHandlePosition", "Landroidx/compose/ui/geometry/Offset;", "selection", "Landroidx/compose/foundation/text/selection/Selection;", "isStartHandle", "", "getHandlePosition-dBAh8RU", "(Landroidx/compose/foundation/text/selection/Selection;Z)J", "getLayoutCoordinates", "getLineLeft", "getLineRight", "getRangeOfLineContaining", "Landroidx/compose/ui/text/TextRange;", "getRangeOfLineContaining--jx7JFs", "(I)J", "getSelectAllSelection", "getText", "Landroidx/compose/ui/text/AnnotatedString;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiWidgetSelectionDelegate implements androidx.compose.foundation.text.selection.Selectable {
    public static final int $stable = 8;
    private int _previousLastVisibleOffset;
    private androidx.compose.ui.text.TextLayoutResult _previousTextLayoutResult;
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> coordinatesCallback;
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> layoutResultCallback;
    private final long selectableId;

    static {
            return
    }

    public MultiWidgetSelectionDelegate(long r1, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r3, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r4) {
            r0 = this;
            r0.<init>()
            r0.selectableId = r1
            r0.coordinatesCallback = r3
            r0.layoutResultCallback = r4
            r1 = -1
            r0._previousLastVisibleOffset = r1
            return
    }

    private final synchronized int getLastVisibleOffset(androidx.compose.ui.text.TextLayoutResult r6) {
            r5 = this;
            monitor-enter(r5)
            androidx.compose.ui.text.TextLayoutResult r0 = r5._previousTextLayoutResult     // Catch: java.lang.Throwable -> L5a
            if (r0 == r6) goto L56
            boolean r0 = r6.getDidOverflowHeight()     // Catch: java.lang.Throwable -> L5a
            r1 = 1
            if (r0 == 0) goto L49
            androidx.compose.ui.text.MultiParagraph r0 = r6.getMultiParagraph()     // Catch: java.lang.Throwable -> L5a
            boolean r0 = r0.getDidExceedMaxLines()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L17
            goto L49
        L17:
            long r2 = r6.m5757getSizeYbymL2g()     // Catch: java.lang.Throwable -> L5a
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)     // Catch: java.lang.Throwable -> L5a
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L5a
            int r0 = r6.getLineForVerticalPosition(r0)     // Catch: java.lang.Throwable -> L5a
            int r2 = r6.getLineCount()     // Catch: java.lang.Throwable -> L5a
            int r2 = r2 - r1
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r2)     // Catch: java.lang.Throwable -> L5a
        L2d:
            if (r0 < 0) goto L43
            float r2 = r6.getLineTop(r0)     // Catch: java.lang.Throwable -> L5a
            long r3 = r6.m5757getSizeYbymL2g()     // Catch: java.lang.Throwable -> L5a
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)     // Catch: java.lang.Throwable -> L5a
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L5a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L43
            int r0 = r0 + (-1)
            goto L2d
        L43:
            r2 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)     // Catch: java.lang.Throwable -> L5a
            goto L4e
        L49:
            int r0 = r6.getLineCount()     // Catch: java.lang.Throwable -> L5a
            int r0 = r0 - r1
        L4e:
            int r0 = r6.getLineEnd(r0, r1)     // Catch: java.lang.Throwable -> L5a
            r5._previousLastVisibleOffset = r0     // Catch: java.lang.Throwable -> L5a
            r5._previousTextLayoutResult = r6     // Catch: java.lang.Throwable -> L5a
        L56:
            int r6 = r5._previousLastVisibleOffset     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r5)
            return r6
        L5a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5a
            throw r6
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public void appendSelectableInfoToBuilder(androidx.compose.foundation.text.selection.SelectionLayoutBuilder r11) {
            r10 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r10.getLayoutCoordinates()
            if (r0 != 0) goto L7
            return
        L7:
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r1 = r10.layoutResultCallback
            java.lang.Object r1 = r1.invoke()
            r3 = r1
            androidx.compose.ui.text.TextLayoutResult r3 = (androidx.compose.ui.text.TextLayoutResult) r3
            if (r3 != 0) goto L13
            return
        L13:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r11.getContainerCoordinates()
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r2.m3615getZeroF1C5BW0()
            long r0 = r1.mo5184localPositionOfR5De75A(r0, r4)
            long r4 = r11.m1344getCurrentPositionF1C5BW0()
            long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r4, r0)
            long r6 = r11.m1345getPreviousHandlePositionF1C5BW0()
            boolean r2 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r6)
            if (r2 == 0) goto L3a
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            goto L42
        L3a:
            long r6 = r11.m1345getPreviousHandlePositionF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r6, r0)
        L42:
            r6 = r0
            long r8 = r10.getSelectableId()
            r2 = r11
            androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegateKt.m1330appendSelectableInfoParwq6A(r2, r3, r4, r6, r8)
            return
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public androidx.compose.ui.geometry.Rect getBoundingBox(int r5) {
            r4 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r4.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto L11
            androidx.compose.ui.geometry.Rect$Companion r5 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r5 = r5.getZero()
            return r5
        L11:
            androidx.compose.ui.text.TextLayoutInput r1 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r1 = r1.getText()
            int r1 = r1.length()
            r2 = 1
            if (r1 >= r2) goto L27
            androidx.compose.ui.geometry.Rect$Companion r5 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r5 = r5.getZero()
            return r5
        L27:
            r3 = 0
            int r1 = r1 - r2
            int r5 = kotlin.ranges.RangesKt.coerceIn(r5, r3, r1)
            androidx.compose.ui.geometry.Rect r5 = r0.getBoundingBox(r5)
            return r5
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public float getCenterYForOffset(int r4) {
            r3 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r3.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r4 = r0.getLineForOffset(r4)
            int r2 = r0.getLineCount()
            if (r4 < r2) goto L18
            return r1
        L18:
            float r1 = r0.getLineTop(r4)
            float r4 = r0.getLineBottom(r4)
            float r4 = r4 - r1
            r0 = 2
            float r0 = (float) r0
            float r4 = r4 / r0
            float r4 = r4 + r1
            return r4
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    /* renamed from: getHandlePosition-dBAh8RU  reason: not valid java name */
    public long mo1328getHandlePositiondBAh8RU(androidx.compose.foundation.text.selection.Selection r5, boolean r6) {
            r4 = this;
            if (r6 == 0) goto L12
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r5.getStart()
            long r0 = r0.getSelectableId()
            long r2 = r4.getSelectableId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L24
        L12:
            if (r6 != 0) goto L2b
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r5.getEnd()
            long r0 = r0.getSelectableId()
            long r2 = r4.getSelectableId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
        L24:
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        L2b:
            androidx.compose.ui.layout.LayoutCoordinates r0 = r4.getLayoutCoordinates()
            if (r0 != 0) goto L38
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        L38:
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r4.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto L49
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        L49:
            if (r6 == 0) goto L50
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r5.getStart()
            goto L54
        L50:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r5.getEnd()
        L54:
            int r1 = r1.getOffset()
            r2 = 0
            int r3 = r4.getLastVisibleOffset(r0)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
            boolean r5 = r5.getHandlesCrossed()
            long r5 = androidx.compose.foundation.text.selection.TextSelectionDelegateKt.getSelectionHandleCoordinates(r0, r1, r6, r5)
            return r5
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public int getLastVisibleOffset() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r1.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            int r0 = r1.getLastVisibleOffset(r0)
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public androidx.compose.ui.layout.LayoutCoordinates getLayoutCoordinates() {
            r2 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> r0 = r2.coordinatesCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            if (r0 == 0) goto L12
            boolean r1 = r0.isAttached()
            if (r1 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public float getLineLeft(int r4) {
            r3 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r3.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r4 = r0.getLineForOffset(r4)
            int r2 = r0.getLineCount()
            if (r4 < r2) goto L18
            return r1
        L18:
            float r4 = r0.getLineLeft(r4)
            return r4
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public float getLineRight(int r4) {
            r3 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r3.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r4 = r0.getLineForOffset(r4)
            int r2 = r0.getLineCount()
            if (r4 < r2) goto L18
            return r1
        L18:
            float r4 = r0.getLineRight(r4)
            return r4
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    /* renamed from: getRangeOfLineContaining--jx7JFs  reason: not valid java name */
    public long mo1329getRangeOfLineContainingjx7JFs(int r5) {
            r4 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r4.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto L11
            androidx.compose.ui.text.TextRange$Companion r5 = androidx.compose.ui.text.TextRange.Companion
            long r0 = r5.m5789getZerod9O1mEE()
            return r0
        L11:
            int r1 = r4.getLastVisibleOffset(r0)
            r2 = 1
            if (r1 >= r2) goto L1f
            androidx.compose.ui.text.TextRange$Companion r5 = androidx.compose.ui.text.TextRange.Companion
            long r0 = r5.m5789getZerod9O1mEE()
            return r0
        L1f:
            r3 = 0
            int r1 = r1 - r2
            int r5 = kotlin.ranges.RangesKt.coerceIn(r5, r3, r1)
            int r5 = r0.getLineForOffset(r5)
            int r1 = r0.getLineStart(r5)
            int r5 = r0.getLineEnd(r5, r2)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r5)
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public androidx.compose.foundation.text.selection.Selection getSelectAllSelection() {
            r8 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r8.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            androidx.compose.ui.text.TextLayoutInput r1 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r1 = r1.getText()
            int r1 = r1.length()
            androidx.compose.foundation.text.selection.Selection r2 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            r4 = 0
            androidx.compose.ui.text.style.ResolvedTextDirection r5 = r0.getBidiRunDirection(r4)
            long r6 = r8.getSelectableId()
            r3.<init>(r5, r4, r6)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            int r6 = r1 + (-1)
            int r6 = java.lang.Math.max(r6, r4)
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r0.getBidiRunDirection(r6)
            long r6 = r8.getSelectableId()
            r5.<init>(r0, r1, r6)
            r2.<init>(r3, r5, r4)
            return r2
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public long getSelectableId() {
            r2 = this;
            long r0 = r2.selectableId
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public androidx.compose.ui.text.AnnotatedString getText() {
            r7 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult> r0 = r7.layoutResultCallback
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 != 0) goto L17
            androidx.compose.ui.text.AnnotatedString r0 = new androidx.compose.ui.text.AnnotatedString
            r5 = 6
            r6 = 0
            java.lang.String r2 = ""
            r3 = 0
            r4 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
        L17:
            androidx.compose.ui.text.TextLayoutInput r0 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            return r0
    }
}
