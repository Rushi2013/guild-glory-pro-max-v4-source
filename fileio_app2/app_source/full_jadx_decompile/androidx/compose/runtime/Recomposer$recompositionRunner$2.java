package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1054}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Recomposer$recompositionRunner$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
    final /* synthetic */ androidx.compose.runtime.MonotonicFrameClock $parentFrameClock;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    final /* synthetic */ androidx.compose.runtime.Recomposer this$0;

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
        final /* synthetic */ androidx.compose.runtime.MonotonicFrameClock $parentFrameClock;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        AnonymousClass3(kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.runtime.MonotonicFrameClock, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.runtime.MonotonicFrameClock r2, kotlin.coroutines.Continuation<? super androidx.compose.runtime.Recomposer$recompositionRunner$2.AnonymousClass3> r3) {
                r0 = this;
                r0.$block = r1
                r0.$parentFrameClock = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.runtime.Recomposer$recompositionRunner$2$3 r0 = new androidx.compose.runtime.Recomposer$recompositionRunner$2$3
                kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.$block
                androidx.compose.runtime.MonotonicFrameClock r2 = r3.$parentFrameClock
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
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
                androidx.compose.runtime.Recomposer$recompositionRunner$2$3 r1 = (androidx.compose.runtime.Recomposer$recompositionRunner$2.AnonymousClass3) r1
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
                goto L2b
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$block
                androidx.compose.runtime.MonotonicFrameClock r3 = r4.$parentFrameClock
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r5, r3, r4)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
        }
    }

    Recomposer$recompositionRunner$2(androidx.compose.runtime.Recomposer r1, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.runtime.MonotonicFrameClock, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, androidx.compose.runtime.MonotonicFrameClock r3, kotlin.coroutines.Continuation<? super androidx.compose.runtime.Recomposer$recompositionRunner$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$block = r2
            r0.$parentFrameClock = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.runtime.Recomposer$recompositionRunner$2 r0 = new androidx.compose.runtime.Recomposer$recompositionRunner$2
            androidx.compose.runtime.Recomposer r1 = r4.this$0
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r4.$block
            androidx.compose.runtime.MonotonicFrameClock r3 = r4.$parentFrameClock
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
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
            androidx.compose.runtime.Recomposer$recompositionRunner$2 r1 = (androidx.compose.runtime.Recomposer$recompositionRunner$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 != r3) goto L1c
            java.lang.Object r0 = r9.L$1
            androidx.compose.runtime.snapshots.ObserverHandle r0 = (androidx.compose.runtime.snapshots.ObserverHandle) r0
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L19
            goto L8f
        L19:
            r10 = move-exception
            goto Lc0
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
            kotlin.coroutines.CoroutineContext r10 = r10.getCoroutineContext()
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.JobKt.getJob(r10)
            androidx.compose.runtime.Recomposer r10 = r9.this$0
            androidx.compose.runtime.Recomposer.access$registerRunnerJob(r10, r1)
            androidx.compose.runtime.snapshots.Snapshot$Companion r10 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1 r4 = new androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1
            androidx.compose.runtime.Recomposer r5 = r9.this$0
            r4.<init>(r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.snapshots.ObserverHandle r10 = r10.registerApplyObserver(r4)
            androidx.compose.runtime.Recomposer$Companion r4 = androidx.compose.runtime.Recomposer.Companion
            androidx.compose.runtime.Recomposer r5 = r9.this$0
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r5 = androidx.compose.runtime.Recomposer.access$getRecomposerInfo$p(r5)
            androidx.compose.runtime.Recomposer.Companion.access$addRunning(r4, r5)
            androidx.compose.runtime.Recomposer r4 = r9.this$0     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r4 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r4)     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.runtime.Recomposer r5 = r9.this$0     // Catch: java.lang.Throwable -> Lbc
            monitor-enter(r4)     // Catch: java.lang.Throwable -> Lbc
            java.util.List r5 = androidx.compose.runtime.Recomposer.access$getKnownCompositions(r5)     // Catch: java.lang.Throwable -> Lb9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbc
            int r4 = r5.size()     // Catch: java.lang.Throwable -> Lbc
            r6 = 0
        L65:
            if (r6 >= r4) goto L73
            java.lang.Object r7 = r5.get(r6)     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.runtime.ControlledComposition r7 = (androidx.compose.runtime.ControlledComposition) r7     // Catch: java.lang.Throwable -> Lbc
            r7.invalidateAll()     // Catch: java.lang.Throwable -> Lbc
            int r6 = r6 + 1
            goto L65
        L73:
            androidx.compose.runtime.Recomposer$recompositionRunner$2$3 r4 = new androidx.compose.runtime.Recomposer$recompositionRunner$2$3     // Catch: java.lang.Throwable -> Lbc
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r9.$block     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.runtime.MonotonicFrameClock r6 = r9.$parentFrameClock     // Catch: java.lang.Throwable -> Lbc
            r4.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> Lbc
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Throwable -> Lbc
            r5 = r9
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> Lbc
            r9.L$0 = r1     // Catch: java.lang.Throwable -> Lbc
            r9.L$1 = r10     // Catch: java.lang.Throwable -> Lbc
            r9.label = r3     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r4, r5)     // Catch: java.lang.Throwable -> Lbc
            if (r3 != r0) goto L8e
            return r0
        L8e:
            r0 = r10
        L8f:
            r0.dispose()
            androidx.compose.runtime.Recomposer r10 = r9.this$0
            java.lang.Object r10 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r10)
            androidx.compose.runtime.Recomposer r0 = r9.this$0
            monitor-enter(r10)
            kotlinx.coroutines.Job r3 = androidx.compose.runtime.Recomposer.access$getRunnerJob$p(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r3 != r1) goto La4
            androidx.compose.runtime.Recomposer.access$setRunnerJob$p(r0, r2)     // Catch: java.lang.Throwable -> Lb6
        La4:
            androidx.compose.runtime.Recomposer.access$deriveStateLocked(r0)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r10)
            androidx.compose.runtime.Recomposer$Companion r10 = androidx.compose.runtime.Recomposer.Companion
            androidx.compose.runtime.Recomposer r0 = r9.this$0
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r0 = androidx.compose.runtime.Recomposer.access$getRecomposerInfo$p(r0)
            androidx.compose.runtime.Recomposer.Companion.access$removeRunning(r10, r0)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lb6:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        Lb9:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbc
            throw r0     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        Lc0:
            r0.dispose()
            androidx.compose.runtime.Recomposer r0 = r9.this$0
            java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
            androidx.compose.runtime.Recomposer r3 = r9.this$0
            monitor-enter(r0)
            kotlinx.coroutines.Job r4 = androidx.compose.runtime.Recomposer.access$getRunnerJob$p(r3)     // Catch: java.lang.Throwable -> Le5
            if (r4 != r1) goto Ld5
            androidx.compose.runtime.Recomposer.access$setRunnerJob$p(r3, r2)     // Catch: java.lang.Throwable -> Le5
        Ld5:
            androidx.compose.runtime.Recomposer.access$deriveStateLocked(r3)     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r0)
            androidx.compose.runtime.Recomposer$Companion r0 = androidx.compose.runtime.Recomposer.Companion
            androidx.compose.runtime.Recomposer r1 = r9.this$0
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r1 = androidx.compose.runtime.Recomposer.access$getRecomposerInfo$p(r1)
            androidx.compose.runtime.Recomposer.Companion.access$removeRunning(r0, r1)
            throw r10
        Le5:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }
}
