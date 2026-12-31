package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0000J\b\u0010/\u001a\u00020\u0011H\u0016R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0019¨\u00060"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectableInfo;", "", "selectableId", "", "slot", "", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "(JIIIILandroidx/compose/ui/text/TextLayoutResult;)V", "endRunDirection", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "getEndRunDirection", "()Landroidx/compose/ui/text/style/ResolvedTextDirection;", "inputText", "", "getInputText", "()Ljava/lang/String;", "rawCrossStatus", "Landroidx/compose/foundation/text/selection/CrossStatus;", "getRawCrossStatus", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "getRawEndHandleOffset", "()I", "getRawPreviousHandleOffset", "getRawStartHandleOffset", "getSelectableId", "()J", "getSlot", "startRunDirection", "getStartRunDirection", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "textLength", "getTextLength", "anchorForOffset", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "offset", "makeSingleLayoutSelection", "Landroidx/compose/foundation/text/selection/Selection;", "start", "end", "shouldRecomputeSelection", "", "other", "toString", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectableInfo {
    public static final int $stable = 0;
    private final int rawEndHandleOffset;
    private final int rawPreviousHandleOffset;
    private final int rawStartHandleOffset;
    private final long selectableId;
    private final int slot;
    private final androidx.compose.ui.text.TextLayoutResult textLayoutResult;

    static {
            int r0 = androidx.compose.ui.text.TextLayoutResult.$stable
            androidx.compose.foundation.text.selection.SelectableInfo.$stable = r0
            return
    }

    public SelectableInfo(long r1, int r3, int r4, int r5, int r6, androidx.compose.ui.text.TextLayoutResult r7) {
            r0 = this;
            r0.<init>()
            r0.selectableId = r1
            r0.slot = r3
            r0.rawStartHandleOffset = r4
            r0.rawEndHandleOffset = r5
            r0.rawPreviousHandleOffset = r6
            r0.textLayoutResult = r7
            return
    }

    private final androidx.compose.ui.text.style.ResolvedTextDirection getEndRunDirection() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            int r1 = r2.rawEndHandleOffset
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.foundation.text.selection.SelectionLayoutKt.access$getTextDirectionForOffset(r0, r1)
            return r0
    }

    private final androidx.compose.ui.text.style.ResolvedTextDirection getStartRunDirection() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            int r1 = r2.rawStartHandleOffset
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.foundation.text.selection.SelectionLayoutKt.access$getTextDirectionForOffset(r0, r1)
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection.AnchorInfo anchorForOffset(int r5) {
            r4 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            androidx.compose.ui.text.TextLayoutResult r1 = r4.textLayoutResult
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.foundation.text.selection.SelectionLayoutKt.access$getTextDirectionForOffset(r1, r5)
            long r2 = r4.selectableId
            r0.<init>(r1, r5, r2)
            return r0
    }

    public final java.lang.String getInputText() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.textLayoutResult
            androidx.compose.ui.text.TextLayoutInput r0 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            java.lang.String r0 = r0.getText()
            return r0
    }

    public final androidx.compose.foundation.text.selection.CrossStatus getRawCrossStatus() {
            r2 = this;
            int r0 = r2.rawStartHandleOffset
            int r1 = r2.rawEndHandleOffset
            if (r0 >= r1) goto L9
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED
            goto L10
        L9:
            if (r0 <= r1) goto Le
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            goto L10
        Le:
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.COLLAPSED
        L10:
            return r0
    }

    public final int getRawEndHandleOffset() {
            r1 = this;
            int r0 = r1.rawEndHandleOffset
            return r0
    }

    public final int getRawPreviousHandleOffset() {
            r1 = this;
            int r0 = r1.rawPreviousHandleOffset
            return r0
    }

    public final int getRawStartHandleOffset() {
            r1 = this;
            int r0 = r1.rawStartHandleOffset
            return r0
    }

    public final long getSelectableId() {
            r2 = this;
            long r0 = r2.selectableId
            return r0
    }

    public final int getSlot() {
            r1 = this;
            int r0 = r1.slot
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getTextLayoutResult() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.textLayoutResult
            return r0
    }

    public final int getTextLength() {
            r1 = this;
            java.lang.String r0 = r1.getInputText()
            int r0 = r0.length()
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection makeSingleLayoutSelection(int r4, int r5) {
            r3 = this;
            androidx.compose.foundation.text.selection.Selection r0 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r3.anchorForOffset(r4)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r3.anchorForOffset(r5)
            if (r4 <= r5) goto Le
            r4 = 1
            goto Lf
        Le:
            r4 = 0
        Lf:
            r0.<init>(r1, r2, r4)
            return r0
    }

    public final boolean shouldRecomputeSelection(androidx.compose.foundation.text.selection.SelectableInfo r5) {
            r4 = this;
            long r0 = r4.selectableId
            long r2 = r5.selectableId
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L17
            int r0 = r4.rawStartHandleOffset
            int r1 = r5.rawStartHandleOffset
            if (r0 != r1) goto L17
            int r0 = r4.rawEndHandleOffset
            int r5 = r5.rawEndHandleOffset
            if (r0 == r5) goto L15
            goto L17
        L15:
            r5 = 0
            goto L18
        L17:
            r5 = 1
        L18:
            return r5
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionInfo(id="
            r0.<init>(r1)
            long r1 = r3.selectableId
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", range=("
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.rawStartHandleOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 45
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = r3.getStartRunDirection()
            java.lang.StringBuilder r0 = r0.append(r2)
            r2 = 44
            java.lang.StringBuilder r0 = r0.append(r2)
            int r2 = r3.rawEndHandleOffset
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r3.getEndRunDirection()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "), prevOffset="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.rawPreviousHandleOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
