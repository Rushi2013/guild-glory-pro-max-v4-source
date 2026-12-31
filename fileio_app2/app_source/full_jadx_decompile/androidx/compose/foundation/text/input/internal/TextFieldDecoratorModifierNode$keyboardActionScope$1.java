package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldDecoratorModifier.kt */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"androidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1", "Landroidx/compose/foundation/text/KeyboardActionScope;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "getFocusManager", "()Landroidx/compose/ui/focus/FocusManager;", "defaultKeyboardAction", "", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "defaultKeyboardAction-KlQnJC8", "(I)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldDecoratorModifierNode$keyboardActionScope$1 implements androidx.compose.foundation.text.KeyboardActionScope {
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode this$0;

    TextFieldDecoratorModifierNode$keyboardActionScope$1(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    private final androidx.compose.ui.focus.FocusManager getFocusManager() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0 = r2.this$0
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.focus.FocusManager r0 = (androidx.compose.ui.focus.FocusManager) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    /* renamed from: defaultKeyboardAction-KlQnJC8 */
    public void mo998defaultKeyboardActionKlQnJC8(int r2) {
            r1 = this;
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5965getNexteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r2, r0)
            if (r0 == 0) goto L1a
            androidx.compose.ui.focus.FocusManager r2 = r1.getFocusManager()
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            r2.mo3526moveFocus3ESFkO8(r0)
            goto L49
        L1a:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5967getPreviouseUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r2, r0)
            if (r0 == 0) goto L34
            androidx.compose.ui.focus.FocusManager r2 = r1.getFocusManager()
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            r2.mo3526moveFocus3ESFkO8(r0)
            goto L49
        L34:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5963getDoneeUduSuo()
            boolean r2 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r2, r0)
            if (r2 == 0) goto L49
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r2 = r1.this$0
            androidx.compose.ui.platform.SoftwareKeyboardController r2 = androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.access$requireKeyboardController(r2)
            r2.hide()
        L49:
            return
    }
}
