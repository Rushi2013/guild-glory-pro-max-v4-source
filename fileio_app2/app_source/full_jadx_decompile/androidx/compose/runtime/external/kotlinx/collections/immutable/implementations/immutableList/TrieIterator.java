package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: TrieIterator.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B-\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\r\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u000e\u0010\u0016\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0010J\r\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J7\u0010\u0018\u001a\u00020\u00122\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0019\u0010\nR\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "root", "", "", "index", "", "size", "height", "([Ljava/lang/Object;III)V", "isInRightEdge", "", "path", "[Ljava/lang/Object;", "elementAtCurrentIndex", "()Ljava/lang/Object;", "fillPath", "", "startLevel", "fillPathIfNeeded", "indexPredicate", "next", "previous", "reset", "reset$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieIterator<E> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator<E> {
    public static final int $stable = 8;
    private int height;
    private boolean isInRightEdge;
    private java.lang.Object[] path;

    static {
            return
    }

    public TrieIterator(java.lang.Object[] r3, int r4, int r5, int r6) {
            r2 = this;
            r2.<init>(r4, r5)
            r2.height = r6
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r2.path = r6
            r0 = 1
            r1 = 0
            if (r4 != r5) goto Lf
            r5 = r0
            goto L10
        Lf:
            r5 = r1
        L10:
            r2.isInRightEdge = r5
            r6[r1] = r3
            int r4 = r4 - r5
            r2.fillPath(r4, r0)
            return
    }

    private final E elementAtCurrentIndex() {
            r3 = this;
            int r0 = r3.getIndex()
            r0 = r0 & 31
            java.lang.Object[] r1 = r3.path
            int r2 = r3.height
            int r2 = r2 + (-1)
            r1 = r1[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0 = r1[r0]
            return r0
    }

    private final void fillPath(int r5, int r6) {
            r4 = this;
            int r0 = r4.height
            int r0 = r0 - r6
            int r0 = r0 * 5
        L5:
            int r1 = r4.height
            if (r6 >= r1) goto L23
            java.lang.Object[] r1 = r4.path
            int r2 = r6 + (-1)
            r2 = r1[r2]
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r5, r0)
            r2 = r2[r3]
            r1[r6] = r2
            int r0 = r0 + (-5)
            int r6 = r6 + 1
            goto L5
        L23:
            return
    }

    private final void fillPathIfNeeded(int r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.getIndex()
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r1, r0)
            if (r1 != r3) goto Le
            int r0 = r0 + 5
            goto L1
        Le:
            if (r0 <= 0) goto L20
            int r3 = r2.height
            int r3 = r3 + (-1)
            int r0 = r0 / 5
            int r3 = r3 - r0
            int r0 = r2.getIndex()
            int r3 = r3 + 1
            r2.fillPath(r0, r3)
        L20:
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public E next() {
            r4 = this;
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r4.elementAtCurrentIndex()
            int r1 = r4.getIndex()
            r2 = 1
            int r1 = r1 + r2
            r4.setIndex(r1)
            int r1 = r4.getIndex()
            int r3 = r4.getSize()
            if (r1 != r3) goto L20
            r4.isInRightEdge = r2
            return r0
        L20:
            r1 = 0
            r4.fillPathIfNeeded(r1)
            return r0
        L25:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public E previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L25
            int r0 = r1.getIndex()
            int r0 = r0 + (-1)
            r1.setIndex(r0)
            boolean r0 = r1.isInRightEdge
            if (r0 == 0) goto L1b
            r0 = 0
            r1.isInRightEdge = r0
            java.lang.Object r0 = r1.elementAtCurrentIndex()
            return r0
        L1b:
            r0 = 31
            r1.fillPathIfNeeded(r0)
            java.lang.Object r0 = r1.elementAtCurrentIndex()
            return r0
        L25:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    public final void reset$runtime_release(java.lang.Object[] r2, int r3, int r4, int r5) {
            r1 = this;
            r1.setIndex(r3)
            r1.setSize(r4)
            r1.height = r5
            java.lang.Object[] r0 = r1.path
            int r0 = r0.length
            if (r0 >= r5) goto L11
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r1.path = r5
        L11:
            java.lang.Object[] r5 = r1.path
            r0 = 0
            r5[r0] = r2
            r2 = 1
            if (r3 != r4) goto L1a
            r0 = r2
        L1a:
            r1.isInRightEdge = r0
            int r3 = r3 - r0
            r1.fillPath(r3, r2)
            return
    }
}
