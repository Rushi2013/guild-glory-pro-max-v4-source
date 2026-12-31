package androidx.compose.runtime.collection;
/* compiled from: ActualIntMap.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0015\b\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\f\u001a\u00020\rJ\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0086\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u0012J\u001b\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004J\u001e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0018R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/collection/IntMap;", "E", "", "initialCapacity", "", "(I)V", "sparseArray", "Landroid/util/SparseArray;", "(Landroid/util/SparseArray;)V", "size", "getSize", "()I", "clear", "", "contains", "", "key", "get", "(I)Ljava/lang/Object;", "valueIfAbsent", "(ILjava/lang/Object;)Ljava/lang/Object;", "remove", "set", "value", "(ILjava/lang/Object;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntMap<E> {
    public static final int $stable = 8;
    private final android.util.SparseArray<E> sparseArray;

    static {
            return
    }

    public IntMap(int r2) {
            r1 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public /* synthetic */ IntMap(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 10
        L6:
            r0.<init>(r1)
            return
    }

    private IntMap(android.util.SparseArray<E> r1) {
            r0 = this;
            r0.<init>()
            r0.sparseArray = r1
            return
    }

    public final void clear() {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            r0.clear()
            return
    }

    public final boolean contains(int r2) {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            int r2 = r0.indexOfKey(r2)
            if (r2 < 0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            return r2
    }

    public final E get(int r2) {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final E get(int r2, E r3) {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            java.lang.Object r2 = r0.get(r2, r3)
            return r2
    }

    public final int getSize() {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            int r0 = r0.size()
            return r0
    }

    public final void remove(int r2) {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            r0.remove(r2)
            return
    }

    public final void set(int r2, E r3) {
            r1 = this;
            android.util.SparseArray<E> r0 = r1.sparseArray
            r0.put(r2, r3)
            return
    }
}
