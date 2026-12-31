package androidx.activity.compose;
/* compiled from: ReportDrawn.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1", f = "ReportDrawn.kt", i = {0}, l = {182}, m = "invokeSuspend", n = {"$this$reportWhenComplete$iv"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ReportDrawnKt$ReportDrawnAfter$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
    final /* synthetic */ androidx.activity.FullyDrawnReporter $fullyDrawnReporter;
    java.lang.Object L$0;
    int label;

    ReportDrawnKt$ReportDrawnAfter$1$1(androidx.activity.FullyDrawnReporter r1, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1> r3) {
            r0 = this;
            r0.$fullyDrawnReporter = r1
            r0.$block = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1 r3 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1
            androidx.activity.FullyDrawnReporter r0 = r2.$fullyDrawnReporter
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r2.$block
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
            androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1 r1 = (androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1) r1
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
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r0 = r5.L$0
            androidx.activity.FullyDrawnReporter r0 = (androidx.activity.FullyDrawnReporter) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L13
            goto L3d
        L13:
            r6 = move-exception
            goto L47
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.activity.FullyDrawnReporter r6 = r5.$fullyDrawnReporter
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r5.$block
            r6.addReporter()
            boolean r3 = r6.isFullyDrawnReported()
            if (r3 == 0) goto L2e
            goto L40
        L2e:
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Throwable -> L43
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L43
            r5.label = r2     // Catch: java.lang.Throwable -> L43
            java.lang.Object r1 = r1.invoke(r3)     // Catch: java.lang.Throwable -> L43
            if (r1 != r0) goto L3c
            return r0
        L3c:
            r0 = r6
        L3d:
            r0.removeReporter()
        L40:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L43:
            r0 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L47:
            r0.removeReporter()
            throw r6
    }
}
