package kotlinx.coroutines.channels;
/* compiled from: BroadcastChannel.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class BroadcastChannelImpl$registerSelectForSend$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ java.lang.Object $element;
    final /* synthetic */ kotlinx.coroutines.selects.SelectInstance<?> $select;
    int label;
    final /* synthetic */ kotlinx.coroutines.channels.BroadcastChannelImpl<E> this$0;

    BroadcastChannelImpl$registerSelectForSend$2(kotlinx.coroutines.channels.BroadcastChannelImpl<E> r1, java.lang.Object r2, kotlinx.coroutines.selects.SelectInstance<?> r3, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$element = r2
            r0.$select = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 r4 = new kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r3.this$0
            java.lang.Object r1 = r3.$element
            kotlinx.coroutines.selects.SelectInstance<?> r2 = r3.$select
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
            kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 r1 = (kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> Lf
            goto L41
        Lf:
            r5 = move-exception
            goto L2c
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r5 = r4.this$0     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r1 = r4.$element     // Catch: java.lang.Throwable -> Lf
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Throwable -> Lf
            r4.label = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r5 = r5.send(r1, r3)     // Catch: java.lang.Throwable -> Lf
            if (r5 != r0) goto L41
            return r0
        L2c:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            boolean r0 = r0.isClosedForSend()
            if (r0 == 0) goto La2
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ClosedSendChannelException
            if (r0 != 0) goto L40
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            java.lang.Throwable r0 = r0.getSendException()
            if (r0 != r5) goto La2
        L40:
            r2 = 0
        L41:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r5 = r4.this$0
            java.util.concurrent.locks.ReentrantLock r5 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getLock$p(r5)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            kotlinx.coroutines.selects.SelectInstance<?> r1 = r4.$select
            java.util.concurrent.locks.Lock r5 = (java.util.concurrent.locks.Lock) r5
            r5.lock()
            boolean r3 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()     // Catch: java.lang.Throwable -> L9d
            if (r3 == 0) goto L67
            java.util.HashMap r3 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L9d
            if (r3 != 0) goto L61
            goto L67
        L61:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L9d
            r0.<init>()     // Catch: java.lang.Throwable -> L9d
            throw r0     // Catch: java.lang.Throwable -> L9d
        L67:
            java.util.HashMap r3 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L9d
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L72
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
            goto L76
        L72:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()     // Catch: java.lang.Throwable -> L9d
        L76:
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L9d
            r2 = r1
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2     // Catch: java.lang.Throwable -> L9d
            r2 = r1
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2     // Catch: java.lang.Throwable -> L9d
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.selects.TrySelectDetailedResult r2 = r2.trySelectDetailed(r0, r3)     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.selects.TrySelectDetailedResult r3 = kotlinx.coroutines.selects.TrySelectDetailedResult.REREGISTER     // Catch: java.lang.Throwable -> L9d
            if (r2 == r3) goto L95
            java.util.HashMap r0 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L9d
            r0.remove(r1)     // Catch: java.lang.Throwable -> L9d
        L95:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
            r5.unlock()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9d:
            r0 = move-exception
            r5.unlock()
            throw r0
        La2:
            throw r5
    }
}
