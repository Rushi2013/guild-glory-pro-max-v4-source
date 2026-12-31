package androidx.compose.ui.node;
/* compiled from: NodeChain.kt */
@kotlin.Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0005\u001a\u0018\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000\u001a \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002\u001a$\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\u0011*\u00020\u0012*\b\u0012\u0004\u0012\u0002H\u00110\u00132\u0006\u0010\u0014\u001a\u00020\u0012H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0015"}, d2 = {"ActionReplace", "", "ActionReuse", "ActionUpdate", "SentinelHead", "androidx/compose/ui/node/NodeChainKt$SentinelHead$1", "Landroidx/compose/ui/node/NodeChainKt$SentinelHead$1;", "actionForModifiers", "prev", "Landroidx/compose/ui/Modifier$Element;", "next", "fillVector", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier;", "result", "updateUnsafe", "", "T", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ModifierNodeElement;", "node", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NodeChainKt {
    private static final int ActionReplace = 0;
    private static final int ActionReuse = 2;
    private static final int ActionUpdate = 1;
    private static final androidx.compose.ui.node.NodeChainKt$SentinelHead$1 SentinelHead = null;

    static {
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = new androidx.compose.ui.node.NodeChainKt$SentinelHead$1
            r0.<init>()
            r1 = -1
            r0.setAggregateChildKindSet$ui_release(r1)
            androidx.compose.ui.node.NodeChainKt.SentinelHead = r0
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$fillVector(androidx.compose.ui.Modifier r0, androidx.compose.runtime.collection.MutableVector r1) {
            androidx.compose.runtime.collection.MutableVector r0 = fillVector(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.NodeChainKt$SentinelHead$1 access$getSentinelHead$p() {
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = androidx.compose.ui.node.NodeChainKt.SentinelHead
            return r0
    }

    public static final /* synthetic */ void access$updateUnsafe(androidx.compose.ui.node.ModifierNodeElement r0, androidx.compose.ui.Modifier.Node r1) {
            updateUnsafe(r0, r1)
            return
    }

    public static final int actionForModifiers(androidx.compose.ui.Modifier.Element r1, androidx.compose.ui.Modifier.Element r2) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L8
            r1 = 2
            goto L11
        L8:
            boolean r1 = androidx.compose.ui.Actual_jvmKt.areObjectsOfSameType(r1, r2)
            if (r1 == 0) goto L10
            r1 = 1
            goto L11
        L10:
            r1 = 0
        L11:
            return r1
    }

    private static final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> fillVector(androidx.compose.ui.Modifier r3, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r4) {
            int r0 = r4.getSize()
            r1 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier[] r0 = new androidx.compose.ui.Modifier[r0]
            r2 = 0
            r1.<init>(r0, r2)
            r1.add(r3)
            r3 = 0
        L16:
            boolean r0 = r1.isNotEmpty()
            if (r0 == 0) goto L54
            int r0 = r1.getSize()
            int r0 = r0 + (-1)
            java.lang.Object r0 = r1.removeAt(r0)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            boolean r2 = r0 instanceof androidx.compose.ui.CombinedModifier
            if (r2 == 0) goto L3d
            androidx.compose.ui.CombinedModifier r0 = (androidx.compose.ui.CombinedModifier) r0
            androidx.compose.ui.Modifier r2 = r0.getInner$ui_release()
            r1.add(r2)
            androidx.compose.ui.Modifier r0 = r0.getOuter$ui_release()
            r1.add(r0)
            goto L16
        L3d:
            boolean r2 = r0 instanceof androidx.compose.ui.Modifier.Element
            if (r2 == 0) goto L45
            r4.add(r0)
            goto L16
        L45:
            if (r3 != 0) goto L4e
            androidx.compose.ui.node.NodeChainKt$fillVector$1 r3 = new androidx.compose.ui.node.NodeChainKt$fillVector$1
            r3.<init>(r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        L4e:
            r2 = r3
            r0.all(r3)
            r3 = r2
            goto L16
        L54:
            return r4
    }

    private static final <T extends androidx.compose.ui.Modifier.Node> void updateUnsafe(androidx.compose.ui.node.ModifierNodeElement<T> r1, androidx.compose.ui.Modifier.Node r2) {
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r1.update(r2)
            return
    }
}
