package androidx.compose.foundation.text.input.internal;
/* compiled from: ComposeInputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0013\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi24;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi21;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "sendKeyEvent", "", "event", "Landroid/view/KeyEvent;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
class ComposeInputMethodManagerImplApi24 extends androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImplApi21 {
    public ComposeInputMethodManagerImplApi24(android.view.View r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImplApi21, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void sendKeyEvent(android.view.KeyEvent r3) {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.getView()
            r0.dispatchKeyEventFromInputMethod(r1, r3)
            return
    }
}
