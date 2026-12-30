package kotlin.collections;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: ReversedViews.kt */
@kotlin.Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010*\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\r\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ\b\u0010\r\u001a\u00020\u000bH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000e"}, d2 = {"kotlin/collections/ReversedListReadOnly$listIterator$1", "", "delegateIterator", "getDelegateIterator", "()Ljava/util/ListIterator;", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "", "previous", "previousIndex", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ReversedListReadOnly$listIterator$1<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.ListIterator<T> delegateIterator;
    final /* synthetic */ kotlin.collections.ReversedListReadOnly<T> this$0;

    ReversedListReadOnly$listIterator$1(kotlin.collections.ReversedListReadOnly<? extends T> r3, int r4) {
            r2 = this;
            r2.this$0 = r3
            r2.<init>()
            java.util.List r0 = kotlin.collections.ReversedListReadOnly.access$getDelegate$p(r3)
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt__ReversedViewsKt.access$reversePositionIndex(r1, r4)
            java.util.ListIterator r0 = r0.listIterator(r1)
            r2.delegateIterator = r0
            return
    }

    @Override // java.util.ListIterator
    public void add(T r3) {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final java.util.ListIterator<T> getDelegateIterator() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            boolean r0 = r0.hasPrevious()
            return r0
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            java.lang.Object r0 = r0.previous()
            return r0
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
            r2 = this;
            kotlin.collections.ReversedListReadOnly<T> r0 = r2.this$0
            java.util.List r0 = (java.util.List) r0
            java.util.ListIterator<T> r1 = r2.delegateIterator
            int r1 = r1.previousIndex()
            int r0 = kotlin.collections.CollectionsKt__ReversedViewsKt.access$reverseIteratorIndex(r0, r1)
            return r0
    }

    @Override // java.util.ListIterator
    public T previous() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            java.lang.Object r0 = r0.next()
            return r0
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
            r2 = this;
            kotlin.collections.ReversedListReadOnly<T> r0 = r2.this$0
            java.util.List r0 = (java.util.List) r0
            java.util.ListIterator<T> r1 = r2.delegateIterator
            int r1 = r1.nextIndex()
            int r0 = kotlin.collections.CollectionsKt__ReversedViewsKt.access$reverseIteratorIndex(r0, r1)
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.ListIterator
    public void set(T r3) {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
