package androidx.compose.ui.semantics;
/* compiled from: SemanticsNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\r\u0010J\u001a\u00020\u0000H\u0000¢\u0006\u0002\bKJ\u0016\u0010L\u001a\u00020M2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000OH\u0002J3\u0010P\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010R2\u0017\u0010S\u001a\u0013\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020M0T¢\u0006\u0002\bVH\u0002ø\u0001\u0000¢\u0006\u0002\bWJ\u000f\u0010X\u001a\u0004\u0018\u00010YH\u0000¢\u0006\u0002\bZJ\u001e\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\u000e\b\u0002\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00000OH\u0002J\u000e\u0010]\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020_J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\b\b\u0002\u0010`\u001a\u00020\u00052\b\b\u0002\u0010a\u001a\u00020\u00052\b\b\u0002\u0010b\u001a\u00020\u0005H\u0000¢\u0006\u0002\bcJ\u0010\u0010d\u001a\u00020M2\u0006\u0010e\u001a\u00020\tH\u0002J'\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\b\b\u0002\u0010a\u001a\u00020\u00052\b\b\u0002\u0010b\u001a\u00020\u0005H\u0000¢\u0006\u0002\bfJ\"\u0010g\u001a\u00020M*\u00020\u00072\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00000O2\u0006\u0010b\u001a\u00020\u0005H\u0002R\u0014\u0010\u000b\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010!R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010!R\u0014\u0010&\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!R\u0014\u0010(\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010!R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u00103\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0017\u00106\u001a\u0002078Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b8\u00109R\u0017\u0010:\u001a\u0002078Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b;\u00109R\u0017\u0010<\u001a\u0002078Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b=\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00000\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0016R\u0013\u0010@\u001a\u0004\u0018\u00010A8F¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0017\u0010D\u001a\u00020E8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bF\u00109R\u0011\u0010G\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bH\u0010\u000eR\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006h"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "", "outerSemanticsNode", "Landroidx/compose/ui/Modifier$Node;", "mergingEnabled", "", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "unmergedConfig", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "(Landroidx/compose/ui/Modifier$Node;ZLandroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/semantics/SemanticsConfiguration;)V", "boundsInParent", "Landroidx/compose/ui/geometry/Rect;", "getBoundsInParent$ui_release", "()Landroidx/compose/ui/geometry/Rect;", "boundsInRoot", "getBoundsInRoot", "boundsInWindow", "getBoundsInWindow", "children", "", "getChildren", "()Ljava/util/List;", "config", "getConfig", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "fakeNodeParent", "id", "", "getId", "()I", "isFake", "isFake$ui_release", "()Z", "setFake$ui_release", "(Z)V", "isMergingSemanticsOfDescendants", "isRoot", "isTransparent", "isTransparent$ui_release", "isUnmergedLeafNode", "isUnmergedLeafNode$ui_release", "layoutInfo", "Landroidx/compose/ui/layout/LayoutInfo;", "getLayoutInfo", "()Landroidx/compose/ui/layout/LayoutInfo;", "getLayoutNode$ui_release", "()Landroidx/compose/ui/node/LayoutNode;", "getMergingEnabled", "getOuterSemanticsNode$ui_release", "()Landroidx/compose/ui/Modifier$Node;", "parent", "getParent", "()Landroidx/compose/ui/semantics/SemanticsNode;", "positionInRoot", "Landroidx/compose/ui/geometry/Offset;", "getPositionInRoot-F1C5BW0", "()J", "positionInWindow", "getPositionInWindow-F1C5BW0", "positionOnScreen", "getPositionOnScreen-F1C5BW0", "replacedChildren", "getReplacedChildren$ui_release", "root", "Landroidx/compose/ui/node/RootForTest;", "getRoot", "()Landroidx/compose/ui/node/RootForTest;", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "touchBoundsInRoot", "getTouchBoundsInRoot", "getUnmergedConfig$ui_release", "copyWithMergingEnabled", "copyWithMergingEnabled$ui_release", "emitFakeNodes", "", "unmergedChildren", "", "fakeSemanticsNode", "role", "Landroidx/compose/ui/semantics/Role;", "properties", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "Lkotlin/ExtensionFunctionType;", "fakeSemanticsNode-ypyhhiA", "findCoordinatorToGetBounds", "Landroidx/compose/ui/node/NodeCoordinator;", "findCoordinatorToGetBounds$ui_release", "findOneLayerOfMergingSemanticsNodes", "list", "getAlignmentLinePosition", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "includeReplacedSemantics", "includeFakeNodes", "includeDeactivatedNodes", "getChildren$ui_release", "mergeConfig", "mergedConfig", "unmergedChildren$ui_release", "fillOneLayerOfSemanticsWrappers", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsNode {
    public static final int $stable = 8;
    private androidx.compose.ui.semantics.SemanticsNode fakeNodeParent;
    private final int id;
    private boolean isFake;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private final boolean mergingEnabled;
    private final androidx.compose.ui.Modifier.Node outerSemanticsNode;
    private final androidx.compose.ui.semantics.SemanticsConfiguration unmergedConfig;

    static {
            return
    }

    public SemanticsNode(androidx.compose.ui.Modifier.Node r1, boolean r2, androidx.compose.ui.node.LayoutNode r3, androidx.compose.ui.semantics.SemanticsConfiguration r4) {
            r0 = this;
            r0.<init>()
            r0.outerSemanticsNode = r1
            r0.mergingEnabled = r2
            r0.layoutNode = r3
            r0.unmergedConfig = r4
            int r1 = r3.getSemanticsId()
            r0.id = r1
            return
    }

    private final void emitFakeNodes(java.util.List<androidx.compose.ui.semantics.SemanticsNode> r4) {
            r3 = this;
            androidx.compose.ui.semantics.Role r0 = androidx.compose.ui.semantics.SemanticsNodeKt.access$getRole(r3)
            if (r0 == 0) goto L25
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r3.unmergedConfig
            boolean r1 = r1.isMergingSemanticsOfDescendants()
            if (r1 == 0) goto L25
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L25
            androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1 r1 = new androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.semantics.SemanticsNode r0 = r3.m5601fakeSemanticsNodeypyhhiA(r0, r1)
            r4.add(r0)
        L25:
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.unmergedConfig
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L6e
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6e
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.unmergedConfig
            boolean r0 = r0.isMergingSemanticsOfDescendants()
            if (r0 == 0) goto L6e
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.unmergedConfig
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            if (r0 == 0) goto L5c
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L5d
        L5c:
            r0 = r1
        L5d:
            if (r0 == 0) goto L6e
            androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2 r2 = new androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.semantics.SemanticsNode r0 = r3.m5601fakeSemanticsNodeypyhhiA(r1, r2)
            r1 = 0
            r4.add(r1, r0)
        L6e:
            return
    }

    /* renamed from: fakeSemanticsNode-ypyhhiA  reason: not valid java name */
    private final androidx.compose.ui.semantics.SemanticsNode m5601fakeSemanticsNodeypyhhiA(androidx.compose.ui.semantics.Role r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r7) {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r0.<init>()
            r1 = 0
            r0.setMergingSemanticsOfDescendants(r1)
            r0.setClearingSemantics(r1)
            r7.invoke(r0)
            androidx.compose.ui.semantics.SemanticsNode r2 = new androidx.compose.ui.semantics.SemanticsNode
            androidx.compose.ui.semantics.SemanticsNode$fakeSemanticsNode$fakeNode$1 r3 = new androidx.compose.ui.semantics.SemanticsNode$fakeSemanticsNode$fakeNode$1
            r3.<init>(r7)
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            androidx.compose.ui.node.LayoutNode r7 = new androidx.compose.ui.node.LayoutNode
            if (r6 == 0) goto L21
            int r6 = androidx.compose.ui.semantics.SemanticsNodeKt.access$roleFakeNodeId(r5)
            goto L25
        L21:
            int r6 = androidx.compose.ui.semantics.SemanticsNodeKt.access$contentDescriptionFakeNodeId(r5)
        L25:
            r4 = 1
            r7.<init>(r4, r6)
            r2.<init>(r3, r1, r7, r0)
            r2.isFake = r4
            r2.fakeNodeParent = r5
            return r2
    }

    private final void fillOneLayerOfSemanticsWrappers(androidx.compose.ui.node.LayoutNode r6, java.util.List<androidx.compose.ui.semantics.SemanticsNode> r7, boolean r8) {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector r6 = r6.getZSortedChildren()
            int r0 = r6.getSize()
            if (r0 <= 0) goto L42
            java.lang.Object[] r6 = r6.getContent()
            r1 = 0
        Lf:
            r2 = r6[r1]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            boolean r3 = r2.isAttached()
            if (r3 == 0) goto L3e
            if (r8 != 0) goto L21
            boolean r3 = r2.isDeactivated()
            if (r3 != 0) goto L3e
        L21:
            androidx.compose.ui.node.NodeChain r3 = r2.getNodes$ui_release()
            r4 = 8
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            boolean r3 = r3.m5371hasH91voCI$ui_release(r4)
            if (r3 == 0) goto L3b
            boolean r3 = r5.mergingEnabled
            androidx.compose.ui.semantics.SemanticsNode r2 = androidx.compose.ui.semantics.SemanticsNodeKt.SemanticsNode(r2, r3)
            r7.add(r2)
            goto L3e
        L3b:
            r5.fillOneLayerOfSemanticsWrappers(r2, r7, r8)
        L3e:
            int r1 = r1 + 1
            if (r1 < r0) goto Lf
        L42:
            return
    }

    private final java.util.List<androidx.compose.ui.semantics.SemanticsNode> findOneLayerOfMergingSemanticsNodes(java.util.List<androidx.compose.ui.semantics.SemanticsNode> r6) {
            r5 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            java.util.List r0 = unmergedChildren$ui_release$default(r5, r2, r2, r0, r1)
            int r1 = r0.size()
        Lb:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            boolean r4 = r3.isMergingSemanticsOfDescendants()
            if (r4 == 0) goto L1d
            r6.add(r3)
            goto L28
        L1d:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r3.unmergedConfig
            boolean r4 = r4.isClearingSemantics()
            if (r4 != 0) goto L28
            r3.findOneLayerOfMergingSemanticsNodes(r6)
        L28:
            int r2 = r2 + 1
            goto Lb
        L2b:
            return r6
    }

    static /* synthetic */ java.util.List findOneLayerOfMergingSemanticsNodes$default(androidx.compose.ui.semantics.SemanticsNode r0, java.util.List r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto Lb
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        Lb:
            java.util.List r0 = r0.findOneLayerOfMergingSemanticsNodes(r1)
            return r0
    }

    public static /* synthetic */ java.util.List getChildren$ui_release$default(androidx.compose.ui.semantics.SemanticsNode r1, boolean r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L8
            boolean r2 = r1.mergingEnabled
            r2 = r2 ^ 1
        L8:
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto Le
            r3 = r0
        Le:
            r5 = r5 & 4
            if (r5 == 0) goto L13
            r4 = r0
        L13:
            java.util.List r1 = r1.getChildren$ui_release(r2, r3, r4)
            return r1
    }

    private final boolean isMergingSemanticsOfDescendants() {
            r1 = this;
            boolean r0 = r1.mergingEnabled
            if (r0 == 0) goto Le
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.unmergedConfig
            boolean r0 = r0.isMergingSemanticsOfDescendants()
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    private final void mergeConfig(androidx.compose.ui.semantics.SemanticsConfiguration r6) {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r5.unmergedConfig
            boolean r0 = r0.isClearingSemantics()
            if (r0 != 0) goto L2c
            r0 = 3
            r1 = 0
            r2 = 0
            java.util.List r0 = unmergedChildren$ui_release$default(r5, r2, r2, r0, r1)
            int r1 = r0.size()
        L13:
            if (r2 >= r1) goto L2c
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            boolean r4 = r3.isMergingSemanticsOfDescendants()
            if (r4 != 0) goto L29
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r3.unmergedConfig
            r6.mergeChild$ui_release(r4)
            r3.mergeConfig(r6)
        L29:
            int r2 = r2 + 1
            goto L13
        L2c:
            return
    }

    public static /* synthetic */ java.util.List unmergedChildren$ui_release$default(androidx.compose.ui.semantics.SemanticsNode r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            java.util.List r1 = r1.unmergedChildren$ui_release(r2, r3)
            return r1
    }

    public final androidx.compose.ui.semantics.SemanticsNode copyWithMergingEnabled$ui_release() {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsNode r0 = new androidx.compose.ui.semantics.SemanticsNode
            androidx.compose.ui.Modifier$Node r1 = r5.outerSemanticsNode
            androidx.compose.ui.node.LayoutNode r2 = r5.layoutNode
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r5.unmergedConfig
            r4 = 1
            r0.<init>(r1, r4, r2, r3)
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator findCoordinatorToGetBounds$ui_release() {
            r2 = this;
            boolean r0 = r2.isFake
            if (r0 == 0) goto L11
            androidx.compose.ui.semantics.SemanticsNode r0 = r2.getParent()
            if (r0 == 0) goto Lf
            androidx.compose.ui.node.NodeCoordinator r0 = r0.findCoordinatorToGetBounds$ui_release()
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        L11:
            androidx.compose.ui.node.LayoutNode r0 = r2.layoutNode
            androidx.compose.ui.node.SemanticsModifierNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.getOuterMergingSemantics(r0)
            if (r0 == 0) goto L1a
            goto L1c
        L1a:
            androidx.compose.ui.Modifier$Node r0 = r2.outerSemanticsNode
        L1c:
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r0 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r1)
            return r0
    }

    public final int getAlignmentLinePosition(androidx.compose.ui.layout.AlignmentLine r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto Lb
            int r2 = r0.get(r2)
            goto Ld
        Lb:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
        Ld:
            return r2
    }

    public final androidx.compose.ui.geometry.Rect getBoundsInParent$ui_release() {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsNode r0 = r5.getParent()
            if (r0 != 0) goto Ld
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
        Ld:
            androidx.compose.ui.node.NodeCoordinator r1 = r5.findCoordinatorToGetBounds$ui_release()
            if (r1 == 0) goto L3b
            boolean r2 = r1.isAttached()
            r3 = 0
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r1 = r3
        L1c:
            if (r1 == 0) goto L3b
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getCoordinates()
            if (r1 == 0) goto L3b
            androidx.compose.ui.Modifier$Node r0 = r0.outerSemanticsNode
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r2 = 8
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.node.NodeCoordinator r0 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r2)
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            r2 = 0
            r4 = 2
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r0, r1, r2, r4, r3)
            return r0
        L3b:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getBoundsInRoot() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto L18
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L18
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInRoot(r0)
            if (r0 != 0) goto L1e
        L18:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
        L1e:
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getBoundsInWindow() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto L18
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L18
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(r0)
            if (r0 != 0) goto L1e
        L18:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
        L1e:
            return r0
    }

    public final java.util.List<androidx.compose.ui.semantics.SemanticsNode> getChildren() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            java.util.List r0 = getChildren$ui_release$default(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public final java.util.List<androidx.compose.ui.semantics.SemanticsNode> getChildren$ui_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto Lf
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r0.unmergedConfig
            boolean r1 = r1.isClearingSemantics()
            if (r1 == 0) goto Lf
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            return r1
        Lf:
            boolean r1 = r0.isMergingSemanticsOfDescendants()
            if (r1 == 0) goto L1c
            r1 = 1
            r2 = 0
            java.util.List r1 = findOneLayerOfMergingSemanticsNodes$default(r0, r2, r1, r2)
            return r1
        L1c:
            java.util.List r1 = r0.unmergedChildren$ui_release(r2, r3)
            return r1
    }

    public final androidx.compose.ui.semantics.SemanticsConfiguration getConfig() {
            r1 = this;
            boolean r0 = r1.isMergingSemanticsOfDescendants()
            if (r0 == 0) goto L10
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.unmergedConfig
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r0.copy()
            r1.mergeConfig(r0)
            return r0
        L10:
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.unmergedConfig
            return r0
    }

    public final int getId() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    public final androidx.compose.ui.layout.LayoutInfo getLayoutInfo() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            androidx.compose.ui.layout.LayoutInfo r0 = (androidx.compose.ui.layout.LayoutInfo) r0
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode getLayoutNode$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            return r0
    }

    public final boolean getMergingEnabled() {
            r1 = this;
            boolean r0 = r1.mergingEnabled
            return r0
    }

    public final androidx.compose.ui.Modifier.Node getOuterSemanticsNode$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.outerSemanticsNode
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsNode getParent() {
            r3 = this;
            androidx.compose.ui.semantics.SemanticsNode r0 = r3.fakeNodeParent
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = r3.mergingEnabled
            r1 = 0
            if (r0 == 0) goto L15
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            androidx.compose.ui.semantics.SemanticsNode$parent$1 r2 = androidx.compose.ui.semantics.SemanticsNode$parent$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.findClosestParentNode(r0, r2)
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != 0) goto L22
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            androidx.compose.ui.semantics.SemanticsNode$parent$2 r2 = androidx.compose.ui.semantics.SemanticsNode$parent$2.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.findClosestParentNode(r0, r2)
        L22:
            if (r0 != 0) goto L25
            return r1
        L25:
            boolean r1 = r3.mergingEnabled
            androidx.compose.ui.semantics.SemanticsNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.SemanticsNode(r0, r1)
            return r0
    }

    /* renamed from: getPositionInRoot-F1C5BW0  reason: not valid java name */
    public final long m5602getPositionInRootF1C5BW0() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto L17
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L17
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r0)
            goto L1d
        L17:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
        L1d:
            return r0
    }

    /* renamed from: getPositionInWindow-F1C5BW0  reason: not valid java name */
    public final long m5603getPositionInWindowF1C5BW0() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto L17
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L17
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r0)
            goto L1d
        L17:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
        L1d:
            return r0
    }

    /* renamed from: getPositionOnScreen-F1C5BW0  reason: not valid java name */
    public final long m5604getPositionOnScreenF1C5BW0() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto L17
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L17
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionOnScreen(r0)
            goto L1d
        L17:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
        L1d:
            return r0
    }

    public final java.util.List<androidx.compose.ui.semantics.SemanticsNode> getReplacedChildren$ui_release() {
            r6 = this;
            r4 = 4
            r5 = 0
            r1 = 0
            r2 = 1
            r3 = 0
            r0 = r6
            java.util.List r0 = getChildren$ui_release$default(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public final androidx.compose.ui.node.RootForTest getRoot() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            androidx.compose.ui.node.Owner r0 = r0.getOwner$ui_release()
            if (r0 == 0) goto Ld
            androidx.compose.ui.node.RootForTest r0 = r0.getRootForTest()
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    public final long m5605getSizeYbymL2g() {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto Lb
            long r0 = r0.mo5183getSizeYbymL2g()
            goto L11
        Lb:
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
        L11:
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getTouchBoundsInRoot() {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r2.unmergedConfig
            boolean r0 = r0.isMergingSemanticsOfDescendants()
            if (r0 == 0) goto L16
            androidx.compose.ui.node.LayoutNode r0 = r2.layoutNode
            androidx.compose.ui.node.SemanticsModifierNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.getOuterMergingSemantics(r0)
            if (r0 == 0) goto L11
            goto L13
        L11:
            androidx.compose.ui.Modifier$Node r0 = r2.outerSemanticsNode
        L13:
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            goto L1a
        L16:
            androidx.compose.ui.Modifier$Node r0 = r2.outerSemanticsNode
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
        L1a:
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r2.unmergedConfig
            boolean r1 = androidx.compose.ui.node.SemanticsModifierNodeKt.getUseMinimumTouchTarget(r1)
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.node.SemanticsModifierNodeKt.touchBoundsInRoot(r0, r1)
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsConfiguration getUnmergedConfig$ui_release() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.unmergedConfig
            return r0
    }

    public final boolean isFake$ui_release() {
            r1 = this;
            boolean r0 = r1.isFake
            return r0
    }

    public final boolean isRoot() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsNode r0 = r1.getParent()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean isTransparent$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.findCoordinatorToGetBounds$ui_release()
            if (r0 == 0) goto Lb
            boolean r0 = r0.isTransparent()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    public final boolean isUnmergedLeafNode$ui_release() {
            r2 = this;
            boolean r0 = r2.isFake
            if (r0 != 0) goto L1c
            java.util.List r0 = r2.getReplacedChildren$ui_release()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1c
            androidx.compose.ui.node.LayoutNode r0 = r2.layoutNode
            androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1 r1 = androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.semantics.SemanticsNodeKt.findClosestParentNode(r0, r1)
            if (r0 != 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            return r0
    }

    public final void setFake$ui_release(boolean r1) {
            r0 = this;
            r0.isFake = r1
            return
    }

    public final java.util.List<androidx.compose.ui.semantics.SemanticsNode> unmergedChildren$ui_release(boolean r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.isFake
            if (r0 == 0) goto L9
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            return r3
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.node.LayoutNode r1 = r2.layoutNode
            r2.fillOneLayerOfSemanticsWrappers(r1, r0, r4)
            if (r3 == 0) goto L1a
            r2.emitFakeNodes(r0)
        L1a:
            return r0
    }
}
