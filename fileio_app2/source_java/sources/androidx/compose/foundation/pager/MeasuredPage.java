package androidx.compose.foundation.pager;
/* compiled from: MeasuredPage.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0003J\u001d\u0010!\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u000e\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u000200J\u001e\u00101\u001a\u00020*2\u0006\u0010 \u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003J+\u00104\u001a\u00020\t*\u00020\t2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000306H\u0082\bø\u0001\u0000¢\u0006\u0004\b7\u00108R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010%R\u0018\u0010&\u001a\u00020\u0003*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, d2 = {"Landroidx/compose/foundation/pager/MeasuredPage;", "Landroidx/compose/foundation/pager/PageInfo;", "index", "", "size", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "key", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "reverseLayout", "", "(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "crossAxisSize", "getCrossAxisSize", "()I", "getIndex", "isVertical", "getKey", "()Ljava/lang/Object;", "mainAxisLayoutSize", "<set-?>", "offset", "getOffset", "placeableOffsets", "", "getSize", "J", "mainAxisSize", "getMainAxisSize", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "getOffset-Bjo55l4", "(I)J", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "position", "layoutWidth", "layoutHeight", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MeasuredPage implements androidx.compose.foundation.pager.PageInfo {
    public static final int $stable = 8;
    private final int crossAxisSize;
    private final androidx.compose.ui.Alignment.Horizontal horizontalAlignment;
    private final int index;
    private final boolean isVertical;
    private final java.lang.Object key;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private int offset;
    private final int[] placeableOffsets;
    private final java.util.List<androidx.compose.ui.layout.Placeable> placeables;
    private final boolean reverseLayout;
    private final int size;
    private final androidx.compose.ui.Alignment.Vertical verticalAlignment;
    private final long visualOffset;

    static {
            return
    }

    private MeasuredPage(int r1, int r2, java.util.List<? extends androidx.compose.ui.layout.Placeable> r3, long r4, java.lang.Object r6, androidx.compose.foundation.gestures.Orientation r7, androidx.compose.ui.Alignment.Horizontal r8, androidx.compose.ui.Alignment.Vertical r9, androidx.compose.ui.unit.LayoutDirection r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            r0.size = r2
            r0.placeables = r3
            r0.visualOffset = r4
            r0.key = r6
            r0.horizontalAlignment = r8
            r0.verticalAlignment = r9
            r0.layoutDirection = r10
            r0.reverseLayout = r11
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            r2 = 0
            if (r7 != r1) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = r2
        L1d:
            r0.isVertical = r1
            int r1 = r3.size()
            r4 = r2
        L24:
            if (r2 >= r1) goto L40
            java.lang.Object r5 = r3.get(r2)
            androidx.compose.ui.layout.Placeable r5 = (androidx.compose.ui.layout.Placeable) r5
            boolean r6 = r0.isVertical
            if (r6 != 0) goto L35
            int r5 = r5.getHeight()
            goto L39
        L35:
            int r5 = r5.getWidth()
        L39:
            int r4 = java.lang.Math.max(r4, r5)
            int r2 = r2 + 1
            goto L24
        L40:
            r0.crossAxisSize = r4
            java.util.List<androidx.compose.ui.layout.Placeable> r1 = r0.placeables
            int r1 = r1.size()
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            r0.placeableOffsets = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.mainAxisLayoutSize = r1
            return
    }

    public /* synthetic */ MeasuredPage(int r1, int r2, java.util.List r3, long r4, java.lang.Object r6, androidx.compose.foundation.gestures.Orientation r7, androidx.compose.ui.Alignment.Horizontal r8, androidx.compose.ui.Alignment.Vertical r9, androidx.compose.ui.unit.LayoutDirection r10, boolean r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11)
            return
    }

    /* renamed from: copy-4Tuh3kE  reason: not valid java name */
    private final long m915copy4Tuh3kE(long r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r5) {
            r2 = this;
            boolean r0 = r2.isVertical
            if (r0 == 0) goto L9
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            goto L1b
        L9:
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r5.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L1b:
            boolean r1 = r2.isVertical
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            if (r1 == 0) goto L31
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
        L31:
            long r3 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r3)
            return r3
    }

    private final int getMainAxisSize(androidx.compose.ui.layout.Placeable r2) {
            r1 = this;
            boolean r0 = r1.isVertical
            if (r0 == 0) goto L9
            int r2 = r2.getHeight()
            goto Ld
        L9:
            int r2 = r2.getWidth()
        Ld:
            return r2
    }

    /* renamed from: getOffset-Bjo55l4  reason: not valid java name */
    private final long m916getOffsetBjo55l4(int r3) {
            r2 = this;
            int[] r0 = r2.placeableOffsets
            int r3 = r3 * 2
            r1 = r0[r3]
            int r3 = r3 + 1
            r3 = r0[r3]
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r1, r3)
            return r0
    }

    public final void applyScrollDelta(int r6) {
            r5 = this;
            int r0 = r5.getOffset()
            int r0 = r0 + r6
            r5.offset = r0
            int[] r0 = r5.placeableOffsets
            int r0 = r0.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L26
            boolean r2 = r5.isVertical
            if (r2 == 0) goto L16
            int r3 = r1 % 2
            r4 = 1
            if (r3 == r4) goto L1c
        L16:
            if (r2 != 0) goto L23
            int r2 = r1 % 2
            if (r2 != 0) goto L23
        L1c:
            int[] r2 = r5.placeableOffsets
            r3 = r2[r1]
            int r3 = r3 + r6
            r2[r1] = r3
        L23:
            int r1 = r1 + 1
            goto Lb
        L26:
            return
    }

    public final int getCrossAxisSize() {
            r1 = this;
            int r0 = r1.crossAxisSize
            return r0
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getOffset() {
            r1 = this;
            int r0 = r1.offset
            return r0
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final void place(androidx.compose.ui.layout.Placeable.PlacementScope r12) {
            r11 = this;
            int r0 = r11.mainAxisLayoutSize
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L6e
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r11.placeables
            int r0 = r0.size()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L6d
            java.util.List<androidx.compose.ui.layout.Placeable> r2 = r11.placeables
            java.lang.Object r2 = r2.get(r1)
            r4 = r2
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            long r2 = r11.m916getOffsetBjo55l4(r1)
            boolean r5 = r11.reverseLayout
            if (r5 == 0) goto L4f
            boolean r5 = r11.isVertical
            if (r5 == 0) goto L29
            int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            goto L36
        L29:
            int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r6 = r11.mainAxisLayoutSize
            int r6 = r6 - r5
            int r5 = r11.getMainAxisSize(r4)
            int r5 = r6 - r5
        L36:
            boolean r6 = r11.isVertical
            if (r6 == 0) goto L47
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            int r3 = r11.mainAxisLayoutSize
            int r3 = r3 - r2
            int r2 = r11.getMainAxisSize(r4)
            int r3 = r3 - r2
            goto L4b
        L47:
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
        L4b:
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r5, r3)
        L4f:
            long r5 = r11.visualOffset
            long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r2, r5)
            boolean r2 = r11.isVertical
            if (r2 == 0) goto L62
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r12
            androidx.compose.ui.layout.Placeable.PlacementScope.m5243placeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
            goto L6a
        L62:
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r12
            androidx.compose.ui.layout.Placeable.PlacementScope.m5241placeRelativeWithLayeraW9wM$default(r3, r4, r5, r7, r8, r9, r10)
        L6a:
            int r1 = r1 + 1
            goto Ld
        L6d:
            return
        L6e:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "position() should be called first"
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
    }

    public final void position(int r10, int r11, int r12) {
            r9 = this;
            r9.offset = r10
            boolean r0 = r9.isVertical
            if (r0 == 0) goto L8
            r0 = r12
            goto L9
        L8:
            r0 = r11
        L9:
            r9.mainAxisLayoutSize = r0
            java.util.List<androidx.compose.ui.layout.Placeable> r0 = r9.placeables
            int r1 = r0.size()
            r2 = 0
        L12:
            if (r2 >= r1) goto L71
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.layout.Placeable r3 = (androidx.compose.ui.layout.Placeable) r3
            int r4 = r2 * 2
            boolean r5 = r9.isVertical
            if (r5 == 0) goto L49
            int[] r5 = r9.placeableOffsets
            androidx.compose.ui.Alignment$Horizontal r6 = r9.horizontalAlignment
            if (r6 == 0) goto L3d
            int r7 = r3.getWidth()
            androidx.compose.ui.unit.LayoutDirection r8 = r9.layoutDirection
            int r6 = r6.align(r7, r11, r8)
            r5[r4] = r6
            int[] r5 = r9.placeableOffsets
            int r4 = r4 + 1
            r5[r4] = r10
            int r3 = r3.getHeight()
            goto L61
        L3d:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "null horizontalAlignment"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L49:
            int[] r5 = r9.placeableOffsets
            r5[r4] = r10
            int r4 = r4 + 1
            androidx.compose.ui.Alignment$Vertical r6 = r9.verticalAlignment
            if (r6 == 0) goto L65
            int r7 = r3.getHeight()
            int r6 = r6.align(r7, r12)
            r5[r4] = r6
            int r3 = r3.getWidth()
        L61:
            int r10 = r10 + r3
            int r2 = r2 + 1
            goto L12
        L65:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "null verticalAlignment"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L71:
            return
    }
}
