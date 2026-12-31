package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1", f = "SharedTransitionScope.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SharedTransitionScopeImpl$onStateRemoved$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.SharedElement $this_with;
    int label;

    SharedTransitionScopeImpl$onStateRemoved$1$1(androidx.compose.animation.SharedElement r1, kotlin.coroutines.Continuation<? super androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1> r2) {
            r0 = this;
            r0.$this_with = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1 r2 = new androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1
            androidx.compose.animation.SharedElement r0 = r1.$this_with
            r2.<init>(r0, r3)
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            return r2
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
            androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1 r1 = (androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L2c
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.animation.SharedElement r2 = r1.$this_with
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = r2.getStates()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L29
            androidx.compose.animation.SharedElement r2 = r1.$this_with
            androidx.compose.animation.SharedTransitionScopeImpl r2 = r2.getScope()
            androidx.collection.MutableScatterMap r2 = androidx.compose.animation.SharedTransitionScopeImpl.access$getSharedElements$p(r2)
            androidx.compose.animation.SharedElement r0 = r1.$this_with
            java.lang.Object r0 = r0.getKey()
            r2.remove(r0)
        L29:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L2c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
