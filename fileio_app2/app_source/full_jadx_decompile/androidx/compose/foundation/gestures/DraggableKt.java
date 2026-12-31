package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0012\u001a!\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0012H\u0007¢\u0006\u0002\u0010\u0014\u001aË\u0001\u0010\u0015\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2>\b\u0002\u0010\u001f\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001¢\u0006\u0002\b\n2>\b\u0002\u0010 \u001a8\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001¢\u0006\u0002\b\n2\b\b\u0002\u0010!\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010\"\u001a\u001e\u0010#\u001a\u00020\r*\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\u001e\u0010#\u001a\u00020\r*\u00020&2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010%\u001a\u0016\u0010(\u001a\u00020&*\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*\"F\u0010\u0000\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"F\u0010\f\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"NoOpOnDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "NoOpOnDragStopped", "", "velocity", "DraggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "onDelta", "Lkotlin/Function1;", "rememberDraggableState", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/DraggableState;", "draggable", "Landroidx/compose/ui/Modifier;", "state", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "onDragStarted", "onDragStopped", "reverseDirection", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)Landroidx/compose/ui/Modifier;", "toFloat", "toFloat-3MmeM6k", "(JLandroidx/compose/foundation/gestures/Orientation;)F", "Landroidx/compose/ui/unit/Velocity;", "toFloat-sF-c-tU", "toValidVelocity", "toValidVelocity-TH1AsA0", "(J)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DraggableKt {
    private static final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> NoOpOnDragStarted = null;
    private static final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> NoOpOnDragStopped = null;

    static {
            androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1 r0 = new androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1
            r1 = 0
            r0.<init>(r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStarted = r0
            androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1 r0 = new androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStopped = r0
            return
    }

    public static final androidx.compose.foundation.gestures.DraggableState DraggableState(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1) {
            androidx.compose.foundation.gestures.DefaultDraggableState r0 = new androidx.compose.foundation.gestures.DefaultDraggableState
            r0.<init>(r1)
            androidx.compose.foundation.gestures.DraggableState r0 = (androidx.compose.foundation.gestures.DraggableState) r0
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getNoOpOnDragStarted$p() {
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStarted
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getNoOpOnDragStopped$p() {
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStopped
            return r0
    }

    /* renamed from: access$toFloat-3MmeM6k  reason: not valid java name */
    public static final /* synthetic */ float m443access$toFloat3MmeM6k(long r0, androidx.compose.foundation.gestures.Orientation r2) {
            float r0 = m446toFloat3MmeM6k(r0, r2)
            return r0
    }

    /* renamed from: access$toFloat-sF-c-tU  reason: not valid java name */
    public static final /* synthetic */ float m444access$toFloatsFctU(long r0, androidx.compose.foundation.gestures.Orientation r2) {
            float r0 = m447toFloatsFctU(r0, r2)
            return r0
    }

    /* renamed from: access$toValidVelocity-TH1AsA0  reason: not valid java name */
    public static final /* synthetic */ long m445access$toValidVelocityTH1AsA0(long r0) {
            long r0 = m448toValidVelocityTH1AsA0(r0)
            return r0
    }

    public static final androidx.compose.ui.Modifier draggable(androidx.compose.ui.Modifier r10, androidx.compose.foundation.gestures.DraggableState r11, androidx.compose.foundation.gestures.Orientation r12, boolean r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, boolean r15, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r16, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r17, boolean r18) {
            androidx.compose.foundation.gestures.DraggableElement r9 = new androidx.compose.foundation.gestures.DraggableElement
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r0 = r10
            androidx.compose.ui.Modifier r0 = r10.then(r9)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier draggable$default(androidx.compose.ui.Modifier r11, androidx.compose.foundation.gestures.DraggableState r12, androidx.compose.foundation.gestures.Orientation r13, boolean r14, androidx.compose.foundation.interaction.MutableInteractionSource r15, boolean r16, kotlin.jvm.functions.Function3 r17, kotlin.jvm.functions.Function3 r18, boolean r19, int r20, java.lang.Object r21) {
            r0 = r20
            r1 = r0 & 4
            if (r1 == 0) goto L9
            r1 = 1
            r5 = r1
            goto La
        L9:
            r5 = r14
        La:
            r1 = r0 & 8
            if (r1 == 0) goto L11
            r1 = 0
            r6 = r1
            goto L12
        L11:
            r6 = r15
        L12:
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L19
            r7 = r2
            goto L1b
        L19:
            r7 = r16
        L1b:
            r1 = r0 & 32
            if (r1 == 0) goto L23
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStarted
            r8 = r1
            goto L25
        L23:
            r8 = r17
        L25:
            r1 = r0 & 64
            if (r1 == 0) goto L2d
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = androidx.compose.foundation.gestures.DraggableKt.NoOpOnDragStopped
            r9 = r1
            goto L2f
        L2d:
            r9 = r18
        L2f:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L35
            r10 = r2
            goto L37
        L35:
            r10 = r19
        L37:
            r2 = r11
            r3 = r12
            r4 = r13
            androidx.compose.ui.Modifier r0 = draggable(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static final androidx.compose.foundation.gestures.DraggableState rememberDraggableState(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberDraggableState)136@5869L29,137@5910L61:Draggable.kt#8bwon0"
            r1 = -183245213(0xfffffffff513e663, float:-1.8748546E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = r5 & 14
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r3, r4, r5)
            r5 = 1306928152(0x4de62418, float:4.8264064E8)
            java.lang.String r0 = "CC(remember):Draggable.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L3c
            androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1 r5 = new androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1
            r5.<init>(r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.gestures.DraggableState r5 = DraggableState(r5)
            r4.updateRememberedValue(r5)
        L3c:
            androidx.compose.foundation.gestures.DraggableState r5 = (androidx.compose.foundation.gestures.DraggableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: toFloat-3MmeM6k  reason: not valid java name */
    private static final float m446toFloat3MmeM6k(long r1, androidx.compose.foundation.gestures.Orientation r3) {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r3 != r0) goto L9
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            goto Ld
        L9:
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
        Ld:
            return r1
    }

    /* renamed from: toFloat-sF-c-tU  reason: not valid java name */
    private static final float m447toFloatsFctU(long r1, androidx.compose.foundation.gestures.Orientation r3) {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r3 != r0) goto L9
            float r1 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r1)
            goto Ld
        L9:
            float r1 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r1)
        Ld:
            return r1
    }

    /* renamed from: toValidVelocity-TH1AsA0  reason: not valid java name */
    private static final long m448toValidVelocityTH1AsA0(long r3) {
            float r0 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 0
            if (r0 == 0) goto Ld
            r0 = r1
            goto L11
        Ld:
            float r0 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
        L11:
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1c
            goto L20
        L1c:
            float r1 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
        L20:
            long r3 = androidx.compose.ui.unit.VelocityKt.Velocity(r0, r1)
            return r3
    }
}
