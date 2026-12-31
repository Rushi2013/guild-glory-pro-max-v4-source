package androidx.compose.ui.node;
/* compiled from: MyersDiff.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\u0002J\u0006\u0010\u0011\u001a\u00020\fJ \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0006\u0010\u0016\u001a\u00020\u0003J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J&\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003J \u0010 \u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0006\u0010!\u001a\u00020\u0018J\u0018\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/ui/node/IntStack;", "", "initialCapacity", "", "(I)V", "lastIndex", "size", "getSize", "()I", "stack", "", "compareDiagonal", "", "a", "b", "get", "index", "isNotEmpty", "partition", "start", "end", "elSize", "pop", "pushDiagonal", "", "x", "y", "pushRange", "oldStart", "oldEnd", "newStart", "newEnd", "quickSort", "sortDiagonals", "swapDiagonal", "i", "j", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class IntStack {
    private int lastIndex;
    private int[] stack;

    public IntStack(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[r1]
            r0.stack = r1
            return
    }

    private final boolean compareDiagonal(int r5, int r6) {
            r4 = this;
            int[] r0 = r4.stack
            r1 = r0[r5]
            r2 = r0[r6]
            r3 = 1
            if (r1 < r2) goto L15
            if (r1 != r2) goto L14
            int r5 = r5 + r3
            r5 = r0[r5]
            int r6 = r6 + r3
            r6 = r0[r6]
            if (r5 > r6) goto L14
            goto L15
        L14:
            r3 = 0
        L15:
            return r3
    }

    private final int partition(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r3 - r5
        L2:
            if (r3 >= r4) goto L10
            boolean r1 = r2.compareDiagonal(r3, r4)
            if (r1 == 0) goto Le
            int r0 = r0 + r5
            r2.swapDiagonal(r0, r3)
        Le:
            int r3 = r3 + r5
            goto L2
        L10:
            int r0 = r0 + r5
            r2.swapDiagonal(r0, r4)
            return r0
    }

    private final void quickSort(int r3, int r4, int r5) {
            r2 = this;
            if (r3 >= r4) goto Lf
            int r0 = r2.partition(r3, r4, r5)
            int r1 = r0 - r5
            r2.quickSort(r3, r1, r5)
            int r0 = r0 + r5
            r2.quickSort(r0, r4, r5)
        Lf:
            return
    }

    private final void swapDiagonal(int r4, int r5) {
            r3 = this;
            int[] r0 = r3.stack
            androidx.compose.ui.node.MyersDiffKt.access$swap(r0, r4, r5)
            int r1 = r4 + 1
            int r2 = r5 + 1
            androidx.compose.ui.node.MyersDiffKt.access$swap(r0, r1, r2)
            int r4 = r4 + 2
            int r5 = r5 + 2
            androidx.compose.ui.node.MyersDiffKt.access$swap(r0, r4, r5)
            return
    }

    public final int get(int r2) {
            r1 = this;
            int[] r0 = r1.stack
            r2 = r0[r2]
            return r2
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.lastIndex
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            int r0 = r1.lastIndex
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int pop() {
            r2 = this;
            int[] r0 = r2.stack
            int r1 = r2.lastIndex
            int r1 = r1 + (-1)
            r2.lastIndex = r1
            r0 = r0[r1]
            return r0
    }

    public final void pushDiagonal(int r5, int r6, int r7) {
            r4 = this;
            int r0 = r4.lastIndex
            int r1 = r0 + 3
            int[] r2 = r4.stack
            int r3 = r2.length
            if (r1 < r3) goto L17
            int r3 = r2.length
            int r3 = r3 * 2
            int[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r4.stack = r2
        L17:
            int[] r2 = r4.stack
            int r5 = r5 + r7
            r2[r0] = r5
            int r5 = r0 + 1
            int r6 = r6 + r7
            r2[r5] = r6
            int r0 = r0 + 2
            r2[r0] = r7
            r4.lastIndex = r1
            return
    }

    public final void pushRange(int r5, int r6, int r7, int r8) {
            r4 = this;
            int r0 = r4.lastIndex
            int r1 = r0 + 4
            int[] r2 = r4.stack
            int r3 = r2.length
            if (r1 < r3) goto L17
            int r3 = r2.length
            int r3 = r3 * 2
            int[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r4.stack = r2
        L17:
            int[] r2 = r4.stack
            r2[r0] = r5
            int r5 = r0 + 1
            r2[r5] = r6
            int r5 = r0 + 2
            r2[r5] = r7
            int r0 = r0 + 3
            r2[r0] = r8
            r4.lastIndex = r1
            return
    }

    public final void sortDiagonals() {
            r3 = this;
            int r0 = r3.lastIndex
            int r1 = r0 % 3
            r2 = 0
            if (r1 != 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r2
        La:
            if (r1 != 0) goto L11
            java.lang.String r1 = "Array size not a multiple of 3"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L11:
            r1 = 3
            if (r0 <= r1) goto L18
            int r0 = r0 - r1
            r3.quickSort(r2, r0, r1)
        L18:
            return
    }
}
