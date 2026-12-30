package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2804e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2805f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final R1.u f2806g = null;
    private volatile java.lang.Object _next;
    private volatile long _state;

    /* renamed from: a  reason: collision with root package name */
    public final int f2807a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2808b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2809c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceArray f2810d;

    static {
            java.lang.Class<R1.m> r0 = R1.m.class
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.String r2 = "_next"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r1, r2)
            R1.m.f2804e = r1
            java.lang.String r1 = "_state"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            R1.m.f2805f = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "REMOVE_FROZEN"
            r2 = 0
            r0.<init>(r1, r2)
            R1.m.f2806g = r0
            return
    }

    public m(int r3, boolean r4) {
            r2 = this;
            r2.<init>()
            r2.f2807a = r3
            r2.f2808b = r4
            int r4 = r3 + (-1)
            r2.f2809c = r4
            java.util.concurrent.atomic.AtomicReferenceArray r0 = new java.util.concurrent.atomic.AtomicReferenceArray
            r0.<init>(r3)
            r2.f2810d = r0
            r0 = 1073741823(0x3fffffff, float:1.9999999)
            java.lang.String r1 = "Check failed."
            if (r4 > r0) goto L23
            r3 = r3 & r4
            if (r3 != 0) goto L1d
            return
        L1d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r1)
            throw r3
        L23:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r1)
            throw r3
    }

    public final int a(java.lang.Runnable r14) {
            r13 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = R1.m.f2805f
            long r2 = r6.get(r13)
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r7 = 0
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L19
            r4 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r2 = r2 & r4
            int r14 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r14 == 0) goto L18
            r1 = 2
        L18:
            return r1
        L19:
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r0 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r9 = 30
            long r4 = r4 >> r9
            int r10 = (int) r4
            int r4 = r10 + 2
            int r11 = r13.f2809c
            r4 = r4 & r11
            r5 = r0 & r11
            if (r4 != r5) goto L32
            return r1
        L32:
            java.util.concurrent.atomic.AtomicReferenceArray r12 = r13.f2810d
            boolean r4 = r13.f2808b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 != 0) goto L51
            r4 = r10 & r11
            java.lang.Object r4 = r12.get(r4)
            if (r4 == 0) goto L51
            r2 = 1024(0x400, float:1.435E-42)
            int r3 = r13.f2807a
            if (r3 < r2) goto L50
            int r10 = r10 - r0
            r0 = r10 & r5
            int r2 = r3 >> 1
            if (r0 <= r2) goto L0
        L50:
            return r1
        L51:
            int r0 = r10 + 1
            r0 = r0 & r5
            r4 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r4 = r4 & r2
            long r0 = (long) r0
            long r0 = r0 << r9
            long r4 = r4 | r0
            r0 = r6
            r1 = r13
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            r0 = r10 & r11
            r12.set(r0, r14)
            r0 = r13
        L6b:
            long r1 = r6.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L94
            R1.m r0 = r0.c()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f2810d
            int r2 = r0.f2809c
            r2 = r2 & r10
            java.lang.Object r3 = r1.get(r2)
            boolean r4 = r3 instanceof R1.l
            if (r4 == 0) goto L91
            R1.l r3 = (R1.l) r3
            int r3 = r3.f2803a
            if (r3 != r10) goto L91
            r1.set(r2, r14)
            goto L92
        L91:
            r0 = 0
        L92:
            if (r0 != 0) goto L6b
        L94:
            r14 = 0
            return r14
    }

    public final boolean b() {
            r12 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = R1.m.f2805f
            long r2 = r0.get(r12)
            r4 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r6 = r2 & r4
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r6 = 1
            if (r1 == 0) goto L12
            return r6
        L12:
            r10 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r10 = r10 & r2
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L1b
            r0 = 0
            return r0
        L1b:
            long r4 = r4 | r2
            r1 = r12
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            return r6
    }

    public final R1.m c() {
            r10 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = R1.m.f2805f
            long r2 = r6.get(r10)
            r0 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r0
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 == 0) goto L11
            goto L1d
        L11:
            long r7 = r2 | r0
            r0 = r6
            r1 = r10
            r4 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            r2 = r7
        L1d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.m.f2804e
            java.lang.Object r1 = r0.get(r10)
            R1.m r1 = (R1.m) r1
            if (r1 == 0) goto L28
            return r1
        L28:
            R1.m r1 = new R1.m
            int r4 = r10.f2807a
            int r4 = r4 * 2
            boolean r5 = r10.f2808b
            r1.<init>(r4, r5)
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r4 = (int) r4
            r7 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r7 = r7 & r2
            r5 = 30
            long r7 = r7 >> r5
            int r5 = (int) r7
        L42:
            int r7 = r10.f2809c
            r8 = r4 & r7
            r7 = r7 & r5
            if (r8 == r7) goto L61
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r10.f2810d
            java.lang.Object r7 = r7.get(r8)
            if (r7 != 0) goto L56
            R1.l r7 = new R1.l
            r7.<init>(r4)
        L56:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r1.f2810d
            int r9 = r1.f2809c
            r9 = r9 & r4
            r8.set(r9, r7)
            int r4 = r4 + 1
            goto L42
        L61:
            r4 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r4 = r4 & r2
            r6.set(r1, r4)
        L6a:
            r4 = 0
            boolean r4 = r0.compareAndSet(r10, r4, r1)
            if (r4 == 0) goto L72
            goto L1d
        L72:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == 0) goto L6a
            goto L1d
    }

    public final java.lang.Object d() {
            r28 = this;
            r6 = r28
        L2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = R1.m.f2805f
            long r2 = r0.get(r6)
            r7 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r7
            r9 = 0
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 == 0) goto L15
            R1.u r0 = R1.m.f2806g
            return r0
        L15:
            r11 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r2 & r11
            int r1 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r13 = 30
            long r4 = r4 >> r13
            int r4 = (int) r4
            int r5 = r6.f2809c
            r4 = r4 & r5
            r13 = r1 & r5
            r14 = 0
            if (r4 != r13) goto L2e
            return r14
        L2e:
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r6.f2810d
            java.lang.Object r4 = r15.get(r13)
            boolean r5 = r6.f2808b
            if (r4 != 0) goto L3b
            if (r5 == 0) goto L2
            return r14
        L3b:
            boolean r9 = r4 instanceof R1.l
            if (r9 == 0) goto L40
            return r14
        L40:
            int r1 = r1 + 1
            r9 = 1073741823(0x3fffffff, float:1.9999999)
            r1 = r1 & r9
            r9 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r2 & r9
            long r9 = (long) r1
            long r18 = r18 | r9
            r1 = r28
            r20 = r4
            r21 = r5
            r4 = r18
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L60
            r15.set(r13, r14)
            return r20
        L60:
            if (r21 == 0) goto L2
            r0 = r6
        L63:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = R1.m.f2805f
            long r24 = r1.get(r0)
            long r2 = r24 & r11
            int r2 = (int) r2
            long r3 = r24 & r7
            r15 = 0
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 == 0) goto L7c
            R1.m r0 = r0.c()
            r3 = -1073741824(0xffffffffc0000000, double:NaN)
            goto L96
        L7c:
            r3 = -1073741824(0xffffffffc0000000, double:NaN)
            long r17 = r24 & r3
            long r26 = r17 | r9
            r22 = r1
            r23 = r0
            boolean r1 = r22.compareAndSet(r23, r24, r26)
            if (r1 == 0) goto L63
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f2810d
            int r0 = r0.f2809c
            r0 = r0 & r2
            r1.set(r0, r14)
            r0 = r14
        L96:
            if (r0 != 0) goto L63
            return r20
    }
}
