package androidx.compose.material3.internal;
/* compiled from: BasicTooltip.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTooltip_androidKt$handleGestures$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.material3.TooltipState $state;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: BasicTooltip.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1", f = "BasicTooltip.android.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
        final /* synthetic */ androidx.compose.material3.TooltipState $state;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* compiled from: BasicTooltip.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1", f = "BasicTooltip.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {171, 177, 197}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "isLongPressedFlow", "pass", "longPressTimeout", "$this$awaitEachGesture", "isLongPressedFlow", "pass", "isLongPressedFlow"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$0"})
        /* renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00461 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ androidx.compose.material3.TooltipState $state;
            long J$0;
            private /* synthetic */ java.lang.Object L$0;
            java.lang.Object L$1;
            java.lang.Object L$2;
            int label;

            /* compiled from: BasicTooltip.android.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class C00471 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
                final /* synthetic */ androidx.compose.ui.input.pointer.PointerEventPass $pass;
                private /* synthetic */ java.lang.Object L$0;
                int label;

                C00471(androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.C00471> r2) {
                        r0 = this;
                        r0.$pass = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1
                        androidx.compose.ui.input.pointer.PointerEventPass r1 = r2.$pass
                        r0.<init>(r1, r4)
                        r0.L$0 = r3
                        kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                        return r0
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r2) {
                        r0 = this;
                        kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.C00471) r1
                        kotlin.Unit r2 = kotlin.Unit.INSTANCE
                        java.lang.Object r1 = r1.invokeSuspend(r2)
                        return r1
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r2) {
                        r0 = this;
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        java.lang.Object r1 = r0.invoke2(r1, r2)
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
                        goto L2c
                    Lf:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L17:
                        kotlin.ResultKt.throwOnFailure(r5)
                        java.lang.Object r5 = r4.L$0
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                        androidx.compose.ui.input.pointer.PointerEventPass r1 = r4.$pass
                        r3 = r4
                        kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                        r4.label = r2
                        java.lang.Object r5 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(r5, r1, r3)
                        if (r5 != r0) goto L2c
                        return r0
                    L2c:
                        return r5
                }
            }

            /* compiled from: BasicTooltip.android.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2", f = "BasicTooltip.android.kt", i = {}, l = {185, 187, 187}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2  reason: invalid class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> $isLongPressedFlow;
                final /* synthetic */ androidx.compose.material3.TooltipState $state;
                java.lang.Object L$0;
                int label;

                /* compiled from: BasicTooltip.android.kt */
                @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "isLongPressed", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
                @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1", f = "BasicTooltip.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1  reason: invalid class name and collision with other inner class name */
                /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
                static final class C00481 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                    final /* synthetic */ androidx.compose.material3.TooltipState $state;
                    /* synthetic */ boolean Z$0;
                    int label;

                    C00481(androidx.compose.material3.TooltipState r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.AnonymousClass2.C00481> r2) {
                            r0 = this;
                            r0.$state = r1
                            r1 = 2
                            r0.<init>(r1, r2)
                            return
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                            r2 = this;
                            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1
                            androidx.compose.material3.TooltipState r1 = r2.$state
                            r0.<init>(r1, r4)
                            java.lang.Boolean r3 = (java.lang.Boolean) r3
                            boolean r3 = r3.booleanValue()
                            r0.Z$0 = r3
                            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                            return r0
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                            r0 = this;
                            java.lang.Boolean r1 = (java.lang.Boolean) r1
                            boolean r1 = r1.booleanValue()
                            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                            java.lang.Object r1 = r0.invoke(r1, r2)
                            return r1
                    }

                    public final java.lang.Object invoke(boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                            r0 = this;
                            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.AnonymousClass2.C00481) r1
                            kotlin.Unit r2 = kotlin.Unit.INSTANCE
                            java.lang.Object r1 = r1.invokeSuspend(r2)
                            return r1
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r0 = r1.label
                            if (r0 != 0) goto L16
                            kotlin.ResultKt.throwOnFailure(r2)
                            boolean r2 = r1.Z$0
                            if (r2 != 0) goto L13
                            androidx.compose.material3.TooltipState r2 = r1.$state
                            r2.dismiss()
                        L13:
                            kotlin.Unit r2 = kotlin.Unit.INSTANCE
                            return r2
                        L16:
                            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r2.<init>(r0)
                            throw r2
                    }
                }

                AnonymousClass2(kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1, androidx.compose.material3.TooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.AnonymousClass2> r3) {
                        r0 = this;
                        r0.$isLongPressedFlow = r1
                        r0.$state = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2 r3 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2
                        kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r0 = r2.$isLongPressedFlow
                        androidx.compose.material3.TooltipState r1 = r2.$state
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
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461.AnonymousClass2) r1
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
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L2c
                        if (r1 == r5) goto L26
                        if (r1 == r4) goto L22
                        if (r1 == r3) goto L1a
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r0)
                        throw r8
                    L1a:
                        java.lang.Object r0 = r7.L$0
                        java.lang.Throwable r0 = (java.lang.Throwable) r0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L80
                    L22:
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L61
                    L26:
                        kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2a
                        goto L48
                    L2a:
                        r8 = move-exception
                        goto L64
                    L2c:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r8 = r7.$isLongPressedFlow     // Catch: java.lang.Throwable -> L2a
                        java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Throwable -> L2a
                        r8.tryEmit(r1)     // Catch: java.lang.Throwable -> L2a
                        androidx.compose.material3.TooltipState r8 = r7.$state     // Catch: java.lang.Throwable -> L2a
                        androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.PreventUserInput     // Catch: java.lang.Throwable -> L2a
                        r6 = r7
                        kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L2a
                        r7.label = r5     // Catch: java.lang.Throwable -> L2a
                        java.lang.Object r8 = r8.show(r1, r6)     // Catch: java.lang.Throwable -> L2a
                        if (r8 != r0) goto L48
                        return r0
                    L48:
                        kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r8 = r7.$isLongPressedFlow
                        kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1 r1 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1
                        androidx.compose.material3.TooltipState r3 = r7.$state
                        r1.<init>(r3, r2)
                        kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                        r2 = r7
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r7.label = r4
                        java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r8, r1, r2)
                        if (r8 != r0) goto L61
                        return r0
                    L61:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    L64:
                        kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1 = r7.$isLongPressedFlow
                        kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
                        androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1 r4 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1
                        androidx.compose.material3.TooltipState r5 = r7.$state
                        r4.<init>(r5, r2)
                        kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                        r2 = r7
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r7.L$0 = r8
                        r7.label = r3
                        java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.collectLatest(r1, r4, r2)
                        if (r1 != r0) goto L7f
                        return r0
                    L7f:
                        r0 = r8
                    L80:
                        throw r0
                }
            }

            C00461(kotlinx.coroutines.CoroutineScope r1, androidx.compose.material3.TooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461> r3) {
                    r0 = this;
                    r0.$$this$coroutineScope = r1
                    r0.$state = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1
                    kotlinx.coroutines.CoroutineScope r1 = r3.$$this$coroutineScope
                    androidx.compose.material3.TooltipState r2 = r3.$state
                    r0.<init>(r1, r2, r5)
                    r0.L$0 = r4
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    return r0
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00461) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r1 = r0.invoke2(r1, r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                    r20 = this;
                    r1 = r20
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    r6 = 0
                    r7 = 0
                    if (r2 == 0) goto L5d
                    if (r2 == r5) goto L48
                    if (r2 == r4) goto L2c
                    if (r2 != r3) goto L24
                    java.lang.Object r0 = r1.L$0
                    r2 = r0
                    kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
                    kotlin.ResultKt.throwOnFailure(r21)     // Catch: java.lang.Throwable -> L21
                    r3 = r21
                    goto L105
                L21:
                    r0 = move-exception
                    goto L116
                L24:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r2)
                    throw r0
                L2c:
                    java.lang.Object r2 = r1.L$2
                    androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
                    java.lang.Object r4 = r1.L$1
                    kotlinx.coroutines.flow.MutableStateFlow r4 = (kotlinx.coroutines.flow.MutableStateFlow) r4
                    java.lang.Object r5 = r1.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                    kotlin.ResultKt.throwOnFailure(r21)     // Catch: java.lang.Throwable -> L3d androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L41
                    goto Ld1
                L3d:
                    r0 = move-exception
                    r2 = r4
                    goto L116
                L41:
                    r19 = r4
                    r4 = r2
                    r2 = r19
                    goto Ldf
                L48:
                    long r8 = r1.J$0
                    java.lang.Object r2 = r1.L$2
                    androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
                    java.lang.Object r5 = r1.L$1
                    kotlinx.coroutines.flow.MutableStateFlow r5 = (kotlinx.coroutines.flow.MutableStateFlow) r5
                    java.lang.Object r10 = r1.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
                    kotlin.ResultKt.throwOnFailure(r21)
                    r14 = r5
                    r5 = r21
                    goto L99
                L5d:
                    kotlin.ResultKt.throwOnFailure(r21)
                    java.lang.Object r2 = r1.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                    java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                    kotlinx.coroutines.flow.MutableStateFlow r14 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(r8)
                    androidx.compose.ui.platform.ViewConfiguration r8 = r2.getViewConfiguration()
                    long r12 = r8.getLongPressTimeoutMillis()
                    androidx.compose.ui.input.pointer.PointerEventPass r15 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r11 = r1
                    kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
                    r1.L$0 = r2
                    r1.L$1 = r14
                    r1.L$2 = r15
                    r1.J$0 = r12
                    r1.label = r5
                    r9 = 0
                    r5 = 1
                    r16 = 0
                    r8 = r2
                    r10 = r15
                    r17 = r12
                    r12 = r5
                    r13 = r16
                    java.lang.Object r5 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r8, r9, r10, r11, r12, r13)
                    if (r5 != r0) goto L95
                    return r0
                L95:
                    r10 = r2
                    r2 = r15
                    r8 = r17
                L99:
                    androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
                    int r5 = r5.m5049getTypeT8wyACA()
                    androidx.compose.ui.input.pointer.PointerType$Companion r11 = androidx.compose.ui.input.pointer.PointerType.Companion
                    int r11 = r11.m5125getTouchT8wyACA()
                    boolean r11 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r5, r11)
                    if (r11 != 0) goto Lb7
                    androidx.compose.ui.input.pointer.PointerType$Companion r11 = androidx.compose.ui.input.pointer.PointerType.Companion
                    int r11 = r11.m5124getStylusT8wyACA()
                    boolean r5 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r5, r11)
                    if (r5 == 0) goto L113
                Lb7:
                    androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1 r5 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r5.<init>(r2, r6)     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r11 = r1
                    kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r1.L$0 = r10     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r1.L$1 = r14     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r1.L$2 = r2     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    r1.label = r4     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    java.lang.Object r2 = r10.withTimeout(r8, r5, r11)     // Catch: java.lang.Throwable -> Ld9 androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Ldc
                    if (r2 != r0) goto Ld0
                    return r0
                Ld0:
                    r4 = r14
                Ld1:
                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                    r4.tryEmit(r0)
                    goto L113
                Ld9:
                    r0 = move-exception
                    r2 = r14
                    goto L116
                Ldc:
                    r4 = r2
                    r5 = r10
                    r2 = r14
                Ldf:
                    kotlinx.coroutines.CoroutineScope r8 = r1.$$this$coroutineScope     // Catch: java.lang.Throwable -> L21
                    kotlinx.coroutines.CoroutineStart r10 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED     // Catch: java.lang.Throwable -> L21
                    androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2 r9 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2     // Catch: java.lang.Throwable -> L21
                    androidx.compose.material3.TooltipState r11 = r1.$state     // Catch: java.lang.Throwable -> L21
                    r9.<init>(r2, r11, r6)     // Catch: java.lang.Throwable -> L21
                    r11 = r9
                    kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11     // Catch: java.lang.Throwable -> L21
                    r12 = 1
                    r13 = 0
                    r9 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L21
                    r8 = r1
                    kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: java.lang.Throwable -> L21
                    r1.L$0 = r2     // Catch: java.lang.Throwable -> L21
                    r1.L$1 = r6     // Catch: java.lang.Throwable -> L21
                    r1.L$2 = r6     // Catch: java.lang.Throwable -> L21
                    r1.label = r3     // Catch: java.lang.Throwable -> L21
                    java.lang.Object r3 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(r5, r4, r8)     // Catch: java.lang.Throwable -> L21
                    if (r3 != r0) goto L105
                    return r0
                L105:
                    androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3     // Catch: java.lang.Throwable -> L21
                    if (r3 == 0) goto L10c
                    r3.consume()     // Catch: java.lang.Throwable -> L21
                L10c:
                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                    r2.tryEmit(r0)
                L113:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L116:
                    java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                    r2.tryEmit(r3)
                    throw r0
            }
        }

        AnonymousClass1(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.material3.TooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1> r3) {
                r0 = this;
                r0.$$this$pointerInput = r1
                r0.$state = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r3.$$this$pointerInput
                androidx.compose.material3.TooltipState r2 = r3.$state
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
                androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r7)
                goto L36
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r6.$$this$pointerInput
                androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1 r3 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1
                androidx.compose.material3.TooltipState r4 = r6.$state
                r5 = 0
                r3.<init>(r7, r4, r5)
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r2
                java.lang.Object r7 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r1, r3, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
        }
    }

    BasicTooltip_androidKt$handleGestures$1(androidx.compose.material3.TooltipState r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1> r2) {
            r0 = this;
            r0.$state = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1
            androidx.compose.material3.TooltipState r1 = r2.$state
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1 r1 = (androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.ui.input.pointer.PointerInputScope r1 = (androidx.compose.ui.input.pointer.PointerInputScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r6 = (androidx.compose.ui.input.pointer.PointerInputScope) r6
            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1 r1 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1
            androidx.compose.material3.TooltipState r3 = r5.$state
            r4 = 0
            r1.<init>(r6, r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r6)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
