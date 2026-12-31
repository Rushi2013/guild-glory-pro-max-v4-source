package androidx.compose.material3.internal;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: InternalMutatorMutex.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "R", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {180, 142}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InternalMutatorMutex$mutateWith$2<R> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super R>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> $block;
    final /* synthetic */ androidx.compose.foundation.MutatePriority $priority;
    final /* synthetic */ T $receiver;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    int label;
    final /* synthetic */ androidx.compose.material3.internal.InternalMutatorMutex this$0;

    InternalMutatorMutex$mutateWith$2(androidx.compose.foundation.MutatePriority r1, androidx.compose.material3.internal.InternalMutatorMutex r2, kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r3, T r4, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2> r5) {
            r0 = this;
            r0.$priority = r1
            r0.this$0 = r2
            r0.$block = r3
            r0.$receiver = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2 r6 = new androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2
            androidx.compose.foundation.MutatePriority r1 = r7.$priority
            androidx.compose.material3.internal.InternalMutatorMutex r2 = r7.this$0
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r7.$block
            T r4 = r7.$receiver
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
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
            androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2 r1 = (androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L42
            if (r1 == r3) goto L2b
            if (r1 != r2) goto L23
            java.lang.Object r0 = r10.L$2
            androidx.compose.material3.internal.InternalMutatorMutex r0 = (androidx.compose.material3.internal.InternalMutatorMutex) r0
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r10.L$0
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r2 = (androidx.compose.material3.internal.InternalMutatorMutex.Mutator) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L20
            goto La3
        L20:
            r11 = move-exception
            goto Lb4
        L23:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2b:
            java.lang.Object r1 = r10.L$4
            androidx.compose.material3.internal.InternalMutatorMutex r1 = (androidx.compose.material3.internal.InternalMutatorMutex) r1
            java.lang.Object r3 = r10.L$3
            java.lang.Object r5 = r10.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r6 = r10.L$1
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r10.L$0
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r7 = (androidx.compose.material3.internal.InternalMutatorMutex.Mutator) r7
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r6
            goto L8c
        L42:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            androidx.compose.material3.internal.InternalMutatorMutex$Mutator r1 = new androidx.compose.material3.internal.InternalMutatorMutex$Mutator
            androidx.compose.foundation.MutatePriority r5 = r10.$priority
            kotlin.coroutines.CoroutineContext r11 = r11.getCoroutineContext()
            kotlinx.coroutines.Job$Key r6 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r6 = (kotlin.coroutines.CoroutineContext.Key) r6
            kotlin.coroutines.CoroutineContext$Element r11 = r11.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
            r1.<init>(r5, r11)
            androidx.compose.material3.internal.InternalMutatorMutex r11 = r10.this$0
            androidx.compose.material3.internal.InternalMutatorMutex.access$tryMutateOrCancel(r11, r1)
            androidx.compose.material3.internal.InternalMutatorMutex r11 = r10.this$0
            kotlinx.coroutines.sync.Mutex r11 = androidx.compose.material3.internal.InternalMutatorMutex.access$getMutex$p(r11)
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r10.$block
            T r6 = r10.$receiver
            androidx.compose.material3.internal.InternalMutatorMutex r7 = r10.this$0
            r8 = r10
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r10.L$0 = r1
            r10.L$1 = r11
            r10.L$2 = r5
            r10.L$3 = r6
            r10.L$4 = r7
            r10.label = r3
            java.lang.Object r3 = r11.lock(r4, r8)
            if (r3 != r0) goto L88
            return r0
        L88:
            r3 = r6
            r9 = r7
            r7 = r1
            r1 = r9
        L8c:
            r10.L$0 = r7     // Catch: java.lang.Throwable -> Lae
            r10.L$1 = r11     // Catch: java.lang.Throwable -> Lae
            r10.L$2 = r1     // Catch: java.lang.Throwable -> Lae
            r10.L$3 = r4     // Catch: java.lang.Throwable -> Lae
            r10.L$4 = r4     // Catch: java.lang.Throwable -> Lae
            r10.label = r2     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r2 = r5.invoke(r3, r10)     // Catch: java.lang.Throwable -> Lae
            if (r2 != r0) goto L9f
            return r0
        L9f:
            r0 = r1
            r1 = r11
            r11 = r2
            r2 = r7
        La3:
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.material3.internal.InternalMutatorMutex.access$getCurrentMutator$p(r0)     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r4)     // Catch: java.lang.Throwable -> Lbc
            r1.unlock(r4)
            return r11
        Lae:
            r0 = move-exception
            r2 = r7
            r9 = r1
            r1 = r11
            r11 = r0
            r0 = r9
        Lb4:
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.material3.internal.InternalMutatorMutex.access$getCurrentMutator$p(r0)     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r4)     // Catch: java.lang.Throwable -> Lbc
            throw r11     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r11 = move-exception
            r1.unlock(r4)
            throw r11
    }
}
