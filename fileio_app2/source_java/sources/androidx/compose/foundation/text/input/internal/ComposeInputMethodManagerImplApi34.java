package androidx.compose.foundation.text.input.internal;
/* compiled from: ComposeInputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi34;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi24;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "acceptStylusHandwritingDelegation", "", "prepareStylusHandwritingDelegation", "startStylusHandwriting", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
class ComposeInputMethodManagerImplApi34 extends androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImplApi24 {
    public ComposeInputMethodManagerImplApi34(android.view.View r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImpl, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void acceptStylusHandwritingDelegation() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.getView()
            r0.acceptStylusHandwritingDelegation(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImpl, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void prepareStylusHandwritingDelegation() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.getView()
            r0.prepareStylusHandwritingDelegation(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImpl, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void startStylusHandwriting() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.getView()
            r0.startStylusHandwriting(r1)
            return
    }
}
