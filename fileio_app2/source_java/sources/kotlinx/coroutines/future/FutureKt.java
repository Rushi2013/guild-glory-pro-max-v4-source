package kotlinx.coroutines.future;
/* compiled from: Future.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u0005\u001a\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0007\u001a!\u0010\b\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a[\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u0014ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u0004*\u00020\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"asCompletableFuture", "Ljava/util/concurrent/CompletableFuture;", "T", "Lkotlinx/coroutines/Deferred;", "", "Lkotlinx/coroutines/Job;", "asDeferred", "Ljava/util/concurrent/CompletionStage;", "await", "(Ljava/util/concurrent/CompletionStage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "future", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "start", "Lkotlinx/coroutines/CoroutineStart;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Ljava/util/concurrent/CompletableFuture;", "setupCancellation", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FutureKt {
    /* renamed from: $r8$lambda$CVsR10o-YJP4IN5741Ey9yO9s50  reason: not valid java name */
    public static /* synthetic */ java.lang.Object m8170$r8$lambda$CVsR10oYJP4IN5741Ey9yO9s50(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Throwable r2) {
            java.lang.Object r0 = asDeferred$lambda$4(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$nhDb5E9NjAZTF31felWqlfP4Z1A(kotlinx.coroutines.Job r0, java.lang.Object r1, java.lang.Throwable r2) {
            kotlin.Unit r0 = setupCancellation$lambda$2(r0, r1, r2)
            return r0
    }

    public static final <T> java.util.concurrent.CompletableFuture<T> asCompletableFuture(kotlinx.coroutines.Deferred<? extends T> r2) {
            java.util.concurrent.CompletableFuture r0 = new java.util.concurrent.CompletableFuture
            r0.<init>()
            r1 = r2
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            setupCancellation(r1, r0)
            kotlinx.coroutines.future.FutureKt$asCompletableFuture$1 r1 = new kotlinx.coroutines.future.FutureKt$asCompletableFuture$1
            r1.<init>(r0, r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.invokeOnCompletion(r1)
            return r0
    }

    public static final java.util.concurrent.CompletableFuture<kotlin.Unit> asCompletableFuture(kotlinx.coroutines.Job r2) {
            java.util.concurrent.CompletableFuture r0 = new java.util.concurrent.CompletableFuture
            r0.<init>()
            setupCancellation(r2, r0)
            kotlinx.coroutines.future.FutureKt$asCompletableFuture$2 r1 = new kotlinx.coroutines.future.FutureKt$asCompletableFuture$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.invokeOnCompletion(r1)
            return r0
    }

    public static final <T> kotlinx.coroutines.Deferred<T> asDeferred(java.util.concurrent.CompletionStage<T> r4) {
            java.util.concurrent.CompletableFuture r0 = r4.toCompletableFuture()
            boolean r1 = r0.isDone()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L36
            java.lang.Object r4 = r0.get()     // Catch: java.lang.Throwable -> L17
            kotlinx.coroutines.CompletableDeferred r4 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r4)     // Catch: java.lang.Throwable -> L17
            kotlinx.coroutines.Deferred r4 = (kotlinx.coroutines.Deferred) r4     // Catch: java.lang.Throwable -> L17
            goto L35
        L17:
            r4 = move-exception
            boolean r0 = r4 instanceof java.util.concurrent.ExecutionException
            if (r0 == 0) goto L20
            r0 = r4
            java.util.concurrent.ExecutionException r0 = (java.util.concurrent.ExecutionException) r0
            goto L21
        L20:
            r0 = r3
        L21:
            if (r0 == 0) goto L2b
            java.lang.Throwable r0 = r0.getCause()
            if (r0 != 0) goto L2a
            goto L2b
        L2a:
            r4 = r0
        L2b:
            kotlinx.coroutines.CompletableDeferred r0 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r3, r2, r3)
            r0.completeExceptionally(r4)
            r4 = r0
            kotlinx.coroutines.Deferred r4 = (kotlinx.coroutines.Deferred) r4
        L35:
            return r4
        L36:
            kotlinx.coroutines.CompletableDeferred r1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r3, r2, r3)
            kotlinx.coroutines.future.FutureKt$asDeferred$2 r2 = new kotlinx.coroutines.future.FutureKt$asDeferred$2
            r2.<init>(r1)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            kotlinx.coroutines.future.FutureKt$$ExternalSyntheticLambda0 r3 = new kotlinx.coroutines.future.FutureKt$$ExternalSyntheticLambda0
            r3.<init>(r2)
            r4.handle(r3)
            r4 = r1
            kotlinx.coroutines.Job r4 = (kotlinx.coroutines.Job) r4
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            kotlinx.coroutines.JobKt.cancelFutureOnCompletion(r4, r0)
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            return r1
    }

    private static final java.lang.Object asDeferred$lambda$4(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Throwable r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)
            return r0
    }

    public static final <T> java.lang.Object await(java.util.concurrent.CompletionStage<T> r5, kotlin.coroutines.Continuation<? super T> r6) {
            java.util.concurrent.CompletableFuture r0 = r5.toCompletableFuture()
            boolean r1 = r0.isDone()
            if (r1 == 0) goto L1a
            java.lang.Object r5 = r0.get()     // Catch: java.util.concurrent.ExecutionException -> Lf
            return r5
        Lf:
            r5 = move-exception
            java.lang.Throwable r6 = r5.getCause()
            if (r6 != 0) goto L19
            r6 = r5
            java.lang.Throwable r6 = (java.lang.Throwable) r6
        L19:
            throw r6
        L1a:
            kotlinx.coroutines.CancellableContinuationImpl r1 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
            r3 = 1
            r1.<init>(r2, r3)
            r1.initCancellability()
            r2 = r1
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
            kotlinx.coroutines.future.ContinuationHandler r3 = new kotlinx.coroutines.future.ContinuationHandler
            r4 = r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r3.<init>(r4)
            r4 = r3
            java.util.function.BiFunction r4 = (java.util.function.BiFunction) r4
            r5.handle(r4)
            kotlinx.coroutines.future.FutureKt$await$2$1 r5 = new kotlinx.coroutines.future.FutureKt$await$2$1
            r5.<init>(r0, r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r2.invokeOnCancellation(r5)
            java.lang.Object r5 = r1.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L4f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L4f:
            return r5
    }

    public static final <T> java.util.concurrent.CompletableFuture<T> future(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.CoroutineContext r2, kotlinx.coroutines.CoroutineStart r3, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4) {
            boolean r0 = r3.isLazy()
            if (r0 != 0) goto L1e
            kotlin.coroutines.CoroutineContext r1 = kotlinx.coroutines.CoroutineContextKt.newCoroutineContext(r1, r2)
            java.util.concurrent.CompletableFuture r2 = new java.util.concurrent.CompletableFuture
            r2.<init>()
            kotlinx.coroutines.future.CompletableFutureCoroutine r0 = new kotlinx.coroutines.future.CompletableFutureCoroutine
            r0.<init>(r1, r2)
            r1 = r0
            java.util.function.BiFunction r1 = (java.util.function.BiFunction) r1
            r2.handle(r1)
            r0.start(r3, r0, r4)
            return r2
        L1e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = " start is not supported"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static /* synthetic */ java.util.concurrent.CompletableFuture future$default(kotlinx.coroutines.CoroutineScope r0, kotlin.coroutines.CoroutineContext r1, kotlinx.coroutines.CoroutineStart r2, kotlin.jvm.functions.Function2 r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto Le
            kotlinx.coroutines.CoroutineStart r2 = kotlinx.coroutines.CoroutineStart.DEFAULT
        Le:
            java.util.concurrent.CompletableFuture r0 = future(r0, r1, r2, r3)
            return r0
    }

    private static final void setupCancellation(kotlinx.coroutines.Job r1, java.util.concurrent.CompletableFuture<?> r2) {
            kotlinx.coroutines.future.FutureKt$$ExternalSyntheticLambda1 r0 = new kotlinx.coroutines.future.FutureKt$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r2.handle(r0)
            return
    }

    private static final kotlin.Unit setupCancellation$lambda$2(kotlinx.coroutines.Job r1, java.lang.Object r2, java.lang.Throwable r3) {
            r2 = 0
            if (r3 == 0) goto L12
            boolean r0 = r3 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto La
            r2 = r3
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        La:
            if (r2 != 0) goto L12
            java.lang.String r2 = "CompletableFuture was completed exceptionally"
            java.util.concurrent.CancellationException r2 = kotlinx.coroutines.ExceptionsKt.CancellationException(r2, r3)
        L12:
            r1.cancel(r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
