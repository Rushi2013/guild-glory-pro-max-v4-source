package androidx.compose.foundation.lazy;
/* compiled from: LazyListMeasuredItem.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ\u0016\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\tJ\u001d\u00106\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0016\u0010L\u001a\u00020F2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\tJ\u001e\u0010P\u001a\u00020F2\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u0004J(\u0010P\u001a\u00020F2\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u0004H\u0016J\u000e\u0010U\u001a\u00020F2\u0006\u0010+\u001a\u00020\u0004J+\u0010V\u001a\u00020\u0015*\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040XH\u0082\bø\u0001\u0000¢\u0006\u0004\bY\u0010ZR\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u00020\u001cX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010'R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0014\u0010)\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u000e\u0010.\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010'\"\u0004\b2\u00103R\u001e\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010%R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u00020\u0015X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010 R\u0018\u0010?\u001a\u00020\u0004*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0018\u0010B\u001a\u00020\u0004*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "index", "", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "isVertical", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "key", "", "contentType", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(ILjava/util/List;ZLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getConstraints-msEJaDk", "()J", "J", "getContentType", "()Ljava/lang/Object;", "crossAxisSize", "getCrossAxisSize", "()I", "getIndex", "()Z", "getKey", "lane", "getLane", "mainAxisLayoutSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "maxMainAxisOffset", "minMainAxisOffset", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", "<set-?>", "offset", "getOffset", "placeableOffsets", "", "placeablesCount", "getPlaceablesCount", "size", "getSize", "span", "getSpan", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "mainAxisSize", "getMainAxisSize", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "updateAnimations", "getOffset-Bjo55l4", "(I)J", "getParentData", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "isLookingAhead", "position", "mainAxisOffset", "layoutWidth", "layoutHeight", "crossAxisOffset", "updateMainAxisLayoutSize", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListMeasuredItem implements androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> animator;
    private final int beforeContentPadding;
    private final long constraints;
    private final java.lang.Object contentType;
    private final int crossAxisSize;
    private final androidx.compose.ui.Alignment.Horizontal horizontalAlignment;
    private final int index;
    private final boolean isVertical;
    private final java.lang.Object key;
    private final int lane;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private int offset;
    private final int[] placeableOffsets;
    private final java.util.List<androidx.compose.ui.layout.Placeable> placeables;
    private final boolean reverseLayout;
    private final int size;
    private final int spacing;
    private final int span;
    private final androidx.compose.ui.Alignment.Vertical verticalAlignment;
    private final long visualOffset;

    static {
            return
    }

    private LazyListMeasuredItem(int r10, java.util.List<? extends androidx.compose.ui.layout.Placeable> r11, boolean r12, androidx.compose.ui.Alignment.Horizontal r13, androidx.compose.ui.Alignment.Vertical r14, androidx.compose.ui.unit.LayoutDirection r15, boolean r16, int r17, int r18, int r19, long r20, java.lang.Object r22, java.lang.Object r23, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r24, long r25) {
            r9 = this;
            r0 = r9
            r1 = r11
            r9.<init>()
            r2 = r10
            r0.index = r2
            r0.placeables = r1
            r2 = r12
            r0.isVertical = r2
            r2 = r13
            r0.horizontalAlignment = r2
            r2 = r14
            r0.verticalAlignment = r2
            r2 = r15
            r0.layoutDirection = r2
            r2 = r16
            r0.reverseLayout = r2
            r2 = r17
            r0.beforeContentPadding = r2
            r2 = r18
            r0.afterContentPadding = r2
            r2 = r19
            r0.spacing = r2
            r2 = r20
            r0.visualOffset = r2
            r2 = r22
            r0.key = r2
            r2 = r23
            r0.contentType = r2
            r2 = r24
            r0.animator = r2
            r2 = r25
            r0.constraints = r2
            r2 = 1
            r0.span = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.mainAxisLayoutSize = r2
            int r2 = r11.size()
            r3 = 0
            r4 = r3
            r5 = r4
            r6 = r5
        L49:
            if (r4 >= r2) goto L77
            java.lang.Object r7 = r11.get(r4)
            androidx.compose.ui.layout.Placeable r7 = (androidx.compose.ui.layout.Placeable) r7
            boolean r8 = r9.isVertical()
            if (r8 == 0) goto L5c
            int r8 = r7.getHeight()
            goto L60
        L5c:
            int r8 = r7.getWidth()
        L60:
            int r5 = r5 + r8
            boolean r8 = r9.isVertical()
            if (r8 != 0) goto L6c
            int r7 = r7.getHeight()
            goto L70
        L6c:
            int r7 = r7.getWidth()
        L70:
            int r6 = java.lang.Math.max(r6, r7)
            int r4 = r4 + 1
            goto L49
        L77:
            r0.size = r5
            int r1 = r9.getSize()
            int r2 = r0.spacing
            int r1 = r1 + r2
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            r0.mainAxisSizeWithSpacings = r1
            r0.crossAxisSize = r6
            java.util.List<androidx.compose.ui.layout.Placeable> r1 = r0.placeables
            int r1 = r1.size()
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            r0.placeableOffsets = r1
            return
    }

    public /* synthetic */ LazyListMeasuredItem(int r1, java.util.List r2, boolean r3, androidx.compose.ui.Alignment.Horizontal r4, androidx.compose.ui.Alignment.Vertical r5, androidx.compose.ui.unit.LayoutDirection r6, boolean r7, int r8, int r9, int r10, long r11, java.lang.Object r13, java.lang.Object r14, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r15, long r16, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16)
            return
    }

    /* renamed from: copy-4Tuh3kE  reason: not valid java name */
    private final long m790copy4Tuh3kE(long r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r5) {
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
    private final int m791getMainAxisgyyYBs(long r2) {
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

    public final void applyScrollDelta(int r7, boolean r8) {
            r6 = this;
            boolean r0 = r6.getNonScrollableItem()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r6.getOffset()
            int r0 = r0 + r7
            r6.offset = r0
            int[] r0 = r6.placeableOffsets
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L13:
            if (r2 >= r0) goto L34
            boolean r3 = r6.isVertical()
            if (r3 == 0) goto L20
            int r3 = r2 % 2
            r4 = 1
            if (r3 == r4) goto L2a
        L20:
            boolean r3 = r6.isVertical()
            if (r3 != 0) goto L31
            int r3 = r2 % 2
            if (r3 != 0) goto L31
        L2a:
            int[] r3 = r6.placeableOffsets
            r4 = r3[r2]
            int r4 = r4 + r7
            r3[r2] = r4
        L31:
            int r2 = r2 + 1
            goto L13
        L34:
            if (r8 == 0) goto L7b
            int r8 = r6.getPlaceablesCount()
        L3a:
            if (r1 >= r8) goto L7b
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r0 = r6.animator
            java.lang.Object r2 = r6.getKey()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0 = r0.getAnimation(r2, r1)
            if (r0 == 0) goto L78
            long r2 = r0.m841getRawOffsetnOccac()
            boolean r4 = r6.isVertical()
            if (r4 == 0) goto L57
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            goto L66
        L57:
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r4 = r4 + r7
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L66:
            boolean r5 = r6.isVertical()
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            if (r5 == 0) goto L71
            int r2 = r2 + r7
        L71:
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r2)
            r0.m844setRawOffsetgyyYBs(r2)
        L78:
            int r1 = r1 + 1
            goto L3a
        L7b:
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
    public long mo792getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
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

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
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

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getOffset() {
            r1 = this;
            int r0 = r1.offset
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getOffset-Bjo55l4  reason: not valid java name */
    public long mo793getOffsetBjo55l4(int r3) {
            r2 = this;
            int[] r0 = r2.placeableOffsets
            int r3 = r3 * 2
            r1 = r0[r3]
            int r3 = r3 + 1
            r3 = r0[r3]
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r1, r3)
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

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getSize() {
            r1 = this;
            int r0 = r1.size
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

    public final void place(androidx.compose.ui.layout.Placeable.PlacementScope r13, boolean r14) {
            r12 = this;
            int r0 = r12.mainAxisLayoutSize
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto Lea
            int r0 = r12.getPlaceablesCount()
            r1 = 0
        Lb:
            if (r1 >= r0) goto Le9
            java.util.List<androidx.compose.ui.layout.Placeable> r2 = r12.placeables
            java.lang.Object r2 = r2.get(r1)
            r4 = r2
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            int r2 = r12.minMainAxisOffset
            int r3 = r12.getMainAxisSize(r4)
            int r2 = r2 - r3
            int r3 = r12.maxMainAxisOffset
            long r5 = r12.mo793getOffsetBjo55l4(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r7 = r12.animator
            java.lang.Object r8 = r12.getKey()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r7 = r7.getAnimation(r8, r1)
            if (r7 == 0) goto L72
            if (r14 == 0) goto L35
            r7.m843setLookaheadOffsetgyyYBs(r5)
            goto L6d
        L35:
            long r8 = r7.m839getLookaheadOffsetnOccac()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$Companion r10 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.Companion
            long r10 = r10.m845getNotInitializednOccac()
            boolean r8 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r8, r10)
            if (r8 != 0) goto L49
            long r5 = r7.m839getLookaheadOffsetnOccac()
        L49:
            long r8 = r7.m840getPlacementDeltanOccac()
            long r8 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r8)
            int r10 = r12.m791getMainAxisgyyYBs(r5)
            if (r10 > r2) goto L5d
            int r10 = r12.m791getMainAxisgyyYBs(r8)
            if (r10 <= r2) goto L69
        L5d:
            int r2 = r12.m791getMainAxisgyyYBs(r5)
            if (r2 < r3) goto L6c
            int r2 = r12.m791getMainAxisgyyYBs(r8)
            if (r2 < r3) goto L6c
        L69:
            r7.cancelPlacementAnimation()
        L6c:
            r5 = r8
        L6d:
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r7.getLayer()
            goto L73
        L72:
            r2 = 0
        L73:
            boolean r3 = r12.reverseLayout
            if (r3 == 0) goto Laa
            boolean r3 = r12.isVertical()
            if (r3 == 0) goto L82
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            goto L8f
        L82:
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            int r8 = r12.mainAxisLayoutSize
            int r8 = r8 - r3
            int r3 = r12.getMainAxisSize(r4)
            int r3 = r8 - r3
        L8f:
            boolean r8 = r12.isVertical()
            if (r8 == 0) goto La2
            int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
            int r6 = r12.mainAxisLayoutSize
            int r6 = r6 - r5
            int r5 = r12.getMainAxisSize(r4)
            int r6 = r6 - r5
            goto La6
        La2:
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
        La6:
            long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r6)
        Laa:
            long r8 = r12.visualOffset
            long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r8)
            if (r14 != 0) goto Lb8
            if (r7 != 0) goto Lb5
            goto Lb8
        Lb5:
            r7.m842setFinalOffsetgyyYBs(r5)
        Lb8:
            boolean r3 = r12.isVertical()
            if (r3 == 0) goto Ld2
            if (r2 == 0) goto Lc9
            r9 = 4
            r10 = 0
            r8 = 0
            r3 = r13
            r7 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.m5244placeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Le5
        Lc9:
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r13
            androidx.compose.ui.layout.Placeable.PlacementScope.m5243placeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Le5
        Ld2:
            if (r2 == 0) goto Ldd
            r9 = 4
            r10 = 0
            r8 = 0
            r3 = r13
            r7 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.m5242placeRelativeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto Le5
        Ldd:
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r13
            androidx.compose.ui.layout.Placeable.PlacementScope.m5241placeRelativeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
        Le5:
            int r1 = r1 + 1
            goto Lb
        Le9:
            return
        Lea:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "position() should be called first"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
    }

    public final void position(int r10, int r11, int r12) {
            r9 = this;
            r9.offset = r10
            boolean r0 = r9.isVertical()
            if (r0 == 0) goto La
            r0 = r12
            goto Lb
        La:
            r0 = r11
        Lb:
            r9.mainAxisLayoutSize = r0
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r9.placeables
            int r1 = r0.size()
            r2 = 0
        L14:
            if (r2 >= r1) goto L75
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.layout.Placeable r3 = (androidx.compose.ui.layout.Placeable) r3
            int r4 = r2 * 2
            boolean r5 = r9.isVertical()
            if (r5 == 0) goto L4d
            int[] r5 = r9.placeableOffsets
            androidx.compose.ui.Alignment$Horizontal r6 = r9.horizontalAlignment
            if (r6 == 0) goto L41
            int r7 = r3.getWidth()
            androidx.compose.ui.unit.LayoutDirection r8 = r9.layoutDirection
            int r6 = r6.align(r7, r11, r8)
            r5[r4] = r6
            int[] r5 = r9.placeableOffsets
            int r4 = r4 + 1
            r5[r4] = r10
            int r3 = r3.getHeight()
            goto L65
        L41:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "null horizontalAlignment when isVertical == true"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L4d:
            int[] r5 = r9.placeableOffsets
            r5[r4] = r10
            int r4 = r4 + 1
            androidx.compose.ui.Alignment$Vertical r6 = r9.verticalAlignment
            if (r6 == 0) goto L69
            int r7 = r3.getHeight()
            int r6 = r6.align(r7, r12)
            r5[r4] = r6
            int r3 = r3.getWidth()
        L65:
            int r10 = r10 + r3
            int r2 = r2 + 1
            goto L14
        L69:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "null verticalAlignment when isVertical == false"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L75:
            int r10 = r9.beforeContentPadding
            int r10 = -r10
            r9.minMainAxisOffset = r10
            int r10 = r9.mainAxisLayoutSize
            int r11 = r9.afterContentPadding
            int r10 = r10 + r11
            r9.maxMainAxisOffset = r10
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.position(r1, r3, r4)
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
