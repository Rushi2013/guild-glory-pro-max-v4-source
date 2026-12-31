package androidx.compose.foundation.text.selection;
/* compiled from: SelectionAdjustment.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a,\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001c\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0002\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u001c\u0010\u0013\u001a\u00020\n*\u00020\b2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u001a4\u0010\u0015\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u001c\u0010\u0019\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"adjustToBoundaries", "Landroidx/compose/foundation/text/selection/Selection;", "layout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "boundaryFunction", "Landroidx/compose/foundation/text/selection/BoundaryFunction;", "anchorOnBoundary", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "crossed", "", "isStart", "slot", "", "changeOffset", "info", "newOffset", "ensureAtLeastOneChar", "expandOneChar", "isExpanding", "currentRawOffset", "snapToWordBoundary", "currentLine", "currentOffset", "otherOffset", "updateSelectionBoundary", "previousSelectionAnchor", "foundation_release", "currentRawLine", "anchorSnappedToWordBoundary"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionAdjustmentKt {
    public static final /* synthetic */ androidx.compose.foundation.text.selection.Selection access$adjustToBoundaries(androidx.compose.foundation.text.selection.SelectionLayout r0, androidx.compose.foundation.text.selection.BoundaryFunction r1) {
            androidx.compose.foundation.text.selection.Selection r0 = adjustToBoundaries(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.selection.Selection.AnchorInfo access$snapToWordBoundary(androidx.compose.foundation.text.selection.SelectableInfo r0, int r1, int r2, int r3, boolean r4, boolean r5) {
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = snapToWordBoundary(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.selection.Selection.AnchorInfo access$updateSelectionBoundary(androidx.compose.foundation.text.selection.SelectionLayout r0, androidx.compose.foundation.text.selection.SelectableInfo r1, androidx.compose.foundation.text.selection.Selection.AnchorInfo r2) {
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = updateSelectionBoundary(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$updateSelectionBoundary$lambda$0(kotlin.Lazy r0) {
            int r0 = updateSelectionBoundary$lambda$0(r0)
            return r0
    }

    private static final androidx.compose.foundation.text.selection.Selection adjustToBoundaries(androidx.compose.foundation.text.selection.SelectionLayout r6, androidx.compose.foundation.text.selection.BoundaryFunction r7) {
            androidx.compose.foundation.text.selection.CrossStatus r0 = r6.getCrossStatus()
            androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r3
        Ld:
            androidx.compose.foundation.text.selection.Selection r1 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.SelectableInfo r4 = r6.getStartInfo()
            int r5 = r6.getStartSlot()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = anchorOnBoundary(r4, r0, r2, r5, r7)
            androidx.compose.foundation.text.selection.SelectableInfo r4 = r6.getEndInfo()
            int r6 = r6.getEndSlot()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r6 = anchorOnBoundary(r4, r0, r3, r6, r7)
            r1.<init>(r2, r6, r0)
            return r1
    }

    private static final androidx.compose.foundation.text.selection.Selection.AnchorInfo anchorOnBoundary(androidx.compose.foundation.text.selection.SelectableInfo r2, boolean r3, boolean r4, int r5, androidx.compose.foundation.text.selection.BoundaryFunction r6) {
            if (r4 == 0) goto L7
            int r0 = r2.getRawStartHandleOffset()
            goto Lb
        L7:
            int r0 = r2.getRawEndHandleOffset()
        Lb:
            int r1 = r2.getSlot()
            if (r5 == r1) goto L16
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r2.anchorForOffset(r0)
            return r2
        L16:
            long r5 = r6.mo1327getBoundaryfzxv0v0(r2, r0)
            r3 = r3 ^ r4
            if (r3 == 0) goto L22
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            goto L26
        L22:
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
        L26:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r2.anchorForOffset(r3)
            return r2
    }

    private static final androidx.compose.foundation.text.selection.Selection.AnchorInfo changeOffset(androidx.compose.foundation.text.selection.Selection.AnchorInfo r7, androidx.compose.foundation.text.selection.SelectableInfo r8, int r9) {
            androidx.compose.ui.text.TextLayoutResult r8 = r8.getTextLayoutResult()
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r8.getBidiRunDirection(r9)
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r7
            r2 = r9
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r7 = androidx.compose.foundation.text.selection.Selection.AnchorInfo.copy$default(r0, r1, r2, r3, r5, r6)
            return r7
    }

    public static final androidx.compose.foundation.text.selection.Selection ensureAtLeastOneChar(androidx.compose.foundation.text.selection.Selection r3, androidx.compose.foundation.text.selection.SelectionLayout r4) {
            boolean r0 = androidx.compose.foundation.text.selection.SelectionLayoutKt.isCollapsed(r3, r4)
            if (r0 != 0) goto L7
            return r3
        L7:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r4.getCurrentInfo()
            java.lang.String r0 = r0.getInputText()
            int r1 = r4.getSize()
            r2 = 1
            if (r1 > r2) goto L29
            androidx.compose.foundation.text.selection.Selection r1 = r4.getPreviousSelection()
            if (r1 == 0) goto L29
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L25
            goto L29
        L25:
            androidx.compose.foundation.text.selection.Selection r3 = expandOneChar(r3, r4)
        L29:
            return r3
    }

    private static final androidx.compose.foundation.text.selection.Selection expandOneChar(androidx.compose.foundation.text.selection.Selection r12, androidx.compose.foundation.text.selection.SelectionLayout r13) {
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r13.getCurrentInfo()
            java.lang.String r1 = r0.getInputText()
            int r2 = r0.getRawStartHandleOffset()
            int r3 = r1.length()
            r4 = 0
            if (r2 != 0) goto L43
            int r1 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r1, r4)
            boolean r13 = r13.isStartHandle()
            if (r13 == 0) goto L30
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getStart()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = changeOffset(r13, r0, r1)
            r6 = 2
            r7 = 0
            r4 = 0
            r5 = 1
            r2 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r2, r3, r4, r5, r6, r7)
            goto Lba
        L30:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getEnd()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = changeOffset(r13, r0, r1)
            r6 = 1
            r7 = 0
            r3 = 0
            r5 = 0
            r2 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r2, r3, r4, r5, r6, r7)
            goto Lba
        L43:
            if (r2 != r3) goto L73
            int r1 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r1, r3)
            boolean r13 = r13.isStartHandle()
            if (r13 == 0) goto L61
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getStart()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = changeOffset(r13, r0, r1)
            r6 = 2
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r2, r3, r4, r5, r6, r7)
            goto Lba
        L61:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getEnd()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = changeOffset(r13, r0, r1)
            r6 = 1
            r7 = 0
            r3 = 0
            r5 = 1
            r2 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r2, r3, r4, r5, r6, r7)
            goto Lba
        L73:
            androidx.compose.foundation.text.selection.Selection r3 = r13.getPreviousSelection()
            if (r3 == 0) goto L82
            boolean r3 = r3.getHandlesCrossed()
            r5 = 1
            if (r3 != r5) goto L82
            r9 = r5
            goto L83
        L82:
            r9 = r4
        L83:
            boolean r3 = r13.isStartHandle()
            r3 = r3 ^ r9
            if (r3 == 0) goto L8f
            int r1 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r1, r2)
            goto L93
        L8f:
            int r1 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r1, r2)
        L93:
            boolean r13 = r13.isStartHandle()
            if (r13 == 0) goto Laa
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getStart()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r7 = changeOffset(r13, r0, r1)
            r10 = 2
            r11 = 0
            r8 = 0
            r6 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r6, r7, r8, r9, r10, r11)
            goto Lba
        Laa:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r13 = r12.getEnd()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r8 = changeOffset(r13, r0, r1)
            r10 = 1
            r11 = 0
            r7 = 0
            r6 = r12
            androidx.compose.foundation.text.selection.Selection r12 = androidx.compose.foundation.text.selection.Selection.copy$default(r6, r7, r8, r9, r10, r11)
        Lba:
            return r12
    }

    private static final boolean isExpanding(androidx.compose.foundation.text.selection.SelectableInfo r4, int r5, boolean r6) {
            int r0 = r4.getRawPreviousHandleOffset()
            r1 = -1
            r2 = 1
            if (r0 != r1) goto L9
            return r2
        L9:
            int r0 = r4.getRawPreviousHandleOffset()
            r1 = 0
            if (r5 != r0) goto L11
            return r1
        L11:
            androidx.compose.foundation.text.selection.CrossStatus r0 = r4.getRawCrossStatus()
            androidx.compose.foundation.text.selection.CrossStatus r3 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            if (r0 != r3) goto L1b
            r0 = r2
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r6 = r6 ^ r0
            if (r6 == 0) goto L26
            int r4 = r4.getRawPreviousHandleOffset()
            if (r5 >= r4) goto L2d
            goto L2e
        L26:
            int r4 = r4.getRawPreviousHandleOffset()
            if (r5 <= r4) goto L2d
            goto L2e
        L2d:
            r2 = r1
        L2e:
            return r2
    }

    private static final androidx.compose.foundation.text.selection.Selection.AnchorInfo snapToWordBoundary(androidx.compose.foundation.text.selection.SelectableInfo r5, int r6, int r7, int r8, boolean r9, boolean r10) {
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getTextLayoutResult()
            long r0 = r0.m5758getWordBoundaryjx7JFs(r7)
            androidx.compose.ui.text.TextLayoutResult r2 = r5.getTextLayoutResult()
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            int r2 = r2.getLineForOffset(r3)
            if (r2 != r6) goto L1b
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            goto L40
        L1b:
            androidx.compose.ui.text.TextLayoutResult r2 = r5.getTextLayoutResult()
            int r2 = r2.getLineCount()
            if (r6 < r2) goto L38
            androidx.compose.ui.text.TextLayoutResult r2 = r5.getTextLayoutResult()
            androidx.compose.ui.text.TextLayoutResult r3 = r5.getTextLayoutResult()
            int r3 = r3.getLineCount()
            int r3 = r3 + (-1)
            int r2 = r2.getLineStart(r3)
            goto L40
        L38:
            androidx.compose.ui.text.TextLayoutResult r2 = r5.getTextLayoutResult()
            int r2 = r2.getLineStart(r6)
        L40:
            androidx.compose.ui.text.TextLayoutResult r3 = r5.getTextLayoutResult()
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            int r3 = r3.getLineForOffset(r4)
            if (r3 != r6) goto L53
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            goto L7b
        L53:
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getTextLayoutResult()
            int r0 = r0.getLineCount()
            r1 = 0
            r3 = 2
            r4 = 0
            if (r6 < r0) goto L73
            androidx.compose.ui.text.TextLayoutResult r6 = r5.getTextLayoutResult()
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getTextLayoutResult()
            int r0 = r0.getLineCount()
            int r0 = r0 + (-1)
            int r6 = androidx.compose.ui.text.TextLayoutResult.getLineEnd$default(r6, r0, r4, r3, r1)
            goto L7b
        L73:
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getTextLayoutResult()
            int r6 = androidx.compose.ui.text.TextLayoutResult.getLineEnd$default(r0, r6, r4, r3, r1)
        L7b:
            if (r2 != r8) goto L82
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.anchorForOffset(r6)
            return r5
        L82:
            if (r6 != r8) goto L89
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.anchorForOffset(r2)
            return r5
        L89:
            r8 = r9 ^ r10
            if (r8 == 0) goto L90
            if (r7 > r6) goto L92
            goto L93
        L90:
            if (r7 < r2) goto L93
        L92:
            r2 = r6
        L93:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.anchorForOffset(r2)
            return r5
    }

    private static final androidx.compose.foundation.text.selection.Selection.AnchorInfo updateSelectionBoundary(androidx.compose.foundation.text.selection.SelectionLayout r10, androidx.compose.foundation.text.selection.SelectableInfo r11, androidx.compose.foundation.text.selection.Selection.AnchorInfo r12) {
            boolean r0 = r10.isStartHandle()
            if (r0 == 0) goto Lb
            int r0 = r11.getRawStartHandleOffset()
            goto Lf
        Lb:
            int r0 = r11.getRawEndHandleOffset()
        Lf:
            boolean r1 = r10.isStartHandle()
            if (r1 == 0) goto L1a
            int r1 = r10.getStartSlot()
            goto L1e
        L1a:
            int r1 = r10.getEndSlot()
        L1e:
            int r2 = r11.getSlot()
            if (r1 == r2) goto L29
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = r11.anchorForOffset(r0)
            return r10
        L29:
            kotlin.LazyThreadSafetyMode r1 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2 r2 = new androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
            r2.<init>(r11, r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.Lazy r7 = kotlin.LazyKt.lazy(r1, r2)
            boolean r1 = r10.isStartHandle()
            if (r1 == 0) goto L41
            int r1 = r11.getRawEndHandleOffset()
            goto L45
        L41:
            int r1 = r11.getRawStartHandleOffset()
        L45:
            r4 = r1
            kotlin.LazyThreadSafetyMode r8 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2 r9 = new androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
            r1 = r9
            r2 = r11
            r3 = r0
            r5 = r10
            r6 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            kotlin.Lazy r1 = kotlin.LazyKt.lazy(r8, r9)
            long r2 = r11.getSelectableId()
            long r4 = r12.getSelectableId()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L69
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = updateSelectionBoundary$lambda$1(r1)
            return r10
        L69:
            int r2 = r11.getRawPreviousHandleOffset()
            if (r0 != r2) goto L70
            return r12
        L70:
            androidx.compose.ui.text.TextLayoutResult r3 = r11.getTextLayoutResult()
            int r2 = r3.getLineForOffset(r2)
            int r3 = updateSelectionBoundary$lambda$0(r7)
            if (r3 == r2) goto L83
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = updateSelectionBoundary$lambda$1(r1)
            return r10
        L83:
            int r12 = r12.getOffset()
            androidx.compose.ui.text.TextLayoutResult r2 = r11.getTextLayoutResult()
            long r2 = r2.m5758getWordBoundaryjx7JFs(r12)
            boolean r10 = r10.isStartHandle()
            boolean r10 = isExpanding(r11, r0, r10)
            if (r10 != 0) goto L9e
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = r11.anchorForOffset(r0)
            return r10
        L9e:
            int r10 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            if (r12 == r10) goto Lb0
            int r10 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            if (r12 != r10) goto Lab
            goto Lb0
        Lab:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = r11.anchorForOffset(r0)
            return r10
        Lb0:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = updateSelectionBoundary$lambda$1(r1)
            return r10
    }

    private static final int updateSelectionBoundary$lambda$0(kotlin.Lazy<java.lang.Integer> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    private static final androidx.compose.foundation.text.selection.Selection.AnchorInfo updateSelectionBoundary$lambda$1(kotlin.Lazy<androidx.compose.foundation.text.selection.Selection.AnchorInfo> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = (androidx.compose.foundation.text.selection.Selection.AnchorInfo) r0
            return r0
    }
}
