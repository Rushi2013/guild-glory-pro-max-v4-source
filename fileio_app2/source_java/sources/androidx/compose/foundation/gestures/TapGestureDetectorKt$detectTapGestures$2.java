package androidx.compose.foundation.gestures;
/* compiled from: TapGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TapGestureDetectorKt$detectTapGestures$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onLongPress;
    final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
    final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_detectTapGestures;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {100, 114, 129, 141, 156, 178}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "secondDown"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2"})
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onLongPress;
        final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
        final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
        long J$0;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00111 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            C00111(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.C00111> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.C00111) r1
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
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r4 = r3.$pressScope
                    r1 = r3
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r3.label = r2
                    java.lang.Object r4 = r4.reset(r1)
                    if (r4 != r0) goto L28
                    return r0
                L28:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass10 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass10(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass10> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass10) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r1.label
                    if (r0 != 0) goto L12
                    kotlin.ResultKt.throwOnFailure(r2)
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                    r2.release()
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L12:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r0)
                    throw r2
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $down;
            final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass2(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.foundation.gestures.PressGestureScopeImpl r2, androidx.compose.ui.input.pointer.PointerInputChange r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass2> r4) {
                    r0 = this;
                    r0.$onPress = r1
                    r0.$pressScope = r2
                    r0.$down = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2 r4 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r3.$onPress
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = r3.$pressScope
                    androidx.compose.ui.input.pointer.PointerInputChange r2 = r3.$down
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass2) r1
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
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L31
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r5.$onPress
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = r5.$pressScope
                    androidx.compose.ui.input.pointer.PointerInputChange r3 = r5.$down
                    long r3 = r3.m5046getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
                    r5.label = r2
                    java.lang.Object r6 = r6.invoke(r1, r3, r5)
                    if (r6 != r0) goto L31
                    return r0
                L31:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
            private /* synthetic */ java.lang.Object L$0;
            int label;

            AnonymousClass3(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass3> r2) {
                    r1 = this;
                    r0 = 2
                    r1.<init>(r0, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3
                    r0.<init>(r3)
                    r0.L$0 = r2
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    return r0
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass3) r1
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
                    goto L2b
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    kotlin.ResultKt.throwOnFailure(r5)
                    java.lang.Object r5 = r4.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                    r1 = r4
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r4.label = r2
                    r3 = 0
                    java.lang.Object r5 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default(r5, r3, r1, r2, r3)
                    if (r5 != r0) goto L2b
                    return r0
                L2b:
                    return r5
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass4(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass4> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass4) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r1.label
                    if (r0 != 0) goto L12
                    kotlin.ResultKt.throwOnFailure(r2)
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                    r2.cancel()
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L12:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r0)
                    throw r2
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass5(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass5> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass5) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r1.label
                    if (r0 != 0) goto L12
                    kotlin.ResultKt.throwOnFailure(r2)
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                    r2.release()
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L12:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r0)
                    throw r2
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass6(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass6> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass6) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r1.label
                    if (r0 != 0) goto L12
                    kotlin.ResultKt.throwOnFailure(r2)
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                    r2.release()
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L12:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r0)
                    throw r2
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass7 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            int label;

            AnonymousClass7(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass7> r2) {
                    r0 = this;
                    r0.$pressScope = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass7) r1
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
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r4 = r3.$pressScope
                    r1 = r3
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r3.label = r2
                    java.lang.Object r4 = r4.reset(r1)
                    if (r4 != r0) goto L28
                    return r0
                L28:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass8 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $secondDown;
            int label;

            AnonymousClass8(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.foundation.gestures.PressGestureScopeImpl r2, androidx.compose.ui.input.pointer.PointerInputChange r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass8> r4) {
                    r0 = this;
                    r0.$onPress = r1
                    r0.$pressScope = r2
                    r0.$secondDown = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8 r4 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r3.$onPress
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = r3.$pressScope
                    androidx.compose.ui.input.pointer.PointerInputChange r2 = r3.$secondDown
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
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass8) r1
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
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L31
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r5.$onPress
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = r5.$pressScope
                    androidx.compose.ui.input.pointer.PointerInputChange r3 = r5.$secondDown
                    long r3 = r3.m5046getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
                    r5.label = r2
                    java.lang.Object r6 = r6.invoke(r1, r3, r5)
                    if (r6 != r0) goto L31
                    return r0
                L31:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
            }
        }

        /* compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", f = "TapGestureDetector.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9  reason: invalid class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class AnonymousClass9 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> $upOrCancel;
            private /* synthetic */ java.lang.Object L$0;
            int label;

            /* compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class C00121 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                C00121(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9.C00121> r2) {
                        r0 = this;
                        r0.$pressScope = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1
                        androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                        androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9.C00121) r1
                        kotlin.Unit r2 = kotlin.Unit.INSTANCE
                        java.lang.Object r1 = r1.invokeSuspend(r2)
                        return r1
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r1.label
                        if (r0 != 0) goto L12
                        kotlin.ResultKt.throwOnFailure(r2)
                        androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                        r2.release()
                        kotlin.Unit r2 = kotlin.Unit.INSTANCE
                        return r2
                    L12:
                        java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r2.<init>(r0)
                        throw r2
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2  reason: invalid class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass2(androidx.compose.foundation.gestures.PressGestureScopeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9.AnonymousClass2> r2) {
                        r0 = this;
                        r0.$pressScope = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2
                        androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r1.$pressScope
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
                        androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9.AnonymousClass2) r1
                        kotlin.Unit r2 = kotlin.Unit.INSTANCE
                        java.lang.Object r1 = r1.invokeSuspend(r2)
                        return r1
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r1.label
                        if (r0 != 0) goto L12
                        kotlin.ResultKt.throwOnFailure(r2)
                        androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r1.$pressScope
                        r2.cancel()
                        kotlin.Unit r2 = kotlin.Unit.INSTANCE
                        return r2
                    L12:
                        java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r2.<init>(r0)
                        throw r2
                }
            }

            AnonymousClass9(kotlinx.coroutines.CoroutineScope r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r3, kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> r4, androidx.compose.foundation.gestures.PressGestureScopeImpl r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9> r6) {
                    r0 = this;
                    r0.$$this$coroutineScope = r1
                    r0.$onDoubleTap = r2
                    r0.$onTap = r3
                    r0.$upOrCancel = r4
                    r0.$pressScope = r5
                    r1 = 2
                    r0.<init>(r1, r6)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                    r8 = this;
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9 r7 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9
                    kotlinx.coroutines.CoroutineScope r1 = r8.$$this$coroutineScope
                    kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r2 = r8.$onDoubleTap
                    kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r3 = r8.$onTap
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> r4 = r8.$upOrCancel
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r5 = r8.$pressScope
                    r0 = r7
                    r6 = r10
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    r7.L$0 = r9
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    return r7
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.AnonymousClass9) r1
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
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 1
                    r3 = 0
                    if (r1 == 0) goto L18
                    if (r1 != r2) goto L10
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L2b
                L10:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L18:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r10.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r11 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r11
                    r1 = r10
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r10.label = r2
                    java.lang.Object r11 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default(r11, r3, r1, r2, r3)
                    if (r11 != r0) goto L2b
                    return r0
                L2b:
                    androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
                    if (r11 == 0) goto L55
                    r11.consume()
                    kotlinx.coroutines.CoroutineScope r4 = r10.$$this$coroutineScope
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = r10.$pressScope
                    r0.<init>(r1, r3)
                    r7 = r0
                    kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                    r8 = 3
                    r9 = 0
                    r5 = 0
                    r6 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                    kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r0 = r10.$onDoubleTap
                    long r1 = r11.m5046getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r11 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
                    r0.invoke(r11)
                    kotlin.Unit r3 = kotlin.Unit.INSTANCE
                    goto L7f
                L55:
                    kotlinx.coroutines.CoroutineScope r4 = r10.$$this$coroutineScope
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2 r11 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2
                    androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = r10.$pressScope
                    r11.<init>(r0, r3)
                    r7 = r11
                    kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                    r8 = 3
                    r9 = 0
                    r5 = 0
                    r6 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                    kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r11 = r10.$onTap
                    if (r11 == 0) goto L7f
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r10.$upOrCancel
                    T r0 = r0.element
                    androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0
                    long r0 = r0.m5046getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
                    r11.invoke(r0)
                    kotlin.Unit r3 = kotlin.Unit.INSTANCE
                L7f:
                    return r3
            }
        }

        AnonymousClass1(kotlinx.coroutines.CoroutineScope r1, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r5, androidx.compose.foundation.gestures.PressGestureScopeImpl r6, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1> r7) {
                r0 = this;
                r0.$$this$coroutineScope = r1
                r0.$onPress = r2
                r0.$onLongPress = r3
                r0.$onDoubleTap = r4
                r0.$onTap = r5
                r0.$pressScope = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1 r8 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1
                kotlinx.coroutines.CoroutineScope r1 = r9.$$this$coroutineScope
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r9.$onPress
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r3 = r9.$onLongPress
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r9.$onDoubleTap
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r5 = r9.$onTap
                androidx.compose.foundation.gestures.PressGestureScopeImpl r6 = r9.$pressScope
                r0 = r8
                r7 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r8.L$0 = r10
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                return r8
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1) r1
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
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                r21 = this;
                r0 = r21
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                switch(r2) {
                    case 0: goto L76;
                    case 1: goto L6c;
                    case 2: goto L4c;
                    case 3: goto L3d;
                    case 4: goto L2a;
                    case 5: goto L19;
                    case 6: goto L14;
                    default: goto Lc;
                }
            Lc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L14:
                kotlin.ResultKt.throwOnFailure(r22)
                goto L257
            L19:
                java.lang.Object r2 = r0.L$2
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                java.lang.Object r4 = r0.L$1
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                java.lang.Object r5 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                kotlin.ResultKt.throwOnFailure(r22)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L222
                goto L26a
            L2a:
                long r4 = r0.J$0
                java.lang.Object r2 = r0.L$1
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
                java.lang.Object r6 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r6
                kotlin.ResultKt.throwOnFailure(r22)
                r13 = r2
                r14 = r6
                r2 = r22
                goto L1ad
            L3d:
                long r4 = r0.J$0
                java.lang.Object r2 = r0.L$1
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
                java.lang.Object r6 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r6
                kotlin.ResultKt.throwOnFailure(r22)
                goto L15e
            L4c:
                long r4 = r0.J$0
                java.lang.Object r2 = r0.L$3
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
                java.lang.Object r6 = r0.L$2
                kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
                java.lang.Object r7 = r0.L$1
                androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                java.lang.Object r8 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
                kotlin.ResultKt.throwOnFailure(r22)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L68
                r9 = r8
                r8 = r7
                r7 = r6
                r6 = r22
                goto L100
            L68:
                r2 = r6
            L69:
                r6 = r8
                goto L138
            L6c:
                java.lang.Object r2 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                kotlin.ResultKt.throwOnFailure(r22)
                r4 = r22
                goto L91
            L76:
                kotlin.ResultKt.throwOnFailure(r22)
                java.lang.Object r2 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                r7 = r0
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r0.L$0 = r2
                r4 = 1
                r0.label = r4
                r5 = 0
                r6 = 0
                r8 = 3
                r9 = 0
                r4 = r2
                java.lang.Object r4 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r4, r5, r6, r7, r8, r9)
                if (r4 != r1) goto L91
                return r1
            L91:
                r8 = r2
                r7 = r4
                androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                r7.consume()
                kotlinx.coroutines.CoroutineScope r9 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1
                androidx.compose.foundation.gestures.PressGestureScopeImpl r4 = r0.$pressScope
                r2.<init>(r4, r3)
                r12 = r2
                kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
                r13 = 3
                r14 = 0
                r10 = 0
                r11 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r0.$onPress
                kotlin.jvm.functions.Function3 r4 = androidx.compose.foundation.gestures.TapGestureDetectorKt.access$getNoPressGesture$p()
                if (r2 == r4) goto Lc8
                kotlinx.coroutines.CoroutineScope r9 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r0.$onPress
                androidx.compose.foundation.gestures.PressGestureScopeImpl r5 = r0.$pressScope
                r2.<init>(r4, r5, r7, r3)
                r12 = r2
                kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
                r13 = 3
                r14 = 0
                r10 = 0
                r11 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            Lc8:
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r2 = r0.$onLongPress
                if (r2 == 0) goto Ld5
                androidx.compose.ui.platform.ViewConfiguration r2 = r8.getViewConfiguration()
                long r4 = r2.getLongPressTimeoutMillis()
                goto Lda
            Ld5:
                r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            Lda:
                kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                r2.<init>()
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3 r6 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r6.<init>(r3)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r9 = r0
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r0.L$0 = r8     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r0.L$1 = r7     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r0.L$2 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r0.L$3 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r0.J$0 = r4     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                r10 = 2
                r0.label = r10     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                java.lang.Object r6 = r8.withTimeout(r4, r6, r9)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                if (r6 != r1) goto Lfd
                return r1
            Lfd:
                r9 = r8
                r8 = r7
                r7 = r2
            L100:
                r2.element = r6     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                T r2 = r7.element     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                if (r2 != 0) goto L11a
                kotlinx.coroutines.CoroutineScope r10 = r0.$$this$coroutineScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                androidx.compose.foundation.gestures.PressGestureScopeImpl r6 = r0.$pressScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r2.<init>(r6, r3)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r13 = r2
                kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r14 = 3
                r15 = 0
                r11 = 0
                r12 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r10, r11, r12, r13, r14, r15)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                goto L173
            L11a:
                T r2 = r7.element     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r2.consume()     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                kotlinx.coroutines.CoroutineScope r10 = r0.$$this$coroutineScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5 r2 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                androidx.compose.foundation.gestures.PressGestureScopeImpl r6 = r0.$pressScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r2.<init>(r6, r3)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r13 = r2
                kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                r14 = 3
                r15 = 0
                r11 = 0
                r12 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r10, r11, r12, r13, r14, r15)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L135
                goto L173
            L135:
                r2 = r7
                r7 = r8
                r6 = r9
            L138:
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r8 = r0.$onLongPress
                if (r8 == 0) goto L147
                long r9 = r7.m5046getPositionF1C5BW0()
                androidx.compose.ui.geometry.Offset r7 = androidx.compose.ui.geometry.Offset.m3588boximpl(r9)
                r8.invoke(r7)
            L147:
                r7 = r0
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r0.L$0 = r6
                r0.L$1 = r2
                r0.L$2 = r3
                r0.L$3 = r3
                r0.J$0 = r4
                r8 = 3
                r0.label = r8
                java.lang.Object r7 = androidx.compose.foundation.gestures.TapGestureDetectorKt.access$consumeUntilUp(r6, r7)
                if (r7 != r1) goto L15e
                return r1
            L15e:
                kotlinx.coroutines.CoroutineScope r7 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6 r8 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6
                androidx.compose.foundation.gestures.PressGestureScopeImpl r9 = r0.$pressScope
                r8.<init>(r9, r3)
                r10 = r8
                kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
                r11 = 3
                r12 = 0
                r8 = 0
                r9 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
                r7 = r2
                r9 = r6
            L173:
                T r2 = r7.element
                if (r2 == 0) goto L26a
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r2 = r0.$onDoubleTap
                if (r2 != 0) goto L190
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r1 = r0.$onTap
                if (r1 == 0) goto L26a
                T r2 = r7.element
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                long r2 = r2.m5046getPositionF1C5BW0()
                androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
                r1.invoke(r2)
                goto L26a
            L190:
                T r2 = r7.element
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                r6 = r0
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r0.L$0 = r9
                r0.L$1 = r7
                r0.L$2 = r3
                r0.L$3 = r3
                r0.J$0 = r4
                r8 = 4
                r0.label = r8
                java.lang.Object r2 = androidx.compose.foundation.gestures.TapGestureDetectorKt.access$awaitSecondDown(r9, r2, r6)
                if (r2 != r1) goto L1ab
                return r1
            L1ab:
                r13 = r7
                r14 = r9
            L1ad:
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                if (r2 != 0) goto L1c6
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r1 = r0.$onTap
                if (r1 == 0) goto L26a
                T r2 = r13.element
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                long r2 = r2.m5046getPositionF1C5BW0()
                androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
                r1.invoke(r2)
                goto L26a
            L1c6:
                kotlinx.coroutines.CoroutineScope r6 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7 r7 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7
                androidx.compose.foundation.gestures.PressGestureScopeImpl r8 = r0.$pressScope
                r7.<init>(r8, r3)
                r9 = r7
                kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r0.$onPress
                kotlin.jvm.functions.Function3 r7 = androidx.compose.foundation.gestures.TapGestureDetectorKt.access$getNoPressGesture$p()
                if (r6 == r7) goto L1fb
                kotlinx.coroutines.CoroutineScope r15 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8 r6 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r0.$onPress
                androidx.compose.foundation.gestures.PressGestureScopeImpl r8 = r0.$pressScope
                r6.<init>(r7, r8, r2, r3)
                r18 = r6
                kotlin.jvm.functions.Function2 r18 = (kotlin.jvm.functions.Function2) r18
                r19 = 3
                r20 = 0
                r16 = 0
                r17 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r15, r16, r17, r18, r19, r20)
            L1fb:
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9 r15 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                kotlinx.coroutines.CoroutineScope r7 = r0.$$this$coroutineScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r8 = r0.$onDoubleTap     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r9 = r0.$onTap     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                androidx.compose.foundation.gestures.PressGestureScopeImpl r11 = r0.$pressScope     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r12 = 0
                r6 = r15
                r10 = r13
                r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r6 = r0
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r0.L$0 = r14     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r0.L$1 = r13     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r0.L$2 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                r7 = 5
                r0.label = r7     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                java.lang.Object r2 = r14.withTimeout(r4, r15, r6)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L220
                if (r2 != r1) goto L26a
                return r1
            L220:
                r4 = r13
                r5 = r14
            L222:
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r6 = r0.$onTap
                if (r6 == 0) goto L235
                T r4 = r4.element
                androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
                long r7 = r4.m5046getPositionF1C5BW0()
                androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m3588boximpl(r7)
                r6.invoke(r4)
            L235:
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r0.$onLongPress
                if (r4 == 0) goto L244
                long r6 = r2.m5046getPositionF1C5BW0()
                androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r6)
                r4.invoke(r2)
            L244:
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r0.L$0 = r3
                r0.L$1 = r3
                r0.L$2 = r3
                r4 = 6
                r0.label = r4
                java.lang.Object r2 = androidx.compose.foundation.gestures.TapGestureDetectorKt.access$consumeUntilUp(r5, r2)
                if (r2 != r1) goto L257
                return r1
            L257:
                kotlinx.coroutines.CoroutineScope r4 = r0.$$this$coroutineScope
                androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10 r1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10
                androidx.compose.foundation.gestures.PressGestureScopeImpl r2 = r0.$pressScope
                r1.<init>(r2, r3)
                r7 = r1
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            L26a:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
        }
    }

    TapGestureDetectorKt$detectTapGestures$2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2> r6) {
            r0 = this;
            r0.$this_detectTapGestures = r1
            r0.$onPress = r2
            r0.$onLongPress = r3
            r0.$onDoubleTap = r4
            r0.$onTap = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2 r7 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2
            androidx.compose.ui.input.pointer.PointerInputScope r1 = r8.$this_detectTapGestures
            kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r8.$onPress
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r3 = r8.$onLongPress
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r8.$onDoubleTap
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r5 = r8.$onTap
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
            androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2 r1 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L47
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r4 = r12
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            androidx.compose.foundation.gestures.PressGestureScopeImpl r9 = new androidx.compose.foundation.gestures.PressGestureScopeImpl
            androidx.compose.ui.input.pointer.PointerInputScope r12 = r11.$this_detectTapGestures
            androidx.compose.ui.unit.Density r12 = (androidx.compose.ui.unit.Density) r12
            r9.<init>(r12)
            androidx.compose.ui.input.pointer.PointerInputScope r12 = r11.$this_detectTapGestures
            androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1 r1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1
            kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r11.$onPress
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r6 = r11.$onLongPress
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r7 = r11.$onDoubleTap
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r8 = r11.$onTap
            r10 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r11
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r11.label = r2
            java.lang.Object r12 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r12, r1, r3)
            if (r12 != r0) goto L47
            return r0
        L47:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
