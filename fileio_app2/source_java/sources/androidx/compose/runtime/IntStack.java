package androidx.compose.runtime;
/* compiled from: Stack.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/IntStack;", "", "()V", "size", "", "getSize", "()I", "slots", "", "tos", "clear", "", "indexOf", "value", "isEmpty", "", "isNotEmpty", "peek", "index", "peek2", "peekOr", "default", "pop", "push", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntStack {
    public static final int $stable = 8;
    private int[] slots;
    private int tos;

    static {
            return
    }

    public IntStack() {
            r1 = this;
            r1.<init>()
            r0 = 10
            int[] r0 = new int[r0]
            r1.slots = r0
            return
    }

    public final void clear() {
            r1 = this;
            r0 = 0
            r1.tos = r0
            return
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.tos
            return r0
    }

    public final int indexOf(int r4) {
            r3 = this;
            int r0 = r3.tos
            r1 = 0
        L3:
            if (r1 >= r0) goto Lf
            int[] r2 = r3.slots
            r2 = r2[r1]
            if (r2 != r4) goto Lc
            return r1
        Lc:
            int r1 = r1 + 1
            goto L3
        Lf:
            r4 = -1
            return r4
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.tos
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            int r0 = r1.tos
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int peek() {
            r2 = this;
            int[] r0 = r2.slots
            int r1 = r2.tos
            int r1 = r1 + (-1)
            r0 = r0[r1]
            return r0
    }

    public final int peek(int r2) {
            r1 = this;
            int[] r0 = r1.slots
            r2 = r0[r2]
            return r2
    }

    public final int peek2() {
            r2 = this;
            int[] r0 = r2.slots
            int r1 = r2.tos
            int r1 = r1 + (-2)
            r0 = r0[r1]
            return r0
    }

    public final int peekOr(int r2) {
            r1 = this;
            int r0 = r1.tos
            if (r0 <= 0) goto L8
            int r2 = r1.peek()
        L8:
            return r2
    }

    public final int pop() {
            r2 = this;
            int[] r0 = r2.slots
            int r1 = r2.tos
            int r1 = r1 + (-1)
            r2.tos = r1
            r0 = r0[r1]
            return r0
    }

    public final void push(int r4) {
            r3 = this;
            int r0 = r3.tos
            int[] r1 = r3.slots
            int r2 = r1.length
            if (r0 < r2) goto L15
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r3.slots = r0
        L15:
            int[] r0 = r3.slots
            int r1 = r3.tos
            int r2 = r1 + 1
            r3.tos = r2
            r0[r1] = r4
            return
    }
}
