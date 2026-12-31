package androidx.compose.ui.focus;
/* compiled from: BeyondBoundsLayout.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0006¢\u0006\u0002\b\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"searchBeyondBounds", "T", "Landroidx/compose/ui/focus/FocusTargetNode;", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "searchBeyondBounds--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BeyondBoundsLayoutKt {
    /* renamed from: searchBeyondBounds--OM-vw8  reason: not valid java name */
    public static final <T> T m3507searchBeyondBoundsOMvw8(androidx.compose.ui.focus.FocusTargetNode r11, int r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope, ? extends T> r13) {
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 1024(0x400, float:1.435E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L144
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L1f:
            r3 = 0
            if (r0 == 0) goto La7
            androidx.compose.ui.node.NodeChain r4 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r4 = r4.getHead$ui_release()
            int r4 = r4.getAggregateChildKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto L92
        L31:
            if (r2 == 0) goto L92
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto L8d
            r4 = r2
            r5 = r3
        L3c:
            if (r4 == 0) goto L8d
            boolean r6 = r4 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r6 == 0) goto L44
            goto La8
        L44:
            int r6 = r4.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto L88
            boolean r6 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L88
            r6 = r4
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L58:
            r9 = 1
            if (r6 == 0) goto L85
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L80
            int r8 = r8 + 1
            if (r8 != r9) goto L68
            r4 = r6
            goto L80
        L68:
            if (r5 != 0) goto L73
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L73:
            if (r4 == 0) goto L7b
            if (r5 == 0) goto L7a
            r5.add(r4)
        L7a:
            r4 = r3
        L7b:
            if (r5 == 0) goto L80
            r5.add(r6)
        L80:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L58
        L85:
            if (r8 != r9) goto L88
            goto L3c
        L88:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L3c
        L8d:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L31
        L92:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto La4
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto La4
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L1f
        La4:
            r2 = r3
            goto L1f
        La7:
            r4 = r3
        La8:
            androidx.compose.ui.focus.FocusTargetNode r4 = (androidx.compose.ui.focus.FocusTargetNode) r4
            if (r4 == 0) goto Lbb
            androidx.compose.ui.layout.BeyondBoundsLayout r0 = r4.getBeyondBoundsLayoutParent()
            androidx.compose.ui.layout.BeyondBoundsLayout r1 = r11.getBeyondBoundsLayoutParent()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lbb
            return r3
        Lbb:
            androidx.compose.ui.layout.BeyondBoundsLayout r11 = r11.getBeyondBoundsLayoutParent()
            if (r11 == 0) goto L143
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r0 == 0) goto Ld4
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5159getAbovehoxUOeE()
            goto L132
        Ld4:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r0 == 0) goto Le7
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5162getBelowhoxUOeE()
            goto L132
        Le7:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r0 == 0) goto Lfa
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5163getLefthoxUOeE()
            goto L132
        Lfa:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r0 == 0) goto L10d
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5164getRighthoxUOeE()
            goto L132
        L10d:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r0 == 0) goto L120
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5160getAfterhoxUOeE()
            goto L132
        L120:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r12 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r12, r0)
            if (r12 == 0) goto L137
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r12 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r12 = r12.m5161getBeforehoxUOeE()
        L132:
            java.lang.Object r3 = r11.mo834layouto7g1Pn8(r12, r13)
            goto L143
        L137:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Unsupported direction for beyond bounds layout"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L143:
            return r3
        L144:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitAncestors called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }
}
