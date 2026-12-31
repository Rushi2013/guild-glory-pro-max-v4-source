package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e¢\u0006\u0002\u0010\u000fJN\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u000201J \u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "", "currentPosition", "Landroidx/compose/ui/geometry/Offset;", "previousHandlePosition", "containerCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "isStartHandle", "", "previousSelection", "Landroidx/compose/foundation/text/selection/Selection;", "selectableIdOrderingComparator", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "(JJLandroidx/compose/ui/layout/LayoutCoordinates;ZLandroidx/compose/foundation/text/selection/Selection;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "getCurrentPosition-F1C5BW0", "()J", "J", "currentSlot", "", "endSlot", "infoList", "", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "()Z", "getPreviousHandlePosition-F1C5BW0", "getPreviousSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "getSelectableIdOrderingComparator", "()Ljava/util/Comparator;", "selectableIdToInfoListIndex", "Landroidx/collection/MutableLongIntMap;", "startSlot", "appendInfo", "selectableId", "rawStartHandleOffset", "startXHandleDirection", "Landroidx/compose/foundation/text/selection/Direction;", "startYHandleDirection", "rawEndHandleOffset", "endXHandleDirection", "endYHandleDirection", "rawPreviousHandleOffset", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "build", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "updateSlot", "slot", "xPositionDirection", "yPositionDirection", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionLayoutBuilder {
    public static final int $stable = 8;
    private final androidx.compose.ui.layout.LayoutCoordinates containerCoordinates;
    private final long currentPosition;
    private int currentSlot;
    private int endSlot;
    private final java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> infoList;
    private final boolean isStartHandle;
    private final long previousHandlePosition;
    private final androidx.compose.foundation.text.selection.Selection previousSelection;
    private final java.util.Comparator<java.lang.Long> selectableIdOrderingComparator;
    private final androidx.collection.MutableLongIntMap selectableIdToInfoListIndex;
    private int startSlot;

    /* compiled from: SelectionLayout.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.selection.Direction[] r0 = androidx.compose.foundation.text.selection.Direction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.BEFORE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.ON     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.AFTER     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.selection.SelectionLayoutBuilder.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    private SelectionLayoutBuilder(long r1, long r3, androidx.compose.ui.layout.LayoutCoordinates r5, boolean r6, androidx.compose.foundation.text.selection.Selection r7, java.util.Comparator<java.lang.Long> r8) {
            r0 = this;
            r0.<init>()
            r0.currentPosition = r1
            r0.previousHandlePosition = r3
            r0.containerCoordinates = r5
            r0.isStartHandle = r6
            r0.previousSelection = r7
            r0.selectableIdOrderingComparator = r8
            androidx.collection.MutableLongIntMap r1 = androidx.collection.LongIntMapKt.mutableLongIntMapOf()
            r0.selectableIdToInfoListIndex = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.infoList = r1
            r1 = -1
            r0.startSlot = r1
            r0.endSlot = r1
            r0.currentSlot = r1
            return
    }

    public /* synthetic */ SelectionLayoutBuilder(long r1, long r3, androidx.compose.ui.layout.LayoutCoordinates r5, boolean r6, androidx.compose.foundation.text.selection.Selection r7, java.util.Comparator r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8)
            return
    }

    private final int updateSlot(int r2, androidx.compose.foundation.text.selection.Direction r3, androidx.compose.foundation.text.selection.Direction r4) {
            r1 = this;
            r0 = -1
            if (r2 == r0) goto L4
            return r2
        L4:
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.SelectionLayoutKt.resolve2dDirection(r3, r4)
            int[] r4 = androidx.compose.foundation.text.selection.SelectionLayoutBuilder.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L23
            r4 = 2
            if (r3 == r4) goto L20
            r4 = 3
            if (r3 != r4) goto L1a
            goto L26
        L1a:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L20:
            int r2 = r1.currentSlot
            goto L26
        L23:
            int r2 = r1.currentSlot
            int r2 = r2 - r4
        L26:
            return r2
    }

    public final androidx.compose.foundation.text.selection.SelectableInfo appendInfo(long r11, int r13, androidx.compose.foundation.text.selection.Direction r14, androidx.compose.foundation.text.selection.Direction r15, int r16, androidx.compose.foundation.text.selection.Direction r17, androidx.compose.foundation.text.selection.Direction r18, int r19, androidx.compose.ui.text.TextLayoutResult r20) {
            r10 = this;
            r0 = r10
            int r1 = r0.currentSlot
            int r1 = r1 + 2
            r0.currentSlot = r1
            androidx.compose.foundation.text.selection.SelectableInfo r1 = new androidx.compose.foundation.text.selection.SelectableInfo
            int r5 = r0.currentSlot
            r2 = r1
            r3 = r11
            r6 = r13
            r7 = r16
            r8 = r19
            r9 = r20
            r2.<init>(r3, r5, r6, r7, r8, r9)
            int r2 = r0.startSlot
            r3 = r14
            r4 = r15
            int r2 = r10.updateSlot(r2, r14, r15)
            r0.startSlot = r2
            int r2 = r0.endSlot
            r3 = r17
            r4 = r18
            int r2 = r10.updateSlot(r2, r3, r4)
            r0.endSlot = r2
            androidx.collection.MutableLongIntMap r2 = r0.selectableIdToInfoListIndex
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r3 = r0.infoList
            int r3 = r3.size()
            r4 = r11
            r2.set(r11, r3)
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r2 = r0.infoList
            java.util.Collection r2 = (java.util.Collection) r2
            r2.add(r1)
            return r1
    }

    public final androidx.compose.foundation.text.selection.SelectionLayout build() {
            r11 = this;
            int r0 = r11.currentSlot
            r1 = 1
            int r0 = r0 + r1
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r2 = r11.infoList
            int r2 = r2.size()
            if (r2 == 0) goto L56
            r3 = -1
            if (r2 == r1) goto L31
            androidx.compose.foundation.text.selection.MultiSelectionLayout r1 = new androidx.compose.foundation.text.selection.MultiSelectionLayout
            androidx.collection.MutableLongIntMap r2 = r11.selectableIdToInfoListIndex
            r5 = r2
            androidx.collection.LongIntMap r5 = (androidx.collection.LongIntMap) r5
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r6 = r11.infoList
            int r2 = r11.startSlot
            if (r2 != r3) goto L1e
            r7 = r0
            goto L1f
        L1e:
            r7 = r2
        L1f:
            int r2 = r11.endSlot
            if (r2 != r3) goto L25
            r8 = r0
            goto L26
        L25:
            r8 = r2
        L26:
            boolean r9 = r11.isStartHandle
            androidx.compose.foundation.text.selection.Selection r10 = r11.previousSelection
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.text.selection.SelectionLayout r1 = (androidx.compose.foundation.text.selection.SelectionLayout) r1
            goto L55
        L31:
            java.util.List<androidx.compose.foundation.text.selection.SelectableInfo> r1 = r11.infoList
            java.lang.Object r1 = kotlin.collections.CollectionsKt.single(r1)
            r9 = r1
            androidx.compose.foundation.text.selection.SelectableInfo r9 = (androidx.compose.foundation.text.selection.SelectableInfo) r9
            int r1 = r11.startSlot
            if (r1 != r3) goto L40
            r6 = r0
            goto L41
        L40:
            r6 = r1
        L41:
            int r1 = r11.endSlot
            if (r1 != r3) goto L47
            r7 = r0
            goto L48
        L47:
            r7 = r1
        L48:
            androidx.compose.foundation.text.selection.Selection r8 = r11.previousSelection
            boolean r5 = r11.isStartHandle
            androidx.compose.foundation.text.selection.SingleSelectionLayout r0 = new androidx.compose.foundation.text.selection.SingleSelectionLayout
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            r1 = r0
            androidx.compose.foundation.text.selection.SelectionLayout r1 = (androidx.compose.foundation.text.selection.SelectionLayout) r1
        L55:
            return r1
        L56:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "SelectionLayout must not be empty."
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getContainerCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.containerCoordinates
            return r0
    }

    /* renamed from: getCurrentPosition-F1C5BW0  reason: not valid java name */
    public final long m1344getCurrentPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.currentPosition
            return r0
    }

    /* renamed from: getPreviousHandlePosition-F1C5BW0  reason: not valid java name */
    public final long m1345getPreviousHandlePositionF1C5BW0() {
            r2 = this;
            long r0 = r2.previousHandlePosition
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection getPreviousSelection() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r1.previousSelection
            return r0
    }

    public final java.util.Comparator<java.lang.Long> getSelectableIdOrderingComparator() {
            r1 = this;
            java.util.Comparator<java.lang.Long> r0 = r1.selectableIdOrderingComparator
            return r0
    }

    public final boolean isStartHandle() {
            r1 = this;
            boolean r0 = r1.isStartHandle
            return r0
    }
}
