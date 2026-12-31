package androidx.compose.foundation.gestures;
/* compiled from: ContentInViewNode.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ContentInViewNode$launchAnimation$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.gestures.UpdatableAnimationState $animationState;
    final /* synthetic */ androidx.compose.foundation.gestures.BringIntoViewSpec $bringIntoViewSpec;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.ContentInViewNode this$0;

    /* compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.NestedScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlinx.coroutines.Job $animationJob;
        final /* synthetic */ androidx.compose.foundation.gestures.UpdatableAnimationState $animationState;
        final /* synthetic */ androidx.compose.foundation.gestures.BringIntoViewSpec $bringIntoViewSpec;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.gestures.ContentInViewNode this$0;



        AnonymousClass1(androidx.compose.foundation.gestures.UpdatableAnimationState r1, androidx.compose.foundation.gestures.ContentInViewNode r2, androidx.compose.foundation.gestures.BringIntoViewSpec r3, kotlinx.coroutines.Job r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2.AnonymousClass1> r5) {
                r0 = this;
                r0.$animationState = r1
                r0.this$0 = r2
                r0.$bringIntoViewSpec = r3
                r0.$animationJob = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1 r6 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1
                androidx.compose.foundation.gestures.UpdatableAnimationState r1 = r7.$animationState
                androidx.compose.foundation.gestures.ContentInViewNode r2 = r7.this$0
                androidx.compose.foundation.gestures.BringIntoViewSpec r3 = r7.$bringIntoViewSpec
                kotlinx.coroutines.Job r4 = r7.$animationJob
                r0 = r6
                r5 = r9
                r0.<init>(r1, r2, r3, r4, r5)
                r6.L$0 = r8
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                return r6
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.foundation.gestures.NestedScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1 r1 = (androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.NestedScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.compose.foundation.gestures.NestedScrollScope r1 = (androidx.compose.foundation.gestures.NestedScrollScope) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r8)
                goto L53
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                androidx.compose.foundation.gestures.NestedScrollScope r8 = (androidx.compose.foundation.gestures.NestedScrollScope) r8
                androidx.compose.foundation.gestures.UpdatableAnimationState r1 = r7.$animationState
                androidx.compose.foundation.gestures.ContentInViewNode r3 = r7.this$0
                androidx.compose.foundation.gestures.BringIntoViewSpec r4 = r7.$bringIntoViewSpec
                float r3 = androidx.compose.foundation.gestures.ContentInViewNode.access$calculateScrollDelta(r3, r4)
                r1.setValue(r3)
                androidx.compose.foundation.gestures.UpdatableAnimationState r1 = r7.$animationState
                androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$1 r3 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$1
                androidx.compose.foundation.gestures.ContentInViewNode r4 = r7.this$0
                androidx.compose.foundation.gestures.UpdatableAnimationState r5 = r7.$animationState
                kotlinx.coroutines.Job r6 = r7.$animationJob
                r3.<init>(r4, r5, r6, r8)
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$2 r8 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$2
                androidx.compose.foundation.gestures.ContentInViewNode r4 = r7.this$0
                androidx.compose.foundation.gestures.UpdatableAnimationState r5 = r7.$animationState
                androidx.compose.foundation.gestures.BringIntoViewSpec r6 = r7.$bringIntoViewSpec
                r8.<init>(r4, r5, r6)
                kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.label = r2
                java.lang.Object r8 = r1.animateToZero(r3, r8, r4)
                if (r8 != r0) goto L53
                return r0
            L53:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
        }
    }

    ContentInViewNode$launchAnimation$2(androidx.compose.foundation.gestures.ContentInViewNode r1, androidx.compose.foundation.gestures.UpdatableAnimationState r2, androidx.compose.foundation.gestures.BringIntoViewSpec r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$animationState = r2
            r0.$bringIntoViewSpec = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2 r0 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2
            androidx.compose.foundation.gestures.ContentInViewNode r1 = r4.this$0
            androidx.compose.foundation.gestures.UpdatableAnimationState r2 = r4.$animationState
            androidx.compose.foundation.gestures.BringIntoViewSpec r3 = r4.$bringIntoViewSpec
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
            androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2 r1 = (androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            goto L50
        L11:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L19:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            kotlin.coroutines.CoroutineContext r13 = r13.getCoroutineContext()
            kotlinx.coroutines.Job r9 = kotlinx.coroutines.JobKt.getJob(r13)
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ContentInViewNode.access$setAnimationRunning$p(r13, r3)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ScrollingLogic r13 = androidx.compose.foundation.gestures.ContentInViewNode.access$getScrollingLogic$p(r13)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1 r11 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.UpdatableAnimationState r6 = r12.$animationState     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ContentInViewNode r7 = r12.this$0     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.BringIntoViewSpec r8 = r12.$bringIntoViewSpec     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            r10 = 0
            r5 = r11
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            r5 = r12
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            r12.label = r3     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            java.lang.Object r13 = r13.scroll(r1, r11, r5)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            if (r13 != r0) goto L50
            return r0
        L50:
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r13 = androidx.compose.foundation.gestures.ContentInViewNode.access$getBringIntoViewRequests$p(r13)     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            r13.resumeAndRemoveAll()     // Catch: java.lang.Throwable -> L6f java.util.concurrent.CancellationException -> L71
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0
            androidx.compose.foundation.gestures.ContentInViewNode.access$setAnimationRunning$p(r13, r4)
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r13 = androidx.compose.foundation.gestures.ContentInViewNode.access$getBringIntoViewRequests$p(r13)
            r13.cancelAndRemoveAll(r2)
            androidx.compose.foundation.gestures.ContentInViewNode r13 = r12.this$0
            androidx.compose.foundation.gestures.ContentInViewNode.access$setTrackingFocusedChild$p(r13, r4)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L6f:
            r13 = move-exception
            goto L74
        L71:
            r13 = move-exception
            r2 = r13
            throw r2     // Catch: java.lang.Throwable -> L6f
        L74:
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r12.this$0
            androidx.compose.foundation.gestures.ContentInViewNode.access$setAnimationRunning$p(r0, r4)
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r12.this$0
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r0 = androidx.compose.foundation.gestures.ContentInViewNode.access$getBringIntoViewRequests$p(r0)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r0.cancelAndRemoveAll(r2)
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r12.this$0
            androidx.compose.foundation.gestures.ContentInViewNode.access$setTrackingFocusedChild$p(r0, r4)
            throw r13
    }
}
