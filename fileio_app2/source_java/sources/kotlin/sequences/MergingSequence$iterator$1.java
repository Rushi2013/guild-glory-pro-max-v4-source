package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [V] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u000e\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u000b"}, d2 = {"kotlin/sequences/MergingSequence$iterator$1", "", "iterator1", "getIterator1", "()Ljava/util/Iterator;", "iterator2", "getIterator2", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class MergingSequence$iterator$1<V> implements java.util.Iterator<V>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.Iterator<T1> iterator1;
    private final java.util.Iterator<T2> iterator2;
    final /* synthetic */ kotlin.sequences.MergingSequence<T1, T2, V> this$0;

    MergingSequence$iterator$1(kotlin.sequences.MergingSequence<T1, T2, V> r2) {
            r1 = this;
            r1.this$0 = r2
            r1.<init>()
            kotlin.sequences.Sequence r0 = kotlin.sequences.MergingSequence.access$getSequence1$p(r2)
            java.util.Iterator r0 = r0.iterator()
            r1.iterator1 = r0
            kotlin.sequences.Sequence r2 = kotlin.sequences.MergingSequence.access$getSequence2$p(r2)
            java.util.Iterator r2 = r2.iterator()
            r1.iterator2 = r2
            return
    }

    public final java.util.Iterator<T1> getIterator1() {
            r1 = this;
            java.util.Iterator<T1> r0 = r1.iterator1
            return r0
    }

    public final java.util.Iterator<T2> getIterator2() {
            r1 = this;
            java.util.Iterator<T2> r0 = r1.iterator2
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            java.util.Iterator<T1> r0 = r1.iterator1
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L12
            java.util.Iterator<T2> r0 = r1.iterator2
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    @Override // java.util.Iterator
    public V next() {
            r3 = this;
            kotlin.sequences.MergingSequence<T1, T2, V> r0 = r3.this$0
            kotlin.jvm.functions.Function2 r0 = kotlin.sequences.MergingSequence.access$getTransform$p(r0)
            java.util.Iterator<T1> r1 = r3.iterator1
            java.lang.Object r1 = r1.next()
            java.util.Iterator<T2> r2 = r3.iterator2
            java.lang.Object r2 = r2.next()
            java.lang.Object r0 = r0.invoke(r1, r2)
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
}
