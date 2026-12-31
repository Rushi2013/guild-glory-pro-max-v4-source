package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u000b\u001a\u00020\fH\u0002J\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u000e\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"kotlin/sequences/DropSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", "left", "", "getLeft", "()I", "setLeft", "(I)V", "drop", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DropSequence$iterator$1<T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.Iterator<T> iterator;
    private int left;

    DropSequence$iterator$1(kotlin.sequences.DropSequence<T> r2) {
            r1 = this;
            r1.<init>()
            kotlin.sequences.Sequence r0 = kotlin.sequences.DropSequence.access$getSequence$p(r2)
            java.util.Iterator r0 = r0.iterator()
            r1.iterator = r0
            int r2 = kotlin.sequences.DropSequence.access$getCount$p(r2)
            r1.left = r2
            return
    }

    private final void drop() {
            r1 = this;
        L0:
            int r0 = r1.left
            if (r0 <= 0) goto L18
            java.util.Iterator<T> r0 = r1.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L18
            java.util.Iterator<T> r0 = r1.iterator
            r0.next()
            int r0 = r1.left
            int r0 = r0 + (-1)
            r1.left = r0
            goto L0
        L18:
            return
    }

    public final java.util.Iterator<T> getIterator() {
            r1 = this;
            java.util.Iterator<T> r0 = r1.iterator
            return r0
    }

    public final int getLeft() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            r1.drop()
            java.util.Iterator<T> r0 = r1.iterator
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public T next() {
            r1 = this;
            r1.drop()
            java.util.Iterator<T> r0 = r1.iterator
            java.lang.Object r0 = r0.next()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final void setLeft(int r1) {
            r0 = this;
            r0.left = r1
            return
    }
}
