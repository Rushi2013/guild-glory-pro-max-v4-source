package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\u000e\u0010\u0007\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"kotlin/sequences/TransformingSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class TransformingSequence$iterator$1<R> implements java.util.Iterator<R>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.Iterator<T> iterator;
    final /* synthetic */ kotlin.sequences.TransformingSequence<T, R> this$0;

    TransformingSequence$iterator$1(kotlin.sequences.TransformingSequence<T, R> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            kotlin.sequences.Sequence r1 = kotlin.sequences.TransformingSequence.access$getSequence$p(r1)
            java.util.Iterator r1 = r1.iterator()
            r0.iterator = r1
            return
    }

    public final java.util.Iterator<T> getIterator() {
            r1 = this;
            java.util.Iterator<T> r0 = r1.iterator
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            java.util.Iterator<T> r0 = r1.iterator
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public R next() {
            r2 = this;
            kotlin.sequences.TransformingSequence<T, R> r0 = r2.this$0
            kotlin.jvm.functions.Function1 r0 = kotlin.sequences.TransformingSequence.access$getTransformer$p(r0)
            java.util.Iterator<T> r1 = r2.iterator
            java.lang.Object r1 = r1.next()
            java.lang.Object r0 = r0.invoke(r1)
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
