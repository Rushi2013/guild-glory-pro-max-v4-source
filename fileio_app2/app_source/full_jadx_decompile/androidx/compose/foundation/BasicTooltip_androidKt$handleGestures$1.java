package androidx.compose.foundation;
/* compiled from: BasicTooltip.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTooltip_androidKt$handleGestures$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.BasicTooltipState $state;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: BasicTooltip.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1", f = "BasicTooltip.android.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
        final /* synthetic */ androidx.compose.foundation.BasicTooltipState $state;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* compiled from: BasicTooltip.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1", f = "BasicTooltip.android.kt", i = {0, 0, 0, 1, 1}, l = {158, 164, 172}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "pass", "longPressTimeout", "$this$awaitEachGesture", "pass"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1"})
        /* renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00031 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ androidx.compose.foundation.BasicTooltipState $state;
            long J$0;
            private /* synthetic */ java.lang.Object L$0;
            java.lang.Object L$1;
            int label;

            /* compiled from: BasicTooltip.android.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class C00041 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
                final /* synthetic */ androidx.compose.ui.input.pointer.PointerEventPass $pass;
                private /* synthetic */ java.lang.Object L$0;
                int label;

                C00041(androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031.C00041> r2) {
                        r0 = this;
                        r0.$pass = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1 r0 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1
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
                        androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1 r1 = (androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031.C00041) r1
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
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2", f = "BasicTooltip.android.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2  reason: invalid class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.BasicTooltipState $state;
                int label;

                AnonymousClass2(androidx.compose.foundation.BasicTooltipState r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031.AnonymousClass2> r2) {
                        r0 = this;
                        r0.$state = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2 r2 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2
                        androidx.compose.foundation.BasicTooltipState r0 = r1.$state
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
                        androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2 r1 = (androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031.AnonymousClass2) r1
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
                        goto L2a
                    Lf:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L17:
                        kotlin.ResultKt.throwOnFailure(r5)
                        androidx.compose.foundation.BasicTooltipState r5 = r4.$state
                        androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput
                        r3 = r4
                        kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                        r4.label = r2
                        java.lang.Object r5 = r5.show(r1, r3)
                        if (r5 != r0) goto L2a
                        return r0
                    L2a:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                }
            }

            C00031(kotlinx.coroutines.CoroutineScope r1, androidx.compose.foundation.BasicTooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031> r3) {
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
                    androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1 r0 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1
                    kotlinx.coroutines.CoroutineScope r1 = r3.$$this$coroutineScope
                    androidx.compose.foundation.BasicTooltipState r2 = r3.$state
                    r0.<init>(r1, r2, r5)
                    r0.L$0 = r4
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    return r0
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1 r1 = (androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00031) r1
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
            public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                    r16 = this;
                    r0 = r16
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    r6 = 0
                    if (r2 == 0) goto L42
                    if (r2 == r5) goto L30
                    if (r2 == r4) goto L23
                    if (r2 != r3) goto L1b
                    kotlin.ResultKt.throwOnFailure(r17)
                    r2 = r17
                    goto Lc5
                L1b:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L23:
                    java.lang.Object r2 = r0.L$1
                    androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
                    java.lang.Object r4 = r0.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r4
                    kotlin.ResultKt.throwOnFailure(r17)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La2
                    goto Lde
                L30:
                    long r7 = r0.J$0
                    java.lang.Object r2 = r0.L$1
                    androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
                    java.lang.Object r5 = r0.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                    kotlin.ResultKt.throwOnFailure(r17)
                    r13 = r7
                    r7 = r5
                    r5 = r17
                    goto L6c
                L42:
                    kotlin.ResultKt.throwOnFailure(r17)
                    java.lang.Object r2 = r0.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                    androidx.compose.ui.platform.ViewConfiguration r7 = r2.getViewConfiguration()
                    long r13 = r7.getLongPressTimeoutMillis()
                    androidx.compose.ui.input.pointer.PointerEventPass r15 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r10 = r0
                    kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                    r0.L$0 = r2
                    r0.L$1 = r15
                    r0.J$0 = r13
                    r0.label = r5
                    r8 = 0
                    r11 = 1
                    r12 = 0
                    r7 = r2
                    r9 = r15
                    java.lang.Object r5 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r7, r8, r9, r10, r11, r12)
                    if (r5 != r1) goto L6a
                    return r1
                L6a:
                    r7 = r2
                    r2 = r15
                L6c:
                    androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
                    int r5 = r5.m5049getTypeT8wyACA()
                    androidx.compose.ui.input.pointer.PointerType$Companion r8 = androidx.compose.ui.input.pointer.PointerType.Companion
                    int r8 = r8.m5125getTouchT8wyACA()
                    boolean r8 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r5, r8)
                    if (r8 != 0) goto L8a
                    androidx.compose.ui.input.pointer.PointerType$Companion r8 = androidx.compose.ui.input.pointer.PointerType.Companion
                    int r8 = r8.m5124getStylusT8wyACA()
                    boolean r5 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r5, r8)
                    if (r5 == 0) goto Lde
                L8a:
                    androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1 r5 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    r5.<init>(r2, r6)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    r8 = r0
                    kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    r0.L$0 = r7     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    r0.L$1 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    r0.label = r4     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    java.lang.Object r2 = r7.withTimeout(r13, r5, r8)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> La1
                    if (r2 != r1) goto Lde
                    return r1
                La1:
                    r4 = r7
                La2:
                    kotlinx.coroutines.CoroutineScope r7 = r0.$$this$coroutineScope
                    androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2 r5 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2
                    androidx.compose.foundation.BasicTooltipState r8 = r0.$state
                    r5.<init>(r8, r6)
                    r10 = r5
                    kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
                    r11 = 3
                    r12 = 0
                    r8 = 0
                    r9 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
                    r5 = r0
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r0.L$0 = r6
                    r0.L$1 = r6
                    r0.label = r3
                    java.lang.Object r2 = r4.awaitPointerEvent(r2, r5)
                    if (r2 != r1) goto Lc5
                    return r1
                Lc5:
                    androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
                    java.util.List r1 = r2.getChanges()
                    int r2 = r1.size()
                    r3 = 0
                Ld0:
                    if (r3 >= r2) goto Lde
                    java.lang.Object r4 = r1.get(r3)
                    androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
                    r4.consume()
                    int r3 = r3 + 1
                    goto Ld0
                Lde:
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE
                    return r1
            }
        }

        AnonymousClass1(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.foundation.BasicTooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1> r3) {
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
                androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1 r0 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r3.$$this$pointerInput
                androidx.compose.foundation.BasicTooltipState r2 = r3.$state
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
                androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1 r1 = (androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1) r1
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
                androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1 r3 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1
                androidx.compose.foundation.BasicTooltipState r4 = r6.$state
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

    BasicTooltip_androidKt$handleGestures$1(androidx.compose.foundation.BasicTooltipState r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1> r2) {
            r0 = this;
            r0.$state = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1 r0 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1
            androidx.compose.foundation.BasicTooltipState r1 = r2.$state
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1 r1 = (androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1) r1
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
            androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1 r1 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1
            androidx.compose.foundation.BasicTooltipState r3 = r5.$state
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
