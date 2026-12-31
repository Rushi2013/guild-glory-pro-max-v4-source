package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAssistHelperMethodsO;", "", "()V", "setClassName", "", "structure", "Landroid/view/ViewStructure;", "view", "Landroid/view/View;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeViewAssistHelperMethodsO {
    public static final androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO r0 = new androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO.INSTANCE = r0
            return
    }

    private AndroidComposeViewAssistHelperMethodsO() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setClassName(android.view.ViewStructure r1, android.view.View r2) {
            r0 = this;
            java.lang.CharSequence r2 = r2.getAccessibilityClassName()
            java.lang.String r2 = r2.toString()
            r1.setClassName(r2)
            return
    }
}
