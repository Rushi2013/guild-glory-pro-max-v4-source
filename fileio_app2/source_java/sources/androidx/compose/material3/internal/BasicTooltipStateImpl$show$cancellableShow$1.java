package androidx.compose.material3.internal;
/* compiled from: BasicTooltip.kt */
@kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1", f = "BasicTooltip.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTooltipStateImpl$show$cancellableShow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.material3.internal.BasicTooltipStateImpl this$0;

    BasicTooltipStateImpl$show$cancellableShow$1(androidx.compose.material3.internal.BasicTooltipStateImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1 r0 = new androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1
            androidx.compose.material3.internal.BasicTooltipStateImpl r1 = r2.this$0
            r0.<init>(r1, r3)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1 r2 = (androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r5.L$0
            androidx.compose.material3.internal.BasicTooltipStateImpl r0 = (androidx.compose.material3.internal.BasicTooltipStateImpl) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.material3.internal.BasicTooltipStateImpl r6 = r5.this$0
            r5.L$0 = r6
            r5.label = r2
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r1)
            r3.<init>(r4, r2)
            r3.initCancellability()
            r4 = r3
            kotlinx.coroutines.CancellableContinuation r4 = (kotlinx.coroutines.CancellableContinuation) r4
            r6.setVisible(r2)
            androidx.compose.material3.internal.BasicTooltipStateImpl.access$setJob$p(r6, r4)
            java.lang.Object r6 = r3.getResult()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r2) goto L49
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r1)
        L49:
            if (r6 != r0) goto L4c
            return r0
        L4c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
