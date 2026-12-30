package U1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class h {

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2985b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2986c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2987d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2988e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2989f = null;
    private volatile int _availablePermits;

    /* renamed from: a  reason: collision with root package name */
    public final A.h0 f2990a;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile java.lang.Object head;
    private volatile java.lang.Object tail;

    static {
            java.lang.String r0 = "head"
            java.lang.Class<U1.h> r1 = U1.h.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            U1.h.f2985b = r0
            java.lang.String r0 = "deqIdx"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            U1.h.f2986c = r0
            java.lang.String r0 = "tail"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            U1.h.f2987d = r0
            java.lang.String r0 = "enqIdx"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            U1.h.f2988e = r0
            java.lang.String r0 = "_availablePermits"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            U1.h.f2989f = r0
            return
    }

    public h(int r7) {
            r6 = this;
            r6.<init>()
            if (r7 < 0) goto L22
            r0 = 1
            if (r7 > r0) goto L22
            U1.j r1 = new U1.j
            r2 = 2
            r3 = 0
            r5 = 0
            r1.<init>(r3, r5, r2)
            r6.head = r1
            r6.tail = r1
            int r0 = r0 - r7
            r6._availablePermits = r0
            A.h0 r7 = new A.h0
            r0 = 10
            r7.<init>(r0, r6)
            r6.f2990a = r7
            return
        L22:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The number of acquired permits should be in 0..1"
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
    }

    public final void a(U1.c r20) {
            r19 = this;
            r0 = r19
            r1 = r20
        L4:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = U1.h.f2989f
            int r2 = r2.getAndDecrement(r0)
            r3 = 1
            if (r2 > r3) goto L4
            r1.m r3 = r1.C0871m.f7018a
            A.h0 r4 = r0.f2990a
            if (r2 <= 0) goto L18
            r1.w(r3, r4)
            goto La8
        L18:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = U1.h.f2987d
            java.lang.Object r5 = r2.get(r0)
            U1.j r5 = (U1.j) r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = U1.h.f2988e
            long r6 = r6.getAndIncrement(r0)
            U1.f r8 = U1.f.f2983l
            int r9 = U1.i.f2996f
            long r9 = (long) r9
            long r9 = r6 / r9
        L2d:
            java.lang.Object r11 = R1.a.b(r5, r9, r8)
            boolean r12 = R1.a.e(r11)
            if (r12 != 0) goto L7d
            R1.s r12 = R1.a.c(r11)
        L3b:
            java.lang.Object r13 = r2.get(r0)
            R1.s r13 = (R1.s) r13
            long r14 = r13.f2815f
            r16 = r8
            r17 = r9
            long r8 = r12.f2815f
            int r8 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r8 < 0) goto L4e
            goto L7d
        L4e:
            boolean r8 = r12.i()
            if (r8 != 0) goto L59
            r8 = r16
            r9 = r17
            goto L2d
        L59:
            boolean r8 = r2.compareAndSet(r0, r13, r12)
            if (r8 == 0) goto L69
            boolean r2 = r13.e()
            if (r2 == 0) goto L7d
            r13.d()
            goto L7d
        L69:
            java.lang.Object r8 = r2.get(r0)
            if (r8 == r13) goto L59
            boolean r8 = r12.e()
            if (r8 == 0) goto L78
            r12.d()
        L78:
            r8 = r16
            r9 = r17
            goto L3b
        L7d:
            R1.s r2 = R1.a.c(r11)
            U1.j r2 = (U1.j) r2
            int r5 = U1.i.f2996f
            long r8 = (long) r5
            long r6 = r6 % r8
            int r5 = (int) r6
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r2.f2997h
        L8a:
            r7 = 0
            boolean r7 = r6.compareAndSet(r5, r7, r1)
            if (r7 == 0) goto L95
            r1.a(r2, r5)
            goto La8
        L95:
            java.lang.Object r7 = r6.get(r5)
            if (r7 == 0) goto L8a
            R1.u r7 = U1.i.f2992b
            R1.u r8 = U1.i.f2993c
        L9f:
            boolean r2 = r6.compareAndSet(r5, r7, r8)
            if (r2 == 0) goto La9
            r1.w(r3, r4)
        La8:
            return
        La9:
            java.lang.Object r2 = r6.get(r5)
            if (r2 == r7) goto L9f
            goto L4
    }

    public final void b() {
            r15 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = U1.h.f2989f
            int r1 = r0.getAndIncrement(r15)
            r2 = 1
            if (r1 >= r2) goto Lde
            if (r1 < 0) goto Lc
            return
        Lc:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = U1.h.f2985b
            java.lang.Object r1 = r0.get(r15)
            U1.j r1 = (U1.j) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = U1.h.f2986c
            long r3 = r3.getAndIncrement(r15)
            int r5 = U1.i.f2996f
            long r5 = (long) r5
            long r5 = r3 / r5
            U1.g r7 = U1.g.f2984l
        L21:
            java.lang.Object r8 = R1.a.b(r1, r5, r7)
            boolean r9 = R1.a.e(r8)
            if (r9 != 0) goto L65
            R1.s r9 = R1.a.c(r8)
        L2f:
            java.lang.Object r10 = r0.get(r15)
            R1.s r10 = (R1.s) r10
            long r11 = r10.f2815f
            long r13 = r9.f2815f
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 < 0) goto L3e
            goto L65
        L3e:
            boolean r11 = r9.i()
            if (r11 != 0) goto L45
            goto L21
        L45:
            boolean r11 = r0.compareAndSet(r15, r10, r9)
            if (r11 == 0) goto L55
            boolean r0 = r10.e()
            if (r0 == 0) goto L65
            r10.d()
            goto L65
        L55:
            java.lang.Object r11 = r0.get(r15)
            if (r11 == r10) goto L45
            boolean r10 = r9.e()
            if (r10 == 0) goto L2f
            r9.d()
            goto L2f
        L65:
            R1.s r0 = R1.a.c(r8)
            U1.j r0 = (U1.j) r0
            r0.a()
            long r7 = r0.f2815f
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r5 = 0
            if (r1 <= 0) goto L77
        L75:
            r2 = r5
            goto Lc3
        L77:
            int r1 = U1.i.f2996f
            long r6 = (long) r1
            long r3 = r3 % r6
            int r1 = (int) r3
            R1.u r3 = U1.i.f2992b
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.f2997h
            java.lang.Object r3 = r0.getAndSet(r1, r3)
            if (r3 != 0) goto Lab
            int r3 = U1.i.f2991a
            r4 = r5
        L89:
            if (r4 >= r3) goto L97
            java.lang.Object r6 = r0.get(r1)
            R1.u r7 = U1.i.f2993c
            if (r6 != r7) goto L94
            goto Lc3
        L94:
            int r4 = r4 + 1
            goto L89
        L97:
            R1.u r4 = U1.i.f2992b
            R1.u r6 = U1.i.f2994d
        L9b:
            boolean r3 = r0.compareAndSet(r1, r4, r6)
            if (r3 == 0) goto La3
            r5 = r2
            goto La9
        La3:
            java.lang.Object r3 = r0.get(r1)
            if (r3 == r4) goto L9b
        La9:
            r2 = r2 ^ r5
            goto Lc3
        Lab:
            R1.u r0 = U1.i.f2995e
            if (r3 != r0) goto Lb0
            goto L75
        Lb0:
            boolean r0 = r3 instanceof M1.InterfaceC0139e
            if (r0 == 0) goto Lc6
            M1.e r3 = (M1.InterfaceC0139e) r3
            r1.m r0 = r1.C0871m.f7018a
            A.h0 r1 = r15.f2990a
            R1.u r0 = r3.x(r0, r1)
            if (r0 == 0) goto L75
            r3.z(r0)
        Lc3:
            if (r2 == 0) goto L0
            return
        Lc6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unexpected: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lde:
            int r1 = r0.get(r15)
            if (r1 <= r2) goto Leb
            boolean r1 = r0.compareAndSet(r15, r1, r2)
            if (r1 != 0) goto Leb
            goto Lde
        Leb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The number of released permits cannot be greater than 1"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
