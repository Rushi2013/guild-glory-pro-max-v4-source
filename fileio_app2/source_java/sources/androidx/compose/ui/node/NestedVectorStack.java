package androidx.compose.ui.node;
/* compiled from: NestedVectorStack.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u000b\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/node/NestedVectorStack;", "T", "", "()V", "currentIndexes", "", "size", "", "vectors", "", "Landroidx/compose/runtime/collection/MutableVector;", "[Landroidx/compose/runtime/collection/MutableVector;", "isNotEmpty", "", "pop", "()Ljava/lang/Object;", "push", "", "vector", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedVectorStack<T> {
    public static final int $stable = 8;
    private int[] currentIndexes;
    private int size;
    private androidx.compose.runtime.collection.MutableVector<T>[] vectors;

    static {
            return
    }

    public NestedVectorStack() {
            r2 = this;
            r2.<init>()
            r0 = 16
            int[] r1 = new int[r0]
            r2.currentIndexes = r1
            androidx.compose.runtime.collection.MutableVector[] r0 = new androidx.compose.runtime.collection.MutableVector[r0]
            r2.vectors = r0
            return
    }

    public final boolean isNotEmpty() {
            r3 = this;
            int r0 = r3.size
            if (r0 <= 0) goto Ld
            int[] r1 = r3.currentIndexes
            r2 = 1
            int r0 = r0 - r2
            r0 = r1[r0]
            if (r0 < 0) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
    }

    public final T pop() {
            r5 = this;
            int r0 = r5.size
            if (r0 <= 0) goto L30
            int r0 = r0 + (-1)
            int[] r1 = r5.currentIndexes
            r1 = r1[r0]
            androidx.compose.runtime.collection.MutableVector<T>[] r2 = r5.vectors
            r2 = r2[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            if (r1 <= 0) goto L1c
            int[] r3 = r5.currentIndexes
            r4 = r3[r0]
            int r4 = r4 + (-1)
            r3[r0] = r4
            goto L29
        L1c:
            if (r1 != 0) goto L29
            androidx.compose.runtime.collection.MutableVector<T>[] r3 = r5.vectors
            r4 = 0
            r3[r0] = r4
            int r0 = r5.size
            int r0 = r0 + (-1)
            r5.size = r0
        L29:
            java.lang.Object[] r0 = r2.getContent()
            r0 = r0[r1]
            return r0
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void push(androidx.compose.runtime.collection.MutableVector<T> r5) {
            r4 = this;
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r4.size
            int[] r1 = r4.currentIndexes
            int r2 = r1.length
            if (r0 < r2) goto L2c
            int r2 = r1.length
            int r2 = r2 * 2
            int[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r4.currentIndexes = r1
            androidx.compose.runtime.collection.MutableVector<T>[] r1 = r4.vectors
            int r3 = r1.length
            int r3 = r3 * 2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            androidx.compose.runtime.collection.MutableVector[] r1 = (androidx.compose.runtime.collection.MutableVector[]) r1
            r4.vectors = r1
        L2c:
            int[] r1 = r4.currentIndexes
            int r2 = r5.getSize()
            int r2 = r2 + (-1)
            r1[r0] = r2
            androidx.compose.runtime.collection.MutableVector<T>[] r1 = r4.vectors
            r1[r0] = r5
            int r5 = r4.size
            int r5 = r5 + 1
            r4.size = r5
            return
    }
}
