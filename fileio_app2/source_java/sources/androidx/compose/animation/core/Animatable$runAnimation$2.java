package androidx.compose.animation.core;
/* JADX INFO: Add missing generic type declarations: [T, V] */
/* compiled from: Animatable.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/animation/core/AnimationResult;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {312}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Animatable$runAnimation$2<T, V> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationResult<T, V>>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.Animation<T, V> $animation;
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> $block;
    final /* synthetic */ T $initialVelocity;
    final /* synthetic */ long $startTime;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    final /* synthetic */ androidx.compose.animation.core.Animatable<T, V> this$0;


    Animatable$runAnimation$2(androidx.compose.animation.core.Animatable<T, V> r1, T r2, androidx.compose.animation.core.Animation<T, V> r3, long r4, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r6, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.Animatable$runAnimation$2> r7) {
            r0 = this;
            r0.this$0 = r1
            r0.$initialVelocity = r2
            r0.$animation = r3
            r0.$startTime = r4
            r0.$block = r6
            r1 = 1
            r0.<init>(r1, r7)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r10) {
            r9 = this;
            androidx.compose.animation.core.Animatable$runAnimation$2 r8 = new androidx.compose.animation.core.Animatable$runAnimation$2
            androidx.compose.animation.core.Animatable<T, V> r1 = r9.this$0
            T r2 = r9.$initialVelocity
            androidx.compose.animation.core.Animation<T, V> r3 = r9.$animation
            long r4 = r9.$startTime
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r6 = r9.$block
            r0 = r8
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r6, r7)
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            return r8
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke(r1)
            return r1
    }

    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationResult<T, V>> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.animation.core.Animatable$runAnimation$2 r2 = (androidx.compose.animation.core.Animatable$runAnimation$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r1 = r20
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r0 = r1.L$1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            java.lang.Object r2 = r1.L$0
            androidx.compose.animation.core.AnimationState r2 = (androidx.compose.animation.core.AnimationState) r2
            kotlin.ResultKt.throwOnFailure(r21)     // Catch: java.util.concurrent.CancellationException -> La2
            goto L8e
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L21:
            kotlin.ResultKt.throwOnFailure(r21)
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.AnimationState r2 = r2.getInternalState$animation_core_release()     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable<T, V> r4 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.TwoWayConverter r4 = r4.getTypeConverter()     // Catch: java.util.concurrent.CancellationException -> La2
            kotlin.jvm.functions.Function1 r4 = r4.getConvertToVector()     // Catch: java.util.concurrent.CancellationException -> La2
            T r5 = r1.$initialVelocity     // Catch: java.util.concurrent.CancellationException -> La2
            java.lang.Object r4 = r4.invoke(r5)     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.AnimationVector r4 = (androidx.compose.animation.core.AnimationVector) r4     // Catch: java.util.concurrent.CancellationException -> La2
            r2.setVelocityVector$animation_core_release(r4)     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animation<T, V> r4 = r1.$animation     // Catch: java.util.concurrent.CancellationException -> La2
            java.lang.Object r4 = r4.getTargetValue()     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable.access$setTargetValue(r2, r4)     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable.access$setRunning(r2, r3)     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.AnimationState r4 = r2.getInternalState$animation_core_release()     // Catch: java.util.concurrent.CancellationException -> La2
            r12 = 23
            r13 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = -9223372036854775808
            r11 = 0
            androidx.compose.animation.core.AnimationState r2 = androidx.compose.animation.core.AnimationStateKt.copy$default(r4, r5, r6, r7, r9, r11, r12, r13)     // Catch: java.util.concurrent.CancellationException -> La2
            kotlin.jvm.internal.Ref$BooleanRef r4 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: java.util.concurrent.CancellationException -> La2
            r4.<init>()     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animation<T, V> r15 = r1.$animation     // Catch: java.util.concurrent.CancellationException -> La2
            long r5 = r1.$startTime     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable$runAnimation$2$1 r7 = new androidx.compose.animation.core.Animatable$runAnimation$2$1     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable<T, V> r8 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r9 = r1.$block     // Catch: java.util.concurrent.CancellationException -> La2
            r7.<init>(r8, r2, r9, r4)     // Catch: java.util.concurrent.CancellationException -> La2
            r18 = r7
            kotlin.jvm.functions.Function1 r18 = (kotlin.jvm.functions.Function1) r18     // Catch: java.util.concurrent.CancellationException -> La2
            r19 = r1
            kotlin.coroutines.Continuation r19 = (kotlin.coroutines.Continuation) r19     // Catch: java.util.concurrent.CancellationException -> La2
            r1.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> La2
            r1.L$1 = r4     // Catch: java.util.concurrent.CancellationException -> La2
            r1.label = r3     // Catch: java.util.concurrent.CancellationException -> La2
            r14 = r2
            r16 = r5
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animate(r14, r15, r16, r18, r19)     // Catch: java.util.concurrent.CancellationException -> La2
            if (r3 != r0) goto L8d
            return r0
        L8d:
            r0 = r4
        L8e:
            boolean r0 = r0.element     // Catch: java.util.concurrent.CancellationException -> La2
            if (r0 == 0) goto L95
            androidx.compose.animation.core.AnimationEndReason r0 = androidx.compose.animation.core.AnimationEndReason.BoundReached     // Catch: java.util.concurrent.CancellationException -> La2
            goto L97
        L95:
            androidx.compose.animation.core.AnimationEndReason r0 = androidx.compose.animation.core.AnimationEndReason.Finished     // Catch: java.util.concurrent.CancellationException -> La2
        L97:
            androidx.compose.animation.core.Animatable<T, V> r3 = r1.this$0     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.Animatable.access$endAnimation(r3)     // Catch: java.util.concurrent.CancellationException -> La2
            androidx.compose.animation.core.AnimationResult r3 = new androidx.compose.animation.core.AnimationResult     // Catch: java.util.concurrent.CancellationException -> La2
            r3.<init>(r2, r0)     // Catch: java.util.concurrent.CancellationException -> La2
            return r3
        La2:
            r0 = move-exception
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0
            androidx.compose.animation.core.Animatable.access$endAnimation(r2)
            throw r0
    }
}
