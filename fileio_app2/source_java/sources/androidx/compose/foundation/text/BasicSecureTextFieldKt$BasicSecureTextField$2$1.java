package androidx.compose.foundation.text;
/* compiled from: BasicSecureTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", f = "BasicSecureTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicSecureTextFieldKt$BasicSecureTextField$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ boolean $revealLastTypedEnabled;
    final /* synthetic */ androidx.compose.foundation.text.SecureTextFieldController $secureTextFieldController;
    int label;

    BasicSecureTextFieldKt$BasicSecureTextField$2$1(boolean r1, androidx.compose.foundation.text.SecureTextFieldController r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1> r3) {
            r0 = this;
            r0.$revealLastTypedEnabled = r1
            r0.$secureTextFieldController = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1 r3 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1
            boolean r0 = r2.$revealLastTypedEnabled
            androidx.compose.foundation.text.SecureTextFieldController r1 = r2.$secureTextFieldController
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
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1 r1 = (androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L1a
            kotlin.ResultKt.throwOnFailure(r2)
            boolean r2 = r1.$revealLastTypedEnabled
            if (r2 != 0) goto L17
            androidx.compose.foundation.text.SecureTextFieldController r2 = r1.$secureTextFieldController
            androidx.compose.foundation.text.PasswordInputTransformation r2 = r2.getPasswordInputTransformation()
            r2.hide()
        L17:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L1a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
