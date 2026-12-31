package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {893}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultFlingBehavior$performFling$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollScope $this_performFling;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.DefaultFlingBehavior this$0;


    DefaultFlingBehavior$performFling$2(float r1, androidx.compose.foundation.gestures.DefaultFlingBehavior r2, androidx.compose.foundation.gestures.ScrollScope r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2> r4) {
            r0 = this;
            r0.$initialVelocity = r1
            r0.this$0 = r2
            r0.$this_performFling = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2 r4 = new androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2
            float r0 = r3.$initialVelocity
            androidx.compose.foundation.gestures.DefaultFlingBehavior r1 = r3.this$0
            androidx.compose.foundation.gestures.ScrollScope r2 = r3.$this_performFling
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2 r1 = (androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r1 = r0.L$1
            androidx.compose.animation.core.AnimationState r1 = (androidx.compose.animation.core.AnimationState) r1
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.internal.Ref$FloatRef r2 = (kotlin.jvm.internal.Ref.FloatRef) r2
            kotlin.ResultKt.throwOnFailure(r22)     // Catch: java.util.concurrent.CancellationException -> L79
            goto L85
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            kotlin.ResultKt.throwOnFailure(r22)
            float r2 = r0.$initialVelocity
            float r2 = java.lang.Math.abs(r2)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L88
            kotlin.jvm.internal.Ref$FloatRef r2 = new kotlin.jvm.internal.Ref$FloatRef
            r2.<init>()
            float r4 = r0.$initialVelocity
            r2.element = r4
            kotlin.jvm.internal.Ref$FloatRef r4 = new kotlin.jvm.internal.Ref$FloatRef
            r4.<init>()
            float r6 = r0.$initialVelocity
            r12 = 28
            r13 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            androidx.compose.animation.core.AnimationState r5 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r5, r6, r7, r9, r11, r12, r13)
            androidx.compose.foundation.gestures.DefaultFlingBehavior r6 = r0.this$0     // Catch: java.util.concurrent.CancellationException -> L78
            androidx.compose.animation.core.DecayAnimationSpec r15 = r6.getFlingDecay()     // Catch: java.util.concurrent.CancellationException -> L78
            androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2$1 r6 = new androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2$1     // Catch: java.util.concurrent.CancellationException -> L78
            androidx.compose.foundation.gestures.ScrollScope r7 = r0.$this_performFling     // Catch: java.util.concurrent.CancellationException -> L78
            androidx.compose.foundation.gestures.DefaultFlingBehavior r8 = r0.this$0     // Catch: java.util.concurrent.CancellationException -> L78
            r6.<init>(r4, r7, r2, r8)     // Catch: java.util.concurrent.CancellationException -> L78
            r17 = r6
            kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17     // Catch: java.util.concurrent.CancellationException -> L78
            r18 = r0
            kotlin.coroutines.Continuation r18 = (kotlin.coroutines.Continuation) r18     // Catch: java.util.concurrent.CancellationException -> L78
            r0.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> L78
            r0.L$1 = r5     // Catch: java.util.concurrent.CancellationException -> L78
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L78
            r16 = 0
            r19 = 2
            r20 = 0
            r14 = r5
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay$default(r14, r15, r16, r17, r18, r19, r20)     // Catch: java.util.concurrent.CancellationException -> L78
            if (r3 != r1) goto L85
            return r1
        L78:
            r1 = r5
        L79:
            java.lang.Object r1 = r1.getVelocity()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2.element = r1
        L85:
            float r1 = r2.element
            goto L8a
        L88:
            float r1 = r0.$initialVelocity
        L8a:
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            return r1
    }
}
