package androidx.compose.ui.node;
/* compiled from: NodeChain.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0002mnB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u0010H\u0002J\u0018\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0010H\u0002J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0010H\u0002J?\u0010,\u001a\u0004\u0018\u0001H-\"\u0006\b\u0000\u0010-\u0018\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H-\u0012\u0004\u0012\u00020\u001901H\u0080\bø\u0001\u0000¢\u0006\u0004\b2\u00103J@\u00104\u001a\u00060\rR\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u00108\u001a\u00020\u0019H\u0002J\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:J\u001e\u0010<\u001a\u00020\u00192\n\u0010.\u001a\u0006\u0012\u0002\b\u00030/H\u0000ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u0015\u0010<\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0006H\u0000¢\u0006\u0002\b@J+\u0010\u0011\u001a\u0004\u0018\u0001H-\"\u0006\b\u0000\u0010-\u0018\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/H\u0080\bø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\"\u0010C\u001a\u00020D2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D01H\u0080\b¢\u0006\u0002\bEJ=\u0010C\u001a\u00020D\"\u0006\b\u0000\u0010-\u0018\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H-\u0012\u0004\u0012\u00020D01H\u0080\bø\u0001\u0000¢\u0006\u0004\bF\u0010GJ*\u0010C\u001a\u00020D2\u0006\u0010?\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D01H\u0080\b¢\u0006\u0002\bEJ\"\u0010H\u001a\u00020D2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D01H\u0080\b¢\u0006\u0002\bIJ\u0018\u0010J\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0010H\u0002J\u0018\u0010K\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010H\u0002J\u0006\u0010L\u001a\u00020DJ\r\u0010M\u001a\u00020DH\u0000¢\u0006\u0002\bNJ\b\u0010O\u001a\u00020\u0010H\u0002J\u0018\u0010P\u001a\u00020D2\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u001fH\u0002J\u0010\u0010S\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0010H\u0002J\r\u0010T\u001a\u00020DH\u0000¢\u0006\u0002\bUJ\u0006\u0010V\u001a\u00020DJ\r\u0010W\u001a\u00020DH\u0000¢\u0006\u0002\bXJ<\u0010Y\u001a\u00020D2\u0006\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010#\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0019H\u0002J\b\u0010Z\u001a\u00020DH\u0002J\u0006\u0010[\u001a\u00020DJ+\u0010#\u001a\u0004\u0018\u0001H-\"\u0006\b\u0000\u0010-\u0018\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/H\u0080\bø\u0001\u0000¢\u0006\u0004\b\\\u0010BJ\"\u0010]\u001a\u00020D2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D01H\u0080\b¢\u0006\u0002\b^J=\u0010]\u001a\u00020D\"\u0006\b\u0000\u0010-\u0018\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H-\u0012\u0004\u0012\u00020D01H\u0080\bø\u0001\u0000¢\u0006\u0004\b_\u0010GJ*\u0010]\u001a\u00020D2\u0006\u0010?\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020D01H\u0080\b¢\u0006\u0002\b^J\b\u0010`\u001a\u00020aH\u0016J\u0010\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\u0010H\u0002J\u0015\u0010d\u001a\u00020D2\u0006\u0010e\u001a\u00020fH\u0000¢\u0006\u0002\bgJ \u0010h\u001a\u00020D2\u0006\u0010i\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0010H\u0002J\u0017\u0010k\u001a\u00020D2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0002\blR\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0018\u00010\rR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u001f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006o"}, d2 = {"Landroidx/compose/ui/node/NodeChain;", "", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "aggregateChildKindSet", "", "getAggregateChildKindSet", "()I", "buffer", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Element;", "cachedDiffer", "Landroidx/compose/ui/node/NodeChain$Differ;", "current", "<set-?>", "Landroidx/compose/ui/Modifier$Node;", "head", "getHead$ui_release", "()Landroidx/compose/ui/Modifier$Node;", "innerCoordinator", "Landroidx/compose/ui/node/InnerNodeCoordinator;", "getInnerCoordinator$ui_release", "()Landroidx/compose/ui/node/InnerNodeCoordinator;", "isUpdating", "", "()Z", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "logger", "Landroidx/compose/ui/node/NodeChain$Logger;", "Landroidx/compose/ui/node/NodeCoordinator;", "outerCoordinator", "getOuterCoordinator$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "tail", "getTail$ui_release", "createAndInsertNodeAsChild", "element", "parent", "createAndInsertNodeAsParent", "child", "detachAndRemoveNode", "node", "firstFromHead", "T", "type", "Landroidx/compose/ui/node/NodeKind;", "block", "Lkotlin/Function1;", "firstFromHead-aLcG6gQ$ui_release", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getDiffer", "offset", "before", "after", "shouldAttachOnInsert", "getModifierInfo", "", "Landroidx/compose/ui/layout/ModifierInfo;", "has", "has-H91voCI$ui_release", "(I)Z", "mask", "has$ui_release", "head-H91voCI$ui_release", "(I)Ljava/lang/Object;", "headToTail", "", "headToTail$ui_release", "headToTail-aLcG6gQ$ui_release", "(ILkotlin/jvm/functions/Function1;)V", "headToTailExclusive", "headToTailExclusive$ui_release", "insertChild", "insertParent", "markAsAttached", "markAsDetached", "markAsDetached$ui_release", "padChain", "propagateCoordinator", "start", "coordinator", "removeNode", "resetState", "resetState$ui_release", "runAttachLifecycle", "runDetachLifecycle", "runDetachLifecycle$ui_release", "structuralUpdate", "syncAggregateChildKindSet", "syncCoordinators", "tail-H91voCI$ui_release", "tailToHead", "tailToHead$ui_release", "tailToHead-aLcG6gQ$ui_release", "toString", "", "trimChain", "paddedHead", "updateFrom", "m", "Landroidx/compose/ui/Modifier;", "updateFrom$ui_release", "updateNode", "prev", "next", "useLogger", "useLogger$ui_release", "Differ", "Logger", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NodeChain {
    public static final int $stable = 8;
    private androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> buffer;
    private androidx.compose.ui.node.NodeChain.Differ cachedDiffer;
    private androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> current;
    private androidx.compose.ui.Modifier.Node head;
    private final androidx.compose.ui.node.InnerNodeCoordinator innerCoordinator;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private androidx.compose.ui.node.NodeChain.Logger logger;
    private androidx.compose.ui.node.NodeCoordinator outerCoordinator;
    private final androidx.compose.ui.Modifier.Node tail;

    /* compiled from: NodeChain.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u0005H\u0016J\u0018\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0018\u0010&\u001a\u00020#2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Differ;", "Landroidx/compose/ui/node/DiffCallback;", "node", "Landroidx/compose/ui/Modifier$Node;", "offset", "", "before", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Element;", "after", "shouldAttachOnInsert", "", "(Landroidx/compose/ui/node/NodeChain;Landroidx/compose/ui/Modifier$Node;ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Z)V", "getAfter", "()Landroidx/compose/runtime/collection/MutableVector;", "setAfter", "(Landroidx/compose/runtime/collection/MutableVector;)V", "getBefore", "setBefore", "getNode", "()Landroidx/compose/ui/Modifier$Node;", "setNode", "(Landroidx/compose/ui/Modifier$Node;)V", "getOffset", "()I", "setOffset", "(I)V", "getShouldAttachOnInsert", "()Z", "setShouldAttachOnInsert", "(Z)V", "areItemsTheSame", "oldIndex", "newIndex", "insert", "", "remove", "atIndex", "same", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class Differ implements androidx.compose.ui.node.DiffCallback {
        private androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> after;
        private androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> before;
        private androidx.compose.ui.Modifier.Node node;
        private int offset;
        private boolean shouldAttachOnInsert;
        final /* synthetic */ androidx.compose.ui.node.NodeChain this$0;

        public Differ(androidx.compose.ui.node.NodeChain r1, androidx.compose.ui.Modifier.Node r2, int r3, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r4, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r5, boolean r6) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.node = r2
                r0.offset = r3
                r0.before = r4
                r0.after = r5
                r0.shouldAttachOnInsert = r6
                return
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public boolean areItemsTheSame(int r3, int r4) {
                r2 = this;
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r2.before
                int r1 = r2.offset
                int r1 = r1 + r3
                java.lang.Object[] r3 = r0.getContent()
                r3 = r3[r1]
                androidx.compose.ui.Modifier$Element r3 = (androidx.compose.ui.Modifier.Element) r3
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r2.after
                int r1 = r2.offset
                int r1 = r1 + r4
                java.lang.Object[] r4 = r0.getContent()
                r4 = r4[r1]
                androidx.compose.ui.Modifier$Element r4 = (androidx.compose.ui.Modifier.Element) r4
                int r3 = androidx.compose.ui.node.NodeChainKt.actionForModifiers(r3, r4)
                if (r3 == 0) goto L22
                r3 = 1
                goto L23
            L22:
                r3 = 0
            L23:
                return r3
        }

        public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> getAfter() {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r1.after
                return r0
        }

        public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> getBefore() {
                r1 = this;
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r1.before
                return r0
        }

        public final androidx.compose.ui.Modifier.Node getNode() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.node
                return r0
        }

        public final int getOffset() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public final boolean getShouldAttachOnInsert() {
                r1 = this;
                boolean r0 = r1.shouldAttachOnInsert
                return r0
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public void insert(int r8) {
                r7 = this;
                int r0 = r7.offset
                int r3 = r0 + r8
                androidx.compose.ui.Modifier$Node r5 = r7.node
                androidx.compose.ui.node.NodeChain r8 = r7.this$0
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r7.after
                java.lang.Object[] r0 = r0.getContent()
                r0 = r0[r3]
                androidx.compose.ui.Modifier$Element r0 = (androidx.compose.ui.Modifier.Element) r0
                androidx.compose.ui.Modifier$Node r8 = androidx.compose.ui.node.NodeChain.access$createAndInsertNodeAsChild(r8, r0, r5)
                r7.node = r8
                androidx.compose.ui.node.NodeChain r8 = r7.this$0
                androidx.compose.ui.node.NodeChain$Logger r1 = androidx.compose.ui.node.NodeChain.access$getLogger$p(r8)
                if (r1 == 0) goto L31
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r8 = r7.after
                java.lang.Object[] r8 = r8.getContent()
                r8 = r8[r3]
                r4 = r8
                androidx.compose.ui.Modifier$Element r4 = (androidx.compose.ui.Modifier.Element) r4
                androidx.compose.ui.Modifier$Node r6 = r7.node
                r2 = r3
                r1.nodeInserted(r2, r3, r4, r5, r6)
            L31:
                boolean r8 = r7.shouldAttachOnInsert
                if (r8 == 0) goto L8a
                androidx.compose.ui.Modifier$Node r8 = r7.node
                androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                androidx.compose.ui.node.NodeCoordinator r8 = r8.getCoordinator$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                androidx.compose.ui.Modifier$Node r0 = r7.node
                androidx.compose.ui.node.LayoutModifierNode r0 = androidx.compose.ui.node.DelegatableNodeKt.asLayoutModifierNode(r0)
                if (r0 == 0) goto L75
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator
                androidx.compose.ui.node.NodeChain r2 = r7.this$0
                androidx.compose.ui.node.LayoutNode r2 = r2.getLayoutNode()
                r1.<init>(r2, r0)
                androidx.compose.ui.Modifier$Node r0 = r7.node
                r2 = r1
                androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
                r0.updateCoordinator$ui_release(r2)
                androidx.compose.ui.node.NodeChain r0 = r7.this$0
                androidx.compose.ui.Modifier$Node r3 = r7.node
                androidx.compose.ui.node.NodeChain.access$propagateCoordinator(r0, r3, r2)
                androidx.compose.ui.node.NodeCoordinator r0 = r8.getWrappedBy$ui_release()
                r1.setWrappedBy$ui_release(r0)
                r1.setWrapped$ui_release(r8)
                r8.setWrappedBy$ui_release(r2)
                goto L7a
            L75:
                androidx.compose.ui.Modifier$Node r0 = r7.node
                r0.updateCoordinator$ui_release(r8)
            L7a:
                androidx.compose.ui.Modifier$Node r8 = r7.node
                r8.markAsAttached$ui_release()
                androidx.compose.ui.Modifier$Node r8 = r7.node
                r8.runAttachLifecycle$ui_release()
                androidx.compose.ui.Modifier$Node r8 = r7.node
                androidx.compose.ui.node.NodeKindKt.autoInvalidateInsertedNode(r8)
                goto L90
            L8a:
                androidx.compose.ui.Modifier$Node r8 = r7.node
                r0 = 1
                r8.setInsertedNodeAwaitingAttachForInvalidation$ui_release(r0)
            L90:
                return
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public void remove(int r4, int r5) {
                r3 = this;
                androidx.compose.ui.Modifier$Node r4 = r3.node
                androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                androidx.compose.ui.node.NodeChain r0 = r3.this$0
                androidx.compose.ui.node.NodeChain$Logger r0 = androidx.compose.ui.node.NodeChain.access$getLogger$p(r0)
                if (r0 == 0) goto L21
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r1 = r3.before
                int r2 = r3.offset
                int r2 = r2 + r5
                java.lang.Object[] r1 = r1.getContent()
                r1 = r1[r2]
                androidx.compose.ui.Modifier$Element r1 = (androidx.compose.ui.Modifier.Element) r1
                r0.nodeRemoved(r5, r1, r4)
            L21:
                r5 = 2
                int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
                int r0 = r4.getKindSet$ui_release()
                r5 = r5 & r0
                if (r5 == 0) goto L4f
                androidx.compose.ui.node.NodeCoordinator r5 = r4.getCoordinator$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                androidx.compose.ui.node.NodeCoordinator r0 = r5.getWrappedBy$ui_release()
                androidx.compose.ui.node.NodeCoordinator r5 = r5.getWrapped$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                if (r0 != 0) goto L42
                goto L45
            L42:
                r0.setWrapped$ui_release(r5)
            L45:
                r5.setWrappedBy$ui_release(r0)
                androidx.compose.ui.node.NodeChain r0 = r3.this$0
                androidx.compose.ui.Modifier$Node r1 = r3.node
                androidx.compose.ui.node.NodeChain.access$propagateCoordinator(r0, r1, r5)
            L4f:
                androidx.compose.ui.node.NodeChain r5 = r3.this$0
                androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.NodeChain.access$detachAndRemoveNode(r5, r4)
                r3.node = r4
                return
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public void same(int r8, int r9) {
                r7 = this;
                androidx.compose.ui.Modifier$Node r0 = r7.node
                androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r7.node = r0
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r7.before
                int r1 = r7.offset
                int r1 = r1 + r8
                java.lang.Object[] r0 = r0.getContent()
                r0 = r0[r1]
                r4 = r0
                androidx.compose.ui.Modifier$Element r4 = (androidx.compose.ui.Modifier.Element) r4
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r7.after
                int r1 = r7.offset
                int r1 = r1 + r9
                java.lang.Object[] r0 = r0.getContent()
                r0 = r0[r1]
                r5 = r0
                androidx.compose.ui.Modifier$Element r5 = (androidx.compose.ui.Modifier.Element) r5
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                if (r0 != 0) goto L48
                androidx.compose.ui.node.NodeChain r0 = r7.this$0
                androidx.compose.ui.Modifier$Node r1 = r7.node
                androidx.compose.ui.node.NodeChain.access$updateNode(r0, r4, r5, r1)
                androidx.compose.ui.node.NodeChain r0 = r7.this$0
                androidx.compose.ui.node.NodeChain$Logger r1 = androidx.compose.ui.node.NodeChain.access$getLogger$p(r0)
                if (r1 == 0) goto L5b
                int r0 = r7.offset
                int r2 = r0 + r8
                int r3 = r0 + r9
                androidx.compose.ui.Modifier$Node r6 = r7.node
                r1.nodeUpdated(r2, r3, r4, r5, r6)
                goto L5b
            L48:
                androidx.compose.ui.node.NodeChain r0 = r7.this$0
                androidx.compose.ui.node.NodeChain$Logger r1 = androidx.compose.ui.node.NodeChain.access$getLogger$p(r0)
                if (r1 == 0) goto L5b
                int r0 = r7.offset
                int r2 = r0 + r8
                int r3 = r0 + r9
                androidx.compose.ui.Modifier$Node r6 = r7.node
                r1.nodeReused(r2, r3, r4, r5, r6)
            L5b:
                return
        }

        public final void setAfter(androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r1) {
                r0 = this;
                r0.after = r1
                return
        }

        public final void setBefore(androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r1) {
                r0 = this;
                r0.before = r1
                return
        }

        public final void setNode(androidx.compose.ui.Modifier.Node r1) {
                r0 = this;
                r0.node = r1
                return
        }

        public final void setOffset(int r1) {
                r0 = this;
                r0.offset = r1
                return
        }

        public final void setShouldAttachOnInsert(boolean r1) {
                r0 = this;
                r0.shouldAttachOnInsert = r1
                return
        }
    }

    /* compiled from: NodeChain.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J0\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH&J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J0\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J0\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Logger;", "", "linearDiffAborted", "", "index", "", "prev", "Landroidx/compose/ui/Modifier$Element;", "next", "node", "Landroidx/compose/ui/Modifier$Node;", "nodeInserted", "atIndex", "newIndex", "element", "child", "inserted", "nodeRemoved", "oldIndex", "nodeReused", "nodeUpdated", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Logger {
        void linearDiffAborted(int r1, androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Element r3, androidx.compose.ui.Modifier.Node r4);

        void nodeInserted(int r1, int r2, androidx.compose.ui.Modifier.Element r3, androidx.compose.ui.Modifier.Node r4, androidx.compose.ui.Modifier.Node r5);

        void nodeRemoved(int r1, androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Node r3);

        void nodeReused(int r1, int r2, androidx.compose.ui.Modifier.Element r3, androidx.compose.ui.Modifier.Element r4, androidx.compose.ui.Modifier.Node r5);

        void nodeUpdated(int r1, int r2, androidx.compose.ui.Modifier.Element r3, androidx.compose.ui.Modifier.Element r4, androidx.compose.ui.Modifier.Node r5);
    }

    static {
            return
    }

    public NodeChain(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            r1.<init>()
            r1.layoutNode = r2
            androidx.compose.ui.node.InnerNodeCoordinator r0 = new androidx.compose.ui.node.InnerNodeCoordinator
            r0.<init>(r2)
            r1.innerCoordinator = r0
            r2 = r0
            androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
            r1.outerCoordinator = r2
            androidx.compose.ui.node.TailModifierNode r2 = r0.getTail()
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r1.tail = r2
            r1.head = r2
            return
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier.Node access$createAndInsertNodeAsChild(androidx.compose.ui.node.NodeChain r0, androidx.compose.ui.Modifier.Element r1, androidx.compose.ui.Modifier.Node r2) {
            androidx.compose.ui.Modifier$Node r0 = r0.createAndInsertNodeAsChild(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier.Node access$detachAndRemoveNode(androidx.compose.ui.node.NodeChain r0, androidx.compose.ui.Modifier.Node r1) {
            androidx.compose.ui.Modifier$Node r0 = r0.detachAndRemoveNode(r1)
            return r0
    }

    public static final /* synthetic */ int access$getAggregateChildKindSet(androidx.compose.ui.node.NodeChain r0) {
            int r0 = r0.getAggregateChildKindSet()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.NodeChain.Logger access$getLogger$p(androidx.compose.ui.node.NodeChain r0) {
            androidx.compose.ui.node.NodeChain$Logger r0 = r0.logger
            return r0
    }

    public static final /* synthetic */ void access$propagateCoordinator(androidx.compose.ui.node.NodeChain r0, androidx.compose.ui.Modifier.Node r1, androidx.compose.ui.node.NodeCoordinator r2) {
            r0.propagateCoordinator(r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateNode(androidx.compose.ui.node.NodeChain r0, androidx.compose.ui.Modifier.Element r1, androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Node r3) {
            r0.updateNode(r1, r2, r3)
            return
    }

    private final androidx.compose.ui.Modifier.Node createAndInsertNodeAsChild(androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Node r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.node.ModifierNodeElement
            if (r0 == 0) goto L12
            androidx.compose.ui.node.ModifierNodeElement r2 = (androidx.compose.ui.node.ModifierNodeElement) r2
            androidx.compose.ui.Modifier$Node r2 = r2.create()
            int r0 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFromIncludingDelegates(r2)
            r2.setKindSet$ui_release(r0)
            goto L1a
        L12:
            androidx.compose.ui.node.BackwardsCompatNode r0 = new androidx.compose.ui.node.BackwardsCompatNode
            r0.<init>(r2)
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
        L1a:
            boolean r0 = r2.isAttached()
            if (r0 == 0) goto L25
            java.lang.String r0 = "A ModifierNodeElement cannot return an already attached node from create() "
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L25:
            r0 = 1
            r2.setInsertedNodeAwaitingAttachForInvalidation$ui_release(r0)
            androidx.compose.ui.Modifier$Node r2 = r1.insertChild(r2, r3)
            return r2
    }

    private final androidx.compose.ui.Modifier.Node createAndInsertNodeAsParent(androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Node r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.node.ModifierNodeElement
            if (r0 == 0) goto L12
            androidx.compose.ui.node.ModifierNodeElement r2 = (androidx.compose.ui.node.ModifierNodeElement) r2
            androidx.compose.ui.Modifier$Node r2 = r2.create()
            int r0 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFromIncludingDelegates(r2)
            r2.setKindSet$ui_release(r0)
            goto L1a
        L12:
            androidx.compose.ui.node.BackwardsCompatNode r0 = new androidx.compose.ui.node.BackwardsCompatNode
            r0.<init>(r2)
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
        L1a:
            boolean r0 = r2.isAttached()
            if (r0 == 0) goto L25
            java.lang.String r0 = "createAndInsertNodeAsParent called on an attached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L25:
            r0 = 1
            r2.setInsertedNodeAwaitingAttachForInvalidation$ui_release(r0)
            androidx.compose.ui.Modifier$Node r2 = r1.insertParent(r2, r3)
            return r2
    }

    private final androidx.compose.ui.Modifier.Node detachAndRemoveNode(androidx.compose.ui.Modifier.Node r2) {
            r1 = this;
            boolean r0 = r2.isAttached()
            if (r0 == 0) goto Lf
            androidx.compose.ui.node.NodeKindKt.autoInvalidateRemovedNode(r2)
            r2.runDetachLifecycle$ui_release()
            r2.markAsDetached$ui_release()
        Lf:
            androidx.compose.ui.Modifier$Node r2 = r1.removeNode(r2)
            return r2
    }

    private final int getAggregateChildKindSet() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.head
            int r0 = r0.getAggregateChildKindSet$ui_release()
            return r0
    }

    private final androidx.compose.ui.node.NodeChain.Differ getDiffer(androidx.compose.ui.Modifier.Node r9, int r10, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r11, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r12, boolean r13) {
            r8 = this;
            androidx.compose.ui.node.NodeChain$Differ r0 = r8.cachedDiffer
            if (r0 != 0) goto L13
            androidx.compose.ui.node.NodeChain$Differ r0 = new androidx.compose.ui.node.NodeChain$Differ
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.cachedDiffer = r0
            goto L22
        L13:
            r0.setNode(r9)
            r0.setOffset(r10)
            r0.setBefore(r11)
            r0.setAfter(r12)
            r0.setShouldAttachOnInsert(r13)
        L22:
            return r0
    }

    private final androidx.compose.ui.Modifier.Node insertChild(androidx.compose.ui.Modifier.Node r2, androidx.compose.ui.Modifier.Node r3) {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r3.getChild$ui_release()
            if (r0 == 0) goto Lc
            r0.setParent$ui_release(r2)
            r2.setChild$ui_release(r0)
        Lc:
            r3.setChild$ui_release(r2)
            r2.setParent$ui_release(r3)
            return r2
    }

    private final androidx.compose.ui.Modifier.Node insertParent(androidx.compose.ui.Modifier.Node r2, androidx.compose.ui.Modifier.Node r3) {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r3.getParent$ui_release()
            if (r0 == 0) goto Lc
            r0.setChild$ui_release(r2)
            r2.setParent$ui_release(r0)
        Lc:
            r3.setParent$ui_release(r2)
            r2.setChild$ui_release(r3)
            return r2
    }

    private final boolean isUpdating() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.head
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r1 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    private final androidx.compose.ui.Modifier.Node padChain() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.head
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r1 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            if (r0 == r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 != 0) goto L12
            java.lang.String r0 = "padChain called on already padded chain"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L12:
            androidx.compose.ui.Modifier$Node r0 = r2.head
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r1 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            r0.setParent$ui_release(r1)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r1 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            r1.setChild$ui_release(r0)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    private final void propagateCoordinator(androidx.compose.ui.Modifier.Node r3, androidx.compose.ui.node.NodeCoordinator r4) {
            r2 = this;
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
        L4:
            if (r3 == 0) goto L35
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            if (r3 != r0) goto L20
            androidx.compose.ui.node.LayoutNode r3 = r2.layoutNode
            androidx.compose.ui.node.LayoutNode r3 = r3.getParent$ui_release()
            if (r3 == 0) goto L19
            androidx.compose.ui.node.NodeCoordinator r3 = r3.getInnerCoordinator$ui_release()
            goto L1a
        L19:
            r3 = 0
        L1a:
            r4.setWrappedBy$ui_release(r3)
            r2.outerCoordinator = r4
            goto L35
        L20:
            r0 = 2
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r1 = r3.getKindSet$ui_release()
            r0 = r0 & r1
            if (r0 == 0) goto L2d
            goto L35
        L2d:
            r3.updateCoordinator$ui_release(r4)
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            goto L4
        L35:
            return
    }

    private final androidx.compose.ui.Modifier.Node removeNode(androidx.compose.ui.Modifier.Node r4) {
            r3 = this;
            androidx.compose.ui.Modifier$Node r0 = r4.getChild$ui_release()
            androidx.compose.ui.Modifier$Node r1 = r4.getParent$ui_release()
            r2 = 0
            if (r0 == 0) goto L11
            r0.setParent$ui_release(r1)
            r4.setChild$ui_release(r2)
        L11:
            if (r1 == 0) goto L19
            r1.setChild$ui_release(r0)
            r4.setParent$ui_release(r2)
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            return r1
    }

    private final void structuralUpdate(int r7, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r8, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Element> r9, androidx.compose.ui.Modifier.Node r10, boolean r11) {
            r6 = this;
            r0 = r6
            r1 = r10
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r11
            androidx.compose.ui.node.NodeChain$Differ r10 = r0.getDiffer(r1, r2, r3, r4, r5)
            int r8 = r8.getSize()
            int r8 = r8 - r7
            int r9 = r9.getSize()
            int r9 = r9 - r7
            androidx.compose.ui.node.DiffCallback r10 = (androidx.compose.ui.node.DiffCallback) r10
            androidx.compose.ui.node.MyersDiffKt.executeDiff(r8, r9, r10)
            r6.syncAggregateChildKindSet()
            return
    }

    private final void syncAggregateChildKindSet() {
            r3 = this;
            androidx.compose.ui.Modifier$Node r0 = r3.tail
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            r1 = 0
        L7:
            if (r0 == 0) goto L1c
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r2 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            if (r0 == r2) goto L1c
            int r2 = r0.getKindSet$ui_release()
            r1 = r1 | r2
            r0.setAggregateChildKindSet$ui_release(r1)
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L7
        L1c:
            return
    }

    private final androidx.compose.ui.Modifier.Node trimChain(androidx.compose.ui.Modifier.Node r6) {
            r5 = this;
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            r1 = 1
            r2 = 0
            if (r6 != r0) goto La
            r6 = r1
            goto Lb
        La:
            r6 = r2
        Lb:
            if (r6 != 0) goto L13
            java.lang.String r6 = "trimChain called on already trimmed chain"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r6)
        L13:
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r6 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            if (r6 != 0) goto L1f
            androidx.compose.ui.Modifier$Node r6 = r5.tail
        L1f:
            r0 = 0
            r6.setParent$ui_release(r0)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r3 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            r3.setChild$ui_release(r0)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r3 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            r4 = -1
            r3.setAggregateChildKindSet$ui_release(r4)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r3 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            r3.updateCoordinator$ui_release(r0)
            androidx.compose.ui.node.NodeChainKt$SentinelHead$1 r0 = androidx.compose.ui.node.NodeChainKt.access$getSentinelHead$p()
            if (r6 == r0) goto L40
            goto L41
        L40:
            r1 = r2
        L41:
            if (r1 != 0) goto L49
            java.lang.String r0 = "trimChain did not update the head"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L49:
            return r6
    }

    private final void updateNode(androidx.compose.ui.Modifier.Element r2, androidx.compose.ui.Modifier.Element r3, androidx.compose.ui.Modifier.Node r4) {
            r1 = this;
            boolean r2 = r2 instanceof androidx.compose.ui.node.ModifierNodeElement
            r0 = 1
            if (r2 == 0) goto L1c
            boolean r2 = r3 instanceof androidx.compose.ui.node.ModifierNodeElement
            if (r2 == 0) goto L1c
            androidx.compose.ui.node.ModifierNodeElement r3 = (androidx.compose.ui.node.ModifierNodeElement) r3
            androidx.compose.ui.node.NodeChainKt.access$updateUnsafe(r3, r4)
            boolean r2 = r4.isAttached()
            if (r2 == 0) goto L18
            androidx.compose.ui.node.NodeKindKt.autoInvalidateUpdatedNode(r4)
            goto L33
        L18:
            r4.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(r0)
            goto L33
        L1c:
            boolean r2 = r4 instanceof androidx.compose.ui.node.BackwardsCompatNode
            if (r2 == 0) goto L34
            r2 = r4
            androidx.compose.ui.node.BackwardsCompatNode r2 = (androidx.compose.ui.node.BackwardsCompatNode) r2
            r2.setElement(r3)
            boolean r2 = r4.isAttached()
            if (r2 == 0) goto L30
            androidx.compose.ui.node.NodeKindKt.autoInvalidateUpdatedNode(r4)
            goto L33
        L30:
            r4.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(r0)
        L33:
            return
        L34:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unknown Modifier.Node type"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    /* renamed from: firstFromHead-aLcG6gQ$ui_release  reason: not valid java name */
    public final /* synthetic */ <T> T m5370firstFromHeadaLcG6gQ$ui_release(int r10, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r11) {
            r9 = this;
            int r0 = access$getAggregateChildKindSet(r9)
            r0 = r0 & r10
            r1 = 0
            if (r0 == 0) goto La4
            androidx.compose.ui.Modifier$Node r0 = r9.getHead$ui_release()
        Lc:
            if (r0 == 0) goto La4
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto L97
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r3 = r1
        L1d:
            if (r2 == 0) goto L97
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L36
            java.lang.Object r4 = r11.invoke(r2)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L8f
            return r2
        L36:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L8f
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L8f
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L4d:
            r7 = 1
            if (r4 == 0) goto L8c
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L87
            int r6 = r6 + 1
            if (r6 != r7) goto L60
            r2 = r4
            goto L87
        L60:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L71
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L71:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L7f
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L7e
            r3.add(r2)
        L7e:
            r2 = r1
        L7f:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L87
            r3.add(r4)
        L87:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L4d
        L8c:
            if (r6 != r7) goto L8f
            goto L1d
        L8f:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L97:
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto La4
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto Lc
        La4:
            return r1
    }

    public final androidx.compose.ui.Modifier.Node getHead$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.head
            return r0
    }

    public final androidx.compose.ui.node.InnerNodeCoordinator getInnerCoordinator$ui_release() {
            r1 = this;
            androidx.compose.ui.node.InnerNodeCoordinator r0 = r1.innerCoordinator
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode getLayoutNode() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            return r0
    }

    public final java.util.List<androidx.compose.ui.layout.ModifierInfo> getModifierInfo() {
            r9 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r0 = r9.current
            if (r0 != 0) goto L9
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L9:
            int r1 = r0.getSize()
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.layout.ModifierInfo[] r1 = new androidx.compose.ui.layout.ModifierInfo[r1]
            r3 = 0
            r2.<init>(r1, r3)
            androidx.compose.ui.Modifier$Node r1 = r9.getHead$ui_release()
        L19:
            if (r1 == 0) goto L6e
            androidx.compose.ui.Modifier$Node r4 = r9.getTail$ui_release()
            if (r1 == r4) goto L6e
            androidx.compose.ui.node.NodeCoordinator r4 = r1.getCoordinator$ui_release()
            if (r4 == 0) goto L62
            androidx.compose.ui.node.OwnedLayer r5 = r4.getLayer()
            androidx.compose.ui.node.InnerNodeCoordinator r6 = r9.innerCoordinator
            androidx.compose.ui.node.OwnedLayer r6 = r6.getLayer()
            androidx.compose.ui.Modifier$Node r7 = r1.getChild$ui_release()
            androidx.compose.ui.Modifier$Node r8 = r9.tail
            if (r7 != r8) goto L44
            androidx.compose.ui.node.NodeCoordinator r8 = r1.getCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r7 = r7.getCoordinator$ui_release()
            if (r8 == r7) goto L44
            goto L45
        L44:
            r6 = 0
        L45:
            if (r5 != 0) goto L48
            r5 = r6
        L48:
            androidx.compose.ui.layout.ModifierInfo r6 = new androidx.compose.ui.layout.ModifierInfo
            int r7 = r3 + 1
            java.lang.Object[] r8 = r0.getContent()
            r3 = r8[r3]
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.layout.LayoutCoordinates r4 = (androidx.compose.ui.layout.LayoutCoordinates) r4
            r6.<init>(r3, r4, r5)
            r2.add(r6)
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            r3 = r7
            goto L19
        L62:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "getModifierInfo called on node with no coordinator"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L6e:
            java.util.List r0 = r2.asMutableList()
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getOuterCoordinator$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.outerCoordinator
            return r0
    }

    public final androidx.compose.ui.Modifier.Node getTail$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.tail
            return r0
    }

    public final boolean has$ui_release(int r2) {
            r1 = this;
            int r0 = r1.getAggregateChildKindSet()
            r2 = r2 & r0
            if (r2 == 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    /* renamed from: has-H91voCI$ui_release  reason: not valid java name */
    public final boolean m5371hasH91voCI$ui_release(int r2) {
            r1 = this;
            int r0 = r1.getAggregateChildKindSet()
            r2 = r2 & r0
            if (r2 == 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    /* renamed from: head-H91voCI$ui_release  reason: not valid java name */
    public final /* synthetic */ <T> T m5372headH91voCI$ui_release(int r10) {
            r9 = this;
            int r0 = access$getAggregateChildKindSet(r9)
            r0 = r0 & r10
            r1 = 0
            if (r0 == 0) goto L98
            androidx.compose.ui.Modifier$Node r0 = r9.getHead$ui_release()
        Lc:
            if (r0 == 0) goto L98
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto L8b
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r3 = r1
        L1d:
            if (r2 == 0) goto L8b
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L2a
            return r2
        L2a:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L83
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L83
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L41:
            r7 = 1
            if (r4 == 0) goto L80
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L7b
            int r6 = r6 + 1
            if (r6 != r7) goto L54
            r2 = r4
            goto L7b
        L54:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L65
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L65:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L73
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L72
            r3.add(r2)
        L72:
            r2 = r1
        L73:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L7b
            r3.add(r4)
        L7b:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L41
        L80:
            if (r6 != r7) goto L83
            goto L1d
        L83:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L8b:
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto L98
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto Lc
        L98:
            return r1
    }

    public final void headToTail$ui_release(int r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r4) {
            r2 = this;
            int r0 = access$getAggregateChildKindSet(r2)
            r0 = r0 & r3
            if (r0 != 0) goto L8
            return
        L8:
            androidx.compose.ui.Modifier$Node r0 = r2.getHead$ui_release()
        Lc:
            if (r0 == 0) goto L25
            int r1 = r0.getKindSet$ui_release()
            r1 = r1 & r3
            if (r1 == 0) goto L18
            r4.invoke(r0)
        L18:
            int r1 = r0.getAggregateChildKindSet$ui_release()
            r1 = r1 & r3
            if (r1 != 0) goto L20
            return
        L20:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto Lc
        L25:
            return
    }

    public final void headToTail$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getHead$ui_release()
        L4:
            if (r0 == 0) goto Le
            r2.invoke(r0)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        Le:
            return
    }

    /* renamed from: headToTail-aLcG6gQ$ui_release  reason: not valid java name */
    public final /* synthetic */ <T> void m5373headToTailaLcG6gQ$ui_release(int r10, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r11) {
            r9 = this;
            int r0 = access$getAggregateChildKindSet(r9)
            r0 = r0 & r10
            if (r0 == 0) goto L9b
            androidx.compose.ui.Modifier$Node r0 = r9.getHead$ui_release()
        Lb:
            if (r0 == 0) goto L9b
            r1 = r0
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            int r1 = r0.getKindSet$ui_release()
            r1 = r1 & r10
            if (r1 == 0) goto L8e
            r1 = r0
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            r1 = 0
            r2 = r0
            r3 = r1
        L1d:
            if (r2 == 0) goto L8e
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L2d
            r11.invoke(r2)
            goto L86
        L2d:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L86
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L86
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L44:
            r7 = 1
            if (r4 == 0) goto L83
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L7e
            int r6 = r6 + 1
            if (r6 != r7) goto L57
            r2 = r4
            goto L7e
        L57:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L68
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L68:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L76
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L75
            r3.add(r2)
        L75:
            r2 = r1
        L76:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L7e
            r3.add(r4)
        L7e:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L44
        L83:
            if (r6 != r7) goto L86
            goto L1d
        L86:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L8e:
            int r1 = r0.getAggregateChildKindSet$ui_release()
            r1 = r1 & r10
            if (r1 == 0) goto L9b
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto Lb
        L9b:
            return
    }

    public final void headToTailExclusive$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getHead$ui_release()
        L4:
            if (r0 == 0) goto L14
            androidx.compose.ui.Modifier$Node r1 = r2.getTail$ui_release()
            if (r0 == r1) goto L14
            r3.invoke(r0)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        L14:
            return
    }

    public final void markAsAttached() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getHead$ui_release()
        L4:
            if (r0 == 0) goto Le
            r0.markAsAttached$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        Le:
            return
    }

    public final void markAsDetached$ui_release() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getTail$ui_release()
        L4:
            if (r0 == 0) goto L14
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Lf
            r0.markAsDetached$ui_release()
        Lf:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L4
        L14:
            return
    }

    public final void resetState$ui_release() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getTail$ui_release()
        L4:
            if (r0 == 0) goto L14
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Lf
            r0.reset$ui_release()
        Lf:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L4
        L14:
            r2.runDetachLifecycle$ui_release()
            r2.markAsDetached$ui_release()
            return
    }

    public final void runAttachLifecycle() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getHead$ui_release()
        L4:
            if (r0 == 0) goto L27
            r0.runAttachLifecycle$ui_release()
            boolean r1 = r0.getInsertedNodeAwaitingAttachForInvalidation$ui_release()
            if (r1 == 0) goto L12
            androidx.compose.ui.node.NodeKindKt.autoInvalidateInsertedNode(r0)
        L12:
            boolean r1 = r0.getUpdatedNodeAwaitingAttachForInvalidation$ui_release()
            if (r1 == 0) goto L1b
            androidx.compose.ui.node.NodeKindKt.autoInvalidateUpdatedNode(r0)
        L1b:
            r1 = 0
            r0.setInsertedNodeAwaitingAttachForInvalidation$ui_release(r1)
            r0.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(r1)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        L27:
            return
    }

    public final void runDetachLifecycle$ui_release() {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getTail$ui_release()
        L4:
            if (r0 == 0) goto L14
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Lf
            r0.runDetachLifecycle$ui_release()
        Lf:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L4
        L14:
            return
    }

    public final void syncCoordinators() {
            r5 = this;
            androidx.compose.ui.node.InnerNodeCoordinator r0 = r5.innerCoordinator
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
            androidx.compose.ui.Modifier$Node r1 = r5.tail
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
        La:
            if (r1 == 0) goto L50
            androidx.compose.ui.node.LayoutModifierNode r2 = androidx.compose.ui.node.DelegatableNodeKt.asLayoutModifierNode(r1)
            if (r2 == 0) goto L48
            androidx.compose.ui.node.NodeCoordinator r3 = r1.getCoordinator$ui_release()
            if (r3 == 0) goto L30
            androidx.compose.ui.node.NodeCoordinator r3 = r1.getCoordinator$ui_release()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r3 = (androidx.compose.ui.node.LayoutModifierNodeCoordinator) r3
            androidx.compose.ui.node.LayoutModifierNode r4 = r3.getLayoutModifierNode()
            r3.setLayoutModifierNode$ui_release(r2)
            if (r4 == r1) goto L3d
            r3.onLayoutModifierNodeChanged()
            goto L3d
        L30:
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r3 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator
            androidx.compose.ui.node.LayoutNode r4 = r5.layoutNode
            r3.<init>(r4, r2)
            r2 = r3
            androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
            r1.updateCoordinator$ui_release(r2)
        L3d:
            r2 = r3
            androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
            r0.setWrappedBy$ui_release(r2)
            r3.setWrapped$ui_release(r0)
            r0 = r2
            goto L4b
        L48:
            r1.updateCoordinator$ui_release(r0)
        L4b:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto La
        L50:
            androidx.compose.ui.node.LayoutNode r1 = r5.layoutNode
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            if (r1 == 0) goto L5d
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getInnerCoordinator$ui_release()
            goto L5e
        L5d:
            r1 = 0
        L5e:
            r0.setWrappedBy$ui_release(r1)
            r5.outerCoordinator = r0
            return
    }

    /* renamed from: tail-H91voCI$ui_release  reason: not valid java name */
    public final /* synthetic */ <T> T m5374tailH91voCI$ui_release(int r10) {
            r9 = this;
            int r0 = access$getAggregateChildKindSet(r9)
            r0 = r0 & r10
            r1 = 0
            if (r0 == 0) goto L91
            androidx.compose.ui.Modifier$Node r0 = r9.getTail$ui_release()
        Lc:
            if (r0 == 0) goto L91
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto L8b
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r3 = r1
        L1d:
            if (r2 == 0) goto L8b
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L2a
            return r2
        L2a:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L83
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L83
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L41:
            r7 = 1
            if (r4 == 0) goto L80
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L7b
            int r6 = r6 + 1
            if (r6 != r7) goto L54
            r2 = r4
            goto L7b
        L54:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L65
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L65:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L73
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L72
            r3.add(r2)
        L72:
            r2 = r1
        L73:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L7b
            r3.add(r4)
        L7b:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L41
        L80:
            if (r6 != r7) goto L83
            goto L1d
        L83:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L8b:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto Lc
        L91:
            return r1
    }

    public final void tailToHead$ui_release(int r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r4) {
            r2 = this;
            int r0 = access$getAggregateChildKindSet(r2)
            r0 = r0 & r3
            if (r0 != 0) goto L8
            return
        L8:
            androidx.compose.ui.Modifier$Node r0 = r2.getTail$ui_release()
        Lc:
            if (r0 == 0) goto L1d
            int r1 = r0.getKindSet$ui_release()
            r1 = r1 & r3
            if (r1 == 0) goto L18
            r4.invoke(r0)
        L18:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto Lc
        L1d:
            return
    }

    public final void tailToHead$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getTail$ui_release()
        L4:
            if (r0 == 0) goto Le
            r2.invoke(r0)
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L4
        Le:
            return
    }

    /* renamed from: tailToHead-aLcG6gQ$ui_release  reason: not valid java name */
    public final /* synthetic */ <T> void m5375tailToHeadaLcG6gQ$ui_release(int r10, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r11) {
            r9 = this;
            int r0 = access$getAggregateChildKindSet(r9)
            r0 = r0 & r10
            if (r0 == 0) goto L94
            androidx.compose.ui.Modifier$Node r0 = r9.getTail$ui_release()
        Lb:
            if (r0 == 0) goto L94
            r1 = r0
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            int r1 = r0.getKindSet$ui_release()
            r1 = r1 & r10
            if (r1 == 0) goto L8e
            r1 = r0
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            r1 = 0
            r2 = r0
            r3 = r1
        L1d:
            if (r2 == 0) goto L8e
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L2d
            r11.invoke(r2)
            goto L86
        L2d:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L86
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L86
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L44:
            r7 = 1
            if (r4 == 0) goto L83
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L7e
            int r6 = r6 + 1
            if (r6 != r7) goto L57
            r2 = r4
            goto L7e
        L57:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L68
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L68:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L76
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L75
            r3.add(r2)
        L75:
            r2 = r1
        L76:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L7e
            r3.add(r4)
        L7e:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L44
        L83:
            if (r6 != r7) goto L86
            goto L1d
        L86:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L8e:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto Lb
        L94:
            return
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            androidx.compose.ui.Modifier$Node r1 = r5.head
            androidx.compose.ui.Modifier$Node r2 = r5.tail
            java.lang.String r3 = "]"
            if (r1 != r2) goto L13
            r0.append(r3)
            goto L3c
        L13:
            androidx.compose.ui.Modifier$Node r1 = r5.getHead$ui_release()
        L17:
            if (r1 == 0) goto L3c
            androidx.compose.ui.Modifier$Node r2 = r5.getTail$ui_release()
            if (r1 == r2) goto L3c
            java.lang.String r2 = java.lang.String.valueOf(r1)
            r0.append(r2)
            androidx.compose.ui.Modifier$Node r2 = r1.getChild$ui_release()
            androidx.compose.ui.Modifier$Node r4 = r5.tail
            if (r2 != r4) goto L32
            r0.append(r3)
            goto L3c
        L32:
            java.lang.String r2 = ","
            r0.append(r2)
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L17
        L3c:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final void updateFrom$ui_release(androidx.compose.ui.Modifier r19) {
            r18 = this;
            r6 = r18
            androidx.compose.ui.Modifier$Node r7 = r18.padChain()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r8 = r6.current
            r0 = 0
            if (r8 == 0) goto L10
            int r1 = r8.getSize()
            goto L11
        L10:
            r1 = r0
        L11:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier$Element> r2 = r6.buffer
            r3 = 16
            if (r2 != 0) goto L1e
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Element[] r4 = new androidx.compose.ui.Modifier.Element[r3]
            r2.<init>(r4, r0)
        L1e:
            r4 = r19
            androidx.compose.runtime.collection.MutableVector r9 = androidx.compose.ui.node.NodeChainKt.access$fillVector(r4, r2)
            int r2 = r9.getSize()
            r10 = 0
            java.lang.String r4 = "expected prior modifier list to be non-empty"
            r11 = 1
            if (r2 != r1) goto Lc0
            androidx.compose.ui.Modifier$Node r2 = r7.getChild$ui_release()
            r3 = r2
            r2 = r0
        L34:
            if (r3 == 0) goto L91
            if (r2 >= r1) goto L91
            if (r8 == 0) goto L88
            java.lang.Object[] r5 = r8.getContent()
            r5 = r5[r2]
            r15 = r5
            androidx.compose.ui.Modifier$Element r15 = (androidx.compose.ui.Modifier.Element) r15
            java.lang.Object[] r5 = r9.getContent()
            r5 = r5[r2]
            androidx.compose.ui.Modifier$Element r5 = (androidx.compose.ui.Modifier.Element) r5
            int r12 = androidx.compose.ui.node.NodeChainKt.actionForModifiers(r15, r5)
            if (r12 == 0) goto L7c
            if (r12 == r11) goto L65
            r13 = 2
            if (r12 == r13) goto L57
            goto L75
        L57:
            androidx.compose.ui.node.NodeChain$Logger r12 = r6.logger
            if (r12 == 0) goto L75
            r13 = r2
            r14 = r2
            r16 = r5
            r17 = r3
            r12.nodeReused(r13, r14, r15, r16, r17)
            goto L75
        L65:
            r6.updateNode(r15, r5, r3)
            androidx.compose.ui.node.NodeChain$Logger r12 = r6.logger
            if (r12 == 0) goto L75
            r13 = r2
            r14 = r2
            r16 = r5
            r17 = r3
            r12.nodeUpdated(r13, r14, r15, r16, r17)
        L75:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            int r2 = r2 + 1
            goto L34
        L7c:
            androidx.compose.ui.node.NodeChain$Logger r12 = r6.logger
            if (r12 == 0) goto L83
            r12.linearDiffAborted(r2, r15, r5, r3)
        L83:
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            goto L91
        L88:
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r4)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L91:
            r5 = r3
            if (r2 >= r1) goto L162
            if (r8 == 0) goto Lb7
            if (r5 == 0) goto Lab
            androidx.compose.ui.node.LayoutNode r0 = r6.layoutNode
            boolean r0 = r0.getApplyingModifierOnAttach$ui_release()
            r12 = r0 ^ 1
            r0 = r18
            r1 = r2
            r2 = r8
            r3 = r9
            r4 = r5
            r5 = r12
            r0.structuralUpdate(r1, r2, r3, r4, r5)
            goto Lf2
        Lab:
            java.lang.String r0 = "structuralUpdate requires a non-null tail"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        Lb7:
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r4)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        Lc0:
            androidx.compose.ui.node.LayoutNode r2 = r6.layoutNode
            boolean r2 = r2.getApplyingModifierOnAttach$ui_release()
            if (r2 == 0) goto Lf5
            if (r1 != 0) goto Lf5
            r1 = r7
        Lcb:
            int r2 = r9.getSize()
            if (r0 >= r2) goto Lef
            java.lang.Object[] r2 = r9.getContent()
            r2 = r2[r0]
            r15 = r2
            androidx.compose.ui.Modifier$Element r15 = (androidx.compose.ui.Modifier.Element) r15
            androidx.compose.ui.Modifier$Node r2 = r6.createAndInsertNodeAsChild(r15, r1)
            androidx.compose.ui.node.NodeChain$Logger r12 = r6.logger
            if (r12 == 0) goto Leb
            r13 = 0
            r14 = r0
            r16 = r1
            r17 = r2
            r12.nodeInserted(r13, r14, r15, r16, r17)
        Leb:
            int r0 = r0 + 1
            r1 = r2
            goto Lcb
        Lef:
            r18.syncAggregateChildKindSet()
        Lf2:
            r0 = r11
            goto L162
        Lf5:
            int r1 = r9.getSize()
            if (r1 != 0) goto L147
            if (r8 == 0) goto L13e
            androidx.compose.ui.Modifier$Node r1 = r7.getChild$ui_release()
            r2 = r0
        L102:
            if (r1 == 0) goto L124
            int r3 = r8.getSize()
            if (r2 >= r3) goto L124
            androidx.compose.ui.node.NodeChain$Logger r3 = r6.logger
            if (r3 == 0) goto L119
            java.lang.Object[] r4 = r8.getContent()
            r4 = r4[r2]
            androidx.compose.ui.Modifier$Element r4 = (androidx.compose.ui.Modifier.Element) r4
            r3.nodeRemoved(r2, r4, r1)
        L119:
            androidx.compose.ui.Modifier$Node r1 = r6.detachAndRemoveNode(r1)
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            int r2 = r2 + 1
            goto L102
        L124:
            androidx.compose.ui.node.InnerNodeCoordinator r1 = r6.innerCoordinator
            androidx.compose.ui.node.LayoutNode r2 = r6.layoutNode
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto L133
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getInnerCoordinator$ui_release()
            goto L134
        L133:
            r2 = r10
        L134:
            r1.setWrappedBy$ui_release(r2)
            androidx.compose.ui.node.InnerNodeCoordinator r1 = r6.innerCoordinator
            androidx.compose.ui.node.NodeCoordinator r1 = (androidx.compose.ui.node.NodeCoordinator) r1
            r6.outerCoordinator = r1
            goto L162
        L13e:
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r4)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L147:
            if (r8 != 0) goto L150
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Element[] r1 = new androidx.compose.ui.Modifier.Element[r3]
            r8.<init>(r1, r0)
        L150:
            androidx.compose.ui.node.LayoutNode r0 = r6.layoutNode
            boolean r0 = r0.getApplyingModifierOnAttach$ui_release()
            r5 = r0 ^ 1
            r1 = 0
            r0 = r18
            r2 = r8
            r3 = r9
            r4 = r7
            r0.structuralUpdate(r1, r2, r3, r4, r5)
            goto Lf2
        L162:
            r6.current = r9
            if (r8 == 0) goto L16a
            r8.clear()
            r10 = r8
        L16a:
            r6.buffer = r10
            androidx.compose.ui.Modifier$Node r1 = r6.trimChain(r7)
            r6.head = r1
            if (r0 == 0) goto L177
            r18.syncCoordinators()
        L177:
            return
    }

    public final void useLogger$ui_release(androidx.compose.ui.node.NodeChain.Logger r1) {
            r0 = this;
            r0.logger = r1
            return
    }
}
