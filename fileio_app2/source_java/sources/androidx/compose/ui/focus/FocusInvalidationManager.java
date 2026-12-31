package androidx.compose.ui.focus;
/* compiled from: FocusInvalidationManager.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000eJ%\u0010\u0013\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u0002H\u00150\t2\u0006\u0010\u0014\u001a\u0002H\u0015H\u0002¢\u0006\u0002\u0010\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/focus/FocusInvalidationManager;", "", "onRequestApplyChangesListener", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "invalidateOwnerFocusState", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "focusEventNodes", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "focusPropertiesNodes", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "focusTargetNodes", "Landroidx/compose/ui/focus/FocusTargetNode;", "focusTargetsWithInvalidatedFocusEvents", "hasPendingInvalidation", "", "invalidateNodes", "scheduleInvalidation", "node", "T", "(Landroidx/collection/MutableScatterSet;Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusInvalidationManager {
    public static final int $stable = 8;
    private final androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> focusEventNodes;
    private final androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> focusPropertiesNodes;
    private final androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> focusTargetNodes;
    private final androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> focusTargetsWithInvalidatedFocusEvents;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> invalidateOwnerFocusState;
    private final kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> onRequestApplyChangesListener;

    static {
            return
    }

    public FocusInvalidationManager(kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.onRequestApplyChangesListener = r1
            r0.invalidateOwnerFocusState = r2
            androidx.collection.MutableScatterSet r1 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r0.focusTargetNodes = r1
            androidx.collection.MutableScatterSet r1 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r0.focusEventNodes = r1
            androidx.collection.MutableScatterSet r1 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r0.focusPropertiesNodes = r1
            androidx.collection.MutableScatterSet r1 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r0.focusTargetsWithInvalidatedFocusEvents = r1
            return
    }

    public static final /* synthetic */ void access$invalidateNodes(androidx.compose.ui.focus.FocusInvalidationManager r0) {
            r0.invalidateNodes()
            return
    }

    private final void invalidateNodes() {
            r32 = this;
            r0 = r32
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r1 = r0.focusPropertiesNodes
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            java.lang.Object[] r2 = r1.elements
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            java.lang.String r4 = "visitChildren called on an unattached node"
            r10 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r15 = 8
            r14 = 1
            if (r3 < 0) goto L1cd
            r11 = 0
        L1c:
            r5 = r1[r11]
            long r8 = ~r5
            long r7 = r8 << r10
            long r7 = r7 & r5
            long r7 = r7 & r12
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 == 0) goto L1ba
            int r7 = r11 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = 0
        L2f:
            if (r8 >= r7) goto L1b4
            r22 = 255(0xff, double:1.26E-321)
            long r24 = r5 & r22
            r20 = 128(0x80, double:6.3E-322)
            int r9 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r9 >= 0) goto L1a2
            int r9 = r11 << 3
            int r9 = r9 + r8
            r9 = r2[r9]
            androidx.compose.ui.focus.FocusPropertiesModifierNode r9 = (androidx.compose.ui.focus.FocusPropertiesModifierNode) r9
            androidx.compose.ui.Modifier$Node r24 = r9.getNode()
            boolean r24 = r24.isAttached()
            if (r24 == 0) goto L19d
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            r19 = 1024(0x400, float:1.435E-42)
            int r24 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r19)
            androidx.compose.ui.Modifier$Node r25 = r9.getNode()
            r12 = r25
            r13 = 0
        L5b:
            if (r12 == 0) goto Ld8
            boolean r10 = r12 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r10 == 0) goto L6c
            androidx.compose.ui.focus.FocusTargetNode r12 = (androidx.compose.ui.focus.FocusTargetNode) r12
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r10 = r0.focusTargetNodes
            r10.add(r12)
        L68:
            r27 = r1
            goto Lcd
        L6c:
            int r10 = r12.getKindSet$ui_release()
            r10 = r10 & r24
            if (r10 == 0) goto L68
            boolean r10 = r12 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto L68
            r10 = r12
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r15 = 0
        L80:
            if (r10 == 0) goto Lc3
            int r26 = r10.getKindSet$ui_release()
            r26 = r26 & r24
            if (r26 == 0) goto Lb9
            int r15 = r15 + 1
            if (r15 != r14) goto L92
            r27 = r1
            r12 = r10
            goto Lbb
        L92:
            if (r13 != 0) goto La1
            androidx.compose.runtime.collection.MutableVector r13 = new androidx.compose.runtime.collection.MutableVector
            r27 = r1
            r14 = 16
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r14]
            r14 = 0
            r13.<init>(r1, r14)
            goto La3
        La1:
            r27 = r1
        La3:
            if (r12 == 0) goto Laf
            if (r13 == 0) goto Lae
            boolean r1 = r13.add(r12)
            java.lang.Boolean.valueOf(r1)
        Lae:
            r12 = 0
        Laf:
            if (r13 == 0) goto Lbb
            boolean r1 = r13.add(r10)
            java.lang.Boolean.valueOf(r1)
            goto Lbb
        Lb9:
            r27 = r1
        Lbb:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            r1 = r27
            r14 = 1
            goto L80
        Lc3:
            r27 = r1
            r1 = r14
            if (r15 != r1) goto Lcd
            r14 = r1
            r1 = r27
            r10 = 7
            goto Ld5
        Lcd:
            androidx.compose.ui.Modifier$Node r12 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r13)
            r1 = r27
            r10 = 7
            r14 = 1
        Ld5:
            r15 = 8
            goto L5b
        Ld8:
            r27 = r1
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L193
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r10]
            r10 = 0
            r1.<init>(r12, r10)
            androidx.compose.ui.Modifier$Node r10 = r9.getNode()
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            if (r10 != 0) goto L100
            androidx.compose.ui.Modifier$Node r9 = r9.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r9)
            goto L103
        L100:
            r1.add(r10)
        L103:
            boolean r9 = r1.isNotEmpty()
            if (r9 == 0) goto L19f
            int r9 = r1.getSize()
            r10 = 1
            int r9 = r9 - r10
            java.lang.Object r9 = r1.removeAt(r9)
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            int r10 = r9.getAggregateChildKindSet$ui_release()
            r10 = r10 & r24
            if (r10 != 0) goto L121
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r9)
            goto L103
        L121:
            if (r9 == 0) goto L103
            int r10 = r9.getKindSet$ui_release()
            r10 = r10 & r24
            if (r10 == 0) goto L18e
            r10 = 0
        L12c:
            if (r9 == 0) goto L103
            boolean r12 = r9 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r12 == 0) goto L13a
            androidx.compose.ui.focus.FocusTargetNode r9 = (androidx.compose.ui.focus.FocusTargetNode) r9
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r12 = r0.focusTargetNodes
            r12.add(r9)
            goto L189
        L13a:
            int r12 = r9.getKindSet$ui_release()
            r12 = r12 & r24
            if (r12 == 0) goto L189
            boolean r12 = r9 instanceof androidx.compose.ui.node.DelegatingNode
            if (r12 == 0) goto L189
            r12 = r9
            androidx.compose.ui.node.DelegatingNode r12 = (androidx.compose.ui.node.DelegatingNode) r12
            androidx.compose.ui.Modifier$Node r12 = r12.getDelegate$ui_release()
            r13 = 0
        L14e:
            if (r12 == 0) goto L185
            int r14 = r12.getKindSet$ui_release()
            r14 = r14 & r24
            if (r14 == 0) goto L180
            int r13 = r13 + 1
            r14 = 1
            if (r13 != r14) goto L15f
            r9 = r12
            goto L180
        L15f:
            if (r10 != 0) goto L16b
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            r14 = 16
            androidx.compose.ui.Modifier$Node[] r15 = new androidx.compose.ui.Modifier.Node[r14]
            r14 = 0
            r10.<init>(r15, r14)
        L16b:
            if (r9 == 0) goto L177
            if (r10 == 0) goto L176
            boolean r9 = r10.add(r9)
            java.lang.Boolean.valueOf(r9)
        L176:
            r9 = 0
        L177:
            if (r10 == 0) goto L180
            boolean r14 = r10.add(r12)
            java.lang.Boolean.valueOf(r14)
        L180:
            androidx.compose.ui.Modifier$Node r12 = r12.getChild$ui_release()
            goto L14e
        L185:
            r12 = 1
            if (r13 != r12) goto L189
            goto L12c
        L189:
            androidx.compose.ui.Modifier$Node r9 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto L12c
        L18e:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L121
        L193:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        L19d:
            r27 = r1
        L19f:
            r1 = 8
            goto L1a5
        L1a2:
            r27 = r1
            r1 = r15
        L1a5:
            long r5 = r5 >> r1
            int r8 = r8 + 1
            r15 = r1
            r1 = r27
            r10 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 1
            goto L2f
        L1b4:
            r27 = r1
            r1 = r15
            if (r7 != r1) goto L1cd
            goto L1bc
        L1ba:
            r27 = r1
        L1bc:
            if (r11 == r3) goto L1cd
            int r11 = r11 + 1
            r1 = r27
            r10 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 1
            r15 = 8
            goto L1c
        L1cd:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r1 = r0.focusPropertiesNodes
            r1.clear()
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r1 = r0.focusEventNodes
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            java.lang.Object[] r2 = r1.elements
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L438
            r14 = 0
        L1e0:
            r5 = r1[r14]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L428
            int r7 = r14 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r15 = 8 - r7
            r7 = 0
        L1fa:
            if (r7 >= r15) goto L41d
            r8 = 255(0xff, double:1.26E-321)
            long r10 = r5 & r8
            r8 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 >= 0) goto L40c
            int r8 = r14 << 3
            int r8 = r8 + r7
            r8 = r2[r8]
            androidx.compose.ui.focus.FocusEventModifierNode r8 = (androidx.compose.ui.focus.FocusEventModifierNode) r8
            androidx.compose.ui.Modifier$Node r9 = r8.getNode()
            boolean r9 = r9.isAttached()
            if (r9 != 0) goto L220
            androidx.compose.ui.focus.FocusStateImpl r9 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            androidx.compose.ui.focus.FocusState r9 = (androidx.compose.ui.focus.FocusState) r9
            r8.onFocusEvent(r9)
            goto L40c
        L220:
            r9 = r8
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            r10 = 1024(0x400, float:1.435E-42)
            int r11 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r10)
            androidx.compose.ui.Modifier$Node r12 = r9.getNode()
            r13 = 0
            r19 = 1
            r24 = 0
            r27 = 0
        L234:
            if (r12 == 0) goto L2de
            boolean r10 = r12 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r10 == 0) goto L256
            androidx.compose.ui.focus.FocusTargetNode r12 = (androidx.compose.ui.focus.FocusTargetNode) r12
            if (r24 == 0) goto L23f
            r13 = 1
        L23f:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r10 = r0.focusTargetNodes
            boolean r10 = r10.contains(r12)
            if (r10 == 0) goto L24e
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r10 = r0.focusTargetsWithInvalidatedFocusEvents
            r10.add(r12)
            r19 = 0
        L24e:
            r28 = r1
            r29 = r2
            r24 = r12
            goto L2d2
        L256:
            int r10 = r12.getKindSet$ui_release()
            r10 = r10 & r11
            if (r10 == 0) goto L2ca
            boolean r10 = r12 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto L2ca
            r10 = r12
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r28 = r1
            r1 = 0
        L26b:
            if (r10 == 0) goto L2bc
            int r29 = r10.getKindSet$ui_release()
            r29 = r29 & r11
            if (r29 == 0) goto L2af
            int r1 = r1 + 1
            r29 = r2
            r2 = 1
            if (r1 != r2) goto L27e
            r12 = r10
            goto L2b1
        L27e:
            if (r27 != 0) goto L28f
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r30 = r1
            r31 = r13
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r1]
            r1 = 0
            r2.<init>(r13, r1)
            goto L295
        L28f:
            r30 = r1
            r31 = r13
            r2 = r27
        L295:
            if (r12 == 0) goto L2a1
            if (r2 == 0) goto L2a0
            boolean r1 = r2.add(r12)
            java.lang.Boolean.valueOf(r1)
        L2a0:
            r12 = 0
        L2a1:
            if (r2 == 0) goto L2aa
            boolean r1 = r2.add(r10)
            java.lang.Boolean.valueOf(r1)
        L2aa:
            r27 = r2
            r1 = r30
            goto L2b3
        L2af:
            r29 = r2
        L2b1:
            r31 = r13
        L2b3:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            r2 = r29
            r13 = r31
            goto L26b
        L2bc:
            r29 = r2
            r31 = r13
            r2 = 1
            if (r1 != r2) goto L2d0
            r1 = r28
            r2 = r29
            r13 = r31
            goto L2da
        L2ca:
            r28 = r1
            r29 = r2
            r31 = r13
        L2d0:
            r13 = r31
        L2d2:
            androidx.compose.ui.Modifier$Node r12 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r27)
            r1 = r28
            r2 = r29
        L2da:
            r10 = 1024(0x400, float:1.435E-42)
            goto L234
        L2de:
            r28 = r1
            r29 = r2
            r31 = r13
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L402
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r2]
            r2 = 0
            r1.<init>(r10, r2)
            androidx.compose.ui.Modifier$Node r2 = r9.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            if (r2 != 0) goto L30a
            androidx.compose.ui.Modifier$Node r2 = r9.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r2)
            goto L30d
        L30a:
            r1.add(r2)
        L30d:
            r13 = r31
        L30f:
            boolean r2 = r1.isNotEmpty()
            if (r2 == 0) goto L3e7
            int r2 = r1.getSize()
            r9 = 1
            int r2 = r2 - r9
            java.lang.Object r2 = r1.removeAt(r2)
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r9 = r2.getAggregateChildKindSet$ui_release()
            r9 = r9 & r11
            if (r9 != 0) goto L333
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r2)
        L32b:
            r27 = r1
            r17 = r11
            r1 = 0
            r10 = 1
            goto L3e1
        L333:
            if (r2 == 0) goto L32b
            int r9 = r2.getKindSet$ui_release()
            r9 = r9 & r11
            if (r9 == 0) goto L3d3
            r9 = 0
        L33d:
            if (r2 == 0) goto L30f
            boolean r10 = r2 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r10 == 0) goto L361
            androidx.compose.ui.focus.FocusTargetNode r2 = (androidx.compose.ui.focus.FocusTargetNode) r2
            if (r24 == 0) goto L348
            r13 = 1
        L348:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r10 = r0.focusTargetNodes
            boolean r10 = r10.contains(r2)
            if (r10 == 0) goto L357
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r10 = r0.focusTargetsWithInvalidatedFocusEvents
            r10.add(r2)
            r19 = 0
        L357:
            r27 = r1
            r24 = r2
        L35b:
            r17 = r11
            r1 = 0
            r10 = 1
            goto L3c9
        L361:
            int r10 = r2.getKindSet$ui_release()
            r10 = r10 & r11
            if (r10 == 0) goto L3c6
            boolean r10 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto L3c6
            r10 = r2
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r12 = 0
        L374:
            if (r10 == 0) goto L3bd
            int r27 = r10.getKindSet$ui_release()
            r27 = r27 & r11
            if (r27 == 0) goto L3af
            int r12 = r12 + 1
            r27 = r1
            r1 = 1
            if (r12 != r1) goto L387
            r2 = r10
            goto L3b1
        L387:
            if (r9 != 0) goto L396
            androidx.compose.runtime.collection.MutableVector r9 = new androidx.compose.runtime.collection.MutableVector
            r17 = r11
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r1]
            r1 = 0
            r9.<init>(r11, r1)
            goto L399
        L396:
            r17 = r11
            r1 = 0
        L399:
            if (r2 == 0) goto L3a5
            if (r9 == 0) goto L3a4
            boolean r2 = r9.add(r2)
            java.lang.Boolean.valueOf(r2)
        L3a4:
            r2 = 0
        L3a5:
            if (r9 == 0) goto L3b4
            boolean r11 = r9.add(r10)
            java.lang.Boolean.valueOf(r11)
            goto L3b4
        L3af:
            r27 = r1
        L3b1:
            r17 = r11
            r1 = 0
        L3b4:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            r11 = r17
            r1 = r27
            goto L374
        L3bd:
            r27 = r1
            r17 = r11
            r1 = 0
            r10 = 1
            if (r12 != r10) goto L3c9
            goto L3cd
        L3c6:
            r27 = r1
            goto L35b
        L3c9:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r9)
        L3cd:
            r11 = r17
            r1 = r27
            goto L33d
        L3d3:
            r27 = r1
            r17 = r11
            r1 = 0
            r10 = 1
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            r1 = r27
            goto L333
        L3e1:
            r11 = r17
            r1 = r27
            goto L30f
        L3e7:
            r1 = 0
            r10 = 1
            if (r19 == 0) goto L412
            if (r13 == 0) goto L3f2
            androidx.compose.ui.focus.FocusState r2 = androidx.compose.ui.focus.FocusEventModifierNodeKt.getFocusState(r8)
            goto L3fe
        L3f2:
            if (r24 == 0) goto L3fa
            androidx.compose.ui.focus.FocusStateImpl r2 = r24.getFocusState()
            if (r2 != 0) goto L3fc
        L3fa:
            androidx.compose.ui.focus.FocusStateImpl r2 = androidx.compose.ui.focus.FocusStateImpl.Inactive
        L3fc:
            androidx.compose.ui.focus.FocusState r2 = (androidx.compose.ui.focus.FocusState) r2
        L3fe:
            r8.onFocusEvent(r2)
            goto L412
        L402:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        L40c:
            r28 = r1
            r29 = r2
            r1 = 0
            r10 = 1
        L412:
            r2 = 8
            long r5 = r5 >> r2
            int r7 = r7 + 1
            r1 = r28
            r2 = r29
            goto L1fa
        L41d:
            r28 = r1
            r29 = r2
            r1 = 0
            r2 = 8
            r10 = 1
            if (r15 != r2) goto L439
            goto L42e
        L428:
            r28 = r1
            r29 = r2
            r1 = 0
            r10 = 1
        L42e:
            if (r14 == r3) goto L439
            int r14 = r14 + 1
            r1 = r28
            r2 = r29
            goto L1e0
        L438:
            r1 = 0
        L439:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r2 = r0.focusEventNodes
            r2.clear()
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r2 = r0.focusTargetNodes
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.lang.Object[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L4b4
            r14 = r1
        L44c:
            r5 = r2[r14]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r10
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L4a8
            int r7 = r14 - r4
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r15 = 8 - r7
            r7 = r1
        L466:
            if (r7 >= r15) goto L49f
            r12 = 255(0xff, double:1.26E-321)
            long r16 = r5 & r12
            r18 = 128(0x80, double:6.3E-322)
            int r8 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r8 >= 0) goto L497
            int r8 = r14 << 3
            int r8 = r8 + r7
            r8 = r3[r8]
            androidx.compose.ui.focus.FocusTargetNode r8 = (androidx.compose.ui.focus.FocusTargetNode) r8
            boolean r16 = r8.isAttached()
            if (r16 == 0) goto L497
            androidx.compose.ui.focus.FocusStateImpl r1 = r8.getFocusState()
            r8.invalidateFocus$ui_release()
            androidx.compose.ui.focus.FocusStateImpl r9 = r8.getFocusState()
            if (r1 != r9) goto L494
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r1 = r0.focusTargetsWithInvalidatedFocusEvents
            boolean r1 = r1.contains(r8)
            if (r1 == 0) goto L497
        L494:
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r8)
        L497:
            r1 = 8
            long r5 = r5 >> r1
            int r7 = r7 + 1
            r1 = 0
            r9 = 7
            goto L466
        L49f:
            r1 = 8
            r12 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
            if (r15 != r1) goto L4b4
            goto L4ae
        L4a8:
            r1 = 8
            r12 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
        L4ae:
            if (r14 == r4) goto L4b4
            int r14 = r14 + 1
            r1 = 0
            goto L44c
        L4b4:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r1 = r0.focusTargetNodes
            r1.clear()
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r1 = r0.focusTargetsWithInvalidatedFocusEvents
            r1.clear()
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.invalidateOwnerFocusState
            r1.invoke()
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r1 = r0.focusPropertiesNodes
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4d0
            java.lang.String r1 = "Unprocessed FocusProperties nodes"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L4d0:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r1 = r0.focusEventNodes
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4dd
            java.lang.String r1 = "Unprocessed FocusEvent nodes"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L4dd:
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r1 = r0.focusTargetNodes
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4ea
            java.lang.String r1 = "Unprocessed FocusTarget nodes"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L4ea:
            return
    }

    private final <T> void scheduleInvalidation(androidx.collection.MutableScatterSet<T> r1, T r2) {
            r0 = this;
            boolean r1 = r1.add(r2)
            if (r1 == 0) goto L27
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r1 = r0.focusTargetNodes
            int r1 = r1.getSize()
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r2 = r0.focusEventNodes
            int r2 = r2.getSize()
            int r1 = r1 + r2
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r2 = r0.focusPropertiesNodes
            int r2 = r2.getSize()
            int r1 = r1 + r2
            r2 = 1
            if (r1 != r2) goto L27
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r1 = r0.onRequestApplyChangesListener
            androidx.compose.ui.focus.FocusInvalidationManager$scheduleInvalidation$1 r2 = new androidx.compose.ui.focus.FocusInvalidationManager$scheduleInvalidation$1
            r2.<init>(r0)
            r1.invoke(r2)
        L27:
            return
    }

    public final boolean hasPendingInvalidation() {
            r1 = this;
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r0 = r1.focusTargetNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto L1b
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r0 = r1.focusPropertiesNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto L1b
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r0 = r1.focusEventNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            return r0
    }

    public final void scheduleInvalidation(androidx.compose.ui.focus.FocusEventModifierNode r2) {
            r1 = this;
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusEventModifierNode> r0 = r1.focusEventNodes
            r1.scheduleInvalidation(r0, r2)
            return
    }

    public final void scheduleInvalidation(androidx.compose.ui.focus.FocusPropertiesModifierNode r2) {
            r1 = this;
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusPropertiesModifierNode> r0 = r1.focusPropertiesNodes
            r1.scheduleInvalidation(r0, r2)
            return
    }

    public final void scheduleInvalidation(androidx.compose.ui.focus.FocusTargetNode r2) {
            r1 = this;
            androidx.collection.MutableScatterSet<androidx.compose.ui.focus.FocusTargetNode> r0 = r1.focusTargetNodes
            r1.scheduleInvalidation(r0, r2)
            return
    }
}
