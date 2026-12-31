package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "S"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {623}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SeekableTransitionState$animateTo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ S $targetState;
    final /* synthetic */ androidx.compose.animation.core.Transition<S> $transition;
    int label;
    final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2191, 636, 638, 690, 692}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    /* renamed from: androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> $animationSpec;
        final /* synthetic */ S $targetState;
        final /* synthetic */ androidx.compose.animation.core.Transition<S> $transition;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

        AnonymousClass1(androidx.compose.animation.core.SeekableTransitionState<S> r1, S r2, androidx.compose.animation.core.Transition<S> r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$animateTo$2.AnonymousClass1> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$targetState = r2
                r0.$transition = r3
                r0.$animationSpec = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1 r7 = new androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1
                androidx.compose.animation.core.SeekableTransitionState<S> r1 = r6.this$0
                S r2 = r6.$targetState
                androidx.compose.animation.core.Transition<S> r3 = r6.$transition
                androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4 = r6.$animationSpec
                r0 = r7
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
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
                androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1 r1 = (androidx.compose.animation.core.SeekableTransitionState$animateTo$2.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r1 = r18
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r1.label
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = 0
                r10 = 0
                r11 = 0
                if (r2 == 0) goto L45
                if (r2 == r7) goto L39
                if (r2 == r6) goto L34
                if (r2 == r5) goto L2f
                if (r2 == r4) goto L2a
                if (r2 != r3) goto L22
                kotlin.ResultKt.throwOnFailure(r19)
                goto L209
            L22:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L2a:
                kotlin.ResultKt.throwOnFailure(r19)
                goto L1f4
            L2f:
                kotlin.ResultKt.throwOnFailure(r19)
                goto Lc1
            L34:
                kotlin.ResultKt.throwOnFailure(r19)
                goto Lb3
            L39:
                java.lang.Object r2 = r1.L$1
                androidx.compose.animation.core.SeekableTransitionState r2 = (androidx.compose.animation.core.SeekableTransitionState) r2
                java.lang.Object r7 = r1.L$0
                kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
                kotlin.ResultKt.throwOnFailure(r19)
                goto L92
            L45:
                kotlin.ResultKt.throwOnFailure(r19)
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                java.lang.Object r2 = r2.getTargetState()
                S r12 = r1.$targetState
                boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r2)
                if (r12 != 0) goto L78
                androidx.compose.animation.core.SeekableTransitionState<S> r12 = r1.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$moveAnimationToInitialState(r12)
                androidx.compose.animation.core.SeekableTransitionState<S> r12 = r1.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$setFraction(r12, r10)
                androidx.compose.animation.core.Transition<S> r12 = r1.$transition
                S r13 = r1.$targetState
                r12.updateTarget$animation_core_release(r13)
                androidx.compose.animation.core.Transition<S> r12 = r1.$transition
                r12.setPlayTimeNanos(r8)
                androidx.compose.animation.core.SeekableTransitionState<S> r12 = r1.this$0
                r12.setCurrentState$animation_core_release(r2)
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                S r12 = r1.$targetState
                r2.setTargetState$animation_core_release(r12)
            L78:
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                kotlinx.coroutines.sync.Mutex r2 = r2.getCompositionContinuationMutex$animation_core_release()
                androidx.compose.animation.core.SeekableTransitionState<S> r12 = r1.this$0
                r13 = r1
                kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                r1.L$0 = r2
                r1.L$1 = r12
                r1.label = r7
                java.lang.Object r7 = r2.lock(r11, r13)
                if (r7 != r0) goto L90
                return r0
            L90:
                r7 = r2
                r2 = r12
            L92:
                java.lang.Object r2 = r2.getComposedTargetState$animation_core_release()     // Catch: java.lang.Throwable -> L211
                r7.unlock(r11)
                S r7 = r1.$targetState
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
                if (r2 != 0) goto Lc1
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                r7 = r1
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r1.L$0 = r11
                r1.L$1 = r11
                r1.label = r6
                java.lang.Object r2 = androidx.compose.animation.core.SeekableTransitionState.access$doOneFrame(r2, r7)
                if (r2 != r0) goto Lb3
                return r0
            Lb3:
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                r6 = r1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r1.label = r5
                java.lang.Object r2 = androidx.compose.animation.core.SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(r2, r6)
                if (r2 != r0) goto Lc1
                return r0
            Lc1:
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                java.lang.Object r2 = r2.getCurrentState()
                S r5 = r1.$targetState
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
                if (r2 != 0) goto L20e
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                float r2 = r2.getFraction()
                r5 = 1065353216(0x3f800000, float:1.0)
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r2 >= 0) goto L1e2
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r2 = androidx.compose.animation.core.SeekableTransitionState.access$getCurrentAnimation$p(r2)
                androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r6 = r1.$animationSpec
                if (r6 == 0) goto Lf0
                kotlin.jvm.internal.FloatCompanionObject r7 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
                androidx.compose.animation.core.TwoWayConverter r7 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r7)
                androidx.compose.animation.core.VectorizedFiniteAnimationSpec r6 = r6.vectorize(r7)
                goto Lf1
            Lf0:
                r6 = r11
            Lf1:
                if (r2 == 0) goto Lfd
                androidx.compose.animation.core.VectorizedAnimationSpec r7 = r2.getAnimationSpec()
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
                if (r7 != 0) goto L1e2
            Lfd:
                if (r2 == 0) goto L105
                androidx.compose.animation.core.VectorizedAnimationSpec r7 = r2.getAnimationSpec()
                r12 = r7
                goto L106
            L105:
                r12 = r11
            L106:
                if (r12 == 0) goto L138
                long r13 = r2.getProgressNanos()
                androidx.compose.animation.core.AnimationVector1D r5 = r2.getStart()
                r15 = r5
                androidx.compose.animation.core.AnimationVector r15 = (androidx.compose.animation.core.AnimationVector) r15
                androidx.compose.animation.core.SeekableTransitionState$Companion r5 = androidx.compose.animation.core.SeekableTransitionState.access$getCompanion$p()
                androidx.compose.animation.core.AnimationVector1D r5 = r5.getTarget1()
                r16 = r5
                androidx.compose.animation.core.AnimationVector r16 = (androidx.compose.animation.core.AnimationVector) r16
                androidx.compose.animation.core.AnimationVector1D r5 = r2.getInitialVelocity()
                if (r5 != 0) goto L12d
                androidx.compose.animation.core.SeekableTransitionState$Companion r5 = androidx.compose.animation.core.SeekableTransitionState.access$getCompanion$p()
                androidx.compose.animation.core.AnimationVector1D r5 = r5.getZeroVelocity()
            L12d:
                r17 = r5
                androidx.compose.animation.core.AnimationVector r17 = (androidx.compose.animation.core.AnimationVector) r17
                androidx.compose.animation.core.AnimationVector r5 = r12.getVelocityFromNanos(r13, r15, r16, r17)
                androidx.compose.animation.core.AnimationVector1D r5 = (androidx.compose.animation.core.AnimationVector1D) r5
                goto L175
            L138:
                if (r2 == 0) goto L16d
                long r12 = r2.getProgressNanos()
                int r7 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
                if (r7 != 0) goto L143
                goto L16d
            L143:
                long r12 = r2.getDurationNanos()
                r14 = -9223372036854775808
                int r7 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r7 != 0) goto L153
                androidx.compose.animation.core.SeekableTransitionState<S> r7 = r1.this$0
                long r12 = r7.getTotalDurationNanos$animation_core_release()
            L153:
                float r7 = (float) r12
                r12 = 1315859240(0x4e6e6b28, float:1.0E9)
                float r7 = r7 / r12
                int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
                if (r12 > 0) goto L165
                androidx.compose.animation.core.SeekableTransitionState$Companion r5 = androidx.compose.animation.core.SeekableTransitionState.access$getCompanion$p()
                androidx.compose.animation.core.AnimationVector1D r5 = r5.getZeroVelocity()
                goto L175
            L165:
                androidx.compose.animation.core.AnimationVector1D r12 = new androidx.compose.animation.core.AnimationVector1D
                float r5 = r5 / r7
                r12.<init>(r5)
                r5 = r12
                goto L175
            L16d:
                androidx.compose.animation.core.SeekableTransitionState$Companion r5 = androidx.compose.animation.core.SeekableTransitionState.access$getCompanion$p()
                androidx.compose.animation.core.AnimationVector1D r5 = r5.getZeroVelocity()
            L175:
                if (r2 != 0) goto L17c
                androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r2 = new androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState
                r2.<init>()
            L17c:
                r7 = r6
                androidx.compose.animation.core.VectorizedAnimationSpec r7 = (androidx.compose.animation.core.VectorizedAnimationSpec) r7
                r2.setAnimationSpec(r7)
                r7 = 0
                r2.setComplete(r7)
                androidx.compose.animation.core.SeekableTransitionState<S> r12 = r1.this$0
                float r12 = r12.getFraction()
                r2.setValue(r12)
                androidx.compose.animation.core.AnimationVector1D r12 = r2.getStart()
                androidx.compose.animation.core.SeekableTransitionState<S> r13 = r1.this$0
                float r13 = r13.getFraction()
                r12.set$animation_core_release(r7, r13)
                androidx.compose.animation.core.SeekableTransitionState<S> r7 = r1.this$0
                long r12 = r7.getTotalDurationNanos$animation_core_release()
                r2.setDurationNanos(r12)
                r2.setProgressNanos(r8)
                r2.setInitialVelocity(r5)
                if (r6 == 0) goto L1c4
                androidx.compose.animation.core.AnimationVector1D r7 = r2.getStart()
                androidx.compose.animation.core.AnimationVector r7 = (androidx.compose.animation.core.AnimationVector) r7
                androidx.compose.animation.core.SeekableTransitionState$Companion r8 = androidx.compose.animation.core.SeekableTransitionState.access$getCompanion$p()
                androidx.compose.animation.core.AnimationVector1D r8 = r8.getTarget1()
                androidx.compose.animation.core.AnimationVector r8 = (androidx.compose.animation.core.AnimationVector) r8
                androidx.compose.animation.core.AnimationVector r5 = (androidx.compose.animation.core.AnimationVector) r5
                long r5 = r6.getDurationNanos(r7, r8, r5)
                goto L1da
            L1c4:
                androidx.compose.animation.core.SeekableTransitionState<S> r5 = r1.this$0
                long r5 = r5.getTotalDurationNanos$animation_core_release()
                double r5 = (double) r5
                androidx.compose.animation.core.SeekableTransitionState<S> r7 = r1.this$0
                float r7 = r7.getFraction()
                double r7 = (double) r7
                r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r12 = r12 - r7
                double r5 = r5 * r12
                long r5 = kotlin.math.MathKt.roundToLong(r5)
            L1da:
                r2.setAnimationSpecDuration(r5)
                androidx.compose.animation.core.SeekableTransitionState<S> r5 = r1.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$setCurrentAnimation$p(r5, r2)
            L1e2:
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                r5 = r1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r1.L$0 = r11
                r1.L$1 = r11
                r1.label = r4
                java.lang.Object r2 = androidx.compose.animation.core.SeekableTransitionState.access$runAnimations(r2, r5)
                if (r2 != r0) goto L1f4
                return r0
            L1f4:
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                S r4 = r1.$targetState
                r2.setCurrentState$animation_core_release(r4)
                androidx.compose.animation.core.SeekableTransitionState<S> r2 = r1.this$0
                r4 = r1
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r1.label = r3
                java.lang.Object r2 = androidx.compose.animation.core.SeekableTransitionState.access$waitForComposition(r2, r4)
                if (r2 != r0) goto L209
                return r0
            L209:
                androidx.compose.animation.core.SeekableTransitionState<S> r0 = r1.this$0
                androidx.compose.animation.core.SeekableTransitionState.access$setFraction(r0, r10)
            L20e:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L211:
                r0 = move-exception
                r2 = r0
                r7.unlock(r11)
                throw r2
        }
    }

    SeekableTransitionState$animateTo$2(androidx.compose.animation.core.Transition<S> r1, androidx.compose.animation.core.SeekableTransitionState<S> r2, S r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$animateTo$2> r5) {
            r0 = this;
            r0.$transition = r1
            r0.this$0 = r2
            r0.$targetState = r3
            r0.$animationSpec = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r8) {
            r7 = this;
            androidx.compose.animation.core.SeekableTransitionState$animateTo$2 r6 = new androidx.compose.animation.core.SeekableTransitionState$animateTo$2
            androidx.compose.animation.core.Transition<S> r1 = r7.$transition
            androidx.compose.animation.core.SeekableTransitionState<S> r2 = r7.this$0
            S r3 = r7.$targetState
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4 = r7.$animationSpec
            r0 = r6
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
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
            androidx.compose.animation.core.SeekableTransitionState$animateTo$2 r2 = (androidx.compose.animation.core.SeekableTransitionState$animateTo$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r10)
            goto L37
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1 r10 = new androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1
            androidx.compose.animation.core.SeekableTransitionState<S> r4 = r9.this$0
            S r5 = r9.$targetState
            androidx.compose.animation.core.Transition<S> r6 = r9.$transition
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r7 = r9.$animationSpec
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r9.label = r2
            java.lang.Object r10 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r10, r1)
            if (r10 != r0) goto L37
            return r0
        L37:
            androidx.compose.animation.core.Transition<S> r10 = r9.$transition
            r10.onTransitionEnd$animation_core_release()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
    }
}
