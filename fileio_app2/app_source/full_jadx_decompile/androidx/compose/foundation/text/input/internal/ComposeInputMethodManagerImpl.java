package androidx.compose.foundation.text.input.internal;
/* compiled from: ComposeInputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\"\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0004J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J(\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006!"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImpl;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "imm", "Landroid/view/inputmethod/InputMethodManager;", "softwareKeyboardControllerCompat", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "getView", "()Landroid/view/View;", "acceptStylusHandwritingDelegation", "", "createImm", "hideSoftInput", "prepareStylusHandwritingDelegation", "requireImm", "restartInput", "showSoftInput", "startStylusHandwriting", "updateCursorAnchorInfo", "info", "Landroid/view/inputmethod/CursorAnchorInfo;", "updateExtractedText", "token", "", "extractedText", "Landroid/view/inputmethod/ExtractedText;", "updateSelection", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
abstract class ComposeInputMethodManagerImpl implements androidx.compose.foundation.text.input.internal.ComposeInputMethodManager {
    private android.view.inputmethod.InputMethodManager imm;
    private final androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat;
    private final android.view.View view;

    public ComposeInputMethodManagerImpl(android.view.View r2) {
            r1 = this;
            r1.<init>()
            r1.view = r2
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = new androidx.core.view.SoftwareKeyboardControllerCompat
            r0.<init>(r2)
            r1.softwareKeyboardControllerCompat = r0
            return
    }

    private final android.view.inputmethod.InputMethodManager createImm() {
            r2 = this;
            android.view.View r0 = r2.view
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void acceptStylusHandwritingDelegation() {
            r0 = this;
            return
    }

    protected final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void hideSoftInput() {
            r1 = this;
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = r1.softwareKeyboardControllerCompat
            r0.hide()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void prepareStylusHandwritingDelegation() {
            r0 = this;
            return
    }

    protected final android.view.inputmethod.InputMethodManager requireImm() {
            r1 = this;
            android.view.inputmethod.InputMethodManager r0 = r1.imm
            if (r0 != 0) goto La
            android.view.inputmethod.InputMethodManager r0 = r1.createImm()
            r1.imm = r0
        La:
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void restartInput() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.view
            r0.restartInput(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void showSoftInput() {
            r1 = this;
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = r1.softwareKeyboardControllerCompat
            r0.show()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void startStylusHandwriting() {
            r0 = this;
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void updateCursorAnchorInfo(android.view.inputmethod.CursorAnchorInfo r3) {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.view
            r0.updateCursorAnchorInfo(r1, r3)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void updateExtractedText(int r3, android.view.inputmethod.ExtractedText r4) {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.requireImm()
            android.view.View r1 = r2.view
            r0.updateExtractedText(r1, r3, r4)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.ComposeInputMethodManager
    public void updateSelection(int r7, int r8, int r9, int r10) {
            r6 = this;
            android.view.inputmethod.InputMethodManager r0 = r6.requireImm()
            android.view.View r1 = r6.view
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.updateSelection(r1, r2, r3, r4, r5)
            return
    }
}
