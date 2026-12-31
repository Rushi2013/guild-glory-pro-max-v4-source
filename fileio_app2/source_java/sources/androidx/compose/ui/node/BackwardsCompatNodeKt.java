package androidx.compose.ui.node;
/* compiled from: BackwardsCompatNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0001\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0005H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DetachedModifierLocalReadScope", "androidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1", "Landroidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1;", "onDrawCacheReadsChanged", "Lkotlin/Function1;", "Landroidx/compose/ui/node/BackwardsCompatNode;", "", "updateModifierLocalConsumer", "isChainUpdate", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackwardsCompatNodeKt {
    private static final androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 DetachedModifierLocalReadScope = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.BackwardsCompatNode, kotlin.Unit> onDrawCacheReadsChanged = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.BackwardsCompatNode, kotlin.Unit> updateModifierLocalConsumer = null;

    static {
            androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 r0 = new androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1
            r0.<init>()
            androidx.compose.ui.node.BackwardsCompatNodeKt.DetachedModifierLocalReadScope = r0
            androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1 r0 = androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.BackwardsCompatNodeKt.onDrawCacheReadsChanged = r0
            androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1 r0 = androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.BackwardsCompatNodeKt.updateModifierLocalConsumer = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 access$getDetachedModifierLocalReadScope$p() {
            androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 r0 = androidx.compose.ui.node.BackwardsCompatNodeKt.DetachedModifierLocalReadScope
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnDrawCacheReadsChanged$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.BackwardsCompatNode, kotlin.Unit> r0 = androidx.compose.ui.node.BackwardsCompatNodeKt.onDrawCacheReadsChanged
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getUpdateModifierLocalConsumer$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.BackwardsCompatNode, kotlin.Unit> r0 = androidx.compose.ui.node.BackwardsCompatNodeKt.updateModifierLocalConsumer
            return r0
    }

    public static final /* synthetic */ boolean access$isChainUpdate(androidx.compose.ui.node.BackwardsCompatNode r0) {
            boolean r0 = isChainUpdate(r0)
            return r0
    }

    private static final boolean isChainUpdate(androidx.compose.ui.node.BackwardsCompatNode r1) {
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
            androidx.compose.ui.node.NodeChain r1 = r1.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.ui.node.TailModifierNode r1 = (androidx.compose.ui.node.TailModifierNode) r1
            boolean r1 = r1.getAttachHasBeenRun()
            return r1
    }
}
