package kotlinx.coroutines.channels;
/* JADX INFO: Add missing generic type declarations: [V] */
/* compiled from: Deprecated.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@"}, d2 = {"<anonymous>", "", "E", "R", "V", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {487, 469, 471}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class ChannelsKt__DeprecatedKt$zip$2<V> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.channels.ProducerScope<? super V>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlinx.coroutines.channels.ReceiveChannel<R> $other;
    final /* synthetic */ kotlinx.coroutines.channels.ReceiveChannel<E> $this_zip;
    final /* synthetic */ kotlin.jvm.functions.Function2<E, R, V> $transform;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;

    ChannelsKt__DeprecatedKt$zip$2(kotlinx.coroutines.channels.ReceiveChannel<? extends R> r1, kotlinx.coroutines.channels.ReceiveChannel<? extends E> r2, kotlin.jvm.functions.Function2<? super E, ? super R, ? extends V> r3, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2> r4) {
            r0 = this;
            r0.$other = r1
            r0.$this_zip = r2
            r0.$transform = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2
            kotlinx.coroutines.channels.ReceiveChannel<R> r1 = r4.$other
            kotlinx.coroutines.channels.ReceiveChannel<E> r2 = r4.$this_zip
            kotlin.jvm.functions.Function2<E, R, V> r3 = r4.$transform
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    public final java.lang.Object invoke(kotlinx.coroutines.channels.ProducerScope<? super V> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2 r1 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L79
            if (r1 == r4) goto L5b
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r1 = r13.L$4
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r13.L$3
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r7 = r13.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r13.L$1
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r9 = (kotlinx.coroutines.channels.ProducerScope) r9
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L111
            r14 = r5
            goto L93
        L2c:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L34:
            java.lang.Object r1 = r13.L$5
            java.lang.Object r6 = r13.L$4
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r13.L$3
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r8 = r13.L$2
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r13.L$1
            kotlinx.coroutines.channels.ChannelIterator r9 = (kotlinx.coroutines.channels.ChannelIterator) r9
            java.lang.Object r10 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r10 = (kotlinx.coroutines.channels.ProducerScope) r10
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L57
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r5
            r12 = r6
            r6 = r1
        L54:
            r1 = r12
            goto Ldb
        L57:
            r14 = move-exception
            r6 = r7
            goto L112
        L5b:
            java.lang.Object r1 = r13.L$4
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r13.L$3
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r7 = r13.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r13.L$1
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r9 = (kotlinx.coroutines.channels.ProducerScope) r9
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L111
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r1
            r1 = r5
            goto Lb0
        L79:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r14 = (kotlinx.coroutines.channels.ProducerScope) r14
            kotlinx.coroutines.channels.ReceiveChannel<R> r1 = r13.$other
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()
            kotlinx.coroutines.channels.ReceiveChannel<E> r6 = r13.$this_zip
            kotlin.jvm.functions.Function2<E, R, V> r7 = r13.$transform
            kotlinx.coroutines.channels.ChannelIterator r8 = r6.iterator()     // Catch: java.lang.Throwable -> L111
            r9 = r14
            r14 = r5
            r12 = r8
            r8 = r1
            r1 = r12
        L93:
            r13.L$0 = r9     // Catch: java.lang.Throwable -> L111
            r13.L$1 = r8     // Catch: java.lang.Throwable -> L111
            r13.L$2 = r7     // Catch: java.lang.Throwable -> L111
            r13.L$3 = r6     // Catch: java.lang.Throwable -> L111
            r13.L$4 = r1     // Catch: java.lang.Throwable -> L111
            r13.L$5 = r5     // Catch: java.lang.Throwable -> L111
            r13.label = r4     // Catch: java.lang.Throwable -> L111
            java.lang.Object r10 = r1.hasNext(r13)     // Catch: java.lang.Throwable -> L111
            if (r10 != r0) goto La8
            return r0
        La8:
            r12 = r1
            r1 = r14
            r14 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r12
        Lb0:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L57
            boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L57
            if (r14 == 0) goto L109
            java.lang.Object r14 = r6.next()     // Catch: java.lang.Throwable -> L57
            r13.L$0 = r10     // Catch: java.lang.Throwable -> L57
            r13.L$1 = r9     // Catch: java.lang.Throwable -> L57
            r13.L$2 = r8     // Catch: java.lang.Throwable -> L57
            r13.L$3 = r7     // Catch: java.lang.Throwable -> L57
            r13.L$4 = r6     // Catch: java.lang.Throwable -> L57
            r13.L$5 = r14     // Catch: java.lang.Throwable -> L57
            r13.label = r3     // Catch: java.lang.Throwable -> L57
            java.lang.Object r11 = r9.hasNext(r13)     // Catch: java.lang.Throwable -> L57
            if (r11 != r0) goto Ld1
            return r0
        Ld1:
            r12 = r6
            r6 = r14
            r14 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r1
            goto L54
        Ldb:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L106
            boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L106
            if (r14 == 0) goto L100
            java.lang.Object r14 = r10.next()     // Catch: java.lang.Throwable -> L106
            java.lang.Object r14 = r9.invoke(r6, r14)     // Catch: java.lang.Throwable -> L106
            r13.L$0 = r11     // Catch: java.lang.Throwable -> L106
            r13.L$1 = r10     // Catch: java.lang.Throwable -> L106
            r13.L$2 = r9     // Catch: java.lang.Throwable -> L106
            r13.L$3 = r8     // Catch: java.lang.Throwable -> L106
            r13.L$4 = r1     // Catch: java.lang.Throwable -> L106
            r13.L$5 = r5     // Catch: java.lang.Throwable -> L106
            r13.label = r2     // Catch: java.lang.Throwable -> L106
            java.lang.Object r14 = r11.send(r14, r13)     // Catch: java.lang.Throwable -> L106
            if (r14 != r0) goto L100
            return r0
        L100:
            r14 = r7
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r11
            goto L93
        L106:
            r14 = move-exception
            r6 = r8
            goto L112
        L109:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L57
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L111:
            r14 = move-exception
        L112:
            throw r14     // Catch: java.lang.Throwable -> L113
        L113:
            r0 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r14)
            throw r0
    }
}
