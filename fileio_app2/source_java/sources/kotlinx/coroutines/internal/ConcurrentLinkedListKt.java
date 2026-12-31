package kotlinx.coroutines.internal;
/* compiled from: ConcurrentLinkedList.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a8\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\tH\u0082\b\u001a!\u0010\r\u001a\u0002H\u000e\"\u000e\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f*\u0002H\u000eH\u0000¢\u0006\u0002\u0010\u0010\u001av\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\u000e\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u0014*\b\u0012\u0004\u0012\u0002H\u00130\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u0002H\u001328\b\b\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u0011H\u0013¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u00130\u001aH\u0080\bø\u0001\u0000\u001aj\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\u000e\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u0014*\u0002H\u00132\u0006\u0010\u0016\u001a\u00020\u001726\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u0011H\u0013¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H\u00130\u001aH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u0014*\b\u0012\u0004\u0012\u0002H\u00130\u00152\u0006\u0010\u001f\u001a\u0002H\u0013H\u0080\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"CLOSED", "Lkotlinx/coroutines/internal/Symbol;", "POINTERS_SHIFT", "", "addConditionally", "", "Lkotlinx/atomicfu/AtomicInt;", "delta", "condition", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "cur", "close", "N", "Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "findSegmentAndMoveForward", "Lkotlinx/coroutines/internal/SegmentOrClosed;", "S", "Lkotlinx/coroutines/internal/Segment;", "Lkotlinx/atomicfu/AtomicRef;", "id", "", "startFrom", "createNewSegment", "Lkotlin/Function2;", "prev", "findSegmentInternal", "(Lkotlinx/coroutines/internal/Segment;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "moveForward", "to", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ConcurrentLinkedListKt {
    private static final kotlinx.coroutines.internal.Symbol CLOSED = null;
    private static final int POINTERS_SHIFT = 16;

    static {
            kotlinx.coroutines.internal.Symbol r0 = new kotlinx.coroutines.internal.Symbol
            java.lang.String r1 = "CLOSED"
            r0.<init>(r1)
            kotlinx.coroutines.internal.ConcurrentLinkedListKt.CLOSED = r0
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.Symbol access$getCLOSED$p() {
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.CLOSED
            return r0
    }

    private static final boolean addConditionally$atomicfu(java.lang.Object r2, java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3, int r4, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r5) {
        L0:
            int r0 = r3.get(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r5.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L16
            r2 = 0
            return r2
        L16:
            int r1 = r0 + r4
            boolean r0 = r3.compareAndSet(r2, r0, r1)
            if (r0 == 0) goto L0
            r2 = 1
            return r2
    }

    private static final boolean addConditionally$atomicfu$array(java.lang.Object r1, java.util.concurrent.atomic.AtomicIntegerArray r2, int r3, int r4, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r5) {
        L0:
            int r1 = r2.get(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r5.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L16
            r1 = 0
            return r1
        L16:
            int r0 = r1 + r4
            boolean r1 = r2.compareAndSet(r3, r1, r0)
            if (r1 == 0) goto L0
            r1 = 1
            return r1
    }

    public static final <N extends kotlinx.coroutines.internal.ConcurrentLinkedListNode<N>> N close(N r2) {
        L0:
            java.lang.Object r0 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.access$getNextOrClosed(r2)
            kotlinx.coroutines.internal.Symbol r1 = access$getCLOSED$p()
            if (r0 != r1) goto Lb
            return r2
        Lb:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r0
            if (r0 != 0) goto L16
            boolean r0 = r2.markAsClosed()
            if (r0 == 0) goto L0
            return r2
        L16:
            r2 = r0
            goto L0
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;JTS;Lkotlin/jvm/functions/Function2<-Ljava/lang/Long;-TS;+TS;>;)Ljava/lang/Object; */
    public static final java.lang.Object findSegmentAndMoveForward$atomicfu(java.lang.Object r7, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8, long r9, kotlinx.coroutines.internal.Segment r11, kotlin.jvm.functions.Function2 r12) {
        L0:
            java.lang.Object r0 = findSegmentInternal(r11, r9, r12)
            boolean r1 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r0)
            if (r1 != 0) goto L3e
            kotlinx.coroutines.internal.Segment r1 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r0)
        Le:
            java.lang.Object r2 = r8.get(r7)
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            long r3 = r2.id
            long r5 = r1.id
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L1d
            goto L3e
        L1d:
            boolean r3 = r1.tryIncPointers$kotlinx_coroutines_core()
            if (r3 != 0) goto L24
            goto L0
        L24:
            boolean r3 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r8, r7, r2, r1)
            if (r3 == 0) goto L34
            boolean r7 = r2.decPointers$kotlinx_coroutines_core()
            if (r7 == 0) goto L3e
            r2.remove()
            goto L3e
        L34:
            boolean r2 = r1.decPointers$kotlinx_coroutines_core()
            if (r2 == 0) goto Le
            r1.remove()
            goto Le
        L3e:
            return r0
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceArray;IJTS;Lkotlin/jvm/functions/Function2<-Ljava/lang/Long;-TS;+TS;>;)Ljava/lang/Object; */
    public static final java.lang.Object findSegmentAndMoveForward$atomicfu$array(java.lang.Object r6, java.util.concurrent.atomic.AtomicReferenceArray r7, int r8, long r9, kotlinx.coroutines.internal.Segment r11, kotlin.jvm.functions.Function2 r12) {
        L0:
            java.lang.Object r6 = findSegmentInternal(r11, r9, r12)
            boolean r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r6)
            if (r0 != 0) goto L3e
            kotlinx.coroutines.internal.Segment r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r6)
        Le:
            java.lang.Object r1 = r7.get(r8)
            kotlinx.coroutines.internal.Segment r1 = (kotlinx.coroutines.internal.Segment) r1
            long r2 = r1.id
            long r4 = r0.id
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L1d
            goto L3e
        L1d:
            boolean r2 = r0.tryIncPointers$kotlinx_coroutines_core()
            if (r2 != 0) goto L24
            goto L0
        L24:
            boolean r2 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r7, r8, r1, r0)
            if (r2 == 0) goto L34
            boolean r7 = r1.decPointers$kotlinx_coroutines_core()
            if (r7 == 0) goto L3e
            r1.remove()
            goto L3e
        L34:
            boolean r1 = r0.decPointers$kotlinx_coroutines_core()
            if (r1 == 0) goto Le
            r0.remove()
            goto Le
        L3e:
            return r6
    }

    public static final <S extends kotlinx.coroutines.internal.Segment<S>> java.lang.Object findSegmentInternal(S r4, long r5, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super S, ? extends S> r7) {
        L0:
            long r0 = r4.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L12
            boolean r0 = r4.isRemoved()
            if (r0 == 0) goto Ld
            goto L12
        Ld:
            java.lang.Object r4 = kotlinx.coroutines.internal.SegmentOrClosed.m8186constructorimpl(r4)
            return r4
        L12:
            r0 = r4
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r0
            java.lang.Object r0 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.access$getNextOrClosed(r0)
            kotlinx.coroutines.internal.Symbol r1 = access$getCLOSED$p()
            if (r0 != r1) goto L26
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.CLOSED
            java.lang.Object r4 = kotlinx.coroutines.internal.SegmentOrClosed.m8186constructorimpl(r4)
            return r4
        L26:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r0
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            if (r0 == 0) goto L2e
        L2c:
            r4 = r0
            goto L0
        L2e:
            long r0 = r4.id
            r2 = 1
            long r0 = r0 + r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r7.invoke(r0, r4)
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            r1 = r0
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r1 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r1
            boolean r1 = r4.trySetNext(r1)
            if (r1 == 0) goto L0
            boolean r1 = r4.isRemoved()
            if (r1 == 0) goto L2c
            r4.remove()
            goto L2c
    }

    private static final void loop$atomicfu(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r2, java.lang.Object r3) {
        L0:
            java.lang.Object r0 = r1.get(r3)
            r2.invoke(r0)
            goto L0
    }

    private static final void loop$atomicfu$array(java.util.concurrent.atomic.AtomicReferenceArray r1, int r2, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3) {
        L0:
            java.lang.Object r0 = r1.get(r2)
            r3.invoke(r0)
            goto L0
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;TS;)Z */
    public static final boolean moveForward$atomicfu(java.lang.Object r5, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6, kotlinx.coroutines.internal.Segment r7) {
        L0:
            java.lang.Object r0 = r6.get(r5)
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            long r1 = r0.id
            long r3 = r7.id
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            if (r1 < 0) goto L10
            return r2
        L10:
            boolean r1 = r7.tryIncPointers$kotlinx_coroutines_core()
            if (r1 != 0) goto L18
            r5 = 0
            return r5
        L18:
            boolean r1 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r6, r5, r0, r7)
            if (r1 == 0) goto L28
            boolean r5 = r0.decPointers$kotlinx_coroutines_core()
            if (r5 == 0) goto L27
            r0.remove()
        L27:
            return r2
        L28:
            boolean r0 = r7.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto L0
            r7.remove()
            goto L0
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceArray;ITS;)Z */
    public static final boolean moveForward$atomicfu$array(java.lang.Object r4, java.util.concurrent.atomic.AtomicReferenceArray r5, int r6, kotlinx.coroutines.internal.Segment r7) {
        L0:
            java.lang.Object r4 = r5.get(r6)
            kotlinx.coroutines.internal.Segment r4 = (kotlinx.coroutines.internal.Segment) r4
            long r0 = r4.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 < 0) goto L10
            return r1
        L10:
            boolean r0 = r7.tryIncPointers$kotlinx_coroutines_core()
            if (r0 != 0) goto L18
            r4 = 0
            return r4
        L18:
            boolean r0 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r5, r6, r4, r7)
            if (r0 == 0) goto L28
            boolean r5 = r4.decPointers$kotlinx_coroutines_core()
            if (r5 == 0) goto L27
            r4.remove()
        L27:
            return r1
        L28:
            boolean r4 = r7.decPointers$kotlinx_coroutines_core()
            if (r4 == 0) goto L0
            r7.remove()
            goto L0
    }
}
