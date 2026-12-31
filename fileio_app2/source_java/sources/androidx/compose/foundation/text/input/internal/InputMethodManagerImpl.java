package androidx.compose.foundation.text.input.internal;
/* compiled from: InputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J(\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/foundation/text/input/internal/InputMethodManagerImpl;", "Landroidx/compose/foundation/text/input/internal/InputMethodManager;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "imm", "Landroid/view/inputmethod/InputMethodManager;", "getImm", "()Landroid/view/inputmethod/InputMethodManager;", "imm$delegate", "Lkotlin/Lazy;", "softwareKeyboardControllerCompat", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "hideSoftInput", "", "isActive", "", "restartInput", "showSoftInput", "startStylusHandwriting", "updateCursorAnchorInfo", "cursorAnchorInfo", "Landroid/view/inputmethod/CursorAnchorInfo;", "updateExtractedText", "token", "", "extractedText", "Landroid/view/inputmethod/ExtractedText;", "updateSelection", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputMethodManagerImpl implements androidx.compose.foundation.text.input.internal.InputMethodManager {
    public static final int $stable = 8;
    private final kotlin.Lazy imm$delegate;
    private final androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat;
    private final android.view.View view;

    static {
            return
    }

    public InputMethodManagerImpl(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r2.view = r3
            kotlin.LazyThreadSafetyMode r0 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.input.internal.InputMethodManagerImpl$imm$2 r1 = new androidx.compose.foundation.text.input.internal.InputMethodManagerImpl$imm$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0, r1)
            r2.imm$delegate = r0
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = new androidx.core.view.SoftwareKeyboardControllerCompat
            r0.<init>(r3)
            r2.softwareKeyboardControllerCompat = r0
            return
    }

    public static final /* synthetic */ android.view.View access$getView$p(androidx.compose.foundation.text.input.internal.InputMethodManagerImpl r0) {
            android.view.View r0 = r0.view
            return r0
    }

    private final android.view.inputmethod.InputMethodManager getImm() {
            r1 = this;
            kotlin.Lazy r0 = r1.imm$delegate
            java.lang.Object r0 = r0.getValue()
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void hideSoftInput() {
            r1 = this;
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = r1.softwareKeyboardControllerCompat
            r0.hide()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public boolean isActive() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.getImm()
            android.view.View r1 = r2.view
            boolean r0 = r0.isActive(r1)
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void restartInput() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.getImm()
            android.view.View r1 = r2.view
            r0.restartInput(r1)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void showSoftInput() {
            r1 = this;
            androidx.core.view.SoftwareKeyboardControllerCompat r0 = r1.softwareKeyboardControllerCompat
            r0.show()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void startStylusHandwriting() {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L11
            androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting r0 = androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting.INSTANCE
            android.view.inputmethod.InputMethodManager r1 = r3.getImm()
            android.view.View r2 = r3.view
            r0.startStylusHandwriting(r1, r2)
        L11:
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void updateCursorAnchorInfo(android.view.inputmethod.CursorAnchorInfo r3) {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.getImm()
            android.view.View r1 = r2.view
            r0.updateCursorAnchorInfo(r1, r3)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void updateExtractedText(int r3, android.view.inputmethod.ExtractedText r4) {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.getImm()
            android.view.View r1 = r2.view
            r0.updateExtractedText(r1, r3, r4)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void updateSelection(int r7, int r8, int r9, int r10) {
            r6 = this;
            android.view.inputmethod.InputMethodManager r0 = r6.getImm()
            android.view.View r1 = r6.view
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.updateSelection(r1, r2, r3, r4, r5)
            return
    }
}
