package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {195, 197}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutItemAnimation$animateAppearance$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.graphics.layer.GraphicsLayer $layer;
    final /* synthetic */ boolean $shouldResetValue;
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> $spec;
    int label;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation this$0;


    LazyLayoutItemAnimation$animateAppearance$2(boolean r1, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3, androidx.compose.ui.graphics.layer.GraphicsLayer r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2> r5) {
            r0 = this;
            r0.$shouldResetValue = r1
            r0.this$0 = r2
            r0.$spec = r3
            r0.$layer = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2 r7 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2
            boolean r1 = r6.$shouldResetValue
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r2 = r6.this$0
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3 = r6.$spec
            androidx.compose.ui.graphics.layer.GraphicsLayer r4 = r6.$layer
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2 r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L1f
            goto L6b
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1b:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L1f
            goto L3f
        L1f:
            r13 = move-exception
            goto L73
        L21:
            kotlin.ResultKt.throwOnFailure(r13)
            boolean r13 = r12.$shouldResetValue     // Catch: java.lang.Throwable -> L1f
            if (r13 == 0) goto L3f
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0     // Catch: java.lang.Throwable -> L1f
            androidx.compose.animation.core.Animatable r13 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getVisibilityAnimation$p(r13)     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)     // Catch: java.lang.Throwable -> L1f
            r5 = r12
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L1f
            r12.label = r4     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r13 = r13.snapTo(r1, r5)     // Catch: java.lang.Throwable -> L1f
            if (r13 != r0) goto L3f
            return r0
        L3f:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0     // Catch: java.lang.Throwable -> L1f
            androidx.compose.animation.core.Animatable r4 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getVisibilityAnimation$p(r13)     // Catch: java.lang.Throwable -> L1f
            r13 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)     // Catch: java.lang.Throwable -> L1f
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r13 = r12.$spec     // Catch: java.lang.Throwable -> L1f
            r6 = r13
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6     // Catch: java.lang.Throwable -> L1f
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2$1 r13 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2$1     // Catch: java.lang.Throwable -> L1f
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r12.$layer     // Catch: java.lang.Throwable -> L1f
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r7 = r12.this$0     // Catch: java.lang.Throwable -> L1f
            r13.<init>(r1, r7)     // Catch: java.lang.Throwable -> L1f
            r8 = r13
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8     // Catch: java.lang.Throwable -> L1f
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9     // Catch: java.lang.Throwable -> L1f
            r12.label = r3     // Catch: java.lang.Throwable -> L1f
            r7 = 0
            r10 = 4
            r11 = 0
            java.lang.Object r13 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L1f
            if (r13 != r0) goto L6b
            return r0
        L6b:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setAppearanceAnimationInProgress(r13, r2)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L73:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0 = r12.this$0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setAppearanceAnimationInProgress(r0, r2)
            throw r13
    }
}
