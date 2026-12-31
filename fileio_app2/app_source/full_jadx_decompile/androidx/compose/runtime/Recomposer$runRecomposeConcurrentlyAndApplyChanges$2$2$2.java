package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.ControlledComposition $composition;
    int label;
    final /* synthetic */ androidx.compose.runtime.Recomposer this$0;

    Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2(androidx.compose.runtime.Recomposer r1, androidx.compose.runtime.ControlledComposition r2, kotlin.coroutines.Continuation<? super androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$composition = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 r3 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2
            androidx.compose.runtime.Recomposer r0 = r2.this$0
            androidx.compose.runtime.ControlledComposition r1 = r2.$composition
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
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
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 r1 = (androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            if (r0 != 0) goto L4c
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.runtime.Recomposer r4 = r3.this$0
            androidx.compose.runtime.ControlledComposition r0 = r3.$composition
            r1 = 0
            androidx.compose.runtime.ControlledComposition r4 = androidx.compose.runtime.Recomposer.access$performRecompose(r4, r0, r1)
            androidx.compose.runtime.Recomposer r0 = r3.this$0
            java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
            androidx.compose.runtime.Recomposer r1 = r3.this$0
            monitor-enter(r0)
            if (r4 == 0) goto L2a
            java.util.List r2 = androidx.compose.runtime.Recomposer.access$getCompositionsAwaitingApply$p(r1)     // Catch: java.lang.Throwable -> L28
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L28
            r2.add(r4)     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r4 = move-exception
            goto L4a
        L2a:
            int r4 = androidx.compose.runtime.Recomposer.access$getConcurrentCompositionsOutstanding$p(r1)     // Catch: java.lang.Throwable -> L28
            int r4 = r4 + (-1)
            androidx.compose.runtime.Recomposer.access$setConcurrentCompositionsOutstanding$p(r1, r4)     // Catch: java.lang.Throwable -> L28
            kotlinx.coroutines.CancellableContinuation r4 = androidx.compose.runtime.Recomposer.access$deriveStateLocked(r1)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)
            if (r4 == 0) goto L47
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r4.resumeWith(r0)
        L47:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L4a:
            monitor-exit(r0)
            throw r4
        L4c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
    }
}
