package kotlin.collections;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: ReversedViews.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010+\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\bJ\t\u0010\t\u001a\u00020\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\r\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0014"}, d2 = {"kotlin/collections/ReversedList$listIterator$1", "", "delegateIterator", "getDelegateIterator", "()Ljava/util/ListIterator;", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "", "previous", "previousIndex", "remove", "set", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ReversedList$listIterator$1<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
    private final java.util.ListIterator<T> delegateIterator;
    final /* synthetic */ kotlin.collections.ReversedList<T> this$0;

    ReversedList$listIterator$1(kotlin.collections.ReversedList<T> r3, int r4) {
            r2 = this;
            r2.this$0 = r3
            r2.<init>()
            java.util.List r0 = kotlin.collections.ReversedList.access$getDelegate$p(r3)
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt__ReversedViewsKt.access$reversePositionIndex(r1, r4)
            java.util.ListIterator r0 = r0.listIterator(r1)
            r2.delegateIterator = r0
            return
    }

    @Override // java.util.ListIterator
    public void add(T r2) {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            r0.add(r2)
            java.util.ListIterator<T> r0 = r1.delegateIterator
            r0.previous()
            return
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
            kotlin.collections.ReversedList<T> r0 = r2.this$0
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
            kotlin.collections.ReversedList<T> r0 = r2.this$0
            java.util.List r0 = (java.util.List) r0
            java.util.ListIterator<T> r1 = r2.delegateIterator
            int r1 = r1.nextIndex()
            int r0 = kotlin.collections.CollectionsKt__ReversedViewsKt.access$reverseIteratorIndex(r0, r1)
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            r0.remove()
            return
    }

    @Override // java.util.ListIterator
    public void set(T r2) {
            r1 = this;
            java.util.ListIterator<T> r0 = r1.delegateIterator
            r0.set(r2)
            return
    }
}
