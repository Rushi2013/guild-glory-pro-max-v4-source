package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\t\u0010\u0011\u001a\u00020\u0010H\u0096\u0002J\u000e\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0013R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0004R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"kotlin/sequences/FlatteningSequence$iterator$1", "", "itemIterator", "getItemIterator", "()Ljava/util/Iterator;", "setItemIterator", "(Ljava/util/Iterator;)V", "iterator", "getIterator", "state", "", "getState", "()I", "setState", "(I)V", "ensureItemIterator", "", "hasNext", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FlatteningSequence$iterator$1<E> implements java.util.Iterator<E>, kotlin.jvm.internal.markers.KMappedMarker {
    private java.util.Iterator<? extends E> itemIterator;
    private final java.util.Iterator<T> iterator;
    private int state;
    final /* synthetic */ kotlin.sequences.FlatteningSequence<T, R, E> this$0;

    FlatteningSequence$iterator$1(kotlin.sequences.FlatteningSequence<T, R, E> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            kotlin.sequences.Sequence r1 = kotlin.sequences.FlatteningSequence.access$getSequence$p(r1)
            java.util.Iterator r1 = r1.iterator()
            r0.iterator = r1
            return
    }

    private final boolean ensureItemIterator() {
            r4 = this;
            java.util.Iterator<? extends E> r0 = r4.itemIterator
            r1 = 1
            if (r0 == 0) goto Le
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto Le
            r4.state = r1
            return r1
        Le:
            java.util.Iterator<T> r0 = r4.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L3d
            java.util.Iterator<T> r0 = r4.iterator
            java.lang.Object r0 = r0.next()
            kotlin.sequences.FlatteningSequence<T, R, E> r2 = r4.this$0
            kotlin.jvm.functions.Function1 r2 = kotlin.sequences.FlatteningSequence.access$getIterator$p(r2)
            kotlin.sequences.FlatteningSequence<T, R, E> r3 = r4.this$0
            kotlin.jvm.functions.Function1 r3 = kotlin.sequences.FlatteningSequence.access$getTransformer$p(r3)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.Object r0 = r2.invoke(r0)
            java.util.Iterator r0 = (java.util.Iterator) r0
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Le
            r4.itemIterator = r0
            r4.state = r1
            return r1
        L3d:
            r0 = 2
            r4.state = r0
            r0 = 0
            r4.itemIterator = r0
            r0 = 0
            return r0
    }

    public final java.util.Iterator<E> getItemIterator() {
            r1 = this;
            java.util.Iterator<? extends E> r0 = r1.itemIterator
            return r0
    }

    public final java.util.Iterator<T> getIterator() {
            r1 = this;
            java.util.Iterator<T> r0 = r1.iterator
            return r0
    }

    public final int getState() {
            r1 = this;
            int r0 = r1.state
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.state
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r1 = 2
            if (r0 != r1) goto Lb
            r0 = 0
            return r0
        Lb:
            boolean r0 = r2.ensureItemIterator()
            return r0
    }

    @Override // java.util.Iterator
    public E next() {
            r2 = this;
            int r0 = r2.state
            r1 = 2
            if (r0 == r1) goto L21
            if (r0 != 0) goto L14
            boolean r0 = r2.ensureItemIterator()
            if (r0 == 0) goto Le
            goto L14
        Le:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L14:
            r0 = 0
            r2.state = r0
            java.util.Iterator<? extends E> r0 = r2.itemIterator
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.next()
            return r0
        L21:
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

    public final void setItemIterator(java.util.Iterator<? extends E> r1) {
            r0 = this;
            r0.itemIterator = r1
            return
    }

    public final void setState(int r1) {
            r0 = this;
            r0.state = r1
            return
    }
}
