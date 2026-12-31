package androidx.compose.ui.node;
/* compiled from: NodeKind.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a \u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u001a \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a#\u0010\u001f\u001a\u00020\f*\u00020\u00012\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\rH\u0080\nø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a#\u0010#\u001a\u00020\u0001*\u00020\u00012\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\rH\u0080\fø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\f\u0010'\u001a\u00020\u0011*\u00020(H\u0002\u001a\f\u0010)\u001a\u00020\f*\u00020(H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u000b\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Inserted", "", "getInserted$annotations", "()V", "Removed", "getRemoved$annotations", "Updated", "getUpdated$annotations", "classToKindSetMap", "Landroidx/collection/MutableObjectIntMap;", "", "includeSelfInTraversal", "", "Landroidx/compose/ui/node/NodeKind;", "getIncludeSelfInTraversal-H91voCI", "(I)Z", "autoInvalidateInsertedNode", "", "node", "Landroidx/compose/ui/Modifier$Node;", "autoInvalidateNodeIncludingDelegates", "remainingSet", "phase", "autoInvalidateNodeSelf", "selfKindSet", "autoInvalidateRemovedNode", "autoInvalidateUpdatedNode", "calculateNodeKindSetFrom", "element", "Landroidx/compose/ui/Modifier$Element;", "calculateNodeKindSetFromIncludingDelegates", "contains", "value", "contains-64DMado", "(II)Z", "or", "other", "or-64DMado", "(II)I", "scheduleInvalidationOfAssociatedFocusTargets", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "specifiesCanFocusProperty", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NodeKindKt {
    private static final int Inserted = 1;
    private static final int Removed = 2;
    private static final int Updated = 0;
    private static final androidx.collection.MutableObjectIntMap<java.lang.Object> classToKindSetMap = null;

    static {
            androidx.collection.MutableObjectIntMap r0 = androidx.collection.ObjectIntMapKt.mutableObjectIntMapOf()
            androidx.compose.ui.node.NodeKindKt.classToKindSetMap = r0
            return
    }

    public static final void autoInvalidateInsertedNode(androidx.compose.ui.Modifier.Node r2) {
            boolean r0 = r2.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "autoInvalidateInsertedNode called on unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r0 = -1
            r1 = 1
            autoInvalidateNodeIncludingDelegates(r2, r0, r1)
            return
    }

    public static final void autoInvalidateNodeIncludingDelegates(androidx.compose.ui.Modifier.Node r2, int r3, int r4) {
            boolean r0 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r0 == 0) goto L23
            r0 = r2
            androidx.compose.ui.node.DelegatingNode r0 = (androidx.compose.ui.node.DelegatingNode) r0
            int r1 = r0.getSelfKindSet$ui_release()
            r1 = r1 & r3
            autoInvalidateNodeSelf(r2, r1, r4)
            int r2 = r0.getSelfKindSet$ui_release()
            int r2 = ~r2
            r2 = r2 & r3
            androidx.compose.ui.Modifier$Node r3 = r0.getDelegate$ui_release()
        L19:
            if (r3 == 0) goto L2b
            autoInvalidateNodeIncludingDelegates(r3, r2, r4)
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L19
        L23:
            int r0 = r2.getKindSet$ui_release()
            r3 = r3 & r0
            autoInvalidateNodeSelf(r2, r3, r4)
        L2b:
            return
    }

    private static final void autoInvalidateNodeSelf(androidx.compose.ui.Modifier.Node r3, int r4, int r5) {
            if (r5 != 0) goto L9
            boolean r0 = r3.getShouldAutoInvalidate()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r1 = r1 & r4
            if (r1 == 0) goto L2b
            boolean r1 = r3 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r1 == 0) goto L2b
            r1 = r3
            androidx.compose.ui.node.LayoutModifierNode r1 = (androidx.compose.ui.node.LayoutModifierNode) r1
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r1)
            if (r5 != r0) goto L2b
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.node.NodeCoordinator r1 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r1, r2)
            r1.onRelease()
        L2b:
            r1 = 128(0x80, float:1.8E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto L44
            boolean r1 = r3 instanceof androidx.compose.ui.node.LayoutAwareModifierNode
            if (r1 == 0) goto L44
            if (r5 == r0) goto L44
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
            r1.invalidateMeasurements$ui_release()
        L44:
            r1 = 256(0x100, float:3.59E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto L5d
            boolean r1 = r3 instanceof androidx.compose.ui.node.GlobalPositionAwareModifierNode
            if (r1 == 0) goto L5d
            if (r5 == r0) goto L5d
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
            r1.invalidateOnPositioned$ui_release()
        L5d:
            r1 = 4
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto L6f
            boolean r1 = r3 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r1 == 0) goto L6f
            r1 = r3
            androidx.compose.ui.node.DrawModifierNode r1 = (androidx.compose.ui.node.DrawModifierNode) r1
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
        L6f:
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto L82
            boolean r1 = r3 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r1 == 0) goto L82
            r1 = r3
            androidx.compose.ui.node.SemanticsModifierNode r1 = (androidx.compose.ui.node.SemanticsModifierNode) r1
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r1)
        L82:
            r1 = 64
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto L95
            boolean r1 = r3 instanceof androidx.compose.ui.node.ParentDataModifierNode
            if (r1 == 0) goto L95
            r1 = r3
            androidx.compose.ui.node.ParentDataModifierNode r1 = (androidx.compose.ui.node.ParentDataModifierNode) r1
            androidx.compose.ui.node.ParentDataModifierNodeKt.invalidateParentData(r1)
        L95:
            r1 = 1024(0x400, float:1.435E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto Laa
            boolean r1 = r3 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r1 == 0) goto Laa
            if (r5 == r0) goto Laa
            r1 = r3
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            androidx.compose.ui.focus.FocusTargetNodeKt.invalidateFocusTarget(r1)
        Laa:
            r1 = 2048(0x800, float:2.87E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r1 = r1 & r4
            if (r1 == 0) goto Lc9
            boolean r1 = r3 instanceof androidx.compose.ui.focus.FocusPropertiesModifierNode
            if (r1 == 0) goto Lc9
            r1 = r3
            androidx.compose.ui.focus.FocusPropertiesModifierNode r1 = (androidx.compose.ui.focus.FocusPropertiesModifierNode) r1
            boolean r2 = specifiesCanFocusProperty(r1)
            if (r2 == 0) goto Lc9
            if (r5 != r0) goto Lc6
            scheduleInvalidationOfAssociatedFocusTargets(r1)
            goto Lc9
        Lc6:
            androidx.compose.ui.focus.FocusPropertiesModifierNodeKt.invalidateFocusProperties(r1)
        Lc9:
            r5 = 4096(0x1000, float:5.74E-42)
            int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            r4 = r4 & r5
            if (r4 == 0) goto Ldb
            boolean r4 = r3 instanceof androidx.compose.ui.focus.FocusEventModifierNode
            if (r4 == 0) goto Ldb
            androidx.compose.ui.focus.FocusEventModifierNode r3 = (androidx.compose.ui.focus.FocusEventModifierNode) r3
            androidx.compose.ui.focus.FocusEventModifierNodeKt.invalidateFocusEvent(r3)
        Ldb:
            return
    }

    public static final void autoInvalidateRemovedNode(androidx.compose.ui.Modifier.Node r2) {
            boolean r0 = r2.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "autoInvalidateRemovedNode called on unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r0 = -1
            r1 = 2
            autoInvalidateNodeIncludingDelegates(r2, r0, r1)
            return
    }

    public static final void autoInvalidateUpdatedNode(androidx.compose.ui.Modifier.Node r2) {
            boolean r0 = r2.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "autoInvalidateUpdatedNode called on unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r0 = -1
            r1 = 0
            autoInvalidateNodeIncludingDelegates(r2, r0, r1)
            return
    }

    public static final int calculateNodeKindSetFrom(androidx.compose.ui.Modifier.Element r2) {
            r0 = 1
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            boolean r1 = r2 instanceof androidx.compose.ui.layout.LayoutModifier
            if (r1 == 0) goto Lf
            r1 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        Lf:
            boolean r1 = r2 instanceof androidx.compose.ui.draw.DrawModifier
            if (r1 == 0) goto L19
            r1 = 4
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L19:
            boolean r1 = r2 instanceof androidx.compose.ui.semantics.SemanticsModifier
            if (r1 == 0) goto L24
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L24:
            boolean r1 = r2 instanceof androidx.compose.ui.input.pointer.PointerInputModifier
            if (r1 == 0) goto L2f
            r1 = 16
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L2f:
            boolean r1 = r2 instanceof androidx.compose.ui.modifier.ModifierLocalConsumer
            if (r1 != 0) goto L37
            boolean r1 = r2 instanceof androidx.compose.ui.modifier.ModifierLocalProvider
            if (r1 == 0) goto L3e
        L37:
            r1 = 32
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L3e:
            boolean r1 = r2 instanceof androidx.compose.ui.focus.FocusEventModifier
            if (r1 == 0) goto L49
            r1 = 4096(0x1000, float:5.74E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L49:
            boolean r1 = r2 instanceof androidx.compose.ui.focus.FocusOrderModifier
            if (r1 == 0) goto L54
            r1 = 2048(0x800, float:2.87E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L54:
            boolean r1 = r2 instanceof androidx.compose.ui.layout.OnGloballyPositionedModifier
            if (r1 == 0) goto L5f
            r1 = 256(0x100, float:3.59E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L5f:
            boolean r1 = r2 instanceof androidx.compose.ui.layout.ParentDataModifier
            if (r1 == 0) goto L6a
            r1 = 64
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r0 = r0 | r1
        L6a:
            boolean r1 = r2 instanceof androidx.compose.ui.layout.OnPlacedModifier
            if (r1 != 0) goto L72
            boolean r2 = r2 instanceof androidx.compose.ui.layout.OnRemeasuredModifier
            if (r2 == 0) goto L79
        L72:
            r2 = 128(0x80, float:1.8E-43)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            r0 = r0 | r2
        L79:
            return r0
    }

    public static final int calculateNodeKindSetFrom(androidx.compose.ui.Modifier.Node r4) {
            int r0 = r4.getKindSet$ui_release()
            if (r0 == 0) goto Lb
            int r4 = r4.getKindSet$ui_release()
            return r4
        Lb:
            androidx.collection.MutableObjectIntMap<java.lang.Object> r0 = androidx.compose.ui.node.NodeKindKt.classToKindSetMap
            java.lang.Object r1 = androidx.compose.ui.Actual_jvmKt.classKeyForObject(r4)
            int r2 = r0.findKeyIndex(r1)
            if (r2 < 0) goto L1d
            int[] r4 = r0.values
            r4 = r4[r2]
            goto Le1
        L1d:
            r2 = 1
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            boolean r3 = r4 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r3 == 0) goto L2c
            r3 = 2
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L2c:
            boolean r3 = r4 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r3 == 0) goto L36
            r3 = 4
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L36:
            boolean r3 = r4 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r3 == 0) goto L41
            r3 = 8
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L41:
            boolean r3 = r4 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r3 == 0) goto L4c
            r3 = 16
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L4c:
            boolean r3 = r4 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r3 == 0) goto L57
            r3 = 32
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L57:
            boolean r3 = r4 instanceof androidx.compose.ui.node.ParentDataModifierNode
            if (r3 == 0) goto L62
            r3 = 64
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L62:
            boolean r3 = r4 instanceof androidx.compose.ui.node.LayoutAwareModifierNode
            if (r3 == 0) goto L6d
            r3 = 128(0x80, float:1.8E-43)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L6d:
            boolean r3 = r4 instanceof androidx.compose.ui.node.GlobalPositionAwareModifierNode
            if (r3 == 0) goto L78
            r3 = 256(0x100, float:3.59E-43)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L78:
            boolean r3 = r4 instanceof androidx.compose.ui.layout.ApproachLayoutModifierNode
            if (r3 == 0) goto L83
            r3 = 512(0x200, float:7.17E-43)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L83:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r3 == 0) goto L8e
            r3 = 1024(0x400, float:1.435E-42)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L8e:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusPropertiesModifierNode
            if (r3 == 0) goto L99
            r3 = 2048(0x800, float:2.87E-42)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        L99:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusEventModifierNode
            if (r3 == 0) goto La4
            r3 = 4096(0x1000, float:5.74E-42)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        La4:
            boolean r3 = r4 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r3 == 0) goto Laf
            r3 = 8192(0x2000, float:1.148E-41)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        Laf:
            boolean r3 = r4 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r3 == 0) goto Lba
            r3 = 16384(0x4000, float:2.2959E-41)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        Lba:
            boolean r3 = r4 instanceof androidx.compose.ui.node.CompositionLocalConsumerModifierNode
            if (r3 == 0) goto Lc6
            r3 = 32768(0x8000, float:4.5918E-41)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        Lc6:
            boolean r3 = r4 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r3 == 0) goto Ld1
            r3 = 131072(0x20000, float:1.83671E-40)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r3
        Ld1:
            boolean r4 = r4 instanceof androidx.compose.ui.node.TraversableNode
            if (r4 == 0) goto Ldd
            r4 = 262144(0x40000, float:3.67342E-40)
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            r4 = r4 | r2
            goto Lde
        Ldd:
            r4 = r2
        Lde:
            r0.set(r1, r4)
        Le1:
            return r4
    }

    public static final int calculateNodeKindSetFromIncludingDelegates(androidx.compose.ui.Modifier.Node r2) {
            boolean r0 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r0 == 0) goto L1a
            androidx.compose.ui.node.DelegatingNode r2 = (androidx.compose.ui.node.DelegatingNode) r2
            int r0 = r2.getSelfKindSet$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getDelegate$ui_release()
        Le:
            if (r2 == 0) goto L1e
            int r1 = calculateNodeKindSetFromIncludingDelegates(r2)
            r0 = r0 | r1
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto Le
        L1a:
            int r0 = calculateNodeKindSetFrom(r2)
        L1e:
            return r0
    }

    /* renamed from: contains-64DMado  reason: not valid java name */
    public static final boolean m5418contains64DMado(int r0, int r1) {
            r0 = r0 & r1
            if (r0 == 0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    /* renamed from: getIncludeSelfInTraversal-H91voCI  reason: not valid java name */
    public static final boolean m5419getIncludeSelfInTraversalH91voCI(int r1) {
            r0 = 128(0x80, float:1.8E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r1 = r1 & r0
            if (r1 == 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    private static /* synthetic */ void getInserted$annotations() {
            return
    }

    private static /* synthetic */ void getRemoved$annotations() {
            return
    }

    private static /* synthetic */ void getUpdated$annotations() {
            return
    }

    /* renamed from: or-64DMado  reason: not valid java name */
    public static final int m5420or64DMado(int r0, int r1) {
            r0 = r0 | r1
            return r0
    }

    private static final void scheduleInvalidationOfAssociatedFocusTargets(androidx.compose.ui.focus.FocusPropertiesModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lb0
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L2e
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L31
        L2e:
            r1.add(r3)
        L31:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto Laf
            int r10 = r1.getSize()
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r5 = r10.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 != 0) goto L4e
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L31
        L4e:
            if (r10 == 0) goto L31
            int r5 = r10.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Laa
            r5 = 0
            r6 = r5
        L59:
            if (r10 == 0) goto L31
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L65
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            androidx.compose.ui.focus.FocusTargetNodeKt.invalidateFocusTarget(r10)
            goto La5
        L65:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto La5
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto La5
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r4
        L78:
            if (r7 == 0) goto La2
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L9d
            int r8 = r8 + 1
            if (r8 != r3) goto L87
            r10 = r7
            goto L9d
        L87:
            if (r6 != 0) goto L90
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r2]
            r6.<init>(r9, r4)
        L90:
            if (r10 == 0) goto L98
            if (r6 == 0) goto L97
            r6.add(r10)
        L97:
            r10 = r5
        L98:
            if (r6 == 0) goto L9d
            r6.add(r7)
        L9d:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L78
        La2:
            if (r8 != r3) goto La5
            goto L59
        La5:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L59
        Laa:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L4e
        Laf:
            return
        Lb0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    private static final boolean specifiesCanFocusProperty(androidx.compose.ui.focus.FocusPropertiesModifierNode r1) {
            androidx.compose.ui.node.CanFocusChecker r0 = androidx.compose.ui.node.CanFocusChecker.INSTANCE
            r0.reset()
            androidx.compose.ui.node.CanFocusChecker r0 = androidx.compose.ui.node.CanFocusChecker.INSTANCE
            androidx.compose.ui.focus.FocusProperties r0 = (androidx.compose.ui.focus.FocusProperties) r0
            r1.applyFocusProperties(r0)
            androidx.compose.ui.node.CanFocusChecker r1 = androidx.compose.ui.node.CanFocusChecker.INSTANCE
            boolean r1 = r1.isCanFocusSet()
            return r1
    }
}
