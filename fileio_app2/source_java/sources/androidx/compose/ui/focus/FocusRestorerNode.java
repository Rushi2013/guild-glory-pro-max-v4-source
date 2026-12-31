package androidx.compose.ui.focus;
/* compiled from: FocusRestorer.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0015\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\bR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/focus/FocusRestorerNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "onRestoreFailed", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "(Lkotlin/jvm/functions/Function0;)V", "onEnter", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "getOnEnter$annotations", "()V", "onExit", "getOnRestoreFailed", "()Lkotlin/jvm/functions/Function0;", "setOnRestoreFailed", "pinnedHandle", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "applyFocusProperties", "", "focusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "onDetach", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusRestorerNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.focus.FocusPropertiesModifierNode, androidx.compose.ui.focus.FocusRequesterModifierNode {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> onEnter;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> onExit;
    private kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> onRestoreFailed;
    private androidx.compose.ui.layout.PinnableContainer.PinnedHandle pinnedHandle;

    static {
            return
    }

    public FocusRestorerNode(kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1) {
            r0 = this;
            r0.<init>()
            r0.onRestoreFailed = r1
            androidx.compose.ui.focus.FocusRestorerNode$onExit$1 r1 = new androidx.compose.ui.focus.FocusRestorerNode$onExit$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.onExit = r1
            androidx.compose.ui.focus.FocusRestorerNode$onEnter$1 r1 = new androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.onEnter = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.PinnableContainer.PinnedHandle access$getPinnedHandle$p(androidx.compose.ui.focus.FocusRestorerNode r0) {
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r0.pinnedHandle
            return r0
    }

    public static final /* synthetic */ void access$setPinnedHandle$p(androidx.compose.ui.focus.FocusRestorerNode r0, androidx.compose.ui.layout.PinnableContainer.PinnedHandle r1) {
            r0.pinnedHandle = r1
            return
    }

    private static /* synthetic */ void getOnEnter$annotations() {
            return
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(androidx.compose.ui.focus.FocusProperties r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r0 = r1.onEnter
            r2.setEnter(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r0 = r1.onExit
            r2.setExit(r0)
            return
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> getOnRestoreFailed() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r0 = r1.onRestoreFailed
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r1.pinnedHandle
            if (r0 == 0) goto L7
            r0.release()
        L7:
            r0 = 0
            r1.pinnedHandle = r0
            super.onDetach()
            return
    }

    public final void setOnRestoreFailed(kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1) {
            r0 = this;
            r0.onRestoreFailed = r1
            return
    }
}
