package androidx.compose.runtime;
/* compiled from: Applier.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u000fH$J\b\u0010\u0013\u001a\u00020\u000fH\u0016J*\u0010\u0014\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0004J\"\u0010\u0019\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0004R&\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000@TX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/AbstractApplier;", "T", "Landroidx/compose/runtime/Applier;", "root", "(Ljava/lang/Object;)V", "<set-?>", "current", "getCurrent", "()Ljava/lang/Object;", "setCurrent", "Ljava/lang/Object;", "getRoot", "stack", "", "clear", "", "down", "node", "onClear", "up", "move", "from", "", "to", "count", "remove", "index", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AbstractApplier<T> implements androidx.compose.runtime.Applier<T> {
    public static final int $stable = 8;
    private T current;
    private final T root;
    private final java.util.List<T> stack;

    static {
            return
    }

    public AbstractApplier(T r2) {
            r1 = this;
            r1.<init>()
            r1.root = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.stack = r0
            r1.current = r2
            return
    }

    @Override // androidx.compose.runtime.Applier
    public final void clear() {
            r1 = this;
            java.util.List<T> r0 = r1.stack
            r0.clear()
            T r0 = r1.root
            r1.setCurrent(r0)
            r1.onClear()
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void down(T r3) {
            r2 = this;
            java.util.List<T> r0 = r2.stack
            java.lang.Object r1 = r2.getCurrent()
            r0.add(r1)
            r2.setCurrent(r3)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public T getCurrent() {
            r1 = this;
            T r0 = r1.current
            return r0
    }

    public final T getRoot() {
            r1 = this;
            T r0 = r1.root
            return r0
    }

    protected final void move(java.util.List<T> r3, int r4, int r5, int r6) {
            r2 = this;
            if (r4 <= r5) goto L4
            r0 = r5
            goto L6
        L4:
            int r0 = r5 - r6
        L6:
            r1 = 1
            if (r6 != r1) goto L26
            int r6 = r5 + 1
            if (r4 == r6) goto L1a
            int r6 = r5 + (-1)
            if (r4 != r6) goto L12
            goto L1a
        L12:
            java.lang.Object r4 = r3.remove(r4)
            r3.add(r0, r4)
            goto L3a
        L1a:
            java.lang.Object r6 = r3.get(r4)
            java.lang.Object r5 = r3.set(r5, r6)
            r3.set(r4, r5)
            goto L3a
        L26:
            int r6 = r6 + r4
            java.util.List r4 = r3.subList(r4, r6)
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r5)
            r4.clear()
            java.util.Collection r5 = (java.util.Collection) r5
            r3.addAll(r0, r5)
        L3a:
            return
    }

    protected abstract void onClear();

    protected final void remove(java.util.List<T> r2, int r3, int r4) {
            r1 = this;
            r0 = 1
            if (r4 != r0) goto L7
            r2.remove(r3)
            goto Lf
        L7:
            int r4 = r4 + r3
            java.util.List r2 = r2.subList(r3, r4)
            r2.clear()
        Lf:
            return
    }

    protected void setCurrent(T r1) {
            r0 = this;
            r0.current = r1
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void up() {
            r2 = this;
            java.util.List<T> r0 = r2.stack
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            java.lang.String r0 = "empty stack"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        Lf:
            java.util.List<T> r0 = r2.stack
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.remove(r1)
            r2.setCurrent(r0)
            return
    }
}
