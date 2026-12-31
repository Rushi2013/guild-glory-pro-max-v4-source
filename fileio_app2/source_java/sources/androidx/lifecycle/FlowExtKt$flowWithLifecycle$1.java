package androidx.lifecycle;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: FlowExt.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class FlowExtKt$flowWithLifecycle$1<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.channels.ProducerScope<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.lifecycle.Lifecycle $lifecycle;
    final /* synthetic */ androidx.lifecycle.Lifecycle.State $minActiveState;
    final /* synthetic */ kotlinx.coroutines.flow.Flow<T> $this_flowWithLifecycle;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: FlowExt.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlinx.coroutines.channels.ProducerScope<T> $$this$callbackFlow;
        final /* synthetic */ kotlinx.coroutines.flow.Flow<T> $this_flowWithLifecycle;
        int label;


        AnonymousClass1(kotlinx.coroutines.flow.Flow<? extends T> r1, kotlinx.coroutines.channels.ProducerScope<? super T> r2, kotlin.coroutines.Continuation<? super androidx.lifecycle.FlowExtKt$flowWithLifecycle$1.AnonymousClass1> r3) {
                r0 = this;
                r0.$this_flowWithLifecycle = r1
                r0.$$this$callbackFlow = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1 r3 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1
                kotlinx.coroutines.flow.Flow<T> r0 = r2.$this_flowWithLifecycle
                kotlinx.coroutines.channels.ProducerScope<T> r1 = r2.$$this$callbackFlow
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
                androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1 r1 = (androidx.lifecycle.FlowExtKt$flowWithLifecycle$1.AnonymousClass1) r1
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r5)
                goto L31
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.flow.Flow<T> r5 = r4.$this_flowWithLifecycle
                androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1$1 r1 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1$1
                kotlinx.coroutines.channels.ProducerScope<T> r3 = r4.$$this$callbackFlow
                r1.<init>(r3)
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                r3 = r4
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r3)
                if (r5 != r0) goto L31
                return r0
            L31:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
        }
    }

    FlowExtKt$flowWithLifecycle$1(androidx.lifecycle.Lifecycle r1, androidx.lifecycle.Lifecycle.State r2, kotlinx.coroutines.flow.Flow<? extends T> r3, kotlin.coroutines.Continuation<? super androidx.lifecycle.FlowExtKt$flowWithLifecycle$1> r4) {
            r0 = this;
            r0.$lifecycle = r1
            r0.$minActiveState = r2
            r0.$this_flowWithLifecycle = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 r0 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1
            androidx.lifecycle.Lifecycle r1 = r4.$lifecycle
            androidx.lifecycle.Lifecycle$State r2 = r4.$minActiveState
            kotlinx.coroutines.flow.Flow<T> r3 = r4.$this_flowWithLifecycle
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

    public final java.lang.Object invoke(kotlinx.coroutines.channels.ProducerScope<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 r1 = (androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3f
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.channels.ProducerScope r8 = (kotlinx.coroutines.channels.ProducerScope) r8
            androidx.lifecycle.Lifecycle r1 = r7.$lifecycle
            androidx.lifecycle.Lifecycle$State r4 = r7.$minActiveState
            androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1 r5 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1
            kotlinx.coroutines.flow.Flow<T> r6 = r7.$this_flowWithLifecycle
            r5.<init>(r6, r8, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(r1, r4, r5, r6)
            if (r1 != r0) goto L3e
            return r0
        L3e:
            r0 = r8
        L3f:
            kotlinx.coroutines.channels.SendChannel r0 = (kotlinx.coroutines.channels.SendChannel) r0
            kotlinx.coroutines.channels.SendChannel.DefaultImpls.close$default(r0, r2, r3, r2)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
