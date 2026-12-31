package androidx.compose.foundation.layout;
/* compiled from: FlowLayoutBuildingBlocks.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002\"#B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ8\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003JZ\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks;", "", "maxItemsInMainAxis", "", "overflow", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "(ILandroidx/compose/foundation/layout/FlowLayoutOverflowState;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "getWrapEllipsisInfo", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "wrapInfo", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "hasNext", "", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "getWrapInfo", "nextItemHasNext", "leftOver", "Landroidx/collection/IntIntPair;", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "getWrapInfo-OpUlnko", "(ZIJLandroidx/collection/IntIntPair;IIIZZ)Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "WrapEllipsisInfo", "WrapInfo", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowLayoutBuildingBlocks {
    public static final int $stable = 8;
    private final long constraints;
    private final int crossAxisSpacing;
    private final int mainAxisSpacing;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final androidx.compose.foundation.layout.FlowLayoutOverflowState overflow;

    /* compiled from: FlowLayoutBuildingBlocks.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "", "ellipsis", "Landroidx/compose/ui/layout/Measurable;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "ellipsisSize", "Landroidx/collection/IntIntPair;", "placeEllipsisOnLastContentLine", "", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/layout/Placeable;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEllipsis", "()Landroidx/compose/ui/layout/Measurable;", "getEllipsisSize-OO21N7I", "()J", "J", "getPlaceEllipsisOnLastContentLine", "()Z", "setPlaceEllipsisOnLastContentLine", "(Z)V", "getPlaceable", "()Landroidx/compose/ui/layout/Placeable;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WrapEllipsisInfo {
        public static final int $stable = 8;
        private final androidx.compose.ui.layout.Measurable ellipsis;
        private final long ellipsisSize;
        private boolean placeEllipsisOnLastContentLine;
        private final androidx.compose.ui.layout.Placeable placeable;

        static {
                return
        }

        private WrapEllipsisInfo(androidx.compose.ui.layout.Measurable r1, androidx.compose.ui.layout.Placeable r2, long r3, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.ellipsis = r1
                r0.placeable = r2
                r0.ellipsisSize = r3
                r0.placeEllipsisOnLastContentLine = r5
                return
        }

        public /* synthetic */ WrapEllipsisInfo(androidx.compose.ui.layout.Measurable r8, androidx.compose.ui.layout.Placeable r9, long r10, boolean r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
                r7 = this;
                r13 = r13 & 8
                if (r13 == 0) goto L5
                r12 = 1
            L5:
                r5 = r12
                r6 = 0
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                r0.<init>(r1, r2, r3, r5, r6)
                return
        }

        public /* synthetic */ WrapEllipsisInfo(androidx.compose.ui.layout.Measurable r1, androidx.compose.ui.layout.Placeable r2, long r3, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r5)
                return
        }

        public final androidx.compose.ui.layout.Measurable getEllipsis() {
                r1 = this;
                androidx.compose.ui.layout.Measurable r0 = r1.ellipsis
                return r0
        }

        /* renamed from: getEllipsisSize-OO21N7I  reason: not valid java name */
        public final long m605getEllipsisSizeOO21N7I() {
                r2 = this;
                long r0 = r2.ellipsisSize
                return r0
        }

        public final boolean getPlaceEllipsisOnLastContentLine() {
                r1 = this;
                boolean r0 = r1.placeEllipsisOnLastContentLine
                return r0
        }

        public final androidx.compose.ui.layout.Placeable getPlaceable() {
                r1 = this;
                androidx.compose.ui.layout.Placeable r0 = r1.placeable
                return r0
        }

        public final void setPlaceEllipsisOnLastContentLine(boolean r1) {
                r0 = this;
                r0.placeEllipsisOnLastContentLine = r1
                return
        }
    }

    /* compiled from: FlowLayoutBuildingBlocks.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "", "isLastItemInLine", "", "isLastItemInContainer", "(ZZ)V", "()Z", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WrapInfo {
        public static final int $stable = 0;
        private final boolean isLastItemInContainer;
        private final boolean isLastItemInLine;

        static {
                return
        }

        public WrapInfo() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        public WrapInfo(boolean r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.isLastItemInLine = r1
                r0.isLastItemInContainer = r2
                return
        }

        public /* synthetic */ WrapInfo(boolean r2, boolean r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r1 = this;
                r5 = r4 & 1
                r0 = 0
                if (r5 == 0) goto L6
                r2 = r0
            L6:
                r4 = r4 & 2
                if (r4 == 0) goto Lb
                r3 = r0
            Lb:
                r1.<init>(r2, r3)
                return
        }

        public final boolean isLastItemInContainer() {
                r1 = this;
                boolean r0 = r1.isLastItemInContainer
                return r0
        }

        public final boolean isLastItemInLine() {
                r1 = this;
                boolean r0 = r1.isLastItemInLine
                return r0
        }
    }

    static {
            return
    }

    private FlowLayoutBuildingBlocks(int r1, androidx.compose.foundation.layout.FlowLayoutOverflowState r2, long r3, int r5, int r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.maxItemsInMainAxis = r1
            r0.overflow = r2
            r0.constraints = r3
            r0.maxLines = r5
            r0.mainAxisSpacing = r6
            r0.crossAxisSpacing = r7
            return
    }

    public /* synthetic */ FlowLayoutBuildingBlocks(int r1, androidx.compose.foundation.layout.FlowLayoutOverflowState r2, long r3, int r5, int r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7)
            return
    }

    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapEllipsisInfo getWrapEllipsisInfo(androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapInfo r2, boolean r3, int r4, int r5, int r6, int r7) {
            r1 = this;
            boolean r2 = r2.isLastItemInContainer()
            r0 = 0
            if (r2 != 0) goto L8
            return r0
        L8:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r2 = r1.overflow
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r2 = r2.ellipsisInfo$foundation_layout_release(r3, r4, r5)
            if (r2 != 0) goto L11
            return r0
        L11:
            if (r4 < 0) goto L26
            if (r7 == 0) goto L24
            long r3 = r2.m605getEllipsisSizeOO21N7I()
            int r3 = androidx.collection.IntIntPair.m28getFirstimpl(r3)
            int r6 = r6 - r3
            if (r6 < 0) goto L26
            int r3 = r1.maxItemsInMainAxis
            if (r7 >= r3) goto L26
        L24:
            r3 = 1
            goto L27
        L26:
            r3 = 0
        L27:
            r2.setPlaceEllipsisOnLastContentLine(r3)
            return r2
    }

    /* renamed from: getWrapInfo-OpUlnko  reason: not valid java name */
    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapInfo m604getWrapInfoOpUlnko(boolean r14, int r15, long r16, androidx.collection.IntIntPair r18, int r19, int r20, int r21, boolean r22, boolean r23) {
            r13 = this;
            r11 = r13
            r0 = r15
            r1 = r19
            r2 = r21
            int r7 = r20 + r2
            r12 = 1
            if (r18 != 0) goto L11
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            r0.<init>(r12, r12)
            return r0
        L11:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r3 = r11.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r3 = r3.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r4 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible
            if (r3 != r4) goto L1c
            goto L36
        L1c:
            int r3 = r11.maxLines
            if (r1 < r3) goto L21
            goto L30
        L21:
            int r3 = androidx.collection.IntIntPair.m29getSecondimpl(r16)
            long r4 = r18.m32unboximpl()
            int r4 = androidx.collection.IntIntPair.m29getSecondimpl(r4)
            int r3 = r3 - r4
            if (r3 >= 0) goto L36
        L30:
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            r0.<init>(r12, r12)
            return r0
        L36:
            if (r0 != 0) goto L39
            goto L98
        L39:
            int r3 = r11.maxItemsInMainAxis
            if (r0 < r3) goto L3e
            goto L4d
        L3e:
            int r3 = androidx.collection.IntIntPair.m28getFirstimpl(r16)
            long r4 = r18.m32unboximpl()
            int r4 = androidx.collection.IntIntPair.m28getFirstimpl(r4)
            int r3 = r3 - r4
            if (r3 >= 0) goto L98
        L4d:
            if (r22 == 0) goto L55
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            r0.<init>(r12, r12)
            return r0
        L55:
            long r3 = r11.constraints
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            int r3 = androidx.collection.IntIntPair.m29getSecondimpl(r16)
            int r4 = r11.crossAxisSpacing
            int r3 = r3 - r4
            int r3 = r3 - r2
            long r3 = androidx.collection.IntIntPair.m24constructorimpl(r0, r3)
            long r5 = r18.m32unboximpl()
            int r0 = androidx.collection.IntIntPair.m28getFirstimpl(r5)
            int r2 = r11.mainAxisSpacing
            int r0 = r0 - r2
            long r5 = r18.m32unboximpl()
            int r2 = androidx.collection.IntIntPair.m29getSecondimpl(r5)
            long r5 = androidx.collection.IntIntPair.m24constructorimpl(r0, r2)
            androidx.collection.IntIntPair r5 = androidx.collection.IntIntPair.m21boximpl(r5)
            int r6 = r1 + 1
            r9 = 1
            r10 = 0
            r2 = 0
            r8 = 0
            r0 = r13
            r1 = r14
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = r0.m604getWrapInfoOpUlnko(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r1 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            boolean r0 = r0.isLastItemInContainer()
            r1.<init>(r12, r0)
            return r1
        L98:
            long r3 = r18.m32unboximpl()
            int r3 = androidx.collection.IntIntPair.m29getSecondimpl(r3)
            int r3 = java.lang.Math.max(r2, r3)
            int r7 = r20 + r3
            if (r23 == 0) goto Laa
            r3 = 0
            goto Lb1
        Laa:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r3 = r11.overflow
            r4 = r14
            androidx.collection.IntIntPair r3 = r3.m609ellipsisSizeF35zmw$foundation_layout_release(r14, r1, r7)
        Lb1:
            r5 = r3
            if (r5 == 0) goto L118
            r5.m32unboximpl()
            int r0 = r0 + r12
            int r3 = r11.maxItemsInMainAxis
            if (r0 < r3) goto Lbd
            goto Ld8
        Lbd:
            int r0 = androidx.collection.IntIntPair.m28getFirstimpl(r16)
            long r3 = r18.m32unboximpl()
            int r3 = androidx.collection.IntIntPair.m28getFirstimpl(r3)
            int r0 = r0 - r3
            int r3 = r11.mainAxisSpacing
            int r0 = r0 - r3
            long r3 = r5.m32unboximpl()
            int r3 = androidx.collection.IntIntPair.m28getFirstimpl(r3)
            int r0 = r0 - r3
            if (r0 >= 0) goto L118
        Ld8:
            if (r23 == 0) goto Le0
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            r0.<init>(r12, r12)
            return r0
        Le0:
            long r3 = r11.constraints
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            int r3 = androidx.collection.IntIntPair.m29getSecondimpl(r16)
            int r4 = r11.crossAxisSpacing
            int r3 = r3 - r4
            long r8 = r18.m32unboximpl()
            int r4 = androidx.collection.IntIntPair.m29getSecondimpl(r8)
            int r2 = java.lang.Math.max(r2, r4)
            int r3 = r3 - r2
            long r3 = androidx.collection.IntIntPair.m24constructorimpl(r0, r3)
            int r6 = r1 + 1
            r9 = 1
            r10 = 1
            r1 = 0
            r2 = 0
            r8 = 0
            r0 = r13
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = r0.m604getWrapInfoOpUlnko(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r1 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            boolean r2 = r0.isLastItemInContainer()
            boolean r0 = r0.isLastItemInContainer()
            r1.<init>(r2, r0)
            return r1
        L118:
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo
            r1 = 0
            r0.<init>(r1, r1)
            return r0
    }
}
