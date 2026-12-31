package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldKeyEventHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JP\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/AndroidTextFieldKeyEventHandler;", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "()V", "onKeyEvent", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "editable", "singleLine", "onSubmit", "Lkotlin/Function0;", "", "onKeyEvent-6ptp14s", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZZLkotlin/jvm/functions/Function0;)Z", "onPreKeyEvent", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "onPreKeyEvent-MyFupTE", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTextFieldKeyEventHandler extends androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler {
    public static final int $stable = 0;

    static {
            return
    }

    public AndroidTextFieldKeyEventHandler() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    /* renamed from: onKeyEvent-6ptp14s  reason: not valid java name */
    public boolean mo1133onKeyEvent6ptp14s(android.view.KeyEvent r3, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, androidx.compose.foundation.text.input.internal.TextLayoutState r5, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6, boolean r7, boolean r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9) {
            r2 = this;
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r3)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r1 = r1.m4901getKeyDownCS__XNY()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r0, r1)
            if (r0 == 0) goto L22
            r0 = 257(0x101, float:3.6E-43)
            boolean r0 = r3.isFromSource(r0)
            if (r0 == 0) goto L22
            boolean r0 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1205isFromSoftKeyboardZmokQxo(r3)
            if (r0 != 0) goto L22
            r0 = 0
            r6.setInTouchMode(r0)
        L22:
            boolean r3 = super.mo1133onKeyEvent6ptp14s(r3, r4, r5, r6, r7, r8, r9)
            return r3
    }

    @Override // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    /* renamed from: onPreKeyEvent-MyFupTE  reason: not valid java name */
    public boolean mo1134onPreKeyEventMyFupTE(android.view.KeyEvent r3, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5, androidx.compose.ui.focus.FocusManager r6, androidx.compose.ui.platform.SoftwareKeyboardController r7) {
            r2 = this;
            boolean r4 = super.mo1134onPreKeyEventMyFupTE(r3, r4, r5, r6, r7)
            r5 = 1
            if (r4 == 0) goto L8
            return r5
        L8:
            android.view.InputDevice r4 = r3.getDevice()
            r0 = 0
            if (r4 != 0) goto L12
        Lf:
            r5 = r0
            goto L93
        L12:
            r1 = 513(0x201, float:7.19E-43)
            boolean r1 = r4.supportsSource(r1)
            if (r1 != 0) goto L1b
            goto Lf
        L1b:
            boolean r4 = r4.isVirtual()
            if (r4 == 0) goto L22
            goto Lf
        L22:
            int r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r3)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r1 = r1.m4901getKeyDownCS__XNY()
            boolean r4 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r4, r1)
            if (r4 != 0) goto L33
            goto Lf
        L33:
            int r4 = r3.getSource()
            r1 = 257(0x101, float:3.6E-43)
            if (r4 != r1) goto L3c
            goto Lf
        L3c:
            r4 = 19
            boolean r4 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1204access$isKeyCodeYhN2O0w(r3, r4)
            if (r4 == 0) goto L4f
            androidx.compose.ui.focus.FocusDirection$Companion r3 = androidx.compose.ui.focus.FocusDirection.Companion
            int r3 = r3.m3524getUpdhqQ8s()
            boolean r5 = r6.mo3526moveFocus3ESFkO8(r3)
            goto L93
        L4f:
            r4 = 20
            boolean r4 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1204access$isKeyCodeYhN2O0w(r3, r4)
            if (r4 == 0) goto L62
            androidx.compose.ui.focus.FocusDirection$Companion r3 = androidx.compose.ui.focus.FocusDirection.Companion
            int r3 = r3.m3517getDowndhqQ8s()
            boolean r5 = r6.mo3526moveFocus3ESFkO8(r3)
            goto L93
        L62:
            r4 = 21
            boolean r4 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1204access$isKeyCodeYhN2O0w(r3, r4)
            if (r4 == 0) goto L75
            androidx.compose.ui.focus.FocusDirection$Companion r3 = androidx.compose.ui.focus.FocusDirection.Companion
            int r3 = r3.m3520getLeftdhqQ8s()
            boolean r5 = r6.mo3526moveFocus3ESFkO8(r3)
            goto L93
        L75:
            r4 = 22
            boolean r4 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1204access$isKeyCodeYhN2O0w(r3, r4)
            if (r4 == 0) goto L88
            androidx.compose.ui.focus.FocusDirection$Companion r3 = androidx.compose.ui.focus.FocusDirection.Companion
            int r3 = r3.m3523getRightdhqQ8s()
            boolean r5 = r6.mo3526moveFocus3ESFkO8(r3)
            goto L93
        L88:
            r4 = 23
            boolean r3 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1204access$isKeyCodeYhN2O0w(r3, r4)
            if (r3 == 0) goto Lf
            r7.show()
        L93:
            return r5
    }
}
