package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasuredItem.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0002\u0010\u001cJ\u000e\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0004J\u001d\u0010G\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u000e\u0010K\u001a\u00020E2\u0006\u0010L\u001a\u00020MJ(\u0010N\u001a\u00020E2\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0004H\u0016J6\u0010N\u001a\u00020E2\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010S\u001a\u00020E2\u0006\u0010+\u001a\u00020\u0004J+\u0010T\u001a\u00020\u0014*\u00020\u00142\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040VH\u0082\bø\u0001\u0000¢\u0006\u0004\bW\u0010XR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0018\u001a\u00020\u0019X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010(R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0014\u0010\u001a\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0014\u0010.\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u000e\u00100\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010(\"\u0004\b4\u00105R&\u00106\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014@RX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010#\u001a\u0004\b7\u0010\"R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010 R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010 R\u001c\u0010<\u001a\u00020=X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010#\u001a\u0004\b>\u0010\"R\u0014\u0010\u001b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010 R\u0016\u0010\u0013\u001a\u00020\u0014X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010#R\u0018\u0010@\u001a\u00020\u0004*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0018\u0010,\u001a\u00020\u0004*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010C\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "index", "", "key", "", "isVertical", "", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeContentPadding", "afterContentPadding", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "contentType", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "lane", "span", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/LayoutDirection;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "column", "getColumn", "()I", "getConstraints-msEJaDk", "()J", "J", "getContentType", "()Ljava/lang/Object;", "getCrossAxisSize", "getIndex", "()Z", "getKey", "getLane", "mainAxisLayoutSize", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "maxMainAxisOffset", "minMainAxisOffset", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", "offset", "getOffset-nOcc-ac", "placeablesCount", "getPlaceablesCount", "row", "getRow", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "getSpan", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "getOffset", "getOffset-Bjo55l4", "(I)J", "getParentData", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "position", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "updateMainAxisLayoutSize", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridMeasuredItem implements androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> animator;
    private final int beforeContentPadding;
    private int column;
    private final long constraints;
    private final java.lang.Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private final java.lang.Object key;
    private final int lane;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final java.util.List<androidx.compose.ui.layout.Placeable> placeables;
    private final boolean reverseLayout;
    private int row;
    private final long size;
    private final int span;
    private final long visualOffset;

    static {
            return
    }

    private LazyGridMeasuredItem(int r9, java.lang.Object r10, boolean r11, int r12, int r13, boolean r14, androidx.compose.ui.unit.LayoutDirection r15, int r16, int r17, java.util.List<? extends androidx.compose.ui.layout.Placeable> r18, long r19, java.lang.Object r21, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r22, long r23, int r25, int r26) {
            r8 = this;
            r0 = r8
            r1 = r18
            r8.<init>()
            r2 = r9
            r0.index = r2
            r2 = r10
            r0.key = r2
            r2 = r11
            r0.isVertical = r2
            r2 = r12
            r0.crossAxisSize = r2
            r2 = r14
            r0.reverseLayout = r2
            r2 = r15
            r0.layoutDirection = r2
            r2 = r16
            r0.beforeContentPadding = r2
            r2 = r17
            r0.afterContentPadding = r2
            r0.placeables = r1
            r2 = r19
            r0.visualOffset = r2
            r2 = r21
            r0.contentType = r2
            r2 = r22
            r0.animator = r2
            r2 = r23
            r0.constraints = r2
            r2 = r25
            r0.lane = r2
            r2 = r26
            r0.span = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.mainAxisLayoutSize = r2
            int r2 = r18.size()
            r3 = 0
            r4 = r3
            r5 = r4
        L45:
            if (r4 >= r2) goto L63
            java.lang.Object r6 = r1.get(r4)
            androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
            boolean r7 = r8.isVertical()
            if (r7 == 0) goto L58
            int r6 = r6.getHeight()
            goto L5c
        L58:
            int r6 = r6.getWidth()
        L5c:
            int r5 = java.lang.Math.max(r5, r6)
            int r4 = r4 + 1
            goto L45
        L63:
            r0.mainAxisSize = r5
            int r1 = r5 + r13
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            r0.mainAxisSizeWithSpacings = r1
            boolean r1 = r8.isVertical()
            if (r1 == 0) goto L7a
            int r1 = r0.crossAxisSize
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r5)
            goto L80
        L7a:
            int r1 = r0.crossAxisSize
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r5, r1)
        L80:
            r0.size = r1
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            r0.offset = r1
            r1 = -1
            r0.row = r1
            r0.column = r1
            return
    }

    public /* synthetic */ LazyGridMeasuredItem(int r1, java.lang.Object r2, boolean r3, int r4, int r5, boolean r6, androidx.compose.ui.unit.LayoutDirection r7, int r8, int r9, java.util.List r10, long r11, java.lang.Object r13, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r14, long r15, int r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r17, r18)
            return
    }

    /* renamed from: copy-4Tuh3kE  reason: not valid java name */
    private final long m823copy4Tuh3kE(long r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r5) {
            r2 = this;
            boolean r0 = r2.isVertical()
            if (r0 == 0) goto Lb
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            goto L1d
        Lb:
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r5.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L1d:
            boolean r1 = r2.isVertical()
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            if (r1 == 0) goto L35
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
        L35:
            long r3 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r3)
            return r3
    }

    /* renamed from: getMainAxis--gyyYBs  reason: not valid java name */
    private final int m824getMainAxisgyyYBs(long r2) {
            r1 = this;
            boolean r0 = r1.isVertical()
            if (r0 == 0) goto Lb
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            goto Lf
        Lb:
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
        Lf:
            return r2
    }

    private final int getMainAxisSize(androidx.compose.ui.layout.Placeable r2) {
            r1 = this;
            boolean r0 = r1.isVertical()
            if (r0 == 0) goto Lb
            int r2 = r2.getHeight()
            goto Lf
        Lb:
            int r2 = r2.getWidth()
        Lf:
            return r2
    }

    public final void applyScrollDelta(int r8) {
            r7 = this;
            boolean r0 = r7.getNonScrollableItem()
            if (r0 == 0) goto L7
            return
        L7:
            long r0 = r7.mo817getOffsetnOccac()
            boolean r2 = r7.isVertical()
            if (r2 == 0) goto L16
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            goto L1b
        L16:
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            int r2 = r2 + r8
        L1b:
            boolean r3 = r7.isVertical()
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            if (r3 == 0) goto L26
            int r0 = r0 + r8
        L26:
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r2, r0)
            r7.offset = r0
            int r0 = r7.getPlaceablesCount()
            r1 = 0
        L31:
            if (r1 >= r0) goto L72
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r2 = r7.animator
            java.lang.Object r3 = r7.getKey()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r2 = r2.getAnimation(r3, r1)
            if (r2 == 0) goto L6f
            long r3 = r2.m841getRawOffsetnOccac()
            boolean r5 = r7.isVertical()
            if (r5 == 0) goto L4e
            int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            goto L5d
        L4e:
            int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            int r5 = r5 + r8
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
        L5d:
            boolean r6 = r7.isVertical()
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            if (r6 == 0) goto L68
            int r3 = r3 + r8
        L68:
            long r3 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r5, r3)
            r2.m844setRawOffsetgyyYBs(r3)
        L6f:
            int r1 = r1 + 1
            goto L31
        L72:
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getColumn() {
            r1 = this;
            int r0 = r1.column
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk */
    public long mo792getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public java.lang.Object getContentType() {
            r1 = this;
            java.lang.Object r0 = r1.contentType
            return r0
    }

    public final int getCrossAxisSize() {
            r1 = this;
            int r0 = r1.crossAxisSize
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
            r1 = this;
            int r0 = r1.lane
            return r0
    }

    public final int getMainAxisSize() {
            r1 = this;
            int r0 = r1.mainAxisSize
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
            r1 = this;
            int r0 = r1.mainAxisSizeWithSpacings
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean getNonScrollableItem() {
            r1 = this;
            boolean r0 = r1.nonScrollableItem
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getOffset-Bjo55l4 */
    public long mo793getOffsetBjo55l4(int r3) {
            r2 = this;
            long r0 = r2.mo817getOffsetnOccac()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* renamed from: getOffset-nOcc-ac */
    public long mo817getOffsetnOccac() {
            r2 = this;
            long r0 = r2.offset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public java.lang.Object getParentData(int r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r1.placeables
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.layout.Placeable r2 = (androidx.compose.ui.layout.Placeable) r2
            java.lang.Object r2 = r2.getParentData()
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getPlaceablesCount() {
            r1 = this;
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r1.placeables
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getRow() {
            r1 = this;
            int r0 = r1.row
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* renamed from: getSize-YbymL2g */
    public long mo818getSizeYbymL2g() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
            r1 = this;
            int r0 = r1.span
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    public final void place(androidx.compose.ui.layout.Placeable.PlacementScope r12) {
            r11 = this;
            int r0 = r11.mainAxisLayoutSize
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto Lce
            int r0 = r11.getPlaceablesCount()
            r1 = 0
        Lb:
            if (r1 >= r0) goto Lcd
            java.util.List<androidx.compose.ui.layout.Placeable> r2 = r11.placeables
            java.lang.Object r2 = r2.get(r1)
            r4 = r2
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            int r2 = r11.minMainAxisOffset
            int r3 = r11.getMainAxisSize(r4)
            int r2 = r2 - r3
            int r3 = r11.maxMainAxisOffset
            long r5 = r11.mo817getOffsetnOccac()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r7 = r11.animator
            java.lang.Object r8 = r11.getKey()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r7 = r7.getAnimation(r8, r1)
            if (r7 == 0) goto L58
            long r8 = r7.m840getPlacementDeltanOccac()
            long r8 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r8)
            int r10 = r11.m824getMainAxisgyyYBs(r5)
            if (r10 > r2) goto L43
            int r10 = r11.m824getMainAxisgyyYBs(r8)
            if (r10 <= r2) goto L4f
        L43:
            int r2 = r11.m824getMainAxisgyyYBs(r5)
            if (r2 < r3) goto L52
            int r2 = r11.m824getMainAxisgyyYBs(r8)
            if (r2 < r3) goto L52
        L4f:
            r7.cancelPlacementAnimation()
        L52:
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r7.getLayer()
            r5 = r8
            goto L59
        L58:
            r2 = 0
        L59:
            boolean r3 = r11.reverseLayout
            if (r3 == 0) goto L90
            boolean r3 = r11.isVertical()
            if (r3 == 0) goto L68
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            goto L75
        L68:
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            int r8 = r11.mainAxisLayoutSize
            int r8 = r8 - r3
            int r3 = r11.getMainAxisSize(r4)
            int r3 = r8 - r3
        L75:
            boolean r8 = r11.isVertical()
            if (r8 == 0) goto L88
            int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
            int r6 = r11.mainAxisLayoutSize
            int r6 = r6 - r5
            int r5 = r11.getMainAxisSize(r4)
            int r6 = r6 - r5
            goto L8c
        L88:
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
        L8c:
            long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r6)
        L90:
            long r8 = r11.visualOffset
            long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r8)
            if (r7 != 0) goto L99
            goto L9c
        L99:
            r7.m842setFinalOffsetgyyYBs(r5)
        L9c:
            boolean r3 = r11.isVertical()
            if (r3 == 0) goto Lb6
            if (r2 == 0) goto Lad
            r9 = 4
            r10 = 0
            r8 = 0
            r3 = r12
            r7 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.m5244placeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Lc9
        Lad:
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r12
            androidx.compose.ui.layout.Placeable.PlacementScope.m5243placeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Lc9
        Lb6:
            if (r2 == 0) goto Lc1
            r9 = 4
            r10 = 0
            r8 = 0
            r3 = r12
            r7 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.m5242placeRelativeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Lc9
        Lc1:
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r12
            androidx.compose.ui.layout.Placeable.PlacementScope.m5241placeRelativeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
        Lc9:
            int r1 = r1 + 1
            goto Lb
        Lcd:
            return
        Lce:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "position() should be called first"
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int r8, int r9, int r10, int r11) {
            r7 = this;
            r5 = -1
            r6 = -1
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.position(r1, r2, r3, r4, r5, r6)
            return
    }

    public final void position(int r2, int r3, int r4, int r5, int r6, int r7) {
            r1 = this;
            boolean r0 = r1.isVertical()
            if (r0 == 0) goto L8
            r0 = r5
            goto L9
        L8:
            r0 = r4
        L9:
            r1.mainAxisLayoutSize = r0
            boolean r0 = r1.isVertical()
            if (r0 == 0) goto L12
            goto L13
        L12:
            r4 = r5
        L13:
            boolean r5 = r1.isVertical()
            if (r5 == 0) goto L24
            androidx.compose.ui.unit.LayoutDirection r5 = r1.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r5 != r0) goto L24
            int r4 = r4 - r3
            int r3 = r1.crossAxisSize
            int r3 = r4 - r3
        L24:
            boolean r4 = r1.isVertical()
            if (r4 == 0) goto L2f
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r2)
            goto L33
        L2f:
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r2, r3)
        L33:
            r1.offset = r2
            r1.row = r6
            r1.column = r7
            int r2 = r1.beforeContentPadding
            int r2 = -r2
            r1.minMainAxisOffset = r2
            int r2 = r1.mainAxisLayoutSize
            int r3 = r1.afterContentPadding
            int r2 = r2 + r3
            r1.maxMainAxisOffset = r2
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean r1) {
            r0 = this;
            r0.nonScrollableItem = r1
            return
    }

    public final void updateMainAxisLayoutSize(int r2) {
            r1 = this;
            r1.mainAxisLayoutSize = r2
            int r0 = r1.afterContentPadding
            int r2 = r2 + r0
            r1.maxMainAxisOffset = r2
            return
    }
}
