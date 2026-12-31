package androidx.compose.ui.node;
/* compiled from: InnerNodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/node/TailModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "attachHasBeenRun", "", "getAttachHasBeenRun", "()Z", "setAttachHasBeenRun", "(Z)V", "onAttach", "", "onDetach", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TailModifierNode extends androidx.compose.ui.Modifier.Node {
    public static final int $stable = 8;
    private boolean attachHasBeenRun;

    static {
            return
    }

    public TailModifierNode() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.setAggregateChildKindSet$ui_release(r0)
            return
    }

    public final boolean getAttachHasBeenRun() {
            r1 = this;
            boolean r0 = r1.attachHasBeenRun
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            r0 = 1
            r1.attachHasBeenRun = r0
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            r0 = 0
            r1.attachHasBeenRun = r0
            return
    }

    public final void setAttachHasBeenRun(boolean r1) {
            r0 = this;
            r0.attachHasBeenRun = r1
            return
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "<tail>"
            return r0
    }
}
