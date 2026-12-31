package kotlinx.coroutines.selects;
/* compiled from: SelectOld.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1", f = "SelectOld.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class UnbiasedSelectBuilderImpl$initSelectResult$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int label;
    final /* synthetic */ kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> this$0;

    UnbiasedSelectBuilderImpl$initSelectResult$1(kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> r1, kotlin.coroutines.Continuation<? super kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1 r2 = new kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> r0 = r1.this$0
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
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1 r1 = (kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1) r1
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
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> Lf
            goto L2a
        Lf:
            r4 = move-exception
            goto L38
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L19:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> r4 = r3.this$0     // Catch: java.lang.Throwable -> Lf
            r1 = r3
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> Lf
            r3.label = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r4 = r4.doSelect(r1)     // Catch: java.lang.Throwable -> Lf
            if (r4 != r0) goto L2a
            return r0
        L2a:
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> r0 = r3.this$0
            kotlinx.coroutines.CancellableContinuationImpl r0 = kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl.access$getCont$p(r0)
            kotlinx.coroutines.CancellableContinuation r0 = (kotlinx.coroutines.CancellableContinuation) r0
            kotlinx.coroutines.selects.SelectOldKt.access$resumeUndispatched(r0, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L38:
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl<R> r0 = r3.this$0
            kotlinx.coroutines.CancellableContinuationImpl r0 = kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl.access$getCont$p(r0)
            kotlinx.coroutines.CancellableContinuation r0 = (kotlinx.coroutines.CancellableContinuation) r0
            kotlinx.coroutines.selects.SelectOldKt.access$resumeUndispatchedWithException(r0, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }
}
