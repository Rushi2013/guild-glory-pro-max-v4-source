package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\f\u0010\u001a\u001a\u00020\u001b*\u00020\u001cH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0010\"\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/ScrollSemanticsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "state", "Landroidx/compose/foundation/ScrollState;", "reverseScrolling", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "isScrollable", "isVertical", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZZ)V", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/FlingBehavior;", "setFlingBehavior", "(Landroidx/compose/foundation/gestures/FlingBehavior;)V", "()Z", "setScrollable", "(Z)V", "setVertical", "getReverseScrolling", "setReverseScrolling", "getState", "()Landroidx/compose/foundation/ScrollState;", "setState", "(Landroidx/compose/foundation/ScrollState;)V", "applySemantics", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollSemanticsModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.SemanticsModifierNode {
    private androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private boolean isScrollable;
    private boolean isVertical;
    private boolean reverseScrolling;
    private androidx.compose.foundation.ScrollState state;

    public ScrollSemanticsModifierNode(androidx.compose.foundation.ScrollState r1, boolean r2, androidx.compose.foundation.gestures.FlingBehavior r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.reverseScrolling = r2
            r0.flingBehavior = r3
            r0.isScrollable = r4
            r0.isVertical = r5
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r5) {
            r4 = this;
            r0 = 1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setTraversalGroup(r5, r0)
            androidx.compose.ui.semantics.ScrollAxisRange r0 = new androidx.compose.ui.semantics.ScrollAxisRange
            androidx.compose.foundation.ScrollSemanticsModifierNode$applySemantics$accessibilityScrollState$1 r1 = new androidx.compose.foundation.ScrollSemanticsModifierNode$applySemantics$accessibilityScrollState$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.foundation.ScrollSemanticsModifierNode$applySemantics$accessibilityScrollState$2 r2 = new androidx.compose.foundation.ScrollSemanticsModifierNode$applySemantics$accessibilityScrollState$2
            r2.<init>(r4)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            boolean r3 = r4.reverseScrolling
            r0.<init>(r1, r2, r3)
            boolean r1 = r4.isVertical
            if (r1 == 0) goto L21
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setVerticalScrollAxisRange(r5, r0)
            goto L24
        L21:
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setHorizontalScrollAxisRange(r5, r0)
        L24:
            return
    }

    public final androidx.compose.foundation.gestures.FlingBehavior getFlingBehavior() {
            r1 = this;
            androidx.compose.foundation.gestures.FlingBehavior r0 = r1.flingBehavior
            return r0
    }

    public final boolean getReverseScrolling() {
            r1 = this;
            boolean r0 = r1.reverseScrolling
            return r0
    }

    public final androidx.compose.foundation.ScrollState getState() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.state
            return r0
    }

    public final boolean isScrollable() {
            r1 = this;
            boolean r0 = r1.isScrollable
            return r0
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    public final void setFlingBehavior(androidx.compose.foundation.gestures.FlingBehavior r1) {
            r0 = this;
            r0.flingBehavior = r1
            return
    }

    public final void setReverseScrolling(boolean r1) {
            r0 = this;
            r0.reverseScrolling = r1
            return
    }

    public final void setScrollable(boolean r1) {
            r0 = this;
            r0.isScrollable = r1
            return
    }

    public final void setState(androidx.compose.foundation.ScrollState r1) {
            r0 = this;
            r0.state = r1
            return
    }

    public final void setVertical(boolean r1) {
            r0 = this;
            r0.isVertical = r1
            return
    }
}
