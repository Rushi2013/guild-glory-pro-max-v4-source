package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0006\u0010\u001e\u001a\u00020\u001fJM\u0010 \u001a\u00020\u001f2=\u0010!\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u001f0\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0'\u0012\u0006\u0012\u0004\u0018\u00010(0\"H¦@¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u001dH\u0002J\b\u0010+\u001a\u00020\u001fH\u0016J\b\u0010,\u001a\u00020\u001fH\u0016J\u001a\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H&ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u000204H&ø\u0001\u0000¢\u0006\u0004\b5\u00101J*\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u000e\u0010?\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020CH\u0082@¢\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020FH\u0082@¢\u0006\u0002\u0010GJ\b\u0010H\u001a\u00020\u0007H&J\b\u0010I\u001a\u00020\u001fH\u0002JH\u0010J\u001a\u00020\u001f2\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010K\u001a\u00020\u0007R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, d2 = {"Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "canDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "orientationLock", "Landroidx/compose/foundation/gestures/Orientation;", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/Orientation;)V", "_canDrag", "<set-?>", "getCanDrag", "()Lkotlin/jvm/functions/Function1;", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/DragEvent;", "dragInteraction", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "getEnabled", "()Z", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isListeningForEvents", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "disposeInteractionSource", "", "drag", "forEachDelta", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializePointerInputNode", "onCancelPointerInput", "onDetach", "onDragStarted", "startedPosition", "Landroidx/compose/ui/geometry/Offset;", "onDragStarted-k-4lQ0M", "(J)V", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "processDragCancel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragStart", "event", "Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", "(Landroidx/compose/foundation/gestures/DragEvent$DragStarted;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragStop", "Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "(Landroidx/compose/foundation/gestures/DragEvent$DragStopped;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDragImmediately", "startListeningForEvents", "update", "shouldResetPointerInputHandling", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class DragGestureNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> _canDrag;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> canDrag;
    private kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.DragEvent> channel;
    private androidx.compose.foundation.interaction.DragInteraction.Start dragInteraction;
    private boolean enabled;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private boolean isListeningForEvents;
    private androidx.compose.foundation.gestures.Orientation orientationLock;
    private androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputNode;

    static {
            return
    }

    public DragGestureNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, androidx.compose.foundation.gestures.Orientation r4) {
            r0 = this;
            r0.<init>()
            r0.orientationLock = r4
            r0.canDrag = r1
            r0.enabled = r2
            r0.interactionSource = r3
            androidx.compose.foundation.gestures.DragGestureNode$_canDrag$1 r1 = new androidx.compose.foundation.gestures.DragGestureNode$_canDrag$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0._canDrag = r1
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.channels.Channel access$getChannel$p(androidx.compose.foundation.gestures.DragGestureNode r0) {
            kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.DragEvent> r0 = r0.channel
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.Orientation access$getOrientationLock$p(androidx.compose.foundation.gestures.DragGestureNode r0) {
            androidx.compose.foundation.gestures.Orientation r0 = r0.orientationLock
            return r0
    }

    public static final /* synthetic */ boolean access$isListeningForEvents$p(androidx.compose.foundation.gestures.DragGestureNode r0) {
            boolean r0 = r0.isListeningForEvents
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processDragCancel(androidx.compose.foundation.gestures.DragGestureNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.processDragCancel(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processDragStart(androidx.compose.foundation.gestures.DragGestureNode r0, androidx.compose.foundation.gestures.DragEvent.DragStarted r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.processDragStart(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processDragStop(androidx.compose.foundation.gestures.DragGestureNode r0, androidx.compose.foundation.gestures.DragEvent.DragStopped r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.processDragStop(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setChannel$p(androidx.compose.foundation.gestures.DragGestureNode r0, kotlinx.coroutines.channels.Channel r1) {
            r0.channel = r1
            return
    }

    public static final /* synthetic */ void access$startListeningForEvents(androidx.compose.foundation.gestures.DragGestureNode r0) {
            r0.startListeningForEvents()
            return
    }

    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode initializePointerInputNode() {
            r2 = this;
            androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r0)
            return r0
    }

    private final java.lang.Object processDragCancel(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.DragGestureNode r0 = (androidx.compose.foundation.gestures.DragGestureNode) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.interaction.DragInteraction$Start r6 = r5.dragInteraction
            if (r6 == 0) goto L58
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r5.interactionSource
            if (r2 == 0) goto L53
            androidx.compose.foundation.interaction.DragInteraction$Cancel r4 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r4.<init>(r6)
            androidx.compose.foundation.interaction.Interaction r4 = (androidx.compose.foundation.interaction.Interaction) r4
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r2.emit(r4, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            r0 = r5
        L54:
            r6 = 0
            r0.dragInteraction = r6
            goto L59
        L58:
            r0 = r5
        L59:
            androidx.compose.ui.unit.Velocity$Companion r6 = androidx.compose.ui.unit.Velocity.Companion
            long r1 = r6.m6547getZero9UxMQ8M()
            r0.mo391onDragStoppedTH1AsA0(r1)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    private final java.lang.Object processDragStart(androidx.compose.foundation.gestures.DragEvent.DragStarted r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r7 = r0.L$2
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = (androidx.compose.foundation.interaction.DragInteraction.Start) r7
            java.lang.Object r1 = r0.L$1
            androidx.compose.foundation.gestures.DragEvent$DragStarted r1 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.DragGestureNode r0 = (androidx.compose.foundation.gestures.DragGestureNode) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8b
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            java.lang.Object r7 = r0.L$1
            androidx.compose.foundation.gestures.DragEvent$DragStarted r7 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r7
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.DragGestureNode r2 = (androidx.compose.foundation.gestures.DragGestureNode) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L4d:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = r6.dragInteraction
            if (r8 == 0) goto L6c
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L6c
            androidx.compose.foundation.interaction.DragInteraction$Cancel r5 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r5.<init>(r8)
            androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r2.emit(r5, r0)
            if (r8 != r1) goto L6c
            return r1
        L6c:
            r2 = r6
        L6d:
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r8.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r2.interactionSource
            if (r4 == 0) goto L8e
            r5 = r8
            androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
            r0.L$0 = r2
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r0 = r4.emit(r5, r0)
            if (r0 != r1) goto L88
            return r1
        L88:
            r1 = r7
            r7 = r8
            r0 = r2
        L8b:
            r8 = r7
            r2 = r0
            r7 = r1
        L8e:
            r2.dragInteraction = r8
            long r7 = r7.m406getStartPointF1C5BW0()
            r2.mo390onDragStartedk4lQ0M(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    private final java.lang.Object processDragStop(androidx.compose.foundation.gestures.DragEvent.DragStopped r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.gestures.DragEvent$DragStopped r6 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) r6
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.DragGestureNode r0 = (androidx.compose.foundation.gestures.DragGestureNode) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = r5.dragInteraction
            if (r7 == 0) goto L5e
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r5.interactionSource
            if (r2 == 0) goto L59
            androidx.compose.foundation.interaction.DragInteraction$Stop r4 = new androidx.compose.foundation.interaction.DragInteraction$Stop
            r4.<init>(r7)
            androidx.compose.foundation.interaction.Interaction r4 = (androidx.compose.foundation.interaction.Interaction) r4
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r2.emit(r4, r0)
            if (r7 != r1) goto L59
            return r1
        L59:
            r0 = r5
        L5a:
            r7 = 0
            r0.dragInteraction = r7
            goto L5f
        L5e:
            r0 = r5
        L5f:
            long r6 = r6.m407getVelocity9UxMQ8M()
            r0.mo391onDragStoppedTH1AsA0(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    private final void startListeningForEvents() {
            r7 = this;
            r0 = 1
            r7.isListeningForEvents = r0
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1
            r2 = 0
            r0.<init>(r7, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void update$default(androidx.compose.foundation.gestures.DragGestureNode r3, kotlin.jvm.functions.Function1 r4, boolean r5, androidx.compose.foundation.interaction.MutableInteractionSource r6, androidx.compose.foundation.gestures.Orientation r7, boolean r8, int r9, java.lang.Object r10) {
            if (r10 != 0) goto L2d
            r10 = r9 & 1
            if (r10 == 0) goto L8
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r4 = r3.canDrag
        L8:
            r10 = r9 & 2
            if (r10 == 0) goto Le
            boolean r5 = r3.enabled
        Le:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L15
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = r3.interactionSource
        L15:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1c
            androidx.compose.foundation.gestures.Orientation r7 = r3.orientationLock
        L1c:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L22
            r8 = 0
        L22:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.update(r6, r7, r8, r9, r10)
            return
        L2d:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Super calls with default arguments not supported in this target, function: update"
            r3.<init>(r4)
            throw r3
    }

    public final void disposeInteractionSource() {
            r3 = this;
            androidx.compose.foundation.interaction.DragInteraction$Start r0 = r3.dragInteraction
            if (r0 == 0) goto L15
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            if (r1 == 0) goto L12
            androidx.compose.foundation.interaction.DragInteraction$Cancel r2 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r2.<init>(r0)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r1.tryEmit(r2)
        L12:
            r0 = 0
            r3.dragInteraction = r0
        L15:
            return
    }

    public abstract java.lang.Object drag(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    protected final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> getCanDrag() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r0 = r1.canDrag
            return r0
    }

    protected final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    protected final androidx.compose.foundation.interaction.MutableInteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            if (r0 == 0) goto L7
            r0.onCancelPointerInput()
        L7:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            r0 = 0
            r1.isListeningForEvents = r0
            r1.disposeInteractionSource()
            return
    }

    /* renamed from: onDragStarted-k-4lQ0M */
    public abstract void mo390onDragStartedk4lQ0M(long r1);

    /* renamed from: onDragStopped-TH1AsA0 */
    public abstract void mo391onDragStoppedTH1AsA0(long r1);

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3, long r4) {
            r1 = this;
            boolean r0 = r1.enabled
            if (r0 == 0) goto L16
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            if (r0 != 0) goto L16
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.initializePointerInputNode()
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.DelegatableNode r0 = r1.delegate(r0)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r0
            r1.pointerInputNode = r0
        L16:
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            if (r0 == 0) goto L1d
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
        L1d:
            return
    }

    public abstract boolean startDragImmediately();

    public final void update(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r2, boolean r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.gestures.Orientation r5, boolean r6) {
            r1 = this;
            r1.canDrag = r2
            boolean r2 = r1.enabled
            r0 = 1
            if (r2 == r3) goto L1b
            r1.enabled = r3
            if (r3 != 0) goto L1a
            r1.disposeInteractionSource()
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = r1.pointerInputNode
            if (r2 == 0) goto L17
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            r1.undelegate(r2)
        L17:
            r2 = 0
            r1.pointerInputNode = r2
        L1a:
            r6 = r0
        L1b:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r1.interactionSource
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 != 0) goto L28
            r1.disposeInteractionSource()
            r1.interactionSource = r4
        L28:
            androidx.compose.foundation.gestures.Orientation r2 = r1.orientationLock
            if (r2 == r5) goto L2f
            r1.orientationLock = r5
            goto L30
        L2f:
            r0 = r6
        L30:
            if (r0 == 0) goto L39
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = r1.pointerInputNode
            if (r2 == 0) goto L39
            r2.resetPointerInputHandler()
        L39:
            return
    }
}
