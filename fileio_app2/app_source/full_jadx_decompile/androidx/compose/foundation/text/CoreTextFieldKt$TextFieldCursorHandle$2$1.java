package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1", f = "CoreTextField.kt", i = {}, l = {1198}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CoreTextFieldKt$TextFieldCursorHandle$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;
    final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $observer;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: CoreTextField.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
        final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;
        final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $observer;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* compiled from: CoreTextField.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", i = {}, l = {1202}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00211 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
            final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $observer;
            int label;

            C00211(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.foundation.text.TextDragObserver r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1.C00211> r3) {
                    r0 = this;
                    r0.$$this$pointerInput = r1
                    r0.$observer = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1 r3 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$this$pointerInput
                    androidx.compose.foundation.text.TextDragObserver r1 = r2.$observer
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
                    androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1.C00211) r1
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
                    androidx.compose.ui.input.pointer.PointerInputScope r5 = r4.$$this$pointerInput
                    androidx.compose.foundation.text.TextDragObserver r1 = r4.$observer
                    r3 = r4
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    r4.label = r2
                    java.lang.Object r5 = androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(r5, r1, r3)
                    if (r5 != r0) goto L2a
                    return r0
                L2a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
            }
        }

        /* compiled from: CoreTextField.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", i = {}, l = {1205}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
            final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;
            int label;


            AnonymousClass2(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.foundation.text.selection.TextFieldSelectionManager r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1.AnonymousClass2> r3) {
                    r0 = this;
                    r0.$$this$pointerInput = r1
                    r0.$manager = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2 r3 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$this$pointerInput
                    androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r2.$manager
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
                    androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1.AnonymousClass2) r1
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
                    androidx.compose.ui.input.pointer.PointerInputScope r1 = r9.$$this$pointerInput
                    androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2$1 r10 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2$1
                    androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r9.$manager
                    r10.<init>(r3)
                    r5 = r10
                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                    r6 = r9
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    r9.label = r2
                    r2 = 0
                    r3 = 0
                    r4 = 0
                    r7 = 7
                    r8 = 0
                    java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(r1, r2, r3, r4, r5, r6, r7, r8)
                    if (r10 != r0) goto L37
                    return r0
                L37:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
            }
        }

        AnonymousClass1(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.foundation.text.TextDragObserver r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$$this$pointerInput = r1
                r0.$observer = r2
                r0.$manager = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
                r4 = this;
                androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r4.$$this$pointerInput
                androidx.compose.foundation.text.TextDragObserver r2 = r4.$observer
                androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r4.$manager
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
                androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto L3a
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                kotlinx.coroutines.CoroutineStart r2 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
                androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r7.$$this$pointerInput
                androidx.compose.foundation.text.TextDragObserver r3 = r7.$observer
                r6 = 0
                r0.<init>(r1, r3, r6)
                r3 = r0
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r4 = 1
                r5 = 0
                r1 = 0
                r0 = r8
                kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                kotlinx.coroutines.CoroutineStart r2 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
                androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r7.$$this$pointerInput
                androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r7.$manager
                r0.<init>(r1, r3, r6)
                r3 = r0
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r1 = 0
                r0 = r8
                kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L3a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
        }
    }

    CoreTextFieldKt$TextFieldCursorHandle$2$1(androidx.compose.foundation.text.TextDragObserver r1, androidx.compose.foundation.text.selection.TextFieldSelectionManager r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1> r3) {
            r0 = this;
            r0.$observer = r1
            r0.$manager = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1
            androidx.compose.foundation.text.TextDragObserver r1 = r3.$observer
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r2 = r3.$manager
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1) r1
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
            androidx.compose.ui.input.pointer.PointerInputScope r7 = (androidx.compose.ui.input.pointer.PointerInputScope) r7
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1 r1 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1
            androidx.compose.foundation.text.TextDragObserver r3 = r6.$observer
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r4 = r6.$manager
            r5 = 0
            r1.<init>(r7, r3, r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r7)
            if (r7 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
