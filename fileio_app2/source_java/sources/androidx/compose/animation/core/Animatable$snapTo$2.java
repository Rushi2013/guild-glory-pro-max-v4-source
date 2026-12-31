package androidx.compose.animation.core;
/* compiled from: Animatable.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "V", "Landroidx/compose/animation/core/AnimationVector;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Animatable$snapTo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ T $targetValue;
    int label;
    final /* synthetic */ androidx.compose.animation.core.Animatable<T, V> this$0;

    Animatable$snapTo$2(androidx.compose.animation.core.Animatable<T, V> r1, T r2, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.Animatable$snapTo$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$targetValue = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            androidx.compose.animation.core.Animatable$snapTo$2 r0 = new androidx.compose.animation.core.Animatable$snapTo$2
            androidx.compose.animation.core.Animatable<T, V> r1 = r3.this$0
            T r2 = r3.$targetValue
            r0.<init>(r1, r2, r4)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.animation.core.Animatable$snapTo$2 r2 = (androidx.compose.animation.core.Animatable$snapTo$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L28
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0
            androidx.compose.animation.core.Animatable.access$endAnimation(r2)
            androidx.compose.animation.core.Animatable<T, V> r2 = r1.this$0
            T r0 = r1.$targetValue
            java.lang.Object r2 = androidx.compose.animation.core.Animatable.access$clampToBounds(r2, r0)
            androidx.compose.animation.core.Animatable<T, V> r0 = r1.this$0
            androidx.compose.animation.core.AnimationState r0 = r0.getInternalState$animation_core_release()
            r0.setValue$animation_core_release(r2)
            androidx.compose.animation.core.Animatable<T, V> r0 = r1.this$0
            androidx.compose.animation.core.Animatable.access$setTargetValue(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L28:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
