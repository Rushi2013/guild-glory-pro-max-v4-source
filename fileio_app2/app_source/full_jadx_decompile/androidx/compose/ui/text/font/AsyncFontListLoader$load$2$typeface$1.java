package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AsyncFontListLoader$load$2$typeface$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.text.font.Font $font;
    int label;
    final /* synthetic */ androidx.compose.ui.text.font.AsyncFontListLoader this$0;

    AsyncFontListLoader$load$2$typeface$1(androidx.compose.ui.text.font.AsyncFontListLoader r1, androidx.compose.ui.text.font.Font r2, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$font = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1 r0 = new androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1
            androidx.compose.ui.text.font.AsyncFontListLoader r1 = r3.this$0
            androidx.compose.ui.text.font.Font r2 = r3.$font
            r0.<init>(r1, r2, r4)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.Object> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1 r2 = (androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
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
            androidx.compose.ui.text.font.AsyncFontListLoader r5 = r4.this$0
            androidx.compose.ui.text.font.Font r1 = r4.$font
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.label = r2
            java.lang.Object r5 = r5.loadWithTimeoutOrNull$ui_text_release(r1, r3)
            if (r5 != r0) goto L2a
            return r0
        L2a:
            return r5
    }
}
