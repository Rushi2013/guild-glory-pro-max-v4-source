package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001d\u0010\u0004\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0000\u001a\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002H\u0002\u001aF\u0010\u000b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e2\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010H\u0082@¢\u0006\u0002\u0010\u0012\u001aH\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0002*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0000\u001a0\u0010\u001e\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00162\u0006\u0010\u001f\u001a\u0002H\u00022\b\b\u0002\u0010 \u001a\u00020!H\u0080@¢\u0006\u0002\u0010\"\u001ar\u0010#\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0002*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182H\u0010$\u001aD\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0013\u0012\u00110)¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(*\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0012\u0004\u0012\u0002H\u00020+0\u0010H\u0000\u001a&\u0010,\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00162\u0006\u0010\u001f\u001a\u0002H\u0002H\u0080@¢\u0006\u0002\u0010-¨\u0006."}, d2 = {"DraggableAnchors", "Landroidx/compose/material3/internal/DraggableAnchors;", "T", "", "builder", "Lkotlin/Function1;", "Landroidx/compose/material3/internal/DraggableAnchorsConfig;", "", "Lkotlin/ExtensionFunctionType;", "emptyDraggableAnchors", "Landroidx/compose/material3/internal/MapDraggableAnchors;", "restartable", "I", "inputs", "Lkotlin/Function0;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchoredDraggable", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "animateTo", "targetValue", "velocity", "", "(Landroidx/compose/material3/internal/AnchoredDraggableState;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "draggableAnchors", "anchors", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Lkotlin/Pair;", "snapTo", "(Landroidx/compose/material3/internal/AnchoredDraggableState;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableKt {
    public static final <T> androidx.compose.material3.internal.DraggableAnchors<T> DraggableAnchors(kotlin.jvm.functions.Function1<? super androidx.compose.material3.internal.DraggableAnchorsConfig<T>, kotlin.Unit> r2) {
            androidx.compose.material3.internal.MapDraggableAnchors r0 = new androidx.compose.material3.internal.MapDraggableAnchors
            androidx.compose.material3.internal.DraggableAnchorsConfig r1 = new androidx.compose.material3.internal.DraggableAnchorsConfig
            r1.<init>()
            r2.invoke(r1)
            java.util.Map r2 = r1.getAnchors$material3_release()
            r0.<init>(r2)
            androidx.compose.material3.internal.DraggableAnchors r0 = (androidx.compose.material3.internal.DraggableAnchors) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.internal.MapDraggableAnchors access$emptyDraggableAnchors() {
            androidx.compose.material3.internal.MapDraggableAnchors r0 = emptyDraggableAnchors()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$restartable(kotlin.jvm.functions.Function0 r0, kotlin.jvm.functions.Function2 r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = restartable(r0, r1, r2)
            return r0
    }

    public static final <T> androidx.compose.ui.Modifier anchoredDraggable(androidx.compose.ui.Modifier r11, androidx.compose.material3.internal.AnchoredDraggableState<T> r12, androidx.compose.foundation.gestures.Orientation r13, boolean r14, boolean r15, androidx.compose.foundation.interaction.MutableInteractionSource r16) {
            androidx.compose.foundation.gestures.DraggableState r1 = r12.getDraggableState$material3_release()
            boolean r5 = r12.isAnimationRunning()
            androidx.compose.material3.internal.AnchoredDraggableKt$anchoredDraggable$1 r0 = new androidx.compose.material3.internal.AnchoredDraggableKt$anchoredDraggable$1
            r2 = 0
            r3 = r12
            r0.<init>(r12, r2)
            r7 = r0
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            r9 = 32
            r10 = 0
            r6 = 0
            r0 = r11
            r2 = r13
            r3 = r14
            r4 = r16
            r8 = r15
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier anchoredDraggable$default(androidx.compose.ui.Modifier r6, androidx.compose.material3.internal.AnchoredDraggableState r7, androidx.compose.foundation.gestures.Orientation r8, boolean r9, boolean r10, androidx.compose.foundation.interaction.MutableInteractionSource r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L5
            r9 = 1
        L5:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto Lb
            r10 = 0
        Lb:
            r4 = r10
            r9 = r12 & 16
            if (r9 == 0) goto L11
            r11 = 0
        L11:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            androidx.compose.ui.Modifier r6 = anchoredDraggable(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final <T> java.lang.Object animateTo(androidx.compose.material3.internal.AnchoredDraggableState<T> r9, T r10, float r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2 r0 = new androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2
            r1 = 0
            r0.<init>(r9, r11, r1)
            r5 = r0
            kotlin.jvm.functions.Function4 r5 = (kotlin.jvm.functions.Function4) r5
            r7 = 2
            r8 = 0
            r4 = 0
            r2 = r9
            r3 = r10
            r6 = r12
            java.lang.Object r9 = androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag$default(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1a
            return r9
        L1a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public static /* synthetic */ java.lang.Object animateTo$default(androidx.compose.material3.internal.AnchoredDraggableState r0, java.lang.Object r1, float r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            float r2 = r0.getLastVelocity()
        L8:
            java.lang.Object r0 = animateTo(r0, r1, r2, r3)
            return r0
    }

    public static final <T> androidx.compose.ui.Modifier draggableAnchors(androidx.compose.ui.Modifier r1, androidx.compose.material3.internal.AnchoredDraggableState<T> r2, androidx.compose.foundation.gestures.Orientation r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.Constraints, ? extends kotlin.Pair<? extends androidx.compose.material3.internal.DraggableAnchors<T>, ? extends T>> r4) {
            androidx.compose.material3.internal.DraggableAnchorsElement r0 = new androidx.compose.material3.internal.DraggableAnchorsElement
            r0.<init>(r2, r4, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    private static final <T> androidx.compose.material3.internal.MapDraggableAnchors<T> emptyDraggableAnchors() {
            androidx.compose.material3.internal.MapDraggableAnchors r0 = new androidx.compose.material3.internal.MapDraggableAnchors
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            r0.<init>(r1)
            return r0
    }

    private static final <I> java.lang.Object restartable(kotlin.jvm.functions.Function0<? extends I> r4, kotlin.jvm.functions.Function2<? super I, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            boolean r0 = r6 instanceof androidx.compose.material3.internal.AnchoredDraggableKt$restartable$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.material3.internal.AnchoredDraggableKt$restartable$1 r0 = (androidx.compose.material3.internal.AnchoredDraggableKt$restartable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.material3.internal.AnchoredDraggableKt$restartable$1 r0 = new androidx.compose.material3.internal.AnchoredDraggableKt$restartable$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            goto L46
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2 r6 = new androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            r0.label = r3     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L46
            if (r4 != r1) goto L46
            return r1
        L46:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public static final <T> java.lang.Object snapTo(androidx.compose.material3.internal.AnchoredDraggableState<T> r9, T r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            androidx.compose.material3.internal.AnchoredDraggableKt$snapTo$2 r0 = new androidx.compose.material3.internal.AnchoredDraggableKt$snapTo$2
            r1 = 0
            r0.<init>(r1)
            r5 = r0
            kotlin.jvm.functions.Function4 r5 = (kotlin.jvm.functions.Function4) r5
            r7 = 2
            r8 = 0
            r4 = 0
            r2 = r9
            r3 = r10
            r6 = r11
            java.lang.Object r9 = androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag$default(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1a
            return r9
        L1a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }
}
