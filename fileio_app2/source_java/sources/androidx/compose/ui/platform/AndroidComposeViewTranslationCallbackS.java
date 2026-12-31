package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewTranslationCallbackS;", "", "()V", "clearViewTranslationCallback", "", "view", "Landroid/view/View;", "setViewTranslationCallback", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeViewTranslationCallbackS {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS r0 = new androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS.INSTANCE = r0
            return
    }

    private AndroidComposeViewTranslationCallbackS() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void clearViewTranslationCallback(android.view.View r1) {
            r0 = this;
            r1.clearViewTranslationCallback()
            return
    }

    public final void setViewTranslationCallback(android.view.View r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallback r0 = androidx.compose.ui.platform.AndroidComposeViewTranslationCallback.INSTANCE
            android.view.translation.ViewTranslationCallback r0 = (android.view.translation.ViewTranslationCallback) r0
            r2.setViewTranslationCallback(r0)
            return
    }
}
