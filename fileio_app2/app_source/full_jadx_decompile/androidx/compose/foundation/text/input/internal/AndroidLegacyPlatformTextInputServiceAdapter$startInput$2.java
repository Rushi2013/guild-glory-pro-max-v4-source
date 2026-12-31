package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/platform/PlatformTextInputSession;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSession, kotlin.coroutines.Continuation<?>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> $initializeRequest;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode $node;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter this$0;

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<?>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.platform.PlatformTextInputSession $$this$launchTextInputSession;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> $initializeRequest;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode $node;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter this$0;

        /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {137, 138}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00241 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.text.input.internal.InputMethodManager $inputMethodManager;
            int label;
            final /* synthetic */ androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter this$0;



            C00241(androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r1, androidx.compose.foundation.text.input.internal.InputMethodManager r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2.AnonymousClass1.C00241> r3) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.$inputMethodManager = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1 r3 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r0 = r2.this$0
                    androidx.compose.foundation.text.input.internal.InputMethodManager r1 = r2.$inputMethodManager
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
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1 r1 = (androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2.AnonymousClass1.C00241) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 == r2) goto L16
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L16:
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L4e
                L1a:
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L31
                L1e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$1 r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2.AnonymousClass1.C00241.C00251.INSTANCE
                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                    r1 = r4
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r4.label = r3
                    java.lang.Object r5 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis(r5, r1)
                    if (r5 != r0) goto L31
                    return r0
                L31:
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r5 = r4.this$0
                    kotlinx.coroutines.flow.MutableSharedFlow r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.access$getStylusHandwritingTrigger(r5)
                    if (r5 == 0) goto L54
                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$2 r1 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$2
                    androidx.compose.foundation.text.input.internal.InputMethodManager r3 = r4.$inputMethodManager
                    r1.<init>(r3)
                    kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                    r3 = r4
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    r4.label = r2
                    java.lang.Object r5 = r5.collect(r1, r3)
                    if (r5 != r0) goto L4e
                    return r0
                L4e:
                    kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                    r5.<init>()
                    throw r5
                L54:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
            }
        }

        AnonymousClass1(androidx.compose.ui.platform.PlatformTextInputSession r1, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r2, androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r3, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2.AnonymousClass1> r5) {
                r0 = this;
                r0.$$this$launchTextInputSession = r1
                r0.$initializeRequest = r2
                r0.this$0 = r3
                r0.$node = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1 r6 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1
                androidx.compose.ui.platform.PlatformTextInputSession r1 = r7.$$this$launchTextInputSession
                kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r2 = r7.$initializeRequest
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r3 = r7.this$0
                androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r4 = r7.$node
                r0 = r6
                r5 = r9
                r0.<init>(r1, r2, r3, r4, r5)
                r6.L$0 = r8
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                return r6
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1 r1 = (androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L14
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L14:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L18
                goto L79
            L18:
                r11 = move-exception
                goto L7f
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                r4 = r11
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                kotlin.jvm.functions.Function1 r11 = androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.getInputMethodManagerFactory()
                androidx.compose.ui.platform.PlatformTextInputSession r1 = r10.$$this$launchTextInputSession
                android.view.View r1 = r1.getView()
                java.lang.Object r11 = r11.invoke(r1)
                androidx.compose.foundation.text.input.internal.InputMethodManager r11 = (androidx.compose.foundation.text.input.internal.InputMethodManager) r11
                androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r1 = new androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest
                androidx.compose.ui.platform.PlatformTextInputSession r5 = r10.$$this$launchTextInputSession
                android.view.View r5 = r5.getView()
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 r6 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1
                androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r7 = r10.$node
                r6.<init>(r7)
                kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                r1.<init>(r5, r6, r11)
                boolean r5 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
                if (r5 == 0) goto L5d
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1 r5 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r6 = r10.this$0
                r5.<init>(r6, r11, r2)
                r7 = r5
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            L5d:
                kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r11 = r10.$initializeRequest
                if (r11 == 0) goto L64
                r11.invoke(r1)
            L64:
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r11 = r10.this$0
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.access$setCurrentRequest$p(r11, r1)
                androidx.compose.ui.platform.PlatformTextInputSession r11 = r10.$$this$launchTextInputSession     // Catch: java.lang.Throwable -> L18
                androidx.compose.ui.platform.PlatformTextInputMethodRequest r1 = (androidx.compose.ui.platform.PlatformTextInputMethodRequest) r1     // Catch: java.lang.Throwable -> L18
                r4 = r10
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L18
                r10.label = r3     // Catch: java.lang.Throwable -> L18
                java.lang.Object r11 = r11.startInputMethod(r1, r4)     // Catch: java.lang.Throwable -> L18
                if (r11 != r0) goto L79
                return r0
            L79:
                kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L18
                r11.<init>()     // Catch: java.lang.Throwable -> L18
                throw r11     // Catch: java.lang.Throwable -> L18
            L7f:
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r0 = r10.this$0
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.access$setCurrentRequest$p(r0, r2)
                throw r11
        }
    }

    AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r1, androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r2, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2> r4) {
            r0 = this;
            r0.$initializeRequest = r1
            r0.this$0 = r2
            r0.$node = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 r0 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r1 = r4.$initializeRequest
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r2 = r4.this$0
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r3 = r4.$node
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.platform.PlatformTextInputSession r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 r1 = (androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.platform.PlatformTextInputSession r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.compose.ui.platform.PlatformTextInputSession r1 = (androidx.compose.ui.platform.PlatformTextInputSession) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 == r2) goto L13
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L13:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3a
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            r4 = r10
            androidx.compose.ui.platform.PlatformTextInputSession r4 = (androidx.compose.ui.platform.PlatformTextInputSession) r4
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1 r10 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r5 = r9.$initializeRequest
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r6 = r9.this$0
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r7 = r9.$node
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r9.label = r2
            java.lang.Object r10 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r10, r1)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            kotlin.KotlinNothingValueException r10 = new kotlin.KotlinNothingValueException
            r10.<init>()
            throw r10
    }
}
