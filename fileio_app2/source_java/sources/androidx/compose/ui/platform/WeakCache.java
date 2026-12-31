package androidx.compose.ui.platform;
/* compiled from: WeakCache.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\r\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/WeakCache;", "T", "", "()V", "referenceQueue", "Ljava/lang/ref/ReferenceQueue;", "size", "", "getSize", "()I", "values", "Landroidx/compose/runtime/collection/MutableVector;", "Ljava/lang/ref/Reference;", "clearWeakReferences", "", "pop", "()Ljava/lang/Object;", "push", "element", "(Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WeakCache<T> {
    public static final int $stable = 8;
    private final java.lang.ref.ReferenceQueue<T> referenceQueue;
    private final androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> values;

    static {
            return
    }

    public WeakCache() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            java.lang.ref.Reference[] r1 = new java.lang.ref.Reference[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.values = r0
            java.lang.ref.ReferenceQueue r0 = new java.lang.ref.ReferenceQueue
            r0.<init>()
            r3.referenceQueue = r0
            return
    }

    private final void clearWeakReferences() {
            r2 = this;
        L0:
            java.lang.ref.ReferenceQueue<T> r0 = r2.referenceQueue
            java.lang.ref.Reference r0 = r0.poll()
            if (r0 == 0) goto Ld
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r1 = r2.values
            r1.remove(r0)
        Ld:
            if (r0 != 0) goto L0
            return
    }

    public final int getSize() {
            r1 = this;
            r1.clearWeakReferences()
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r0 = r1.values
            int r0 = r0.getSize()
            return r0
    }

    public final T pop() {
            r2 = this;
            r2.clearWeakReferences()
        L3:
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r0 = r2.values
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L20
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r0 = r2.values
            int r1 = r0.getSize()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.removeAt(r1)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L3
            return r0
        L20:
            r0 = 0
            return r0
    }

    public final void push(T r4) {
            r3 = this;
            r3.clearWeakReferences()
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r0 = r3.values
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            java.lang.ref.ReferenceQueue<T> r2 = r3.referenceQueue
            r1.<init>(r4, r2)
            r0.add(r1)
            return
    }
}
