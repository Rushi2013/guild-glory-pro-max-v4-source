package androidx.compose.runtime;
/* compiled from: Stack.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000b\u0010\u0010\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0011\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0002\u0010\u001aR\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/Stack;", "T", "", "()V", "backing", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "size", "", "getSize", "()I", "clear", "", "isEmpty", "", "isNotEmpty", "peek", "()Ljava/lang/Object;", "index", "(I)Ljava/lang/Object;", "pop", "push", "value", "(Ljava/lang/Object;)Z", "toArray", "", "()[Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Stack<T> {
    public static final int $stable = 8;
    private final java.util.ArrayList<T> backing;

    static {
            return
    }

    public Stack() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.backing = r0
            return
    }

    public final void clear() {
            r1 = this;
            java.util.ArrayList<T> r0 = r1.backing
            r0.clear()
            return
    }

    public final int getSize() {
            r1 = this;
            java.util.ArrayList<T> r0 = r1.backing
            int r0 = r0.size()
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            java.util.ArrayList<T> r0 = r1.backing
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final T peek() {
            r2 = this;
            java.util.ArrayList<T> r0 = r2.backing
            int r1 = r2.getSize()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    public final T peek(int r2) {
            r1 = this;
            java.util.ArrayList<T> r0 = r1.backing
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final T pop() {
            r2 = this;
            java.util.ArrayList<T> r0 = r2.backing
            int r1 = r2.getSize()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.remove(r1)
            return r0
    }

    public final boolean push(T r2) {
            r1 = this;
            java.util.ArrayList<T> r0 = r1.backing
            boolean r2 = r0.add(r2)
            return r2
    }

    public final T[] toArray() {
            r4 = this;
            java.util.ArrayList<T> r0 = r4.backing
            int r0 = r0.size()
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
        L9:
            if (r2 >= r0) goto L16
            java.util.ArrayList<T> r3 = r4.backing
            java.lang.Object r3 = r3.get(r2)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L9
        L16:
            return r1
    }
}
