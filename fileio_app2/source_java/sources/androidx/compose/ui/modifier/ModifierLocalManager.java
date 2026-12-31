package androidx.compose.ui.modifier;
/* compiled from: ModifierLocalManager.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tJ\u0006\u0010\u0015\u001a\u00020\u0012J*\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00172\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tJ\u0006\u0010\u001b\u001a\u00020\u0012J\u001a\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalManager;", "", "owner", "Landroidx/compose/ui/node/Owner;", "(Landroidx/compose/ui/node/Owner;)V", "inserted", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/BackwardsCompatNode;", "insertedLocal", "Landroidx/compose/ui/modifier/ModifierLocal;", "invalidated", "", "getOwner", "()Landroidx/compose/ui/node/Owner;", "removed", "Landroidx/compose/ui/node/LayoutNode;", "removedLocal", "insertedProvider", "", "node", "key", "invalidate", "invalidateConsumersOfNodeForKey", "Landroidx/compose/ui/Modifier$Node;", "set", "", "removedProvider", "triggerUpdates", "updatedProvider", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModifierLocalManager {
    public static final int $stable = 8;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.BackwardsCompatNode> inserted;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> insertedLocal;
    private boolean invalidated;
    private final androidx.compose.ui.node.Owner owner;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> removed;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> removedLocal;

    static {
            return
    }

    public ModifierLocalManager(androidx.compose.ui.node.Owner r4) {
            r3 = this;
            r3.<init>()
            r3.owner = r4
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            androidx.compose.ui.node.BackwardsCompatNode[] r1 = new androidx.compose.ui.node.BackwardsCompatNode[r0]
            r2 = 0
            r4.<init>(r1, r2)
            r3.inserted = r4
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.modifier.ModifierLocal[] r1 = new androidx.compose.ui.modifier.ModifierLocal[r0]
            r4.<init>(r1, r2)
            r3.insertedLocal = r4
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.node.LayoutNode[] r1 = new androidx.compose.ui.node.LayoutNode[r0]
            r4.<init>(r1, r2)
            r3.removed = r4
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.modifier.ModifierLocal[] r0 = new androidx.compose.ui.modifier.ModifierLocal[r0]
            r4.<init>(r0, r2)
            r3.removedLocal = r4
            return
    }

    private final void invalidateConsumersOfNodeForKey(androidx.compose.ui.Modifier.Node r13, androidx.compose.ui.modifier.ModifierLocal<?> r14, java.util.Set<androidx.compose.ui.node.BackwardsCompatNode> r15) {
            r12 = this;
            androidx.compose.ui.node.DelegatableNode r13 = (androidx.compose.ui.node.DelegatableNode) r13
            r0 = 32
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r13.getNode()
            boolean r1 = r1.isAttached()
            if (r1 != 0) goto L18
            java.lang.String r1 = "visitSubtreeIf called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L18:
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r13.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L34
            androidx.compose.ui.Modifier$Node r13 = r13.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r13)
            goto L37
        L34:
            r1.add(r3)
        L37:
            boolean r13 = r1.isNotEmpty()
            if (r13 == 0) goto Ldc
            int r13 = r1.getSize()
            r3 = 1
            int r13 = r13 - r3
            java.lang.Object r13 = r1.removeAt(r13)
            androidx.compose.ui.Modifier$Node r13 = (androidx.compose.ui.Modifier.Node) r13
            int r5 = r13.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Ld7
            r5 = r13
        L51:
            if (r5 == 0) goto Ld7
            int r6 = r5.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto Ld1
            r6 = 0
            r7 = r5
            r8 = r6
        L5d:
            if (r7 == 0) goto Ld1
            boolean r9 = r7 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r9 == 0) goto L8c
            androidx.compose.ui.modifier.ModifierLocalModifierNode r7 = (androidx.compose.ui.modifier.ModifierLocalModifierNode) r7
            boolean r9 = r7 instanceof androidx.compose.ui.node.BackwardsCompatNode
            if (r9 == 0) goto L81
            r9 = r7
            androidx.compose.ui.node.BackwardsCompatNode r9 = (androidx.compose.ui.node.BackwardsCompatNode) r9
            androidx.compose.ui.Modifier$Element r10 = r9.getElement()
            boolean r10 = r10 instanceof androidx.compose.ui.modifier.ModifierLocalConsumer
            if (r10 == 0) goto L81
            java.util.HashSet r9 = r9.getReadValues()
            boolean r9 = r9.contains(r14)
            if (r9 == 0) goto L81
            r15.add(r7)
        L81:
            androidx.compose.ui.modifier.ModifierLocalMap r7 = r7.getProvidedValues()
            boolean r7 = r7.contains$ui_release(r14)
            if (r7 == 0) goto Lcc
            goto L37
        L8c:
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lcc
            boolean r9 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto Lcc
            r9 = r7
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r4
        L9f:
            if (r9 == 0) goto Lc9
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto Lc4
            int r10 = r10 + 1
            if (r10 != r3) goto Lae
            r7 = r9
            goto Lc4
        Lae:
            if (r8 != 0) goto Lb7
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r2]
            r8.<init>(r11, r4)
        Lb7:
            if (r7 == 0) goto Lbf
            if (r8 == 0) goto Lbe
            r8.add(r7)
        Lbe:
            r7 = r6
        Lbf:
            if (r8 == 0) goto Lc4
            r8.add(r9)
        Lc4:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L9f
        Lc9:
            if (r10 != r3) goto Lcc
            goto L5d
        Lcc:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L5d
        Ld1:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L51
        Ld7:
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r13)
            goto L37
        Ldc:
            return
    }

    public final androidx.compose.ui.node.Owner getOwner() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            return r0
    }

    public final void insertedProvider(androidx.compose.ui.node.BackwardsCompatNode r2, androidx.compose.ui.modifier.ModifierLocal<?> r3) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.BackwardsCompatNode> r0 = r1.inserted
            r0.add(r2)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r2 = r1.insertedLocal
            r2.add(r3)
            r1.invalidate()
            return
    }

    public final void invalidate() {
            r2 = this;
            boolean r0 = r2.invalidated
            if (r0 != 0) goto L13
            r0 = 1
            r2.invalidated = r0
            androidx.compose.ui.node.Owner r0 = r2.owner
            androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1 r1 = new androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.registerOnEndApplyChangesListener(r1)
        L13:
            return
    }

    public final void removedProvider(androidx.compose.ui.node.BackwardsCompatNode r2, androidx.compose.ui.modifier.ModifierLocal<?> r3) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.removed
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
            r0.add(r2)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r2 = r1.removedLocal
            r2.add(r3)
            r1.invalidate()
            return
    }

    public final void triggerUpdates() {
            r8 = this;
            r0 = 0
            r8.invalidated = r0
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r2 = r8.removed
            int r3 = r2.getSize()
            if (r3 <= 0) goto L43
            java.lang.Object[] r2 = r2.getContent()
            r4 = r0
        L15:
            r5 = r2[r4]
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.ui.node.LayoutNode) r5
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r6 = r8.removedLocal
            java.lang.Object[] r6 = r6.getContent()
            r6 = r6[r4]
            androidx.compose.ui.modifier.ModifierLocal r6 = (androidx.compose.ui.modifier.ModifierLocal) r6
            androidx.compose.ui.node.NodeChain r7 = r5.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r7 = r7.getHead$ui_release()
            boolean r7 = r7.isAttached()
            if (r7 == 0) goto L3f
            androidx.compose.ui.node.NodeChain r5 = r5.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r5 = r5.getHead$ui_release()
            r7 = r1
            java.util.Set r7 = (java.util.Set) r7
            r8.invalidateConsumersOfNodeForKey(r5, r6, r7)
        L3f:
            int r4 = r4 + 1
            if (r4 < r3) goto L15
        L43:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r2 = r8.removed
            r2.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r2 = r8.removedLocal
            r2.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.BackwardsCompatNode> r2 = r8.inserted
            int r3 = r2.getSize()
            if (r3 <= 0) goto L79
            java.lang.Object[] r2 = r2.getContent()
        L59:
            r4 = r2[r0]
            androidx.compose.ui.node.BackwardsCompatNode r4 = (androidx.compose.ui.node.BackwardsCompatNode) r4
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r5 = r8.insertedLocal
            java.lang.Object[] r5 = r5.getContent()
            r5 = r5[r0]
            androidx.compose.ui.modifier.ModifierLocal r5 = (androidx.compose.ui.modifier.ModifierLocal) r5
            boolean r6 = r4.isAttached()
            if (r6 == 0) goto L75
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            r6 = r1
            java.util.Set r6 = (java.util.Set) r6
            r8.invalidateConsumersOfNodeForKey(r4, r5, r6)
        L75:
            int r0 = r0 + 1
            if (r0 < r3) goto L59
        L79:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.BackwardsCompatNode> r0 = r8.inserted
            r0.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r0 = r8.insertedLocal
            r0.clear()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r0 = r1.iterator()
        L89:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L99
            java.lang.Object r1 = r0.next()
            androidx.compose.ui.node.BackwardsCompatNode r1 = (androidx.compose.ui.node.BackwardsCompatNode) r1
            r1.updateModifierLocalConsumer()
            goto L89
        L99:
            return
    }

    public final void updatedProvider(androidx.compose.ui.node.BackwardsCompatNode r2, androidx.compose.ui.modifier.ModifierLocal<?> r3) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.BackwardsCompatNode> r0 = r1.inserted
            r0.add(r2)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.modifier.ModifierLocal<?>> r2 = r1.insertedLocal
            r2.add(r3)
            r1.invalidate()
            return
    }
}
