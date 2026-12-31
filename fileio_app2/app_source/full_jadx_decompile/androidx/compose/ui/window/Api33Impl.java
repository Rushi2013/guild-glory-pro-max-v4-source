package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/ui/window/Api33Impl;", "", "()V", "createBackCallback", "Landroid/window/OnBackInvokedCallback;", "onDismissRequest", "Lkotlin/Function0;", "", "maybeRegisterBackCallback", "view", "Landroid/view/View;", "backCallback", "maybeUnregisterBackCallback", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Api33Impl {
    public static final androidx.compose.ui.window.Api33Impl INSTANCE = null;

    public static /* synthetic */ void $r8$lambda$QxR1fHW2BVZfkrdJXE2ixZLqD_w(kotlin.jvm.functions.Function0 r0) {
            createBackCallback$lambda$0(r0)
            return
    }

    static {
            androidx.compose.ui.window.Api33Impl r0 = new androidx.compose.ui.window.Api33Impl
            r0.<init>()
            androidx.compose.ui.window.Api33Impl.INSTANCE = r0
            return
    }

    private Api33Impl() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.window.OnBackInvokedCallback createBackCallback(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            androidx.compose.ui.window.Api33Impl$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.window.Api33Impl$$ExternalSyntheticLambda0
            r0.<init>(r1)
            return r0
    }

    private static final void createBackCallback$lambda$0(kotlin.jvm.functions.Function0 r0) {
            if (r0 == 0) goto L5
            r0.invoke()
        L5:
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void maybeRegisterBackCallback(android.view.View r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
            if (r0 == 0) goto L12
            android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
            if (r1 == 0) goto L12
            r0 = 1000000(0xf4240, float:1.401298E-39)
            android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
            r1.registerOnBackInvokedCallback(r0, r2)
        L12:
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void maybeUnregisterBackCallback(android.view.View r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
            if (r0 == 0) goto Lf
            android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
            if (r1 == 0) goto Lf
            android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
            r1.unregisterOnBackInvokedCallback(r2)
        Lf:
            return
    }
}
