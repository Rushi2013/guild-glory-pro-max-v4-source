package androidx.compose.foundation;
/* compiled from: MutatorMutex.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J<\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u0010JU\u0010\u0011\u001a\u0002H\n\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\n2\u0006\u0010\u0013\u001a\u0002H\u00122\b\b\u0002\u0010\u000b\u001a\u00020\f2'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u0002H\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014¢\u0006\u0002\b\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0001J\u0017\u0010\u0019\u001a\u00020\u00182\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0086\bJ\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u001bH\u0001R\"\u0010\u0003\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/foundation/MutatorMutex;", "", "()V", "currentMutator", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/MutatorMutex$Mutator;", "Landroidx/compose/foundation/AtomicReference;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "mutate", "R", "priority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mutateWith", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryLock", "", "tryMutate", "Lkotlin/Function0;", "", "tryMutateOrCancel", "mutator", "unlock", "Mutator", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutatorMutex {
    public static final int $stable = 0;
    private final java.util.concurrent.atomic.AtomicReference<androidx.compose.foundation.MutatorMutex.Mutator> currentMutator;
    private final kotlinx.coroutines.sync.Mutex mutex;

    /* compiled from: MutatorMutex.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0000J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/MutatorMutex$Mutator;", "", "priority", "Landroidx/compose/foundation/MutatePriority;", "job", "Lkotlinx/coroutines/Job;", "(Landroidx/compose/foundation/MutatePriority;Lkotlinx/coroutines/Job;)V", "getJob", "()Lkotlinx/coroutines/Job;", "getPriority", "()Landroidx/compose/foundation/MutatePriority;", "canInterrupt", "", "other", "cancel", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Mutator {
        private final kotlinx.coroutines.Job job;
        private final androidx.compose.foundation.MutatePriority priority;

        public Mutator(androidx.compose.foundation.MutatePriority r1, kotlinx.coroutines.Job r2) {
                r0 = this;
                r0.<init>()
                r0.priority = r1
                r0.job = r2
                return
        }

        public final boolean canInterrupt(androidx.compose.foundation.MutatorMutex.Mutator r2) {
                r1 = this;
                androidx.compose.foundation.MutatePriority r0 = r1.priority
                androidx.compose.foundation.MutatePriority r2 = r2.priority
                java.lang.Enum r2 = (java.lang.Enum) r2
                int r2 = r0.compareTo(r2)
                if (r2 < 0) goto Le
                r2 = 1
                goto Lf
            Le:
                r2 = 0
            Lf:
                return r2
        }

        public final void cancel() {
                r2 = this;
                kotlinx.coroutines.Job r0 = r2.job
                androidx.compose.foundation.MutationInterruptedException r1 = new androidx.compose.foundation.MutationInterruptedException
                r1.<init>()
                java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
                r0.cancel(r1)
                return
        }

        public final kotlinx.coroutines.Job getJob() {
                r1 = this;
                kotlinx.coroutines.Job r0 = r1.job
                return r0
        }

        public final androidx.compose.foundation.MutatePriority getPriority() {
                r1 = this;
                androidx.compose.foundation.MutatePriority r0 = r1.priority
                return r0
        }
    }

    static {
            return
    }

    public MutatorMutex() {
            r3 = this;
            r3.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r3.currentMutator = r0
            r0 = 0
            r2 = 1
            kotlinx.coroutines.sync.Mutex r0 = kotlinx.coroutines.sync.MutexKt.Mutex$default(r0, r2, r1)
            r3.mutex = r0
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReference access$getCurrentMutator$p(androidx.compose.foundation.MutatorMutex r0) {
            java.util.concurrent.atomic.AtomicReference<androidx.compose.foundation.MutatorMutex$Mutator> r0 = r0.currentMutator
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.sync.Mutex access$getMutex$p(androidx.compose.foundation.MutatorMutex r0) {
            kotlinx.coroutines.sync.Mutex r0 = r0.mutex
            return r0
    }

    public static final /* synthetic */ void access$tryMutateOrCancel(androidx.compose.foundation.MutatorMutex r0, androidx.compose.foundation.MutatorMutex.Mutator r1) {
            r0.tryMutateOrCancel(r1)
            return
    }

    public static /* synthetic */ java.lang.Object mutate$default(androidx.compose.foundation.MutatorMutex r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function1 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.mutate(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.Object mutateWith$default(androidx.compose.foundation.MutatorMutex r0, java.lang.Object r1, androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function2 r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            if (r5 == 0) goto L6
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.mutateWith(r1, r2, r3, r4)
            return r0
    }

    private final void tryMutateOrCancel(androidx.compose.foundation.MutatorMutex.Mutator r3) {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.foundation.MutatorMutex$Mutator> r0 = r2.currentMutator
            java.lang.Object r0 = r0.get()
            androidx.compose.foundation.MutatorMutex$Mutator r0 = (androidx.compose.foundation.MutatorMutex.Mutator) r0
            if (r0 == 0) goto L19
            boolean r1 = r3.canInterrupt(r0)
            if (r1 == 0) goto L11
            goto L19
        L11:
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Current mutation had a higher priority"
            r3.<init>(r0)
            throw r3
        L19:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.foundation.MutatorMutex$Mutator> r1 = r2.currentMutator
            boolean r1 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r3)
            if (r1 == 0) goto L0
            if (r0 == 0) goto L26
            r0.cancel()
        L26:
            return
    }

    public final <R> java.lang.Object mutate(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super R> r5) {
            r2 = this;
            androidx.compose.foundation.MutatorMutex$mutate$2 r0 = new androidx.compose.foundation.MutatorMutex$mutate$2
            r1 = 0
            r0.<init>(r3, r2, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            return r3
    }

    public final <T, R> java.lang.Object mutateWith(T r8, androidx.compose.foundation.MutatePriority r9, kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10, kotlin.coroutines.Continuation<? super R> r11) {
            r7 = this;
            androidx.compose.foundation.MutatorMutex$mutateWith$2 r6 = new androidx.compose.foundation.MutatorMutex$mutateWith$2
            r5 = 0
            r0 = r6
            r1 = r9
            r2 = r7
            r3 = r10
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r8 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r11)
            return r8
    }

    public final boolean tryLock() {
            r3 = this;
            kotlinx.coroutines.sync.Mutex r0 = r3.mutex
            r1 = 0
            r2 = 1
            boolean r0 = kotlinx.coroutines.sync.Mutex.DefaultImpls.tryLock$default(r0, r1, r2, r1)
            return r0
    }

    public final boolean tryMutate(kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r2 = this;
            boolean r0 = r2.tryLock()
            if (r0 == 0) goto L1f
            r1 = 1
            r3.invoke()     // Catch: java.lang.Throwable -> L14
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.unlock()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            goto L1f
        L14:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.unlock()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
        L1f:
            return r0
    }

    public final void unlock() {
            r3 = this;
            kotlinx.coroutines.sync.Mutex r0 = r3.mutex
            r1 = 0
            r2 = 1
            kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r0, r1, r2, r1)
            return
    }
}
