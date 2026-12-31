package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BI\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0002\u0010\u000fJM\u0010\u0013\u001a\u00020\u00142=\u0010\u0015\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00140\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0016H\u0096@¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b'\u0010#J\b\u0010\u000e\u001a\u00020\bH\u0016JO\u0010(\u001a\u00020\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\u0016\u0010)\u001a\u00020!*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0016\u0010)\u001a\u00020&*\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010+J\u0016\u0010-\u001a\u00020.*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0016\u0010-\u001a\u00020.*\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00100J\u0019\u00102\u001a\u00020!*\u00020.H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020&*\u00020.H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u00104R\u0014\u0010\u0010\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableNode;", "T", "Landroidx/compose/foundation/gestures/DragGestureNode;", "state", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "startDragImmediately", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/OverscrollEffect;Z)V", "isReverseDirection", "()Z", "Ljava/lang/Boolean;", "drag", "", "forEachDelta", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStarted", "startedPosition", "Landroidx/compose/ui/geometry/Offset;", "onDragStarted-k-4lQ0M", "(J)V", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "update", "reverseIfNeeded", "reverseIfNeeded-MK-Hz9U", "(J)J", "reverseIfNeeded-AH228Gc", "toFloat", "", "toFloat-k-4lQ0M", "(J)F", "toFloat-TH1AsA0", "toOffset", "toOffset-tuRUvjQ", "(F)J", "toVelocity", "toVelocity-adjELrA", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableNode<T> extends androidx.compose.foundation.gestures.DragGestureNode {
    private androidx.compose.foundation.gestures.Orientation orientation;
    private androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private java.lang.Boolean reverseDirection;
    private boolean startDragImmediately;
    private androidx.compose.foundation.gestures.AnchoredDraggableState<T> state;

    public AnchoredDraggableNode(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r2, androidx.compose.foundation.gestures.Orientation r3, boolean r4, java.lang.Boolean r5, androidx.compose.foundation.interaction.MutableInteractionSource r6, androidx.compose.foundation.OverscrollEffect r7, boolean r8) {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$getAlwaysDrag$p()
            r1.<init>(r0, r4, r6, r3)
            r1.state = r2
            r1.orientation = r3
            r1.reverseDirection = r5
            r1.overscrollEffect = r7
            r1.startDragImmediately = r8
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.OverscrollEffect access$getOverscrollEffect$p(androidx.compose.foundation.gestures.AnchoredDraggableNode r0) {
            androidx.compose.foundation.OverscrollEffect r0 = r0.overscrollEffect
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState access$getState$p(androidx.compose.foundation.gestures.AnchoredDraggableNode r0) {
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r0.state
            return r0
    }

    /* renamed from: access$reverseIfNeeded-AH228Gc  reason: not valid java name */
    public static final /* synthetic */ long m378access$reverseIfNeededAH228Gc(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, long r1) {
            long r0 = r0.m384reverseIfNeededAH228Gc(r1)
            return r0
    }

    /* renamed from: access$reverseIfNeeded-MK-Hz9U  reason: not valid java name */
    public static final /* synthetic */ long m379access$reverseIfNeededMKHz9U(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, long r1) {
            long r0 = r0.m385reverseIfNeededMKHz9U(r1)
            return r0
    }

    /* renamed from: access$toFloat-TH1AsA0  reason: not valid java name */
    public static final /* synthetic */ float m380access$toFloatTH1AsA0(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, long r1) {
            float r0 = r0.m386toFloatTH1AsA0(r1)
            return r0
    }

    /* renamed from: access$toFloat-k-4lQ0M  reason: not valid java name */
    public static final /* synthetic */ float m381access$toFloatk4lQ0M(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, long r1) {
            float r0 = r0.m387toFloatk4lQ0M(r1)
            return r0
    }

    /* renamed from: access$toOffset-tuRUvjQ  reason: not valid java name */
    public static final /* synthetic */ long m382access$toOffsettuRUvjQ(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, float r1) {
            long r0 = r0.m388toOffsettuRUvjQ(r1)
            return r0
    }

    /* renamed from: access$toVelocity-adjELrA  reason: not valid java name */
    public static final /* synthetic */ long m383access$toVelocityadjELrA(androidx.compose.foundation.gestures.AnchoredDraggableNode r0, float r1) {
            long r0 = r0.m389toVelocityadjELrA(r1)
            return r0
    }

    private final boolean isReverseDirection() {
            r2 = this;
            java.lang.Boolean r0 = r2.reverseDirection
            if (r0 != 0) goto L19
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutDirection(r0)
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 != r1) goto L17
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L17
            r0 = 1
            goto L20
        L17:
            r0 = 0
            goto L20
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
        L20:
            return r0
    }

    /* renamed from: reverseIfNeeded-AH228Gc  reason: not valid java name */
    private final long m384reverseIfNeededAH228Gc(long r2) {
            r1 = this;
            boolean r0 = r1.isReverseDirection()
            if (r0 == 0) goto L9
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto Lb
        L9:
            r0 = 1065353216(0x3f800000, float:1.0)
        Lb:
            long r2 = androidx.compose.ui.unit.Velocity.m6542timesadjELrA(r2, r0)
            return r2
    }

    /* renamed from: reverseIfNeeded-MK-Hz9U  reason: not valid java name */
    private final long m385reverseIfNeededMKHz9U(long r2) {
            r1 = this;
            boolean r0 = r1.isReverseDirection()
            if (r0 == 0) goto L9
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto Lb
        L9:
            r0 = 1065353216(0x3f800000, float:1.0)
        Lb:
            long r2 = androidx.compose.ui.geometry.Offset.m3606timestuRUvjQ(r2, r0)
            return r2
    }

    /* renamed from: toFloat-TH1AsA0  reason: not valid java name */
    private final float m386toFloatTH1AsA0(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
        Lf:
            return r3
    }

    /* renamed from: toFloat-k-4lQ0M  reason: not valid java name */
    private final float m387toFloatk4lQ0M(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
        Lf:
            return r3
    }

    /* renamed from: toOffset-tuRUvjQ  reason: not valid java name */
    private final long m388toOffsettuRUvjQ(float r5) {
            r4 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r2 = 0
            if (r0 != r1) goto L9
            r0 = r5
            goto La
        L9:
            r0 = r2
        La:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r1 != r3) goto L11
            goto L12
        L11:
            r5 = r2
        L12:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r5)
            return r0
    }

    /* renamed from: toVelocity-adjELrA  reason: not valid java name */
    private final long m389toVelocityadjELrA(float r5) {
            r4 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r2 = 0
            if (r0 != r1) goto L9
            r0 = r5
            goto La
        L9:
            r0 = r2
        La:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r1 != r3) goto L11
            goto L12
        L11:
            r5 = r2
        L12:
            long r0 = androidx.compose.ui.unit.VelocityKt.Velocity(r0, r5)
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public java.lang.Object drag(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.state
            androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2
            r2 = 0
            r1.<init>(r7, r6, r2)
            r2 = r1
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r4 = 1
            r5 = 0
            r1 = 0
            r3 = r8
            java.lang.Object r7 = androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L1a
            return r7
        L1a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStarted-k-4lQ0M  reason: not valid java name */
    public void mo390onDragStartedk4lQ0M(long r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStopped-TH1AsA0  reason: not valid java name */
    public void mo391onDragStoppedTH1AsA0(long r8) {
            r7 = this;
            boolean r0 = r7.isAttached()
            if (r0 != 0) goto L7
            return
        L7:
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1
            r2 = 0
            r0.<init>(r7, r8, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
            r1 = this;
            boolean r0 = r1.startDragImmediately
            return r0
    }

    public final void update(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r10, androidx.compose.foundation.gestures.Orientation r11, boolean r12, java.lang.Boolean r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.OverscrollEffect r15, boolean r16) {
            r9 = this;
            r0 = r9
            r1 = r10
            r5 = r11
            r2 = r13
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r3 = r0.state
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            r4 = 1
            if (r3 != 0) goto L11
            r0.state = r1
            r1 = r4
            goto L12
        L11:
            r1 = 0
        L12:
            androidx.compose.foundation.gestures.Orientation r3 = r0.orientation
            if (r3 == r5) goto L19
            r0.orientation = r5
            r1 = r4
        L19:
            java.lang.Boolean r3 = r0.reverseDirection
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r13)
            if (r3 != 0) goto L27
            r0.reverseDirection = r2
            r1 = r16
            r6 = r4
            goto L2a
        L27:
            r6 = r1
            r1 = r16
        L2a:
            r0.startDragImmediately = r1
            r1 = r15
            r0.overscrollEffect = r1
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureNode r1 = (androidx.compose.foundation.gestures.DragGestureNode) r1
            r7 = 1
            r8 = 0
            r2 = 0
            r3 = r12
            r4 = r14
            r5 = r11
            androidx.compose.foundation.gestures.DragGestureNode.update$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
