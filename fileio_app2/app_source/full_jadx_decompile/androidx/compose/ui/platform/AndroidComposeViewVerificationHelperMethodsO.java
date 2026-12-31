package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewVerificationHelperMethodsO;", "", "()V", "focusable", "", "view", "Landroid/view/View;", "", "defaultFocusHighlightEnabled", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeViewVerificationHelperMethodsO {
    public static final androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO r0 = new androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO.INSTANCE = r0
            return
    }

    private AndroidComposeViewVerificationHelperMethodsO() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void focusable(android.view.View r1, int r2, boolean r3) {
            r0 = this;
            r1.setFocusable(r2)
            r1.setDefaultFocusHighlightEnabled(r3)
            return
    }
}
