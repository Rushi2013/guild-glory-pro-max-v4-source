package androidx.compose.runtime.snapshots;
/* compiled from: StateObjectImpl.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/snapshots/StateObject;", "()V", "readerKind", "Landroidx/compose/runtime/AtomicInt;", "isReadIn", "", "reader", "Landroidx/compose/runtime/snapshots/ReaderKind;", "isReadIn-h_f27i8$runtime_release", "(I)Z", "recordReadIn", "", "recordReadIn-h_f27i8$runtime_release", "(I)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class StateObjectImpl implements androidx.compose.runtime.snapshots.StateObject {
    public static final int $stable = 0;
    private final androidx.compose.runtime.AtomicInt readerKind;

    static {
            return
    }

    public StateObjectImpl() {
            r2 = this;
            r2.<init>()
            androidx.compose.runtime.AtomicInt r0 = new androidx.compose.runtime.AtomicInt
            r1 = 0
            r0.<init>(r1)
            r2.readerKind = r0
            return
    }

    /* renamed from: isReadIn-h_f27i8$runtime_release  reason: not valid java name */
    public final boolean m3443isReadInh_f27i8$runtime_release(int r2) {
            r1 = this;
            androidx.compose.runtime.AtomicInt r0 = r1.readerKind
            int r0 = r0.get()
            int r0 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r0)
            r2 = r2 & r0
            if (r2 == 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    /* renamed from: recordReadIn-h_f27i8$runtime_release  reason: not valid java name */
    public final void m3444recordReadInh_f27i8$runtime_release(int r4) {
            r3 = this;
        L0:
            androidx.compose.runtime.AtomicInt r0 = r3.readerKind
            int r0 = r0.get()
            int r0 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r0)
            r1 = r0 & r4
            if (r1 == 0) goto Lf
            return
        Lf:
            r1 = r0 | r4
            int r1 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r1)
            androidx.compose.runtime.AtomicInt r2 = r3.readerKind
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L0
            return
    }
}
