package androidx.compose.foundation.text;
/* compiled from: KeyboardActionRunner.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "(Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "getFocusManager", "()Landroidx/compose/ui/focus/FocusManager;", "setFocusManager", "(Landroidx/compose/ui/focus/FocusManager;)V", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "getKeyboardActions", "()Landroidx/compose/foundation/text/KeyboardActions;", "setKeyboardActions", "(Landroidx/compose/foundation/text/KeyboardActions;)V", "defaultKeyboardAction", "", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "defaultKeyboardAction-KlQnJC8", "(I)V", "runAction", "runAction-KlQnJC8", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyboardActionRunner implements androidx.compose.foundation.text.KeyboardActionScope {
    public static final int $stable = 8;
    public androidx.compose.ui.focus.FocusManager focusManager;
    public androidx.compose.foundation.text.KeyboardActions keyboardActions;
    private final androidx.compose.ui.platform.SoftwareKeyboardController keyboardController;

    static {
            return
    }

    public KeyboardActionRunner(androidx.compose.ui.platform.SoftwareKeyboardController r1) {
            r0 = this;
            r0.<init>()
            r0.keyboardController = r1
            return
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    /* renamed from: defaultKeyboardAction-KlQnJC8  reason: not valid java name */
    public void mo998defaultKeyboardActionKlQnJC8(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5965getNexteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L1b
            androidx.compose.ui.focus.FocusManager r3 = r2.getFocusManager()
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            r3.mo3526moveFocus3ESFkO8(r0)
            goto L89
        L1b:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5967getPreviouseUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L35
            androidx.compose.ui.focus.FocusManager r3 = r2.getFocusManager()
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            r3.mo3526moveFocus3ESFkO8(r0)
            goto L89
        L35:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5963getDoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L49
            androidx.compose.ui.platform.SoftwareKeyboardController r3 = r2.keyboardController
            if (r3 == 0) goto L89
            r3.hide()
            goto L89
        L49:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5964getGoeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            r1 = 1
            if (r0 == 0) goto L58
            r0 = r1
            goto L62
        L58:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5968getSearcheUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
        L62:
            if (r0 == 0) goto L66
            r0 = r1
            goto L70
        L66:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5969getSendeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
        L70:
            if (r0 == 0) goto L73
            goto L7d
        L73:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5962getDefaulteUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
        L7d:
            if (r1 == 0) goto L80
            goto L89
        L80:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5966getNoneeUduSuo()
            androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
        L89:
            return
    }

    public final androidx.compose.ui.focus.FocusManager getFocusManager() {
            r1 = this;
            androidx.compose.ui.focus.FocusManager r0 = r1.focusManager
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "focusManager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
    }

    public final androidx.compose.foundation.text.KeyboardActions getKeyboardActions() {
            r1 = this;
            androidx.compose.foundation.text.KeyboardActions r0 = r1.keyboardActions
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "keyboardActions"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
    }

    /* renamed from: runAction-KlQnJC8  reason: not valid java name */
    public final void m999runActionKlQnJC8(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5963getDoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            r1 = 0
            if (r0 == 0) goto L17
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnDone()
            goto L9c
        L17:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5964getGoeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L2d
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnGo()
            goto L9c
        L2d:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5965getNexteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L42
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnNext()
            goto L9c
        L42:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5967getPreviouseUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L57
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnPrevious()
            goto L9c
        L57:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5968getSearcheUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L6c
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnSearch()
            goto L9c
        L6c:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5969getSendeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L81
            androidx.compose.foundation.text.KeyboardActions r0 = r2.getKeyboardActions()
            kotlin.jvm.functions.Function1 r0 = r0.getOnSend()
            goto L9c
        L81:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5962getDefaulteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 == 0) goto L8f
            r0 = 1
            goto L99
        L8f:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5966getNoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
        L99:
            if (r0 == 0) goto La9
            r0 = r1
        L9c:
            if (r0 == 0) goto La3
            r0.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        La3:
            if (r1 != 0) goto La8
            r2.mo998defaultKeyboardActionKlQnJC8(r3)
        La8:
            return
        La9:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "invalid ImeAction"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    public final void setFocusManager(androidx.compose.ui.focus.FocusManager r1) {
            r0 = this;
            r0.focusManager = r1
            return
    }

    public final void setKeyboardActions(androidx.compose.foundation.text.KeyboardActions r1) {
            r0 = this;
            r0.keyboardActions = r1
            return
    }
}
