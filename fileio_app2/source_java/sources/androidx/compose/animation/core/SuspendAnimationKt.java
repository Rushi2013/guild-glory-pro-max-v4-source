package androidx.compose.animation.core;
/* compiled from: SuspendAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a\u0096\u0001\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u000b2\u0006\u0010\f\u001a\u0002H\u00072\u0006\u0010\r\u001a\u0002H\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u0001H\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u001026\u0010\u0011\u001a2\u0012\u0013\u0012\u0011H\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u0012H\u0086@¢\u0006\u0002\u0010\u0017\u001ap\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u00012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001026\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u0012H\u0086@¢\u0006\u0002\u0010\u0018\u001a^\u0010\u0019\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u001a26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u0012H\u0086@¢\u0006\u0002\u0010\u001b\u001as\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b#H\u0080@¢\u0006\u0002\u0010$\u001am\u0010\u0019\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00070%2\b\b\u0002\u0010&\u001a\u00020'2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b#H\u0086@¢\u0006\u0002\u0010(\u001aw\u0010)\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001c2\u0006\u0010\r\u001a\u0002H\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u00102\b\b\u0002\u0010&\u001a\u00020'2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b#H\u0086@¢\u0006\u0002\u0010*\u001aW\u0010+\u001a\u0002H,\"\u0004\b\u0000\u0010,\"\u0004\b\u0001\u0010\u0007\"\b\b\u0002\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001e2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(.\u0012\u0004\u0012\u0002H,0!H\u0082@¢\u0006\u0002\u0010/\u001a\u0085\u0001\u00100\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"2\u0006\u0010.\u001a\u00020 2\u0006\u00101\u001a\u00020 2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001e2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001c2#\u0010\u0011\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b#H\u0002\u001a\u0085\u0001\u00104\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"2\u0006\u0010.\u001a\u00020 2\u0006\u0010\u0000\u001a\u00020\u00012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001e2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001c2#\u0010\u0011\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b#H\u0002\u001a<\u00105\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\"2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u001cH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u00066"}, d2 = {"durationScale", "", "Lkotlin/coroutines/CoroutineContext;", "getDurationScale", "(Lkotlin/coroutines/CoroutineContext;)F", "animate", "", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "targetValue", "initialVelocity", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "velocity", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(FFFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateDecay", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "(FFLandroidx/compose/animation/core/FloatDecayAnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/AnimationState;", "animation", "Landroidx/compose/animation/core/Animation;", "startTimeNanos", "", "Lkotlin/Function1;", "Landroidx/compose/animation/core/AnimationScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/Animation;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "sequentialAnimation", "", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callWithFrameNanos", "R", "onFrame", "frameTimeNanos", "(Landroidx/compose/animation/core/Animation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doAnimationFrame", "playTimeNanos", "anim", "state", "doAnimationFrameWithScale", "updateState", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SuspendAnimationKt {
    public static final /* synthetic */ java.lang.Object access$callWithFrameNanos(androidx.compose.animation.core.Animation r0, kotlin.jvm.functions.Function1 r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = callWithFrameNanos(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$doAnimationFrameWithScale(androidx.compose.animation.core.AnimationScope r0, long r1, float r3, androidx.compose.animation.core.Animation r4, androidx.compose.animation.core.AnimationState r5, kotlin.jvm.functions.Function1 r6) {
            doAnimationFrameWithScale(r0, r1, r3, r4, r5, r6)
            return
    }

    public static final java.lang.Object animate(float r8, float r9, float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            kotlin.jvm.internal.FloatCompanionObject r0 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.Object r8 = animate(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L20
            return r8
        L20:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object animate(androidx.compose.animation.core.AnimationState<T, V> r25, androidx.compose.animation.core.Animation<T, V> r26, long r27, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.AnimationScope<T, V>, kotlin.Unit> r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
            r9 = r25
            r0 = r26
            r1 = r30
            boolean r2 = r1 instanceof androidx.compose.animation.core.SuspendAnimationKt$animate$4
            if (r2 == 0) goto L1a
            r2 = r1
            androidx.compose.animation.core.SuspendAnimationKt$animate$4 r2 = (androidx.compose.animation.core.SuspendAnimationKt$animate$4) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L1a
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1f
        L1a:
            androidx.compose.animation.core.SuspendAnimationKt$animate$4 r2 = new androidx.compose.animation.core.SuspendAnimationKt$animate$4
            r2.<init>(r1)
        L1f:
            r10 = r2
            java.lang.Object r1 = r10.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r12 = 2
            r13 = 1
            if (r2 == 0) goto L66
            if (r2 == r13) goto L4a
            if (r2 != r12) goto L42
            java.lang.Object r0 = r10.L$3
            r2 = r0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r0 = r10.L$2
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r3 = r10.L$1
            androidx.compose.animation.core.Animation r3 = (androidx.compose.animation.core.Animation) r3
            java.lang.Object r4 = r10.L$0
            androidx.compose.animation.core.AnimationState r4 = (androidx.compose.animation.core.AnimationState) r4
            goto L5b
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4a:
            java.lang.Object r0 = r10.L$3
            r2 = r0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r0 = r10.L$2
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r3 = r10.L$1
            androidx.compose.animation.core.Animation r3 = (androidx.compose.animation.core.Animation) r3
            java.lang.Object r4 = r10.L$0
            androidx.compose.animation.core.AnimationState r4 = (androidx.compose.animation.core.AnimationState) r4
        L5b:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.util.concurrent.CancellationException -> L62
            r8 = r0
            r0 = r3
            goto Le7
        L62:
            r0 = move-exception
            r9 = r4
            goto L128
        L66:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = 0
            java.lang.Object r15 = r0.getValueFromNanos(r1)
            androidx.compose.animation.core.AnimationVector r17 = r0.getVelocityVectorFromNanos(r1)
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
            r14.<init>()
            r1 = -9223372036854775808
            int r1 = (r27 > r1 ? 1 : (r27 == r1 ? 0 : -1))
            if (r1 != 0) goto Lae
            kotlin.coroutines.CoroutineContext r1 = r10.getContext()     // Catch: java.util.concurrent.CancellationException -> L126
            float r7 = getDurationScale(r1)     // Catch: java.util.concurrent.CancellationException -> L126
            androidx.compose.animation.core.SuspendAnimationKt$animate$6 r16 = new androidx.compose.animation.core.SuspendAnimationKt$animate$6     // Catch: java.util.concurrent.CancellationException -> L126
            r1 = r16
            r2 = r14
            r3 = r15
            r4 = r26
            r5 = r17
            r6 = r25
            r8 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L126
            r1 = r16
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1     // Catch: java.util.concurrent.CancellationException -> L126
            r10.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> L126
            r10.L$1 = r0     // Catch: java.util.concurrent.CancellationException -> L126
            r8 = r29
            r10.L$2 = r8     // Catch: java.util.concurrent.CancellationException -> L126
            r10.L$3 = r14     // Catch: java.util.concurrent.CancellationException -> L126
            r10.label = r13     // Catch: java.util.concurrent.CancellationException -> L126
            java.lang.Object r1 = callWithFrameNanos(r0, r1, r10)     // Catch: java.util.concurrent.CancellationException -> L126
            if (r1 != r11) goto Le5
            return r11
        Lae:
            r8 = r29
            androidx.compose.animation.core.AnimationScope r13 = new androidx.compose.animation.core.AnimationScope     // Catch: java.util.concurrent.CancellationException -> L126
            androidx.compose.animation.core.TwoWayConverter r16 = r26.getTypeConverter()     // Catch: java.util.concurrent.CancellationException -> L126
            java.lang.Object r20 = r26.getTargetValue()     // Catch: java.util.concurrent.CancellationException -> L126
            androidx.compose.animation.core.SuspendAnimationKt$animate$7 r1 = new androidx.compose.animation.core.SuspendAnimationKt$animate$7     // Catch: java.util.concurrent.CancellationException -> L126
            r1.<init>(r9)     // Catch: java.util.concurrent.CancellationException -> L126
            r24 = r1
            kotlin.jvm.functions.Function0 r24 = (kotlin.jvm.functions.Function0) r24     // Catch: java.util.concurrent.CancellationException -> L126
            r23 = 1
            r7 = r14
            r14 = r13
            r18 = r27
            r21 = r27
            r14.<init>(r15, r16, r17, r18, r20, r21, r23, r24)     // Catch: java.util.concurrent.CancellationException -> L123
            kotlin.coroutines.CoroutineContext r1 = r10.getContext()     // Catch: java.util.concurrent.CancellationException -> L123
            float r4 = getDurationScale(r1)     // Catch: java.util.concurrent.CancellationException -> L123
            r1 = r13
            r2 = r27
            r5 = r26
            r6 = r25
            r14 = r7
            r7 = r29
            doAnimationFrameWithScale(r1, r2, r4, r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> L126
            r14.element = r13     // Catch: java.util.concurrent.CancellationException -> L126
        Le5:
            r4 = r9
            r2 = r14
        Le7:
            T r1 = r2.element     // Catch: java.util.concurrent.CancellationException -> L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.util.concurrent.CancellationException -> L62
            androidx.compose.animation.core.AnimationScope r1 = (androidx.compose.animation.core.AnimationScope) r1     // Catch: java.util.concurrent.CancellationException -> L62
            boolean r1 = r1.isRunning()     // Catch: java.util.concurrent.CancellationException -> L62
            if (r1 == 0) goto L120
            kotlin.coroutines.CoroutineContext r1 = r10.getContext()     // Catch: java.util.concurrent.CancellationException -> L62
            float r1 = getDurationScale(r1)     // Catch: java.util.concurrent.CancellationException -> L62
            androidx.compose.animation.core.SuspendAnimationKt$animate$9 r3 = new androidx.compose.animation.core.SuspendAnimationKt$animate$9     // Catch: java.util.concurrent.CancellationException -> L62
            r25 = r3
            r26 = r2
            r27 = r1
            r28 = r0
            r29 = r4
            r30 = r8
            r25.<init>(r26, r27, r28, r29, r30)     // Catch: java.util.concurrent.CancellationException -> L62
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: java.util.concurrent.CancellationException -> L62
            r10.L$0 = r4     // Catch: java.util.concurrent.CancellationException -> L62
            r10.L$1 = r0     // Catch: java.util.concurrent.CancellationException -> L62
            r10.L$2 = r8     // Catch: java.util.concurrent.CancellationException -> L62
            r10.L$3 = r2     // Catch: java.util.concurrent.CancellationException -> L62
            r10.label = r12     // Catch: java.util.concurrent.CancellationException -> L62
            java.lang.Object r1 = callWithFrameNanos(r0, r3, r10)     // Catch: java.util.concurrent.CancellationException -> L62
            if (r1 != r11) goto Le7
            return r11
        L120:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L123:
            r0 = move-exception
            r14 = r7
            goto L127
        L126:
            r0 = move-exception
        L127:
            r2 = r14
        L128:
            T r1 = r2.element
            androidx.compose.animation.core.AnimationScope r1 = (androidx.compose.animation.core.AnimationScope) r1
            r3 = 0
            if (r1 != 0) goto L130
            goto L133
        L130:
            r1.setRunning$animation_core_release(r3)
        L133:
            T r1 = r2.element
            androidx.compose.animation.core.AnimationScope r1 = (androidx.compose.animation.core.AnimationScope) r1
            if (r1 == 0) goto L148
            long r1 = r1.getLastFrameTimeNanos()
            long r4 = r9.getLastFrameTimeNanos()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L148
            r9.setRunning$animation_core_release(r3)
        L148:
            throw r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object animate(androidx.compose.animation.core.TwoWayConverter<T, V> r15, T r16, T r17, T r18, androidx.compose.animation.core.AnimationSpec<T> r19, kotlin.jvm.functions.Function2<? super T, ? super T, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            r0 = r18
            if (r0 == 0) goto L14
            kotlin.jvm.functions.Function1 r1 = r15.getConvertToVector()
            java.lang.Object r0 = r1.invoke(r0)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            if (r0 != 0) goto L11
            goto L14
        L11:
            r7 = r16
            goto L24
        L14:
            kotlin.jvm.functions.Function1 r0 = r15.getConvertToVector()
            r7 = r16
            java.lang.Object r0 = r0.invoke(r7)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r0)
        L24:
            androidx.compose.animation.core.TargetBasedAnimation r12 = new androidx.compose.animation.core.TargetBasedAnimation
            r1 = r12
            r2 = r19
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.animation.core.AnimationState r13 = new androidx.compose.animation.core.AnimationState
            r10 = 56
            r11 = 0
            r5 = 0
            r8 = 0
            r14 = 0
            r1 = r13
            r2 = r15
            r3 = r16
            r4 = r0
            r7 = r8
            r9 = r14
            r1.<init>(r2, r3, r4, r5, r7, r9, r10, r11)
            r2 = r12
            androidx.compose.animation.core.Animation r2 = (androidx.compose.animation.core.Animation) r2
            androidx.compose.animation.core.SuspendAnimationKt$animate$3 r0 = new androidx.compose.animation.core.SuspendAnimationKt$animate$3
            r1 = r15
            r3 = r20
            r0.<init>(r3, r15)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r7 = 2
            r8 = 0
            r3 = 0
            r1 = r13
            r6 = r21
            java.lang.Object r0 = animate$default(r1, r2, r3, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L66
            return r0
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static /* synthetic */ java.lang.Object animate$default(float r7, float r8, float r9, androidx.compose.animation.core.AnimationSpec r10, kotlin.jvm.functions.Function2 r11, kotlin.coroutines.Continuation r12, int r13, java.lang.Object r14) {
            r14 = r13 & 4
            r0 = 0
            if (r14 == 0) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = r9
        L8:
            r9 = r13 & 8
            if (r9 == 0) goto L15
            r9 = 7
            r10 = 0
            androidx.compose.animation.core.SpringSpec r9 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r0, r10, r9, r10)
            r10 = r9
            androidx.compose.animation.core.AnimationSpec r10 = (androidx.compose.animation.core.AnimationSpec) r10
        L15:
            r4 = r10
            r1 = r7
            r2 = r8
            r5 = r11
            r6 = r12
            java.lang.Object r7 = animate(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* synthetic */ java.lang.Object animate$default(androidx.compose.animation.core.AnimationState r6, androidx.compose.animation.core.Animation r7, long r8, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto L6
            r8 = -9223372036854775808
        L6:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L10
            androidx.compose.animation.core.SuspendAnimationKt$animate$5 r8 = androidx.compose.animation.core.SuspendAnimationKt$animate$5.INSTANCE
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        L10:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            java.lang.Object r6 = animate(r0, r1, r2, r4, r5)
            return r6
    }

    public static /* synthetic */ java.lang.Object animate$default(androidx.compose.animation.core.TwoWayConverter r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12, androidx.compose.animation.core.AnimationSpec r13, kotlin.jvm.functions.Function2 r14, kotlin.coroutines.Continuation r15, int r16, java.lang.Object r17) {
            r0 = r16 & 8
            r1 = 0
            if (r0 == 0) goto L7
            r5 = r1
            goto L8
        L7:
            r5 = r12
        L8:
            r0 = r16 & 16
            if (r0 == 0) goto L16
            r0 = 7
            r2 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r2, r1, r0, r1)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            r6 = r0
            goto L17
        L16:
            r6 = r13
        L17:
            r2 = r9
            r3 = r10
            r4 = r11
            r7 = r14
            r8 = r15
            java.lang.Object r0 = animate(r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static final java.lang.Object animateDecay(float r18, float r19, androidx.compose.animation.core.FloatDecayAnimationSpec r20, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
            r0 = r18
            r1 = r19
            r2 = r20
            androidx.compose.animation.core.DecayAnimation r9 = androidx.compose.animation.core.AnimationKt.DecayAnimation(r2, r0, r1)
            r7 = 28
            r8 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            androidx.compose.animation.core.AnimationState r10 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r0, r1, r2, r4, r6, r7, r8)
            r11 = r9
            androidx.compose.animation.core.Animation r11 = (androidx.compose.animation.core.Animation) r11
            androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2 r0 = new androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2
            r1 = r21
            r0.<init>(r1)
            r14 = r0
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r16 = 2
            r17 = 0
            r12 = 0
            r15 = r22
            java.lang.Object r0 = animate$default(r10, r11, r12, r14, r15, r16, r17)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L36
            return r0
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object animateDecay(androidx.compose.animation.core.AnimationState<T, V> r10, androidx.compose.animation.core.DecayAnimationSpec<T> r11, boolean r12, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.AnimationScope<T, V>, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            java.lang.Object r0 = r10.getValue()
            androidx.compose.animation.core.AnimationVector r1 = r10.getVelocityVector()
            androidx.compose.animation.core.TwoWayConverter r2 = r10.getTypeConverter()
            androidx.compose.animation.core.DecayAnimation r3 = new androidx.compose.animation.core.DecayAnimation
            r3.<init>(r11, r2, r0, r1)
            r5 = r3
            androidx.compose.animation.core.Animation r5 = (androidx.compose.animation.core.Animation) r5
            if (r12 == 0) goto L1b
            long r11 = r10.getLastFrameTimeNanos()
            goto L1d
        L1b:
            r11 = -9223372036854775808
        L1d:
            r6 = r11
            r4 = r10
            r8 = r13
            r9 = r14
            java.lang.Object r10 = animate(r4, r5, r6, r8, r9)
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r11) goto L2c
            return r10
        L2c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
    }

    public static /* synthetic */ java.lang.Object animateDecay$default(androidx.compose.animation.core.AnimationState r0, androidx.compose.animation.core.DecayAnimationSpec r1, boolean r2, kotlin.jvm.functions.Function1 r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 0
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto Ld
            androidx.compose.animation.core.SuspendAnimationKt$animateDecay$4 r3 = androidx.compose.animation.core.SuspendAnimationKt$animateDecay$4.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        Ld:
            java.lang.Object r0 = animateDecay(r0, r1, r2, r3, r4)
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object animateTo(androidx.compose.animation.core.AnimationState<T, V> r13, T r14, androidx.compose.animation.core.AnimationSpec<T> r15, boolean r16, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.AnimationScope<T, V>, kotlin.Unit> r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
            java.lang.Object r3 = r13.getValue()
            androidx.compose.animation.core.TwoWayConverter r2 = r13.getTypeConverter()
            androidx.compose.animation.core.AnimationVector r5 = r13.getVelocityVector()
            androidx.compose.animation.core.TargetBasedAnimation r6 = new androidx.compose.animation.core.TargetBasedAnimation
            r0 = r6
            r1 = r15
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r6
            androidx.compose.animation.core.Animation r8 = (androidx.compose.animation.core.Animation) r8
            if (r16 == 0) goto L1e
            long r0 = r13.getLastFrameTimeNanos()
            goto L20
        L1e:
            r0 = -9223372036854775808
        L20:
            r9 = r0
            r7 = r13
            r11 = r17
            r12 = r18
            java.lang.Object r0 = animate(r7, r8, r9, r11, r12)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L31
            return r0
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static /* synthetic */ java.lang.Object animateTo$default(androidx.compose.animation.core.AnimationState r6, java.lang.Object r7, androidx.compose.animation.core.AnimationSpec r8, boolean r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto Ld
            r8 = 7
            r13 = 0
            r0 = 0
            androidx.compose.animation.core.SpringSpec r8 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r13, r13, r0, r8, r0)
            androidx.compose.animation.core.AnimationSpec r8 = (androidx.compose.animation.core.AnimationSpec) r8
        Ld:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L13
            r9 = 0
        L13:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L1d
            androidx.compose.animation.core.SuspendAnimationKt$animateTo$2 r8 = androidx.compose.animation.core.SuspendAnimationKt$animateTo$2.INSTANCE
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        L1d:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            java.lang.Object r6 = animateTo(r0, r1, r2, r3, r4, r5)
            return r6
    }

    private static final <R, T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object callWithFrameNanos(androidx.compose.animation.core.Animation<T, V> r0, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            boolean r0 = r0.isInfinite()
            if (r0 == 0) goto Lb
            java.lang.Object r0 = androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(r1, r2)
            return r0
        Lb:
            androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2 r0 = new androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r0 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r0, r2)
            return r0
    }

    private static final <T, V extends androidx.compose.animation.core.AnimationVector> void doAnimationFrame(androidx.compose.animation.core.AnimationScope<T, V> r0, long r1, long r3, androidx.compose.animation.core.Animation<T, V> r5, androidx.compose.animation.core.AnimationState<T, V> r6, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.AnimationScope<T, V>, kotlin.Unit> r7) {
            r0.setLastFrameTimeNanos$animation_core_release(r1)
            java.lang.Object r1 = r5.getValueFromNanos(r3)
            r0.setValue$animation_core_release(r1)
            androidx.compose.animation.core.AnimationVector r1 = r5.getVelocityVectorFromNanos(r3)
            r0.setVelocityVector$animation_core_release(r1)
            boolean r1 = r5.isFinishedFromNanos(r3)
            if (r1 == 0) goto L22
            long r1 = r0.getLastFrameTimeNanos()
            r0.setFinishedTimeNanos$animation_core_release(r1)
            r1 = 0
            r0.setRunning$animation_core_release(r1)
        L22:
            updateState(r0, r6)
            r7.invoke(r0)
            return
    }

    private static final <T, V extends androidx.compose.animation.core.AnimationVector> void doAnimationFrameWithScale(androidx.compose.animation.core.AnimationScope<T, V> r10, long r11, float r13, androidx.compose.animation.core.Animation<T, V> r14, androidx.compose.animation.core.AnimationState<T, V> r15, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.AnimationScope<T, V>, kotlin.Unit> r16) {
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            long r0 = r14.getDurationNanos()
            goto L13
        La:
            long r0 = r10.getStartTimeNanos()
            long r0 = r11 - r0
            float r0 = (float) r0
            float r0 = r0 / r13
            long r0 = (long) r0
        L13:
            r5 = r0
            r2 = r10
            r3 = r11
            r7 = r14
            r8 = r15
            r9 = r16
            doAnimationFrame(r2, r3, r5, r7, r8, r9)
            return
    }

    public static final float getDurationScale(kotlin.coroutines.CoroutineContext r1) {
            androidx.compose.ui.MotionDurationScale$Key r0 = androidx.compose.ui.MotionDurationScale.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r1 = r1.get(r0)
            androidx.compose.ui.MotionDurationScale r1 = (androidx.compose.ui.MotionDurationScale) r1
            if (r1 == 0) goto L11
            float r1 = r1.getScaleFactor()
            goto L13
        L11:
            r1 = 1065353216(0x3f800000, float:1.0)
        L13:
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 != 0) goto L22
            java.lang.String r0 = "negative scale factor"
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateException(r0)
        L22:
            return r1
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> void updateState(androidx.compose.animation.core.AnimationScope<T, V> r2, androidx.compose.animation.core.AnimationState<T, V> r3) {
            java.lang.Object r0 = r2.getValue()
            r3.setValue$animation_core_release(r0)
            androidx.compose.animation.core.AnimationVector r0 = r3.getVelocityVector()
            androidx.compose.animation.core.AnimationVector r1 = r2.getVelocityVector()
            androidx.compose.animation.core.AnimationVectorsKt.copyFrom(r0, r1)
            long r0 = r2.getFinishedTimeNanos()
            r3.setFinishedTimeNanos$animation_core_release(r0)
            long r0 = r2.getLastFrameTimeNanos()
            r3.setLastFrameTimeNanos$animation_core_release(r0)
            boolean r2 = r2.isRunning()
            r3.setRunning$animation_core_release(r2)
            return
    }
}
