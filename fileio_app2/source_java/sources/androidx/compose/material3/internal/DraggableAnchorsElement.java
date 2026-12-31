package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002Be\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012H\u0010\u0006\u001aD\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0004\u0012\u00028\u00000\u000e0\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\f\u0010\u001d\u001a\u00020\u001b*\u00020\u001eH\u0016RP\u0010\u0006\u001aD\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0004\u0012\u00028\u00000\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsElement;", "T", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/internal/DraggableAnchorsNode;", "state", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "anchors", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/DraggableAnchors;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/material3/internal/AnchoredDraggableState;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/Orientation;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DraggableAnchorsElement<T> extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.internal.DraggableAnchorsNode<T>> {
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> anchors;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final androidx.compose.material3.internal.AnchoredDraggableState<T> state;

    public DraggableAnchorsElement(androidx.compose.material3.internal.AnchoredDraggableState<T> r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r2, androidx.compose.foundation.gestures.Orientation r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.anchors = r2
            r0.orientation = r3
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getAnchors$p(androidx.compose.material3.internal.DraggableAnchorsElement r0) {
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r0 = r0.anchors
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.Orientation access$getOrientation$p(androidx.compose.material3.internal.DraggableAnchorsElement r0) {
            androidx.compose.foundation.gestures.Orientation r0 = r0.orientation
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.internal.AnchoredDraggableState access$getState$p(androidx.compose.material3.internal.DraggableAnchorsElement r0) {
            androidx.compose.material3.internal.AnchoredDraggableState<T> r0 = r0.state
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.internal.DraggableAnchorsNode<T> create() {
            r4 = this;
            androidx.compose.material3.internal.DraggableAnchorsNode r0 = new androidx.compose.material3.internal.DraggableAnchorsNode
            androidx.compose.material3.internal.AnchoredDraggableState<T> r1 = r4.state
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r2 = r4.anchors
            androidx.compose.foundation.gestures.Orientation r3 = r4.orientation
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node create() {
            r1 = this;
            androidx.compose.material3.internal.DraggableAnchorsNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.internal.DraggableAnchorsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.internal.AnchoredDraggableState<T> r1 = r4.state
            androidx.compose.material3.internal.DraggableAnchorsElement r5 = (androidx.compose.material3.internal.DraggableAnchorsElement) r5
            androidx.compose.material3.internal.AnchoredDraggableState<T> r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r1 = r4.anchors
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r3 = r5.anchors
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r5 = r5.orientation
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<T> r0 = r2.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r1 = r2.anchors
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.Orientation r1 = r2.orientation
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto Le
            androidx.compose.material3.internal.DraggableAnchorsElement$inspectableProperties$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.material3.internal.DraggableAnchorsElement$inspectableProperties$$inlined$debugInspectorInfo$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L11
        Le:
            androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L11:
            return
    }

    public void update(androidx.compose.material3.internal.DraggableAnchorsNode<T> r2) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<T> r0 = r1.state
            r2.setState(r0)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.Constraints, kotlin.Pair<androidx.compose.material3.internal.DraggableAnchors<T>, T>> r0 = r1.anchors
            r2.setAnchors(r0)
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            r2.setOrientation(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.Modifier.Node r1) {
            r0 = this;
            androidx.compose.material3.internal.DraggableAnchorsNode r1 = (androidx.compose.material3.internal.DraggableAnchorsNode) r1
            r0.update(r1)
            return
    }
}
