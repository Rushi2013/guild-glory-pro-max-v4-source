package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class b implements O1.f {

    /* renamed from: f  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2383f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2384g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2385h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2386i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2387j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2388k = null;

    /* renamed from: l  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2389l = null;

    /* renamed from: m  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2390m = null;

    /* renamed from: n  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2391n = null;
    private volatile java.lang.Object _closeCause;
    private volatile long bufferEnd;
    private volatile java.lang.Object bufferEndSegment;
    private volatile java.lang.Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* renamed from: d  reason: collision with root package name */
    public final int f2392d;

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2393e;
    private volatile java.lang.Object receiveSegment;
    private volatile long receivers;
    private volatile java.lang.Object sendSegment;
    private volatile long sendersAndCloseStatus;

    static {
            java.lang.String r0 = "sendersAndCloseStatus"
            java.lang.Class<O1.b> r1 = O1.b.class
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            O1.b.f2383f = r0
            java.lang.String r0 = "receivers"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            O1.b.f2384g = r0
            java.lang.String r0 = "bufferEnd"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            O1.b.f2385h = r0
            java.lang.String r0 = "completedExpandBuffersAndPauseFlag"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            O1.b.f2386i = r0
            java.lang.String r0 = "sendSegment"
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            O1.b.f2387j = r0
            java.lang.String r0 = "receiveSegment"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            O1.b.f2388k = r0
            java.lang.String r0 = "bufferEndSegment"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            O1.b.f2389l = r0
            java.lang.String r0 = "_closeCause"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            O1.b.f2390m = r0
            java.lang.String r0 = "closeHandler"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            O1.b.f2391n = r0
            return
    }

    public b(int r7, kotlin.jvm.functions.Function1 r8) {
            r6 = this;
            r6.<init>()
            r6.f2392d = r7
            r6.f2393e = r8
            if (r7 < 0) goto L49
            O1.j r8 = O1.d.f2395a
            if (r7 == 0) goto L1a
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == r8) goto L14
            long r7 = (long) r7
            goto L1c
        L14:
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L1c
        L1a:
            r7 = 0
        L1c:
            r6.bufferEnd = r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = O1.b.f2385h
            long r7 = r7.get(r6)
            r6.completedExpandBuffersAndPauseFlag = r7
            O1.j r7 = new O1.j
            r5 = 3
            r1 = 0
            r3 = 0
            r0 = r7
            r4 = r6
            r0.<init>(r1, r3, r4, r5)
            r6.sendSegment = r7
            r6.receiveSegment = r7
            boolean r8 = r6.w()
            if (r8 == 0) goto L42
            O1.j r7 = O1.d.f2395a
            java.lang.String r8 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>"
            D1.i.c(r7, r8)
        L42:
            r6.bufferEndSegment = r7
            R1.u r7 = O1.d.f2413s
            r6._closeCause = r7
            return
        L49:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid channel capacity: "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = ", should be >=0"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }

    public static boolean B(java.lang.Object r3) {
            boolean r0 = r3 instanceof M1.InterfaceC0139e
            if (r0 == 0) goto L13
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>"
            D1.i.c(r3, r0)
            M1.e r3 = (M1.InterfaceC0139e) r3
            r1.m r0 = r1.C0871m.f7018a
            r1 = 0
            boolean r3 = O1.d.a(r3, r0, r1)
            return r3
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected waiter: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final O1.j b(O1.b r12, long r13, O1.j r15) {
            r12.getClass()
            O1.j r0 = O1.d.f2395a
            O1.c r0 = O1.c.f2394l
        L7:
            java.lang.Object r1 = R1.a.b(r15, r13, r0)
            boolean r2 = R1.a.e(r1)
            if (r2 != 0) goto L4d
            R1.s r2 = R1.a.c(r1)
        L15:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = O1.b.f2387j
            java.lang.Object r4 = r3.get(r12)
            R1.s r4 = (R1.s) r4
            long r5 = r4.f2815f
            long r7 = r2.f2815f
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L26
            goto L4d
        L26:
            boolean r5 = r2.i()
            if (r5 != 0) goto L2d
            goto L7
        L2d:
            boolean r5 = r3.compareAndSet(r12, r4, r2)
            if (r5 == 0) goto L3d
            boolean r0 = r4.e()
            if (r0 == 0) goto L4d
            r4.d()
            goto L4d
        L3d:
            java.lang.Object r5 = r3.get(r12)
            if (r5 == r4) goto L2d
            boolean r3 = r2.e()
            if (r3 == 0) goto L15
            r2.d()
            goto L15
        L4d:
            boolean r0 = R1.a.e(r1)
            r2 = 0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = O1.b.f2384g
            if (r0 == 0) goto L6b
            r12.h()
            int r13 = O1.d.f2396b
            long r13 = (long) r13
            long r0 = r15.f2815f
            long r0 = r0 * r13
            long r12 = r3.get(r12)
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto Lac
            r15.a()
            goto Lac
        L6b:
            R1.s r15 = R1.a.c(r1)
            O1.j r15 = (O1.j) r15
            long r0 = r15.f2815f
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 <= 0) goto Lab
            int r13 = O1.d.f2396b
            long r13 = (long) r13
            long r13 = r13 * r0
        L7b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = O1.b.f2383f
            long r6 = r4.get(r12)
            r8 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r8 = r8 & r6
            int r5 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r5 < 0) goto L8c
            goto L9b
        L8c:
            r5 = 60
            long r10 = r6 >> r5
            int r10 = (int) r10
            long r10 = (long) r10
            long r10 = r10 << r5
            long r8 = r8 + r10
            r5 = r12
            boolean r4 = r4.compareAndSet(r5, r6, r8)
            if (r4 == 0) goto L7b
        L9b:
            int r13 = O1.d.f2396b
            long r13 = (long) r13
            long r0 = r0 * r13
            long r12 = r3.get(r12)
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto Lac
            r15.a()
            goto Lac
        Lab:
            r2 = r15
        Lac:
            return r2
    }

    public static final void c(O1.b r2, java.lang.Object r3, M1.C0140f r4) {
            kotlin.jvm.functions.Function1 r0 = r2.f2393e
            if (r0 == 0) goto L10
            r1 = 0
            M1.o r3 = R1.a.a(r0, r3, r1)
            if (r3 == 0) goto L10
            v1.i r0 = r4.f2007h
            M1.AbstractC0157x.k(r3, r0)
        L10:
            java.lang.Throwable r2 = r2.q()
            r1.i r2 = Y.d.O(r2)
            r4.r(r2)
            return
    }

    public static final int d(O1.b r4, O1.j r5, int r6, java.lang.Object r7, long r8, java.lang.Object r10, boolean r11) {
            r4.getClass()
            r5.m(r6, r7)
            if (r11 == 0) goto Ld
            int r4 = r4.D(r5, r6, r7, r8, r10, r11)
            goto L5b
        Ld:
            java.lang.Object r0 = r5.k(r6)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L31
            boolean r0 = r4.e(r8)
            if (r0 == 0) goto L25
            R1.u r0 = O1.d.f2398d
            boolean r0 = r5.j(r2, r6, r0)
            if (r0 == 0) goto L57
            r4 = r1
            goto L5b
        L25:
            if (r10 != 0) goto L29
            r4 = 3
            goto L5b
        L29:
            boolean r0 = r5.j(r2, r6, r10)
            if (r0 == 0) goto L57
            r4 = 2
            goto L5b
        L31:
            boolean r3 = r0 instanceof M1.s0
            if (r3 == 0) goto L57
            r5.m(r6, r2)
            boolean r4 = r4.A(r0, r7)
            if (r4 == 0) goto L45
            R1.u r4 = O1.d.f2403i
            r5.n(r6, r4)
            r4 = 0
            goto L5b
        L45:
            R1.u r4 = O1.d.f2405k
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r5.f2420i
            int r8 = r6 * 2
            int r8 = r8 + r1
            java.lang.Object r7 = r7.getAndSet(r8, r4)
            if (r7 == r4) goto L55
            r5.l(r6, r1)
        L55:
            r4 = 5
            goto L5b
        L57:
            int r4 = r4.D(r5, r6, r7, r8, r10, r11)
        L5b:
            return r4
    }

    public static void s(O1.b r7) {
            r7.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2386i
            r1 = 1
            long r1 = r0.addAndGet(r7, r1)
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r1 = r1 & r3
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L1e
        L14:
            long r1 = r0.get(r7)
            long r1 = r1 & r3
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L1e
            goto L14
        L1e:
            return
    }

    public final boolean A(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            boolean r0 = r6 instanceof O1.a
            r1 = 0
            if (r0 == 0) goto L2a
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>"
            D1.i.c(r6, r0)
            O1.a r6 = (O1.a) r6
            M1.f r0 = r6.f2381e
            D1.i.b(r0)
            r6.f2381e = r1
            r6.f2380d = r7
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O1.b r6 = r6.f2382f
            kotlin.jvm.functions.Function1 r6 = r6.f2393e
            if (r6 == 0) goto L25
            P.h r1 = new P.h
            v1.i r3 = r0.f2007h
            r4 = 1
            r1.<init>(r6, r7, r3, r4)
        L25:
            boolean r6 = O1.d.a(r0, r2, r1)
            goto L48
        L2a:
            boolean r0 = r6 instanceof M1.InterfaceC0139e
            if (r0 == 0) goto L49
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>"
            D1.i.c(r6, r0)
            M1.e r6 = (M1.InterfaceC0139e) r6
            kotlin.jvm.functions.Function1 r0 = r5.f2393e
            if (r0 == 0) goto L44
            v1.i r1 = r6.l()
            P.h r2 = new P.h
            r3 = 1
            r2.<init>(r0, r7, r1, r3)
            r1 = r2
        L44:
            boolean r6 = O1.d.a(r6, r7, r1)
        L48:
            return r6
        L49:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected receiver type: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public final java.lang.Object C(O1.j r9, int r10, long r11, java.lang.Object r13) {
            r8 = this;
            java.lang.Object r0 = r9.k(r10)
            r1 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r9.f2420i
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = O1.b.f2383f
            if (r0 != 0) goto L2a
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 < 0) goto L43
            if (r13 != 0) goto L1e
            R1.u r9 = O1.d.f2408n
            return r9
        L1e:
            boolean r0 = r9.j(r0, r10, r13)
            if (r0 == 0) goto L43
            r8.l()
            R1.u r9 = O1.d.f2407m
            return r9
        L2a:
            R1.u r6 = O1.d.f2398d
            if (r0 != r6) goto L43
            R1.u r6 = O1.d.f2403i
            boolean r0 = r9.j(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            int r11 = r10 * 2
            java.lang.Object r11 = r2.get(r11)
            r9.m(r10, r1)
            return r11
        L43:
            java.lang.Object r0 = r9.k(r10)
            if (r0 == 0) goto Lbe
            R1.u r6 = O1.d.f2399e
            if (r0 != r6) goto L4f
            goto Lbe
        L4f:
            R1.u r6 = O1.d.f2398d
            if (r0 != r6) goto L69
            R1.u r6 = O1.d.f2403i
            boolean r0 = r9.j(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            int r11 = r10 * 2
            java.lang.Object r11 = r2.get(r11)
            r9.m(r10, r1)
            goto Le5
        L69:
            R1.u r6 = O1.d.f2404j
            if (r0 != r6) goto L71
            R1.u r11 = O1.d.f2409o
            goto Le5
        L71:
            R1.u r7 = O1.d.f2402h
            if (r0 != r7) goto L79
            R1.u r11 = O1.d.f2409o
            goto Le5
        L79:
            R1.u r7 = O1.d.f2406l
            if (r0 != r7) goto L83
            r8.l()
            R1.u r11 = O1.d.f2409o
            goto Le5
        L83:
            R1.u r7 = O1.d.f2401g
            if (r0 == r7) goto L43
            R1.u r7 = O1.d.f2400f
            boolean r7 = r9.j(r0, r10, r7)
            if (r7 == 0) goto L43
            boolean r11 = r0 instanceof O1.r
            if (r11 == 0) goto L97
            O1.r r0 = (O1.r) r0
            M1.s0 r0 = r0.f2423a
        L97:
            boolean r12 = B(r0)
            if (r12 == 0) goto Laf
            R1.u r11 = O1.d.f2403i
            r9.n(r10, r11)
            r8.l()
            int r11 = r10 * 2
            java.lang.Object r11 = r2.get(r11)
            r9.m(r10, r1)
            goto Le5
        Laf:
            r9.n(r10, r6)
            r9.h()
            if (r11 == 0) goto Lba
            r8.l()
        Lba:
            R1.u r9 = O1.d.f2409o
            r11 = r9
            goto Le5
        Lbe:
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 >= 0) goto Ld5
            R1.u r6 = O1.d.f2402h
            boolean r0 = r9.j(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            R1.u r11 = O1.d.f2409o
            goto Le5
        Ld5:
            if (r13 != 0) goto Lda
            R1.u r11 = O1.d.f2408n
            goto Le5
        Lda:
            boolean r0 = r9.j(r0, r10, r13)
            if (r0 == 0) goto L43
            r8.l()
            R1.u r11 = O1.d.f2407m
        Le5:
            return r11
    }

    public final int D(O1.j r6, int r7, java.lang.Object r8, long r9, java.lang.Object r11, boolean r12) {
            r5 = this;
        L0:
            java.lang.Object r0 = r6.k(r7)
            r1 = 1
            r2 = 4
            r3 = 0
            if (r0 != 0) goto L34
            boolean r0 = r5.e(r9)
            if (r0 == 0) goto L1a
            if (r12 != 0) goto L1a
            R1.u r0 = O1.d.f2398d
            boolean r0 = r6.j(r3, r7, r0)
            if (r0 == 0) goto L0
            return r1
        L1a:
            if (r12 == 0) goto L28
            R1.u r0 = O1.d.f2404j
            boolean r0 = r6.j(r3, r7, r0)
            if (r0 == 0) goto L0
            r6.h()
            return r2
        L28:
            if (r11 != 0) goto L2c
            r6 = 3
            return r6
        L2c:
            boolean r0 = r6.j(r3, r7, r11)
            if (r0 == 0) goto L0
            r6 = 2
            return r6
        L34:
            R1.u r4 = O1.d.f2399e
            if (r0 != r4) goto L41
            R1.u r2 = O1.d.f2398d
            boolean r0 = r6.j(r0, r7, r2)
            if (r0 == 0) goto L0
            return r1
        L41:
            R1.u r9 = O1.d.f2405k
            r10 = 5
            if (r0 != r9) goto L4a
            r6.m(r7, r3)
            return r10
        L4a:
            R1.u r11 = O1.d.f2402h
            if (r0 != r11) goto L52
            r6.m(r7, r3)
            return r10
        L52:
            R1.u r11 = O1.d.f2406l
            if (r0 != r11) goto L5d
            r6.m(r7, r3)
            r5.h()
            return r2
        L5d:
            r6.m(r7, r3)
            boolean r11 = r0 instanceof O1.r
            if (r11 == 0) goto L68
            O1.r r0 = (O1.r) r0
            M1.s0 r0 = r0.f2423a
        L68:
            boolean r8 = r5.A(r0, r8)
            if (r8 == 0) goto L75
            R1.u r8 = O1.d.f2403i
            r6.n(r7, r8)
            r10 = 0
            goto L83
        L75:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r6.f2420i
            int r11 = r7 * 2
            int r11 = r11 + r1
            java.lang.Object r8 = r8.getAndSet(r11, r9)
            if (r8 == r9) goto L83
            r6.l(r7, r1)
        L83:
            return r10
    }

    public final void E(long r19) {
            r18 = this;
            r6 = r18
            boolean r0 = r18.w()
            if (r0 == 0) goto L9
            return
        L9:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = O1.b.f2385h
            long r0 = r7.get(r6)
            int r0 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r0 <= 0) goto L9
            int r0 = O1.d.f2397c
            r8 = 0
            r1 = r8
        L17:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = O1.b.f2386i
            r10 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            if (r1 >= r0) goto L39
            long r2 = r7.get(r6)
            long r4 = r9.get(r6)
            long r4 = r4 & r10
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L36
            long r4 = r7.get(r6)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L36
            return
        L36:
            int r1 = r1 + 1
            goto L17
        L39:
            long r2 = r9.get(r6)
            long r0 = r2 & r10
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r4 = r12 + r0
            r0 = r9
            r1 = r18
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L39
        L4c:
            long r0 = r7.get(r6)
            long r2 = r9.get(r6)
            long r4 = r2 & r10
            long r14 = r2 & r12
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L60
            r14 = 1
            goto L61
        L60:
            r14 = r8
        L61:
            int r15 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r15 != 0) goto L7d
            long r15 = r7.get(r6)
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 != 0) goto L7d
        L6d:
            long r2 = r9.get(r6)
            long r4 = r2 & r10
            r0 = r9
            r1 = r18
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L6d
            return
        L7d:
            if (r14 != 0) goto L4c
            long r4 = r4 + r12
            r0 = r9
            r1 = r18
            r0.compareAndSet(r1, r2, r4)
            goto L4c
    }

    @Override // O1.p
    public final void a(java.util.concurrent.CancellationException r2) {
            r1 = this;
            if (r2 != 0) goto L9
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Channel was cancelled"
            r2.<init>(r0)
        L9:
            r0 = 1
            r1.f(r2, r0)
            return
    }

    public final boolean e(long r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2385h
            long r0 = r0.get(r4)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L1b
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2384g
            long r0 = r0.get(r4)
            int r2 = r4.f2392d
            long r2 = (long) r2
            long r0 = r0 + r2
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L19
            goto L1b
        L19:
            r5 = 0
            goto L1c
        L1b:
            r5 = 1
        L1c:
            return r5
    }

    public final boolean f(java.lang.Throwable r14, boolean r15) {
            r13 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = O1.b.f2383f
            r10 = 1
            if (r15 == 0) goto L24
        Lc:
            long r5 = r9.get(r13)
            long r3 = r5 >> r0
            int r3 = (int) r3
            if (r3 != 0) goto L24
            long r3 = r5 & r1
            O1.j r7 = O1.d.f2395a
            long r7 = (long) r10
            long r7 = r7 << r0
            long r7 = r7 + r3
            r3 = r9
            r4 = r13
            boolean r3 = r3.compareAndSet(r4, r5, r7)
            if (r3 == 0) goto Lc
        L24:
            R1.u r3 = O1.d.f2413s
        L26:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = O1.b.f2390m
            boolean r5 = r4.compareAndSet(r13, r3, r14)
            if (r5 == 0) goto L30
            r11 = r10
            goto L38
        L30:
            java.lang.Object r4 = r4.get(r13)
            if (r4 == r3) goto L26
            r14 = 0
            r11 = r14
        L38:
            r12 = 3
            if (r15 == 0) goto L4e
        L3b:
            long r5 = r9.get(r13)
            long r14 = r5 & r1
            long r3 = (long) r12
            long r3 = r3 << r0
            long r7 = r3 + r14
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L3b
            goto L6e
        L4e:
            long r5 = r9.get(r13)
            long r14 = r5 >> r0
            int r14 = (int) r14
            if (r14 == 0) goto L61
            if (r14 == r10) goto L5a
            goto L6e
        L5a:
            long r14 = r5 & r1
            long r3 = (long) r12
        L5d:
            long r3 = r3 << r0
            long r3 = r3 + r14
            r7 = r3
            goto L66
        L61:
            long r14 = r5 & r1
            r3 = 2
            long r3 = (long) r3
            goto L5d
        L66:
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L4e
        L6e:
            r13.h()
            if (r11 == 0) goto L9d
        L73:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = O1.b.f2391n
            java.lang.Object r15 = r14.get(r13)
            if (r15 != 0) goto L7e
            R1.u r0 = O1.d.f2411q
            goto L80
        L7e:
            R1.u r0 = O1.d.f2412r
        L80:
            boolean r1 = r14.compareAndSet(r13, r15, r0)
            if (r1 == 0) goto L96
            if (r15 != 0) goto L89
            goto L9d
        L89:
            D1.w.d(r10, r15)
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            java.lang.Throwable r14 = r13.o()
            r15.invoke(r14)
            goto L9d
        L96:
            java.lang.Object r1 = r14.get(r13)
            if (r1 == r15) goto L80
            goto L73
        L9d:
            return r11
    }

    public final O1.j g(long r13) {
            r12 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2389l
            java.lang.Object r0 = r0.get(r12)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = O1.b.f2387j
            java.lang.Object r1 = r1.get(r12)
            O1.j r1 = (O1.j) r1
            long r2 = r1.f2815f
            r4 = r0
            O1.j r4 = (O1.j) r4
            long r4 = r4.f2815f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1a
            r0 = r1
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = O1.b.f2388k
            java.lang.Object r1 = r1.get(r12)
            O1.j r1 = (O1.j) r1
            long r2 = r1.f2815f
            r4 = r0
            O1.j r4 = (O1.j) r4
            long r4 = r4.f2815f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L2e
            r0 = r1
        L2e:
            R1.c r0 = (R1.c) r0
        L30:
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.c.f2782d
            java.lang.Object r1 = r1.get(r0)
            R1.u r2 = R1.a.f2776b
            r3 = 0
            if (r1 != r2) goto L3f
            goto L4b
        L3f:
            R1.c r1 = (R1.c) r1
            if (r1 != 0) goto L131
        L43:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.c.f2782d
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L129
        L4b:
            O1.j r0 = (O1.j) r0
            boolean r1 = r12.v()
            r2 = -1
            r4 = 1
            if (r1 == 0) goto La3
            r1 = r0
        L56:
            int r5 = O1.d.f2396b
            int r5 = r5 - r4
        L59:
            r6 = -1
            if (r2 >= r5) goto L8f
            int r8 = O1.d.f2396b
            long r8 = (long) r8
            long r10 = r1.f2815f
            long r10 = r10 * r8
            long r8 = (long) r5
            long r10 = r10 + r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = O1.b.f2384g
            long r8 = r8.get(r12)
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 >= 0) goto L71
        L6f:
            r10 = r6
            goto L9c
        L71:
            java.lang.Object r8 = r1.k(r5)
            if (r8 == 0) goto L81
            R1.u r9 = O1.d.f2399e
            if (r8 != r9) goto L7c
            goto L81
        L7c:
            R1.u r9 = O1.d.f2398d
            if (r8 != r9) goto L8c
            goto L9c
        L81:
            R1.u r9 = O1.d.f2406l
            boolean r8 = r1.j(r8, r5, r9)
            if (r8 == 0) goto L71
            r1.h()
        L8c:
            int r5 = r5 + (-1)
            goto L59
        L8f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = R1.c.f2783e
            java.lang.Object r1 = r5.get(r1)
            R1.c r1 = (R1.c) r1
            O1.j r1 = (O1.j) r1
            if (r1 != 0) goto L56
            goto L6f
        L9c:
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r1 == 0) goto La3
            r12.j(r10)
        La3:
            r1 = r0
        La4:
            if (r1 == 0) goto L107
            int r5 = O1.d.f2396b
            int r5 = r5 - r4
        La9:
            if (r2 >= r5) goto Lfc
            int r6 = O1.d.f2396b
            long r6 = (long) r6
            long r8 = r1.f2815f
            long r8 = r8 * r6
            long r6 = (long) r5
            long r8 = r8 + r6
            int r6 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r6 < 0) goto L107
        Lb7:
            java.lang.Object r6 = r1.k(r5)
            if (r6 == 0) goto Lee
            R1.u r7 = O1.d.f2399e
            if (r6 != r7) goto Lc2
            goto Lee
        Lc2:
            boolean r7 = r6 instanceof O1.r
            if (r7 == 0) goto Lda
            R1.u r7 = O1.d.f2406l
            boolean r7 = r1.j(r6, r5, r7)
            if (r7 == 0) goto Lb7
            O1.r r6 = (O1.r) r6
            M1.s0 r6 = r6.f2423a
            java.lang.Object r3 = R1.a.f(r3, r6)
            r1.l(r5, r4)
            goto Lf9
        Lda:
            boolean r7 = r6 instanceof M1.s0
            if (r7 == 0) goto Lf9
            R1.u r7 = O1.d.f2406l
            boolean r7 = r1.j(r6, r5, r7)
            if (r7 == 0) goto Lb7
            java.lang.Object r3 = R1.a.f(r3, r6)
            r1.l(r5, r4)
            goto Lf9
        Lee:
            R1.u r7 = O1.d.f2406l
            boolean r6 = r1.j(r6, r5, r7)
            if (r6 == 0) goto Lb7
            r1.h()
        Lf9:
            int r5 = r5 + (-1)
            goto La9
        Lfc:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = R1.c.f2783e
            java.lang.Object r1 = r5.get(r1)
            R1.c r1 = (R1.c) r1
            O1.j r1 = (O1.j) r1
            goto La4
        L107:
            if (r3 == 0) goto L128
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto L113
            M1.s0 r3 = (M1.s0) r3
            r12.z(r3, r4)
            goto L128
        L113:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r4
        L11a:
            if (r2 >= r13) goto L128
            java.lang.Object r14 = r3.get(r13)
            M1.s0 r14 = (M1.s0) r14
            r12.z(r14, r4)
            int r13 = r13 + (-1)
            goto L11a
        L128:
            return r0
        L129:
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L43
            goto L30
        L131:
            r0 = r1
            goto L30
    }

    public final void h() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2383f
            long r0 = r0.get(r3)
            r2 = 0
            r3.u(r0, r2)
            return
    }

    @Override // O1.p
    public final java.lang.Object i() {
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2384g
            long r1 = r0.get(r15)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = O1.b.f2383f
            long r4 = r3.get(r15)
            r6 = 1
            boolean r7 = r15.u(r4, r6)
            if (r7 == 0) goto L1d
            java.lang.Throwable r0 = r15.o()
            O1.g r1 = new O1.g
            r1.<init>(r0)
            return r1
        L1d:
            r7 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r7
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            O1.h r2 = O1.i.f2418a
            if (r1 < 0) goto L2a
            return r2
        L2a:
            R1.u r1 = O1.d.f2405k
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = O1.b.f2388k
            java.lang.Object r4 = r4.get(r15)
            O1.j r4 = (O1.j) r4
        L34:
            long r7 = r3.get(r15)
            boolean r5 = r15.u(r7, r6)
            if (r5 == 0) goto L48
            java.lang.Throwable r0 = r15.o()
            O1.g r1 = new O1.g
            r1.<init>(r0)
            goto L9c
        L48:
            long r13 = r0.getAndIncrement(r15)
            int r5 = O1.d.f2396b
            long r7 = (long) r5
            long r9 = r13 / r7
            long r7 = r13 % r7
            int r5 = (int) r7
            long r7 = r4.f2815f
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L62
            O1.j r7 = r15.n(r9, r4)
            if (r7 != 0) goto L61
            goto L34
        L61:
            r4 = r7
        L62:
            r7 = r15
            r8 = r4
            r9 = r5
            r10 = r13
            r12 = r1
            java.lang.Object r7 = r7.C(r8, r9, r10, r12)
            R1.u r8 = O1.d.f2407m
            if (r7 != r8) goto L83
            boolean r0 = r1 instanceof M1.s0
            if (r0 == 0) goto L76
            M1.s0 r1 = (M1.s0) r1
            goto L77
        L76:
            r1 = 0
        L77:
            if (r1 == 0) goto L7c
            r1.a(r4, r5)
        L7c:
            r15.E(r13)
            r4.h()
            goto L9b
        L83:
            R1.u r5 = O1.d.f2409o
            if (r7 != r5) goto L93
            long r7 = r15.r()
            int r5 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r5 >= 0) goto L34
            r4.a()
            goto L34
        L93:
            R1.u r0 = O1.d.f2408n
            if (r7 == r0) goto L9d
            r4.a()
            r2 = r7
        L9b:
            r1 = r2
        L9c:
            return r1
        L9d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
    }

    public final void j(long r11) {
            r10 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2388k
            java.lang.Object r0 = r0.get(r10)
            O1.j r0 = (O1.j) r0
        L8:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = O1.b.f2384g
            long r8 = r1.get(r10)
            int r2 = r10.f2392d
            long r2 = (long) r2
            long r2 = r2 + r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = O1.b.f2385h
            long r4 = r4.get(r10)
            long r2 = java.lang.Math.max(r2, r4)
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 >= 0) goto L21
            return
        L21:
            r2 = 1
            long r5 = r8 + r2
            r2 = r10
            r3 = r8
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L8
            int r1 = O1.d.f2396b
            long r1 = (long) r1
            long r3 = r8 / r1
            long r1 = r8 % r1
            int r1 = (int) r1
            long r5 = r0.f2815f
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L43
            O1.j r2 = r10.n(r3, r0)
            if (r2 != 0) goto L42
            goto L8
        L42:
            r0 = r2
        L43:
            r7 = 0
            r2 = r10
            r3 = r0
            r4 = r1
            r5 = r8
            java.lang.Object r1 = r2.C(r3, r4, r5, r7)
            R1.u r2 = O1.d.f2409o
            if (r1 != r2) goto L5c
            long r1 = r10.r()
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto L8
            r0.a()
            goto L8
        L5c:
            r0.a()
            kotlin.jvm.functions.Function1 r2 = r10.f2393e
            if (r2 == 0) goto L8
            r3 = 0
            M1.o r1 = R1.a.a(r2, r1, r3)
            if (r1 != 0) goto L6b
            goto L8
        L6b:
            throw r1
    }

    @Override // O1.p
    public final java.lang.Object k(x1.i r18) {
            r17 = this;
            r7 = r17
            r0 = 1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = O1.b.f2388k
            java.lang.Object r1 = r8.get(r7)
            O1.j r1 = (O1.j) r1
        Lb:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = O1.b.f2383f
            long r2 = r9.get(r7)
            boolean r2 = r7.u(r2, r0)
            if (r2 != 0) goto L136
            java.util.concurrent.atomic.AtomicLongFieldUpdater r10 = O1.b.f2384g
            long r11 = r10.getAndIncrement(r7)
            int r2 = O1.d.f2396b
            long r2 = (long) r2
            long r4 = r11 / r2
            long r2 = r11 % r2
            int r13 = (int) r2
            long r2 = r1.f2815f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L34
            O1.j r2 = r7.n(r4, r1)
            if (r2 != 0) goto L32
            goto Lb
        L32:
            r14 = r2
            goto L35
        L34:
            r14 = r1
        L35:
            r6 = 0
            r1 = r17
            r2 = r14
            r3 = r13
            r4 = r11
            java.lang.Object r1 = r1.C(r2, r3, r4, r6)
            R1.u r15 = O1.d.f2407m
            java.lang.String r6 = "unexpected"
            if (r1 == r15) goto L12f
            R1.u r4 = O1.d.f2409o
            if (r1 != r4) goto L56
            long r1 = r17.r()
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 >= 0) goto L54
            r14.a()
        L54:
            r1 = r14
            goto Lb
        L56:
            R1.u r2 = O1.d.f2408n
            if (r1 != r2) goto L12b
            v1.d r1 = Y.h.w(r18)
            M1.f r5 = M1.AbstractC0157x.j(r1)
            r1 = r17
            r2 = r14
            r3 = r13
            r0 = r4
            r18 = r5
            r4 = r11
            r16 = r6
            r6 = r18
            java.lang.Object r1 = r1.C(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L124
            if (r1 != r15) goto L7b
            r15 = r18
            r15.a(r14, r13)     // Catch: java.lang.Throwable -> L8f
            goto L11f
        L7b:
            r15 = r18
            kotlin.jvm.functions.Function1 r6 = r7.f2393e
            v1.i r4 = r15.f2007h
            if (r1 != r0) goto L10e
            long r0 = r17.r()     // Catch: java.lang.Throwable -> L8f
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 >= 0) goto L92
            r14.a()     // Catch: java.lang.Throwable -> L8f
            goto L92
        L8f:
            r0 = move-exception
            goto L127
        L92:
            java.lang.Object r0 = r8.get(r7)     // Catch: java.lang.Throwable -> L8f
            O1.j r0 = (O1.j) r0     // Catch: java.lang.Throwable -> L8f
        L98:
            long r1 = r9.get(r7)     // Catch: java.lang.Throwable -> L8f
            r3 = 1
            boolean r1 = r7.u(r1, r3)     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto Lb0
            java.lang.Throwable r0 = r17.p()     // Catch: java.lang.Throwable -> L8f
            r1.i r0 = Y.d.O(r0)     // Catch: java.lang.Throwable -> L8f
            r15.r(r0)     // Catch: java.lang.Throwable -> L8f
            goto L11f
        Lb0:
            long r11 = r10.getAndIncrement(r7)     // Catch: java.lang.Throwable -> L8f
            int r1 = O1.d.f2396b     // Catch: java.lang.Throwable -> L8f
            long r1 = (long) r1     // Catch: java.lang.Throwable -> L8f
            long r13 = r11 / r1
            long r1 = r11 % r1
            int r8 = (int) r1     // Catch: java.lang.Throwable -> L8f
            long r1 = r0.f2815f     // Catch: java.lang.Throwable -> L8f
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 == 0) goto Lca
            O1.j r1 = r7.n(r13, r0)     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto Lc9
            goto L98
        Lc9:
            r0 = r1
        Lca:
            r1 = r17
            r2 = r0
            r3 = r8
            r13 = r4
            r4 = r11
            r14 = r6
            r6 = r15
            java.lang.Object r1 = r1.C(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L8f
            R1.u r2 = O1.d.f2407m     // Catch: java.lang.Throwable -> L8f
            if (r1 != r2) goto Lde
            r15.a(r0, r8)     // Catch: java.lang.Throwable -> L8f
            goto L11f
        Lde:
            R1.u r2 = O1.d.f2409o     // Catch: java.lang.Throwable -> L8f
            if (r1 != r2) goto Lf0
            long r1 = r17.r()     // Catch: java.lang.Throwable -> L8f
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 >= 0) goto Led
            r0.a()     // Catch: java.lang.Throwable -> L8f
        Led:
            r4 = r13
            r6 = r14
            goto L98
        Lf0:
            R1.u r2 = O1.d.f2408n     // Catch: java.lang.Throwable -> L8f
            if (r1 == r2) goto L106
            r0.a()     // Catch: java.lang.Throwable -> L8f
            if (r14 == 0) goto L101
            P.h r0 = new P.h     // Catch: java.lang.Throwable -> L8f
            r2 = 1
            r0.<init>(r14, r1, r13, r2)     // Catch: java.lang.Throwable -> L8f
            r13 = r0
            goto L102
        L101:
            r13 = 0
        L102:
            r15.w(r1, r13)     // Catch: java.lang.Throwable -> L8f
            goto L11f
        L106:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L8f
            r1 = r16
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8f
            throw r0     // Catch: java.lang.Throwable -> L8f
        L10e:
            r13 = r4
            r0 = r6
            r14.a()     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto L11d
            P.h r2 = new P.h     // Catch: java.lang.Throwable -> L8f
            r3 = 1
            r2.<init>(r0, r1, r13, r3)     // Catch: java.lang.Throwable -> L8f
            r13 = r2
            goto L102
        L11d:
            r13 = 0
            goto L102
        L11f:
            java.lang.Object r1 = r15.p()
            goto L12e
        L124:
            r0 = move-exception
            r15 = r18
        L127:
            r15.B()
            throw r0
        L12b:
            r14.a()
        L12e:
            return r1
        L12f:
            r1 = r6
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L136:
            java.lang.Throwable r0 = r17.p()
            int r1 = R1.t.f2816a
            throw r0
    }

    public final void l() {
            r16 = this;
            r6 = r16
            boolean r0 = r16.w()
            if (r0 == 0) goto L9
            return
        L9:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = O1.b.f2389l
            java.lang.Object r0 = r7.get(r6)
            O1.j r0 = (O1.j) r0
            r8 = r0
        L12:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2385h
            long r9 = r0.getAndIncrement(r6)
            int r0 = O1.d.f2396b
            long r0 = (long) r0
            long r0 = r9 / r0
            long r2 = r16.r()
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L38
            long r2 = r8.f2815f
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L34
            R1.c r2 = r8.b()
            if (r2 == 0) goto L34
            r6.x(r0, r8)
        L34:
            s(r16)
            return
        L38:
            long r2 = r8.f2815f
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lda
            O1.c r2 = O1.c.f2394l
        L40:
            java.lang.Object r3 = R1.a.b(r8, r0, r2)
            boolean r4 = R1.a.e(r3)
            if (r4 != 0) goto L84
            R1.s r4 = R1.a.c(r3)
        L4e:
            java.lang.Object r5 = r7.get(r6)
            R1.s r5 = (R1.s) r5
            long r11 = r5.f2815f
            long r13 = r4.f2815f
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 < 0) goto L5d
            goto L84
        L5d:
            boolean r11 = r4.i()
            if (r11 != 0) goto L64
            goto L40
        L64:
            boolean r11 = r7.compareAndSet(r6, r5, r4)
            if (r11 == 0) goto L74
            boolean r2 = r5.e()
            if (r2 == 0) goto L84
            r5.d()
            goto L84
        L74:
            java.lang.Object r11 = r7.get(r6)
            if (r11 == r5) goto L64
            boolean r5 = r4.e()
            if (r5 == 0) goto L4e
            r4.d()
            goto L4e
        L84:
            boolean r2 = R1.a.e(r3)
            r11 = 0
            if (r2 == 0) goto L95
            r16.h()
            r6.x(r0, r8)
            s(r16)
            goto Ld5
        L95:
            R1.s r2 = R1.a.c(r3)
            O1.j r2 = (O1.j) r2
            long r3 = r2.f2815f
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld4
            r0 = 1
            long r12 = r9 + r0
            int r0 = O1.d.f2396b
            long r0 = (long) r0
            long r14 = r3 * r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2385h
            r1 = r16
            r2 = r12
            r4 = r14
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto Ld0
            long r14 = r14 - r9
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2386i
            long r1 = r0.addAndGet(r6, r14)
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r1 = r1 & r3
            r12 = 0
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto Ld5
        Lc6:
            long r1 = r0.get(r6)
            long r1 = r1 & r3
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto Ld5
            goto Lc6
        Ld0:
            s(r16)
            goto Ld5
        Ld4:
            r11 = r2
        Ld5:
            if (r11 != 0) goto Ld9
            goto L12
        Ld9:
            r8 = r11
        Lda:
            int r0 = O1.d.f2396b
            long r0 = (long) r0
            long r0 = r9 % r0
            int r0 = (int) r0
            java.lang.Object r1 = r8.k(r0)
            boolean r2 = r1 instanceof M1.s0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = O1.b.f2384g
            if (r2 == 0) goto L110
            long r4 = r3.get(r6)
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 < 0) goto L110
            R1.u r2 = O1.d.f2401g
            boolean r2 = r8.j(r1, r0, r2)
            if (r2 == 0) goto L110
            boolean r1 = B(r1)
            if (r1 == 0) goto L107
            R1.u r1 = O1.d.f2398d
            r8.n(r0, r1)
            goto L195
        L107:
            R1.u r1 = O1.d.f2404j
            r8.n(r0, r1)
            r8.h()
            goto L151
        L110:
            java.lang.Object r1 = r8.k(r0)
            boolean r2 = r1 instanceof M1.s0
            if (r2 == 0) goto L14d
            long r4 = r3.get(r6)
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L130
            O1.r r2 = new O1.r
            r4 = r1
            M1.s0 r4 = (M1.s0) r4
            r2.<init>(r4)
            boolean r1 = r8.j(r1, r0, r2)
            if (r1 == 0) goto L110
            goto L195
        L130:
            R1.u r2 = O1.d.f2401g
            boolean r2 = r8.j(r1, r0, r2)
            if (r2 == 0) goto L110
            boolean r1 = B(r1)
            if (r1 == 0) goto L144
            R1.u r1 = O1.d.f2398d
            r8.n(r0, r1)
            goto L195
        L144:
            R1.u r1 = O1.d.f2404j
            r8.n(r0, r1)
            r8.h()
            goto L151
        L14d:
            R1.u r2 = O1.d.f2404j
            if (r1 != r2) goto L156
        L151:
            s(r16)
            goto L12
        L156:
            if (r1 != 0) goto L161
            R1.u r2 = O1.d.f2399e
            boolean r1 = r8.j(r1, r0, r2)
            if (r1 == 0) goto L110
            goto L195
        L161:
            R1.u r2 = O1.d.f2398d
            if (r1 != r2) goto L166
            goto L195
        L166:
            R1.u r2 = O1.d.f2402h
            if (r1 == r2) goto L195
            R1.u r2 = O1.d.f2403i
            if (r1 == r2) goto L195
            R1.u r2 = O1.d.f2405k
            if (r1 != r2) goto L173
            goto L195
        L173:
            R1.u r2 = O1.d.f2406l
            if (r1 != r2) goto L178
            goto L195
        L178:
            R1.u r2 = O1.d.f2400f
            if (r1 != r2) goto L17d
            goto L110
        L17d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected cell state: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L195:
            s(r16)
            return
    }

    @Override // O1.q
    public java.lang.Object m(java.lang.Object r23) {
            r22 = this;
            r8 = r22
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = O1.b.f2383f
            long r0 = r9.get(r8)
            r10 = 0
            boolean r2 = r8.u(r0, r10)
            r11 = 1
            r12 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r2 == 0) goto L17
            r0 = r10
            goto L1d
        L17:
            long r0 = r0 & r12
            boolean r0 = r8.e(r0)
            r0 = r0 ^ r11
        L1d:
            O1.h r14 = O1.i.f2418a
            if (r0 == 0) goto L22
            return r14
        L22:
            R1.u r15 = O1.d.f2404j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2387j
            java.lang.Object r0 = r0.get(r8)
            O1.j r0 = (O1.j) r0
        L2c:
            long r1 = r9.getAndIncrement(r8)
            long r16 = r1 & r12
            boolean r18 = r8.u(r1, r10)
            int r7 = O1.d.f2396b
            long r1 = (long) r7
            long r3 = r16 / r1
            long r1 = r16 % r1
            int r6 = (int) r1
            long r1 = r0.f2815f
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L59
            O1.j r1 = b(r8, r3, r0)
            if (r1 != 0) goto L57
            if (r18 == 0) goto L2c
            java.lang.Throwable r0 = r22.q()
            O1.g r14 = new O1.g
            r14.<init>(r0)
            goto Ld6
        L57:
            r4 = r1
            goto L5a
        L59:
            r4 = r0
        L5a:
            r0 = r22
            r1 = r4
            r2 = r6
            r3 = r23
            r19 = r4
            r4 = r16
            r20 = r6
            r6 = r15
            r21 = r7
            r7 = r18
            int r0 = d(r0, r1, r2, r3, r4, r6, r7)
            r1.m r1 = r1.C0871m.f7018a
            if (r0 == 0) goto Ld0
            if (r0 == r11) goto Lce
            r1 = 2
            if (r0 == r1) goto La7
            r1 = 3
            if (r0 == r1) goto L9f
            r1 = 4
            if (r0 == r1) goto L88
            r1 = 5
            if (r0 == r1) goto L82
            goto L85
        L82:
            r19.a()
        L85:
            r0 = r19
            goto L2c
        L88:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2384g
            long r0 = r0.get(r8)
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r0 >= 0) goto L95
            r19.a()
        L95:
            java.lang.Throwable r0 = r22.q()
            O1.g r14 = new O1.g
            r14.<init>(r0)
            goto Ld6
        L9f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
        La7:
            if (r18 == 0) goto Lb6
            r19.h()
            java.lang.Throwable r0 = r22.q()
            O1.g r14 = new O1.g
            r14.<init>(r0)
            goto Ld6
        Lb6:
            boolean r0 = r15 instanceof M1.s0
            if (r0 == 0) goto Lbd
            M1.s0 r15 = (M1.s0) r15
            goto Lbe
        Lbd:
            r15 = 0
        Lbe:
            if (r15 == 0) goto Lc8
            int r6 = r20 + r21
            r0 = r19
            r15.a(r0, r6)
            goto Lca
        Lc8:
            r0 = r19
        Lca:
            r0.h()
            goto Ld6
        Lce:
            r14 = r1
            goto Ld6
        Ld0:
            r0 = r19
            r0.a()
            goto Lce
        Ld6:
            return r14
    }

    public final O1.j n(long r12, O1.j r14) {
            r11 = this;
            O1.j r0 = O1.d.f2395a
            O1.c r0 = O1.c.f2394l
        L4:
            java.lang.Object r1 = R1.a.b(r14, r12, r0)
            boolean r2 = R1.a.e(r1)
            if (r2 != 0) goto L4a
            R1.s r2 = R1.a.c(r1)
        L12:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = O1.b.f2388k
            java.lang.Object r4 = r3.get(r11)
            R1.s r4 = (R1.s) r4
            long r5 = r4.f2815f
            long r7 = r2.f2815f
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L23
            goto L4a
        L23:
            boolean r5 = r2.i()
            if (r5 != 0) goto L2a
            goto L4
        L2a:
            boolean r5 = r3.compareAndSet(r11, r4, r2)
            if (r5 == 0) goto L3a
            boolean r0 = r4.e()
            if (r0 == 0) goto L4a
            r4.d()
            goto L4a
        L3a:
            java.lang.Object r5 = r3.get(r11)
            if (r5 == r4) goto L2a
            boolean r3 = r2.e()
            if (r3 == 0) goto L12
            r2.d()
            goto L12
        L4a:
            boolean r0 = R1.a.e(r1)
            r2 = 0
            if (r0 == 0) goto L67
            r11.h()
            int r12 = O1.d.f2396b
            long r12 = (long) r12
            long r0 = r14.f2815f
            long r0 = r0 * r12
            long r12 = r11.r()
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto Le3
            r14.a()
            goto Le3
        L67:
            R1.s r14 = R1.a.c(r1)
            O1.j r14 = (O1.j) r14
            boolean r0 = r11.w()
            long r3 = r14.f2815f
            if (r0 != 0) goto Lb7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2385h
            long r0 = r0.get(r11)
            int r5 = O1.d.f2396b
            long r5 = (long) r5
            long r0 = r0 / r5
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 > 0) goto Lb7
        L83:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2389l
            java.lang.Object r1 = r0.get(r11)
            R1.s r1 = (R1.s) r1
            long r5 = r1.f2815f
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lb7
            boolean r5 = r14.i()
            if (r5 == 0) goto Lb7
        L97:
            boolean r5 = r0.compareAndSet(r11, r1, r14)
            if (r5 == 0) goto La7
            boolean r0 = r1.e()
            if (r0 == 0) goto Lb7
            r1.d()
            goto Lb7
        La7:
            java.lang.Object r5 = r0.get(r11)
            if (r5 == r1) goto L97
            boolean r0 = r14.e()
            if (r0 == 0) goto L83
            r14.d()
            goto L83
        Lb7:
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 <= 0) goto Le2
            int r12 = O1.d.f2396b
            long r12 = (long) r12
            long r12 = r12 * r3
        Lbf:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = O1.b.f2384g
            long r7 = r5.get(r11)
            int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r0 < 0) goto Lca
            goto Ld2
        Lca:
            r6 = r11
            r9 = r12
            boolean r0 = r5.compareAndSet(r6, r7, r9)
            if (r0 == 0) goto Lbf
        Ld2:
            int r12 = O1.d.f2396b
            long r12 = (long) r12
            long r3 = r3 * r12
            long r12 = r11.r()
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 >= 0) goto Le3
            r14.a()
            goto Le3
        Le2:
            r2 = r14
        Le3:
            return r2
    }

    public final java.lang.Throwable o() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2390m
            java.lang.Object r0 = r0.get(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            return r0
    }

    public final java.lang.Throwable p() {
            r2 = this;
            java.lang.Throwable r0 = r2.o()
            if (r0 != 0) goto Ld
            O1.k r0 = new O1.k
            java.lang.String r1 = "Channel was closed"
            r0.<init>(r1)
        Ld:
            return r0
    }

    public final java.lang.Throwable q() {
            r2 = this;
            java.lang.Throwable r0 = r2.o()
            if (r0 != 0) goto Ld
            O1.l r0 = new O1.l
            java.lang.String r1 = "Channel was closed"
            r0.<init>(r1)
        Ld:
            return r0
    }

    public final long r() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2383f
            long r0 = r0.get(r4)
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r0 = r0 & r2
            return r0
    }

    @Override // O1.q
    public java.lang.Object t(java.lang.Object r27, v1.d r28) {
            r26 = this;
            r9 = r26
            r0 = r27
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = O1.b.f2387j
            java.lang.Object r1 = r10.get(r9)
            O1.j r1 = (O1.j) r1
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = O1.b.f2383f
            long r2 = r11.getAndIncrement(r9)
            r12 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r14 = r2 & r12
            r8 = 0
            boolean r16 = r9.u(r2, r8)
            int r7 = O1.d.f2396b
            long r2 = (long) r7
            long r4 = r14 / r2
            long r2 = r14 % r2
            int r6 = (int) r2
            long r2 = r1.f2815f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r1.m r3 = r1.C0871m.f7018a
            w1.a r12 = w1.a.f7763d
            if (r2 == 0) goto L43
            O1.j r2 = b(r9, r4, r1)
            if (r2 != 0) goto L41
            if (r16 == 0) goto Lc
            java.lang.Object r0 = r26.y(r27, r28)
            if (r0 != r12) goto L1e2
        L3e:
            r3 = r0
            goto L1e2
        L41:
            r13 = r2
            goto L44
        L43:
            r13 = r1
        L44:
            r19 = 0
            r1 = r26
            r2 = r13
            r5 = r3
            r3 = r6
            r4 = r27
            r21 = r5
            r20 = r6
            r5 = r14
            r22 = r7
            r7 = r19
            r0 = r8
            r8 = r16
            int r1 = d(r1, r2, r3, r4, r5, r7, r8)
            if (r1 == 0) goto L1dd
            r8 = 1
            if (r1 == r8) goto L8b
            r7 = 2
            if (r1 == r7) goto L1cc
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = O1.b.f2384g
            r6 = 5
            r4 = 4
            r3 = 3
            if (r1 == r3) goto L8f
            if (r1 == r4) goto L78
            if (r1 == r6) goto L71
            goto L74
        L71:
            r13.a()
        L74:
            r0 = r27
            r1 = r13
            goto Lc
        L78:
            long r0 = r5.get(r9)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 >= 0) goto L83
            r13.a()
        L83:
            java.lang.Object r3 = r26.y(r27, r28)
            if (r3 != r12) goto L8b
            goto L1e2
        L8b:
            r3 = r21
            goto L1e2
        L8f:
            v1.d r1 = Y.h.w(r28)
            M1.f r2 = M1.AbstractC0157x.j(r1)
            r16 = 0
            r1 = r26
            r28 = r2
            r2 = r13
            r3 = r20
            r0 = r4
            r4 = r27
            r23 = r5
            r5 = r14
            r0 = r7
            r7 = r28
            r0 = r8
            r8 = r16
            int r1 = d(r1, r2, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L13f
            if (r1 == 0) goto L1b4
            if (r1 == r0) goto L176
            r2 = 2
            if (r1 == r2) goto L1aa
            r2 = 4
            if (r1 == r2) goto L193
            java.lang.String r14 = "unexpected"
            r15 = 5
            if (r1 != r15) goto L18b
            r13.a()     // Catch: java.lang.Throwable -> L13f
            java.lang.Object r1 = r10.get(r9)     // Catch: java.lang.Throwable -> L13f
            O1.j r1 = (O1.j) r1     // Catch: java.lang.Throwable -> L13f
        Lc8:
            long r2 = r11.getAndIncrement(r9)     // Catch: java.lang.Throwable -> L13f
            r16 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r24 = r2 & r16
            r4 = 0
            boolean r10 = r9.u(r2, r4)     // Catch: java.lang.Throwable -> L13f
            int r13 = O1.d.f2396b     // Catch: java.lang.Throwable -> L13f
            long r2 = (long) r13     // Catch: java.lang.Throwable -> L13f
            long r5 = r24 / r2
            long r2 = r24 % r2
            int r8 = (int) r2     // Catch: java.lang.Throwable -> L13f
            long r2 = r1.f2815f     // Catch: java.lang.Throwable -> L13f
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L10d
            O1.j r2 = b(r9, r5, r1)     // Catch: java.lang.Throwable -> L109
            if (r2 != 0) goto L101
            if (r10 == 0) goto Lfe
            r7 = r27
            r5 = r28
            c(r9, r7, r5)     // Catch: java.lang.Throwable -> Lfa
            r2 = r5
        Lf6:
            r3 = r21
            goto L1bc
        Lfa:
            r0 = move-exception
        Lfb:
            r2 = r5
            goto L1c8
        Lfe:
            r7 = r27
            goto Lc8
        L101:
            r7 = r27
            r5 = r28
            r18 = r4
            r6 = r2
            goto L114
        L109:
            r0 = move-exception
            r5 = r28
            goto Lfb
        L10d:
            r7 = r27
            r5 = r28
            r18 = r4
            r6 = r1
        L114:
            r1 = r26
            r2 = r6
            r3 = r8
            r4 = r27
            r28 = r5
            r19 = r6
            r5 = r24
            r7 = r28
            r20 = r8
            r8 = r10
            int r1 = d(r1, r2, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L13f
            if (r1 == 0) goto L17e
            if (r1 == r0) goto L176
            r2 = 2
            if (r1 == r2) goto L164
            r3 = 3
            if (r1 == r3) goto L159
            r4 = 4
            if (r1 == r4) goto L144
            if (r1 == r15) goto L139
            goto L13c
        L139:
            r19.a()     // Catch: java.lang.Throwable -> L13f
        L13c:
            r1 = r19
            goto Lc8
        L13f:
            r0 = move-exception
            r2 = r28
            goto L1c8
        L144:
            r0 = r23
            long r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L13f
            int r0 = (r24 > r0 ? 1 : (r24 == r0 ? 0 : -1))
            if (r0 >= 0) goto L151
            r19.a()     // Catch: java.lang.Throwable -> L13f
        L151:
            r1 = r27
            r2 = r28
        L155:
            c(r9, r1, r2)     // Catch: java.lang.Throwable -> L161
            goto Lf6
        L159:
            r2 = r28
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L161
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L161
            throw r0     // Catch: java.lang.Throwable -> L161
        L161:
            r0 = move-exception
            goto L1c8
        L164:
            r1 = r27
            r2 = r28
            if (r10 == 0) goto L16e
            r19.h()     // Catch: java.lang.Throwable -> L161
            goto L155
        L16e:
            int r8 = r20 + r13
            r1 = r19
            r2.a(r1, r8)     // Catch: java.lang.Throwable -> L161
            goto Lf6
        L176:
            r2 = r28
            r3 = r21
            r2.r(r3)     // Catch: java.lang.Throwable -> L161
            goto L1bc
        L17e:
            r2 = r28
            r1 = r19
            r3 = r21
            r1.a()     // Catch: java.lang.Throwable -> L161
        L187:
            r2.r(r3)     // Catch: java.lang.Throwable -> L161
            goto L1bc
        L18b:
            r2 = r28
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L161
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L161
            throw r0     // Catch: java.lang.Throwable -> L161
        L193:
            r1 = r27
            r2 = r28
            r3 = r21
            r0 = r23
            long r4 = r0.get(r9)     // Catch: java.lang.Throwable -> L161
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 >= 0) goto L1a6
            r13.a()     // Catch: java.lang.Throwable -> L161
        L1a6:
            c(r9, r1, r2)     // Catch: java.lang.Throwable -> L161
            goto L1bc
        L1aa:
            r2 = r28
            r3 = r21
            int r6 = r20 + r22
            r2.a(r13, r6)     // Catch: java.lang.Throwable -> L161
            goto L1bc
        L1b4:
            r2 = r28
            r3 = r21
            r13.a()     // Catch: java.lang.Throwable -> L161
            goto L187
        L1bc:
            java.lang.Object r0 = r2.p()
            if (r0 != r12) goto L1c3
            goto L1c4
        L1c3:
            r0 = r3
        L1c4:
            if (r0 != r12) goto L1e2
            goto L3e
        L1c8:
            r2.B()
            throw r0
        L1cc:
            r1 = r27
            r3 = r21
            if (r16 == 0) goto L1e2
            r13.h()
            java.lang.Object r0 = r26.y(r27, r28)
            if (r0 != r12) goto L1e2
            goto L3e
        L1dd:
            r3 = r21
            r13.a()
        L1e2:
            return r3
    }

    public final java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2383f
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r2 = (int) r2
            r3 = 2
            r4 = 3
            if (r2 == r3) goto L1e
            if (r2 == r4) goto L18
            goto L23
        L18:
            java.lang.String r2 = "cancelled,"
            r1.append(r2)
            goto L23
        L1e:
            java.lang.String r2 = "closed,"
            r1.append(r2)
        L23:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r2.<init>(r5)
            int r5 = r0.f2392d
            r2.append(r5)
            r5 = 44
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = "data=["
            r1.append(r2)
            O1.j[] r2 = new O1.j[r4]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = O1.b.f2388k
            java.lang.Object r4 = r4.get(r0)
            r6 = 0
            r2[r6] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = O1.b.f2387j
            java.lang.Object r4 = r4.get(r0)
            r7 = 1
            r2[r7] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = O1.b.f2389l
            java.lang.Object r4 = r4.get(r0)
            r2[r3] = r4
            java.util.List r2 = s1.m.H(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L69:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L7e
            java.lang.Object r4 = r2.next()
            r8 = r4
            O1.j r8 = (O1.j) r8
            O1.j r9 = O1.d.f2395a
            if (r8 == r9) goto L69
            r3.add(r4)
            goto L69
        L7e:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1d8
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L93
            goto Lad
        L93:
            r4 = r3
            O1.j r4 = (O1.j) r4
            long r8 = r4.f2815f
        L98:
            java.lang.Object r4 = r2.next()
            r10 = r4
            O1.j r10 = (O1.j) r10
            long r10 = r10.f2815f
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto La7
            r3 = r4
            r8 = r10
        La7:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L98
        Lad:
            O1.j r3 = (O1.j) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2384g
            long r10 = r2.get(r0)
            long r12 = r16.r()
        Lb9:
            int r2 = O1.d.f2396b
            r4 = r6
        Lbc:
            if (r4 >= r2) goto L19a
            long r8 = r3.f2815f
            int r14 = O1.d.f2396b
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto Lce
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L1a3
        Lce:
            java.lang.Object r15 = r3.k(r4)
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r3.f2420i
            int r7 = r4 * 2
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r15 instanceof M1.InterfaceC0139e
            if (r7 == 0) goto Lf4
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto Le8
            if (r14 < 0) goto Le8
            java.lang.String r7 = "receive"
            goto L163
        Le8:
            if (r14 >= 0) goto Lf0
            if (r7 < 0) goto Lf0
            java.lang.String r7 = "send"
            goto L163
        Lf0:
            java.lang.String r7 = "cont"
            goto L163
        Lf4:
            boolean r7 = r15 instanceof O1.r
            if (r7 == 0) goto L10c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r7.<init>(r8)
            r7.append(r15)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L163
        L10c:
            R1.u r7 = O1.d.f2400f
            boolean r7 = D1.i.a(r15, r7)
            if (r7 == 0) goto L116
            r7 = 1
            goto L11c
        L116:
            R1.u r7 = O1.d.f2401g
            boolean r7 = D1.i.a(r15, r7)
        L11c:
            if (r7 == 0) goto L121
            java.lang.String r7 = "resuming_sender"
            goto L163
        L121:
            if (r15 != 0) goto L125
            r7 = 1
            goto L12b
        L125:
            R1.u r7 = O1.d.f2399e
            boolean r7 = r15.equals(r7)
        L12b:
            if (r7 == 0) goto L12f
            r7 = 1
            goto L135
        L12f:
            R1.u r7 = O1.d.f2403i
            boolean r7 = D1.i.a(r15, r7)
        L135:
            if (r7 == 0) goto L139
            r7 = 1
            goto L13f
        L139:
            R1.u r7 = O1.d.f2402h
            boolean r7 = D1.i.a(r15, r7)
        L13f:
            if (r7 == 0) goto L143
            r7 = 1
            goto L149
        L143:
            R1.u r7 = O1.d.f2405k
            boolean r7 = D1.i.a(r15, r7)
        L149:
            if (r7 == 0) goto L14d
            r7 = 1
            goto L153
        L14d:
            R1.u r7 = O1.d.f2404j
            boolean r7 = D1.i.a(r15, r7)
        L153:
            if (r7 == 0) goto L157
            r7 = 1
            goto L15d
        L157:
            R1.u r7 = O1.d.f2406l
            boolean r7 = D1.i.a(r15, r7)
        L15d:
            if (r7 != 0) goto L194
            java.lang.String r7 = r15.toString()
        L163:
            if (r6 == 0) goto L182
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            r8.append(r7)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r6 = "),"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r1.append(r6)
            goto L194
        L182:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
        L194:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto Lbc
        L19a:
            R1.c r2 = r3.b()
            r3 = r2
            O1.j r3 = (O1.j) r3
            if (r3 != 0) goto L1d4
        L1a3:
            int r2 = r1.length()
            if (r2 == 0) goto L1cc
            int r2 = L1.g.r0(r1)
            char r2 = r1.charAt(r2)
            if (r2 != r5) goto L1c2
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            java.lang.StringBuilder r2 = r1.deleteCharAt(r2)
            java.lang.String r3 = "this.deleteCharAt(index)"
            D1.i.d(r2, r3)
        L1c2:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L1cc:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Char sequence is empty."
            r1.<init>(r2)
            throw r1
        L1d4:
            r6 = 0
            r7 = 1
            goto Lb9
        L1d8:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }

    public final boolean u(long r19, boolean r21) {
            r18 = this;
            r6 = r18
            r0 = 60
            long r0 = r19 >> r0
            int r0 = (int) r0
            r7 = 0
            if (r0 == 0) goto L199
            r8 = 1
            if (r0 == r8) goto L199
            r1 = 2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = O1.b.f2384g
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == r1) goto L10a
            r1 = 3
            if (r0 != r1) goto Lfa
            long r0 = r19 & r2
            O1.j r0 = r6.g(r0)
            r1 = 0
            r2 = r1
            r3 = r2
        L23:
            int r4 = O1.d.f2396b
            int r4 = r4 - r8
        L26:
            r5 = -1
            if (r5 >= r4) goto Lc6
            int r10 = O1.d.f2396b
            long r10 = (long) r10
            long r12 = r0.f2815f
            long r12 = r12 * r10
            long r10 = (long) r4
            long r12 = r12 + r10
        L31:
            java.lang.Object r10 = r0.k(r4)
            R1.u r11 = O1.d.f2403i
            if (r10 == r11) goto Ld2
            R1.u r11 = O1.d.f2398d
            java.util.concurrent.atomic.AtomicReferenceArray r14 = r0.f2420i
            kotlin.jvm.functions.Function1 r15 = r6.f2393e
            if (r10 != r11) goto L64
            long r16 = r9.get(r6)
            int r11 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r11 < 0) goto Ld2
            R1.u r11 = O1.d.f2406l
            boolean r10 = r0.j(r10, r4, r11)
            if (r10 == 0) goto L31
            if (r15 == 0) goto L5d
            int r5 = r4 * 2
            java.lang.Object r5 = r14.get(r5)
            M1.o r2 = R1.a.a(r15, r5, r2)
        L5d:
            r0.m(r4, r1)
            r0.h()
            goto Lc2
        L64:
            R1.u r11 = O1.d.f2399e
            if (r10 == r11) goto Lb7
            if (r10 != 0) goto L6b
            goto Lb7
        L6b:
            boolean r11 = r10 instanceof M1.s0
            if (r11 != 0) goto L80
            boolean r11 = r10 instanceof O1.r
            if (r11 == 0) goto L74
            goto L80
        L74:
            R1.u r11 = O1.d.f2401g
            if (r10 == r11) goto Ld2
            R1.u r14 = O1.d.f2400f
            if (r10 != r14) goto L7d
            goto Ld2
        L7d:
            if (r10 == r11) goto L31
            goto Lc2
        L80:
            long r16 = r9.get(r6)
            int r11 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r11 < 0) goto Ld2
            boolean r11 = r10 instanceof O1.r
            if (r11 == 0) goto L92
            r11 = r10
            O1.r r11 = (O1.r) r11
            M1.s0 r11 = r11.f2423a
            goto L95
        L92:
            r11 = r10
            M1.s0 r11 = (M1.s0) r11
        L95:
            R1.u r5 = O1.d.f2406l
            boolean r5 = r0.j(r10, r4, r5)
            if (r5 == 0) goto Lb4
            if (r15 == 0) goto La9
            int r5 = r4 * 2
            java.lang.Object r5 = r14.get(r5)
            M1.o r2 = R1.a.a(r15, r5, r2)
        La9:
            java.lang.Object r3 = R1.a.f(r3, r11)
            r0.m(r4, r1)
            r0.h()
            goto Lc2
        Lb4:
            r5 = -1
            goto L31
        Lb7:
            R1.u r5 = O1.d.f2406l
            boolean r5 = r0.j(r10, r4, r5)
            if (r5 == 0) goto Lb4
            r0.h()
        Lc2:
            int r4 = r4 + (-1)
            goto L26
        Lc6:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = R1.c.f2783e
            java.lang.Object r0 = r4.get(r0)
            R1.c r0 = (R1.c) r0
            O1.j r0 = (O1.j) r0
            if (r0 != 0) goto L23
        Ld2:
            if (r3 == 0) goto Lf4
            boolean r0 = r3 instanceof java.util.ArrayList
            if (r0 != 0) goto Lde
            M1.s0 r3 = (M1.s0) r3
            r6.z(r3, r7)
            goto Lf4
        Lde:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r0 = r3.size()
            int r0 = r0 - r8
            r1 = -1
        Le6:
            if (r1 >= r0) goto Lf4
            java.lang.Object r4 = r3.get(r0)
            M1.s0 r4 = (M1.s0) r4
            r6.z(r4, r7)
            int r0 = r0 + (-1)
            goto Le6
        Lf4:
            if (r2 != 0) goto Lf9
        Lf6:
            r7 = r8
            goto L199
        Lf9:
            throw r2
        Lfa:
            java.lang.String r1 = "unexpected close status: "
            java.lang.String r0 = A.AbstractC0016m.d(r1, r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L10a:
            long r0 = r19 & r2
            r6.g(r0)
            if (r21 == 0) goto Lf6
        L111:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2388k
            java.lang.Object r1 = r0.get(r6)
            O1.j r1 = (O1.j) r1
            long r2 = r9.get(r6)
            long r4 = r18.r()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L126
            goto L143
        L126:
            int r4 = O1.d.f2396b
            long r4 = (long) r4
            long r10 = r2 / r4
            long r12 = r1.f2815f
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 == 0) goto L144
            O1.j r1 = r6.n(r10, r1)
            if (r1 != 0) goto L144
            java.lang.Object r0 = r0.get(r6)
            O1.j r0 = (O1.j) r0
            long r0 = r0.f2815f
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 >= 0) goto L111
        L143:
            goto Lf6
        L144:
            r1.a()
            long r4 = r2 % r4
            int r0 = (int) r4
        L14a:
            java.lang.Object r4 = r1.k(r0)
            if (r4 == 0) goto L181
            R1.u r5 = O1.d.f2399e
            if (r4 != r5) goto L155
            goto L181
        L155:
            R1.u r0 = O1.d.f2398d
            if (r4 != r0) goto L15a
            goto L199
        L15a:
            R1.u r0 = O1.d.f2404j
            if (r4 != r0) goto L15f
            goto L18c
        L15f:
            R1.u r0 = O1.d.f2406l
            if (r4 != r0) goto L164
            goto L18c
        L164:
            R1.u r0 = O1.d.f2403i
            if (r4 != r0) goto L169
            goto L18c
        L169:
            R1.u r0 = O1.d.f2402h
            if (r4 != r0) goto L16e
            goto L18c
        L16e:
            R1.u r0 = O1.d.f2401g
            if (r4 != r0) goto L173
            goto L199
        L173:
            R1.u r0 = O1.d.f2400f
            if (r4 != r0) goto L178
            goto L18c
        L178:
            long r0 = r9.get(r6)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L18c
            goto L199
        L181:
            R1.u r5 = O1.d.f2402h
            boolean r4 = r1.j(r4, r0, r5)
            if (r4 == 0) goto L14a
            r18.l()
        L18c:
            r0 = 1
            long r4 = r2 + r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2384g
            r1 = r18
            r0.compareAndSet(r1, r2, r4)
            goto L111
        L199:
            return r7
    }

    public boolean v() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final boolean w() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2385h
            long r0 = r0.get(r4)
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L18
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            return r0
    }

    public final void x(long r5, O1.j r7) {
            r4 = this;
        L0:
            long r0 = r7.f2815f
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            R1.c r0 = r7.b()
            O1.j r0 = (O1.j) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            R1.c r5 = r7.b()
            O1.j r5 = (O1.j) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = O1.b.f2389l
            java.lang.Object r6 = r5.get(r4)
            R1.s r6 = (R1.s) r6
            long r0 = r6.f2815f
            long r2 = r7.f2815f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
    }

    public final java.lang.Object y(java.lang.Object r3, v1.d r4) {
            r2 = this;
            M1.f r0 = new M1.f
            v1.d r4 = Y.h.w(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.q()
            kotlin.jvm.functions.Function1 r4 = r2.f2393e
            if (r4 == 0) goto L27
            r1 = 0
            M1.o r3 = R1.a.a(r4, r3, r1)
            if (r3 == 0) goto L27
            java.lang.Throwable r4 = r2.q()
            Y.f.h(r3, r4)
            r1.i r3 = Y.d.O(r3)
            r0.r(r3)
            goto L32
        L27:
            java.lang.Throwable r3 = r2.q()
            r1.i r3 = Y.d.O(r3)
            r0.r(r3)
        L32:
            java.lang.Object r3 = r0.p()
            w1.a r4 = w1.a.f7763d
            if (r3 != r4) goto L3b
            return r3
        L3b:
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }

    public final void z(M1.s0 r3, boolean r4) {
            r2 = this;
            boolean r0 = r3 instanceof M1.InterfaceC0139e
            if (r0 == 0) goto L19
            v1.d r3 = (v1.d) r3
            if (r4 == 0) goto Ld
            java.lang.Throwable r4 = r2.p()
            goto L11
        Ld:
            java.lang.Throwable r4 = r2.q()
        L11:
            r1.i r4 = Y.d.O(r4)
            r3.r(r4)
            goto L40
        L19:
            boolean r4 = r3 instanceof O1.a
            if (r4 == 0) goto L41
            O1.a r3 = (O1.a) r3
            M1.f r4 = r3.f2381e
            D1.i.b(r4)
            r0 = 0
            r3.f2381e = r0
            R1.u r0 = O1.d.f2406l
            r3.f2380d = r0
            O1.b r3 = r3.f2382f
            java.lang.Throwable r3 = r3.o()
            if (r3 != 0) goto L39
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r4.r(r3)
            goto L40
        L39:
            r1.i r3 = Y.d.O(r3)
            r4.r(r3)
        L40:
            return
        L41:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected waiter: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }
}
