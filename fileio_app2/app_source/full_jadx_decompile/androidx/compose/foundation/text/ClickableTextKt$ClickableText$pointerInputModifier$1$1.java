package androidx.compose.foundation.text;
/* compiled from: ClickableText.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1", f = "ClickableText.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClickableTextKt$ClickableText$pointerInputModifier$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlinx.coroutines.CoroutineScope $coroutineScope;
    final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> $layoutResult;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> $onClick;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> $onHover;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: ClickableText.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1", f = "ClickableText.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
        final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> $layoutResult;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> $onHover;
        int label;


        AnonymousClass1(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r2, androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$$this$pointerInput = r1
                r0.$onHover = r2
                r0.$layoutResult = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1 r4 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r0 = r3.$$this$pointerInput
                kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r3.$onHover
                androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r2 = r3.$layoutResult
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
                androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1 r1 = (androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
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
                goto L3a
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                r8.<init>()
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r7.$$this$pointerInput
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1$1 r4 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1$1
                kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r5 = r7.$onHover
                androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r6 = r7.$layoutResult
                r4.<init>(r8, r5, r6)
                kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.label = r2
                java.lang.Object r8 = androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves(r1, r3, r4, r8)
                if (r8 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
        }
    }


    ClickableTextKt$ClickableText$pointerInputModifier$1$1(kotlinx.coroutines.CoroutineScope r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r2, androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1> r5) {
            r0 = this;
            r0.$coroutineScope = r1
            r0.$onHover = r2
            r0.$layoutResult = r3
            r0.$onClick = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1 r6 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1
            kotlinx.coroutines.CoroutineScope r1 = r7.$coroutineScope
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r2 = r7.$onHover
            androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r3 = r7.$layoutResult
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r4 = r7.$onClick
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
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1 r1 = (androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4f
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r3 = r12
            androidx.compose.ui.input.pointer.PointerInputScope r3 = (androidx.compose.ui.input.pointer.PointerInputScope) r3
            kotlinx.coroutines.CoroutineScope r4 = r11.$coroutineScope
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1 r12 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r11.$onHover
            androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r5 = r11.$layoutResult
            r6 = 0
            r12.<init>(r3, r1, r5, r6)
            r7 = r12
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$2 r12 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$2
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r11.$onClick
            androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r4 = r11.$layoutResult
            r12.<init>(r1, r4)
            r7 = r12
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r4 = 0
            r9 = 7
            r10 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L4f
            return r0
        L4f:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
