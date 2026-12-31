package androidx.compose.foundation.text;
/* compiled from: TextFieldPressGestureFilter.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
    final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>> $onTapState;
    final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> $pressedInteraction;
    final /* synthetic */ kotlinx.coroutines.CoroutineScope $scope;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: TextFieldPressGestureFilter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
        final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> $pressedInteraction;
        final /* synthetic */ kotlinx.coroutines.CoroutineScope $scope;
        /* synthetic */ long J$0;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* compiled from: TextFieldPressGestureFilter.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", i = {1}, l = {60, 64}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"})
        /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00231 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
            final /* synthetic */ long $it;
            final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> $pressedInteraction;
            java.lang.Object L$0;
            int label;

            C00231(androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> r1, long r2, androidx.compose.foundation.interaction.MutableInteractionSource r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1.C00231> r5) {
                    r0 = this;
                    r0.$pressedInteraction = r1
                    r0.$it = r2
                    r0.$interactionSource = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1 r7 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r1 = r6.$pressedInteraction
                    long r2 = r6.$it
                    androidx.compose.foundation.interaction.MutableInteractionSource r4 = r6.$interactionSource
                    r0 = r7
                    r5 = r8
                    r0.<init>(r1, r2, r4, r5)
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
                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1 r1 = (androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1.C00231) r1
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
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L27
                    if (r1 == r4) goto L1f
                    if (r1 != r3) goto L17
                    java.lang.Object r0 = r7.L$0
                    androidx.compose.foundation.interaction.PressInteraction$Press r0 = (androidx.compose.foundation.interaction.PressInteraction.Press) r0
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L6e
                L17:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L1f:
                    java.lang.Object r1 = r7.L$0
                    androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L4d
                L27:
                    kotlin.ResultKt.throwOnFailure(r8)
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r8 = r7.$pressedInteraction
                    java.lang.Object r8 = r8.getValue()
                    androidx.compose.foundation.interaction.PressInteraction$Press r8 = (androidx.compose.foundation.interaction.PressInteraction.Press) r8
                    if (r8 == 0) goto L51
                    androidx.compose.foundation.interaction.MutableInteractionSource r1 = r7.$interactionSource
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r5 = r7.$pressedInteraction
                    androidx.compose.foundation.interaction.PressInteraction$Cancel r6 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
                    r6.<init>(r8)
                    if (r1 == 0) goto L4e
                    androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
                    r7.L$0 = r5
                    r7.label = r4
                    java.lang.Object r8 = r1.emit(r6, r7)
                    if (r8 != r0) goto L4c
                    return r0
                L4c:
                    r1 = r5
                L4d:
                    r5 = r1
                L4e:
                    r5.setValue(r2)
                L51:
                    androidx.compose.foundation.interaction.PressInteraction$Press r8 = new androidx.compose.foundation.interaction.PressInteraction$Press
                    long r4 = r7.$it
                    r8.<init>(r4, r2)
                    androidx.compose.foundation.interaction.MutableInteractionSource r1 = r7.$interactionSource
                    if (r1 == 0) goto L6f
                    r2 = r8
                    androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
                    r4 = r7
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    r7.L$0 = r8
                    r7.label = r3
                    java.lang.Object r1 = r1.emit(r2, r4)
                    if (r1 != r0) goto L6d
                    return r0
                L6d:
                    r0 = r8
                L6e:
                    r8 = r0
                L6f:
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r7.$pressedInteraction
                    r0.setValue(r8)
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
            }
        }

        /* compiled from: TextFieldPressGestureFilter.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
            final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> $pressedInteraction;
            final /* synthetic */ boolean $success;
            java.lang.Object L$0;
            int label;

            AnonymousClass2(androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1.AnonymousClass2> r4) {
                    r0 = this;
                    r0.$pressedInteraction = r1
                    r0.$success = r2
                    r0.$interactionSource = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2 r4 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r3.$pressedInteraction
                    boolean r1 = r3.$success
                    androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.$interactionSource
                    r4.<init>(r0, r1, r2, r5)
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    return r4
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
                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2 r1 = (androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1.AnonymousClass2) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r5.L$0
                    androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L4f
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1b:
                    kotlin.ResultKt.throwOnFailure(r6)
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r6 = r5.$pressedInteraction
                    java.lang.Object r6 = r6.getValue()
                    androidx.compose.foundation.interaction.PressInteraction$Press r6 = (androidx.compose.foundation.interaction.PressInteraction.Press) r6
                    if (r6 == 0) goto L54
                    boolean r1 = r5.$success
                    androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.$interactionSource
                    androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r4 = r5.$pressedInteraction
                    if (r1 == 0) goto L38
                    androidx.compose.foundation.interaction.PressInteraction$Release r1 = new androidx.compose.foundation.interaction.PressInteraction$Release
                    r1.<init>(r6)
                    androidx.compose.foundation.interaction.PressInteraction r1 = (androidx.compose.foundation.interaction.PressInteraction) r1
                    goto L3f
                L38:
                    androidx.compose.foundation.interaction.PressInteraction$Cancel r1 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
                    r1.<init>(r6)
                    androidx.compose.foundation.interaction.PressInteraction r1 = (androidx.compose.foundation.interaction.PressInteraction) r1
                L3f:
                    if (r3 == 0) goto L50
                    androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
                    r5.L$0 = r4
                    r5.label = r2
                    java.lang.Object r6 = r3.emit(r1, r5)
                    if (r6 != r0) goto L4e
                    return r0
                L4e:
                    r0 = r4
                L4f:
                    r4 = r0
                L50:
                    r6 = 0
                    r4.setValue(r6)
                L54:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
            }
        }

        AnonymousClass1(kotlinx.coroutines.CoroutineScope r1, androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$scope = r1
                r0.$pressedInteraction = r2
                r0.$interactionSource = r3
                r1 = 3
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.PressGestureScope r3, androidx.compose.ui.geometry.Offset r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                androidx.compose.foundation.gestures.PressGestureScope r3 = (androidx.compose.foundation.gestures.PressGestureScope) r3
                androidx.compose.ui.geometry.Offset r4 = (androidx.compose.ui.geometry.Offset) r4
                long r0 = r4.m3609unboximpl()
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r3 = r2.m1080invoked4ec7I(r3, r0, r5)
                return r3
        }

        /* renamed from: invoke-d-4ec7I  reason: not valid java name */
        public final java.lang.Object m1080invoked4ec7I(androidx.compose.foundation.gestures.PressGestureScope r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r4 = this;
                androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 r0 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1
                kotlinx.coroutines.CoroutineScope r1 = r4.$scope
                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r2 = r4.$pressedInteraction
                androidx.compose.foundation.interaction.MutableInteractionSource r3 = r4.$interactionSource
                r0.<init>(r1, r2, r3, r8)
                r0.L$0 = r5
                r0.J$0 = r6
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                java.lang.Object r5 = r0.invokeSuspend(r5)
                return r5
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r14)
                goto L43
            Lf:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L17:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                androidx.compose.foundation.gestures.PressGestureScope r14 = (androidx.compose.foundation.gestures.PressGestureScope) r14
                long r5 = r13.J$0
                kotlinx.coroutines.CoroutineScope r1 = r13.$scope
                androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1 r9 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1
                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r4 = r13.$pressedInteraction
                androidx.compose.foundation.interaction.MutableInteractionSource r7 = r13.$interactionSource
                r8 = 0
                r3 = r9
                r3.<init>(r4, r5, r7, r8)
                r10 = r9
                kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
                r11 = 3
                r12 = 0
                r9 = 0
                r7 = r1
                kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
                r1 = r13
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r13.label = r2
                java.lang.Object r14 = r14.tryAwaitRelease(r1)
                if (r14 != r0) goto L43
                return r0
            L43:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                kotlinx.coroutines.CoroutineScope r0 = r13.$scope
                androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2 r1 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2
                androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r2 = r13.$pressedInteraction
                androidx.compose.foundation.interaction.MutableInteractionSource r3 = r13.$interactionSource
                r4 = 0
                r1.<init>(r2, r14, r3, r4)
                r3 = r1
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r4 = 3
                r5 = 0
                r1 = 0
                r2 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
        }
    }


    TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(kotlinx.coroutines.CoroutineScope r1, androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction.Press> r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit>> r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1> r5) {
            r0 = this;
            r0.$scope = r1
            r0.$pressedInteraction = r2
            r0.$interactionSource = r3
            r0.$onTapState = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 r6 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1
            kotlinx.coroutines.CoroutineScope r1 = r7.$scope
            androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r2 = r7.$pressedInteraction
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r7.$interactionSource
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>> r4 = r7.$onTapState
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 r1 = (androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r8 = (androidx.compose.ui.input.pointer.PointerInputScope) r8
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 r1 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1
            kotlinx.coroutines.CoroutineScope r3 = r7.$scope
            androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.PressInteraction$Press> r4 = r7.$pressedInteraction
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r7.$interactionSource
            r6 = 0
            r1.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$2 r3 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$2
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>> r4 = r7.$onTapState
            r3.<init>(r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r2
            java.lang.Object r8 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress(r8, r1, r3, r4)
            if (r8 != r0) goto L41
            return r0
        L41:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
