package androidx.compose.ui.platform.actionmodecallback;
/* compiled from: FloatingTextActionModeCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/FloatingTextActionModeCallback;", "Landroid/view/ActionMode$Callback2;", "callback", "Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "(Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;)V", "onActionItemClicked", "", "mode", "Landroid/view/ActionMode;", "item", "Landroid/view/MenuItem;", "onCreateActionMode", "menu", "Landroid/view/Menu;", "onDestroyActionMode", "", "onGetContentRect", "view", "Landroid/view/View;", "outRect", "Landroid/graphics/Rect;", "onPrepareActionMode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatingTextActionModeCallback extends android.view.ActionMode.Callback2 {
    public static final int $stable = 8;
    private final androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback callback;

    static {
            return
    }

    public FloatingTextActionModeCallback(androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r1) {
            r0 = this;
            r0.<init>()
            r0.callback = r1
            return
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(android.view.ActionMode r2, android.view.MenuItem r3) {
            r1 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r0 = r1.callback
            boolean r2 = r0.onActionItemClicked(r2, r3)
            return r2
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(android.view.ActionMode r2, android.view.Menu r3) {
            r1 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r0 = r1.callback
            boolean r2 = r0.onCreateActionMode(r2, r3)
            return r2
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(android.view.ActionMode r1) {
            r0 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r1 = r0.callback
            r1.onDestroyActionMode()
            return
    }

    @Override // android.view.ActionMode.Callback2
    public void onGetContentRect(android.view.ActionMode r3, android.view.View r4, android.graphics.Rect r5) {
            r2 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r3 = r2.callback
            androidx.compose.ui.geometry.Rect r3 = r3.getRect()
            if (r5 == 0) goto L1f
            float r4 = r3.getLeft()
            int r4 = (int) r4
            float r0 = r3.getTop()
            int r0 = (int) r0
            float r1 = r3.getRight()
            int r1 = (int) r1
            float r3 = r3.getBottom()
            int r3 = (int) r3
            r5.set(r4, r0, r1, r3)
        L1f:
            return
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(android.view.ActionMode r2, android.view.Menu r3) {
            r1 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r0 = r1.callback
            boolean r2 = r0.onPrepareActionMode(r2, r3)
            return r2
    }
}
