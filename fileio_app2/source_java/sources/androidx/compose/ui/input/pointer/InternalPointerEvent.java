package androidx.compose.ui.input.pointer;
/* compiled from: InternalPointerEvent.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "", "changes", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "pointerInputEvent", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/input/pointer/PointerInputEvent;)V", "getChanges", "()Landroidx/collection/LongSparseArray;", "motionEvent", "Landroid/view/MotionEvent;", "getMotionEvent", "()Landroid/view/MotionEvent;", "getPointerInputEvent", "()Landroidx/compose/ui/input/pointer/PointerInputEvent;", "suppressMovementConsumption", "", "getSuppressMovementConsumption", "()Z", "setSuppressMovementConsumption", "(Z)V", "activeHoverEvent", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "activeHoverEvent-0FcD4WY", "(J)Z", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InternalPointerEvent {
    public static final int $stable = 8;
    private final androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> changes;
    private final androidx.compose.ui.input.pointer.PointerInputEvent pointerInputEvent;
    private boolean suppressMovementConsumption;

    static {
            return
    }

    public InternalPointerEvent(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r1, androidx.compose.ui.input.pointer.PointerInputEvent r2) {
            r0 = this;
            r0.<init>()
            r0.changes = r1
            r0.pointerInputEvent = r2
            return
    }

    /* renamed from: activeHoverEvent-0FcD4WY  reason: not valid java name */
    public final boolean m4975activeHoverEvent0FcD4WY(long r8) {
            r7 = this;
            androidx.compose.ui.input.pointer.PointerInputEvent r0 = r7.pointerInputEvent
            java.util.List r0 = r0.getPointers()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L23
            java.lang.Object r4 = r0.get(r3)
            r5 = r4
            androidx.compose.ui.input.pointer.PointerInputEventData r5 = (androidx.compose.ui.input.pointer.PointerInputEventData) r5
            long r5 = r5.m5061getIdJ3iCeTQ()
            boolean r5 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r5, r8)
            if (r5 == 0) goto L20
            goto L24
        L20:
            int r3 = r3 + 1
            goto Lc
        L23:
            r4 = 0
        L24:
            androidx.compose.ui.input.pointer.PointerInputEventData r4 = (androidx.compose.ui.input.pointer.PointerInputEventData) r4
            if (r4 == 0) goto L2c
            boolean r2 = r4.getActiveHover()
        L2c:
            return r2
    }

    public final androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> getChanges() {
            r1 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r1.changes
            return r0
    }

    public final android.view.MotionEvent getMotionEvent() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInputEvent r0 = r1.pointerInputEvent
            android.view.MotionEvent r0 = r0.getMotionEvent()
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerInputEvent getPointerInputEvent() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInputEvent r0 = r1.pointerInputEvent
            return r0
    }

    public final boolean getSuppressMovementConsumption() {
            r1 = this;
            boolean r0 = r1.suppressMovementConsumption
            return r0
    }

    public final void setSuppressMovementConsumption(boolean r1) {
            r0 = this;
            r0.suppressMovementConsumption = r1
            return
    }
}
