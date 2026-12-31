package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewRequester $bringIntoViewRequester;
    final /* synthetic */ androidx.compose.foundation.text.TextLayoutResultProxy $layoutResult;
    final /* synthetic */ androidx.compose.ui.text.input.OffsetMapping $offsetMapping;
    final /* synthetic */ androidx.compose.foundation.text.LegacyTextFieldState $state;
    final /* synthetic */ androidx.compose.ui.text.input.TextFieldValue $value;
    int label;

    CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(androidx.compose.foundation.relocation.BringIntoViewRequester r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.foundation.text.LegacyTextFieldState r3, androidx.compose.foundation.text.TextLayoutResultProxy r4, androidx.compose.ui.text.input.OffsetMapping r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1> r6) {
            r0 = this;
            r0.$bringIntoViewRequester = r1
            r0.$value = r2
            r0.$state = r3
            r0.$layoutResult = r4
            r0.$offsetMapping = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1 r8 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1
            androidx.compose.foundation.relocation.BringIntoViewRequester r1 = r7.$bringIntoViewRequester
            androidx.compose.ui.text.input.TextFieldValue r2 = r7.$value
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r7.$state
            androidx.compose.foundation.text.TextLayoutResultProxy r4 = r7.$layoutResult
            androidx.compose.ui.text.input.OffsetMapping r5 = r7.$offsetMapping
            r0 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            return r8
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
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1) r1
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
            goto L39
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.relocation.BringIntoViewRequester r1 = r7.$bringIntoViewRequester
            androidx.compose.ui.text.input.TextFieldValue r8 = r7.$value
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r7.$state
            androidx.compose.foundation.text.TextDelegate r3 = r3.getTextDelegate()
            androidx.compose.foundation.text.TextLayoutResultProxy r4 = r7.$layoutResult
            androidx.compose.ui.text.TextLayoutResult r4 = r4.getValue()
            androidx.compose.ui.text.input.OffsetMapping r5 = r7.$offsetMapping
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r2
            r2 = r8
            java.lang.Object r8 = androidx.compose.foundation.text.CoreTextFieldKt.bringSelectionEndIntoView(r1, r2, r3, r4, r5, r6)
            if (r8 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
