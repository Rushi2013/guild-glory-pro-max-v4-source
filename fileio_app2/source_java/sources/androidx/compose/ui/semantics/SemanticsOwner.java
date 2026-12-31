package androidx.compose.ui.semantics;
/* compiled from: SemanticsOwner.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsOwner;", "", "rootNode", "Landroidx/compose/ui/node/LayoutNode;", "outerSemanticsNode", "Landroidx/compose/ui/semantics/EmptySemanticsModifier;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/semantics/EmptySemanticsModifier;)V", "rootSemanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "getRootSemanticsNode", "()Landroidx/compose/ui/semantics/SemanticsNode;", "unmergedRootSemanticsNode", "getUnmergedRootSemanticsNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsOwner {
    public static final int $stable = 8;
    private final androidx.compose.ui.semantics.EmptySemanticsModifier outerSemanticsNode;
    private final androidx.compose.ui.node.LayoutNode rootNode;

    static {
            return
    }

    public SemanticsOwner(androidx.compose.ui.node.LayoutNode r1, androidx.compose.ui.semantics.EmptySemanticsModifier r2) {
            r0 = this;
            r0.<init>()
            r0.rootNode = r1
            r0.outerSemanticsNode = r2
            return
    }

    public final androidx.compose.ui.semantics.SemanticsNode getRootSemanticsNode() {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.rootNode
            r1 = 1
            androidx.compose.ui.semantics.SemanticsNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.SemanticsNode(r0, r1)
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsNode getUnmergedRootSemanticsNode() {
            r5 = this;
            androidx.compose.ui.semantics.EmptySemanticsModifier r0 = r5.outerSemanticsNode
            androidx.compose.ui.node.LayoutNode r1 = r5.rootNode
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r2.<init>()
            androidx.compose.ui.semantics.SemanticsNode r3 = new androidx.compose.ui.semantics.SemanticsNode
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            r4 = 0
            r3.<init>(r0, r4, r1, r2)
            return r3
    }
}
