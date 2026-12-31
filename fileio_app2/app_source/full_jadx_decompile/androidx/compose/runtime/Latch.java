package androidx.compose.runtime;
/* compiled from: Latch.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\bJ\"\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0086\b¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/Latch;", "", "()V", "_isOpen", "", "awaiters", "", "Lkotlin/coroutines/Continuation;", "", "isOpen", "()Z", "lock", "spareList", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeLatch", "openLatch", "withClosed", "R", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Latch {
    public static final int $stable = 8;
    private boolean _isOpen;
    private java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> awaiters;
    private final java.lang.Object lock;
    private java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> spareList;

    static {
            return
    }

    public Latch() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.lock = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.awaiters = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.spareList = r0
            r0 = 1
            r1._isOpen = r0
            return
    }

    public static final /* synthetic */ java.util.List access$getAwaiters$p(androidx.compose.runtime.Latch r0) {
            java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> r0 = r0.awaiters
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getLock$p(androidx.compose.runtime.Latch r0) {
            java.lang.Object r0 = r0.lock
            return r0
    }

    public final java.lang.Object await(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L9
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9:
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            java.lang.Object r2 = access$getLock$p(r4)
            monitor-enter(r2)
            java.util.List r3 = access$getAwaiters$p(r4)     // Catch: java.lang.Throwable -> L47
            r3.add(r1)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r2)
            androidx.compose.runtime.Latch$await$2$2 r2 = new androidx.compose.runtime.Latch$await$2$2
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.invokeOnCancellation(r2)
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L3d
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L3d:
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r5) goto L44
            return r0
        L44:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L47:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
    }

    public final void closeLatch() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r1 = 0
            r2._isOpen = r1     // Catch: java.lang.Throwable -> La
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final boolean isOpen() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r1 = r2._isOpen     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void openLatch() {
            r6 = this;
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            boolean r1 = r6.isOpen()     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto Lb
            monitor-exit(r0)
            return
        Lb:
            java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> r1 = r6.awaiters     // Catch: java.lang.Throwable -> L38
            java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> r2 = r6.spareList     // Catch: java.lang.Throwable -> L38
            r6.awaiters = r2     // Catch: java.lang.Throwable -> L38
            r6.spareList = r1     // Catch: java.lang.Throwable -> L38
            r2 = 1
            r6._isOpen = r2     // Catch: java.lang.Throwable -> L38
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L38
            r3 = 0
        L1b:
            if (r3 >= r2) goto L31
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L38
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L38
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L38
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            java.lang.Object r5 = kotlin.Result.m6622constructorimpl(r5)     // Catch: java.lang.Throwable -> L38
            r4.resumeWith(r5)     // Catch: java.lang.Throwable -> L38
            int r3 = r3 + 1
            goto L1b
        L31:
            r1.clear()     // Catch: java.lang.Throwable -> L38
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            return
        L38:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final <R> R withClosed(kotlin.jvm.functions.Function0<? extends R> r2) {
            r1 = this;
            r1.closeLatch()
            r0 = 1
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> L12
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.openLatch()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return r2
        L12:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.openLatch()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r2
    }
}
