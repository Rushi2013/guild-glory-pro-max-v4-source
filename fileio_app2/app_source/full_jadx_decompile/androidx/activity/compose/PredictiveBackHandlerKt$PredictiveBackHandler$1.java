package androidx.activity.compose;
/* compiled from: PredictiveBackHandler.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PredictiveBackHandlerKt$PredictiveBackHandler$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 $backCallBack;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<androidx.activity.compose.OnBackInstance> $onBackInstance;
    int label;

    PredictiveBackHandlerKt$PredictiveBackHandler$1(androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 r1, boolean r2, kotlin.jvm.internal.Ref.ObjectRef<androidx.activity.compose.OnBackInstance> r3, kotlin.coroutines.Continuation<? super androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1> r4) {
            r0 = this;
            r0.$backCallBack = r1
            r0.$enabled = r2
            r0.$onBackInstance = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1 r4 = new androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 r0 = r3.$backCallBack
            boolean r1 = r3.$enabled
            kotlin.jvm.internal.Ref$ObjectRef<androidx.activity.compose.OnBackInstance> r2 = r3.$onBackInstance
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
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1 r1 = (androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L2c
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 r2 = r1.$backCallBack
            boolean r0 = r1.$enabled
            r2.setEnabled(r0)
            boolean r2 = r1.$enabled
            if (r2 != 0) goto L29
            kotlin.jvm.internal.Ref$ObjectRef<androidx.activity.compose.OnBackInstance> r2 = r1.$onBackInstance
            T r2 = r2.element
            androidx.activity.compose.OnBackInstance r2 = (androidx.activity.compose.OnBackInstance) r2
            if (r2 == 0) goto L24
            boolean r2 = r2.close()
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
        L24:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.activity.compose.OnBackInstance> r2 = r1.$onBackInstance
            r0 = 0
            r2.element = r0
        L29:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L2c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
