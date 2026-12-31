package androidx.compose.ui.input.pointer;
/* compiled from: PointerInteropFilter.android.kt */
@kotlin.Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\tH\u0016J*\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0014\u001a\u00020\tH\u0002R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"androidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "shareWithSiblings", "", "getShareWithSiblings", "()Z", "state", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "dispatchToView", "", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "onCancel", "onPointerEvent", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "reset", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInteropFilter$pointerInputFilter$1 extends androidx.compose.ui.input.pointer.PointerInputFilter {
    private androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState state;
    final /* synthetic */ androidx.compose.ui.input.pointer.PointerInteropFilter this$0;

    PointerInteropFilter$pointerInputFilter$1(androidx.compose.ui.input.pointer.PointerInteropFilter r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Unknown
            r0.state = r1
            return
    }

    public static final /* synthetic */ void access$setState$p(androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1 r0, androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState r1) {
            r0.state = r1
            return
    }

    private final void dispatchToView(androidx.compose.ui.input.pointer.PointerEvent r7) {
            r6 = this;
            java.util.List r0 = r7.getChanges()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            java.lang.String r4 = "layoutCoordinates not set"
            if (r3 >= r1) goto L4f
            java.lang.Object r5 = r0.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            boolean r5 = r5.isConsumed()
            if (r5 == 0) goto L4c
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = r6.state
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Dispatching
            if (r0 != r1) goto L47
            androidx.compose.ui.layout.LayoutCoordinates r0 = r6.getLayoutCoordinates$ui_release()
            if (r0 == 0) goto L3d
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            long r0 = r0.mo5186localToRootMKHz9U(r1)
            androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2 r2 = new androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
            androidx.compose.ui.input.pointer.PointerInteropFilter r3 = r6.this$0
            r2.<init>(r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.input.pointer.PointerInteropUtils_androidKt.m5105toCancelMotionEventScoped4ec7I(r7, r0, r2)
            goto L47
        L3d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = r4.toString()
            r7.<init>(r0)
            throw r7
        L47:
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r7 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.NotDispatching
            r6.state = r7
            goto L95
        L4c:
            int r3 = r3 + 1
            goto La
        L4f:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r6.getLayoutCoordinates$ui_release()
            if (r1 == 0) goto L96
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
            long r3 = r1.mo5186localToRootMKHz9U(r3)
            androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3 r1 = new androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
            androidx.compose.ui.input.pointer.PointerInteropFilter r5 = r6.this$0
            r1.<init>(r6, r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.input.pointer.PointerInteropUtils_androidKt.m5106toMotionEventScoped4ec7I(r7, r3, r1)
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = r6.state
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r3 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Dispatching
            if (r1 != r3) goto L95
            int r1 = r0.size()
        L75:
            if (r2 >= r1) goto L83
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            r3.consume()
            int r2 = r2 + 1
            goto L75
        L83:
            androidx.compose.ui.input.pointer.InternalPointerEvent r7 = r7.getInternalPointerEvent$ui_release()
            if (r7 != 0) goto L8a
            goto L95
        L8a:
            androidx.compose.ui.input.pointer.PointerInteropFilter r0 = r6.this$0
            boolean r0 = r0.getDisallowIntercept$ui_release()
            r0 = r0 ^ 1
            r7.setSuppressMovementConsumption(r0)
        L95:
            return
        L96:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = r4.toString()
            r7.<init>(r0)
            throw r7
    }

    private final void reset() {
            r2 = this;
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Unknown
            r2.state = r0
            androidx.compose.ui.input.pointer.PointerInteropFilter r0 = r2.this$0
            r1 = 0
            r0.setDisallowIntercept$ui_release(r1)
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public boolean getShareWithSiblings() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public void onCancel() {
            r4 = this;
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = r4.state
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Dispatching
            if (r0 != r1) goto L19
            long r0 = android.os.SystemClock.uptimeMillis()
            androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1 r2 = new androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
            androidx.compose.ui.input.pointer.PointerInteropFilter r3 = r4.this$0
            r2.<init>(r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.input.pointer.PointerInteropUtils_androidKt.emptyCancelMotionEventScope(r0, r2)
            r4.reset()
        L19:
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo5070onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r5, androidx.compose.ui.input.pointer.PointerEventPass r6, long r7) {
            r4 = this;
            java.util.List r7 = r5.getChanges()
            androidx.compose.ui.input.pointer.PointerInteropFilter r8 = r4.this$0
            boolean r8 = r8.getDisallowIntercept$ui_release()
            r0 = 0
            if (r8 != 0) goto L2c
            int r8 = r7.size()
            r1 = r0
        L12:
            if (r1 >= r8) goto L2a
            java.lang.Object r2 = r7.get(r1)
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r2)
            if (r3 != 0) goto L2c
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r2)
            if (r2 == 0) goto L27
            goto L2c
        L27:
            int r1 = r1 + 1
            goto L12
        L2a:
            r8 = r0
            goto L2d
        L2c:
            r8 = 1
        L2d:
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = r4.state
            androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r2 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.NotDispatching
            if (r1 == r2) goto L45
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            if (r6 != r1) goto L3c
            if (r8 == 0) goto L3c
            r4.dispatchToView(r5)
        L3c:
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            if (r6 != r1) goto L45
            if (r8 != 0) goto L45
            r4.dispatchToView(r5)
        L45:
            androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            if (r6 != r5) goto L62
            int r5 = r7.size()
        L4d:
            if (r0 >= r5) goto L5f
            java.lang.Object r6 = r7.get(r0)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r6)
            if (r6 != 0) goto L5c
            goto L62
        L5c:
            int r0 = r0 + 1
            goto L4d
        L5f:
            r4.reset()
        L62:
            return
    }
}
