package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class j {

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2799d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2800e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2801f = null;
    private volatile java.lang.Object _next;
    private volatile java.lang.Object _prev;
    private volatile java.lang.Object _removedRef;

    static {
            java.lang.String r0 = "_next"
            java.lang.Class<R1.j> r1 = R1.j.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            R1.j.f2799d = r0
            java.lang.String r0 = "_prev"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            R1.j.f2800e = r0
            java.lang.String r0 = "_removedRef"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            R1.j.f2801f = r0
            return
    }

    public j() {
            r0 = this;
            r0.<init>()
            r0._next = r0
            r0._prev = r0
            return
    }

    public final R1.j e() {
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.j.f2800e
            java.lang.Object r1 = r0.get(r9)
            R1.j r1 = (R1.j) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = R1.j.f2799d
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.i()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            if (r6 != 0) goto L2e
            return r3
        L2e:
            boolean r7 = r6 instanceof R1.o
            if (r7 == 0) goto L38
            R1.o r6 = (R1.o) r6
            r6.a(r3)
            goto L0
        L38:
            boolean r7 = r6 instanceof R1.p
            if (r7 == 0) goto L58
            if (r4 == 0) goto L51
            R1.p r6 = (R1.p) r6
            R1.j r6 = r6.f2812a
        L42:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L4a
            r3 = r4
            goto La
        L4a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L42
            goto L0
        L51:
            java.lang.Object r3 = r0.get(r3)
            R1.j r3 = (R1.j) r3
            goto Lb
        L58:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            D1.i.c(r6, r4)
            r4 = r6
            R1.j r4 = (R1.j) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
    }

    public final void f(R1.j r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.j.f2800e
            java.lang.Object r1 = r0.get(r4)
            R1.j r1 = (R1.j) r1
            java.lang.Object r2 = r3.g()
            if (r2 == r4) goto Lf
            return
        Lf:
            boolean r2 = r0.compareAndSet(r4, r1, r3)
            if (r2 == 0) goto L1f
            boolean r0 = r3.i()
            if (r0 == 0) goto L1e
            r4.e()
        L1e:
            return
        L1f:
            java.lang.Object r2 = r0.get(r4)
            if (r2 == r1) goto Lf
            goto L0
    }

    public final java.lang.Object g() {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.j.f2799d
            java.lang.Object r0 = r0.get(r2)
            boolean r1 = r0 instanceof R1.o
            if (r1 != 0) goto Lb
            return r0
        Lb:
            R1.o r0 = (R1.o) r0
            r0.a(r2)
            goto L0
    }

    public final R1.j h() {
            r2 = this;
            java.lang.Object r0 = r2.g()
            boolean r1 = r0 instanceof R1.p
            if (r1 == 0) goto Lc
            r1 = r0
            R1.p r1 = (R1.p) r1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L13
            R1.j r1 = r1.f2812a
            if (r1 != 0) goto L1b
        L13:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            D1.i.c(r0, r1)
            r1 = r0
            R1.j r1 = (R1.j) r1
        L1b:
            return r1
    }

    public boolean i() {
            r1 = this;
            java.lang.Object r0 = r1.g()
            boolean r0 = r0 instanceof R1.p
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            R1.i r8 = new R1.i
            java.lang.String r7 = "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"
            r2 = 1
            java.lang.Class<M1.x> r4 = M1.AbstractC0157x.class
            java.lang.String r6 = "classSimpleName"
            r3 = 0
            r1 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.append(r8)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r9)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
