package androidx.compose.ui.focus;
/* compiled from: FocusRequesterModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\f"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "(Landroidx/compose/ui/focus/FocusRequester;)V", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "onAttach", "", "onDetach", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusRequesterNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.focus.FocusRequesterModifierNode {
    private androidx.compose.ui.focus.FocusRequester focusRequester;

    public FocusRequesterNode(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.<init>()
            r0.focusRequester = r1
            return
    }

    public final androidx.compose.ui.focus.FocusRequester getFocusRequester() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            super.onAttach()
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            androidx.compose.runtime.collection.MutableVector r0 = r0.getFocusRequesterNodes$ui_release()
            r0.add(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            androidx.compose.runtime.collection.MutableVector r0 = r0.getFocusRequesterNodes$ui_release()
            r0.remove(r1)
            super.onDetach()
            return
    }

    public final void setFocusRequester(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.focusRequester = r1
            return
    }
}
