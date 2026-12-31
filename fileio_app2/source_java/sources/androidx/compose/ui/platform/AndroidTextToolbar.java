package androidx.compose.ui.platform;
/* compiled from: AndroidTextToolbar.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016JP\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00142\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00142\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0014H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/platform/AndroidTextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "actionMode", "Landroid/view/ActionMode;", "<set-?>", "Landroidx/compose/ui/platform/TextToolbarStatus;", "status", "getStatus", "()Landroidx/compose/ui/platform/TextToolbarStatus;", "textActionModeCallback", "Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "hide", "", "showMenu", "rect", "Landroidx/compose/ui/geometry/Rect;", "onCopyRequested", "Lkotlin/Function0;", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTextToolbar implements androidx.compose.ui.platform.TextToolbar {
    public static final int $stable = 8;
    private android.view.ActionMode actionMode;
    private androidx.compose.ui.platform.TextToolbarStatus status;
    private final androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback textActionModeCallback;
    private final android.view.View view;

    static {
            return
    }

    public AndroidTextToolbar(android.view.View r10) {
            r9 = this;
            r9.<init>()
            r9.view = r10
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r10 = new androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback
            androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1 r0 = new androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
            r0.<init>(r9)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r7 = 62
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.textActionModeCallback = r10
            androidx.compose.ui.platform.TextToolbarStatus r10 = androidx.compose.ui.platform.TextToolbarStatus.Hidden
            r9.status = r10
            return
    }

    public static final /* synthetic */ void access$setActionMode$p(androidx.compose.ui.platform.AndroidTextToolbar r0, android.view.ActionMode r1) {
            r0.actionMode = r1
            return
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public androidx.compose.ui.platform.TextToolbarStatus getStatus() {
            r1 = this;
            androidx.compose.ui.platform.TextToolbarStatus r0 = r1.status
            return r0
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public void hide() {
            r1 = this;
            androidx.compose.ui.platform.TextToolbarStatus r0 = androidx.compose.ui.platform.TextToolbarStatus.Hidden
            r1.status = r0
            android.view.ActionMode r0 = r1.actionMode
            if (r0 == 0) goto Lb
            r0.finish()
        Lb:
            r0 = 0
            r1.actionMode = r0
            return
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public void showMenu(androidx.compose.ui.geometry.Rect r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r1 = this;
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r0 = r1.textActionModeCallback
            r0.setRect(r2)
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r2 = r1.textActionModeCallback
            r2.setOnCopyRequested(r3)
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r2 = r1.textActionModeCallback
            r2.setOnCutRequested(r5)
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r2 = r1.textActionModeCallback
            r2.setOnPasteRequested(r4)
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r2 = r1.textActionModeCallback
            r2.setOnSelectAllRequested(r6)
            android.view.ActionMode r2 = r1.actionMode
            if (r2 != 0) goto L36
            androidx.compose.ui.platform.TextToolbarStatus r2 = androidx.compose.ui.platform.TextToolbarStatus.Shown
            r1.status = r2
            androidx.compose.ui.platform.TextToolbarHelperMethods r2 = androidx.compose.ui.platform.TextToolbarHelperMethods.INSTANCE
            android.view.View r3 = r1.view
            androidx.compose.ui.platform.actionmodecallback.FloatingTextActionModeCallback r4 = new androidx.compose.ui.platform.actionmodecallback.FloatingTextActionModeCallback
            androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback r5 = r1.textActionModeCallback
            r4.<init>(r5)
            android.view.ActionMode$Callback r4 = (android.view.ActionMode.Callback) r4
            r5 = 1
            android.view.ActionMode r2 = r2.startActionMode(r3, r4, r5)
            r1.actionMode = r2
            goto L3b
        L36:
            if (r2 == 0) goto L3b
            r2.invalidate()
        L3b:
            return
    }
}
