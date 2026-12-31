package androidx.compose.ui.node;
/* compiled from: ObserverModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004*\u0002H\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"observeReads", "", "T", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "block", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier$Node;Lkotlin/jvm/functions/Function0;)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ObserverModifierNodeKt {
    public static final <T extends androidx.compose.ui.Modifier.Node & androidx.compose.ui.node.ObserverModifierNode> void observeReads(T r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            androidx.compose.ui.node.ObserverNodeOwnerScope r0 = r2.getOwnerScope$ui_release()
            if (r0 != 0) goto L11
            androidx.compose.ui.node.ObserverNodeOwnerScope r0 = new androidx.compose.ui.node.ObserverNodeOwnerScope
            r1 = r2
            androidx.compose.ui.node.ObserverModifierNode r1 = (androidx.compose.ui.node.ObserverModifierNode) r1
            r0.<init>(r1)
            r2.setOwnerScope$ui_release(r0)
        L11:
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.Owner r2 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r2)
            androidx.compose.ui.node.OwnerSnapshotObserver r2 = r2.getSnapshotObserver()
            androidx.compose.ui.node.OwnerScope r0 = (androidx.compose.ui.node.OwnerScope) r0
            androidx.compose.ui.node.ObserverNodeOwnerScope$Companion r1 = androidx.compose.ui.node.ObserverNodeOwnerScope.Companion
            kotlin.jvm.functions.Function1 r1 = r1.getOnObserveReadsChanged$ui_release()
            r2.observeReads$ui_release(r0, r1, r3)
            return
    }
}
