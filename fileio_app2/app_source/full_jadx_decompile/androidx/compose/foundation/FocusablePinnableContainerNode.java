package androidx.compose.foundation;
/* compiled from: Focusable.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/FocusablePinnableContainerNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "()V", "isFocused", "", "pinnedHandle", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "onObservedReadsChanged", "", "onReset", "retrievePinnableContainer", "Landroidx/compose/ui/layout/PinnableContainer;", "setFocus", "focused", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusablePinnableContainerNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.ObserverModifierNode {
    private boolean isFocused;
    private androidx.compose.ui.layout.PinnableContainer.PinnedHandle pinnedHandle;
    private final boolean shouldAutoInvalidate;

    public FocusablePinnableContainerNode() {
            r0 = this;
            r0.<init>()
            return
    }

    private final androidx.compose.ui.layout.PinnableContainer retrievePinnableContainer() {
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r1 = r3
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            androidx.compose.foundation.FocusablePinnableContainerNode$retrievePinnableContainer$1 r2 = new androidx.compose.foundation.FocusablePinnableContainerNode$retrievePinnableContainer$1
            r2.<init>(r0, r3)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r1, r2)
            T r0 = r0.element
            androidx.compose.ui.layout.PinnableContainer r0 = (androidx.compose.ui.layout.PinnableContainer) r0
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r2 = this;
            androidx.compose.ui.layout.PinnableContainer r0 = r2.retrievePinnableContainer()
            boolean r1 = r2.isFocused
            if (r1 == 0) goto L19
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r1 = r2.pinnedHandle
            if (r1 == 0) goto Lf
            r1.release()
        Lf:
            if (r0 == 0) goto L16
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r0.pin()
            goto L17
        L16:
            r0 = 0
        L17:
            r2.pinnedHandle = r0
        L19:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onReset() {
            r1 = this;
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r1.pinnedHandle
            if (r0 == 0) goto L7
            r0.release()
        L7:
            r0 = 0
            r1.pinnedHandle = r0
            return
    }

    public final void setFocus(boolean r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L10
            androidx.compose.ui.layout.PinnableContainer r1 = r2.retrievePinnableContainer()
            if (r1 == 0) goto Ld
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r1.pin()
        Ld:
            r2.pinnedHandle = r0
            goto L19
        L10:
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r1 = r2.pinnedHandle
            if (r1 == 0) goto L17
            r1.release()
        L17:
            r2.pinnedHandle = r0
        L19:
            r2.isFocused = r3
            return
    }
}
