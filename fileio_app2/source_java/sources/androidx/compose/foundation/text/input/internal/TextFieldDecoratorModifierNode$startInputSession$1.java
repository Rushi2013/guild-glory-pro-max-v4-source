package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldDecoratorModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {707}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldDecoratorModifierNode$startInputSession$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.content.internal.ReceiveContentConfiguration $receiveContentConfiguration;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode this$0;

    /* compiled from: TextFieldDecoratorModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSessionScope, kotlin.coroutines.Continuation<?>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.content.internal.ReceiveContentConfiguration $receiveContentConfiguration;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode this$0;

        /* compiled from: TextFieldDecoratorModifier.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        /* synthetic */ class C00261 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> {
            C00261(java.lang.Object r8) {
                    r7 = this;
                    java.lang.Class<androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode> r3 = androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.class
                    java.lang.String r5 = "onImeActionPerformed-KlQnJC8(I)V"
                    r6 = 0
                    r1 = 1
                    java.lang.String r4 = "onImeActionPerformed"
                    r0 = r7
                    r2 = r8
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    return
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.text.input.ImeAction r1) {
                    r0 = this;
                    androidx.compose.ui.text.input.ImeAction r1 = (androidx.compose.ui.text.input.ImeAction) r1
                    int r1 = r1.m5952unboximpl()
                    r0.m1203invokeKlQnJC8(r1)
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE
                    return r1
            }

            /* renamed from: invoke-KlQnJC8  reason: not valid java name */
            public final void m1203invokeKlQnJC8(int r2) {
                    r1 = this;
                    java.lang.Object r0 = r1.receiver
                    androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode) r0
                    androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.m1200access$onImeActionPerformedKlQnJC8(r0, r2)
                    return
            }
        }

        AnonymousClass1(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1, androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$receiveContentConfiguration = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = r3.this$0
                androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2 = r3.$receiveContentConfiguration
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.ui.platform.PlatformTextInputSessionScope r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1 r1 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.platform.PlatformTextInputSessionScope r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.compose.ui.platform.PlatformTextInputSessionScope r1 = (androidx.compose.ui.platform.PlatformTextInputSessionScope) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 == r2) goto L13
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L13:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L6c
            L17:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                androidx.compose.ui.platform.PlatformTextInputSessionScope r13 = (androidx.compose.ui.platform.PlatformTextInputSessionScope) r13
                r3 = r13
                androidx.compose.ui.platform.PlatformTextInputSession r3 = (androidx.compose.ui.platform.PlatformTextInputSession) r3
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r13 = r12.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = r13.getTextFieldState()
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r13 = r12.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r5 = r13.getTextLayoutState()
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r13 = r12.this$0
                androidx.compose.foundation.text.KeyboardOptions r13 = r13.getKeyboardOptions()
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = r12.this$0
                boolean r1 = r1.getSingleLine()
                androidx.compose.ui.text.input.ImeOptions r6 = r13.toImeOptions$foundation_release(r1)
                androidx.compose.foundation.content.internal.ReceiveContentConfiguration r7 = r12.$receiveContentConfiguration
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1$1 r13 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1$1
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = r12.this$0
                r13.<init>(r1)
                r8 = r13
                kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r13 = r12.this$0
                kotlinx.coroutines.flow.MutableSharedFlow r9 = androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.access$getStylusHandwritingTrigger(r13)
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r13 = r12.this$0
                androidx.compose.ui.node.CompositionLocalConsumerModifierNode r13 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r13
                androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()
                androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
                java.lang.Object r13 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r13, r1)
                r10 = r13
                androidx.compose.ui.platform.ViewConfiguration r10 = (androidx.compose.ui.platform.ViewConfiguration) r10
                r11 = r12
                kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
                r12.label = r2
                java.lang.Object r13 = androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L6c
                return r0
            L6c:
                kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
                r13.<init>()
                throw r13
        }
    }

    TextFieldDecoratorModifierNode$startInputSession$1(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1, androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$receiveContentConfiguration = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1 r3 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0 = r2.this$0
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r1 = r2.$receiveContentConfiguration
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
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1 r1 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1) r1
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
            if (r1 == r2) goto L13
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L13:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L36
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r7 = r6.this$0
            androidx.compose.ui.platform.PlatformTextInputModifierNode r7 = (androidx.compose.ui.platform.PlatformTextInputModifierNode) r7
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r3 = r6.this$0
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r4 = r6.$receiveContentConfiguration
            r5 = 0
            r1.<init>(r3, r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r7 = androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.establishTextInputSession(r7, r1, r3)
            if (r7 != r0) goto L36
            return r0
        L36:
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
    }
}
