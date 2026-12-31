package androidx.compose.foundation.text;
/* compiled from: TextFieldFocusModifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"interceptDPadAndMoveFocus", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "isKeyCode", "", "Landroidx/compose/ui/input/key/KeyEvent;", "keyCode", "", "isKeyCode-YhN2O0w", "(Landroid/view/KeyEvent;I)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldFocusModifier_androidKt {
    /* renamed from: access$isKeyCode-YhN2O0w  reason: not valid java name */
    public static final /* synthetic */ boolean m1071access$isKeyCodeYhN2O0w(android.view.KeyEvent r0, int r1) {
            boolean r0 = m1072isKeyCodeYhN2O0w(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier interceptDPadAndMoveFocus(androidx.compose.ui.Modifier r1, androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.ui.focus.FocusManager r3) {
            androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1 r0 = new androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1
            r0.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.key.KeyInputModifierKt.onPreviewKeyEvent(r1, r0)
            return r1
    }

    /* renamed from: isKeyCode-YhN2O0w  reason: not valid java name */
    private static final boolean m1072isKeyCodeYhN2O0w(android.view.KeyEvent r2, int r3) {
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r2)
            int r2 = androidx.compose.ui.input.key.Key_androidKt.m4911getNativeKeyCodeYVgTNJs(r0)
            if (r2 != r3) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }
}
