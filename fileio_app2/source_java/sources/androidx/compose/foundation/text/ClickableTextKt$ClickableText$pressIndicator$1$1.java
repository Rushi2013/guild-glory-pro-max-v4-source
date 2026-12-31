package androidx.compose.foundation.text;
/* compiled from: ClickableText.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1", f = "ClickableText.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClickableTextKt$ClickableText$pressIndicator$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> $layoutResult;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> $onClick;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    ClickableTextKt$ClickableText$pressIndicator$1$1(androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1> r3) {
            r0 = this;
            r0.$layoutResult = r1
            r0.$onClick = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1 r0 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1
            androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r1 = r3.$layoutResult
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r2 = r3.$onClick
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1 r1 = (androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1) r1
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
            goto L3c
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
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1$1 r12 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1$1
            androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r1 = r11.$layoutResult
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r4 = r11.$onClick
            r12.<init>(r1, r4)
            r7 = r12
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 7
            r10 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
