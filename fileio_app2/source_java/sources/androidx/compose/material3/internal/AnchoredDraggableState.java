package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001iB\u0081\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0013Bq\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0014Jy\u0010L\u001a\u00020M2\u0006\u0010G\u001a\u00028\u00002\b\b\u0002\u0010N\u001a\u00020O2W\u0010P\u001aS\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(G\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020Q¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010TJ\\\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2B\u0010P\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020U¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010VJ%\u0010W\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010X\u001a\u00020\bH\u0002¢\u0006\u0002\u0010YJ\u001d\u0010Z\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010[J\u000e\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bJ\u0015\u0010^\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bH\u0000¢\u0006\u0002\b_J\u0006\u0010`\u001a\u00020\bJ\u0016\u0010a\u001a\u00020M2\u0006\u0010X\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010bJ\u0015\u0010c\u001a\u00020\u00122\u0006\u0010G\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010dJ#\u0010e\u001a\u00020M2\f\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010g\u001a\u00028\u0000¢\u0006\u0002\u0010hR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R/\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R+\u0010'\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010*R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010.\u001a\u0004\u0018\u00018\u00002\b\u0010\u0017\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u001d\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010*R\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b6\u00107R+\u00108\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010?\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\b@\u0010:\"\u0004\bA\u0010<R/\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u001b\u0010D\u001a\u00020\b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bE\u0010:R\u001b\u0010G\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010$\u001a\u0004\bH\u0010\"R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006j"}, d2 = {"Landroidx/compose/material3/internal/AnchoredDraggableState;", "T", "", "initialValue", "anchors", "Landroidx/compose/material3/internal/DraggableAnchors;", "positionalThreshold", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "velocityThreshold", "Lkotlin/Function0;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmValueChange", "newValue", "", "(Ljava/lang/Object;Landroidx/compose/material3/internal/DraggableAnchors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "anchoredDragScope", "Landroidx/compose/material3/internal/AnchoredDragScope;", "<set-?>", "getAnchors", "()Landroidx/compose/material3/internal/DraggableAnchors;", "setAnchors", "(Landroidx/compose/material3/internal/DraggableAnchors;)V", "anchors$delegate", "Landroidx/compose/runtime/MutableState;", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "closestValue", "getClosestValue$material3_release", "()Ljava/lang/Object;", "closestValue$delegate", "Landroidx/compose/runtime/State;", "getConfirmValueChange$material3_release", "()Lkotlin/jvm/functions/Function1;", "currentValue", "getCurrentValue", "setCurrentValue", "(Ljava/lang/Object;)V", "currentValue$delegate", "dragMutex", "Landroidx/compose/material3/internal/InternalMutatorMutex;", "dragTarget", "getDragTarget", "setDragTarget", "dragTarget$delegate", "draggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "getDraggableState$material3_release", "()Landroidx/compose/foundation/gestures/DraggableState;", "isAnimationRunning", "()Z", "lastVelocity", "getLastVelocity", "()F", "setLastVelocity", "(F)V", "lastVelocity$delegate", "Landroidx/compose/runtime/MutableFloatState;", "offset", "getOffset", "setOffset", "offset$delegate", "getPositionalThreshold$material3_release", "progress", "getProgress", "progress$delegate", "targetValue", "getTargetValue", "targetValue$delegate", "getVelocityThreshold$material3_release", "()Lkotlin/jvm/functions/Function0;", "anchoredDrag", "", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function4;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeTarget", "velocity", "(FLjava/lang/Object;F)Ljava/lang/Object;", "computeTargetWithoutThresholds", "(FLjava/lang/Object;)Ljava/lang/Object;", "dispatchRawDelta", "delta", "newOffsetForDelta", "newOffsetForDelta$material3_release", "requireOffset", "settle", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trySnapTo", "(Ljava/lang/Object;)Z", "updateAnchors", "newAnchors", "newTarget", "(Landroidx/compose/material3/internal/DraggableAnchors;Ljava/lang/Object;)V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableState<T> {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.AnchoredDraggableState.Companion Companion = null;
    private final androidx.compose.material3.internal.AnchoredDragScope anchoredDragScope;
    private final androidx.compose.runtime.MutableState anchors$delegate;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec;
    private final androidx.compose.runtime.State closestValue$delegate;
    private final kotlin.jvm.functions.Function1<T, java.lang.Boolean> confirmValueChange;
    private final androidx.compose.runtime.MutableState currentValue$delegate;
    private final androidx.compose.material3.internal.InternalMutatorMutex dragMutex;
    private final androidx.compose.runtime.MutableState dragTarget$delegate;
    private final androidx.compose.foundation.gestures.DraggableState draggableState;
    private final androidx.compose.runtime.MutableFloatState lastVelocity$delegate;
    private final androidx.compose.runtime.MutableFloatState offset$delegate;
    private final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> positionalThreshold;
    private final androidx.compose.runtime.State progress$delegate;
    private final androidx.compose.runtime.State targetValue$delegate;
    private final kotlin.jvm.functions.Function0<java.lang.Float> velocityThreshold;



    /* compiled from: AnchoredDraggable.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Ju\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\b\b\u0001\u0010\u0006*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\f0\u000b2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/internal/AnchoredDraggableState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "T", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmValueChange", "Lkotlin/Function1;", "", "positionalThreshold", "Lkotlin/ParameterName;", "name", "distance", "velocityThreshold", "Lkotlin/Function0;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final <T> androidx.compose.runtime.saveable.Saver<androidx.compose.material3.internal.AnchoredDraggableState<T>, T> Saver(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r5, kotlin.jvm.functions.Function0<java.lang.Float> r6) {
                r2 = this;
                androidx.compose.material3.internal.AnchoredDraggableState$Companion$Saver$1 r0 = androidx.compose.material3.internal.AnchoredDraggableState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.internal.AnchoredDraggableState$Companion$Saver$2 r1 = new androidx.compose.material3.internal.AnchoredDraggableState$Companion$Saver$2
                r1.<init>(r5, r6, r3, r4)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.internal.AnchoredDraggableState$Companion r0 = new androidx.compose.material3.internal.AnchoredDraggableState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.internal.AnchoredDraggableState.Companion = r0
            return
    }

    public AnchoredDraggableState(T r7, androidx.compose.material3.internal.DraggableAnchors<T> r8, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r9, kotlin.jvm.functions.Function0<java.lang.Float> r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r12) {
            r6 = this;
            r0 = r6
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setAnchors(r8)
            r6.trySnapTo(r7)
            return
    }

    public /* synthetic */ AnchoredDraggableState(java.lang.Object r8, androidx.compose.material3.internal.DraggableAnchors r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function0 r11, androidx.compose.animation.core.AnimationSpec r12, kotlin.jvm.functions.Function1 r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r7 = this;
            r14 = r14 & 32
            if (r14 == 0) goto L8
            androidx.compose.material3.internal.AnchoredDraggableState$2 r13 = androidx.compose.material3.internal.AnchoredDraggableState.AnonymousClass2.INSTANCE
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
        L8:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public AnchoredDraggableState(T r1, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r2, kotlin.jvm.functions.Function0<java.lang.Float> r3, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            r0 = this;
            r0.<init>()
            r0.positionalThreshold = r2
            r0.velocityThreshold = r3
            r0.animationSpec = r4
            r0.confirmValueChange = r5
            androidx.compose.material3.internal.InternalMutatorMutex r2 = new androidx.compose.material3.internal.InternalMutatorMutex
            r2.<init>()
            r0.dragMutex = r2
            androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1 r2 = new androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1
            r2.<init>(r0)
            androidx.compose.foundation.gestures.DraggableState r2 = (androidx.compose.foundation.gestures.DraggableState) r2
            r0.draggableState = r2
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.currentValue$delegate = r1
            androidx.compose.material3.internal.AnchoredDraggableState$targetValue$2 r1 = new androidx.compose.material3.internal.AnchoredDraggableState$targetValue$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.targetValue$delegate = r1
            androidx.compose.material3.internal.AnchoredDraggableState$closestValue$2 r1 = new androidx.compose.material3.internal.AnchoredDraggableState$closestValue$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.closestValue$delegate = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.offset$delegate = r1
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.internal.AnchoredDraggableState$progress$2 r4 = new androidx.compose.material3.internal.AnchoredDraggableState$progress$2
            r4.<init>(r0)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1, r4)
            r0.progress$delegate = r1
            r1 = 0
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.lastVelocity$delegate = r1
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r0.dragTarget$delegate = r1
            androidx.compose.material3.internal.MapDraggableAnchors r1 = androidx.compose.material3.internal.AnchoredDraggableKt.access$emptyDraggableAnchors()
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.anchors$delegate = r1
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1 r1 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1
            r1.<init>(r0)
            androidx.compose.material3.internal.AnchoredDragScope r1 = (androidx.compose.material3.internal.AnchoredDragScope) r1
            r0.anchoredDragScope = r1
            return
    }

    public /* synthetic */ AnchoredDraggableState(java.lang.Object r7, kotlin.jvm.functions.Function1 r8, kotlin.jvm.functions.Function0 r9, androidx.compose.animation.core.AnimationSpec r10, kotlin.jvm.functions.Function1 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L8
            androidx.compose.material3.internal.AnchoredDraggableState$1 r11 = androidx.compose.material3.internal.AnchoredDraggableState.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
        L8:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ java.lang.Object access$computeTarget(androidx.compose.material3.internal.AnchoredDraggableState r0, float r1, java.lang.Object r2, float r3) {
            java.lang.Object r0 = r0.computeTarget(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$computeTargetWithoutThresholds(androidx.compose.material3.internal.AnchoredDraggableState r0, float r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.computeTargetWithoutThresholds(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.internal.AnchoredDragScope access$getAnchoredDragScope$p(androidx.compose.material3.internal.AnchoredDraggableState r0) {
            androidx.compose.material3.internal.AnchoredDragScope r0 = r0.anchoredDragScope
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getDragTarget(androidx.compose.material3.internal.AnchoredDraggableState r0) {
            java.lang.Object r0 = r0.getDragTarget()
            return r0
    }

    public static final /* synthetic */ void access$setCurrentValue(androidx.compose.material3.internal.AnchoredDraggableState r0, java.lang.Object r1) {
            r0.setCurrentValue(r1)
            return
    }

    public static final /* synthetic */ void access$setDragTarget(androidx.compose.material3.internal.AnchoredDraggableState r0, java.lang.Object r1) {
            r0.setDragTarget(r1)
            return
    }

    public static final /* synthetic */ void access$setLastVelocity(androidx.compose.material3.internal.AnchoredDraggableState r0, float r1) {
            r0.setLastVelocity(r1)
            return
    }

    public static final /* synthetic */ void access$setOffset(androidx.compose.material3.internal.AnchoredDraggableState r0, float r1) {
            r0.setOffset(r1)
            return
    }

    public static /* synthetic */ java.lang.Object anchoredDrag$default(androidx.compose.material3.internal.AnchoredDraggableState r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function3 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.anchoredDrag(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.Object anchoredDrag$default(androidx.compose.material3.internal.AnchoredDraggableState r0, java.lang.Object r1, androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function4 r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            if (r5 == 0) goto L6
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.anchoredDrag(r1, r2, r3, r4)
            return r0
    }

    private final T computeTarget(float r6, T r7, float r8) {
            r5 = this;
            androidx.compose.material3.internal.DraggableAnchors r0 = r5.getAnchors()
            float r1 = r0.positionOf(r7)
            kotlin.jvm.functions.Function0<java.lang.Float> r2 = r5.velocityThreshold
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L1a
            goto Lac
        L1a:
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 == 0) goto L22
            goto Lac
        L22:
            if (r3 >= 0) goto L62
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r2 = 1
            if (r8 < 0) goto L32
            java.lang.Object r7 = r0.closestAnchor(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            goto Lac
        L32:
            java.lang.Object r8 = r0.closestAnchor(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            float r0 = r0.positionOf(r8)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r2 = r5.positionalThreshold
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r1 + r0
            float r0 = java.lang.Math.abs(r1)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L60
            goto Lac
        L60:
            r7 = r8
            goto Lac
        L62:
            float r2 = -r2
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r2 = 0
            if (r8 > 0) goto L70
            java.lang.Object r7 = r0.closestAnchor(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            goto Lac
        L70:
            java.lang.Object r8 = r0.closestAnchor(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            float r0 = r0.positionOf(r8)
            float r0 = r1 - r0
            float r0 = java.lang.Math.abs(r0)
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r2 = r5.positionalThreshold
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 >= 0) goto La8
            float r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L60
            goto Lac
        La8:
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L60
        Lac:
            return r7
    }

    private final T computeTargetWithoutThresholds(float r4, T r5) {
            r3 = this;
            androidx.compose.material3.internal.DraggableAnchors r0 = r3.getAnchors()
            float r1 = r0.positionOf(r5)
            int r2 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r2 != 0) goto Ld
            goto L27
        Ld:
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L14
            goto L27
        L14:
            if (r2 >= 0) goto L1e
            r1 = 1
            java.lang.Object r4 = r0.closestAnchor(r4, r1)
            if (r4 != 0) goto L26
            goto L27
        L1e:
            r1 = 0
            java.lang.Object r4 = r0.closestAnchor(r4, r1)
            if (r4 != 0) goto L26
            goto L27
        L26:
            r5 = r4
        L27:
            return r5
    }

    private final T getDragTarget() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.dragTarget$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    private final void setAnchors(androidx.compose.material3.internal.DraggableAnchors<T> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.anchors$delegate
            r0.setValue(r2)
            return
    }

    private final void setCurrentValue(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentValue$delegate
            r0.setValue(r2)
            return
    }

    private final void setDragTarget(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.dragTarget$delegate
            r0.setValue(r2)
            return
    }

    private final void setLastVelocity(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.lastVelocity$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.offset$delegate
            r0.setFloatValue(r2)
            return
    }

    private final boolean trySnapTo(T r3) {
            r2 = this;
            androidx.compose.material3.internal.InternalMutatorMutex r0 = r2.dragMutex
            androidx.compose.material3.internal.AnchoredDraggableState$trySnapTo$1 r1 = new androidx.compose.material3.internal.AnchoredDraggableState$trySnapTo$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r3 = r0.tryMutate(r1)
            return r3
    }

    public static /* synthetic */ void updateAnchors$default(androidx.compose.material3.internal.AnchoredDraggableState r0, androidx.compose.material3.internal.DraggableAnchors r1, java.lang.Object r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L21
            float r2 = r0.getOffset()
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L1d
            float r2 = r0.getOffset()
            java.lang.Object r2 = r1.closestAnchor(r2)
            if (r2 != 0) goto L21
            java.lang.Object r2 = r0.getTargetValue()
            goto L21
        L1d:
            java.lang.Object r2 = r0.getTargetValue()
        L21:
            r0.updateAnchors(r1, r2)
            return
    }

    public final java.lang.Object anchoredDrag(androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function3<? super androidx.compose.material3.internal.AnchoredDragScope, ? super androidx.compose.material3.internal.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1 r0 = (androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1 r0 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1
            r0.<init>(r6, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.L$0
            androidx.compose.material3.internal.AnchoredDraggableState r7 = (androidx.compose.material3.internal.AnchoredDraggableState) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L30
            goto L53
        L30:
            r8 = move-exception
            goto L8c
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.material3.internal.InternalMutatorMutex r9 = r6.dragMutex     // Catch: java.lang.Throwable -> L8a
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2 r2 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2     // Catch: java.lang.Throwable -> L8a
            r5 = 0
            r2.<init>(r6, r8, r5)     // Catch: java.lang.Throwable -> L8a
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L8a
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L8a
            r0.label = r4     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r7 = r9.mutate(r7, r2, r0)     // Catch: java.lang.Throwable -> L8a
            if (r7 != r1) goto L52
            return r1
        L52:
            r7 = r6
        L53:
            androidx.compose.material3.internal.DraggableAnchors r8 = r7.getAnchors()
            float r9 = r7.getOffset()
            java.lang.Object r8 = r8.closestAnchor(r9)
            if (r8 == 0) goto L87
            float r9 = r7.getOffset()
            androidx.compose.material3.internal.DraggableAnchors r0 = r7.getAnchors()
            float r0 = r0.positionOf(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto L87
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r7.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L87
            r7.setCurrentValue(r8)
        L87:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L8a:
            r8 = move-exception
            r7 = r6
        L8c:
            androidx.compose.material3.internal.DraggableAnchors r9 = r7.getAnchors()
            float r0 = r7.getOffset()
            java.lang.Object r9 = r9.closestAnchor(r0)
            if (r9 == 0) goto Lc0
            float r0 = r7.getOffset()
            androidx.compose.material3.internal.DraggableAnchors r1 = r7.getAnchors()
            float r1 = r1.positionOf(r9)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto Lc0
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r0 = r7.confirmValueChange
            java.lang.Object r0 = r0.invoke(r9)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc0
            r7.setCurrentValue(r9)
        Lc0:
            throw r8
    }

    public final java.lang.Object anchoredDrag(T r7, androidx.compose.foundation.MutatePriority r8, kotlin.jvm.functions.Function4<? super androidx.compose.material3.internal.AnchoredDragScope, ? super androidx.compose.material3.internal.DraggableAnchors<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r6 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3 r0 = (androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3 r0 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3
            r0.<init>(r6, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r7 = r0.L$0
            androidx.compose.material3.internal.AnchoredDraggableState r7 = (androidx.compose.material3.internal.AnchoredDraggableState) r7
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L31
            goto L5d
        L31:
            r8 = move-exception
            goto L97
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.material3.internal.DraggableAnchors r10 = r6.getAnchors()
            boolean r10 = r10.hasAnchorFor(r7)
            if (r10 == 0) goto Lcf
            androidx.compose.material3.internal.InternalMutatorMutex r10 = r6.dragMutex     // Catch: java.lang.Throwable -> L95
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4 r2 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4     // Catch: java.lang.Throwable -> L95
            r2.<init>(r6, r7, r9, r5)     // Catch: java.lang.Throwable -> L95
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L95
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L95
            r0.label = r4     // Catch: java.lang.Throwable -> L95
            java.lang.Object r7 = r10.mutate(r8, r2, r0)     // Catch: java.lang.Throwable -> L95
            if (r7 != r1) goto L5c
            return r1
        L5c:
            r7 = r6
        L5d:
            r7.setDragTarget(r5)
            androidx.compose.material3.internal.DraggableAnchors r8 = r7.getAnchors()
            float r9 = r7.getOffset()
            java.lang.Object r8 = r8.closestAnchor(r9)
            if (r8 == 0) goto Ld2
            float r9 = r7.getOffset()
            androidx.compose.material3.internal.DraggableAnchors r10 = r7.getAnchors()
            float r10 = r10.positionOf(r8)
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Ld2
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r7.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Ld2
            r7.setCurrentValue(r8)
            goto Ld2
        L95:
            r8 = move-exception
            r7 = r6
        L97:
            r7.setDragTarget(r5)
            androidx.compose.material3.internal.DraggableAnchors r9 = r7.getAnchors()
            float r10 = r7.getOffset()
            java.lang.Object r9 = r9.closestAnchor(r10)
            if (r9 == 0) goto Lce
            float r10 = r7.getOffset()
            androidx.compose.material3.internal.DraggableAnchors r0 = r7.getAnchors()
            float r0 = r0.positionOf(r9)
            float r10 = r10 - r0
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r10 > 0) goto Lce
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r10 = r7.confirmValueChange
            java.lang.Object r10 = r10.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lce
            r7.setCurrentValue(r9)
        Lce:
            throw r8
        Lcf:
            r6.setCurrentValue(r7)
        Ld2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final float dispatchRawDelta(float r2) {
            r1 = this;
            float r2 = r1.newOffsetForDelta$material3_release(r2)
            float r0 = r1.getOffset()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L10
            r0 = 0
            goto L14
        L10:
            float r0 = r1.getOffset()
        L14:
            r1.setOffset(r2)
            float r2 = r2 - r0
            return r2
    }

    public final androidx.compose.material3.internal.DraggableAnchors<T> getAnchors() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.anchors$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.internal.DraggableAnchors r0 = (androidx.compose.material3.internal.DraggableAnchors) r0
            return r0
    }

    public final androidx.compose.animation.core.AnimationSpec<java.lang.Float> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r1.animationSpec
            return r0
    }

    public final T getClosestValue$material3_release() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.closestValue$delegate
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final kotlin.jvm.functions.Function1<T, java.lang.Boolean> getConfirmValueChange$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r0 = r1.confirmValueChange
            return r0
    }

    public final T getCurrentValue() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentValue$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final androidx.compose.foundation.gestures.DraggableState getDraggableState$material3_release() {
            r1 = this;
            androidx.compose.foundation.gestures.DraggableState r0 = r1.draggableState
            return r0
    }

    public final float getLastVelocity() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.lastVelocity$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float getOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.offset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> getPositionalThreshold$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r0 = r1.positionalThreshold
            return r0
    }

    public final float getProgress() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.progress$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public final T getTargetValue() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.targetValue$delegate
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getVelocityThreshold$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Float> r0 = r1.velocityThreshold
            return r0
    }

    public final boolean isAnimationRunning() {
            r1 = this;
            java.lang.Object r0 = r1.getDragTarget()
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final float newOffsetForDelta$material3_release(float r3) {
            r2 = this;
            float r0 = r2.getOffset()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto Lc
            r0 = 0
            goto L10
        Lc:
            float r0 = r2.getOffset()
        L10:
            float r0 = r0 + r3
            androidx.compose.material3.internal.DraggableAnchors r3 = r2.getAnchors()
            float r3 = r3.minAnchor()
            androidx.compose.material3.internal.DraggableAnchors r1 = r2.getAnchors()
            float r1 = r1.maxAnchor()
            float r3 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r1)
            return r3
    }

    public final float requireOffset() {
            r2 = this;
            float r0 = r2.getOffset()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lf
            float r0 = r2.getOffset()
            return r0
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object settle(float r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            java.lang.Object r0 = r3.getCurrentValue()
            float r1 = r3.requireOffset()
            java.lang.Object r1 = r3.computeTarget(r1, r0, r4)
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r2 = r3.confirmValueChange
            java.lang.Object r2 = r2.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L28
            java.lang.Object r4 = androidx.compose.material3.internal.AnchoredDraggableKt.animateTo(r3, r1, r4, r5)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L25
            return r4
        L25:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L28:
            java.lang.Object r4 = androidx.compose.material3.internal.AnchoredDraggableKt.animateTo(r3, r0, r4, r5)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L33
            return r4
        L33:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public final void updateAnchors(androidx.compose.material3.internal.DraggableAnchors<T> r2, T r3) {
            r1 = this;
            androidx.compose.material3.internal.DraggableAnchors r0 = r1.getAnchors()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L16
            r1.setAnchors(r2)
            boolean r2 = r1.trySnapTo(r3)
            if (r2 != 0) goto L16
            r1.setDragTarget(r3)
        L16:
            return
    }
}
