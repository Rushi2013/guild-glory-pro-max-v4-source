package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutItemAnimation$animateDisappearance$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.graphics.layer.GraphicsLayer $layer;
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> $spec;
    int label;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation this$0;


    LazyLayoutItemAnimation$animateDisappearance$1(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$spec = r2
            r0.$layer = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1 r4 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0 = r3.this$0
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r3.$spec
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r3.$layer
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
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
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1 r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1) r1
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
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L10
            goto L48
        L10:
            r13 = move-exception
            goto L55
        L12:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1a:
            kotlin.ResultKt.throwOnFailure(r13)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0     // Catch: java.lang.Throwable -> L10
            androidx.compose.animation.core.Animatable r4 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getVisibilityAnimation$p(r13)     // Catch: java.lang.Throwable -> L10
            r13 = 0
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)     // Catch: java.lang.Throwable -> L10
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r13 = r12.$spec     // Catch: java.lang.Throwable -> L10
            r6 = r13
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6     // Catch: java.lang.Throwable -> L10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1$1 r13 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1$1     // Catch: java.lang.Throwable -> L10
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r12.$layer     // Catch: java.lang.Throwable -> L10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r7 = r12.this$0     // Catch: java.lang.Throwable -> L10
            r13.<init>(r1, r7)     // Catch: java.lang.Throwable -> L10
            r8 = r13
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8     // Catch: java.lang.Throwable -> L10
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9     // Catch: java.lang.Throwable -> L10
            r12.label = r3     // Catch: java.lang.Throwable -> L10
            r7 = 0
            r10 = 4
            r11 = 0
            java.lang.Object r13 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L10
            if (r13 != r0) goto L48
            return r0
        L48:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0     // Catch: java.lang.Throwable -> L10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setDisappearanceAnimationFinished(r13, r3)     // Catch: java.lang.Throwable -> L10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r13 = r12.this$0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setDisappearanceAnimationInProgress(r13, r2)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L55:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0 = r12.this$0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setDisappearanceAnimationInProgress(r0, r2)
            throw r13
    }
}
