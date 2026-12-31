package androidx.compose.runtime;
/* compiled from: Effects.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B6\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/LaunchedEffectImpl;", "Landroidx/compose/runtime/RememberObserver;", "parentCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "task", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "job", "Lkotlinx/coroutines/Job;", "scope", "Lkotlin/jvm/functions/Function2;", "onAbandoned", "onForgotten", "onRemembered", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LaunchedEffectImpl implements androidx.compose.runtime.RememberObserver {
    public static final int $stable = 8;
    private kotlinx.coroutines.Job job;
    private final kotlinx.coroutines.CoroutineScope scope;
    private final kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> task;

    static {
            return
    }

    public LaunchedEffectImpl(kotlin.coroutines.CoroutineContext r1, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.task = r2
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            r0.scope = r1
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r2 = this;
            kotlinx.coroutines.Job r0 = r2.job
            if (r0 == 0) goto Le
            androidx.compose.runtime.LeftCompositionCancellationException r1 = new androidx.compose.runtime.LeftCompositionCancellationException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            r0.cancel(r1)
        Le:
            r0 = 0
            r2.job = r0
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r2 = this;
            kotlinx.coroutines.Job r0 = r2.job
            if (r0 == 0) goto Le
            androidx.compose.runtime.LeftCompositionCancellationException r1 = new androidx.compose.runtime.LeftCompositionCancellationException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            r0.cancel(r1)
        Le:
            r0 = 0
            r2.job = r0
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r10 = this;
            kotlinx.coroutines.Job r0 = r10.job
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Old job was still running!"
            r2 = 2
            r3 = 0
            kotlinx.coroutines.JobKt.cancel$default(r0, r1, r3, r2, r3)
        Lb:
            kotlinx.coroutines.CoroutineScope r4 = r10.scope
            kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r10.task
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            r10.job = r0
            return
    }
}
