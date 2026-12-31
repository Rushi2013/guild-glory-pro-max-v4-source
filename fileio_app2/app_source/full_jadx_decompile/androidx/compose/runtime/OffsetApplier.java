package androidx.compose.runtime;
/* compiled from: Applier.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J \u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/OffsetApplier;", "N", "Landroidx/compose/runtime/Applier;", "applier", "offset", "", "(Landroidx/compose/runtime/Applier;I)V", "current", "getCurrent", "()Ljava/lang/Object;", "nesting", "clear", "", "down", "node", "(Ljava/lang/Object;)V", "insertBottomUp", "index", "instance", "(ILjava/lang/Object;)V", "insertTopDown", "move", "from", "to", "count", "remove", "up", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OffsetApplier<N> implements androidx.compose.runtime.Applier<N> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.Applier<N> applier;
    private int nesting;
    private final int offset;

    static {
            return
    }

    public OffsetApplier(androidx.compose.runtime.Applier<N> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.applier = r1
            r0.offset = r2
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void clear() {
            r1 = this;
            java.lang.String r0 = "Clear is not valid on OffsetApplier"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void down(N r2) {
            r1 = this;
            int r0 = r1.nesting
            int r0 = r0 + 1
            r1.nesting = r0
            androidx.compose.runtime.Applier<N> r0 = r1.applier
            r0.down(r2)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public N getCurrent() {
            r1 = this;
            androidx.compose.runtime.Applier<N> r0 = r1.applier
            java.lang.Object r0 = r0.getCurrent()
            return r0
    }

    @Override // androidx.compose.runtime.Applier
    public void insertBottomUp(int r3, N r4) {
            r2 = this;
            androidx.compose.runtime.Applier<N> r0 = r2.applier
            int r1 = r2.nesting
            if (r1 != 0) goto L9
            int r1 = r2.offset
            goto La
        L9:
            r1 = 0
        La:
            int r3 = r3 + r1
            r0.insertBottomUp(r3, r4)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void insertTopDown(int r3, N r4) {
            r2 = this;
            androidx.compose.runtime.Applier<N> r0 = r2.applier
            int r1 = r2.nesting
            if (r1 != 0) goto L9
            int r1 = r2.offset
            goto La
        L9:
            r1 = 0
        La:
            int r3 = r3 + r1
            r0.insertTopDown(r3, r4)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void move(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.nesting
            if (r0 != 0) goto L7
            int r0 = r2.offset
            goto L8
        L7:
            r0 = 0
        L8:
            androidx.compose.runtime.Applier<N> r1 = r2.applier
            int r3 = r3 + r0
            int r4 = r4 + r0
            r1.move(r3, r4, r5)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void remove(int r3, int r4) {
            r2 = this;
            androidx.compose.runtime.Applier<N> r0 = r2.applier
            int r1 = r2.nesting
            if (r1 != 0) goto L9
            int r1 = r2.offset
            goto La
        L9:
            r1 = 0
        La:
            int r3 = r3 + r1
            r0.remove(r3, r4)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void up() {
            r1 = this;
            int r0 = r1.nesting
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "OffsetApplier up called with no corresponding down"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Le:
            int r0 = r1.nesting
            int r0 = r0 + (-1)
            r1.nesting = r0
            androidx.compose.runtime.Applier<N> r0 = r1.applier
            r0.up()
            return
    }
}
