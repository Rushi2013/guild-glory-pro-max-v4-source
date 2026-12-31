package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003Be\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012H\u0010\u0006\u001aD\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0004\u0012\u00028\u00000\u000e0\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\b\u0010!\u001a\u00020\"H\u0016J&\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)R\\\u0010\u0006\u001aD\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0004\u0012\u00028\u00000\u000e0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsNode;", "T", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "state", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "anchors", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/DraggableAnchors;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/material3/internal/AnchoredDraggableState;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/Orientation;)V", "getAnchors", "()Lkotlin/jvm/functions/Function2;", "setAnchors", "(Lkotlin/jvm/functions/Function2;)V", "didLookahead", "", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "setOrientation", "(Landroidx/compose/foundation/gestures/Orientation;)V", "getState", "()Landroidx/compose/material3/internal/AnchoredDraggableState;", "setState", "(Landroidx/compose/material3/internal/AnchoredDraggableState;)V", "onDetach", "", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DraggableAnchorsNode<T> extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> anchors;
    private boolean didLookahead;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private androidx.compose.material3.internal.AnchoredDraggableState<T> state;

    public DraggableAnchorsNode(androidx.compose.material3.internal.AnchoredDraggableState<T> r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r2, androidx.compose.foundation.gestures.Orientation r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.anchors = r2
            r0.orientation = r3
            return
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> getAnchors() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r0 = r1.anchors
            return r0
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final androidx.compose.material3.internal.AnchoredDraggableState<T> getState() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<T> r0 = r1.state
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            boolean r0 = r8.isLookingAhead()
            if (r0 == 0) goto Le
            boolean r0 = r7.didLookahead
            if (r0 != 0) goto L39
        Le:
            int r0 = r9.getWidth()
            int r1 = r9.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r2 = r7.anchors
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r0)
            androidx.compose.ui.unit.Constraints r10 = androidx.compose.ui.unit.Constraints.m6240boximpl(r10)
            java.lang.Object r10 = r2.invoke(r0, r10)
            kotlin.Pair r10 = (kotlin.Pair) r10
            androidx.compose.material3.internal.AnchoredDraggableState<T> r11 = r7.state
            java.lang.Object r0 = r10.getFirst()
            androidx.compose.material3.internal.DraggableAnchors r0 = (androidx.compose.material3.internal.DraggableAnchors) r0
            java.lang.Object r10 = r10.getSecond()
            r11.updateAnchors(r0, r10)
        L39:
            boolean r10 = r8.isLookingAhead()
            if (r10 != 0) goto L46
            boolean r10 = r7.didLookahead
            if (r10 == 0) goto L44
            goto L46
        L44:
            r10 = 0
            goto L47
        L46:
            r10 = 1
        L47:
            r7.didLookahead = r10
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.material3.internal.DraggableAnchorsNode$measure$1 r10 = new androidx.compose.material3.internal.DraggableAnchorsNode$measure$1
            r10.<init>(r8, r7, r9)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            r0 = 0
            r1.didLookahead = r0
            return
    }

    public final void setAnchors(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r1) {
            r0 = this;
            r0.anchors = r1
            return
    }

    public final void setOrientation(androidx.compose.foundation.gestures.Orientation r1) {
            r0 = this;
            r0.orientation = r1
            return
    }

    public final void setState(androidx.compose.material3.internal.AnchoredDraggableState<T> r1) {
            r0 = this;
            r0.state = r1
            return
    }
}
