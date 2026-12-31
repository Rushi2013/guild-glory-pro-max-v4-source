package androidx.compose.foundation.gestures;
/* compiled from: Draggable2D.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0001H\u0007\u001a!\u0010\u0015\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0002\u0010\u0016\u001a\u0088\u0001\u0010\u0017\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2#\b\u0002\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00012#\b\u0002\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u00012\b\b\u0002\u0010!\u001a\u00020\u001bH\u0007\u001aÃ\u0001\u0010\u0017\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2>\b\u0002\u0010\u001f\u001a8\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\f2>\b\u0002\u0010 \u001a8\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\f2\b\b\u0002\u0010!\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010\"\")\u0010\u0000\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"F\u0010\u0007\u001a8\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\")\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"F\u0010\u0011\u001a8\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006#"}, d2 = {"NoOpOnDragStart", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "startedPosition", "", "NoOpOnDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "NoOpOnDragStop", "Landroidx/compose/ui/unit/Velocity;", "velocity", "NoOpOnDragStopped", "Draggable2DState", "Landroidx/compose/foundation/gestures/Draggable2DState;", "onDelta", "rememberDraggable2DState", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/Draggable2DState;", "draggable2D", "Landroidx/compose/ui/Modifier;", "state", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "onDragStarted", "onDragStopped", "reverseDirection", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/Draggable2DState;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Draggable2DKt {
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> NoOpOnDragStart = null;
    private static final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> NoOpOnDragStarted = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Velocity, kotlin.Unit> NoOpOnDragStop = null;
    private static final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> NoOpOnDragStopped = null;

    static {
            androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStarted$1 r0 = new androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStarted$1
            r1 = 0
            r0.<init>(r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStarted = r0
            androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStart$1 r0 = androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStart$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStart = r0
            androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStopped$1 r0 = new androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStopped$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStopped = r0
            androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStop$1 r0 = androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStop$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStop = r0
            return
    }

    public static final androidx.compose.foundation.gestures.Draggable2DState Draggable2DState(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r1) {
            androidx.compose.foundation.gestures.DefaultDraggable2DState r0 = new androidx.compose.foundation.gestures.DefaultDraggable2DState
            r0.<init>(r1)
            androidx.compose.foundation.gestures.Draggable2DState r0 = (androidx.compose.foundation.gestures.Draggable2DState) r0
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getNoOpOnDragStart$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r0 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStart
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getNoOpOnDragStarted$p() {
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStarted
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getNoOpOnDragStop$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Velocity, kotlin.Unit> r0 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStop
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getNoOpOnDragStopped$p() {
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStopped
            return r0
    }

    public static final androidx.compose.ui.Modifier draggable2D(androidx.compose.ui.Modifier r9, androidx.compose.foundation.gestures.Draggable2DState r10, boolean r11, androidx.compose.foundation.interaction.MutableInteractionSource r12, boolean r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Velocity, kotlin.Unit> r15, boolean r16) {
            androidx.compose.foundation.gestures.Draggable2DElement r8 = new androidx.compose.foundation.gestures.Draggable2DElement
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            r0 = r9
            androidx.compose.ui.Modifier r0 = r9.then(r8)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use overload without the suspend onDragStarted onDragStopped and callbacks")
    public static final /* synthetic */ androidx.compose.ui.Modifier draggable2D(androidx.compose.ui.Modifier r9, androidx.compose.foundation.gestures.Draggable2DState r10, boolean r11, androidx.compose.foundation.interaction.MutableInteractionSource r12, boolean r13, kotlin.jvm.functions.Function3 r14, kotlin.jvm.functions.Function3 r15, boolean r16) {
            androidx.compose.foundation.gestures.Draggable2DCompatElement r8 = new androidx.compose.foundation.gestures.Draggable2DCompatElement
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            r0 = r9
            androidx.compose.ui.Modifier r0 = r9.then(r8)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier draggable2D$default(androidx.compose.ui.Modifier r7, androidx.compose.foundation.gestures.Draggable2DState r8, boolean r9, androidx.compose.foundation.interaction.MutableInteractionSource r10, boolean r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function1 r13, boolean r14, int r15, java.lang.Object r16) {
            r0 = r15 & 2
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = r9
        L7:
            r1 = r15 & 4
            if (r1 == 0) goto Ld
            r1 = 0
            goto Le
        Ld:
            r1 = r10
        Le:
            r2 = r15 & 8
            r3 = 0
            if (r2 == 0) goto L15
            r2 = r3
            goto L16
        L15:
            r2 = r11
        L16:
            r4 = r15 & 16
            if (r4 == 0) goto L1d
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStart
            goto L1e
        L1d:
            r4 = r12
        L1e:
            r5 = r15 & 32
            if (r5 == 0) goto L25
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Velocity, kotlin.Unit> r5 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStop
            goto L26
        L25:
            r5 = r13
        L26:
            r6 = r15 & 64
            if (r6 == 0) goto L2b
            goto L2c
        L2b:
            r3 = r14
        L2c:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r1
            r13 = r2
            r14 = r4
            r15 = r5
            r16 = r3
            androidx.compose.ui.Modifier r0 = draggable2D(r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier draggable2D$default(androidx.compose.ui.Modifier r7, androidx.compose.foundation.gestures.Draggable2DState r8, boolean r9, androidx.compose.foundation.interaction.MutableInteractionSource r10, boolean r11, kotlin.jvm.functions.Function3 r12, kotlin.jvm.functions.Function3 r13, boolean r14, int r15, java.lang.Object r16) {
            r0 = r15 & 2
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = r9
        L7:
            r1 = r15 & 4
            if (r1 == 0) goto Ld
            r1 = 0
            goto Le
        Ld:
            r1 = r10
        Le:
            r2 = r15 & 8
            r3 = 0
            if (r2 == 0) goto L15
            r2 = r3
            goto L16
        L15:
            r2 = r11
        L16:
            r4 = r15 & 16
            if (r4 == 0) goto L1d
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStarted
            goto L1e
        L1d:
            r4 = r12
        L1e:
            r5 = r15 & 32
            if (r5 == 0) goto L25
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = androidx.compose.foundation.gestures.Draggable2DKt.NoOpOnDragStopped
            goto L26
        L25:
            r5 = r13
        L26:
            r6 = r15 & 64
            if (r6 == 0) goto L2b
            goto L2c
        L2b:
            r3 = r14
        L2c:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r1
            r13 = r2
            r14 = r4
            r15 = r5
            r16 = r3
            androidx.compose.ui.Modifier r0 = draggable2D(r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
    }

    public static final androidx.compose.foundation.gestures.Draggable2DState rememberDraggable2DState(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberDraggable2DState)121@4913L29,122@4954L63:Draggable2D.kt#8bwon0"
            r1 = -1150277615(0xffffffffbb702811, float:-0.0036644975)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.rememberDraggable2DState (Draggable2D.kt:120)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = r5 & 14
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r3, r4, r5)
            r5 = -428493944(0xffffffffe675b388, float:-2.9007289E23)
            java.lang.String r0 = "CC(remember):Draggable2D.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L3c
            androidx.compose.foundation.gestures.Draggable2DKt$rememberDraggable2DState$1$1 r5 = new androidx.compose.foundation.gestures.Draggable2DKt$rememberDraggable2DState$1$1
            r5.<init>(r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.gestures.Draggable2DState r5 = Draggable2DState(r5)
            r4.updateRememberedValue(r5)
        L3c:
            androidx.compose.foundation.gestures.Draggable2DState r5 = (androidx.compose.foundation.gestures.Draggable2DState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
