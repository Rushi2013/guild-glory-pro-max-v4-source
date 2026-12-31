package kotlinx.coroutines.future;
/* compiled from: Future.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\u0015\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00018\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u000bR\u001a\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/future/ContinuationHandler;", "T", "Ljava/util/function/BiFunction;", "", "", "cont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "apply", "result", "exception", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class ContinuationHandler<T> implements java.util.function.BiFunction<T, java.lang.Throwable, kotlin.Unit> {
    public volatile kotlin.coroutines.Continuation<? super T> cont;

    public ContinuationHandler(kotlin.coroutines.Continuation<? super T> r1) {
            r0 = this;
            r0.<init>()
            r0.cont = r1
            return
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ kotlin.Unit apply(java.lang.Object r1, java.lang.Throwable r2) {
            r0 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r0.apply2(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: apply  reason: avoid collision after fix types in other method */
    public void apply2(T r2, java.lang.Throwable r3) {
            r1 = this;
            kotlin.coroutines.Continuation<? super T> r0 = r1.cont
            if (r0 != 0) goto L5
            return
        L5:
            if (r3 != 0) goto L11
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
            r0.resumeWith(r2)
            goto L31
        L11:
            boolean r2 = r3 instanceof java.util.concurrent.CompletionException
            if (r2 == 0) goto L19
            r2 = r3
            java.util.concurrent.CompletionException r2 = (java.util.concurrent.CompletionException) r2
            goto L1a
        L19:
            r2 = 0
        L1a:
            if (r2 == 0) goto L24
            java.lang.Throwable r2 = r2.getCause()
            if (r2 != 0) goto L23
            goto L24
        L23:
            r3 = r2
        L24:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
            r0.resumeWith(r2)
        L31:
            return
    }
}
