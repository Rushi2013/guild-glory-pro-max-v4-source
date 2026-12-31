package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016*\u0001\u0018\b\u0007\u0018\u0000 p*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001pB\u008f\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011\u0012#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\u0010\u0015B\u007f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011\u0012#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\u0010\u0016Jy\u0010P\u001a\u00020Q2\u0006\u0010K\u001a\u00028\u00002\b\b\u0002\u0010R\u001a\u00020S2W\u0010T\u001aS\b\u0001\u0012\u0004\u0012\u00020V\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(W\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(K\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0X\u0012\u0006\u0012\u0004\u0018\u00010\u00020U¢\u0006\u0002\bYH\u0086@¢\u0006\u0002\u0010ZJ\\\u0010P\u001a\u00020Q2\b\b\u0002\u0010R\u001a\u00020S2B\u0010T\u001a>\b\u0001\u0012\u0004\u0012\u00020V\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0X\u0012\u0006\u0012\u0004\u0018\u00010\u00020[¢\u0006\u0002\bYH\u0086@¢\u0006\u0002\u0010\\J%\u0010]\u001a\u00028\u00002\u0006\u0010:\u001a\u00020\b2\u0006\u0010#\u001a\u00028\u00002\u0006\u0010^\u001a\u00020\bH\u0002¢\u0006\u0002\u0010_J\u000e\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\bJ\u0015\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020\bH\u0000¢\u0006\u0002\bcJ\u001d\u0010?\u001a\u00020\b2\u0006\u0010d\u001a\u00028\u00002\u0006\u0010e\u001a\u00028\u0000H\u0007¢\u0006\u0002\u0010fJ\u0006\u0010g\u001a\u00020\bJ\u0016\u0010h\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010iJ\u0015\u0010j\u001a\u00020\u00142\u0006\u0010K\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010kJ#\u0010l\u001a\u00020Q2\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010n\u001a\u00028\u0000¢\u0006\u0002\u0010oR\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R7\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR/\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R+\u0010#\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010-\u001a\u0004\u0018\u00018\u00002\b\u0010\u001a\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\u0011\u00101\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b1\u00102R+\u00103\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b4\u00105\"\u0004\b6\u00107R+\u0010:\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u00109\u001a\u0004\b;\u00105\"\u0004\b<\u00107R/\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\"R!\u0010?\u001a\u00020\b8GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u0012\u0004\b@\u0010A\u001a\u0004\bB\u00105R+\u0010E\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010 \u001a\u0004\bF\u0010%\"\u0004\bG\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001b\u0010K\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010D\u001a\u0004\bL\u0010%R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010O¨\u0006q"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "T", "", "initialValue", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "positionalThreshold", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "velocityThreshold", "Lkotlin/Function0;", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "confirmValueChange", "newValue", "", "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/DraggableAnchors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;)V", "anchoredDragScope", "androidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1", "Landroidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1;", "<set-?>", "getAnchors", "()Landroidx/compose/foundation/gestures/DraggableAnchors;", "setAnchors", "(Landroidx/compose/foundation/gestures/DraggableAnchors;)V", "anchors$delegate", "Landroidx/compose/runtime/MutableState;", "getConfirmValueChange$foundation_release", "()Lkotlin/jvm/functions/Function1;", "currentValue", "getCurrentValue", "()Ljava/lang/Object;", "setCurrentValue", "(Ljava/lang/Object;)V", "currentValue$delegate", "getDecayAnimationSpec", "()Landroidx/compose/animation/core/DecayAnimationSpec;", "dragMutex", "Landroidx/compose/foundation/MutatorMutex;", "dragTarget", "getDragTarget", "setDragTarget", "dragTarget$delegate", "isAnimationRunning", "()Z", "lastVelocity", "getLastVelocity", "()F", "setLastVelocity", "(F)V", "lastVelocity$delegate", "Landroidx/compose/runtime/MutableFloatState;", "offset", "getOffset", "setOffset", "offset$delegate", "getPositionalThreshold$foundation_release", "progress", "getProgress$annotations", "()V", "getProgress", "progress$delegate", "Landroidx/compose/runtime/State;", "settledValue", "getSettledValue", "setSettledValue", "settledValue$delegate", "getSnapAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "targetValue", "getTargetValue", "targetValue$delegate", "getVelocityThreshold$foundation_release", "()Lkotlin/jvm/functions/Function0;", "anchoredDrag", "", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function4;", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchor", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeTarget", "velocity", "(FLjava/lang/Object;F)Ljava/lang/Object;", "dispatchRawDelta", "delta", "newOffsetForDelta", "newOffsetForDelta$foundation_release", "from", "to", "(Ljava/lang/Object;Ljava/lang/Object;)F", "requireOffset", "settle", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trySnapTo", "(Ljava/lang/Object;)Z", "updateAnchors", "newAnchors", "newTarget", "(Landroidx/compose/foundation/gestures/DraggableAnchors;Ljava/lang/Object;)V", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableState<T> {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.gestures.AnchoredDraggableState.Companion Companion = null;
    private final androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1<T> anchoredDragScope;
    private final androidx.compose.runtime.MutableState anchors$delegate;
    private final kotlin.jvm.functions.Function1<T, java.lang.Boolean> confirmValueChange;
    private final androidx.compose.runtime.MutableState currentValue$delegate;
    private final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec;
    private final androidx.compose.foundation.MutatorMutex dragMutex;
    private final androidx.compose.runtime.MutableState dragTarget$delegate;
    private final androidx.compose.runtime.MutableFloatState lastVelocity$delegate;
    private final androidx.compose.runtime.MutableFloatState offset$delegate;
    private final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> positionalThreshold;
    private final androidx.compose.runtime.State progress$delegate;
    private final androidx.compose.runtime.MutableState settledValue$delegate;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> snapAnimationSpec;
    private final androidx.compose.runtime.State targetValue$delegate;
    private final kotlin.jvm.functions.Function0<java.lang.Float> velocityThreshold;



    /* compiled from: AnchoredDraggable.kt */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0087\u0001\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\b\b\u0001\u0010\u0006*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00140\rH\u0007¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "T", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "positionalThreshold", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "distance", "velocityThreshold", "Lkotlin/Function0;", "confirmValueChange", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ androidx.compose.runtime.saveable.Saver Saver$default(androidx.compose.foundation.gestures.AnchoredDraggableState.Companion r6, androidx.compose.animation.core.AnimationSpec r7, androidx.compose.animation.core.DecayAnimationSpec r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
                r12 = r12 & 16
                if (r12 == 0) goto L8
                androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$1 r11 = androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            L8:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                androidx.compose.runtime.saveable.Saver r6 = r0.Saver(r1, r2, r3, r4, r5)
                return r6
        }

        public final <T> androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.gestures.AnchoredDraggableState<T>, T> Saver(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r9, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r10, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r11, kotlin.jvm.functions.Function0<java.lang.Float> r12, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r13) {
                r8 = this;
                androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$2 r0 = androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$2.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$3 r7 = new androidx.compose.foundation.gestures.AnchoredDraggableState$Companion$Saver$3
                r1 = r7
                r2 = r11
                r3 = r12
                r4 = r9
                r5 = r10
                r6 = r13
                r1.<init>(r2, r3, r4, r5, r6)
                kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
                androidx.compose.runtime.saveable.Saver r9 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r7)
                return r9
        }
    }

    static {
            androidx.compose.foundation.gestures.AnchoredDraggableState$Companion r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.AnchoredDraggableState.Companion = r0
            return
    }

    public AnchoredDraggableState(T r8, androidx.compose.foundation.gestures.DraggableAnchors<T> r9, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r10, kotlin.jvm.functions.Function0<java.lang.Float> r11, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r12, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r13, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r14) {
            r7 = this;
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.setAnchors(r9)
            r7.trySnapTo(r8)
            return
    }

    public /* synthetic */ AnchoredDraggableState(java.lang.Object r10, androidx.compose.foundation.gestures.DraggableAnchors r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function0 r13, androidx.compose.animation.core.AnimationSpec r14, androidx.compose.animation.core.DecayAnimationSpec r15, kotlin.jvm.functions.Function1 r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r9 = this;
            r0 = r17 & 64
            if (r0 == 0) goto La
            androidx.compose.foundation.gestures.AnchoredDraggableState$2 r0 = androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass2.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r8 = r0
            goto Lc
        La:
            r8 = r16
        Lc:
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public AnchoredDraggableState(T r1, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r2, kotlin.jvm.functions.Function0<java.lang.Float> r3, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r4, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r5, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r6) {
            r0 = this;
            r0.<init>()
            r0.positionalThreshold = r2
            r0.velocityThreshold = r3
            r0.snapAnimationSpec = r4
            r0.decayAnimationSpec = r5
            r0.confirmValueChange = r6
            androidx.compose.foundation.MutatorMutex r2 = new androidx.compose.foundation.MutatorMutex
            r2.<init>()
            r0.dragMutex = r2
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.currentValue$delegate = r4
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.settledValue$delegate = r1
            androidx.compose.foundation.gestures.AnchoredDraggableState$targetValue$2 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableState$targetValue$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.targetValue$delegate = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.offset$delegate = r1
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.foundation.gestures.AnchoredDraggableState$progress$2 r4 = new androidx.compose.foundation.gestures.AnchoredDraggableState$progress$2
            r4.<init>(r0)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1, r4)
            r0.progress$delegate = r1
            r1 = 0
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.lastVelocity$delegate = r1
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r0.dragTarget$delegate = r1
            androidx.compose.foundation.gestures.MapDraggableAnchors r1 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$emptyDraggableAnchors()
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.anchors$delegate = r1
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1
            r1.<init>(r0)
            r0.anchoredDragScope = r1
            return
    }

    public /* synthetic */ AnchoredDraggableState(java.lang.Object r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10, androidx.compose.animation.core.AnimationSpec r11, androidx.compose.animation.core.DecayAnimationSpec r12, kotlin.jvm.functions.Function1 r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r7 = this;
            r14 = r14 & 32
            if (r14 == 0) goto L8
            androidx.compose.foundation.gestures.AnchoredDraggableState$1 r13 = androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass1.INSTANCE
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

    public static final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1 access$getAnchoredDragScope$p(androidx.compose.foundation.gestures.AnchoredDraggableState r0) {
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1<T> r0 = r0.anchoredDragScope
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getDragTarget(androidx.compose.foundation.gestures.AnchoredDraggableState r0) {
            java.lang.Object r0 = r0.getDragTarget()
            return r0
    }

    public static final /* synthetic */ void access$setCurrentValue(androidx.compose.foundation.gestures.AnchoredDraggableState r0, java.lang.Object r1) {
            r0.setCurrentValue(r1)
            return
    }

    public static final /* synthetic */ void access$setDragTarget(androidx.compose.foundation.gestures.AnchoredDraggableState r0, java.lang.Object r1) {
            r0.setDragTarget(r1)
            return
    }

    public static final /* synthetic */ void access$setLastVelocity(androidx.compose.foundation.gestures.AnchoredDraggableState r0, float r1) {
            r0.setLastVelocity(r1)
            return
    }

    public static final /* synthetic */ void access$setOffset(androidx.compose.foundation.gestures.AnchoredDraggableState r0, float r1) {
            r0.setOffset(r1)
            return
    }

    public static final /* synthetic */ void access$setSettledValue(androidx.compose.foundation.gestures.AnchoredDraggableState r0, java.lang.Object r1) {
            r0.setSettledValue(r1)
            return
    }

    public static /* synthetic */ java.lang.Object anchoredDrag$default(androidx.compose.foundation.gestures.AnchoredDraggableState r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function3 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.anchoredDrag(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.Object anchoredDrag$default(androidx.compose.foundation.gestures.AnchoredDraggableState r0, java.lang.Object r1, androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function4 r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            if (r5 == 0) goto L6
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.anchoredDrag(r1, r2, r3, r4)
            return r0
    }

    private final T computeTarget(float r7, T r8, float r9) {
            r6 = this;
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r6.getAnchors()
            float r1 = r0.positionOf(r8)
            kotlin.jvm.functions.Function0<java.lang.Float> r2 = r6.velocityThreshold
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r3 != 0) goto L19
            goto L79
        L19:
            boolean r3 = java.lang.Float.isNaN(r1)
            if (r3 == 0) goto L20
            goto L79
        L20:
            float r3 = java.lang.Math.abs(r9)
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 < 0) goto L41
            float r8 = java.lang.Math.signum(r9)
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 <= 0) goto L38
            goto L39
        L38:
            r3 = r4
        L39:
            java.lang.Object r8 = r0.closestAnchor(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            goto L79
        L41:
            float r9 = r7 - r1
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 <= 0) goto L48
            goto L49
        L48:
            r3 = r4
        L49:
            java.lang.Object r9 = r0.closestAnchor(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            float r0 = r0.positionOf(r9)
            float r0 = r1 - r0
            float r0 = java.lang.Math.abs(r0)
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r2 = r6.positionalThreshold
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r1 - r7
            float r7 = java.lang.Math.abs(r1)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 > 0) goto L78
            goto L79
        L78:
            r8 = r9
        L79:
            return r8
    }

    private final T getDragTarget() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.dragTarget$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @kotlin.Deprecated(message = "Use the progress function to query the progress between two specified anchors.", replaceWith = @kotlin.ReplaceWith(expression = "progress(state.settledValue, state.targetValue)", imports = {}))
    public static /* synthetic */ void getProgress$annotations() {
            return
    }

    private final void setAnchors(androidx.compose.foundation.gestures.DraggableAnchors<T> r2) {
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

    private final void setSettledValue(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.settledValue$delegate
            r0.setValue(r2)
            return
    }

    private final boolean trySnapTo(T r8) {
            r7 = this;
            androidx.compose.foundation.MutatorMutex r0 = r7.dragMutex
            boolean r1 = r0.tryLock()
            if (r1 == 0) goto L32
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1<T> r2 = r7.anchoredDragScope     // Catch: java.lang.Throwable -> L2d
            androidx.compose.foundation.gestures.DraggableAnchors r3 = r7.getAnchors()     // Catch: java.lang.Throwable -> L2d
            float r3 = r3.positionOf(r8)     // Catch: java.lang.Throwable -> L2d
            boolean r4 = java.lang.Float.isNaN(r3)     // Catch: java.lang.Throwable -> L2d
            if (r4 != 0) goto L23
            androidx.compose.foundation.gestures.AnchoredDragScope r2 = (androidx.compose.foundation.gestures.AnchoredDragScope) r2     // Catch: java.lang.Throwable -> L2d
            r4 = 0
            r5 = 2
            r6 = 0
            androidx.compose.foundation.gestures.AnchoredDragScope.dragTo$default(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2d
            r7.setDragTarget(r6)     // Catch: java.lang.Throwable -> L2d
        L23:
            r7.setCurrentValue(r8)     // Catch: java.lang.Throwable -> L2d
            r7.setSettledValue(r8)     // Catch: java.lang.Throwable -> L2d
            r0.unlock()
            goto L32
        L2d:
            r8 = move-exception
            r0.unlock()
            throw r8
        L32:
            return r1
    }

    public static /* synthetic */ void updateAnchors$default(androidx.compose.foundation.gestures.AnchoredDraggableState r0, androidx.compose.foundation.gestures.DraggableAnchors r1, java.lang.Object r2, int r3, java.lang.Object r4) {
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

    public final java.lang.Object anchoredDrag(androidx.compose.foundation.MutatePriority r4, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.AnchoredDragScope, ? super androidx.compose.foundation.gestures.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            androidx.compose.foundation.MutatorMutex r0 = r3.dragMutex
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2
            r2 = 0
            r1.<init>(r3, r5, r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r4 = r0.mutate(r4, r1, r6)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L15
            return r4
        L15:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public final java.lang.Object anchoredDrag(T r6, androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.gestures.AnchoredDragScope, ? super androidx.compose.foundation.gestures.DraggableAnchors<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r5 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3
            r0.<init>(r5, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.gestures.AnchoredDraggableState r6 = (androidx.compose.foundation.gestures.AnchoredDraggableState) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2f
            goto L5b
        L2f:
            r7 = move-exception
            goto L61
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.foundation.gestures.DraggableAnchors r9 = r5.getAnchors()
            boolean r9 = r9.hasAnchorFor(r6)
            if (r9 == 0) goto L65
            androidx.compose.foundation.MutatorMutex r9 = r5.dragMutex     // Catch: java.lang.Throwable -> L5f
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4 r2 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4     // Catch: java.lang.Throwable -> L5f
            r2.<init>(r5, r6, r8, r4)     // Catch: java.lang.Throwable -> L5f
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L5f
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L5f
            r0.label = r3     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r9.mutate(r7, r2, r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r1) goto L5a
            return r1
        L5a:
            r6 = r5
        L5b:
            r6.setDragTarget(r4)
            goto L79
        L5f:
            r7 = move-exception
            r6 = r5
        L61:
            r6.setDragTarget(r4)
            throw r7
        L65:
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r7 = r5.confirmValueChange
            java.lang.Object r7 = r7.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L79
            r5.setSettledValue(r6)
            r5.setCurrentValue(r6)
        L79:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public final float dispatchRawDelta(float r2) {
            r1 = this;
            float r2 = r1.newOffsetForDelta$foundation_release(r2)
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

    public final androidx.compose.foundation.gestures.DraggableAnchors<T> getAnchors() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.anchors$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.gestures.DraggableAnchors r0 = (androidx.compose.foundation.gestures.DraggableAnchors) r0
            return r0
    }

    public final kotlin.jvm.functions.Function1<T, java.lang.Boolean> getConfirmValueChange$foundation_release() {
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

    public final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> getDecayAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r1.decayAnimationSpec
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

    public final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> getPositionalThreshold$foundation_release() {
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

    public final T getSettledValue() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.settledValue$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final androidx.compose.animation.core.AnimationSpec<java.lang.Float> getSnapAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r1.snapAnimationSpec
            return r0
    }

    public final T getTargetValue() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.targetValue$delegate
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getVelocityThreshold$foundation_release() {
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

    public final float newOffsetForDelta$foundation_release(float r3) {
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
            androidx.compose.foundation.gestures.DraggableAnchors r3 = r2.getAnchors()
            float r3 = r3.minAnchor()
            androidx.compose.foundation.gestures.DraggableAnchors r1 = r2.getAnchors()
            float r1 = r1.maxAnchor()
            float r3 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r1)
            return r3
    }

    public final float progress(T r4, T r5) {
            r3 = this;
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r3.getAnchors()
            float r4 = r0.positionOf(r4)
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r3.getAnchors()
            float r5 = r0.positionOf(r5)
            float r0 = r3.getOffset()
            float r1 = java.lang.Math.min(r4, r5)
            float r2 = java.lang.Math.max(r4, r5)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            float r0 = r0 - r4
            float r5 = r5 - r4
            float r0 = r0 / r5
            boolean r4 = java.lang.Float.isNaN(r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r4 != 0) goto L40
            r4 = 897988541(0x358637bd, float:1.0E-6)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L34
            r5 = 0
            goto L40
        L34:
            r4 = 1065353199(0x3f7fffef, float:0.999999)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L3c
            goto L40
        L3c:
            float r5 = java.lang.Math.abs(r0)
        L40:
            return r5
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

    public final java.lang.Object settle(float r4, kotlin.coroutines.Continuation<? super java.lang.Float> r5) {
            r3 = this;
            java.lang.Object r0 = r3.getCurrentValue()
            float r1 = r3.requireOffset()
            java.lang.Object r1 = r3.computeTarget(r1, r0, r4)
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r2 = r3.confirmValueChange
            java.lang.Object r2 = r2.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1f
            java.lang.Object r4 = androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay(r3, r1, r4, r5)
            return r4
        L1f:
            java.lang.Object r4 = androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay(r3, r0, r4, r5)
            return r4
    }

    public final void updateAnchors(androidx.compose.foundation.gestures.DraggableAnchors<T> r2, T r3) {
            r1 = this;
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r1.getAnchors()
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
