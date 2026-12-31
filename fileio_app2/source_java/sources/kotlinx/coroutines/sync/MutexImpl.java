package kotlinx.coroutines.sync;
/* compiled from: Mutex.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002+,B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002J\u001b\u0010 \u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J\u001b\u0010\"\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!J\u001e\u0010#\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0014J\u001e\u0010%\u001a\u00020\u00192\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010&\u001a\u00020'H\u0016J\u0012\u0010(\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010)\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010*\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R(\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eRk\u0010\u000f\u001a_\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0010j\u0002`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001cX\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Mutex;", "locked", "", "(Z)V", "isLocked", "()Z", "onLock", "Lkotlinx/coroutines/selects/SelectClause2;", "", "getOnLock$annotations", "()V", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSelectCancellationUnlockConstructor", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "owner", "Lkotlinx/atomicfu/AtomicRef;", "holdsLock", "holdsLockImpl", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "onLockProcessResult", "result", "onLockRegFunction", "toString", "", "tryLock", "tryLockImpl", "unlock", "CancellableContinuationWithOwner", "SelectInstanceWithOwner", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class MutexImpl extends kotlinx.coroutines.sync.SemaphoreImpl implements kotlinx.coroutines.sync.Mutex {
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater owner$FU = null;
    private final kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> onSelectCancellationUnlockConstructor;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object owner;

    /* compiled from: Mutex.kt */
    @kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0001J\u0011\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0097\u0001J\t\u0010\u0017\u001a\u00020\u0002H\u0097\u0001J2\u0010\u0018\u001a\u00020\u00022'\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00020\u001aj\u0002`\u001dH\u0096\u0001J\u001d\u0010\u0018\u001a\u00020\u00022\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010 \u001a\u00020!H\u0096\u0001J:\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0096\u0001ø\u0001\u0000¢\u0006\u0002\u0010)J$\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0007H\u0097\u0001¢\u0006\u0002\u0010,JF\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\u00072#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u0004\u0018\u00010\u00072\u0006\u0010/\u001a\u00020\u0014H\u0097\u0001J\u001a\u00100\u001a\u00020\u0002*\u0002012\u0006\u0010#\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0002\u00102J\u0015\u00103\u001a\u00020\u0002*\u0002012\u0006\u0010/\u001a\u00020\u0014H\u0097\u0001R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0012\u0010\u0011\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner;", "Lkotlinx/coroutines/CancellableContinuation;", "", "Lkotlinx/coroutines/Waiter;", "cont", "Lkotlinx/coroutines/CancellableContinuationImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Lkotlinx/coroutines/CancellableContinuationImpl;Ljava/lang/Object;)V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "isActive", "", "()Z", "isCancelled", "isCompleted", "cancel", "cause", "", "completeResume", "token", "initCancellability", "invokeOnCancellation", "handler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "", "resume", "value", "onCancellation", "(Lkotlin/Unit;Lkotlin/jvm/functions/Function1;)V", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "tryResume", "idempotent", "(Lkotlin/Unit;Ljava/lang/Object;)Ljava/lang/Object;", "(Lkotlin/Unit;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryResumeWithException", "exception", "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/Unit;)V", "resumeUndispatchedWithException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class CancellableContinuationWithOwner implements kotlinx.coroutines.CancellableContinuation<kotlin.Unit>, kotlinx.coroutines.Waiter {
        public final kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> cont;
        public final java.lang.Object owner;
        final /* synthetic */ kotlinx.coroutines.sync.MutexImpl this$0;

        public CancellableContinuationWithOwner(kotlinx.coroutines.sync.MutexImpl r1, kotlinx.coroutines.CancellableContinuationImpl<? super kotlin.Unit> r2, java.lang.Object r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.cont = r2
                r0.owner = r3
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean cancel(java.lang.Throwable r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                boolean r2 = r0.cancel(r2)
                return r2
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void completeResume(java.lang.Object r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.completeResume(r2)
                return
        }

        @Override // kotlin.coroutines.Continuation
        public kotlin.coroutines.CoroutineContext getContext() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                return r0
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void initCancellability() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.initCancellability()
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void invokeOnCancellation(kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.invokeOnCancellation(r2)
                return
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(kotlinx.coroutines.internal.Segment<?> r2, int r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.invokeOnCancellation(r2, r3)
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isActive() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                boolean r0 = r0.isActive()
                return r0
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isCancelled() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                boolean r0 = r0.isCancelled()
                return r0
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isCompleted() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                boolean r0 = r0.isCompleted()
                return r0
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public /* bridge */ /* synthetic */ void resume(kotlin.Unit r1, kotlin.jvm.functions.Function1 r2) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                r0.resume2(r1, r2)
                return
        }

        /* renamed from: resume  reason: avoid collision after fix types in other method */
        public void resume2(kotlin.Unit r3, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r4) {
                r2 = this;
                kotlinx.coroutines.sync.MutexImpl r4 = r2.this$0
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L1d
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r4 = r0.get(r4)
                kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
                if (r4 != r0) goto L17
                goto L1d
            L17:
                java.lang.AssertionError r3 = new java.lang.AssertionError
                r3.<init>()
                throw r3
            L1d:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                kotlinx.coroutines.sync.MutexImpl r0 = r2.this$0
                java.lang.Object r1 = r2.owner
                r4.set(r0, r1)
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r4 = r2.cont
                kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2 r0 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
                kotlinx.coroutines.sync.MutexImpl r1 = r2.this$0
                r0.<init>(r1, r2)
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                r4.resume(r3, r0)
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public /* bridge */ /* synthetic */ void resumeUndispatched(kotlinx.coroutines.CoroutineDispatcher r1, kotlin.Unit r2) {
                r0 = this;
                kotlin.Unit r2 = (kotlin.Unit) r2
                r0.resumeUndispatched2(r1, r2)
                return
        }

        /* renamed from: resumeUndispatched  reason: avoid collision after fix types in other method */
        public void resumeUndispatched2(kotlinx.coroutines.CoroutineDispatcher r2, kotlin.Unit r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.resumeUndispatched(r2, r3)
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resumeUndispatchedWithException(kotlinx.coroutines.CoroutineDispatcher r2, java.lang.Throwable r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.resumeUndispatchedWithException(r2, r3)
                return
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(java.lang.Object r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                r0.resumeWith(r2)
                return
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public /* bridge */ /* synthetic */ java.lang.Object tryResume(kotlin.Unit r1, java.lang.Object r2) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                java.lang.Object r1 = r0.tryResume2(r1, r2)
                return r1
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public /* bridge */ /* synthetic */ java.lang.Object tryResume(kotlin.Unit r1, java.lang.Object r2, kotlin.jvm.functions.Function1 r3) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                java.lang.Object r1 = r0.tryResume2(r1, r2, r3)
                return r1
        }

        /* renamed from: tryResume  reason: avoid collision after fix types in other method */
        public java.lang.Object tryResume2(kotlin.Unit r2, java.lang.Object r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                java.lang.Object r2 = r0.tryResume(r2, r3)
                return r2
        }

        /* renamed from: tryResume  reason: avoid collision after fix types in other method */
        public java.lang.Object tryResume2(kotlin.Unit r3, java.lang.Object r4, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r5) {
                r2 = this;
                kotlinx.coroutines.sync.MutexImpl r5 = r2.this$0
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L1d
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r5 = r0.get(r5)
                kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
                if (r5 != r0) goto L17
                goto L1d
            L17:
                java.lang.AssertionError r3 = new java.lang.AssertionError
                r3.<init>()
                throw r3
            L1d:
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r5 = r2.cont
                kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1 r0 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
                kotlinx.coroutines.sync.MutexImpl r1 = r2.this$0
                r0.<init>(r1, r2)
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                java.lang.Object r3 = r5.tryResume(r3, r4, r0)
                if (r3 == 0) goto L56
                kotlinx.coroutines.sync.MutexImpl r4 = r2.this$0
                boolean r5 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r5 == 0) goto L4b
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r4 = r5.get(r4)
                kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
                if (r4 != r5) goto L45
                goto L4b
            L45:
                java.lang.AssertionError r3 = new java.lang.AssertionError
                r3.<init>()
                throw r3
            L4b:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                kotlinx.coroutines.sync.MutexImpl r5 = r2.this$0
                java.lang.Object r0 = r2.owner
                r4.set(r5, r0)
            L56:
                return r3
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public java.lang.Object tryResumeWithException(java.lang.Throwable r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<kotlin.Unit> r0 = r1.cont
                java.lang.Object r2 = r0.tryResumeWithException(r2)
                return r2
        }
    }

    /* compiled from: Mutex.kt */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001J\u001d\u0010\u000f\u001a\u00020\f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096\u0001J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016R\u0012\u0010\u0007\u001a\u00020\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner;", "Q", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "select", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Lkotlinx/coroutines/selects/SelectInstanceInternal;Ljava/lang/Object;)V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "disposeOnCompletion", "", "disposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "", "selectInRegistrationPhase", "internalResult", "trySelect", "", "clauseObject", "result", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class SelectInstanceWithOwner<Q> implements kotlinx.coroutines.selects.SelectInstanceInternal<Q> {
        public final java.lang.Object owner;
        public final kotlinx.coroutines.selects.SelectInstanceInternal<Q> select;
        final /* synthetic */ kotlinx.coroutines.sync.MutexImpl this$0;

        public SelectInstanceWithOwner(kotlinx.coroutines.sync.MutexImpl r1, kotlinx.coroutines.selects.SelectInstanceInternal<Q> r2, java.lang.Object r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.select = r2
                r0.owner = r3
                return
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public void disposeOnCompletion(kotlinx.coroutines.DisposableHandle r2) {
                r1 = this;
                kotlinx.coroutines.selects.SelectInstanceInternal<Q> r0 = r1.select
                r0.disposeOnCompletion(r2)
                return
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public kotlin.coroutines.CoroutineContext getContext() {
                r1 = this;
                kotlinx.coroutines.selects.SelectInstanceInternal<Q> r0 = r1.select
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                return r0
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(kotlinx.coroutines.internal.Segment<?> r2, int r3) {
                r1 = this;
                kotlinx.coroutines.selects.SelectInstanceInternal<Q> r0 = r1.select
                r0.invokeOnCancellation(r2, r3)
                return
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public void selectInRegistrationPhase(java.lang.Object r4) {
                r3 = this;
                kotlinx.coroutines.sync.MutexImpl r0 = r3.this$0
                boolean r1 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r1 == 0) goto L1d
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r0 = r1.get(r0)
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
                if (r0 != r1) goto L17
                goto L1d
            L17:
                java.lang.AssertionError r4 = new java.lang.AssertionError
                r4.<init>()
                throw r4
            L1d:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                kotlinx.coroutines.sync.MutexImpl r1 = r3.this$0
                java.lang.Object r2 = r3.owner
                r0.set(r1, r2)
                kotlinx.coroutines.selects.SelectInstanceInternal<Q> r0 = r3.select
                r0.selectInRegistrationPhase(r4)
                return
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public boolean trySelect(java.lang.Object r3, java.lang.Object r4) {
                r2 = this;
                kotlinx.coroutines.sync.MutexImpl r0 = r2.this$0
                boolean r1 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r1 == 0) goto L1d
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r0 = r1.get(r0)
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
                if (r0 != r1) goto L17
                goto L1d
            L17:
                java.lang.AssertionError r3 = new java.lang.AssertionError
                r3.<init>()
                throw r3
            L1d:
                kotlinx.coroutines.selects.SelectInstanceInternal<Q> r0 = r2.select
                boolean r3 = r0.trySelect(r3, r4)
                kotlinx.coroutines.sync.MutexImpl r4 = r2.this$0
                if (r3 == 0) goto L30
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.access$getOwner$FU$p()
                java.lang.Object r1 = r2.owner
                r0.set(r4, r1)
            L30:
                return r3
        }
    }

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "owner"
            java.lang.Class<kotlinx.coroutines.sync.MutexImpl> r2 = kotlinx.coroutines.sync.MutexImpl.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            kotlinx.coroutines.sync.MutexImpl.owner$FU = r0
            return
    }

    public MutexImpl(boolean r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0, r2)
            if (r2 == 0) goto L8
            r2 = 0
            goto Lc
        L8:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
        Lc:
            r1.owner = r2
            kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1 r2 = new kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
            r2.<init>(r1)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r1.onSelectCancellationUnlockConstructor = r2
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater access$getOwner$FU$p() {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$lockSuspend(kotlinx.coroutines.sync.MutexImpl r0, java.lang.Object r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.lockSuspend(r1, r2)
            return r0
    }

    public static /* synthetic */ void getOnLock$annotations() {
            return
    }

    private final int holdsLockImpl(java.lang.Object r3) {
            r2 = this;
        L0:
            boolean r0 = r2.isLocked()
            if (r0 != 0) goto L8
            r3 = 0
            return r3
        L8:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            java.lang.Object r0 = r0.get(r2)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
            if (r0 == r1) goto L0
            if (r0 != r3) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 2
        L19:
            return r3
    }

    static /* synthetic */ java.lang.Object lock$suspendImpl(kotlinx.coroutines.sync.MutexImpl r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            boolean r0 = r1.tryLock(r2)
            if (r0 == 0) goto L9
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L9:
            java.lang.Object r1 = r1.lockSuspend(r2, r3)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r2) goto L14
            return r1
        L14:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private final java.lang.Object lockSuspend(java.lang.Object r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)
            kotlinx.coroutines.CancellableContinuationImpl r0 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0)
            kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner r1 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner     // Catch: java.lang.Throwable -> L29
            r1.<init>(r2, r0, r3)     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L29
            r2.acquire(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r3 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L1f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L1f:
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L26
            return r3
        L26:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L29:
            r3 = move-exception
            r0.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
            throw r3
    }

    private final int tryLockImpl(java.lang.Object r4) {
            r3 = this;
        L0:
            boolean r0 = r3.tryAcquire()
            if (r0 == 0) goto L26
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L1f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            java.lang.Object r0 = r0.get(r3)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
            if (r0 != r1) goto L19
            goto L1f
        L19:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L1f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            r0.set(r3, r4)
            r4 = 0
            return r4
        L26:
            r0 = 1
            if (r4 != 0) goto L2a
            return r0
        L2a:
            int r1 = r3.holdsLockImpl(r4)
            r2 = 2
            if (r1 == r0) goto L35
            if (r1 == r2) goto L34
            goto L0
        L34:
            return r0
        L35:
            return r2
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public kotlinx.coroutines.selects.SelectClause2<java.lang.Object, kotlinx.coroutines.sync.Mutex> getOnLock() {
            r5 = this;
            kotlinx.coroutines.selects.SelectClause2Impl r0 = new kotlinx.coroutines.selects.SelectClause2Impl
            kotlinx.coroutines.sync.MutexImpl$onLock$1 r1 = kotlinx.coroutines.sync.MutexImpl$onLock$1.INSTANCE
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = 3
            java.lang.Object r1 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r1, r2)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            kotlinx.coroutines.sync.MutexImpl$onLock$2 r3 = kotlinx.coroutines.sync.MutexImpl$onLock$2.INSTANCE
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object r2 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r3, r2)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r3 = r5.onSelectCancellationUnlockConstructor
            r0.<init>(r5, r1, r2, r3)
            kotlinx.coroutines.selects.SelectClause2 r0 = (kotlinx.coroutines.selects.SelectClause2) r0
            return r0
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean holdsLock(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.holdsLockImpl(r2)
            r0 = 1
            if (r2 != r0) goto L8
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean isLocked() {
            r1 = this;
            int r0 = r1.getAvailablePermits()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public java.lang.Object lock(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r1 = lock$suspendImpl(r0, r1, r2)
            return r1
    }

    protected java.lang.Object onLockProcessResult(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.sync.MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 != 0) goto Lb
            return r2
        Lb:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "This mutex is already locked by the specified owner: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    protected void onLockRegFunction(kotlinx.coroutines.selects.SelectInstance<?> r3, java.lang.Object r4) {
            r2 = this;
            if (r4 == 0) goto L10
            boolean r0 = r2.holdsLock(r4)
            if (r0 == 0) goto L10
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.sync.MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p()
            r3.selectInRegistrationPhase(r4)
            goto L21
        L10:
            kotlinx.coroutines.sync.MutexImpl$SelectInstanceWithOwner r0 = new kotlinx.coroutines.sync.MutexImpl$SelectInstanceWithOwner
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            kotlinx.coroutines.selects.SelectInstanceInternal r3 = (kotlinx.coroutines.selects.SelectInstanceInternal) r3
            r0.<init>(r2, r3, r4)
            kotlinx.coroutines.selects.SelectInstance r0 = (kotlinx.coroutines.selects.SelectInstance) r0
            r2.onAcquireRegFunction(r0, r4)
        L21:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mutex@"
            r0.<init>(r1)
            java.lang.String r1 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "[isLocked="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isLocked()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",owner="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            java.lang.Object r1 = r1.get(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 93
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean tryLock(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.tryLockImpl(r4)
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 == r1) goto L18
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This mutex is already locked by the specified owner: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L31:
            r1 = 0
        L32:
            return r1
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public void unlock(java.lang.Object r4) {
            r3 = this;
        L0:
            boolean r0 = r3.isLocked()
            if (r0 == 0) goto L4e
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.MutexImpl.owner$FU
            java.lang.Object r1 = r0.get(r3)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
            if (r1 == r2) goto L0
            if (r1 == r4) goto L40
            if (r4 != 0) goto L17
            goto L40
        L17:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "This mutex is locked by "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", but "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " is expected"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L40:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.MutexKt.access$getNO_OWNER$p()
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r3, r1, r2)
            if (r0 == 0) goto L0
            r3.release()
            return
        L4e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "This mutex is not locked"
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
    }
}
