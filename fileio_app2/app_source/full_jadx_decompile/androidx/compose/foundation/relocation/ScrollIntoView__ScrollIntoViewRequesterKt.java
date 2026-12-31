package androidx.compose.foundation.relocation;
/* compiled from: ScrollIntoViewRequester.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"scrollIntoView", "", "Landroidx/compose/ui/node/DelegatableNode;", "rect", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/foundation/relocation/ScrollIntoView")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class ScrollIntoView__ScrollIntoViewRequesterKt {
    public static final java.lang.Object scrollIntoView(androidx.compose.ui.node.DelegatableNode r2, androidx.compose.ui.geometry.Rect r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            androidx.compose.ui.Modifier$Node r0 = r2.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Ld
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        Ld:
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r2)
            androidx.compose.foundation.relocation.BringIntoViewParent r2 = androidx.compose.foundation.relocation.BringIntoViewRequesterKt.findBringIntoViewParent(r2)
            if (r2 != 0) goto L1a
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L1a:
            androidx.compose.foundation.relocation.ScrollIntoView__ScrollIntoViewRequesterKt$scrollIntoView$2 r1 = new androidx.compose.foundation.relocation.ScrollIntoView__ScrollIntoViewRequesterKt$scrollIntoView$2
            r1.<init>(r3, r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r2 = r2.bringChildIntoView(r0, r1, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L2c
            return r2
        L2c:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static /* synthetic */ java.lang.Object scrollIntoView$default(androidx.compose.ui.node.DelegatableNode r0, androidx.compose.ui.geometry.Rect r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = androidx.compose.foundation.relocation.ScrollIntoView.scrollIntoView(r0, r1, r2)
            return r0
    }
}
