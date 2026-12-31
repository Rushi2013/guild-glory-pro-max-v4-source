package androidx.compose.foundation.text.input.internal;
/* compiled from: AndroidTextInputSession.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<?>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.text.input.internal.ComposeInputMethodManager $composeImm;
    final /* synthetic */ androidx.compose.ui.text.input.ImeOptions $imeOptions;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TextLayoutState $layoutState;
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> $onImeAction;
    final /* synthetic */ androidx.compose.foundation.content.internal.ReceiveContentConfiguration $receiveContentConfiguration;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState $state;
    final /* synthetic */ kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> $stylusHandwritingTrigger;
    final /* synthetic */ androidx.compose.ui.platform.PlatformTextInputSession $this_platformSpecificTextInputSession;
    final /* synthetic */ androidx.compose.ui.platform.ViewConfiguration $viewConfiguration;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: AndroidTextInputSession.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.text.input.internal.ComposeInputMethodManager $composeImm;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState $state;
        int label;

        /* renamed from: $r8$lambda$WK59DMA0-F7t5oWVA373yBMEUzg  reason: not valid java name */
        public static /* synthetic */ void m1135$r8$lambda$WK59DMA0F7t5oWVA373yBMEUzg(androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.TextFieldCharSequence r2, boolean r3) {
                invokeSuspend$lambda$0(r0, r1, r2, r3)
                return
        }

        AnonymousClass1(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3.AnonymousClass1> r3) {
                r0 = this;
                r0.$state = r1
                r0.$composeImm = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        private static final void invokeSuspend$lambda$0(androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r6, androidx.compose.foundation.text.input.TextFieldCharSequence r7, androidx.compose.foundation.text.input.TextFieldCharSequence r8, boolean r9) {
                long r0 = r7.m1108getSelectiond9O1mEE()
                long r2 = r8.m1108getSelectiond9O1mEE()
                androidx.compose.ui.text.TextRange r4 = r7.m1107getCompositionMzsxiRA()
                androidx.compose.ui.text.TextRange r5 = r8.m1107getCompositionMzsxiRA()
                if (r9 == 0) goto L24
                androidx.compose.ui.text.TextRange r9 = r7.m1107getCompositionMzsxiRA()
                if (r9 == 0) goto L24
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                boolean r7 = r7.contentEquals(r8)
                if (r7 != 0) goto L24
                r6.restartInput()
                goto L52
            L24:
                boolean r7 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r0, r2)
                if (r7 == 0) goto L30
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                if (r7 != 0) goto L52
            L30:
                int r7 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
                int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
                r9 = -1
                if (r5 == 0) goto L44
                long r0 = r5.m5788unboximpl()
                int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
                goto L45
            L44:
                r0 = r9
            L45:
                if (r5 == 0) goto L4f
                long r1 = r5.m5788unboximpl()
                int r9 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            L4f:
                r6.updateSelection(r7, r8, r0, r9)
            L52:
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1 r3 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.$state
                androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r1 = r2.$composeImm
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
                androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1 r1 = (androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3.AnonymousClass1) r1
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
                if (r1 == r2) goto L13
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L13:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2f
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r4.$state
                androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r1 = r4.$composeImm
                androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0
                r3.<init>(r1)
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r2
                java.lang.Object r5 = r5.collectImeNotifications(r3, r1)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
        }
    }

    public static /* synthetic */ android.view.inputmethod.InputConnection $r8$lambda$gcgUzQwkiW0pGIBlwAQeuAo7Ibs(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0, androidx.compose.ui.text.input.ImeOptions r1, androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r3, kotlin.jvm.functions.Function1 r4, androidx.compose.foundation.text.input.internal.CursorAnchorInfoController r5, androidx.compose.foundation.text.input.internal.TextLayoutState r6, androidx.compose.ui.platform.ViewConfiguration r7, android.view.inputmethod.EditorInfo r8) {
            android.view.inputmethod.InputConnection r0 = invokeSuspend$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3(kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r1, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.foundation.text.input.internal.TextLayoutState r3, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r4, androidx.compose.ui.platform.PlatformTextInputSession r5, androidx.compose.ui.text.input.ImeOptions r6, androidx.compose.foundation.content.internal.ReceiveContentConfiguration r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r8, androidx.compose.ui.platform.ViewConfiguration r9, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3> r10) {
            r0 = this;
            r0.$stylusHandwritingTrigger = r1
            r0.$state = r2
            r0.$layoutState = r3
            r0.$composeImm = r4
            r0.$this_platformSpecificTextInputSession = r5
            r0.$imeOptions = r6
            r0.$receiveContentConfiguration = r7
            r0.$onImeAction = r8
            r0.$viewConfiguration = r9
            r1 = 2
            r0.<init>(r1, r10)
            return
    }

    private static final android.view.inputmethod.InputConnection invokeSuspend$lambda$2(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11, androidx.compose.ui.text.input.ImeOptions r12, androidx.compose.foundation.content.internal.ReceiveContentConfiguration r13, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r14, kotlin.jvm.functions.Function1 r15, androidx.compose.foundation.text.input.internal.CursorAnchorInfoController r16, androidx.compose.foundation.text.input.internal.TextLayoutState r17, androidx.compose.ui.platform.ViewConfiguration r18, android.view.inputmethod.EditorInfo r19) {
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$1 r0 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$1
            r9 = r11
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r10 = 0
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.logDebug$default(r10, r0, r1, r10)
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1 r0 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1
            r1 = r0
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r13
            r6 = r16
            r7 = r17
            r8 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r11.getVisualText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r11.getVisualText()
            long r2 = r2.m1108getSelectiond9O1mEE()
            if (r13 == 0) goto L31
            java.lang.String[] r10 = androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.access$getALL_MIME_TYPES$p()
        L31:
            r13 = r19
            r14 = r1
            r15 = r2
            r17 = r12
            r18 = r10
            androidx.compose.foundation.text.input.internal.EditorInfo_androidKt.m1145updatepLxbY9I(r13, r14, r15, r17, r18)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection r1 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = (androidx.compose.foundation.text.input.internal.TextInputSession) r0
            r2 = r19
            r1.<init>(r0, r2)
            android.view.inputmethod.InputConnection r1 = (android.view.inputmethod.InputConnection) r1
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r13, kotlin.coroutines.Continuation<?> r14) {
            r12 = this;
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3 r11 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r1 = r12.$stylusHandwritingTrigger
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r12.$state
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r12.$layoutState
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r4 = r12.$composeImm
            androidx.compose.ui.platform.PlatformTextInputSession r5 = r12.$this_platformSpecificTextInputSession
            androidx.compose.ui.text.input.ImeOptions r6 = r12.$imeOptions
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r7 = r12.$receiveContentConfiguration
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r8 = r12.$onImeAction
            androidx.compose.ui.platform.ViewConfiguration r9 = r12.$viewConfiguration
            r0 = r11
            r10 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.L$0 = r13
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            return r11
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
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3 r1 = (androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            r19 = this;
            r0 = r19
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L19
            if (r2 == r3) goto L15
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L15:
            kotlin.ResultKt.throwOnFailure(r20)
            goto L7f
        L19:
            kotlin.ResultKt.throwOnFailure(r20)
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlinx.coroutines.CoroutineStart r6 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1 r4 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r0.$state
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r7 = r0.$composeImm
            r10 = 0
            r4.<init>(r5, r7, r10)
            r7 = r4
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 1
            r9 = 0
            r5 = 0
            r4 = r2
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r4 = r0.$stylusHandwritingTrigger
            if (r4 == 0) goto L4c
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r5 = r0.$composeImm
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1 r6 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1
            r6.<init>(r4, r5, r10)
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r2
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
        L4c:
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoController r4 = new androidx.compose.foundation.text.input.internal.CursorAnchorInfoController
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r0.$state
            androidx.compose.foundation.text.input.internal.TextLayoutState r6 = r0.$layoutState
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r7 = r0.$composeImm
            r4.<init>(r5, r6, r7, r2)
            androidx.compose.ui.platform.PlatformTextInputSession r2 = r0.$this_platformSpecificTextInputSession
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11 = r0.$state
            androidx.compose.ui.text.input.ImeOptions r12 = r0.$imeOptions
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r13 = r0.$receiveContentConfiguration
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r14 = r0.$composeImm
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r15 = r0.$onImeAction
            androidx.compose.foundation.text.input.internal.TextLayoutState r5 = r0.$layoutState
            androidx.compose.ui.platform.ViewConfiguration r6 = r0.$viewConfiguration
            androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$$ExternalSyntheticLambda0 r7 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$$ExternalSyntheticLambda0
            r10 = r7
            r16 = r4
            r17 = r5
            r18 = r6
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            r4 = r0
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r0.label = r3
            java.lang.Object r2 = r2.startInputMethod(r7, r4)
            if (r2 != r1) goto L7f
            return r1
        L7f:
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }
}
