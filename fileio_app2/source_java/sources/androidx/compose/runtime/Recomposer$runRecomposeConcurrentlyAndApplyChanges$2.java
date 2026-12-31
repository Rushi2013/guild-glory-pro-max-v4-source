package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "parentFrameClock", "Landroidx/compose/runtime/MonotonicFrameClock;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 1}, l = {890, 910, 911}, m = "invokeSuspend", n = {"recomposeCoroutineScope", "frameSignal", "frameLoop", "frameLoop"}, s = {"L$0", "L$1", "L$2", "L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Recomposer$runRecomposeConcurrentlyAndApplyChanges$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.coroutines.CoroutineContext $recomposeCoroutineContext;
    private /* synthetic */ java.lang.Object L$0;
    /* synthetic */ java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    final /* synthetic */ androidx.compose.runtime.Recomposer this$0;

    Recomposer$runRecomposeConcurrentlyAndApplyChanges$2(kotlin.coroutines.CoroutineContext r1, androidx.compose.runtime.Recomposer r2, kotlin.coroutines.Continuation<? super androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2> r3) {
            r0 = this;
            r0.$recomposeCoroutineContext = r1
            r0.this$0 = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, androidx.compose.runtime.MonotonicFrameClock r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke2(r1, r2, r3)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r4, androidx.compose.runtime.MonotonicFrameClock r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2 r0 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2
            kotlin.coroutines.CoroutineContext r1 = r3.$recomposeCoroutineContext
            androidx.compose.runtime.Recomposer r2 = r3.this$0
            r0.<init>(r1, r2, r6)
            r0.L$0 = r4
            r0.L$1 = r5
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r4 = r0.invokeSuspend(r4)
            return r4
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r1 = r20
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L3d
            if (r2 == r7) goto L2b
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1a
            kotlin.ResultKt.throwOnFailure(r21)
            goto L1d3
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L22:
            java.lang.Object r2 = r1.L$0
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            kotlin.ResultKt.throwOnFailure(r21)
            goto L1c5
        L2b:
            java.lang.Object r2 = r1.L$2
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            java.lang.Object r8 = r1.L$1
            androidx.compose.runtime.ProduceFrameSignal r8 = (androidx.compose.runtime.ProduceFrameSignal) r8
            java.lang.Object r9 = r1.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            kotlin.ResultKt.throwOnFailure(r21)
        L3a:
            r15 = r9
            goto Lcb
        L3d:
            kotlin.ResultKt.throwOnFailure(r21)
            java.lang.Object r2 = r1.L$0
            r8 = r2
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            java.lang.Object r2 = r1.L$1
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            kotlin.coroutines.CoroutineContext r9 = r1.$recomposeCoroutineContext
            kotlinx.coroutines.Job$Key r10 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r10 = (kotlin.coroutines.CoroutineContext.Key) r10
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r10)
            if (r9 != 0) goto L57
            r9 = r7
            goto L58
        L57:
            r9 = r5
        L58:
            kotlin.coroutines.CoroutineContext r10 = r1.$recomposeCoroutineContext
            if (r9 != 0) goto L76
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "recomposeCoroutineContext may not contain a Job; found "
            r9.<init>(r11)
            kotlinx.coroutines.Job$Key r11 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r11 = (kotlin.coroutines.CoroutineContext.Key) r11
            kotlin.coroutines.CoroutineContext$Element r10 = r10.get(r11)
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r9)
        L76:
            kotlin.coroutines.CoroutineContext r9 = r8.getCoroutineContext()
            kotlin.coroutines.CoroutineContext r10 = r1.$recomposeCoroutineContext
            kotlin.coroutines.CoroutineContext r9 = r9.plus(r10)
            kotlin.coroutines.CoroutineContext r10 = r8.getCoroutineContext()
            kotlinx.coroutines.Job r10 = kotlinx.coroutines.JobKt.getJob(r10)
            kotlinx.coroutines.CompletableJob r10 = kotlinx.coroutines.JobKt.Job(r10)
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            kotlin.coroutines.CoroutineContext r9 = r9.plus(r10)
            kotlinx.coroutines.CoroutineScope r14 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r9)
            androidx.compose.runtime.ProduceFrameSignal r15 = new androidx.compose.runtime.ProduceFrameSignal
            r15.<init>()
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$frameLoop$1 r9 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$frameLoop$1
            androidx.compose.runtime.Recomposer r10 = r1.this$0
            r9.<init>(r10, r2, r15, r6)
            r11 = r9
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r12 = 3
            r13 = 0
            r9 = 0
            r10 = 0
            kotlinx.coroutines.Job r2 = kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
            r9 = r14
            r8 = r15
        Laf:
            androidx.compose.runtime.Recomposer r10 = r1.this$0
            boolean r10 = androidx.compose.runtime.Recomposer.access$getShouldKeepRecomposing(r10)
            if (r10 == 0) goto L1ab
            androidx.compose.runtime.Recomposer r10 = r1.this$0
            r11 = r1
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r1.L$0 = r9
            r1.L$1 = r8
            r1.L$2 = r2
            r1.label = r7
            java.lang.Object r10 = androidx.compose.runtime.Recomposer.access$awaitWorkAvailable(r10, r11)
            if (r10 != r0) goto L3a
            return r0
        Lcb:
            androidx.compose.runtime.Recomposer r14 = r1.this$0
            java.lang.Object r9 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r14)
            monitor-enter(r9)
            androidx.collection.MutableScatterSet r10 = androidx.compose.runtime.Recomposer.access$getSnapshotInvalidations$p(r14)     // Catch: java.lang.Throwable -> L1a8
            boolean r11 = r10.isNotEmpty()     // Catch: java.lang.Throwable -> L1a8
            if (r11 == 0) goto Le4
            androidx.collection.MutableScatterSet r11 = new androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L1a8
            r11.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L1a8
            androidx.compose.runtime.Recomposer.access$setSnapshotInvalidations$p(r14, r11)     // Catch: java.lang.Throwable -> L1a8
        Le4:
            monitor-exit(r9)
            androidx.collection.ScatterSet r10 = (androidx.collection.ScatterSet) r10
            java.util.Set r9 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r10)
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L10b
            java.util.List r10 = androidx.compose.runtime.Recomposer.access$getKnownCompositions(r14)
            int r11 = r10.size()
            r12 = r5
        Lfd:
            if (r12 >= r11) goto L10b
            java.lang.Object r13 = r10.get(r12)
            androidx.compose.runtime.ControlledComposition r13 = (androidx.compose.runtime.ControlledComposition) r13
            r13.recordModificationsOf(r9)
            int r12 = r12 + 1
            goto Lfd
        L10b:
            androidx.compose.runtime.collection.MutableVector r9 = androidx.compose.runtime.Recomposer.access$getCompositionInvalidations$p(r14)
            int r13 = r9.getSize()
            if (r13 <= 0) goto L158
            java.lang.Object[] r16 = r9.getContent()
            r17 = r5
        L11b:
            r9 = r16[r17]
            androidx.compose.runtime.ControlledComposition r9 = (androidx.compose.runtime.ControlledComposition) r9
            java.lang.Object r10 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r14)
            monitor-enter(r10)
            int r11 = androidx.compose.runtime.Recomposer.access$getConcurrentCompositionsOutstanding$p(r14)     // Catch: java.lang.Throwable -> L155
            int r11 = r11 + r7
            androidx.compose.runtime.Recomposer.access$setConcurrentCompositionsOutstanding$p(r14, r11)     // Catch: java.lang.Throwable -> L155
            monitor-exit(r10)
            kotlin.coroutines.CoroutineContext r10 = androidx.compose.runtime.CompositionKt.getRecomposeCoroutineContext(r9)
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 r11 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2
            r11.<init>(r14, r9, r6)
            r12 = r11
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r18 = 2
            r19 = 0
            r11 = 0
            r9 = r15
            r5 = r13
            r13 = r18
            r18 = r14
            r14 = r19
            kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            int r9 = r17 + 1
            if (r9 < r5) goto L14e
            goto L15a
        L14e:
            r13 = r5
            r17 = r9
            r14 = r18
            r5 = 0
            goto L11b
        L155:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        L158:
            r18 = r14
        L15a:
            androidx.compose.runtime.collection.MutableVector r5 = androidx.compose.runtime.Recomposer.access$getCompositionInvalidations$p(r18)
            r5.clear()
            java.lang.Object r5 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r18)
            monitor-enter(r5)
            kotlinx.coroutines.CancellableContinuation r9 = androidx.compose.runtime.Recomposer.access$deriveStateLocked(r18)     // Catch: java.lang.Throwable -> L1a5
            if (r9 != 0) goto L199
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1a5
            monitor-exit(r5)
            androidx.compose.runtime.Recomposer r5 = r1.this$0
            java.lang.Object r5 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r5)
            androidx.compose.runtime.Recomposer r9 = r1.this$0
            monitor-enter(r5)
            boolean r9 = androidx.compose.runtime.Recomposer.access$getHasConcurrentFrameWorkLocked(r9)     // Catch: java.lang.Throwable -> L196
            if (r9 == 0) goto L183
            kotlin.coroutines.Continuation r9 = r8.requestFrameLocked()     // Catch: java.lang.Throwable -> L196
            goto L184
        L183:
            r9 = r6
        L184:
            monitor-exit(r5)
            if (r9 == 0) goto L192
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = kotlin.Result.m6622constructorimpl(r5)
            r9.resumeWith(r5)
        L192:
            r9 = r15
            r5 = 0
            goto Laf
        L196:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L199:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r2 = "called outside of runRecomposeAndApplyChanges"
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L1a5
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L1a5
            throw r0     // Catch: java.lang.Throwable -> L1a5
        L1a5:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L1a8:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L1ab:
            kotlin.coroutines.CoroutineContext r5 = r9.getCoroutineContext()
            kotlinx.coroutines.Job r5 = kotlinx.coroutines.JobKt.getJob(r5)
            r7 = r1
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r1.L$0 = r2
            r1.L$1 = r6
            r1.L$2 = r6
            r1.label = r4
            java.lang.Object r4 = kotlinx.coroutines.JobKt.cancelAndJoin(r5, r7)
            if (r4 != r0) goto L1c5
            return r0
        L1c5:
            r4 = r1
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r1.L$0 = r6
            r1.label = r3
            java.lang.Object r2 = kotlinx.coroutines.JobKt.cancelAndJoin(r2, r4)
            if (r2 != r0) goto L1d3
            return r0
        L1d3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
