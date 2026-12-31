package androidx.compose.foundation.text.selection;
/* compiled from: MultiWidgetSelectionDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\"\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002\u001a6\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001d\u001a\u00020\t*\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002\u001a4\u0010 \u001a\u00020\u0001*\u00020!2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001a0#j\b\u0012\u0004\u0012\u00020\u001a`$2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0001H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"getOffsetForPosition", "", "position", "Landroidx/compose/ui/geometry/Offset;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "getOffsetForPosition-3MmeM6k", "(JLandroidx/compose/ui/text/TextLayoutResult;)I", "getXDirection", "Landroidx/compose/foundation/text/selection/Direction;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "getXDirection-3MmeM6k", "(JLandroidx/compose/ui/geometry/Rect;)Landroidx/compose/foundation/text/selection/Direction;", "getYDirection", "getYDirection-3MmeM6k", "isSelected", "", "currentDirection", "otherDirection", "appendSelectableInfo", "", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "localPosition", "previousHandlePosition", "selectableId", "", "appendSelectableInfo-Parwq6A", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;Landroidx/compose/ui/text/TextLayoutResult;JJJ)V", "getDirectionById", "anchorSelectableId", "currentSelectableId", "getPreviousAdjustedOffset", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "selectableIdOrderingComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "currentTextLength", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiWidgetSelectionDelegateKt {
    /* renamed from: appendSelectableInfo-Parwq6A  reason: not valid java name */
    public static final void m1330appendSelectableInfoParwq6A(androidx.compose.foundation.text.selection.SelectionLayoutBuilder r14, androidx.compose.ui.text.TextLayoutResult r15, long r16, long r18, long r20) {
            r10 = r15
            r0 = r16
            r8 = r20
            androidx.compose.ui.geometry.Rect r2 = new androidx.compose.ui.geometry.Rect
            long r3 = r15.m5757getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            float r3 = (float) r3
            long r4 = r15.m5757getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            float r4 = (float) r4
            r5 = 0
            r2.<init>(r5, r5, r3, r4)
            androidx.compose.foundation.text.selection.Direction r11 = m1332getXDirection3MmeM6k(r0, r2)
            androidx.compose.foundation.text.selection.Direction r12 = m1333getYDirection3MmeM6k(r0, r2)
            boolean r2 = r14.isStartHandle()
            r3 = 0
            if (r2 == 0) goto L47
            androidx.compose.foundation.text.selection.Selection r2 = r14.getPreviousSelection()
            if (r2 == 0) goto L38
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r2.getEnd()
            r7 = r2
            goto L39
        L38:
            r7 = r3
        L39:
            r2 = r11
            r3 = r12
            r4 = r14
            r5 = r20
            androidx.compose.foundation.text.selection.Direction r2 = appendSelectableInfo_Parwq6A$otherDirection(r2, r3, r4, r5, r7)
            r7 = r2
            r13 = r7
            r4 = r11
            r5 = r12
            goto L61
        L47:
            androidx.compose.foundation.text.selection.Selection r2 = r14.getPreviousSelection()
            if (r2 == 0) goto L53
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r2.getStart()
            r7 = r2
            goto L54
        L53:
            r7 = r3
        L54:
            r2 = r11
            r3 = r12
            r4 = r14
            r5 = r20
            androidx.compose.foundation.text.selection.Direction r2 = appendSelectableInfo_Parwq6A$otherDirection(r2, r3, r4, r5, r7)
            r4 = r2
            r5 = r4
            r7 = r11
            r13 = r12
        L61:
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.SelectionLayoutKt.resolve2dDirection(r11, r12)
            boolean r2 = isSelected(r3, r2)
            if (r2 != 0) goto L6c
            return
        L6c:
            androidx.compose.ui.text.TextLayoutInput r2 = r15.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            int r2 = r2.length()
            boolean r3 = r14.isStartHandle()
            if (r3 == 0) goto L9b
            int r0 = m1331getOffsetForPosition3MmeM6k(r0, r15)
            androidx.compose.foundation.text.selection.Selection r1 = r14.getPreviousSelection()
            if (r1 == 0) goto L97
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r1.getEnd()
            if (r1 == 0) goto L97
            java.util.Comparator r3 = r14.getSelectableIdOrderingComparator()
            int r1 = getPreviousAdjustedOffset(r1, r3, r8, r2)
            goto L98
        L97:
            r1 = r0
        L98:
            r3 = r0
            r6 = r1
            goto Lb7
        L9b:
            int r0 = m1331getOffsetForPosition3MmeM6k(r0, r15)
            androidx.compose.foundation.text.selection.Selection r1 = r14.getPreviousSelection()
            if (r1 == 0) goto Lb4
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r1.getStart()
            if (r1 == 0) goto Lb4
            java.util.Comparator r3 = r14.getSelectableIdOrderingComparator()
            int r1 = getPreviousAdjustedOffset(r1, r3, r8, r2)
            goto Lb5
        Lb4:
            r1 = r0
        Lb5:
            r6 = r0
            r3 = r1
        Lb7:
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r18)
            if (r0 == 0) goto Lbf
            r0 = -1
            goto Lc5
        Lbf:
            r0 = r18
            int r0 = m1331getOffsetForPosition3MmeM6k(r0, r15)
        Lc5:
            r11 = r0
            r0 = r14
            r1 = r20
            r8 = r13
            r9 = r11
            r10 = r15
            r0.appendInfo(r1, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    private static final androidx.compose.foundation.text.selection.Direction appendSelectableInfo_Parwq6A$otherDirection(androidx.compose.foundation.text.selection.Direction r2, androidx.compose.foundation.text.selection.Direction r3, androidx.compose.foundation.text.selection.SelectionLayoutBuilder r4, long r5, androidx.compose.foundation.text.selection.Selection.AnchorInfo r7) {
            if (r7 == 0) goto Ld
            long r0 = r7.getSelectableId()
            androidx.compose.foundation.text.selection.Direction r4 = getDirectionById(r4, r0, r5)
            if (r4 == 0) goto Ld
            goto L11
        Ld:
            androidx.compose.foundation.text.selection.Direction r4 = androidx.compose.foundation.text.selection.SelectionLayoutKt.resolve2dDirection(r2, r3)
        L11:
            return r4
    }

    private static final androidx.compose.foundation.text.selection.Direction getDirectionById(androidx.compose.foundation.text.selection.SelectionLayoutBuilder r0, long r1, long r3) {
            java.util.Comparator r0 = r0.getSelectableIdOrderingComparator()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Long r2 = java.lang.Long.valueOf(r3)
            int r0 = r0.compare(r1, r2)
            if (r0 >= 0) goto L15
            androidx.compose.foundation.text.selection.Direction r0 = androidx.compose.foundation.text.selection.Direction.BEFORE
            goto L1c
        L15:
            if (r0 <= 0) goto L1a
            androidx.compose.foundation.text.selection.Direction r0 = androidx.compose.foundation.text.selection.Direction.AFTER
            goto L1c
        L1a:
            androidx.compose.foundation.text.selection.Direction r0 = androidx.compose.foundation.text.selection.Direction.ON
        L1c:
            return r0
    }

    /* renamed from: getOffsetForPosition-3MmeM6k  reason: not valid java name */
    private static final int m1331getOffsetForPosition3MmeM6k(long r2, androidx.compose.ui.text.TextLayoutResult r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb
            r2 = 0
            goto L2c
        Lb:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            androidx.compose.ui.text.MultiParagraph r1 = r4.getMultiParagraph()
            float r1 = r1.getHeight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L28
            androidx.compose.ui.text.TextLayoutInput r2 = r4.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            int r2 = r2.length()
            goto L2c
        L28:
            int r2 = r4.m5756getOffsetForPositionk4lQ0M(r2)
        L2c:
            return r2
    }

    private static final int getPreviousAdjustedOffset(androidx.compose.foundation.text.selection.Selection.AnchorInfo r2, java.util.Comparator<java.lang.Long> r3, long r4, int r6) {
            long r0 = r2.getSelectableId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            int r3 = r3.compare(r0, r4)
            if (r3 >= 0) goto L14
            r6 = 0
            goto L1b
        L14:
            if (r3 <= 0) goto L17
            goto L1b
        L17:
            int r6 = r2.getOffset()
        L1b:
            return r6
    }

    /* renamed from: getXDirection-3MmeM6k  reason: not valid java name */
    private static final androidx.compose.foundation.text.selection.Direction m1332getXDirection3MmeM6k(long r2, androidx.compose.ui.geometry.Rect r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r1 = r4.getLeft()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lf
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.BEFORE
            goto L20
        Lf:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r3 = r4.getRight()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L1e
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.AFTER
            goto L20
        L1e:
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.ON
        L20:
            return r2
    }

    /* renamed from: getYDirection-3MmeM6k  reason: not valid java name */
    private static final androidx.compose.foundation.text.selection.Direction m1333getYDirection3MmeM6k(long r2, androidx.compose.ui.geometry.Rect r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r1 = r4.getTop()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lf
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.BEFORE
            goto L20
        Lf:
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r3 = r4.getBottom()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L1e
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.AFTER
            goto L20
        L1e:
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.ON
        L20:
            return r2
    }

    private static final boolean isSelected(androidx.compose.foundation.text.selection.Direction r1, androidx.compose.foundation.text.selection.Direction r2) {
            androidx.compose.foundation.text.selection.Direction r0 = androidx.compose.foundation.text.selection.Direction.ON
            if (r1 == r0) goto L9
            if (r1 == r2) goto L7
            goto L9
        L7:
            r1 = 0
            goto La
        L9:
            r1 = 1
        La:
            return r1
    }
}
