package androidx.compose.ui.layout;
/* compiled from: SubcomposeLayout.kt */
@kotlin.Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0003cdeB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J%\u0010+\u001a\u00020,2\u001d\u0010-\u001a\u0019\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010.¢\u0006\u0002\b2J!\u00103\u001a\u0002012\u0006\u00104\u001a\u0002012\u000e\b\u0004\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0082\bJ\u0010\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0010H\u0002J\b\u0010:\u001a\u000207H\u0002J\u000e\u0010;\u001a\u0002072\u0006\u0010<\u001a\u00020\u0010J\b\u0010=\u001a\u000207H\u0002J\u0006\u0010>\u001a\u000207J\u0012\u0010?\u001a\u0004\u0018\u00010\u00182\u0006\u00109\u001a\u00020\u0010H\u0002J\u0017\u0010@\u001a\u0002072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020706H\u0082\bJ\u0006\u0010A\u001a\u000207J\u0010\u0010B\u001a\u0002072\u0006\u0010C\u001a\u00020DH\u0002J\"\u0010E\u001a\u0002072\u0006\u0010F\u001a\u00020\u00102\u0006\u0010G\u001a\u00020\u00102\b\b\u0002\u0010H\u001a\u00020\u0010H\u0002J\b\u0010I\u001a\u000207H\u0016J\b\u0010J\u001a\u000207H\u0016J\b\u0010K\u001a\u000207H\u0016J0\u0010L\u001a\b\u0012\u0004\u0012\u00020N0M2\b\u0010O\u001a\u0004\u0018\u00010\u00182\u0011\u0010P\u001a\r\u0012\u0004\u0012\u00020706¢\u0006\u0002\bQH\u0002¢\u0006\u0002\u0010RJ(\u0010S\u001a\u00020\u001d2\b\u0010O\u001a\u0004\u0018\u00010\u00182\u0011\u0010P\u001a\r\u0012\u0004\u0012\u00020706¢\u0006\u0002\bQ¢\u0006\u0002\u0010TJ\u0018\u0010U\u001a\u0002072\u0006\u0010V\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u0014H\u0002J2\u0010U\u001a\u0002072\u0006\u0010V\u001a\u00020\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00182\u0011\u0010P\u001a\r\u0012\u0004\u0012\u00020706¢\u0006\u0002\bQH\u0002¢\u0006\u0002\u0010XJ.\u0010U\u001a\b\u0012\u0004\u0012\u00020N0M2\b\u0010O\u001a\u0004\u0018\u00010\u00182\u0011\u0010P\u001a\r\u0012\u0004\u0012\u00020706¢\u0006\u0002\bQ¢\u0006\u0002\u0010RJB\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010\\\u001a\u00020\u00032\u0006\u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020\n2\u0011\u0010_\u001a\r\u0012\u0004\u0012\u00020706¢\u0006\u0002\bQH\u0002¢\u0006\u0002\u0010`J\u0014\u0010a\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u0018H\u0002J\f\u0010b\u001a\u000207*\u00020\u0003H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00060\u001aR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u001e\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00030\u0013j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0003`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00060$R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010%\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00030\u0013j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0003`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006f"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "root", "Landroidx/compose/ui/node/LayoutNode;", "slotReusePolicy", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "NoIntrinsicsMessage", "", "compositionContext", "Landroidx/compose/runtime/CompositionContext;", "getCompositionContext", "()Landroidx/compose/runtime/CompositionContext;", "setCompositionContext", "(Landroidx/compose/runtime/CompositionContext;)V", "currentIndex", "", "currentPostLookaheadIndex", "nodeToNodeState", "Ljava/util/HashMap;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "Lkotlin/collections/HashMap;", "postLookaheadComposedSlotIds", "Landroidx/compose/runtime/collection/MutableVector;", "", "postLookaheadMeasureScope", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "postLookaheadPrecomposeSlotHandleMap", "", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "precomposeMap", "precomposedCount", "reusableCount", "reusableSlotIdsSet", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "scope", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "slotIdToNode", "value", "getSlotReusePolicy", "()Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "setSlotReusePolicy", "(Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "createMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "createMeasureResult", "result", "placeChildrenBlock", "Lkotlin/Function0;", "", "createNodeAt", "index", "disposeCurrentNodes", "disposeOrReuseStartingFromIndex", "startIndex", "disposeUnusedSlotsInPostLookahead", "forceRecomposeChildren", "getSlotIdAtIndex", "ignoreRemeasureRequests", "makeSureStateIsConsistent", "markActiveNodesAsReused", "deactivate", "", "move", "from", "to", "count", "onDeactivate", "onRelease", "onReuse", "postLookaheadSubcompose", "", "Landroidx/compose/ui/layout/Measurable;", "slotId", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "precompose", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "subcompose", "node", "nodeState", "(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "subcomposeInto", "Landroidx/compose/runtime/ReusableComposition;", "existing", "container", "reuseContent", "parent", "composable", "(Landroidx/compose/runtime/ReusableComposition;Landroidx/compose/ui/node/LayoutNode;ZLandroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/ReusableComposition;", "takeNodeFromReusables", "resetLayoutState", "NodeState", "PostLookaheadMeasureScopeImpl", "Scope", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeSubcompositionsState implements androidx.compose.runtime.ComposeNodeLifecycleCallback {
    public static final int $stable = 8;
    private final java.lang.String NoIntrinsicsMessage;
    private androidx.compose.runtime.CompositionContext compositionContext;
    private int currentIndex;
    private int currentPostLookaheadIndex;
    private final java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState> nodeToNodeState;
    private final androidx.compose.runtime.collection.MutableVector<java.lang.Object> postLookaheadComposedSlotIds;
    private final androidx.compose.ui.layout.LayoutNodeSubcompositionsState.PostLookaheadMeasureScopeImpl postLookaheadMeasureScope;
    private final java.util.Map<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle> postLookaheadPrecomposeSlotHandleMap;
    private final java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> precomposeMap;
    private int precomposedCount;
    private int reusableCount;
    private final androidx.compose.ui.layout.SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet;
    private final androidx.compose.ui.node.LayoutNode root;
    private final androidx.compose.ui.layout.LayoutNodeSubcompositionsState.Scope scope;
    private final java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> slotIdToNode;
    private androidx.compose.ui.layout.SubcomposeSlotReusePolicy slotReusePolicy;

    /* compiled from: SubcomposeLayout.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001B.\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR'\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "", "slotId", "content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "composition", "Landroidx/compose/runtime/ReusableComposition;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/ReusableComposition;)V", "value", "", "active", "getActive", "()Z", "setActive", "(Z)V", "activeState", "Landroidx/compose/runtime/MutableState;", "getActiveState", "()Landroidx/compose/runtime/MutableState;", "setActiveState", "(Landroidx/compose/runtime/MutableState;)V", "getComposition", "()Landroidx/compose/runtime/ReusableComposition;", "setComposition", "(Landroidx/compose/runtime/ReusableComposition;)V", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "forceRecompose", "getForceRecompose", "setForceRecompose", "forceReuse", "getForceReuse", "setForceReuse", "getSlotId", "()Ljava/lang/Object;", "setSlotId", "(Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class NodeState {
        private androidx.compose.runtime.MutableState<java.lang.Boolean> activeState;
        private androidx.compose.runtime.ReusableComposition composition;
        private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> content;
        private boolean forceRecompose;
        private boolean forceReuse;
        private java.lang.Object slotId;

        public NodeState(java.lang.Object r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2, androidx.compose.runtime.ReusableComposition r3) {
                r0 = this;
                r0.<init>()
                r0.slotId = r1
                r0.content = r2
                r0.composition = r3
                r1 = 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r2 = 0
                r3 = 2
                androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
                r0.activeState = r1
                return
        }

        public /* synthetic */ NodeState(java.lang.Object r1, kotlin.jvm.functions.Function2 r2, androidx.compose.runtime.ReusableComposition r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r0 = this;
                r4 = r4 & 4
                if (r4 == 0) goto L5
                r3 = 0
            L5:
                r0.<init>(r1, r2, r3)
                return
        }

        public final boolean getActive() {
                r1 = this;
                androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.activeState
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        public final androidx.compose.runtime.MutableState<java.lang.Boolean> getActiveState() {
                r1 = this;
                androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.activeState
                return r0
        }

        public final androidx.compose.runtime.ReusableComposition getComposition() {
                r1 = this;
                androidx.compose.runtime.ReusableComposition r0 = r1.composition
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getContent() {
                r1 = this;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r0 = r1.content
                return r0
        }

        public final boolean getForceRecompose() {
                r1 = this;
                boolean r0 = r1.forceRecompose
                return r0
        }

        public final boolean getForceReuse() {
                r1 = this;
                boolean r0 = r1.forceReuse
                return r0
        }

        public final java.lang.Object getSlotId() {
                r1 = this;
                java.lang.Object r0 = r1.slotId
                return r0
        }

        public final void setActive(boolean r2) {
                r1 = this;
                androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.activeState
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                r0.setValue(r2)
                return
        }

        public final void setActiveState(androidx.compose.runtime.MutableState<java.lang.Boolean> r1) {
                r0 = this;
                r0.activeState = r1
                return
        }

        public final void setComposition(androidx.compose.runtime.ReusableComposition r1) {
                r0 = this;
                r0.composition = r1
                return
        }

        public final void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1) {
                r0 = this;
                r0.content = r1
                return
        }

        public final void setForceRecompose(boolean r1) {
                r0 = this;
                r0.forceRecompose = r1
                return
        }

        public final void setForceReuse(boolean r1) {
                r0 = this;
                r0.forceReuse = r1
                return
        }

        public final void setSlotId(java.lang.Object r1) {
                r0 = this;
                r0.slotId = r1
                return
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003Je\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u00172\u001b\b\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001a¢\u0006\u0002\b\u001d2\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0002\b\u001dH\u0096\u0001JH\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u00172\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0002\b\u001dH\u0096\u0001J0\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\b\u0010#\u001a\u0004\u0018\u00010$2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u001c0&¢\u0006\u0002\b'H\u0016¢\u0006\u0002\u0010(J\u0017\u0010)\u001a\u00020\u0014*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010)\u001a\u00020\u0014*\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020**\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001a\u00100\u001a\u00020**\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u001a\u00100\u001a\u00020**\u00020\u0014H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00105J\u0017\u00106\u001a\u000207*\u000208H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u0005*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b<\u00104J\u0017\u0010;\u001a\u00020\u0005*\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b=\u00102J\r\u0010>\u001a\u00020?*\u00020@H\u0097\u0001J\u0017\u0010A\u001a\u000208*\u000207H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010:J\u0017\u0010C\u001a\u00020-*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001a\u0010C\u001a\u00020-*\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010EJ\u001a\u0010C\u001a\u00020-*\u00020\u0014H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006H"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "", "()Z", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "subcompose", "", "Landroidx/compose/ui/layout/Measurable;", "slotId", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class PostLookaheadMeasureScopeImpl implements androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope {
        private final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState.Scope $$delegate_0;
        final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState this$0;

        public PostLookaheadMeasureScopeImpl(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r1 = androidx.compose.ui.layout.LayoutNodeSubcompositionsState.access$getScope$p(r1)
                r0.$$delegate_0 = r1
                return
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r0 = r0.getDensity()
                return r0
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r0 = r0.getFontScale()
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public boolean isLookingAhead() {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                boolean r0 = r0.isLookingAhead()
                return r0
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public androidx.compose.ui.layout.MeasureResult layout(int r2, int r3, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r5) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                androidx.compose.ui.layout.MeasureResult r2 = r0.layout(r2, r3, r4, r5)
                return r2
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public androidx.compose.ui.layout.MeasureResult layout(int r7, int r8, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r11) {
                r6 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r6.$$delegate_0
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                androidx.compose.ui.layout.MeasureResult r7 = r0.layout(r1, r2, r3, r4, r5)
                return r7
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx--R2X_6o */
        public int mo366roundToPxR2X_6o(long r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                int r2 = r0.mo366roundToPxR2X_6o(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx-0680j_4 */
        public int mo367roundToPx0680j_4(float r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                int r2 = r0.mo367roundToPx0680j_4(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public java.util.List<androidx.compose.ui.layout.Measurable> subcompose(java.lang.Object r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.this$0
                java.util.HashMap r0 = androidx.compose.ui.layout.LayoutNodeSubcompositionsState.access$getSlotIdToNode$p(r0)
                java.lang.Object r0 = r0.get(r2)
                androidx.compose.ui.node.LayoutNode r0 = (androidx.compose.ui.node.LayoutNode) r0
                if (r0 == 0) goto L13
                java.util.List r0 = r0.getChildMeasurables$ui_release()
                goto L14
            L13:
                r0 = 0
            L14:
                if (r0 == 0) goto L17
                return r0
            L17:
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.this$0
                java.util.List r2 = androidx.compose.ui.layout.LayoutNodeSubcompositionsState.access$postLookaheadSubcompose(r0, r2, r3)
                return r2
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toDp-GaN1DYA */
        public float mo368toDpGaN1DYA(long r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r2 = r0.mo368toDpGaN1DYA(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public float mo369toDpu2uoSUM(float r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r2 = r0.mo369toDpu2uoSUM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public float mo370toDpu2uoSUM(int r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r2 = r0.mo370toDpu2uoSUM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDpSize-k-rfVVM */
        public long mo371toDpSizekrfVVM(long r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                long r2 = r0.mo371toDpSizekrfVVM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx--R2X_6o */
        public float mo372toPxR2X_6o(long r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r2 = r0.mo372toPxR2X_6o(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx-0680j_4 */
        public float mo373toPx0680j_4(float r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                float r2 = r0.mo373toPx0680j_4(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSize-XkaWNTQ */
        public long mo374toSizeXkaWNTQ(long r2) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r1.$$delegate_0
                long r2 = r0.mo374toSizeXkaWNTQ(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toSp-0xMU5do */
        public long mo375toSp0xMU5do(float r3) {
                r2 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r2.$$delegate_0
                long r0 = r0.mo375toSp0xMU5do(r3)
                return r0
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public long mo376toSpkPz2Gy4(float r3) {
                r2 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r2.$$delegate_0
                long r0 = r0.mo376toSpkPz2Gy4(r3)
                return r0
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public long mo377toSpkPz2Gy4(int r3) {
                r2 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r2.$$delegate_0
                long r0 = r0.mo377toSpkPz2Gy4(r3)
                return r0
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180\u001b2\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001e¢\u0006\u0002\b!2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020 0\u001e¢\u0006\u0002\b!H\u0016J0\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\b\u0010'\u001a\u0004\u0018\u00010(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020 0*¢\u0006\u0002\b+H\u0016¢\u0006\u0002\u0010,R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006-"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "density", "", "getDensity", "()F", "setDensity", "(F)V", "fontScale", "getFontScale", "setFontScale", "isLookingAhead", "", "()Z", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "subcompose", "", "Landroidx/compose/ui/layout/Measurable;", "slotId", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class Scope implements androidx.compose.ui.layout.SubcomposeMeasureScope {
        private float density;
        private float fontScale;
        private androidx.compose.ui.unit.LayoutDirection layoutDirection;
        final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState this$0;

        public Scope(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
                r0.layoutDirection = r1
                return
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
                r1 = this;
                float r0 = r1.density
                return r0
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
                r1 = this;
                float r0 = r1.fontScale
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
                r1 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
                return r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public boolean isLookingAhead() {
                r2 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.layout.LayoutNodeSubcompositionsState.access$getRoot$p(r0)
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r0 == r1) goto L1f
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.layout.LayoutNodeSubcompositionsState.access$getRoot$p(r0)
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                if (r0 != r1) goto L1d
                goto L1f
            L1d:
                r0 = 0
                goto L20
            L1f:
                r0 = 1
            L20:
                return r0
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public androidx.compose.ui.layout.MeasureResult layout(int r10, int r11, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r14) {
                r9 = this;
                r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r1 = r10 & r0
                if (r1 != 0) goto Lb
                r0 = r0 & r11
                if (r0 != 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 != 0) goto L30
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Size("
                r0.<init>(r1)
                java.lang.StringBuilder r0 = r0.append(r10)
                java.lang.String r1 = " x "
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r11)
                java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L30:
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope$layout$1 r0 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope$layout$1
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r7 = r9.this$0
                r1 = r0
                r2 = r10
                r3 = r11
                r4 = r12
                r5 = r13
                r6 = r9
                r8 = r14
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                androidx.compose.ui.layout.MeasureResult r0 = (androidx.compose.ui.layout.MeasureResult) r0
                return r0
        }

        public void setDensity(float r1) {
                r0 = this;
                r0.density = r1
                return
        }

        public void setFontScale(float r1) {
                r0 = this;
                r0.fontScale = r1
                return
        }

        public void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
                r0 = this;
                r0.layoutDirection = r1
                return
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public java.util.List<androidx.compose.ui.layout.Measurable> subcompose(java.lang.Object r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
                r1 = this;
                androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.this$0
                java.util.List r2 = r0.subcompose(r2, r3)
                return r2
        }
    }

    static {
            return
    }

    public LayoutNodeSubcompositionsState(androidx.compose.ui.node.LayoutNode r2, androidx.compose.ui.layout.SubcomposeSlotReusePolicy r3) {
            r1 = this;
            r1.<init>()
            r1.root = r2
            r1.slotReusePolicy = r3
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.nodeToNodeState = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.slotIdToNode = r2
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r2 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope
            r2.<init>(r1)
            r1.scope = r2
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl r2 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl
            r2.<init>(r1)
            r1.postLookaheadMeasureScope = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.precomposeMap = r2
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet r2 = new androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet
            r3 = 0
            r0 = 1
            r2.<init>(r3, r0, r3)
            r1.reusableSlotIdsSet = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Map r2 = (java.util.Map) r2
            r1.postLookaheadPrecomposeSlotHandleMap = r2
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0 = 0
            r2.<init>(r3, r0)
            r1.postLookaheadComposedSlotIds = r2
            java.lang.String r2 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."
            r1.NoIntrinsicsMessage = r2
            return
    }

    public static final /* synthetic */ void access$disposeUnusedSlotsInPostLookahead(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            r0.disposeUnusedSlotsInPostLookahead()
            return
    }

    public static final /* synthetic */ int access$getCurrentIndex$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            int r0 = r0.currentIndex
            return r0
    }

    public static final /* synthetic */ int access$getCurrentPostLookaheadIndex$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            int r0 = r0.currentPostLookaheadIndex
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getPostLookaheadComposedSlotIds$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            androidx.compose.runtime.collection.MutableVector<java.lang.Object> r0 = r0.postLookaheadComposedSlotIds
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState.PostLookaheadMeasureScopeImpl access$getPostLookaheadMeasureScope$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl r0 = r0.postLookaheadMeasureScope
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getPrecomposeMap$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r0.precomposeMap
            return r0
    }

    public static final /* synthetic */ int access$getPrecomposedCount$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            int r0 = r0.precomposedCount
            return r0
    }

    public static final /* synthetic */ int access$getReusableCount$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            int r0 = r0.reusableCount
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayoutNode access$getRoot$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            androidx.compose.ui.node.LayoutNode r0 = r0.root
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState.Scope access$getScope$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope r0 = r0.scope
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getSlotIdToNode$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0) {
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r0.slotIdToNode
            return r0
    }

    public static final /* synthetic */ void access$move(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1, int r2, int r3) {
            r0.move(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.util.List access$postLookaheadSubcompose(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.util.List r0 = r0.postLookaheadSubcompose(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setCurrentIndex$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1) {
            r0.currentIndex = r1
            return
    }

    public static final /* synthetic */ void access$setCurrentPostLookaheadIndex$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1) {
            r0.currentPostLookaheadIndex = r1
            return
    }

    public static final /* synthetic */ void access$setPrecomposedCount$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1) {
            r0.precomposedCount = r1
            return
    }

    public static final /* synthetic */ void access$setReusableCount$p(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1) {
            r0.reusableCount = r1
            return
    }

    private final androidx.compose.ui.layout.MeasureResult createMeasureResult(androidx.compose.ui.layout.MeasureResult r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasureResult$1 r0 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasureResult$1
            r0.<init>(r2, r3)
            androidx.compose.ui.layout.MeasureResult r0 = (androidx.compose.ui.layout.MeasureResult) r0
            return r0
    }

    private final androidx.compose.ui.node.LayoutNode createNodeAt(int r6) {
            r5 = this;
            androidx.compose.ui.node.LayoutNode r0 = new androidx.compose.ui.node.LayoutNode
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = 0
            r0.<init>(r3, r4, r1, r2)
            androidx.compose.ui.node.LayoutNode r1 = r5.root
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r1, r3)
            androidx.compose.ui.node.LayoutNode r2 = r5.root
            r2.insertAt$ui_release(r6, r0)
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r1, r4)
            return r0
    }

    private final void disposeCurrentNodes() {
            r3 = this;
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            r1 = 1
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r1)
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r1 = r3.nodeToNodeState
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L28
            java.lang.Object r2 = r1.next()
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r2 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r2
            androidx.compose.runtime.ReusableComposition r2 = r2.getComposition()
            if (r2 == 0) goto L12
            r2.dispose()
            goto L12
        L28:
            androidx.compose.ui.node.LayoutNode r1 = r3.root
            r1.removeAll$ui_release()
            r1 = 0
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r1)
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r0 = r3.nodeToNodeState
            r0.clear()
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r3.slotIdToNode
            r0.clear()
            r3.precomposedCount = r1
            r3.reusableCount = r1
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r3.precomposeMap
            r0.clear()
            r3.makeSureStateIsConsistent()
            return
    }

    private final void disposeUnusedSlotsInPostLookahead() {
            r2 = this;
            java.util.Map<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle> r0 = r2.postLookaheadPrecomposeSlotHandleMap
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1 r1 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.collections.CollectionsKt.removeAll(r0, r1)
            return
    }

    private final java.lang.Object getSlotIdAtIndex(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r0 = r1.nodeToNodeState
            java.lang.Object r2 = r0.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r2 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r2
            java.lang.Object r2 = r2.getSlotId()
            return r2
    }

    private final void ignoreRemeasureRequests(kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.root
            r1 = 1
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r1)
            r3.invoke()
            r3 = 0
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r3)
            return
    }

    private final void markActiveNodesAsReused(boolean r12) {
            r11 = this;
            r0 = 0
            r11.precomposedCount = r0
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r1 = r11.precomposeMap
            r1.clear()
            androidx.compose.ui.node.LayoutNode r1 = r11.root
            java.util.List r1 = r1.getFoldedChildren$ui_release()
            int r1 = r1.size()
            int r2 = r11.reusableCount
            if (r2 == r1) goto L82
            r11.reusableCount = r1
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r3 = r2.getCurrentThreadSnapshot()
            r4 = 0
            if (r3 == 0) goto L26
            kotlin.jvm.functions.Function1 r5 = r3.getReadObserver()
            goto L27
        L26:
            r5 = r4
        L27:
            androidx.compose.runtime.snapshots.Snapshot r6 = r2.makeCurrentNonObservable(r3)
            r7 = r0
        L2c:
            if (r7 >= r1) goto L72
            androidx.compose.ui.node.LayoutNode r8 = r11.root     // Catch: java.lang.Throwable -> L7d
            java.util.List r8 = r8.getFoldedChildren$ui_release()     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> L7d
            androidx.compose.ui.node.LayoutNode r8 = (androidx.compose.ui.node.LayoutNode) r8     // Catch: java.lang.Throwable -> L7d
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r9 = r11.nodeToNodeState     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r9 = r9.get(r8)     // Catch: java.lang.Throwable -> L7d
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r9 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r9     // Catch: java.lang.Throwable -> L7d
            if (r9 == 0) goto L6f
            boolean r10 = r9.getActive()     // Catch: java.lang.Throwable -> L7d
            if (r10 == 0) goto L6f
            r11.resetLayoutState(r8)     // Catch: java.lang.Throwable -> L7d
            if (r12 == 0) goto L65
            androidx.compose.runtime.ReusableComposition r8 = r9.getComposition()     // Catch: java.lang.Throwable -> L7d
            if (r8 == 0) goto L58
            r8.deactivate()     // Catch: java.lang.Throwable -> L7d
        L58:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L7d
            r10 = 2
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r4, r10, r4)     // Catch: java.lang.Throwable -> L7d
            r9.setActiveState(r8)     // Catch: java.lang.Throwable -> L7d
            goto L68
        L65:
            r9.setActive(r0)     // Catch: java.lang.Throwable -> L7d
        L68:
            androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 r8 = androidx.compose.ui.layout.SubcomposeLayoutKt.access$getReusedSlotId$p()     // Catch: java.lang.Throwable -> L7d
            r9.setSlotId(r8)     // Catch: java.lang.Throwable -> L7d
        L6f:
            int r7 = r7 + 1
            goto L2c
        L72:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7d
            r2.restoreNonObservable(r3, r6, r5)
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r12 = r11.slotIdToNode
            r12.clear()
            goto L82
        L7d:
            r12 = move-exception
            r2.restoreNonObservable(r3, r6, r5)
            throw r12
        L82:
            r11.makeSureStateIsConsistent()
            return
    }

    private final void move(int r3, int r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.root
            r1 = 1
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r1)
            androidx.compose.ui.node.LayoutNode r1 = r2.root
            r1.move$ui_release(r3, r4, r5)
            r3 = 0
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r0, r3)
            return
    }

    static /* synthetic */ void move$default(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0, int r1, int r2, int r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            r0.move(r1, r2, r3)
            return
    }

    private final java.util.List<androidx.compose.ui.layout.Measurable> postLookaheadSubcompose(java.lang.Object r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10) {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<java.lang.Object> r0 = r8.postLookaheadComposedSlotIds
            int r0 = r0.getSize()
            int r1 = r8.currentPostLookaheadIndex
            if (r0 < r1) goto L7e
            androidx.compose.runtime.collection.MutableVector<java.lang.Object> r0 = r8.postLookaheadComposedSlotIds
            int r0 = r0.getSize()
            int r1 = r8.currentPostLookaheadIndex
            if (r0 != r1) goto L1a
            androidx.compose.runtime.collection.MutableVector<java.lang.Object> r0 = r8.postLookaheadComposedSlotIds
            r0.add(r9)
            goto L1f
        L1a:
            androidx.compose.runtime.collection.MutableVector<java.lang.Object> r0 = r8.postLookaheadComposedSlotIds
            r0.set(r1, r9)
        L1f:
            int r0 = r8.currentPostLookaheadIndex
            r1 = 1
            int r0 = r0 + r1
            r8.currentPostLookaheadIndex = r0
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r8.precomposeMap
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.containsKey(r9)
            if (r0 != 0) goto L52
            androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r10 = r8.precompose(r9, r10)
            java.util.Map<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle> r0 = r8.postLookaheadPrecomposeSlotHandleMap
            r0.put(r9, r10)
            androidx.compose.ui.node.LayoutNode r10 = r8.root
            androidx.compose.ui.node.LayoutNode$LayoutState r10 = r10.getLayoutState$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
            if (r10 != r0) goto L48
            androidx.compose.ui.node.LayoutNode r10 = r8.root
            r10.requestLookaheadRelayout$ui_release(r1)
            goto L52
        L48:
            androidx.compose.ui.node.LayoutNode r2 = r8.root
            r6 = 6
            r7 = 0
            r3 = 1
            r4 = 0
            r5 = 0
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
        L52:
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r10 = r8.precomposeMap
            java.lang.Object r9 = r10.get(r9)
            androidx.compose.ui.node.LayoutNode r9 = (androidx.compose.ui.node.LayoutNode) r9
            if (r9 == 0) goto L79
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r9 = r9.getMeasurePassDelegate$ui_release()
            java.util.List r9 = r9.getChildDelegates$ui_release()
            int r10 = r9.size()
            r0 = 0
        L69:
            if (r0 >= r10) goto L77
            java.lang.Object r1 = r9.get(r0)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r1 = (androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate) r1
            r1.markDetachedFromParentLookaheadPass$ui_release()
            int r0 = r0 + 1
            goto L69
        L77:
            if (r9 != 0) goto L7d
        L79:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L7d:
            return r9
        L7e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    private final void resetLayoutState(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r3.getMeasurePassDelegate$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r0.setMeasuredByParent$ui_release(r1)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
            if (r3 == 0) goto L14
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r3.setMeasuredByParent$ui_release(r0)
        L14:
            return
    }

    private final void subcompose(androidx.compose.ui.node.LayoutNode r14, androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState r15) {
            r13 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            androidx.compose.ui.node.LayoutNode r4 = r13.root     // Catch: java.lang.Throwable -> L59
            r5 = 1
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r4, r5)     // Catch: java.lang.Throwable -> L59
            kotlin.jvm.functions.Function2 r6 = r15.getContent()     // Catch: java.lang.Throwable -> L59
            androidx.compose.runtime.ReusableComposition r8 = r15.getComposition()     // Catch: java.lang.Throwable -> L59
            androidx.compose.runtime.CompositionContext r11 = r13.compositionContext     // Catch: java.lang.Throwable -> L59
            if (r11 == 0) goto L4d
            boolean r10 = r15.getForceReuse()     // Catch: java.lang.Throwable -> L59
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1 r7 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1     // Catch: java.lang.Throwable -> L59
            r7.<init>(r15, r6)     // Catch: java.lang.Throwable -> L59
            r6 = -1750409193(0xffffffff97aae017, float:-1.1042561E-24)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r6, r5, r7)     // Catch: java.lang.Throwable -> L59
            r12 = r5
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12     // Catch: java.lang.Throwable -> L59
            r7 = r13
            r9 = r14
            androidx.compose.runtime.ReusableComposition r14 = r7.subcomposeInto(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L59
            r15.setComposition(r14)     // Catch: java.lang.Throwable -> L59
            r14 = 0
            r15.setForceReuse(r14)     // Catch: java.lang.Throwable -> L59
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r4, r14)     // Catch: java.lang.Throwable -> L59
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L59
            r0.restoreNonObservable(r1, r3, r2)
            return
        L4d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L59
            java.lang.String r15 = "parent composition reference not set"
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> L59
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L59
            throw r14     // Catch: java.lang.Throwable -> L59
        L59:
            r14 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r14
    }

    private final void subcompose(androidx.compose.ui.node.LayoutNode r9, java.lang.Object r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11) {
            r8 = this;
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r0 = r8.nodeToNodeState
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r9)
            if (r1 != 0) goto L1d
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r1 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState
            androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt r2 = androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r2.m5165getLambda1$ui_release()
            r6 = 4
            r7 = 0
            r5 = 0
            r2 = r1
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r0.put(r9, r1)
        L1d:
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r1 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r1
            androidx.compose.runtime.ReusableComposition r10 = r1.getComposition()
            if (r10 == 0) goto L2a
            boolean r10 = r10.getHasInvalidations()
            goto L2b
        L2a:
            r10 = 1
        L2b:
            kotlin.jvm.functions.Function2 r0 = r1.getContent()
            if (r0 != r11) goto L39
            if (r10 != 0) goto L39
            boolean r10 = r1.getForceRecompose()
            if (r10 == 0) goto L43
        L39:
            r1.setContent(r11)
            r8.subcompose(r9, r1)
            r9 = 0
            r1.setForceRecompose(r9)
        L43:
            return
    }

    private final androidx.compose.runtime.ReusableComposition subcomposeInto(androidx.compose.runtime.ReusableComposition r2, androidx.compose.ui.node.LayoutNode r3, boolean r4, androidx.compose.runtime.CompositionContext r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            r1 = this;
            if (r2 == 0) goto L8
            boolean r0 = r2.isDisposed()
            if (r0 == 0) goto Lc
        L8:
            androidx.compose.runtime.ReusableComposition r2 = androidx.compose.ui.platform.Wrapper_androidKt.createSubcomposition(r3, r5)
        Lc:
            if (r4 != 0) goto L12
            r2.setContent(r6)
            goto L15
        L12:
            r2.setContentWithReuse(r6)
        L15:
            return r2
    }

    private final androidx.compose.ui.node.LayoutNode takeNodeFromReusables(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.reusableCount
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.node.LayoutNode r0 = r9.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            int r0 = r0.size()
            int r2 = r9.precomposedCount
            int r0 = r0 - r2
            int r2 = r9.reusableCount
            int r2 = r0 - r2
            r3 = 1
            int r0 = r0 - r3
            r4 = r0
        L1a:
            r5 = -1
            if (r4 < r2) goto L2c
            java.lang.Object r6 = r9.getSlotIdAtIndex(r4)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)
            if (r6 == 0) goto L29
            r6 = r4
            goto L2d
        L29:
            int r4 = r4 + (-1)
            goto L1a
        L2c:
            r6 = r5
        L2d:
            if (r6 != r5) goto L69
        L2f:
            if (r0 < r2) goto L68
            androidx.compose.ui.node.LayoutNode r4 = r9.root
            java.util.List r4 = r4.getFoldedChildren$ui_release()
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r7 = r9.nodeToNodeState
            java.lang.Object r4 = r7.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r4 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r4
            java.lang.Object r7 = r4.getSlotId()
            androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 r8 = androidx.compose.ui.layout.SubcomposeLayoutKt.access$getReusedSlotId$p()
            if (r7 == r8) goto L62
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r7 = r9.slotReusePolicy
            java.lang.Object r8 = r4.getSlotId()
            boolean r7 = r7.areCompatible(r10, r8)
            if (r7 == 0) goto L5f
            goto L62
        L5f:
            int r0 = r0 + (-1)
            goto L2f
        L62:
            r4.setSlotId(r10)
            r4 = r0
            r6 = r4
            goto L69
        L68:
            r4 = r0
        L69:
            if (r6 != r5) goto L6c
            goto La0
        L6c:
            if (r4 == r2) goto L71
            r9.move(r4, r2, r3)
        L71:
            int r10 = r9.reusableCount
            int r10 = r10 + r5
            r9.reusableCount = r10
            androidx.compose.ui.node.LayoutNode r10 = r9.root
            java.util.List r10 = r10.getFoldedChildren$ui_release()
            java.lang.Object r10 = r10.get(r2)
            androidx.compose.ui.node.LayoutNode r10 = (androidx.compose.ui.node.LayoutNode) r10
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r0 = r9.nodeToNodeState
            java.lang.Object r0 = r0.get(r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r0 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r4 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r1, r4, r1)
            r0.setActiveState(r1)
            r0.setForceReuse(r3)
            r0.setForceRecompose(r3)
            r1 = r10
        La0:
            return r1
    }

    public final androidx.compose.ui.layout.MeasurePolicy createMeasurePolicy(kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r3) {
            r2 = this;
            java.lang.String r0 = r2.NoIntrinsicsMessage
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1 r1 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
            r1.<init>(r2, r3, r0)
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            return r1
    }

    public final void disposeOrReuseStartingFromIndex(int r14) {
            r13 = this;
            r0 = 0
            r13.reusableCount = r0
            androidx.compose.ui.node.LayoutNode r1 = r13.root
            java.util.List r1 = r1.getFoldedChildren$ui_release()
            int r1 = r1.size()
            int r2 = r13.precomposedCount
            int r1 = r1 - r2
            r2 = 1
            int r1 = r1 - r2
            if (r14 > r1) goto Lab
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet r3 = r13.reusableSlotIdsSet
            r3.clear()
            if (r14 > r1) goto L2a
            r3 = r14
        L1c:
            java.lang.Object r4 = r13.getSlotIdAtIndex(r3)
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet r5 = r13.reusableSlotIdsSet
            r5.add$ui_release(r4)
            if (r3 == r1) goto L2a
            int r3 = r3 + 1
            goto L1c
        L2a:
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r3 = r13.slotReusePolicy
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet r4 = r13.reusableSlotIdsSet
            r3.getSlotsToRetain(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r4 = r3.getCurrentThreadSnapshot()
            if (r4 == 0) goto L3e
            kotlin.jvm.functions.Function1 r5 = r4.getReadObserver()
            goto L3f
        L3e:
            r5 = 0
        L3f:
            androidx.compose.runtime.snapshots.Snapshot r6 = r3.makeCurrentNonObservable(r4)
            r7 = r0
        L44:
            if (r1 < r14) goto L9f
            androidx.compose.ui.node.LayoutNode r8 = r13.root     // Catch: java.lang.Throwable -> La6
            java.util.List r8 = r8.getFoldedChildren$ui_release()     // Catch: java.lang.Throwable -> La6
            java.lang.Object r8 = r8.get(r1)     // Catch: java.lang.Throwable -> La6
            androidx.compose.ui.node.LayoutNode r8 = (androidx.compose.ui.node.LayoutNode) r8     // Catch: java.lang.Throwable -> La6
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r9 = r13.nodeToNodeState     // Catch: java.lang.Throwable -> La6
            java.lang.Object r9 = r9.get(r8)     // Catch: java.lang.Throwable -> La6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> La6
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r9 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r9     // Catch: java.lang.Throwable -> La6
            java.lang.Object r10 = r9.getSlotId()     // Catch: java.lang.Throwable -> La6
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy$SlotIdsSet r11 = r13.reusableSlotIdsSet     // Catch: java.lang.Throwable -> La6
            boolean r11 = r11.contains(r10)     // Catch: java.lang.Throwable -> La6
            if (r11 == 0) goto L7c
            int r11 = r13.reusableCount     // Catch: java.lang.Throwable -> La6
            int r11 = r11 + r2
            r13.reusableCount = r11     // Catch: java.lang.Throwable -> La6
            boolean r11 = r9.getActive()     // Catch: java.lang.Throwable -> La6
            if (r11 == 0) goto L97
            r13.resetLayoutState(r8)     // Catch: java.lang.Throwable -> La6
            r9.setActive(r0)     // Catch: java.lang.Throwable -> La6
            r7 = r2
            goto L97
        L7c:
            androidx.compose.ui.node.LayoutNode r11 = r13.root     // Catch: java.lang.Throwable -> La6
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r11, r2)     // Catch: java.lang.Throwable -> La6
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r12 = r13.nodeToNodeState     // Catch: java.lang.Throwable -> La6
            r12.remove(r8)     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.ReusableComposition r8 = r9.getComposition()     // Catch: java.lang.Throwable -> La6
            if (r8 == 0) goto L8f
            r8.dispose()     // Catch: java.lang.Throwable -> La6
        L8f:
            androidx.compose.ui.node.LayoutNode r8 = r13.root     // Catch: java.lang.Throwable -> La6
            r8.removeAt$ui_release(r1, r2)     // Catch: java.lang.Throwable -> La6
            androidx.compose.ui.node.LayoutNode.access$setIgnoreRemeasureRequests$p(r11, r0)     // Catch: java.lang.Throwable -> La6
        L97:
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r8 = r13.slotIdToNode     // Catch: java.lang.Throwable -> La6
            r8.remove(r10)     // Catch: java.lang.Throwable -> La6
            int r1 = r1 + (-1)
            goto L44
        L9f:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La6
            r3.restoreNonObservable(r4, r6, r5)
            r0 = r7
            goto Lab
        La6:
            r14 = move-exception
            r3.restoreNonObservable(r4, r6, r5)
            throw r14
        Lab:
            if (r0 == 0) goto Lb2
            androidx.compose.runtime.snapshots.Snapshot$Companion r14 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r14.sendApplyNotifications()
        Lb2:
            r13.makeSureStateIsConsistent()
            return
    }

    public final void forceRecomposeChildren() {
            r7 = this;
            androidx.compose.ui.node.LayoutNode r0 = r7.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            int r0 = r0.size()
            int r1 = r7.reusableCount
            if (r1 == r0) goto L43
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r0 = r7.nodeToNodeState
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r1 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r1
            r2 = 1
            r1.setForceRecompose(r2)
            goto L1a
        L31:
            androidx.compose.ui.node.LayoutNode r0 = r7.root
            boolean r0 = r0.getMeasurePending$ui_release()
            if (r0 != 0) goto L43
            androidx.compose.ui.node.LayoutNode r1 = r7.root
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
        L43:
            return
    }

    public final androidx.compose.runtime.CompositionContext getCompositionContext() {
            r1 = this;
            androidx.compose.runtime.CompositionContext r0 = r1.compositionContext
            return r0
    }

    public final androidx.compose.ui.layout.SubcomposeSlotReusePolicy getSlotReusePolicy() {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r0 = r1.slotReusePolicy
            return r0
    }

    public final void makeSureStateIsConsistent() {
            r3 = this;
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            int r0 = r0.size()
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r1 = r3.nodeToNodeState
            int r1 = r1.size()
            if (r1 != r0) goto L82
            int r1 = r3.reusableCount
            int r1 = r0 - r1
            int r2 = r3.precomposedCount
            int r1 = r1 - r2
            if (r1 < 0) goto L51
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r3.precomposeMap
            int r0 = r0.size()
            int r1 = r3.precomposedCount
            if (r0 != r1) goto L26
            return
        L26:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Incorrect state. Precomposed children "
            r0.<init>(r1)
            int r1 = r3.precomposedCount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Map size "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r1 = r3.precomposeMap
            int r1 = r1.size()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L51:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Incorrect state. Total children "
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ". Reusable children "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.reusableCount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Precomposed children "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.precomposedCount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L82:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Inconsistency between the count of nodes tracked by the state ("
            r1.<init>(r2)
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState> r2 = r3.nodeToNodeState
            int r2 = r2.size()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") and the children count on the SubcomposeLayout ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "). Are you trying to use the state of the disposed SubcomposeLayout?"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onDeactivate() {
            r1 = this;
            r0 = 1
            r1.markActiveNodesAsReused(r0)
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onRelease() {
            r0 = this;
            r0.disposeCurrentNodes()
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onReuse() {
            r1 = this;
            r0 = 0
            r1.markActiveNodesAsReused(r0)
            return
    }

    public final androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle precompose(java.lang.Object r6, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7) {
            r5 = this;
            androidx.compose.ui.node.LayoutNode r0 = r5.root
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$1 r6 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$1
            r6.<init>()
            androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r6 = (androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle) r6
            return r6
        L10:
            r5.makeSureStateIsConsistent()
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r5.slotIdToNode
            boolean r0 = r0.containsKey(r6)
            if (r0 != 0) goto L69
            java.util.Map<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle> r0 = r5.postLookaheadPrecomposeSlotHandleMap
            r0.remove(r6)
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r0 = r5.precomposeMap
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r6)
            if (r1 != 0) goto L64
            androidx.compose.ui.node.LayoutNode r1 = r5.takeNodeFromReusables(r6)
            r2 = 1
            if (r1 == 0) goto L4e
            androidx.compose.ui.node.LayoutNode r3 = r5.root
            java.util.List r3 = r3.getFoldedChildren$ui_release()
            int r3 = r3.indexOf(r1)
            androidx.compose.ui.node.LayoutNode r4 = r5.root
            java.util.List r4 = r4.getFoldedChildren$ui_release()
            int r4 = r4.size()
            r5.move(r3, r4, r2)
            int r3 = r5.precomposedCount
            int r3 = r3 + r2
            r5.precomposedCount = r3
            goto L61
        L4e:
            androidx.compose.ui.node.LayoutNode r1 = r5.root
            java.util.List r1 = r1.getFoldedChildren$ui_release()
            int r1 = r1.size()
            androidx.compose.ui.node.LayoutNode r1 = r5.createNodeAt(r1)
            int r3 = r5.precomposedCount
            int r3 = r3 + r2
            r5.precomposedCount = r3
        L61:
            r0.put(r6, r1)
        L64:
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            r5.subcompose(r1, r6, r7)
        L69:
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2 r7 = new androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2
            r7.<init>(r5, r6)
            androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r7 = (androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle) r7
            return r7
    }

    public final void setCompositionContext(androidx.compose.runtime.CompositionContext r1) {
            r0 = this;
            r0.compositionContext = r1
            return
    }

    public final void setSlotReusePolicy(androidx.compose.ui.layout.SubcomposeSlotReusePolicy r7) {
            r6 = this;
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r0 = r6.slotReusePolicy
            if (r0 == r7) goto L14
            r6.slotReusePolicy = r7
            r7 = 0
            r6.markActiveNodesAsReused(r7)
            androidx.compose.ui.node.LayoutNode r0 = r6.root
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r0, r1, r2, r3, r4, r5)
        L14:
            return
    }

    public final java.util.List<androidx.compose.ui.layout.Measurable> subcompose(java.lang.Object r12, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r13) {
            r11 = this;
            r11.makeSureStateIsConsistent()
            androidx.compose.ui.node.LayoutNode r0 = r11.root
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1e
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
            if (r0 == r1) goto L1e
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
            if (r0 == r1) goto L1e
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
            if (r0 != r1) goto L1c
            goto L1e
        L1c:
            r1 = r2
            goto L1f
        L1e:
            r1 = r3
        L1f:
            if (r1 != 0) goto L27
            java.lang.String r1 = "subcompose can only be used inside the measure or layout blocks"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L27:
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r1 = r11.slotIdToNode
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r4 = r1.get(r12)
            if (r4 != 0) goto L5e
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r4 = r11.precomposeMap
            java.lang.Object r4 = r4.remove(r12)
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            if (r4 == 0) goto L4e
            int r5 = r11.precomposedCount
            if (r5 <= 0) goto L40
            r2 = r3
        L40:
            if (r2 != 0) goto L47
            java.lang.String r2 = "Check failed."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L47:
            int r2 = r11.precomposedCount
            int r2 = r2 + (-1)
            r11.precomposedCount = r2
            goto L5b
        L4e:
            androidx.compose.ui.node.LayoutNode r2 = r11.takeNodeFromReusables(r12)
            if (r2 != 0) goto L5a
            int r2 = r11.currentIndex
            androidx.compose.ui.node.LayoutNode r2 = r11.createNodeAt(r2)
        L5a:
            r4 = r2
        L5b:
            r1.put(r12, r4)
        L5e:
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            androidx.compose.ui.node.LayoutNode r1 = r11.root
            java.util.List r1 = r1.getFoldedChildren$ui_release()
            int r2 = r11.currentIndex
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r2)
            if (r1 == r4) goto La5
            androidx.compose.ui.node.LayoutNode r1 = r11.root
            java.util.List r1 = r1.getFoldedChildren$ui_release()
            int r6 = r1.indexOf(r4)
            int r7 = r11.currentIndex
            if (r6 < r7) goto L86
            if (r7 == r6) goto La5
            r9 = 4
            r10 = 0
            r8 = 0
            r5 = r11
            move$default(r5, r6, r7, r8, r9, r10)
            goto La5
        L86:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Key \""
            r13.<init>(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        La5:
            int r1 = r11.currentIndex
            int r1 = r1 + r3
            r11.currentIndex = r1
            r11.subcompose(r4, r12, r13)
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            if (r0 == r12) goto Lbb
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
            if (r0 != r12) goto Lb6
            goto Lbb
        Lb6:
            java.util.List r12 = r4.getChildLookaheadMeasurables$ui_release()
            goto Lbf
        Lbb:
            java.util.List r12 = r4.getChildMeasurables$ui_release()
        Lbf:
            return r12
    }
}
