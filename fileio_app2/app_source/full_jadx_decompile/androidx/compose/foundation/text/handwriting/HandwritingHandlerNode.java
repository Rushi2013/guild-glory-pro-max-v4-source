package androidx.compose.foundation.text.handwriting;
/* compiled from: HandwritingHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/text/handwriting/HandwritingHandlerNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "composeImm", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "getComposeImm", "()Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "composeImm$delegate", "Lkotlin/Lazy;", "focusState", "Landroidx/compose/ui/focus/FocusState;", "onFocusEvent", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HandwritingHandlerNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.focus.FocusEventModifierNode {
    private final kotlin.Lazy composeImm$delegate;
    private androidx.compose.ui.focus.FocusState focusState;

    public HandwritingHandlerNode() {
            r2 = this;
            r2.<init>()
            kotlin.LazyThreadSafetyMode r0 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$composeImm$2 r1 = new androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$composeImm$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0, r1)
            r2.composeImm$delegate = r0
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.ComposeInputMethodManager access$getComposeImm(androidx.compose.foundation.text.handwriting.HandwritingHandlerNode r0) {
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0 = r0.getComposeImm()
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.ComposeInputMethodManager getComposeImm() {
            r1 = this;
            kotlin.Lazy r0 = r1.composeImm$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0 = (androidx.compose.foundation.text.input.internal.ComposeInputMethodManager) r0
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r7) {
            r6 = this;
            androidx.compose.ui.focus.FocusState r0 = r6.focusState
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L23
            r6.focusState = r7
            boolean r7 = r7.getHasFocus()
            if (r7 == 0) goto L23
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1 r7 = new androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1
            r1 = 0
            r7.<init>(r6, r1)
            r3 = r7
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L23:
            return
    }
}
