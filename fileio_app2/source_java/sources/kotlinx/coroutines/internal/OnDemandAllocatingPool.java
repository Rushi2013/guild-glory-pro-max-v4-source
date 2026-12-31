package kotlinx.coroutines.internal;
/* compiled from: OnDemandAllocatingPool.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\t\u0010\u0014\u001a\u00020\u0004H\u0082\bJ\r\u0010\u0015\u001a\u00020\r*\u00020\u0004H\u0082\bR\t\u0010\b\u001a\u00020\tX\u0082\u0004R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000bX\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/internal/OnDemandAllocatingPool;", "T", "", "maxCapacity", "", "create", "Lkotlin/Function1;", "(ILkotlin/jvm/functions/Function1;)V", "controlState", "Lkotlinx/atomicfu/AtomicInt;", "elements", "Lkotlinx/atomicfu/AtomicArray;", "allocate", "", "close", "", "stateRepresentation", "", "stateRepresentation$kotlinx_coroutines_core", "toString", "tryForbidNewElements", "isClosed", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class OnDemandAllocatingPool<T> {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater controlState$FU = null;
    @kotlin.jvm.Volatile
    private volatile int controlState;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, T> create;
    private final java.util.concurrent.atomic.AtomicReferenceArray elements;
    private final int maxCapacity;

    static {
            java.lang.Class<kotlinx.coroutines.internal.OnDemandAllocatingPool> r0 = kotlinx.coroutines.internal.OnDemandAllocatingPool.class
            java.lang.String r1 = "controlState"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU = r0
            return
    }

    public OnDemandAllocatingPool(int r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends T> r2) {
            r0 = this;
            r0.<init>()
            r0.maxCapacity = r1
            r0.create = r2
            java.util.concurrent.atomic.AtomicReferenceArray r2 = new java.util.concurrent.atomic.AtomicReferenceArray
            r2.<init>(r1)
            r0.elements = r2
            return
    }

    private final boolean isClosed(int r2) {
            r1 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r0
            if (r2 == 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r3, java.lang.Object r4) {
            r1 = this;
        L0:
            int r0 = r2.get(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.invoke(r0)
            goto L0
    }

    private final int tryForbidNewElements() {
            r4 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
        L2:
            int r1 = r0.get(r4)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto Le
            r0 = 0
            return r0
        Le:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
            r2 = r2 | r1
            boolean r2 = r3.compareAndSet(r4, r1, r2)
            if (r2 == 0) goto L2
            return r1
    }

    public final boolean allocate() {
            r5 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
        L2:
            int r1 = r0.get(r5)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r1
            if (r2 == 0) goto Ld
            r0 = 0
            return r0
        Ld:
            int r2 = r5.maxCapacity
            r3 = 1
            if (r1 < r2) goto L13
            return r3
        L13:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
            int r4 = r1 + 1
            boolean r2 = r2.compareAndSet(r5, r1, r4)
            if (r2 == 0) goto L2
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r5.elements
            kotlin.jvm.functions.Function1<java.lang.Integer, T> r2 = r5.create
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.invoke(r4)
            r0.set(r1, r2)
            return r3
    }

    public final java.util.List<T> close() {
            r5 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
        L2:
            int r1 = r0.get(r5)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            r4 = 0
            if (r3 == 0) goto Lf
            r1 = r4
            goto L18
        Lf:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
            r2 = r2 | r1
            boolean r2 = r3.compareAndSet(r5, r1, r2)
            if (r2 == 0) goto L2
        L18:
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r4, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L49
            r2 = r0
            kotlin.collections.IntIterator r2 = (kotlin.collections.IntIterator) r2
            int r2 = r2.nextInt()
        L3c:
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r5.elements
            r4 = 0
            java.lang.Object r3 = r3.getAndSet(r2, r4)
            if (r3 == 0) goto L3c
            r1.add(r3)
            goto L2f
        L49:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public final java.lang.String stateRepresentation$kotlinx_coroutines_core() {
            r5 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.internal.OnDemandAllocatingPool.controlState$FU
            int r0 = r0.get(r5)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r0
            r2 = 0
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r2, r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L22:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L39
            r3 = r1
            kotlin.collections.IntIterator r3 = (kotlin.collections.IntIterator) r3
            int r3 = r3.nextInt()
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r5.elements
            java.lang.Object r3 = r4.get(r3)
            r2.add(r3)
            goto L22
        L39:
            java.util.List r2 = (java.util.List) r2
            java.lang.String r1 = r2.toString()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r2
            if (r0 == 0) goto L47
            java.lang.String r0 = "[closed]"
            goto L49
        L47:
            java.lang.String r0 = ""
        L49:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OnDemandAllocatingPool("
            r0.<init>(r1)
            java.lang.String r1 = r2.stateRepresentation$kotlinx_coroutines_core()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
