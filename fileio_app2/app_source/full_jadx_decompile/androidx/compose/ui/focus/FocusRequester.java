package androidx.compose.ui.focus;
/* compiled from: FocusRequester.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u001d\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\fH\u0083\bJ!\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\fH\u0000¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0011J\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\tH\u0007J\b\u0010\u0016\u001a\u00020\tH\u0007R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester;", "", "()V", "focusRequesterNodes", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "getFocusRequesterNodes$ui_release", "()Landroidx/compose/runtime/collection/MutableVector;", "captureFocus", "", "findFocusTarget", "onFound", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusTargetNode;", "findFocusTargetNode", "findFocusTargetNode$ui_release", "focus", "focus$ui_release", "freeFocus", "requestFocus", "", "restoreFocusedChild", "saveFocusedChild", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusRequester {
    public static final int $stable = 0;
    private static final androidx.compose.ui.focus.FocusRequester Cancel = null;
    public static final androidx.compose.ui.focus.FocusRequester.Companion Companion = null;
    private static final androidx.compose.ui.focus.FocusRequester Default = null;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> focusRequesterNodes;

    /* compiled from: FocusRequester.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bR\u001c\u0010\u0003\u001a\u00020\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion;", "", "()V", "Cancel", "Landroidx/compose/ui/focus/FocusRequester;", "getCancel$annotations", "getCancel", "()Landroidx/compose/ui/focus/FocusRequester;", "Default", "getDefault", "createRefs", "Landroidx/compose/ui/focus/FocusRequester$Companion$FocusRequesterFactory;", "FocusRequesterFactory", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {

        /* compiled from: FocusRequester.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0005\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0006\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0007\u001a\u00020\u0004H\u0086\u0002J\t\u0010\b\u001a\u00020\u0004H\u0086\u0002J\t\u0010\t\u001a\u00020\u0004H\u0086\u0002J\t\u0010\n\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u000b\u001a\u00020\u0004H\u0086\u0002J\t\u0010\f\u001a\u00020\u0004H\u0086\u0002J\t\u0010\r\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u000e\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u000f\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0010\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0011\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0012\u001a\u00020\u0004H\u0086\u0002J\t\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion$FocusRequesterFactory;", "", "()V", "component1", "Landroidx/compose/ui/focus/FocusRequester;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class FocusRequesterFactory {
            public static final int $stable = 0;
            public static final androidx.compose.ui.focus.FocusRequester.Companion.FocusRequesterFactory INSTANCE = null;

            static {
                    androidx.compose.ui.focus.FocusRequester$Companion$FocusRequesterFactory r0 = new androidx.compose.ui.focus.FocusRequester$Companion$FocusRequesterFactory
                    r0.<init>()
                    androidx.compose.ui.focus.FocusRequester.Companion.FocusRequesterFactory.INSTANCE = r0
                    return
            }

            private FocusRequesterFactory() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.focus.FocusRequester component1() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component10() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component11() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component12() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component13() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component14() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component15() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component16() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component2() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component3() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component4() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component5() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component6() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component7() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component8() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }

            public final androidx.compose.ui.focus.FocusRequester component9() {
                    r1 = this;
                    androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
                    r0.<init>()
                    return r0
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getCancel$annotations() {
                return
        }

        public final androidx.compose.ui.focus.FocusRequester.Companion.FocusRequesterFactory createRefs() {
                r1 = this;
                androidx.compose.ui.focus.FocusRequester$Companion$FocusRequesterFactory r0 = androidx.compose.ui.focus.FocusRequester.Companion.FocusRequesterFactory.INSTANCE
                return r0
        }

        public final androidx.compose.ui.focus.FocusRequester getCancel() {
                r1 = this;
                androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.access$getCancel$cp()
                return r0
        }

        public final androidx.compose.ui.focus.FocusRequester getDefault() {
                r1 = this;
                androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.access$getDefault$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.focus.FocusRequester$Companion r0 = new androidx.compose.ui.focus.FocusRequester$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.focus.FocusRequester.Companion = r0
            androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
            r0.<init>()
            androidx.compose.ui.focus.FocusRequester.Default = r0
            androidx.compose.ui.focus.FocusRequester r0 = new androidx.compose.ui.focus.FocusRequester
            r0.<init>()
            androidx.compose.ui.focus.FocusRequester.Cancel = r0
            return
    }

    public FocusRequester() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusRequesterModifierNode[] r1 = new androidx.compose.ui.focus.FocusRequesterModifierNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.focusRequesterNodes = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.focus.FocusRequester access$getCancel$cp() {
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.Cancel
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.focus.FocusRequester access$getDefault$cp() {
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.Default
            return r0
    }

    private final boolean findFocusTarget(kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r18) {
            r17 = this;
            r0 = r17
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r2 = r1.getDefault()
            java.lang.String r3 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r0 == r2) goto L11b
            androidx.compose.ui.focus.FocusRequester r1 = r1.getCancel()
            if (r0 == r1) goto L111
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r1 = r0.focusRequesterNodes
            boolean r1 = r1.isNotEmpty()
            if (r1 == 0) goto L105
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r1 = r0.focusRequesterNodes
            int r2 = r1.getSize()
            r3 = 0
            if (r2 <= 0) goto L104
            java.lang.Object[] r1 = r1.getContent()
            r4 = r3
            r5 = r4
        L29:
            r6 = r1[r4]
            androidx.compose.ui.focus.FocusRequesterModifierNode r6 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r6
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            r7 = 1024(0x400, float:1.435E-42)
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r7)
            androidx.compose.ui.Modifier$Node r8 = r6.getNode()
            boolean r8 = r8.isAttached()
            if (r8 == 0) goto Lf7
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r9]
            r8.<init>(r10, r3)
            androidx.compose.ui.Modifier$Node r10 = r6.getNode()
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            if (r10 != 0) goto L5a
            androidx.compose.ui.Modifier$Node r6 = r6.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r8, r6)
            goto L5d
        L5a:
            r8.add(r10)
        L5d:
            boolean r6 = r8.isNotEmpty()
            if (r6 == 0) goto Lef
            int r6 = r8.getSize()
            r10 = 1
            int r6 = r6 - r10
            java.lang.Object r6 = r8.removeAt(r6)
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            int r11 = r6.getAggregateChildKindSet$ui_release()
            r11 = r11 & r7
            if (r11 != 0) goto L7a
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r8, r6)
            goto L5d
        L7a:
            if (r6 == 0) goto Leb
            int r11 = r6.getKindSet$ui_release()
            r11 = r11 & r7
            if (r11 == 0) goto Le4
            r12 = 0
        L84:
            if (r6 == 0) goto Leb
            boolean r13 = r6 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r13 == 0) goto L9c
            androidx.compose.ui.focus.FocusTargetNode r6 = (androidx.compose.ui.focus.FocusTargetNode) r6
            r13 = r18
            java.lang.Object r6 = r13.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Ldf
            r5 = r10
            goto Lf1
        L9c:
            r13 = r18
            int r14 = r6.getKindSet$ui_release()
            r14 = r14 & r7
            if (r14 == 0) goto Ldf
            boolean r14 = r6 instanceof androidx.compose.ui.node.DelegatingNode
            if (r14 == 0) goto Ldf
            r14 = r6
            androidx.compose.ui.node.DelegatingNode r14 = (androidx.compose.ui.node.DelegatingNode) r14
            androidx.compose.ui.Modifier$Node r14 = r14.getDelegate$ui_release()
            r15 = r3
        Lb1:
            if (r14 == 0) goto Ldc
            int r16 = r14.getKindSet$ui_release()
            r16 = r16 & r7
            if (r16 == 0) goto Ld7
            int r15 = r15 + 1
            if (r15 != r10) goto Lc1
            r6 = r14
            goto Ld7
        Lc1:
            if (r12 != 0) goto Lca
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r9]
            r12.<init>(r11, r3)
        Lca:
            if (r6 == 0) goto Ld2
            if (r12 == 0) goto Ld1
            r12.add(r6)
        Ld1:
            r6 = 0
        Ld2:
            if (r12 == 0) goto Ld7
            r12.add(r14)
        Ld7:
            androidx.compose.ui.Modifier$Node r14 = r14.getChild$ui_release()
            goto Lb1
        Ldc:
            if (r15 != r10) goto Ldf
            goto L84
        Ldf:
            androidx.compose.ui.Modifier$Node r6 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r12)
            goto L84
        Le4:
            r13 = r18
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L7a
        Leb:
            r13 = r18
            goto L5d
        Lef:
            r13 = r18
        Lf1:
            int r4 = r4 + 1
            if (r4 < r2) goto L29
            r3 = r5
            goto L104
        Lf7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "visitChildren called on an unattached node"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L104:
            return r3
        L105:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L111:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L11b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
    }

    public final boolean captureFocus() {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L27
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L26
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
        L16:
            r4 = r0[r3]
            androidx.compose.ui.focus.FocusRequesterModifierNode r4 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r4
            boolean r4 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt.captureFocus(r4)
            if (r4 == 0) goto L22
            r0 = 1
            return r0
        L22:
            int r3 = r3 + 1
            if (r3 < r1) goto L16
        L26:
            return r2
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final boolean findFocusTargetNode$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            androidx.compose.ui.focus.FocusRequester$Companion r2 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r3 = r2.getDefault()
            java.lang.String r4 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r0 == r3) goto L12e
            androidx.compose.ui.focus.FocusRequester r2 = r2.getCancel()
            if (r0 == r2) goto L124
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r2 = r0.focusRequesterNodes
            boolean r2 = r2.isNotEmpty()
            if (r2 == 0) goto L118
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r2 = r0.focusRequesterNodes
            int r3 = r2.getSize()
            r4 = 0
            if (r3 <= 0) goto L117
            java.lang.Object[] r2 = r2.getContent()
            r5 = r4
            r6 = r5
        L2b:
            r7 = r2[r5]
            androidx.compose.ui.focus.FocusRequesterModifierNode r7 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r7
            androidx.compose.ui.node.DelegatableNode r7 = (androidx.compose.ui.node.DelegatableNode) r7
            r8 = 1024(0x400, float:1.435E-42)
            int r8 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r8)
            androidx.compose.ui.Modifier$Node r9 = r7.getNode()
            boolean r9 = r9.isAttached()
            if (r9 == 0) goto L10a
            androidx.compose.runtime.collection.MutableVector r9 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r10]
            r9.<init>(r11, r4)
            androidx.compose.ui.Modifier$Node r11 = r7.getNode()
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            if (r11 != 0) goto L5c
            androidx.compose.ui.Modifier$Node r7 = r7.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r9, r7)
            goto L5f
        L5c:
            r9.add(r11)
        L5f:
            boolean r7 = r9.isNotEmpty()
            if (r7 == 0) goto L104
            int r7 = r9.getSize()
            r11 = 1
            int r7 = r7 - r11
            java.lang.Object r7 = r9.removeAt(r7)
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            int r12 = r7.getAggregateChildKindSet$ui_release()
            r12 = r12 & r8
            if (r12 != 0) goto L7c
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r9, r7)
            goto L5f
        L7c:
            if (r7 == 0) goto L5f
            int r12 = r7.getKindSet$ui_release()
            r12 = r12 & r8
            if (r12 == 0) goto Lfe
            r13 = 0
        L86:
            if (r7 == 0) goto L5f
            boolean r14 = r7 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r14 == 0) goto Lb1
            androidx.compose.ui.focus.FocusTargetNode r7 = (androidx.compose.ui.focus.FocusTargetNode) r7
            androidx.compose.ui.focus.FocusProperties r14 = r7.fetchFocusProperties$ui_release()
            boolean r14 = r14.getCanFocus()
            if (r14 == 0) goto La3
            java.lang.Object r7 = r1.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto Lad
        La3:
            androidx.compose.ui.focus.FocusDirection$Companion r14 = androidx.compose.ui.focus.FocusDirection.Companion
            int r14 = r14.m3518getEnterdhqQ8s()
            boolean r7 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m3560findChildCorrespondingToFocusEnterOMvw8(r7, r14, r1)
        Lad:
            if (r7 == 0) goto Lf9
            r6 = r11
            goto L104
        Lb1:
            int r14 = r7.getKindSet$ui_release()
            r14 = r14 & r8
            if (r14 == 0) goto Lf9
            boolean r14 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r14 == 0) goto Lf9
            r14 = r7
            androidx.compose.ui.node.DelegatingNode r14 = (androidx.compose.ui.node.DelegatingNode) r14
            androidx.compose.ui.Modifier$Node r14 = r14.getDelegate$ui_release()
            r15 = r4
        Lc4:
            if (r14 == 0) goto Lf6
            int r16 = r14.getKindSet$ui_release()
            r16 = r16 & r8
            if (r16 == 0) goto Ld1
            r16 = r11
            goto Ld3
        Ld1:
            r16 = r4
        Ld3:
            if (r16 == 0) goto Lf1
            int r15 = r15 + 1
            if (r15 != r11) goto Ldb
            r7 = r14
            goto Lf1
        Ldb:
            if (r13 != 0) goto Le4
            androidx.compose.runtime.collection.MutableVector r13 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r10]
            r13.<init>(r12, r4)
        Le4:
            if (r7 == 0) goto Lec
            if (r13 == 0) goto Leb
            r13.add(r7)
        Leb:
            r7 = 0
        Lec:
            if (r13 == 0) goto Lf1
            r13.add(r14)
        Lf1:
            androidx.compose.ui.Modifier$Node r14 = r14.getChild$ui_release()
            goto Lc4
        Lf6:
            if (r15 != r11) goto Lf9
            goto L86
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r13)
            goto L86
        Lfe:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L7c
        L104:
            int r5 = r5 + 1
            if (r5 < r3) goto L2b
            r4 = r6
            goto L117
        L10a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "visitChildren called on an unattached node"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L117:
            return r4
        L118:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L124:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        L12e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
    }

    public final boolean focus$ui_release() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester$focus$1 r0 = androidx.compose.ui.focus.FocusRequester$focus$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r0 = r1.findFocusTargetNode$ui_release(r0)
            return r0
    }

    public final boolean freeFocus() {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L27
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L26
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
        L16:
            r4 = r0[r3]
            androidx.compose.ui.focus.FocusRequesterModifierNode r4 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r4
            boolean r4 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt.freeFocus(r4)
            if (r4 == 0) goto L22
            r0 = 1
            return r0
        L22:
            int r3 = r3 + 1
            if (r3 < r1) goto L16
        L26:
            return r2
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> getFocusRequesterNodes$ui_release() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r1.focusRequesterNodes
            return r0
    }

    public final void requestFocus() {
            r0 = this;
            r0.focus$ui_release()
            return
    }

    public final boolean restoreFocusedChild() {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r6.focusRequesterNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L2d
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r6.focusRequesterNodes
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L2c
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
            r4 = r3
        L17:
            r5 = r0[r3]
            androidx.compose.ui.focus.FocusRequesterModifierNode r5 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r5
            boolean r5 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt.restoreFocusedChild(r5)
            if (r5 != 0) goto L26
            if (r4 == 0) goto L24
            goto L26
        L24:
            r4 = r2
            goto L27
        L26:
            r4 = 1
        L27:
            int r3 = r3 + 1
            if (r3 < r1) goto L17
            r2 = r4
        L2c:
            return r2
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final boolean saveFocusedChild() {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L27
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusRequesterModifierNode> r0 = r5.focusRequesterNodes
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L26
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
        L16:
            r4 = r0[r3]
            androidx.compose.ui.focus.FocusRequesterModifierNode r4 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r4
            boolean r4 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt.saveFocusedChild(r4)
            if (r4 == 0) goto L22
            r0 = 1
            return r0
        L22:
            int r3 = r3 + 1
            if (r3 < r1) goto L16
        L26:
            return r2
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
