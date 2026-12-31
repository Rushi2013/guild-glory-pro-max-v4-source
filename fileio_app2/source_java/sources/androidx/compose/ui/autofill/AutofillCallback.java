package androidx.compose.ui.autofill;
/* compiled from: AutofillCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/autofill/AutofillCallback;", "Landroid/view/autofill/AutofillManager$AutofillCallback;", "()V", "onAutofillEvent", "", "view", "Landroid/view/View;", "virtualId", "", "event", "register", "autofill", "Landroidx/compose/ui/autofill/AndroidAutofill;", "unregister", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AutofillCallback extends android.view.autofill.AutofillManager.AutofillCallback {
    public static final int $stable = 0;
    public static final androidx.compose.ui.autofill.AutofillCallback INSTANCE = null;

    static {
            androidx.compose.ui.autofill.AutofillCallback r0 = new androidx.compose.ui.autofill.AutofillCallback
            r0.<init>()
            androidx.compose.ui.autofill.AutofillCallback.INSTANCE = r0
            return
    }

    private AutofillCallback() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(android.view.View r1, int r2, int r3) {
            r0 = this;
            super.onAutofillEvent(r1, r2, r3)
            r1 = 1
            if (r3 == r1) goto L15
            r1 = 2
            if (r3 == r1) goto L12
            r1 = 3
            if (r3 == r1) goto Lf
            java.lang.String r1 = "Unknown status event."
            goto L17
        Lf:
            java.lang.String r1 = "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account"
            goto L17
        L12:
            java.lang.String r1 = "Autofill popup was hidden."
            goto L17
        L15:
            java.lang.String r1 = "Autofill popup was shown."
        L17:
            java.lang.String r2 = "Autofill Status"
            android.util.Log.d(r2, r1)
            return
    }

    public final void register(androidx.compose.ui.autofill.AndroidAutofill r2) {
            r1 = this;
            android.view.autofill.AutofillManager r2 = r2.getAutofillManager()
            r0 = r1
            android.view.autofill.AutofillManager$AutofillCallback r0 = (android.view.autofill.AutofillManager.AutofillCallback) r0
            r2.registerCallback(r0)
            return
    }

    public final void unregister(androidx.compose.ui.autofill.AndroidAutofill r2) {
            r1 = this;
            android.view.autofill.AutofillManager r2 = r2.getAutofillManager()
            r0 = r1
            android.view.autofill.AutofillManager$AutofillCallback r0 = (android.view.autofill.AutofillManager.AutofillCallback) r0
            r2.unregisterCallback(r0)
            return
    }
}
