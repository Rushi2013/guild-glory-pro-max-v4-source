package androidx.compose.foundation.text.input.internal;
/* compiled from: InputMethodManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/Api34StartStylusHandwriting;", "", "()V", "startStylusHandwriting", "", "imm", "Landroid/view/inputmethod/InputMethodManager;", "view", "Landroid/view/View;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Api34StartStylusHandwriting {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting r0 = new androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting
            r0.<init>()
            androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting.INSTANCE = r0
            return
    }

    private Api34StartStylusHandwriting() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void startStylusHandwriting(android.view.inputmethod.InputMethodManager r1, android.view.View r2) {
            r0 = this;
            r1.startStylusHandwriting(r2)
            return
    }
}
