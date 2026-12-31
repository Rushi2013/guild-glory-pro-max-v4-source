package androidx.compose.foundation.text.input.internal;
/* compiled from: ComposeInputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi21;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImpl;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "baseInputConnection", "Landroid/view/inputmethod/BaseInputConnection;", "sendKeyEvent", "", "event", "Landroid/view/KeyEvent;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
class ComposeInputMethodManagerImplApi21 extends androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImpl {
    private android.view.inputmethod.BaseInputConnection baseInputConnection;

    public ComposeInputMethodManagerImplApi21(android.view.View r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void sendKeyEvent(android.view.KeyEvent r4) {
            r3 = this;
            android.view.inputmethod.BaseInputConnection r0 = r3.baseInputConnection
            if (r0 != 0) goto L10
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            android.view.View r1 = r3.getView()
            r2 = 0
            r0.<init>(r1, r2)
            r3.baseInputConnection = r0
        L10:
            r0.sendKeyEvent(r4)
            return
    }
}
