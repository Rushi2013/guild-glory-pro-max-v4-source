package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0+2\u0006\u0010,\u001a\u00020\rH\u0016J\u001c\u0010-\u001a\u00020.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020.00H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0000H\u0002J\u0012\u00106\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0001H\u0016J\u0018\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000bH\u0002J\u0018\u0010:\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u000bH\u0002J\b\u0010<\u001a\u00020=H\u0016J2\u0010>\u001a\u00020.*\b\u0012\u0004\u0012\u00020\r0?2\u0006\u0010,\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\bH\u0002R\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\t\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019¨\u0006C"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "selectableIdToInfoListIndex", "Landroidx/collection/LongIntMap;", "infoList", "", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "startSlot", "", "endSlot", "isStartHandle", "", "previousSelection", "Landroidx/compose/foundation/text/selection/Selection;", "(Landroidx/collection/LongIntMap;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/Selection;)V", "crossStatus", "Landroidx/compose/foundation/text/selection/CrossStatus;", "getCrossStatus", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "currentInfo", "getCurrentInfo", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "endInfo", "getEndInfo", "getEndSlot", "()I", "firstInfo", "getFirstInfo", "getInfoList", "()Ljava/util/List;", "()Z", "lastInfo", "getLastInfo", "getPreviousSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "getSelectableIdToInfoListIndex", "()Landroidx/collection/LongIntMap;", "size", "getSize", "startInfo", "getStartInfo", "getStartSlot", "createSubSelections", "Landroidx/collection/LongObjectMap;", "selection", "forEachMiddleInfo", "", "block", "Lkotlin/Function1;", "getInfoListIndexBySelectableId", "id", "", "shouldAnyInfoRecomputeSelection", "other", "shouldRecomputeSelection", "slotToIndex", "slot", "isMinimumSlot", "startOrEndSlotToIndex", "isStartSlot", "toString", "", "createAndPutSubSelection", "Landroidx/collection/MutableLongObjectMap;", "info", "minOffset", "maxOffset", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MultiSelectionLayout implements androidx.compose.foundation.text.selection.SelectionLayout {
    private final int endSlot;
    private final java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> infoList;
    private final boolean isStartHandle;
    private final androidx.compose.foundation.text.selection.Selection previousSelection;
    private final androidx.collection.LongIntMap selectableIdToInfoListIndex;
    private final int startSlot;

    /* compiled from: SelectionLayout.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.selection.CrossStatus[] r0 = androidx.compose.foundation.text.selection.CrossStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.COLLAPSED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.selection.MultiSelectionLayout.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public MultiSelectionLayout(androidx.collection.LongIntMap r1, java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r2, int r3, int r4, boolean r5, androidx.compose.foundation.text.selection.Selection r6) {
            r0 = this;
            r0.<init>()
            r0.selectableIdToInfoListIndex = r1
            r0.infoList = r2
            r0.startSlot = r3
            r0.endSlot = r4
            r0.isStartHandle = r5
            r0.previousSelection = r6
            int r1 = r2.size()
            r3 = 1
            if (r1 <= r3) goto L17
            return
        L17:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "MultiSelectionLayout requires an infoList size greater than 1, was "
            r1.<init>(r3)
            int r2 = r2.size()
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 46
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static final /* synthetic */ void access$createAndPutSubSelection(androidx.compose.foundation.text.selection.MultiSelectionLayout r0, androidx.collection.MutableLongObjectMap r1, androidx.compose.foundation.text.selection.Selection r2, androidx.compose.foundation.text.selection.SelectableInfo r3, int r4, int r5) {
            r0.createAndPutSubSelection(r1, r2, r3, r4, r5)
            return
    }

    private final void createAndPutSubSelection(androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selection> r1, androidx.compose.foundation.text.selection.Selection r2, androidx.compose.foundation.text.selection.SelectableInfo r3, int r4, int r5) {
            r0 = this;
            boolean r2 = r2.getHandlesCrossed()
            if (r2 == 0) goto Lb
            androidx.compose.foundation.text.selection.Selection r2 = r3.makeSingleLayoutSelection(r5, r4)
            goto Lf
        Lb:
            androidx.compose.foundation.text.selection.Selection r2 = r3.makeSingleLayoutSelection(r4, r5)
        Lf:
            if (r4 > r5) goto L19
            long r3 = r3.getSelectableId()
            r1.put(r3, r2)
            return
        L19:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "minOffset should be less than or equal to maxOffset: "
            r1.<init>(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    private final int getInfoListIndexBySelectableId(long r5) {
            r4 = this;
            androidx.collection.LongIntMap r0 = r4.selectableIdToInfoListIndex     // Catch: java.util.NoSuchElementException -> L7
            int r5 = r0.get(r5)     // Catch: java.util.NoSuchElementException -> L7
            return r5
        L7:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid selectableId: "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r1.<init>(r5, r0)
            throw r1
    }

    private final boolean shouldAnyInfoRecomputeSelection(androidx.compose.foundation.text.selection.MultiSelectionLayout r7) {
            r6 = this;
            int r0 = r6.getSize()
            int r1 = r7.getSize()
            r2 = 1
            if (r0 == r1) goto Lc
            return r2
        Lc:
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r6.infoList
            int r0 = r0.size()
            r1 = 0
            r3 = r1
        L14:
            if (r3 >= r0) goto L30
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r4 = r6.infoList
            java.lang.Object r4 = r4.get(r3)
            androidx.compose.foundation.text.selection.SelectableInfo r4 = (androidx.compose.foundation.text.selection.SelectableInfo) r4
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r5 = r7.infoList
            java.lang.Object r5 = r5.get(r3)
            androidx.compose.foundation.text.selection.SelectableInfo r5 = (androidx.compose.foundation.text.selection.SelectableInfo) r5
            boolean r4 = r4.shouldRecomputeSelection(r5)
            if (r4 == 0) goto L2d
            return r2
        L2d:
            int r3 = r3 + 1
            goto L14
        L30:
            return r1
    }

    private final int slotToIndex(int r1, boolean r2) {
            r0 = this;
            r2 = r2 ^ 1
            int r1 = r1 - r2
            int r1 = r1 / 2
            return r1
    }

    private final int startOrEndSlotToIndex(int r4, boolean r5) {
            r3 = this;
            androidx.compose.foundation.text.selection.CrossStatus r0 = r3.getCrossStatus()
            int[] r1 = androidx.compose.foundation.text.selection.MultiSelectionLayout.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L20
            r2 = 2
            if (r0 == r2) goto L21
            r2 = 3
            if (r0 != r2) goto L1a
            if (r5 != 0) goto L18
            goto L20
        L18:
            r5 = 0
            goto L21
        L1a:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L20:
            r5 = r1
        L21:
            int r4 = r3.slotToIndex(r4, r5)
            return r4
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selection> createSubSelections(androidx.compose.foundation.text.selection.Selection r8) {
            r7 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            long r0 = r0.getSelectableId()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r8.getEnd()
            long r2 = r2.getSelectableId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6c
            boolean r0 = r8.getHandlesCrossed()
            if (r0 == 0) goto L2c
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            int r0 = r0.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
            int r1 = r1.getOffset()
            if (r0 >= r1) goto L44
        L2c:
            boolean r0 = r8.getHandlesCrossed()
            if (r0 != 0) goto L52
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            int r0 = r0.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
            int r1 = r1.getOffset()
            if (r0 > r1) goto L52
        L44:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.getStart()
            long r0 = r0.getSelectableId()
            androidx.collection.LongObjectMap r8 = androidx.collection.LongObjectMapKt.longObjectMapOf(r0, r8)
            goto Lc0
        L52:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpectedly miss-crossed selection: "
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L6c:
            androidx.collection.MutableLongObjectMap r0 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf()
            boolean r1 = r8.getHandlesCrossed()
            if (r1 == 0) goto L7b
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
            goto L7f
        L7b:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getStart()
        L7f:
            androidx.compose.foundation.text.selection.SelectableInfo r4 = r7.getFirstInfo()
            int r5 = r1.getOffset()
            androidx.compose.foundation.text.selection.SelectableInfo r1 = r7.getFirstInfo()
            int r6 = r1.getTextLength()
            r1 = r7
            r2 = r0
            r3 = r8
            r1.createAndPutSubSelection(r2, r3, r4, r5, r6)
            androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1 r1 = new androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1
            r1.<init>(r7, r0, r8)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r7.forEachMiddleInfo(r1)
            boolean r1 = r8.getHandlesCrossed()
            if (r1 == 0) goto Laa
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getStart()
            goto Lae
        Laa:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r8.getEnd()
        Lae:
            androidx.compose.foundation.text.selection.SelectableInfo r4 = r7.getLastInfo()
            r5 = 0
            int r6 = r1.getOffset()
            r1 = r7
            r2 = r0
            r3 = r8
            r1.createAndPutSubSelection(r2, r3, r4, r5, r6)
            r8 = r0
            androidx.collection.LongObjectMap r8 = (androidx.collection.LongObjectMap) r8
        Lc0:
            return r8
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public void forEachMiddleInfo(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.SelectableInfo, kotlin.Unit> r4) {
            r3 = this;
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r3.getFirstInfo()
            long r0 = r0.getSelectableId()
            int r0 = r3.getInfoListIndexBySelectableId(r0)
            androidx.compose.foundation.text.selection.SelectableInfo r1 = r3.getLastInfo()
            long r1 = r1.getSelectableId()
            int r1 = r3.getInfoListIndexBySelectableId(r1)
            int r0 = r0 + 1
            if (r0 < r1) goto L1d
            return
        L1d:
            if (r0 >= r1) goto L2b
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r2 = r3.infoList
            java.lang.Object r2 = r2.get(r0)
            r4.invoke(r2)
            int r0 = r0 + 1
            goto L1d
        L2b:
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.CrossStatus getCrossStatus() {
            r2 = this;
            int r0 = r2.getStartSlot()
            int r1 = r2.getEndSlot()
            if (r0 >= r1) goto Ld
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED
            goto L2c
        Ld:
            int r0 = r2.getStartSlot()
            int r1 = r2.getEndSlot()
            if (r0 <= r1) goto L1a
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            goto L2c
        L1a:
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r2.infoList
            int r1 = r2.getStartSlot()
            int r1 = r1 / 2
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.foundation.text.selection.SelectableInfo r0 = (androidx.compose.foundation.text.selection.SelectableInfo) r0
            androidx.compose.foundation.text.selection.CrossStatus r0 = r0.getRawCrossStatus()
        L2c:
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getCurrentInfo() {
            r1 = this;
            boolean r0 = r1.isStartHandle()
            if (r0 == 0) goto Lb
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.getStartInfo()
            goto Lf
        Lb:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r1.getEndInfo()
        Lf:
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getEndInfo() {
            r3 = this;
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r3.infoList
            int r1 = r3.getEndSlot()
            r2 = 0
            int r1 = r3.startOrEndSlotToIndex(r1, r2)
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.foundation.text.selection.SelectableInfo r0 = (androidx.compose.foundation.text.selection.SelectableInfo) r0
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
            r2 = this;
            androidx.compose.foundation.text.selection.CrossStatus r0 = r2.getCrossStatus()
            androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            if (r0 != r1) goto Ld
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.getEndInfo()
            goto L11
        Ld:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.getStartInfo()
        L11:
            return r0
    }

    public final java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> getInfoList() {
            r1 = this;
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r1.infoList
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getLastInfo() {
            r2 = this;
            androidx.compose.foundation.text.selection.CrossStatus r0 = r2.getCrossStatus()
            androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            if (r0 != r1) goto Ld
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.getStartInfo()
            goto L11
        Ld:
            androidx.compose.foundation.text.selection.SelectableInfo r0 = r2.getEndInfo()
        L11:
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.Selection getPreviousSelection() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r1.previousSelection
            return r0
    }

    public final androidx.collection.LongIntMap getSelectableIdToInfoListIndex() {
            r1 = this;
            androidx.collection.LongIntMap r0 = r1.selectableIdToInfoListIndex
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getSize() {
            r1 = this;
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r1.infoList
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public androidx.compose.foundation.text.selection.SelectableInfo getStartInfo() {
            r3 = this;
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r0 = r3.infoList
            int r1 = r3.getStartSlot()
            r2 = 1
            int r1 = r3.startOrEndSlotToIndex(r1, r2)
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.foundation.text.selection.SelectableInfo r0 = (androidx.compose.foundation.text.selection.SelectableInfo) r0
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
            if (r0 == 0) goto L35
            if (r3 == 0) goto L35
            boolean r0 = r3 instanceof androidx.compose.foundation.text.selection.MultiSelectionLayout
            if (r0 == 0) goto L35
            boolean r0 = r2.isStartHandle()
            androidx.compose.foundation.text.selection.MultiSelectionLayout r3 = (androidx.compose.foundation.text.selection.MultiSelectionLayout) r3
            boolean r1 = r3.isStartHandle()
            if (r0 != r1) goto L35
            int r0 = r2.getStartSlot()
            int r1 = r3.getStartSlot()
            if (r0 != r1) goto L35
            int r0 = r2.getEndSlot()
            int r1 = r3.getEndSlot()
            if (r0 != r1) goto L35
            boolean r3 = r2.shouldAnyInfoRecomputeSelection(r3)
            if (r3 == 0) goto L33
            goto L35
        L33:
            r3 = 0
            goto L36
        L35:
            r3 = 1
        L36:
            return r3
    }

    public java.lang.String toString() {
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiSelectionLayout(isStartHandle="
            r0.<init>(r1)
            boolean r1 = r10.isStartHandle()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startPosition="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r10.getStartSlot()
            r2 = 1
            int r1 = r1 + r2
            float r1 = (float) r1
            r3 = 2
            float r3 = (float) r3
            float r1 = r1 / r3
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endPosition="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r10.getEndSlot()
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 / r3
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", crossed="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.CrossStatus r1 = r10.getCrossStatus()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", infos="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[\n\t"
            r1.<init>(r3)
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r3 = r10.infoList
            int r4 = r3.size()
            r5 = 0
            r6 = r5
        L57:
            if (r6 >= r4) goto L85
            java.lang.Object r7 = r3.get(r6)
            androidx.compose.foundation.text.selection.SelectableInfo r7 = (androidx.compose.foundation.text.selection.SelectableInfo) r7
            if (r2 == 0) goto L63
            r2 = r5
            goto L68
        L63:
            java.lang.String r8 = ",\n\t"
            r1.append(r8)
        L68:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r6 = r6 + 1
            java.lang.StringBuilder r8 = r8.append(r6)
            java.lang.String r9 = " -> "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r7 = r7.toString()
            r1.append(r7)
            goto L57
        L85:
            java.lang.String r2 = "\n]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
