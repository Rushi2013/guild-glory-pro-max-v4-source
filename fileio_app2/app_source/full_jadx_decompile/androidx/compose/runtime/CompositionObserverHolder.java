package androidx.compose.runtime;
/* compiled from: Composition.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/CompositionObserverHolder;", "", "observer", "Landroidx/compose/runtime/tooling/CompositionObserver;", "root", "", "(Landroidx/compose/runtime/tooling/CompositionObserver;Z)V", "getObserver", "()Landroidx/compose/runtime/tooling/CompositionObserver;", "setObserver", "(Landroidx/compose/runtime/tooling/CompositionObserver;)V", "getRoot", "()Z", "setRoot", "(Z)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionObserverHolder {
    public static final int $stable = 8;
    private androidx.compose.runtime.tooling.CompositionObserver observer;
    private boolean root;

    static {
            return
    }

    public CompositionObserverHolder() {
            r3 = this;
            r0 = 0
            r1 = 3
            r2 = 0
            r3.<init>(r2, r0, r1, r2)
            return
    }

    public CompositionObserverHolder(androidx.compose.runtime.tooling.CompositionObserver r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.observer = r1
            r0.root = r2
            return
    }

    public /* synthetic */ CompositionObserverHolder(androidx.compose.runtime.tooling.CompositionObserver r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            r0.<init>(r1, r2)
            return
    }

    public final androidx.compose.runtime.tooling.CompositionObserver getObserver() {
            r1 = this;
            androidx.compose.runtime.tooling.CompositionObserver r0 = r1.observer
            return r0
    }

    public final boolean getRoot() {
            r1 = this;
            boolean r0 = r1.root
            return r0
    }

    public final void setObserver(androidx.compose.runtime.tooling.CompositionObserver r1) {
            r0 = this;
            r0.observer = r1
            return
    }

    public final void setRoot(boolean r1) {
            r0 = this;
            r0.root = r1
            return
    }
}
