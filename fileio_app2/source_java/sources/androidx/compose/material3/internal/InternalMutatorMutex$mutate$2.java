package androidx.compose.material3.internal;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: InternalMutatorMutex.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {180, 103}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InternalMutatorMutex$mutate$2<R> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super R>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> $block;
    final /* synthetic */ androidx.compose.foundation.MutatePriority $priority;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    int label;
    final /* synthetic */ androidx.compose.material3.internal.InternalMutatorMutex this$0;

    InternalMutatorMutex$mutate$2(androidx.compose.foundation.MutatePriority r1, androidx.compose.material3.internal.InternalMutatorMutex r2, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.InternalMutatorMutex$mutate$2> r4) {
            r0 = this;
            r0.$priority = r1
            r0.this$0 = r2
            r0.$block = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.material3.internal.InternalMutatorMutex$mutate$2 r0 = new androidx.compose.material3.internal.InternalMutatorMutex$mutate$2
            androidx.compose.foundation.MutatePriority r1 = r4.$priority
            androidx.compose.material3.internal.InternalMutatorMutex r2 = r4.this$0
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r4.$block
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, java.lang.Object r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super R> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material3.internal.InternalMutatorMutex$mutate$2 r1 = (androidx.compose.material3.internal.InternalMutatorMutex$mutate$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L40
            if (r1 == r3) goto L2b
            if (r1 != r2) goto L23
            java.lang.Object r0 = r9.L$2
            androidx.compose.material3.internal.InternalMutatorMutex r0 = (androidx.compose.material3.internal.InternalMutatorMutex) r0
            java.lang.Object r1 = r9.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r9.L$0
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r2 = (androidx.compose.material3.internal.InternalMutatorMutex.Mutator) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L20
            goto L9b
        L20:
            r10 = move-exception
            goto Lac
        L23:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2b:
            java.lang.Object r1 = r9.L$3
            androidx.compose.material3.internal.InternalMutatorMutex r1 = (androidx.compose.material3.internal.InternalMutatorMutex) r1
            java.lang.Object r3 = r9.L$2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r5 = r9.L$1
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            java.lang.Object r6 = r9.L$0
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r6 = (androidx.compose.material3.internal.InternalMutatorMutex.Mutator) r6
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r5
            goto L86
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r1 = new androidx.compose.material3.internal.InternalMutatorMutex$Mutator
            androidx.compose.foundation.MutatePriority r5 = r9.$priority
            kotlin.coroutines.CoroutineContext r10 = r10.getCoroutineContext()
            kotlinx.coroutines.Job$Key r6 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r6 = (kotlin.coroutines.CoroutineContext.Key) r6
            kotlin.coroutines.CoroutineContext$Element r10 = r10.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            kotlinx.coroutines.Job r10 = (kotlinx.coroutines.Job) r10
            r1.<init>(r5, r10)
            androidx.compose.material3.internal.InternalMutatorMutex r10 = r9.this$0
            androidx.compose.material3.internal.InternalMutatorMutex.access$tryMutateOrCancel(r10, r1)
            androidx.compose.material3.internal.InternalMutatorMutex r10 = r9.this$0
            kotlinx.coroutines.sync.Mutex r10 = androidx.compose.material3.internal.InternalMutatorMutex.access$getMutex$p(r10)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r9.$block
            androidx.compose.material3.internal.InternalMutatorMutex r6 = r9.this$0
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r9.L$0 = r1
            r9.L$1 = r10
            r9.L$2 = r5
            r9.L$3 = r6
            r9.label = r3
            java.lang.Object r3 = r10.lock(r4, r7)
            if (r3 != r0) goto L82
            return r0
        L82:
            r3 = r5
            r8 = r6
            r6 = r1
            r1 = r8
        L86:
            r9.L$0 = r6     // Catch: java.lang.Throwable -> La6
            r9.L$1 = r10     // Catch: java.lang.Throwable -> La6
            r9.L$2 = r1     // Catch: java.lang.Throwable -> La6
            r9.L$3 = r4     // Catch: java.lang.Throwable -> La6
            r9.label = r2     // Catch: java.lang.Throwable -> La6
            java.lang.Object r2 = r3.invoke(r9)     // Catch: java.lang.Throwable -> La6
            if (r2 != r0) goto L97
            return r0
        L97:
            r0 = r1
            r1 = r10
            r10 = r2
            r2 = r6
        L9b:
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.material3.internal.InternalMutatorMutex.access$getCurrentMutator$p(r0)     // Catch: java.lang.Throwable -> Lb4
            androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r4)     // Catch: java.lang.Throwable -> Lb4
            r1.unlock(r4)
            return r10
        La6:
            r0 = move-exception
            r2 = r6
            r8 = r1
            r1 = r10
            r10 = r0
            r0 = r8
        Lac:
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.material3.internal.InternalMutatorMutex.access$getCurrentMutator$p(r0)     // Catch: java.lang.Throwable -> Lb4
            androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r4)     // Catch: java.lang.Throwable -> Lb4
            throw r10     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r10 = move-exception
            r1.unlock(r4)
            throw r10
    }
}
