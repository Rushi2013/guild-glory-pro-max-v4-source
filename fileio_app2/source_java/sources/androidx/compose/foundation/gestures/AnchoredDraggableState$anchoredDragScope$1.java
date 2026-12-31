package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u0019"}, d2 = {"androidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "distance", "", "getDistance", "()F", "setDistance", "(F)V", "leftBound", "getLeftBound", "()Ljava/lang/Object;", "setLeftBound", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "rightBound", "getRightBound", "setRightBound", "dragTo", "", "newOffset", "lastKnownVelocity", "updateBounds", "isMovingForward", "", "updateIfNeeded", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableState$anchoredDragScope$1 implements androidx.compose.foundation.gestures.AnchoredDragScope {
    private float distance;
    private T leftBound;
    private T rightBound;
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState<T> this$0;

    AnchoredDraggableState$anchoredDragScope$1(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.distance = r1
            return
    }

    @Override // androidx.compose.foundation.gestures.AnchoredDragScope
    public void dragTo(float r3, float r4) {
            r2 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r2.this$0
            float r0 = r0.getOffset()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r2.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState.access$setOffset(r1, r3)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r2.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState.access$setLastVelocity(r1, r4)
            boolean r4 = java.lang.Float.isNaN(r0)
            if (r4 == 0) goto L17
            return
        L17:
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto L1d
            r3 = 1
            goto L1e
        L1d:
            r3 = 0
        L1e:
            r2.updateIfNeeded(r3)
            return
    }

    public final float getDistance() {
            r1 = this;
            float r0 = r1.distance
            return r0
    }

    public final T getLeftBound() {
            r1 = this;
            T r0 = r1.leftBound
            return r0
    }

    public final T getRightBound() {
            r1 = this;
            T r0 = r1.rightBound
            return r0
    }

    public final void setDistance(float r1) {
            r0 = this;
            r0.distance = r1
            return
    }

    public final void setLeftBound(T r1) {
            r0 = this;
            r0.leftBound = r1
            return
    }

    public final void setRightBound(T r1) {
            r0 = this;
            r0.rightBound = r1
            return
    }

    public final void updateBounds(boolean r4) {
            r3 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r0.getAnchors()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            java.lang.Object r1 = r1.getCurrentValue()
            float r0 = r0.positionOf(r1)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            float r1 = r1.getOffset()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L52
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            float r0 = r0.getOffset()
            if (r4 == 0) goto L25
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L27
        L25:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L27:
            float r0 = r0 + r1
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r1 = r1.getAnchors()
            java.lang.Object r0 = r1.closestAnchor(r0, r4)
            if (r0 != 0) goto L3a
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            java.lang.Object r0 = r0.getCurrentValue()
        L3a:
            if (r4 == 0) goto L47
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            java.lang.Object r4 = r4.getCurrentValue()
            r3.leftBound = r4
            r3.rightBound = r0
            goto L88
        L47:
            r3.leftBound = r0
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            java.lang.Object r4 = r4.getCurrentValue()
            r3.rightBound = r4
            goto L88
        L52:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r4 = r4.getAnchors()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            float r0 = r0.getOffset()
            r1 = 0
            java.lang.Object r4 = r4.closestAnchor(r0, r1)
            if (r4 != 0) goto L6b
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            java.lang.Object r4 = r4.getCurrentValue()
        L6b:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r0.getAnchors()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            float r1 = r1.getOffset()
            r2 = 1
            java.lang.Object r0 = r0.closestAnchor(r1, r2)
            if (r0 != 0) goto L84
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            java.lang.Object r0 = r0.getCurrentValue()
        L84:
            r3.leftBound = r4
            r3.rightBound = r0
        L88:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r4 = r4.getAnchors()
            T r0 = r3.leftBound
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r4 = r4.positionOf(r0)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r0.getAnchors()
            T r1 = r3.rightBound
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            float r0 = r0.positionOf(r1)
            float r4 = r4 - r0
            float r4 = java.lang.Math.abs(r4)
            r3.distance = r4
            return
    }

    public final void updateIfNeeded(boolean r4) {
            r3 = this;
            r3.updateBounds(r4)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            float r0 = r0.getOffset()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r1 = r1.getAnchors()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r2 = r3.this$0
            java.lang.Object r2 = r2.getCurrentValue()
            float r1 = r1.positionOf(r2)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r1 = r3.distance
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L4d
            if (r4 == 0) goto L2c
            T r4 = r3.rightBound
            goto L2e
        L2c:
            T r4 = r3.leftBound
        L2e:
            if (r4 != 0) goto L36
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r3.this$0
            java.lang.Object r4 = r4.getCurrentValue()
        L36:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            kotlin.jvm.functions.Function1 r0 = r0.getConfirmValueChange$foundation_release()
            java.lang.Object r0 = r0.invoke(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4d
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState.access$setCurrentValue(r0, r4)
        L4d:
            return
    }
}
