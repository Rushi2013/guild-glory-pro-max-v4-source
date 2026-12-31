package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010%\u001a\u00020\bH\u0016J\u001c\u0010&\u001a\u00020'2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020'0)H\u0016J\u0012\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010,\u001a\u00020-H\u0016R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u0006/"}, d2 = {"Landroidx/compose/foundation/text/selection/SingleSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "isStartHandle", "", "startSlot", "", "endSlot", "previousSelection", "Landroidx/compose/foundation/text/selection/Selection;", "info", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "(ZIILandroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/SelectableInfo;)V", "crossStatus", "Landroidx/compose/foundation/text/selection/CrossStatus;", "getCrossStatus", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "currentInfo", "getCurrentInfo", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "endInfo", "getEndInfo", "getEndSlot", "()I", "firstInfo", "getFirstInfo", "()Z", "lastInfo", "getLastInfo", "getPreviousSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "size", "getSize", "startInfo", "getStartInfo", "getStartSlot", "createSubSelections", "Landroidx/collection/LongObjectMap;", "selection", "forEachMiddleInfo", "", "block", "Lkotlin/Function1;", "shouldRecomputeSelection", "other", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SingleSelectionLayout implements androidx.compose.foundation.text.selection.SelectionLayout {
    public static final androidx.compose.foundation.text.selection.SingleSelectionLayout.Companion Companion = null;
    public static final long DEFAULT_SELECTABLE_ID = 1;
    public static final int DEFAULT_SLOT = 1;
    private final int endSlot;
    private final androidx.compose.foundation.text.selection.SelectableInfo info;
    private final boolean isStartHandle;
    private final androidx.compose.foundation.text.selection.Selection previousSelection;
    private final int startSlot;

    /* compiled from: SelectionLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/selection/SingleSelectionLayout$Companion;", "", "()V", "DEFAULT_SELECTABLE_ID", "", "DEFAULT_SLOT", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.text.selection.SingleSelectionLayout$Companion r0 = new androidx.compose.foundation.text.selection.SingleSelectionLayout$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.selection.SingleSelectionLayout.Companion = r0
            return
    }

    public SingleSelectionLayout(boolean r1, int r2, int r3, androidx.compose.foundation.text.selection.Selection r4, androidx.compose.foundation.text.selection.SelectableInfo r5) {
            r0 = this;
            r0.<init>()
            r0.isStartHandle = r1
            r0.startSlot = r2
            r0.endSlot = r3
            r0.previousSelection = r4
            r0.info = r5
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selection> createSubSelections(androidx.compose.foundation.text.selection.Selection r8) {
            r7 = this;
            boolean r0 = r8.getHandlesCrossed()
            if (r0 != 0) goto L18
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            int r0 = r0.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
            int r1 = r1.getOffset()
            if (r0 > r1) goto L30
        L18:
            boolean r0 = r8.getHandlesCrossed()
            if (r0 == 0) goto L3f
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            int r0 = r0.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
            int r1 = r1.getOffset()
            if (r0 > r1) goto L3f
        L30:
            boolean r0 = r8.getHandlesCrossed()
            r4 = r0 ^ 1
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            r1 = r8
            androidx.compose.foundation.text.selection.Selection r8 = androidx.compose.foundation.text.selection.Selection.copy$default(r1, r2, r3, r4, r5, r6)
        L3f:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r7.info
            long r0 = r0.getSelectableId()
            androidx.collection.LongObjectMap r8 = androidx.collection.LongObjectMapKt.longObjectMapOf(r0, r8)
            return r8
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public void forEachMiddleInfo(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.SelectableInfo, kotlin.Unit> r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.CrossStatus getCrossStatus() {
            r2 = this;
            int r0 = r2.getStartSlot()
            int r1 = r2.getEndSlot()
            if (r0 >= r1) goto Ld
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED
            goto L20
        Ld:
            int r0 = r2.getStartSlot()
            int r1 = r2.getEndSlot()
            if (r0 <= r1) goto L1a
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            goto L20
        L1a:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.info
            androidx.compose.foundation.text.selection.CrossStatus r0 = r0.getRawCrossStatus()
        L20:
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getCurrentInfo() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.info
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getEndInfo() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.info
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getEndSlot() {
            r1 = this;
            int r0 = r1.endSlot
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getFirstInfo() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.info
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getLastInfo() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.info
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.Selection getPreviousSelection() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r1.previousSelection
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getSize() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getStartInfo() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.info
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getStartSlot() {
            r1 = this;
            int r0 = r1.startSlot
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public boolean isStartHandle() {
            r1 = this;
            boolean r0 = r1.isStartHandle
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public boolean shouldRecomputeSelection(androidx.compose.foundation.text.selection.SelectionLayout r3) {
            r2 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r2.getPreviousSelection()
            if (r0 == 0) goto L39
            if (r3 == 0) goto L39
            boolean r0 = r3 instanceof androidx.compose.foundation.text.selection.SingleSelectionLayout
            if (r0 == 0) goto L39
            int r0 = r2.getStartSlot()
            androidx.compose.foundation.text.selection.SingleSelectionLayout r3 = (androidx.compose.foundation.text.selection.SingleSelectionLayout) r3
            int r1 = r3.getStartSlot()
            if (r0 != r1) goto L39
            int r0 = r2.getEndSlot()
            int r1 = r3.getEndSlot()
            if (r0 != r1) goto L39
            boolean r0 = r2.isStartHandle()
            boolean r1 = r3.isStartHandle()
            if (r0 != r1) goto L39
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.info
            androidx.compose.foundation.text.selection.SelectableInfo r3 = r3.info
            boolean r3 = r0.shouldRecomputeSelection(r3)
            if (r3 == 0) goto L37
            goto L39
        L37:
            r3 = 0
            goto L3a
        L39:
            r3 = 1
        L3a:
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SingleSelectionLayout(isStartHandle="
            r0.<init>(r1)
            boolean r1 = r2.isStartHandle()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", crossed="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.CrossStatus r1 = r2.getCrossStatus()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", info=\n\t"
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.SelectableInfo r1 = r2.info
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
