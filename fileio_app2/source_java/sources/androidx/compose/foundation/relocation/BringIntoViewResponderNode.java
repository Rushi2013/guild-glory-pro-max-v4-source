package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewResponder.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001e2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u001eB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0017H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/TraversableNode;", "responder", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "(Landroidx/compose/foundation/relocation/BringIntoViewResponder;)V", "hasBeenPlaced", "", "getResponder", "()Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "setResponder", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "bringChildIntoView", "", "childCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "boundsProvider", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPlaced", "coordinates", "TraverseKey", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BringIntoViewResponderNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.foundation.relocation.BringIntoViewParent, androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.TraversableNode {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.relocation.BringIntoViewResponderNode.TraverseKey TraverseKey = null;
    private boolean hasBeenPlaced;
    private androidx.compose.foundation.relocation.BringIntoViewResponder responder;
    private final boolean shouldAutoInvalidate;

    /* compiled from: BringIntoViewResponder.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewResponderNode$TraverseKey;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TraverseKey {
        private TraverseKey() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ TraverseKey(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$TraverseKey r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$TraverseKey
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.relocation.BringIntoViewResponderNode.TraverseKey = r0
            r0 = 8
            androidx.compose.foundation.relocation.BringIntoViewResponderNode.$stable = r0
            return
    }

    public BringIntoViewResponderNode(androidx.compose.foundation.relocation.BringIntoViewResponder r1) {
            r0 = this;
            r0.<init>()
            r0.responder = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$bringChildIntoView$localRect(androidx.compose.foundation.relocation.BringIntoViewResponderNode r0, androidx.compose.ui.layout.LayoutCoordinates r1, kotlin.jvm.functions.Function0 r2) {
            androidx.compose.ui.geometry.Rect r0 = bringChildIntoView$localRect(r0, r1, r2)
            return r0
    }

    private static final androidx.compose.ui.geometry.Rect bringChildIntoView$localRect(androidx.compose.foundation.relocation.BringIntoViewResponderNode r2, androidx.compose.ui.layout.LayoutCoordinates r3, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r4) {
            boolean r0 = r2.isAttached()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r2.hasBeenPlaced
            if (r0 != 0) goto Ld
            return r1
        Ld:
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.layout.LayoutCoordinates r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r2)
            boolean r0 = r3.isAttached()
            if (r0 == 0) goto L1a
            goto L1b
        L1a:
            r3 = r1
        L1b:
            if (r3 != 0) goto L1e
            return r1
        L1e:
            java.lang.Object r4 = r4.invoke()
            androidx.compose.ui.geometry.Rect r4 = (androidx.compose.ui.geometry.Rect) r4
            if (r4 != 0) goto L27
            return r1
        L27:
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.foundation.relocation.BringIntoViewRequesterKt__BringIntoViewResponderKt.access$localRectOf(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewParent
    public java.lang.Object bringChildIntoView(androidx.compose.ui.layout.LayoutCoordinates r8, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$parentRect$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$parentRect$1
            r0.<init>(r7, r8, r9)
            r5 = r0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2 r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2
            r6 = 0
            r1 = r0
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r8 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r10)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L1f
            return r8
        L1f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final androidx.compose.foundation.relocation.BringIntoViewResponder getResponder() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponder r0 = r1.responder
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$TraverseKey r0 = androidx.compose.foundation.relocation.BringIntoViewResponderNode.TraverseKey
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r1 = 1
            r0.hasBeenPlaced = r1
            return
    }

    public final void setResponder(androidx.compose.foundation.relocation.BringIntoViewResponder r1) {
            r0 = this;
            r0.responder = r1
            return
    }
}
