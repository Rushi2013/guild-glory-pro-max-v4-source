package androidx.compose.ui.node;
/* compiled from: MyersDiff.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000b\u0088\u0001\u0002¨\u0006,"}, d2 = {"Landroidx/compose/ui/node/Snake;", "", "data", "", "constructor-impl", "([I)[I", "getData", "()[I", "diagonalSize", "", "getDiagonalSize-impl", "([I)I", "endX", "getEndX-impl", "endY", "getEndY-impl", "hasAdditionOrRemoval", "", "getHasAdditionOrRemoval-impl", "([I)Z", "isAddition", "isAddition-impl", "reverse", "getReverse-impl", "startX", "getStartX-impl", "startY", "getStartY-impl", "addDiagonalToStack", "", "diagonals", "Landroidx/compose/ui/node/IntStack;", "addDiagonalToStack-impl", "([ILandroidx/compose/ui/node/IntStack;)V", "equals", "other", "equals-impl", "([ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "([I)Ljava/lang/String;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Snake {
    private final int[] data;

    private /* synthetic */ Snake(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.data = r1
            return
    }

    /* renamed from: addDiagonalToStack-impl  reason: not valid java name */
    public static final void m5468addDiagonalToStackimpl(int[] r3, androidx.compose.ui.node.IntStack r4) {
            boolean r0 = m5476getHasAdditionOrRemovalimpl(r3)
            if (r0 == 0) goto L46
            boolean r0 = m5477getReverseimpl(r3)
            if (r0 == 0) goto L1c
            int r0 = m5478getStartXimpl(r3)
            int r1 = m5479getStartYimpl(r3)
            int r3 = m5473getDiagonalSizeimpl(r3)
            r4.pushDiagonal(r0, r1, r3)
            goto L5a
        L1c:
            boolean r0 = m5481isAdditionimpl(r3)
            if (r0 == 0) goto L34
            int r0 = m5478getStartXimpl(r3)
            int r1 = m5479getStartYimpl(r3)
            int r1 = r1 + 1
            int r3 = m5473getDiagonalSizeimpl(r3)
            r4.pushDiagonal(r0, r1, r3)
            goto L5a
        L34:
            int r0 = m5478getStartXimpl(r3)
            int r0 = r0 + 1
            int r1 = m5479getStartYimpl(r3)
            int r3 = m5473getDiagonalSizeimpl(r3)
            r4.pushDiagonal(r0, r1, r3)
            goto L5a
        L46:
            int r0 = m5478getStartXimpl(r3)
            int r1 = m5479getStartYimpl(r3)
            int r2 = m5474getEndXimpl(r3)
            int r3 = m5478getStartXimpl(r3)
            int r2 = r2 - r3
            r4.pushDiagonal(r0, r1, r2)
        L5a:
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.node.Snake m5469boximpl(int[] r1) {
            androidx.compose.ui.node.Snake r0 = new androidx.compose.ui.node.Snake
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int[] m5470constructorimpl(int[] r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5471equalsimpl(int[] r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.node.Snake
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.node.Snake r3 = (androidx.compose.ui.node.Snake) r3
            int[] r3 = r3.m5483unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5472equalsimpl0(int[] r0, int[] r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: getDiagonalSize-impl  reason: not valid java name */
    public static final int m5473getDiagonalSizeimpl(int[] r2) {
            int r0 = m5474getEndXimpl(r2)
            int r1 = m5478getStartXimpl(r2)
            int r0 = r0 - r1
            int r1 = m5475getEndYimpl(r2)
            int r2 = m5479getStartYimpl(r2)
            int r1 = r1 - r2
            int r2 = java.lang.Math.min(r0, r1)
            return r2
    }

    /* renamed from: getEndX-impl  reason: not valid java name */
    public static final int m5474getEndXimpl(int[] r1) {
            r0 = 2
            r1 = r1[r0]
            return r1
    }

    /* renamed from: getEndY-impl  reason: not valid java name */
    public static final int m5475getEndYimpl(int[] r1) {
            r0 = 3
            r1 = r1[r0]
            return r1
    }

    /* renamed from: getHasAdditionOrRemoval-impl  reason: not valid java name */
    private static final boolean m5476getHasAdditionOrRemovalimpl(int[] r2) {
            int r0 = m5475getEndYimpl(r2)
            int r1 = m5479getStartYimpl(r2)
            int r0 = r0 - r1
            int r1 = m5474getEndXimpl(r2)
            int r2 = m5478getStartXimpl(r2)
            int r1 = r1 - r2
            if (r0 == r1) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    /* renamed from: getReverse-impl  reason: not valid java name */
    public static final boolean m5477getReverseimpl(int[] r1) {
            r0 = 4
            r1 = r1[r0]
            if (r1 == 0) goto L7
            r1 = 1
            goto L8
        L7:
            r1 = 0
        L8:
            return r1
    }

    /* renamed from: getStartX-impl  reason: not valid java name */
    public static final int m5478getStartXimpl(int[] r1) {
            r0 = 0
            r1 = r1[r0]
            return r1
    }

    /* renamed from: getStartY-impl  reason: not valid java name */
    public static final int m5479getStartYimpl(int[] r1) {
            r0 = 1
            r1 = r1[r0]
            return r1
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5480hashCodeimpl(int[] r0) {
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    /* renamed from: isAddition-impl  reason: not valid java name */
    private static final boolean m5481isAdditionimpl(int[] r2) {
            int r0 = m5475getEndYimpl(r2)
            int r1 = m5479getStartYimpl(r2)
            int r0 = r0 - r1
            int r1 = m5474getEndXimpl(r2)
            int r2 = m5478getStartXimpl(r2)
            int r1 = r1 - r2
            if (r0 <= r1) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5482toStringimpl(int[] r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Snake("
            r0.<init>(r1)
            int r1 = m5478getStartXimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 44
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m5479getStartYimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m5474getEndXimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m5475getEndYimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r3 = m5477getReverseimpl(r3)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int[] r0 = r1.data
            boolean r2 = m5471equalsimpl(r0, r2)
            return r2
    }

    public final int[] getData() {
            r1 = this;
            int[] r0 = r1.data
            return r0
    }

    public int hashCode() {
            r1 = this;
            int[] r0 = r1.data
            int r0 = m5480hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int[] r0 = r1.data
            java.lang.String r0 = m5482toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int[] m5483unboximpl() {
            r1 = this;
            int[] r0 = r1.data
            return r0
    }
}
