package androidx.compose.foundation.gestures;
/* compiled from: ScrollExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollExtensionsKt$animateScrollBy$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $previousValue;
    final /* synthetic */ float $value;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    ScrollExtensionsKt$animateScrollBy$2(float r1, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r2, kotlin.jvm.internal.Ref.FloatRef r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2> r4) {
            r0 = this;
            r0.$value = r1
            r0.$animationSpec = r2
            r0.$previousValue = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2 r0 = new androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2
            float r1 = r4.$value
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r2 = r4.$animationSpec
            kotlin.jvm.internal.Ref$FloatRef r3 = r4.$previousValue
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2 r1 = (androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.foundation.gestures.ScrollScope r1 = (androidx.compose.foundation.gestures.ScrollScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L3c
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            androidx.compose.foundation.gestures.ScrollScope r12 = (androidx.compose.foundation.gestures.ScrollScope) r12
            float r4 = r11.$value
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r6 = r11.$animationSpec
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2$1 r1 = new androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2$1
            kotlin.jvm.internal.Ref$FloatRef r3 = r11.$previousValue
            r1.<init>(r3, r12)
            r7 = r1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r3 = 0
            r5 = 0
            r9 = 4
            r10 = 0
            java.lang.Object r12 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
