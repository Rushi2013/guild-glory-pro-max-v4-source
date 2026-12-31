package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u000e\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"kotlin/sequences/FilteringSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", "nextItem", "getNextItem", "()Ljava/lang/Object;", "setNextItem", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "nextState", "", "getNextState", "()I", "setNextState", "(I)V", "calcNext", "", "hasNext", "", "next", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FilteringSequence$iterator$1<T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.Iterator<T> iterator;
    private T nextItem;
    private int nextState;
    final /* synthetic */ kotlin.sequences.FilteringSequence<T> this$0;

    FilteringSequence$iterator$1(kotlin.sequences.FilteringSequence<T> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            kotlin.sequences.Sequence r1 = kotlin.sequences.FilteringSequence.access$getSequence$p(r1)
            java.util.Iterator r1 = r1.iterator()
            r0.iterator = r1
            r1 = -1
            r0.nextState = r1
            return
    }

    private final void calcNext() {
            r3 = this;
        L0:
            java.util.Iterator<T> r0 = r3.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L2c
            java.util.Iterator<T> r0 = r3.iterator
            java.lang.Object r0 = r0.next()
            kotlin.sequences.FilteringSequence<T> r1 = r3.this$0
            kotlin.jvm.functions.Function1 r1 = kotlin.sequences.FilteringSequence.access$getPredicate$p(r1)
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            kotlin.sequences.FilteringSequence<T> r2 = r3.this$0
            boolean r2 = kotlin.sequences.FilteringSequence.access$getSendWhen$p(r2)
            if (r1 != r2) goto L0
            r3.nextItem = r0
            r0 = 1
            r3.nextState = r0
            return
        L2c:
            r0 = 0
            r3.nextState = r0
            return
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

    public final int getNextState() {
            r1 = this;
            int r0 = r1.nextState
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.nextState
            r1 = -1
            if (r0 != r1) goto L8
            r2.calcNext()
        L8:
            int r0 = r2.nextState
            r1 = 1
            if (r0 != r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    @Override // java.util.Iterator
    public T next() {
            r3 = this;
            int r0 = r3.nextState
            r1 = -1
            if (r0 != r1) goto L8
            r3.calcNext()
        L8:
            int r0 = r3.nextState
            if (r0 == 0) goto L14
            T r0 = r3.nextItem
            r2 = 0
            r3.nextItem = r2
            r3.nextState = r1
            return r0
        L14:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final void setNextItem(T r1) {
            r0 = this;
            r0.nextItem = r1
            return
    }

    public final void setNextState(int r1) {
            r0 = this;
            r0.nextState = r1
            return
    }
}
