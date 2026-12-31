package androidx.compose.foundation.layout;
/* compiled from: FlowLayoutOverflow.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010%\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b&J\u000e\u0010'\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b*J'\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J'\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0000¢\u0006\u0002\b1J-\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\b3J\u0013\u00104\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J6\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010;\u001a\u00020<H\u0000ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\\\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<28\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(?\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000fH\u0000ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ6\u00107\u001a\u0002082\b\u0010 \u001a\u0004\u0018\u00010B2\b\u0010\b\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010;\u001a\u00020<H\u0000ø\u0001\u0000¢\u0006\u0004\b=\u0010DJ\t\u0010E\u001a\u00020FHÖ\u0001R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000RB\u0010\u000e\u001a6\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0010\u0010 \u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\u0004\u0018\u00010\rX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "", "type", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "minLinesToShowCollapse", "", "minCrossAxisSizeToShowCollapse", "(Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;II)V", "collapseMeasurable", "Landroidx/compose/ui/layout/Measurable;", "collapsePlaceable", "Landroidx/compose/ui/layout/Placeable;", "collapseSize", "Landroidx/collection/IntIntPair;", "getOverflowMeasurable", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "isExpandable", "noOfItemsShown", "itemCount", "getItemCount$foundation_layout_release", "()I", "setItemCount$foundation_layout_release", "(I)V", "itemShown", "getItemShown$foundation_layout_release", "setItemShown$foundation_layout_release", "getMinCrossAxisSizeToShowCollapse$foundation_layout_release", "getMinLinesToShowCollapse$foundation_layout_release", "getNoOfItemsShown$foundation_layout_release", "seeMoreMeasurable", "seeMorePlaceable", "seeMoreSize", "getType$foundation_layout_release", "()Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "component1", "component1$foundation_layout_release", "component2", "component2$foundation_layout_release", "component3", "component3$foundation_layout_release", "copy", "ellipsisInfo", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "hasNext", "lineIndex", "totalCrossAxisSize", "ellipsisInfo$foundation_layout_release", "ellipsisSize", "ellipsisSize-F35zm-w$foundation_layout_release", "equals", "other", "hashCode", "setOverflowMeasurables", "", "measurePolicy", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "setOverflowMeasurables--hBUhpc$foundation_layout_release", "(Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/layout/Measurable;J)V", "numberOfItemsShown", "setOverflowMeasurables-VKLhPVY$foundation_layout_release", "(Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "isHorizontal", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMeasurable;ZJ)V", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowLayoutOverflowState {
    public static final int $stable = 8;
    private androidx.compose.ui.layout.Measurable collapseMeasurable;
    private androidx.compose.ui.layout.Placeable collapsePlaceable;
    private androidx.collection.IntIntPair collapseSize;
    private kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> getOverflowMeasurable;
    private int itemCount;
    private int itemShown;
    private final int minCrossAxisSizeToShowCollapse;
    private final int minLinesToShowCollapse;
    private androidx.compose.ui.layout.Measurable seeMoreMeasurable;
    private androidx.compose.ui.layout.Placeable seeMorePlaceable;
    private androidx.collection.IntIntPair seeMoreSize;
    private final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType type;

    /* compiled from: FlowLayoutOverflow.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Clip     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.foundation.layout.FlowLayoutOverflowState.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public FlowLayoutOverflowState(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            r0.minLinesToShowCollapse = r2
            r0.minCrossAxisSizeToShowCollapse = r3
            r1 = -1
            r0.itemShown = r1
            return
    }

    public static final /* synthetic */ void access$setCollapsePlaceable$p(androidx.compose.foundation.layout.FlowLayoutOverflowState r0, androidx.compose.ui.layout.Placeable r1) {
            r0.collapsePlaceable = r1
            return
    }

    public static final /* synthetic */ void access$setCollapseSize$p(androidx.compose.foundation.layout.FlowLayoutOverflowState r0, androidx.collection.IntIntPair r1) {
            r0.collapseSize = r1
            return
    }

    public static final /* synthetic */ void access$setSeeMorePlaceable$p(androidx.compose.foundation.layout.FlowLayoutOverflowState r0, androidx.compose.ui.layout.Placeable r1) {
            r0.seeMorePlaceable = r1
            return
    }

    public static final /* synthetic */ void access$setSeeMoreSize$p(androidx.compose.foundation.layout.FlowLayoutOverflowState r0, androidx.collection.IntIntPair r1) {
            r0.seeMoreSize = r1
            return
    }

    public static /* synthetic */ androidx.compose.foundation.layout.FlowLayoutOverflowState copy$default(androidx.compose.foundation.layout.FlowLayoutOverflowState r0, androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = r0.type
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            int r2 = r0.minLinesToShowCollapse
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            int r3 = r0.minCrossAxisSizeToShowCollapse
        L12:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType component1$foundation_layout_release() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r1.type
            return r0
    }

    public final int component2$foundation_layout_release() {
            r1 = this;
            int r0 = r1.minLinesToShowCollapse
            return r0
    }

    public final int component3$foundation_layout_release() {
            r1 = this;
            int r0 = r1.minCrossAxisSizeToShowCollapse
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutOverflowState copy(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r2, int r3, int r4) {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = new androidx.compose.foundation.layout.FlowLayoutOverflowState
            r0.<init>(r2, r3, r4)
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapEllipsisInfo ellipsisInfo$foundation_layout_release(boolean r12, int r13, int r14) {
            r11 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r11.type
            int[] r1 = androidx.compose.foundation.layout.FlowLayoutOverflowState.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L8a
            r3 = 2
            if (r0 == r3) goto L8a
            r3 = 3
            if (r0 == r3) goto L1e
            r3 = 4
            if (r0 != r3) goto L18
            goto L1e
        L18:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        L1e:
            if (r12 == 0) goto L43
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> r12 = r11.getOverflowMeasurable
            if (r12 == 0) goto L38
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            int r14 = r11.getNoOfItemsShown$foundation_layout_release()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r12 = r12.invoke(r13, r14)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            if (r12 != 0) goto L3a
        L38:
            androidx.compose.ui.layout.Measurable r12 = r11.seeMoreMeasurable
        L3a:
            androidx.collection.IntIntPair r13 = r11.seeMoreSize
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> r14 = r11.getOverflowMeasurable
            if (r14 != 0) goto L74
            androidx.compose.ui.layout.Placeable r14 = r11.seeMorePlaceable
            goto L71
        L43:
            int r12 = r11.minLinesToShowCollapse
            int r12 = r12 - r1
            if (r13 < r12) goto L68
            int r12 = r11.minCrossAxisSizeToShowCollapse
            if (r14 < r12) goto L68
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> r12 = r11.getOverflowMeasurable
            if (r12 == 0) goto L65
            r13 = 0
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            int r14 = r11.getNoOfItemsShown$foundation_layout_release()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r12 = r12.invoke(r13, r14)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            if (r12 != 0) goto L69
        L65:
            androidx.compose.ui.layout.Measurable r12 = r11.collapseMeasurable
            goto L69
        L68:
            r12 = r2
        L69:
            androidx.collection.IntIntPair r13 = r11.collapseSize
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> r14 = r11.getOverflowMeasurable
            if (r14 != 0) goto L74
            androidx.compose.ui.layout.Placeable r14 = r11.collapsePlaceable
        L71:
            r4 = r12
            r5 = r14
            goto L76
        L74:
            r4 = r12
            r5 = r2
        L76:
            if (r4 != 0) goto L79
            return r2
        L79:
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r2 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            long r6 = r13.m32unboximpl()
            r9 = 8
            r10 = 0
            r8 = 0
            r3 = r2
            r3.<init>(r4, r5, r6, r8, r9, r10)
        L8a:
            return r2
    }

    /* renamed from: ellipsisSize-F35zm-w$foundation_layout_release  reason: not valid java name */
    public final androidx.collection.IntIntPair m609ellipsisSizeF35zmw$foundation_layout_release(boolean r5, int r6, int r7) {
            r4 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r4.type
            int[] r1 = androidx.compose.foundation.layout.FlowLayoutOverflowState.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L32
            r3 = 2
            if (r0 == r3) goto L32
            r3 = 3
            if (r0 == r3) goto L2e
            r3 = 4
            if (r0 != r3) goto L28
            if (r5 == 0) goto L1c
            androidx.collection.IntIntPair r2 = r4.seeMoreSize
            goto L32
        L1c:
            int r6 = r6 + r1
            int r5 = r4.minLinesToShowCollapse
            if (r6 < r5) goto L32
            int r5 = r4.minCrossAxisSizeToShowCollapse
            if (r7 < r5) goto L32
            androidx.collection.IntIntPair r2 = r4.collapseSize
            goto L32
        L28:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L2e:
            if (r5 == 0) goto L32
            androidx.collection.IntIntPair r2 = r4.seeMoreSize
        L32:
            return r2
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.FlowLayoutOverflowState
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r5 = (androidx.compose.foundation.layout.FlowLayoutOverflowState) r5
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = r4.type
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r3 = r5.type
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.minLinesToShowCollapse
            int r3 = r5.minLinesToShowCollapse
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.minCrossAxisSizeToShowCollapse
            int r5 = r5.minCrossAxisSizeToShowCollapse
            if (r1 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int getItemCount$foundation_layout_release() {
            r1 = this;
            int r0 = r1.itemCount
            return r0
    }

    public final int getItemShown$foundation_layout_release() {
            r1 = this;
            int r0 = r1.itemShown
            return r0
    }

    public final int getMinCrossAxisSizeToShowCollapse$foundation_layout_release() {
            r1 = this;
            int r0 = r1.minCrossAxisSizeToShowCollapse
            return r0
    }

    public final int getMinLinesToShowCollapse$foundation_layout_release() {
            r1 = this;
            int r0 = r1.minLinesToShowCollapse
            return r0
    }

    public final int getNoOfItemsShown$foundation_layout_release() {
            r2 = this;
            int r0 = r2.itemShown
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase."
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType getType$foundation_layout_release() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r1.type
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r2.type
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.minLinesToShowCollapse
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.minCrossAxisSizeToShowCollapse
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final void setItemCount$foundation_layout_release(int r1) {
            r0 = this;
            r0.itemCount = r1
            return
    }

    public final void setItemShown$foundation_layout_release(int r1) {
            r0 = this;
            r0.itemShown = r1
            return
    }

    /* renamed from: setOverflowMeasurables--hBUhpc$foundation_layout_release  reason: not valid java name */
    public final void m610setOverflowMeasurableshBUhpc$foundation_layout_release(androidx.compose.foundation.layout.FlowLineMeasurePolicy r10, androidx.compose.ui.layout.Measurable r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r9 = this;
            boolean r0 = r10.isHorizontal()
            if (r0 == 0) goto L9
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            goto Lb
        L9:
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
        Lb:
            long r1 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m650constructorimpl(r13, r0)
            r7 = 10
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            long r13 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m652copyyUG9Ft0$default(r1, r3, r4, r5, r6, r7, r8)
            long r13 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m663toBoxConstraintsOenEA2s(r13, r0)
            if (r11 == 0) goto L2c
            androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$3$1 r0 = new androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$3$1
            r0.<init>(r9, r10)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.layout.FlowLayoutKt.m607measureAndCacherqJ1uqs(r11, r10, r13, r0)
            r9.seeMoreMeasurable = r11
        L2c:
            if (r12 == 0) goto L3a
            androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$4$1 r11 = new androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$4$1
            r11.<init>(r9, r10)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.foundation.layout.FlowLayoutKt.m607measureAndCacherqJ1uqs(r12, r10, r13, r11)
            r9.collapseMeasurable = r12
        L3a:
            return
    }

    /* renamed from: setOverflowMeasurables--hBUhpc$foundation_layout_release  reason: not valid java name */
    public final void m611setOverflowMeasurableshBUhpc$foundation_layout_release(androidx.compose.ui.layout.IntrinsicMeasurable r4, androidx.compose.ui.layout.IntrinsicMeasurable r5, boolean r6, long r7) {
            r3 = this;
            if (r6 == 0) goto L5
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            goto L7
        L5:
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
        L7:
            long r7 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m650constructorimpl(r7, r0)
            r0 = 0
            if (r4 == 0) goto L30
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r7)
            int r1 = androidx.compose.foundation.layout.FlowLayoutKt.mainAxisMin(r4, r6, r1)
            int r2 = androidx.compose.foundation.layout.FlowLayoutKt.crossAxisMin(r4, r6, r1)
            long r1 = androidx.collection.IntIntPair.m24constructorimpl(r1, r2)
            androidx.collection.IntIntPair r1 = androidx.collection.IntIntPair.m21boximpl(r1)
            r3.seeMoreSize = r1
            boolean r1 = r4 instanceof androidx.compose.ui.layout.Measurable
            if (r1 == 0) goto L2b
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            goto L2c
        L2b:
            r4 = r0
        L2c:
            r3.seeMoreMeasurable = r4
            r3.seeMorePlaceable = r0
        L30:
            if (r5 == 0) goto L54
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r7)
            int r4 = androidx.compose.foundation.layout.FlowLayoutKt.mainAxisMin(r5, r6, r4)
            int r6 = androidx.compose.foundation.layout.FlowLayoutKt.crossAxisMin(r5, r6, r4)
            long r6 = androidx.collection.IntIntPair.m24constructorimpl(r4, r6)
            androidx.collection.IntIntPair r4 = androidx.collection.IntIntPair.m21boximpl(r6)
            r3.collapseSize = r4
            boolean r4 = r5 instanceof androidx.compose.ui.layout.Measurable
            if (r4 == 0) goto L4f
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            goto L50
        L4f:
            r5 = r0
        L50:
            r3.collapseMeasurable = r5
            r3.collapsePlaceable = r0
        L54:
            return
    }

    /* renamed from: setOverflowMeasurables-VKLhPVY$foundation_layout_release  reason: not valid java name */
    public final void m612setOverflowMeasurablesVKLhPVY$foundation_layout_release(androidx.compose.foundation.layout.FlowLineMeasurePolicy r10, long r11, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, ? extends androidx.compose.ui.layout.Measurable> r13) {
            r9 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r9.itemShown = r0
            r9.getOverflowMeasurable = r13
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r2 = r13.invoke(r2, r1)
            r5 = r2
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object r13 = r13.invoke(r0, r1)
            r6 = r13
            androidx.compose.ui.layout.Measurable r6 = (androidx.compose.ui.layout.Measurable) r6
            r3 = r9
            r4 = r10
            r7 = r11
            r3.m610setOverflowMeasurableshBUhpc$foundation_layout_release(r4, r5, r6, r7)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowLayoutOverflowState(type="
            r0.<init>(r1)
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = r2.type
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", minLinesToShowCollapse="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.minLinesToShowCollapse
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", minCrossAxisSizeToShowCollapse="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.minCrossAxisSizeToShowCollapse
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
