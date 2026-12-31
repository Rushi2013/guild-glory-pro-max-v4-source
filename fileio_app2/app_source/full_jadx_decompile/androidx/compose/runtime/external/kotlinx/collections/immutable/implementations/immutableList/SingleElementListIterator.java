package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: AbstractListIterator.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\tJ\r\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tR\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SingleElementListIterator;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "element", "index", "", "(Ljava/lang/Object;I)V", "Ljava/lang/Object;", "next", "()Ljava/lang/Object;", "previous", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SingleElementListIterator<E> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator<E> {
    public static final int $stable = 0;
    private final E element;

    static {
            return
    }

    public SingleElementListIterator(E r2, int r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r3, r0)
            r1.element = r2
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public E next() {
            r1 = this;
            r1.checkHasNext$runtime_release()
            int r0 = r1.getIndex()
            int r0 = r0 + 1
            r1.setIndex(r0)
            E r0 = r1.element
            return r0
    }

    @Override // java.util.ListIterator
    public E previous() {
            r1 = this;
            r1.checkHasPrevious$runtime_release()
            int r0 = r1.getIndex()
            int r0 = r0 + (-1)
            r1.setIndex(r0)
            E r0 = r1.element
            return r0
    }
}
