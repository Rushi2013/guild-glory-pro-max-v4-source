package androidx.compose.ui.layout;
/* compiled from: SubcomposeLayout.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\r\u0010\u001d\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u001eJ(\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00012\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u000f0#¢\u0006\u0002\b$¢\u0006\u0002\u0010%R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0002\b\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012RB\u0010\u0013\u001a0\u0012\u0004\u0012\u00020\r\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\f¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0002\b\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R+\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0002\b\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState;", "", "()V", "maxSlotsToRetainForReuse", "", "(I)V", "slotReusePolicy", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "(Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "_state", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "setCompositionContext", "Lkotlin/Function2;", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/CompositionContext;", "", "Lkotlin/ExtensionFunctionType;", "getSetCompositionContext$ui_release", "()Lkotlin/jvm/functions/Function2;", "setMeasurePolicy", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "getSetMeasurePolicy$ui_release", "setRoot", "getSetRoot$ui_release", "state", "getState", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "forceRecomposeChildren", "forceRecomposeChildren$ui_release", "precompose", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "slotId", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "PrecomposedSlotHandle", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SubcomposeLayoutState {
    public static final int $stable = 8;
    private androidx.compose.ui.layout.LayoutNodeSubcompositionsState _state;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.runtime.CompositionContext, kotlin.Unit> setCompositionContext;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult>, kotlin.Unit> setMeasurePolicy;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.SubcomposeLayoutState, kotlin.Unit> setRoot;
    private final androidx.compose.ui.layout.SubcomposeSlotReusePolicy slotReusePolicy;

    /* compiled from: SubcomposeLayout.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "", "placeablesCount", "", "getPlaceablesCount", "()I", "dispose", "", "premeasure", "index", "constraints", "Landroidx/compose/ui/unit/Constraints;", "premeasure-0kLqBqw", "(IJ)V", "traverseDescendants", "key", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface PrecomposedSlotHandle {
        void dispose();

        default int getPlaceablesCount() {
                r1 = this;
                r0 = 0
                return r0
        }

        /* renamed from: premeasure-0kLqBqw */
        default void mo5201premeasure0kLqBqw(int r1, long r2) {
                r0 = this;
                return
        }

        default void traverseDescendants(java.lang.Object r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.TraversableNode, ? extends androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction> r2) {
                r0 = this;
                return
        }
    }

    static {
            return
    }

    public SubcomposeLayoutState() {
            r1 = this;
            androidx.compose.ui.layout.NoOpSubcomposeSlotReusePolicy r0 = androidx.compose.ui.layout.NoOpSubcomposeSlotReusePolicy.INSTANCE
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r0 = (androidx.compose.ui.layout.SubcomposeSlotReusePolicy) r0
            r1.<init>(r0)
            return
    }

    @kotlin.Deprecated(message = "This constructor is deprecated", replaceWith = @kotlin.ReplaceWith(expression = "SubcomposeLayoutState(SubcomposeSlotReusePolicy(maxSlotsToRetainForReuse))", imports = {"androidx.compose.ui.layout.SubcomposeSlotReusePolicy"}))
    public SubcomposeLayoutState(int r1) {
            r0 = this;
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r1 = androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeSlotReusePolicy(r1)
            r0.<init>(r1)
            return
    }

    public SubcomposeLayoutState(androidx.compose.ui.layout.SubcomposeSlotReusePolicy r1) {
            r0 = this;
            r0.<init>()
            r0.slotReusePolicy = r1
            androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1 r1 = new androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.setRoot = r1
            androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1 r1 = new androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.setCompositionContext = r1
            androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1 r1 = new androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.setMeasurePolicy = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.SubcomposeSlotReusePolicy access$getSlotReusePolicy$p(androidx.compose.ui.layout.SubcomposeLayoutState r0) {
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r0 = r0.slotReusePolicy
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutNodeSubcompositionsState access$getState(androidx.compose.ui.layout.SubcomposeLayoutState r0) {
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r0.getState()
            return r0
    }

    public static final /* synthetic */ void access$set_state$p(androidx.compose.ui.layout.SubcomposeLayoutState r0, androidx.compose.ui.layout.LayoutNodeSubcompositionsState r1) {
            r0._state = r1
            return
    }

    private final androidx.compose.ui.layout.LayoutNodeSubcompositionsState getState() {
            r2 = this;
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r2._state
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "SubcomposeLayoutState is not attached to SubcomposeLayout"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void forceRecomposeChildren$ui_release() {
            r1 = this;
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.getState()
            r0.forceRecomposeChildren()
            return
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.runtime.CompositionContext, kotlin.Unit> getSetCompositionContext$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.runtime.CompositionContext, kotlin.Unit> r0 = r1.setCompositionContext
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult>, kotlin.Unit> getSetMeasurePolicy$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult>, kotlin.Unit> r0 = r1.setMeasurePolicy
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.SubcomposeLayoutState, kotlin.Unit> getSetRoot$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.SubcomposeLayoutState, kotlin.Unit> r0 = r1.setRoot
            return r0
    }

    public final androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle precompose(java.lang.Object r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.getState()
            androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r2 = r0.precompose(r2, r3)
            return r2
    }
}
