package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldKeyEventHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001e\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"isFromSoftKeyboard", "", "Landroidx/compose/ui/input/key/KeyEvent;", "isFromSoftKeyboard-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "createTextFieldKeyEventHandler", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "isKeyCode", "keyCode", "", "isKeyCode-YhN2O0w", "(Landroid/view/KeyEvent;I)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldKeyEventHandler_androidKt {
    /* renamed from: access$isKeyCode-YhN2O0w  reason: not valid java name */
    public static final /* synthetic */ boolean m1204access$isKeyCodeYhN2O0w(android.view.KeyEvent r0, int r1) {
            boolean r0 = m1206isKeyCodeYhN2O0w(r0, r1)
            return r0
    }

    public static final androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler createTextFieldKeyEventHandler() {
            androidx.compose.foundation.text.input.internal.AndroidTextFieldKeyEventHandler r0 = new androidx.compose.foundation.text.input.internal.AndroidTextFieldKeyEventHandler
            r0.<init>()
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler r0 = (androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler) r0
            return r0
    }

    /* renamed from: isFromSoftKeyboard-ZmokQxo  reason: not valid java name */
    public static final boolean m1205isFromSoftKeyboardZmokQxo(android.view.KeyEvent r1) {
            int r1 = r1.getFlags()
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    /* renamed from: isKeyCode-YhN2O0w  reason: not valid java name */
    private static final boolean m1206isKeyCodeYhN2O0w(android.view.KeyEvent r2, int r3) {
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
