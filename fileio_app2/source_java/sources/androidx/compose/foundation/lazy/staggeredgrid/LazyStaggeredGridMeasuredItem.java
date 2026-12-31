package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0004J\u001d\u0010C\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0016\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KJ\u001e\u0010L\u001a\u00020A2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004J(\u0010L\u001a\u00020A2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0016J\b\u0010Q\u001a\u00020RH\u0016J\u000e\u0010S\u001a\u00020A2\u0006\u0010&\u001a\u00020\u0004J+\u0010T\u001a\u000203*\u0002032\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040VH\u0082\bø\u0001\u0000¢\u0006\u0004\bW\u0010XR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u00020\u0015X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u001a\u0010!\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010 \"\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0014\u0010\r\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u000e\u0010&\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b(\u0010\u001eR\u0011\u0010)\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0014\u0010+\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u000e\u0010-\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010 \"\u0004\b1\u0010#R&\u00104\u001a\u0002032\u0006\u00102\u001a\u000203@RX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b5\u0010\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u001eR\u001c\u00108\u001a\u000209X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b:\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001eR\u0018\u0010<\u001a\u00020\u0004*\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0019\u0010)\u001a\u00020\u0004*\u00020\t8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "index", "", "key", "", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "isVertical", "", "spacing", "lane", "span", "beforeContentPadding", "afterContentPadding", "contentType", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getConstraints-msEJaDk", "()J", "J", "getContentType", "()Ljava/lang/Object;", "crossAxisSize", "getCrossAxisSize", "()I", "getIndex", "()Z", "isVisible", "setVisible", "(Z)V", "getKey", "getLane", "mainAxisLayoutSize", "mainAxisOffset", "getMainAxisOffset", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "maxMainAxisOffset", "minMainAxisOffset", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "<set-?>", "Landroidx/compose/ui/unit/IntOffset;", "offset", "getOffset-nOcc-ac", "placeablesCount", "getPlaceablesCount", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "getSpan", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "getOffset", "getOffset-Bjo55l4", "(I)J", "getParentData", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "context", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "crossAxis", "crossAxisOffset", "layoutWidth", "layoutHeight", "toString", "", "updateMainAxisLayoutSize", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasuredItem implements androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> animator;
    private final int beforeContentPadding;
    private final long constraints;
    private final java.lang.Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private boolean isVisible;
    private final java.lang.Object key;
    private final int lane;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final java.util.List<androidx.compose.ui.layout.Placeable> placeables;
    private final long size;
    private final int span;

    static {
            return
    }

    private LazyStaggeredGridMeasuredItem(int r1, java.lang.Object r2, java.util.List<? extends androidx.compose.ui.layout.Placeable> r3, boolean r4, int r5, int r6, int r7, int r8, int r9, java.lang.Object r10, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r11, long r12) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            r0.key = r2
            r0.placeables = r3
            r0.isVertical = r4
            r0.lane = r6
            r0.span = r7
            r0.beforeContentPadding = r8
            r0.afterContentPadding = r9
            r0.contentType = r10
            r0.animator = r11
            r0.constraints = r12
            r1 = 1
            r0.isVisible = r1
            boolean r2 = r3.isEmpty()
            r4 = 0
            r6 = 0
            if (r2 == 0) goto L26
            r2 = r4
            goto L6f
        L26:
            java.lang.Object r2 = r3.get(r6)
            androidx.compose.ui.layout.Placeable r2 = (androidx.compose.ui.layout.Placeable) r2
            boolean r7 = r0.isVertical()
            if (r7 == 0) goto L37
            int r2 = r2.getHeight()
            goto L3b
        L37:
            int r2 = r2.getWidth()
        L3b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            if (r1 > r7) goto L6f
            r8 = r1
        L48:
            java.lang.Object r9 = r3.get(r8)
            androidx.compose.ui.layout.Placeable r9 = (androidx.compose.ui.layout.Placeable) r9
            boolean r10 = r0.isVertical()
            if (r10 == 0) goto L59
            int r9 = r9.getHeight()
            goto L5d
        L59:
            int r9 = r9.getWidth()
        L5d:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Comparable r9 = (java.lang.Comparable) r9
            int r10 = r9.compareTo(r2)
            if (r10 <= 0) goto L6a
            r2 = r9
        L6a:
            if (r8 == r7) goto L6f
            int r8 = r8 + 1
            goto L48
        L6f:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L78
            int r2 = r2.intValue()
            goto L79
        L78:
            r2 = r6
        L79:
            r0.mainAxisSize = r2
            int r2 = r2 + r5
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r6)
            r0.mainAxisSizeWithSpacings = r2
            java.util.List<androidx.compose.ui.layout.Placeable> r2 = r0.placeables
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L8b
            goto Ld4
        L8b:
            java.lang.Object r3 = r2.get(r6)
            androidx.compose.ui.layout.Placeable r3 = (androidx.compose.ui.layout.Placeable) r3
            boolean r4 = r0.isVertical()
            if (r4 == 0) goto L9c
            int r3 = r3.getWidth()
            goto La0
        L9c:
            int r3 = r3.getHeight()
        La0:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            if (r1 > r4) goto Ld3
        Lac:
            java.lang.Object r5 = r2.get(r1)
            androidx.compose.ui.layout.Placeable r5 = (androidx.compose.ui.layout.Placeable) r5
            boolean r7 = r0.isVertical()
            if (r7 == 0) goto Lbd
            int r5 = r5.getWidth()
            goto Lc1
        Lbd:
            int r5 = r5.getHeight()
        Lc1:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r7 = r5.compareTo(r3)
            if (r7 <= 0) goto Lce
            r3 = r5
        Lce:
            if (r1 == r4) goto Ld3
            int r1 = r1 + 1
            goto Lac
        Ld3:
            r4 = r3
        Ld4:
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto Ldc
            int r6 = r4.intValue()
        Ldc:
            r0.crossAxisSize = r6
            r1 = -1
            r0.mainAxisLayoutSize = r1
            boolean r1 = r0.isVertical()
            if (r1 == 0) goto Lee
            int r1 = r0.mainAxisSize
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r6, r1)
            goto Lf4
        Lee:
            int r1 = r0.mainAxisSize
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r6)
        Lf4:
            r0.size = r1
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            r0.offset = r1
            return
    }

    public /* synthetic */ LazyStaggeredGridMeasuredItem(int r1, java.lang.Object r2, java.util.List r3, boolean r4, int r5, int r6, int r7, int r8, int r9, java.lang.Object r10, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r11, long r12, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    /* renamed from: copy-4Tuh3kE  reason: not valid java name */
    private final long m897copy4Tuh3kE(long r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r5) {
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
    private final int m898getMainAxisgyyYBs(long r2) {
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
            long r0 = r7.mo880getOffsetnOccac()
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
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r2 = r7.animator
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

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk */
    public long mo792getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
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

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
            r1 = this;
            int r0 = r1.lane
            return r0
    }

    public final int getMainAxisOffset() {
            r2 = this;
            boolean r0 = r2.isVertical()
            if (r0 != 0) goto Lf
            long r0 = r2.mo880getOffsetnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            goto L17
        Lf:
            long r0 = r2.mo880getOffsetnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
        L17:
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
            long r0 = r2.mo880getOffsetnOccac()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* renamed from: getOffset-nOcc-ac */
    public long mo880getOffsetnOccac() {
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

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* renamed from: getSize-YbymL2g */
    public long mo881getSizeYbymL2g() {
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

    public final boolean isVisible() {
            r1 = this;
            boolean r0 = r1.isVisible
            return r0
    }

    public final void place(androidx.compose.ui.layout.Placeable.PlacementScope r13, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r14) {
            r12 = this;
            int r0 = r12.mainAxisLayoutSize
            r1 = -1
            if (r0 == r1) goto Ld8
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r12.placeables
            int r1 = r0.size()
            r2 = 0
        Lc:
            if (r2 >= r1) goto Ld7
            java.lang.Object r3 = r0.get(r2)
            r5 = r3
            androidx.compose.ui.layout.Placeable r5 = (androidx.compose.ui.layout.Placeable) r5
            int r3 = r12.minMainAxisOffset
            boolean r4 = r12.isVertical()
            if (r4 == 0) goto L22
            int r4 = r5.getHeight()
            goto L26
        L22:
            int r4 = r5.getWidth()
        L26:
            int r3 = r3 - r4
            int r4 = r12.maxMainAxisOffset
            long r6 = r12.mo880getOffsetnOccac()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r8 = r12.animator
            java.lang.Object r9 = r12.getKey()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r8 = r8.getAnimation(r9, r2)
            if (r8 == 0) goto L62
            long r9 = r8.m840getPlacementDeltanOccac()
            long r9 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r6, r9)
            int r11 = r12.m898getMainAxisgyyYBs(r6)
            if (r11 > r3) goto L4d
            int r11 = r12.m898getMainAxisgyyYBs(r9)
            if (r11 <= r3) goto L59
        L4d:
            int r3 = r12.m898getMainAxisgyyYBs(r6)
            if (r3 < r4) goto L5c
            int r3 = r12.m898getMainAxisgyyYBs(r9)
            if (r3 < r4) goto L5c
        L59:
            r8.cancelPlacementAnimation()
        L5c:
            androidx.compose.ui.graphics.layer.GraphicsLayer r3 = r8.getLayer()
            r6 = r9
            goto L63
        L62:
            r3 = 0
        L63:
            boolean r4 = r14.getReverseLayout()
            if (r4 == 0) goto Lb2
            boolean r4 = r12.isVertical()
            if (r4 == 0) goto L74
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            goto L8c
        L74:
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            int r9 = r12.mainAxisLayoutSize
            int r9 = r9 - r4
            boolean r4 = r12.isVertical()
            if (r4 == 0) goto L86
            int r4 = r5.getHeight()
            goto L8a
        L86:
            int r4 = r5.getWidth()
        L8a:
            int r4 = r9 - r4
        L8c:
            boolean r9 = r12.isVertical()
            if (r9 == 0) goto Laa
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            int r7 = r12.mainAxisLayoutSize
            int r7 = r7 - r6
            boolean r6 = r12.isVertical()
            if (r6 == 0) goto La4
            int r6 = r5.getHeight()
            goto La8
        La4:
            int r6 = r5.getWidth()
        La8:
            int r7 = r7 - r6
            goto Lae
        Laa:
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
        Lae:
            long r6 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r7)
        Lb2:
            long r9 = r14.m885getContentOffsetnOccac()
            long r6 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r6, r9)
            if (r8 != 0) goto Lbd
            goto Lc0
        Lbd:
            r8.m842setFinalOffsetgyyYBs(r6)
        Lc0:
            if (r3 == 0) goto Lcb
            r10 = 4
            r11 = 0
            r9 = 0
            r4 = r13
            r8 = r3
            androidx.compose.ui.layout.Placeable.PlacementScope.m5242placeRelativeWithLayeraW9wM$default(r4, r5, r6, r8, r9, r10, r11)
            goto Ld3
        Lcb:
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            r4 = r13
            androidx.compose.ui.layout.Placeable.PlacementScope.m5241placeRelativeWithLayeraW9wM$default(r4, r5, r6, r8, r9, r10, r11)
        Ld3:
            int r2 = r2 + 1
            goto Lc
        Ld7:
            return
        Ld8:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "position() should be called first"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
    }

    public final void position(int r2, int r3, int r4) {
            r1 = this;
            r1.mainAxisLayoutSize = r4
            int r0 = r1.beforeContentPadding
            int r0 = -r0
            r1.minMainAxisOffset = r0
            int r0 = r1.afterContentPadding
            int r4 = r4 + r0
            r1.maxMainAxisOffset = r4
            boolean r4 = r1.isVertical()
            if (r4 == 0) goto L17
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r2)
            goto L1b
        L17:
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r2, r3)
        L1b:
            r1.offset = r2
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int r2, int r3, int r4, int r5) {
            r1 = this;
            boolean r0 = r1.isVertical()
            if (r0 == 0) goto L7
            r4 = r5
        L7:
            r1.position(r2, r3, r4)
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean r1) {
            r0 = this;
            r0.nonScrollableItem = r1
            return
    }

    public final void setVisible(boolean r1) {
            r0 = this;
            r0.isVisible = r1
            return
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = super.toString()
            return r0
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
