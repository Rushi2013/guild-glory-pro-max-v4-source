package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "S"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SeekableTransitionState$seekTo$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ float $fraction;
    final /* synthetic */ S $oldTargetState;
    final /* synthetic */ S $targetState;
    final /* synthetic */ androidx.compose.animation.core.Transition<S> $transition;
    int label;
    final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ S $oldTargetState;
        final /* synthetic */ S $targetState;
        final /* synthetic */ androidx.compose.animation.core.Transition<S> $transition;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

        /* compiled from: Transition.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {527}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00001 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

            C00001(androidx.compose.animation.core.SeekableTransitionState<S> r1, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$seekTo$3.AnonymousClass1.C00001> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1 r2 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1
                    androidx.compose.animation.core.SeekableTransitionState<S> r0 = r1.this$0
                    r2.<init>(r0, r3)
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    return r2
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
                    androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1 r1 = (androidx.compose.animation.core.SeekableTransitionState$seekTo$3.AnonymousClass1.C00001) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r3.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r4)
                    goto L28
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    kotlin.ResultKt.throwOnFailure(r4)
                    androidx.compose.animation.core.SeekableTransitionState<S> r4 = r3.this$0
                    r1 = r3
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r3.label = r2
                    java.lang.Object r4 = androidx.compose.animation.core.SeekableTransitionState.access$runAnimations(r4, r1)
                    if (r4 != r0) goto L28
                    return r0
                L28:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
            }
        }

        AnonymousClass1(S r1, S r2, androidx.compose.animation.core.SeekableTransitionState<S> r3, androidx.compose.animation.core.Transition<S> r4, float r5, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$seekTo$3.AnonymousClass1> r6) {
                r0 = this;
                r0.$targetState = r1
                r0.$oldTargetState = r2
                r0.this$0 = r3
                r0.$transition = r4
                r0.$fraction = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1 r7 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1
                S r1 = r8.$targetState
                S r2 = r8.$oldTargetState
                androidx.compose.animation.core.SeekableTransitionState<S> r3 = r8.this$0
                androidx.compose.animation.core.Transition<S> r4 = r8.$transition
                float r5 = r8.$fraction
                r0 = r7
                r6 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r7.L$0 = r9
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                return r7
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
                androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1 r1 = (androidx.compose.animation.core.SeekableTransitionState$seekTo$3.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r10)
                goto La7
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L18:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                r3 = r10
                kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
                S r10 = r9.$targetState
                S r1 = r9.$oldTargetState
                boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r1)
                r1 = 0
                if (r10 != 0) goto L31
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$moveAnimationToInitialState(r10)
                goto L47
            L31:
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$setCurrentAnimation$p(r10, r1)
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                java.lang.Object r10 = r10.getCurrentState()
                S r4 = r9.$targetState
                boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)
                if (r10 == 0) goto L47
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L47:
                S r10 = r9.$targetState
                S r4 = r9.$oldTargetState
                boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)
                if (r10 != 0) goto L6d
                androidx.compose.animation.core.Transition<S> r10 = r9.$transition
                S r4 = r9.$targetState
                r10.updateTarget$animation_core_release(r4)
                androidx.compose.animation.core.Transition<S> r10 = r9.$transition
                r4 = 0
                r10.setPlayTimeNanos(r4)
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                S r4 = r9.$targetState
                r10.setTargetState$animation_core_release(r4)
                androidx.compose.animation.core.Transition<S> r10 = r9.$transition
                float r4 = r9.$fraction
                r10.resetAnimationFraction$animation_core_release(r4)
            L6d:
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                float r4 = r9.$fraction
                androidx.compose.animation.core.SeekableTransitionState.access$setFraction(r10, r4)
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                androidx.collection.MutableObjectList r10 = androidx.compose.animation.core.SeekableTransitionState.access$getInitialValueAnimations$p(r10)
                boolean r10 = r10.isNotEmpty()
                if (r10 == 0) goto L92
                androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1 r10 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1
                androidx.compose.animation.core.SeekableTransitionState<S> r4 = r9.this$0
                r10.<init>(r4, r1)
                r6 = r10
                kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
                r7 = 3
                r8 = 0
                r4 = 0
                r5 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
                goto L99
            L92:
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                r3 = -9223372036854775808
                androidx.compose.animation.core.SeekableTransitionState.access$setLastFrameTimeNanos$p(r10, r3)
            L99:
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r9.label = r2
                java.lang.Object r10 = androidx.compose.animation.core.SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(r10, r1)
                if (r10 != r0) goto La7
                return r0
            La7:
                androidx.compose.animation.core.SeekableTransitionState<S> r10 = r9.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$seekToFraction(r10)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
        }
    }

    SeekableTransitionState$seekTo$3(S r1, S r2, androidx.compose.animation.core.SeekableTransitionState<S> r3, androidx.compose.animation.core.Transition<S> r4, float r5, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$seekTo$3> r6) {
            r0 = this;
            r0.$targetState = r1
            r0.$oldTargetState = r2
            r0.this$0 = r3
            r0.$transition = r4
            r0.$fraction = r5
            r1 = 1
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r9) {
            r8 = this;
            androidx.compose.animation.core.SeekableTransitionState$seekTo$3 r7 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3
            S r1 = r8.$targetState
            S r2 = r8.$oldTargetState
            androidx.compose.animation.core.SeekableTransitionState<S> r3 = r8.this$0
            androidx.compose.animation.core.Transition<S> r4 = r8.$transition
            float r5 = r8.$fraction
            r0 = r7
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.animation.core.SeekableTransitionState$seekTo$3 r2 = (androidx.compose.animation.core.SeekableTransitionState$seekTo$3) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L39
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1 r11 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1
            S r4 = r10.$targetState
            S r5 = r10.$oldTargetState
            androidx.compose.animation.core.SeekableTransitionState<S> r6 = r10.this$0
            androidx.compose.animation.core.Transition<S> r7 = r10.$transition
            float r8 = r10.$fraction
            r9 = 0
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r1 = r10
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r10.label = r2
            java.lang.Object r11 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r11, r1)
            if (r11 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
    }
}
