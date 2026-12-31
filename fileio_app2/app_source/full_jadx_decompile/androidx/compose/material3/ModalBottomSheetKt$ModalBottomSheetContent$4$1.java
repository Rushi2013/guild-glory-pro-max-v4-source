package androidx.compose.material3;
/* compiled from: ModalBottomSheet.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ModalBottomSheetKt$ModalBottomSheetContent$4$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> $settleToDismiss;
    /* synthetic */ float F$0;
    int label;

    ModalBottomSheetKt$ModalBottomSheetContent$4$1(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1> r2) {
            r0 = this;
            r0.$settleToDismiss = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, java.lang.Float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke(r1, r2, r3)
            return r1
    }

    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r2, float r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1 r2 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r0 = r1.$settleToDismiss
            r2.<init>(r0, r4)
            r2.F$0 = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L18
            kotlin.ResultKt.throwOnFailure(r2)
            float r2 = r1.F$0
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r0 = r1.$settleToDismiss
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L18:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
