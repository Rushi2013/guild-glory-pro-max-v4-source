package androidx.lifecycle.compose;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: FlowExt.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/runtime/ProduceStateScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class FlowExtKt$collectAsStateWithLifecycle$1$1<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.runtime.ProduceStateScope<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.coroutines.CoroutineContext $context;
    final /* synthetic */ androidx.lifecycle.Lifecycle $lifecycle;
    final /* synthetic */ androidx.lifecycle.Lifecycle.State $minActiveState;
    final /* synthetic */ kotlinx.coroutines.flow.Flow<T> $this_collectAsStateWithLifecycle;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: FlowExt.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", i = {}, l = {174, 175}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.runtime.ProduceStateScope<T> $$this$produceState;
        final /* synthetic */ kotlin.coroutines.CoroutineContext $context;
        final /* synthetic */ kotlinx.coroutines.flow.Flow<T> $this_collectAsStateWithLifecycle;
        int label;


        /* compiled from: FlowExt.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
        static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.runtime.ProduceStateScope<T> $$this$produceState;
            final /* synthetic */ kotlinx.coroutines.flow.Flow<T> $this_collectAsStateWithLifecycle;
            int label;


            AnonymousClass2(kotlinx.coroutines.flow.Flow<? extends T> r1, androidx.compose.runtime.ProduceStateScope<T> r2, kotlin.coroutines.Continuation<? super androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1.AnonymousClass1.AnonymousClass2> r3) {
                    r0 = this;
                    r0.$this_collectAsStateWithLifecycle = r1
                    r0.$$this$produceState = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2 r3 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2
                    kotlinx.coroutines.flow.Flow<T> r0 = r2.$this_collectAsStateWithLifecycle
                    androidx.compose.runtime.ProduceStateScope<T> r1 = r2.$$this$produceState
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
                    androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2 r1 = (androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1.AnonymousClass1.AnonymousClass2) r1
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
                    kotlinx.coroutines.flow.Flow<T> r5 = r4.$this_collectAsStateWithLifecycle
                    androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2$1 r1 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2$1
                    androidx.compose.runtime.ProduceStateScope<T> r3 = r4.$$this$produceState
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

        AnonymousClass1(kotlin.coroutines.CoroutineContext r1, kotlinx.coroutines.flow.Flow<? extends T> r2, androidx.compose.runtime.ProduceStateScope<T> r3, kotlin.coroutines.Continuation<? super androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$context = r1
                r0.$this_collectAsStateWithLifecycle = r2
                r0.$$this$produceState = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1 r4 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1
                kotlin.coroutines.CoroutineContext r0 = r3.$context
                kotlinx.coroutines.flow.Flow<T> r1 = r3.$this_collectAsStateWithLifecycle
                androidx.compose.runtime.ProduceStateScope<T> r2 = r3.$$this$produceState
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
                androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1 r1 = (androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L59
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.coroutines.CoroutineContext r7 = r6.$context
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                if (r7 == 0) goto L3f
                kotlinx.coroutines.flow.Flow<T> r7 = r6.$this_collectAsStateWithLifecycle
                androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$1 r1 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$1
                androidx.compose.runtime.ProduceStateScope<T> r2 = r6.$$this$produceState
                r1.<init>(r2)
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                r2 = r6
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r6.label = r3
                java.lang.Object r7 = r7.collect(r1, r2)
                if (r7 != r0) goto L59
                return r0
            L3f:
                kotlin.coroutines.CoroutineContext r7 = r6.$context
                androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2 r1 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2
                kotlinx.coroutines.flow.Flow<T> r3 = r6.$this_collectAsStateWithLifecycle
                androidx.compose.runtime.ProduceStateScope<T> r4 = r6.$$this$produceState
                r5 = 0
                r1.<init>(r3, r4, r5)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
                if (r7 != r0) goto L59
                return r0
            L59:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
        }
    }

    FlowExtKt$collectAsStateWithLifecycle$1$1(androidx.lifecycle.Lifecycle r1, androidx.lifecycle.Lifecycle.State r2, kotlin.coroutines.CoroutineContext r3, kotlinx.coroutines.flow.Flow<? extends T> r4, kotlin.coroutines.Continuation<? super androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1> r5) {
            r0 = this;
            r0.$lifecycle = r1
            r0.$minActiveState = r2
            r0.$context = r3
            r0.$this_collectAsStateWithLifecycle = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1 r6 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1
            androidx.lifecycle.Lifecycle r1 = r7.$lifecycle
            androidx.lifecycle.Lifecycle$State r2 = r7.$minActiveState
            kotlin.coroutines.CoroutineContext r3 = r7.$context
            kotlinx.coroutines.flow.Flow<T> r4 = r7.$this_collectAsStateWithLifecycle
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    public final java.lang.Object invoke(androidx.compose.runtime.ProduceStateScope<T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1 r1 = (androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3a
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r9 = (androidx.compose.runtime.ProduceStateScope) r9
            androidx.lifecycle.Lifecycle r1 = r8.$lifecycle
            androidx.lifecycle.Lifecycle$State r3 = r8.$minActiveState
            androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1 r4 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1
            kotlin.coroutines.CoroutineContext r5 = r8.$context
            kotlinx.coroutines.flow.Flow<T> r6 = r8.$this_collectAsStateWithLifecycle
            r7 = 0
            r4.<init>(r5, r6, r9, r7)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.label = r2
            java.lang.Object r9 = androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(r1, r3, r4, r9)
            if (r9 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }
}
