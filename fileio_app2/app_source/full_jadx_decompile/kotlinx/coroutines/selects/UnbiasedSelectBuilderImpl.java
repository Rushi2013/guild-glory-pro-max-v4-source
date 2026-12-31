package kotlinx.coroutines.selects;
/* compiled from: SelectOld.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0001R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl;", "R", "Lkotlinx/coroutines/selects/UnbiasedSelectImplementation;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "cont", "Lkotlinx/coroutines/CancellableContinuationImpl;", "handleBuilderException", "", "e", "", "initSelectResult", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class UnbiasedSelectBuilderImpl<R> extends kotlinx.coroutines.selects.UnbiasedSelectImplementation<R> {
    private final kotlinx.coroutines.CancellableContinuationImpl<R> cont;

    public UnbiasedSelectBuilderImpl(kotlin.coroutines.Continuation<? super R> r3) {
            r2 = this;
            kotlin.coroutines.CoroutineContext r0 = r3.getContext()
            r2.<init>(r0)
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r3)
            r1 = 1
            r0.<init>(r3, r1)
            r2.cont = r0
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.CancellableContinuationImpl access$getCont$p(kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl r0) {
            kotlinx.coroutines.CancellableContinuationImpl<R> r0 = r0.cont
            return r0
    }

    public final void handleBuilderException(java.lang.Throwable r3) {
            r2 = this;
            kotlinx.coroutines.CancellableContinuationImpl<R> r0 = r2.cont
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)
            r0.resumeWith(r3)
            return
    }

    public final java.lang.Object initSelectResult() {
            r7 = this;
            kotlinx.coroutines.CancellableContinuationImpl<R> r0 = r7.cont
            boolean r0 = r0.isCompleted()
            if (r0 == 0) goto Lf
            kotlinx.coroutines.CancellableContinuationImpl<R> r0 = r7.cont
            java.lang.Object r0 = r0.getResult()
            return r0
        Lf:
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1 r0 = new kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1
            r2 = 0
            r0.<init>(r7, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 1
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            kotlinx.coroutines.CancellableContinuationImpl<R> r0 = r7.cont
            java.lang.Object r0 = r0.getResult()
            return r0
    }
}
