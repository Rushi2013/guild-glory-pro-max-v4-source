package androidx.collection;
/* compiled from: IndexBasedArrayIterator.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004H$¢\u0006\u0002\u0010\u000bJ\t\u0010\f\u001a\u00020\u0007H\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0004H$R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/collection/IndexBasedArrayIterator;", "T", "", "startingSize", "", "(I)V", "canRemove", "", "index", "size", "elementAt", "(I)Ljava/lang/Object;", "hasNext", "next", "()Ljava/lang/Object;", "remove", "", "removeAt", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class IndexBasedArrayIterator<T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMutableIterator {
    private boolean canRemove;
    private int index;
    private int size;

    public IndexBasedArrayIterator(int r1) {
            r0 = this;
            r0.<init>()
            r0.size = r1
            return
    }

    protected abstract T elementAt(int r1);

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.index
            int r1 = r2.size
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Iterator
    public T next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L15
            int r0 = r3.index
            java.lang.Object r0 = r3.elementAt(r0)
            int r1 = r3.index
            r2 = 1
            int r1 = r1 + r2
            r3.index = r1
            r3.canRemove = r2
            return r0
        L15:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r1 = this;
            boolean r0 = r1.canRemove
            if (r0 != 0) goto L9
            java.lang.String r0 = "Call next() before removing an element."
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalStateException(r0)
        L9:
            int r0 = r1.index
            int r0 = r0 + (-1)
            r1.index = r0
            r1.removeAt(r0)
            int r0 = r1.size
            int r0 = r0 + (-1)
            r1.size = r0
            r0 = 0
            r1.canRemove = r0
            return
    }

    protected abstract void removeAt(int r1);
}
