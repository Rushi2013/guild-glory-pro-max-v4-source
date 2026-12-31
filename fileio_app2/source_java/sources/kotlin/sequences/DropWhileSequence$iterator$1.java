package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u000e\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"kotlin/sequences/DropWhileSequence$iterator$1", "", "dropState", "", "getDropState", "()I", "setDropState", "(I)V", "iterator", "getIterator", "()Ljava/util/Iterator;", "nextItem", "getNextItem", "()Ljava/lang/Object;", "setNextItem", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "drop", "", "hasNext", "", "next", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DropWhileSequence$iterator$1<T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMappedMarker {
    private int dropState;
    private final java.util.Iterator<T> iterator;
    private T nextItem;
    final /* synthetic */ kotlin.sequences.DropWhileSequence<T> this$0;

    DropWhileSequence$iterator$1(kotlin.sequences.DropWhileSequence<T> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            kotlin.sequences.Sequence r1 = kotlin.sequences.DropWhileSequence.access$getSequence$p(r1)
            java.util.Iterator r1 = r1.iterator()
            r0.iterator = r1
            r1 = -1
            r0.dropState = r1
            return
    }

    private final void drop() {
            r2 = this;
        L0:
            java.util.Iterator<T> r0 = r2.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L26
            java.util.Iterator<T> r0 = r2.iterator
            java.lang.Object r0 = r0.next()
            kotlin.sequences.DropWhileSequence<T> r1 = r2.this$0
            kotlin.jvm.functions.Function1 r1 = kotlin.sequences.DropWhileSequence.access$getPredicate$p(r1)
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L0
            r2.nextItem = r0
            r0 = 1
            r2.dropState = r0
            return
        L26:
            r0 = 0
            r2.dropState = r0
            return
    }

    public final int getDropState() {
            r1 = this;
            int r0 = r1.dropState
            return r0
    }

    public final java.util.Iterator<T> getIterator() {
            r1 = this;
            java.util.Iterator<T> r0 = r1.iterator
            return r0
    }

    public final T getNextItem() {
            r1 = this;
            T r0 = r1.nextItem
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.dropState
            r1 = -1
            if (r0 != r1) goto L8
            r2.drop()
        L8:
            int r0 = r2.dropState
            r1 = 1
            if (r0 == r1) goto L17
            java.util.Iterator<T> r0 = r2.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L16
            goto L17
        L16:
            r1 = 0
        L17:
            return r1
    }

    @Override // java.util.Iterator
    public T next() {
            r2 = this;
            int r0 = r2.dropState
            r1 = -1
            if (r0 != r1) goto L8
            r2.drop()
        L8:
            int r0 = r2.dropState
            r1 = 1
            if (r0 != r1) goto L16
            T r0 = r2.nextItem
            r1 = 0
            r2.nextItem = r1
            r1 = 0
            r2.dropState = r1
            return r0
        L16:
            java.util.Iterator<T> r0 = r2.iterator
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

    public final void setDropState(int r1) {
            r0 = this;
            r0.dropState = r1
            return
    }

    public final void setNextItem(T r1) {
            r0 = this;
            r0.nextItem = r1
            return
    }
}
