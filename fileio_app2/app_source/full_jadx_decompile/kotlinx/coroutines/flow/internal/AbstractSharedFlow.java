package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
/* compiled from: AbstractSharedFlow.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00060\u0003j\u0002`\u0004B\u0005¢\u0006\u0002\u0010\u0005J\r\u0010\u0017\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0018J\r\u0010\u0019\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0018J\u001d\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e2\u0006\u0010\u001b\u001a\u00020\tH$¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001e0 H\u0084\bJ\u0015\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010#R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e@BX\u0084\u000e¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "S", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "()V", "_subscriptionCount", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "<set-?>", "", "nCollectors", "getNCollectors", "()I", "nextIndex", "", "slots", "getSlots", "()[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "getSubscriptionCount", "()Lkotlinx/coroutines/flow/StateFlow;", "allocateSlot", "()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "forEachSlotLocked", "", "block", "Lkotlin/Function1;", "freeSlot", "slot", "(Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public abstract class AbstractSharedFlow<S extends kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<?>> {
    private kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow _subscriptionCount;
    private int nCollectors;
    private int nextIndex;
    private S[] slots;

    public AbstractSharedFlow() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int access$getNCollectors(kotlinx.coroutines.flow.internal.AbstractSharedFlow r0) {
            int r0 = r0.nCollectors
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[] access$getSlots(kotlinx.coroutines.flow.internal.AbstractSharedFlow r0) {
            S extends kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<?>[] r0 = r0.slots
            return r0
    }

    protected final S allocateSlot() {
            r4 = this;
            monitor-enter(r4)
            S extends kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<?>[] r0 = r4.slots     // Catch: java.lang.Throwable -> L52
            r1 = 2
            if (r0 != 0) goto Ld
            kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[] r0 = r4.createSlotArray(r1)     // Catch: java.lang.Throwable -> L52
            r4.slots = r0     // Catch: java.lang.Throwable -> L52
            goto L24
        Ld:
            int r2 = r4.nCollectors     // Catch: java.lang.Throwable -> L52
            int r3 = r0.length     // Catch: java.lang.Throwable -> L52
            if (r2 < r3) goto L24
            int r2 = r0.length     // Catch: java.lang.Throwable -> L52
            int r2 = r2 * r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> L52
            r1 = r0
            kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[] r1 = (kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[]) r1     // Catch: java.lang.Throwable -> L52
            r4.slots = r1     // Catch: java.lang.Throwable -> L52
            kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[] r0 = (kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[]) r0     // Catch: java.lang.Throwable -> L52
        L24:
            int r1 = r4.nextIndex     // Catch: java.lang.Throwable -> L52
        L26:
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L52
            if (r2 != 0) goto L30
            kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot r2 = r4.createSlot()     // Catch: java.lang.Throwable -> L52
            r0[r1] = r2     // Catch: java.lang.Throwable -> L52
        L30:
            int r1 = r1 + 1
            int r3 = r0.length     // Catch: java.lang.Throwable -> L52
            if (r1 < r3) goto L36
            r1 = 0
        L36:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> L52
            boolean r3 = r2.allocateLocked(r4)     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L26
            r4.nextIndex = r1     // Catch: java.lang.Throwable -> L52
            int r0 = r4.nCollectors     // Catch: java.lang.Throwable -> L52
            r1 = 1
            int r0 = r0 + r1
            r4.nCollectors = r0     // Catch: java.lang.Throwable -> L52
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r0 = r4._subscriptionCount     // Catch: java.lang.Throwable -> L52
            monitor-exit(r4)
            if (r0 == 0) goto L51
            r0.increment(r1)
        L51:
            return r2
        L52:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
    }

    protected abstract S createSlot();

    protected abstract S[] createSlotArray(int r1);

    protected final void forEachSlotLocked(kotlin.jvm.functions.Function1<? super S, kotlin.Unit> r5) {
            r4 = this;
            int r0 = access$getNCollectors(r4)
            if (r0 != 0) goto L7
            return
        L7:
            kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot[] r0 = access$getSlots(r4)
            if (r0 == 0) goto L1b
            int r1 = r0.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L1b
            r3 = r0[r2]
            if (r3 == 0) goto L18
            r5.invoke(r3)
        L18:
            int r2 = r2 + 1
            goto Lf
        L1b:
            return
    }

    protected final void freeSlot(S r7) {
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.nCollectors     // Catch: java.lang.Throwable -> L33
            r1 = -1
            int r0 = r0 + r1
            r6.nCollectors = r0     // Catch: java.lang.Throwable -> L33
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r2 = r6._subscriptionCount     // Catch: java.lang.Throwable -> L33
            r3 = 0
            if (r0 != 0) goto Le
            r6.nextIndex = r3     // Catch: java.lang.Throwable -> L33
        Le:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)     // Catch: java.lang.Throwable -> L33
            kotlin.coroutines.Continuation[] r7 = r7.freeLocked(r6)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r6)
            int r0 = r7.length
        L19:
            if (r3 >= r0) goto L2d
            r4 = r7[r3]
            if (r4 == 0) goto L2a
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = kotlin.Result.m6622constructorimpl(r5)
            r4.resumeWith(r5)
        L2a:
            int r3 = r3 + 1
            goto L19
        L2d:
            if (r2 == 0) goto L32
            r2.increment(r1)
        L32:
            return
        L33:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
    }

    protected final int getNCollectors() {
            r1 = this;
            int r0 = r1.nCollectors
            return r0
    }

    protected final S[] getSlots() {
            r1 = this;
            S extends kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<?>[] r0 = r1.slots
            return r0
    }

    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getSubscriptionCount() {
            r2 = this;
            monitor-enter(r2)
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r0 = r2._subscriptionCount     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Le
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r0 = new kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow     // Catch: java.lang.Throwable -> L12
            int r1 = r2.nCollectors     // Catch: java.lang.Throwable -> L12
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L12
            r2._subscriptionCount = r0     // Catch: java.lang.Throwable -> L12
        Le:
            monitor-exit(r2)
            kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }
}
