package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\u0005R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/ProduceFrameSignal;", "", "()V", "pendingFrameContinuation", "awaitFrameRequest", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestFrameLocked", "Lkotlin/coroutines/Continuation;", "takeFrameRequestLocked", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ProduceFrameSignal {
    private java.lang.Object pendingFrameContinuation;

    public ProduceFrameSignal() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.Object access$getPendingFrameContinuation$p(androidx.compose.runtime.ProduceFrameSignal r0) {
            java.lang.Object r0 = r0.pendingFrameContinuation
            return r0
    }

    public static final /* synthetic */ void access$setPendingFrameContinuation$p(androidx.compose.runtime.ProduceFrameSignal r0, java.lang.Object r1) {
            r0.pendingFrameContinuation = r1
            return
    }

    public final java.lang.Object awaitFrameRequest(java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            monitor-enter(r5)
            java.lang.Object r0 = r4.pendingFrameContinuation     // Catch: java.lang.Throwable -> L67
            java.lang.Object r1 = androidx.compose.runtime.RecomposerKt.access$getProduceAnotherFrame$p()     // Catch: java.lang.Throwable -> L67
            if (r0 != r1) goto L13
            java.lang.Object r6 = androidx.compose.runtime.RecomposerKt.access$getFramePending$p()     // Catch: java.lang.Throwable -> L67
            r4.pendingFrameContinuation = r6     // Catch: java.lang.Throwable -> L67
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L67
            monitor-exit(r5)
            return r6
        L13:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L67
            monitor-exit(r5)
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            monitor-enter(r5)
            java.lang.Object r2 = access$getPendingFrameContinuation$p(r4)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r3 = androidx.compose.runtime.RecomposerKt.access$getProduceAnotherFrame$p()     // Catch: java.lang.Throwable -> L64
            if (r2 != r3) goto L39
            java.lang.Object r2 = androidx.compose.runtime.RecomposerKt.access$getFramePending$p()     // Catch: java.lang.Throwable -> L64
            access$setPendingFrameContinuation$p(r4, r2)     // Catch: java.lang.Throwable -> L64
            goto L3d
        L39:
            access$setPendingFrameContinuation$p(r4, r1)     // Catch: java.lang.Throwable -> L64
            r1 = 0
        L3d:
            monitor-exit(r5)
            if (r1 == 0) goto L4d
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = kotlin.Result.m6622constructorimpl(r5)
            r1.resumeWith(r5)
        L4d:
            java.lang.Object r5 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L5a
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L5a:
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L61
            return r5
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L64:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        L67:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    public final kotlin.coroutines.Continuation<kotlin.Unit> requestFrameLocked() {
            r4 = this;
            java.lang.Object r0 = r4.pendingFrameContinuation
            boolean r1 = r0 instanceof kotlin.coroutines.Continuation
            if (r1 == 0) goto Lf
            java.lang.Object r1 = androidx.compose.runtime.RecomposerKt.access$getFramePending$p()
            r4.pendingFrameContinuation = r1
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            goto L31
        Lf:
            java.lang.Object r1 = androidx.compose.runtime.RecomposerKt.access$getProduceAnotherFrame$p()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L1b
            r1 = 1
            goto L23
        L1b:
            java.lang.Object r1 = androidx.compose.runtime.RecomposerKt.access$getFramePending$p()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
        L23:
            r2 = 0
            if (r1 == 0) goto L28
        L26:
            r0 = r2
            goto L31
        L28:
            if (r0 != 0) goto L32
            java.lang.Object r0 = androidx.compose.runtime.RecomposerKt.access$getProduceAnotherFrame$p()
            r4.pendingFrameContinuation = r0
            goto L26
        L31:
            return r0
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "invalid pendingFrameContinuation "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final void takeFrameRequestLocked() {
            r2 = this;
            java.lang.Object r0 = r2.pendingFrameContinuation
            java.lang.Object r1 = androidx.compose.runtime.RecomposerKt.access$getFramePending$p()
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 != 0) goto L12
            java.lang.String r0 = "frame not pending"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L12:
            r0 = 0
            r2.pendingFrameContinuation = r0
            return
    }
}
