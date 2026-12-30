package M1;
/* renamed from: M1.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0140f extends M1.C implements M1.InterfaceC0139e, x1.d, M1.s0 {

    /* renamed from: i  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2003i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2004j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2005k = null;
    private volatile int _decisionAndIndex;
    private volatile java.lang.Object _parentHandle;
    private volatile java.lang.Object _state;

    /* renamed from: g  reason: collision with root package name */
    public final v1.d f2006g;

    /* renamed from: h  reason: collision with root package name */
    public final v1.i f2007h;

    static {
            java.lang.String r0 = "_decisionAndIndex"
            java.lang.Class<M1.f> r1 = M1.C0140f.class
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            M1.C0140f.f2003i = r0
            java.lang.String r0 = "_state"
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.C0140f.f2004j = r0
            java.lang.String r0 = "_parentHandle"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.C0140f.f2005k = r0
            return
    }

    public C0140f(int r1, v1.d r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f2006g = r2
            v1.i r1 = r2.l()
            r0.f2007h = r1
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0._decisionAndIndex = r1
            M1.b r1 = M1.C0136b.f1988d
            r0._state = r1
            return
    }

    public static java.lang.Object F(M1.i0 r6, java.lang.Object r7, int r8, kotlin.jvm.functions.Function1 r9) {
            boolean r0 = r7 instanceof M1.C0147m
            if (r0 == 0) goto L5
            goto L29
        L5:
            boolean r8 = M1.AbstractC0157x.o(r8)
            if (r8 != 0) goto Lc
            goto L29
        Lc:
            if (r9 != 0) goto L13
            boolean r8 = r6 instanceof M1.F
            if (r8 != 0) goto L13
            goto L29
        L13:
            M1.l r8 = new M1.l
            boolean r0 = r6 instanceof M1.F
            if (r0 == 0) goto L1d
            M1.F r6 = (M1.F) r6
        L1b:
            r2 = r6
            goto L1f
        L1d:
            r6 = 0
            goto L1b
        L1f:
            r5 = 16
            r4 = 0
            r0 = r8
            r1 = r7
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = r8
        L29:
            return r7
    }

    public static void y(M1.i0 r3, java.lang.Object r4) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "It's prohibited to register multiple handlers, tried to register "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ", already has "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public java.lang.String A() {
            r1 = this;
            java.lang.String r0 = "CancellableContinuation"
            return r0
    }

    public final void B() {
            r5 = this;
            v1.d r0 = r5.f2006g
            boolean r1 = r0 instanceof R1.g
            r2 = 0
            if (r1 == 0) goto La
            R1.g r0 = (R1.g) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L63
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.g.f2787k
            java.lang.Object r3 = r1.get(r0)
            R1.u r4 = R1.a.f2778d
            if (r3 != r4) goto L25
        L17:
            boolean r3 = r1.compareAndSet(r0, r4, r5)
            if (r3 == 0) goto L1e
            goto L32
        L1e:
            java.lang.Object r3 = r1.get(r0)
            if (r3 == r4) goto L17
            goto Ld
        L25:
            boolean r4 = r3 instanceof java.lang.Throwable
            if (r4 == 0) goto L4b
        L29:
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L3c
            r2 = r3
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        L32:
            if (r2 != 0) goto L35
            goto L63
        L35:
            r5.m()
            r5.C(r2)
            return
        L3c:
            java.lang.Object r4 = r1.get(r0)
            if (r4 != r3) goto L43
            goto L29
        L43:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            r0.<init>(r1)
            throw r0
        L4b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Inconsistent state "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L63:
            return
    }

    @Override // M1.InterfaceC0139e
    public final boolean C(java.lang.Throwable r7) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r1 = r0.get(r6)
            boolean r2 = r1 instanceof M1.i0
            r3 = 0
            if (r2 != 0) goto Lc
            return r3
        Lc:
            M1.g r2 = new M1.g
            boolean r4 = r1 instanceof M1.F
            r5 = 1
            if (r4 != 0) goto L17
            boolean r4 = r1 instanceof R1.s
            if (r4 == 0) goto L18
        L17:
            r3 = r5
        L18:
            r2.<init>(r6, r7, r3)
        L1b:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L46
            r0 = r1
            M1.i0 r0 = (M1.i0) r0
            boolean r2 = r0 instanceof M1.F
            if (r2 == 0) goto L2e
            M1.F r1 = (M1.F) r1
            r6.i(r1, r7)
            goto L37
        L2e:
            boolean r0 = r0 instanceof R1.s
            if (r0 == 0) goto L37
            R1.s r1 = (R1.s) r1
            r6.k(r1, r7)
        L37:
            boolean r7 = r6.v()
            if (r7 != 0) goto L40
            r6.m()
        L40:
            int r7 = r6.f1954f
            r6.n(r7)
            return r5
        L46:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L1b
            goto L0
    }

    public final void D(java.lang.Object r5, int r6, kotlin.jvm.functions.Function1 r7) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r1 = r0.get(r4)
            boolean r2 = r1 instanceof M1.i0
            if (r2 == 0) goto L2b
            r2 = r1
            M1.i0 r2 = (M1.i0) r2
            java.lang.Object r2 = F(r2, r5, r6, r7)
        L11:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L24
            boolean r5 = r4.v()
            if (r5 != 0) goto L20
            r4.m()
        L20:
            r4.n(r6)
            return
        L24:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L11
            goto L0
        L2b:
            boolean r6 = r1 instanceof M1.C0141g
            if (r6 == 0) goto L46
            M1.g r1 = (M1.C0141g) r1
            r1.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = M1.C0141g.f2008c
            r0 = 0
            r2 = 1
            boolean r6 = r6.compareAndSet(r1, r0, r2)
            if (r6 == 0) goto L46
            if (r7 == 0) goto L45
            java.lang.Throwable r5 = r1.f2019a
            r4.j(r7, r5)
        L45:
            return
        L46:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Already resumed, but proposed with update "
            r7.<init>(r0)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void E(M1.AbstractC0152s r5) {
            r4 = this;
            r1.m r0 = r1.C0871m.f7018a
            v1.d r1 = r4.f2006g
            boolean r2 = r1 instanceof R1.g
            r3 = 0
            if (r2 == 0) goto Lc
            R1.g r1 = (R1.g) r1
            goto Ld
        Lc:
            r1 = r3
        Ld:
            if (r1 == 0) goto L12
            M1.s r1 = r1.f2788g
            goto L13
        L12:
            r1 = r3
        L13:
            if (r1 != r5) goto L17
            r5 = 4
            goto L19
        L17:
            int r5 = r4.f1954f
        L19:
            r4.D(r0, r5, r3)
            return
    }

    @Override // M1.s0
    public final void a(R1.s r5, int r6) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.C0140f.f2003i
            int r1 = r0.get(r4)
            r2 = 536870911(0x1fffffff, float:1.0842021E-19)
            r3 = r1 & r2
            if (r3 != r2) goto L1c
            int r2 = r1 >> 29
            int r2 = r2 << 29
            int r2 = r2 + r6
            boolean r0 = r0.compareAndSet(r4, r1, r2)
            if (r0 == 0) goto L0
            r4.u(r5)
            return
        L1c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "invokeOnCancellation should be called at most once"
            r5.<init>(r6)
            throw r5
    }

    @Override // M1.C
    public final void b(java.lang.Object r9, java.util.concurrent.CancellationException r10) {
            r8 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = M1.C0140f.f2004j
            java.lang.Object r6 = r9.get(r8)
            boolean r0 = r6 instanceof M1.i0
            if (r0 != 0) goto L5f
            boolean r0 = r6 instanceof M1.C0147m
            if (r0 == 0) goto Lf
            return
        Lf:
            boolean r0 = r6 instanceof M1.C0146l
            if (r0 == 0) goto L45
            r0 = r6
            M1.l r0 = (M1.C0146l) r0
            java.lang.Throwable r1 = r0.f2017e
            if (r1 != 0) goto L3d
            r1 = 15
            r2 = 0
            M1.l r1 = M1.C0146l.a(r0, r2, r10, r1)
        L21:
            boolean r2 = r9.compareAndSet(r8, r6, r1)
            if (r2 == 0) goto L36
            M1.F r9 = r0.f2014b
            if (r9 == 0) goto L2e
            r8.i(r9, r10)
        L2e:
            kotlin.jvm.functions.Function1 r9 = r0.f2015c
            if (r9 == 0) goto L35
            r8.j(r9, r10)
        L35:
            return
        L36:
            java.lang.Object r2 = r9.get(r8)
            if (r2 == r6) goto L21
            goto L0
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Must be called at most once"
            r9.<init>(r10)
            throw r9
        L45:
            M1.l r7 = new M1.l
            r2 = 0
            r3 = 0
            r5 = 14
            r0 = r7
            r1 = r6
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
        L51:
            boolean r0 = r9.compareAndSet(r8, r6, r7)
            if (r0 == 0) goto L58
            return
        L58:
            java.lang.Object r0 = r9.get(r8)
            if (r0 == r6) goto L51
            goto L0
        L5f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Not completed"
            r9.<init>(r10)
            throw r9
    }

    @Override // M1.C
    public final v1.d c() {
            r1 = this;
            v1.d r0 = r1.f2006g
            return r0
    }

    @Override // M1.C
    public final java.lang.Throwable d(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = super.d(r1)
            if (r1 == 0) goto L7
            goto L8
        L7:
            r1 = 0
        L8:
            return r1
    }

    @Override // M1.C
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof M1.C0146l
            if (r0 == 0) goto L8
            M1.l r2 = (M1.C0146l) r2
            java.lang.Object r2 = r2.f2013a
        L8:
            return r2
    }

    @Override // M1.C
    public final java.lang.Object g() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // x1.d
    public final x1.d h() {
            r2 = this;
            v1.d r0 = r2.f2006g
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final void i(M1.F r3, java.lang.Throwable r4) {
            r2 = this;
            r3.a(r4)     // Catch: java.lang.Throwable -> L4
            goto L1d
        L4:
            r3 = move-exception
            M1.o r4 = new M1.o
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in invokeOnCancellation handler for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r3)
            v1.i r3 = r2.f2007h
            M1.AbstractC0157x.k(r4, r3)
        L1d:
            return
    }

    public final void j(kotlin.jvm.functions.Function1 r3, java.lang.Throwable r4) {
            r2 = this;
            r3.invoke(r4)     // Catch: java.lang.Throwable -> L4
            goto L1d
        L4:
            r3 = move-exception
            M1.o r4 = new M1.o
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in resume onCancellation handler for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r3)
            v1.i r3 = r2.f2007h
            M1.AbstractC0157x.k(r4, r3)
        L1d:
            return
    }

    public final void k(R1.s r4, java.lang.Throwable r5) {
            r3 = this;
            v1.i r5 = r3.f2007h
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.C0140f.f2003i
            int r0 = r0.get(r3)
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0 = r0 & r1
            if (r0 == r1) goto L2a
            r4.g(r0, r5)     // Catch: java.lang.Throwable -> L12
            goto L29
        L12:
            r4 = move-exception
            M1.o r0 = new M1.o
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Exception in invokeOnCancellation handler for "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            M1.AbstractC0157x.k(r0, r5)
        L29:
            return
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "The index for Segment.onCancellation(..) is broken"
            r4.<init>(r5)
            throw r4
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.i r0 = r1.f2007h
            return r0
    }

    public final void m() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2005k
            java.lang.Object r1 = r0.get(r2)
            M1.E r1 = (M1.E) r1
            if (r1 != 0) goto Lb
            return
        Lb:
            r1.a()
            M1.h0 r1 = M1.h0.f2011d
            r0.set(r2, r1)
            return
    }

    public final void n(int r5) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.C0140f.f2003i
            int r1 = r0.get(r4)
            int r2 = r1 >> 29
            if (r2 == 0) goto L74
            r0 = 1
            if (r2 != r0) goto L6c
            r1 = 4
            if (r5 != r1) goto L12
            r1 = r0
            goto L13
        L12:
            r1 = 0
        L13:
            v1.d r2 = r4.f2006g
            if (r1 != 0) goto L68
            boolean r3 = r2 instanceof R1.g
            if (r3 == 0) goto L68
            boolean r5 = M1.AbstractC0157x.o(r5)
            int r3 = r4.f1954f
            boolean r3 = M1.AbstractC0157x.o(r3)
            if (r5 != r3) goto L68
            r5 = r2
            R1.g r5 = (R1.g) r5
            M1.s r5 = r5.f2788g
            r1 = r2
            R1.g r1 = (R1.g) r1
            x1.c r1 = r1.f2789h
            v1.i r1 = r1.l()
            boolean r3 = r5.k()
            if (r3 == 0) goto L3f
            r5.i(r1, r4)
            goto L6b
        L3f:
            M1.L r5 = M1.n0.a()
            boolean r1 = r5.t()
            if (r1 == 0) goto L4d
            r5.m(r4)
            goto L6b
        L4d:
            r5.r(r0)
            M1.AbstractC0157x.r(r4, r2, r0)     // Catch: java.lang.Throwable -> L5d
        L53:
            boolean r1 = r5.x()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L53
        L59:
            r5.l(r0)
            goto L6b
        L5d:
            r1 = move-exception
            r2 = 0
            r4.f(r1, r2)     // Catch: java.lang.Throwable -> L63
            goto L59
        L63:
            r1 = move-exception
            r5.l(r0)
            throw r1
        L68:
            M1.AbstractC0157x.r(r4, r2, r1)
        L6b:
            return
        L6c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already resumed"
            r5.<init>(r0)
            throw r5
        L74:
            r2 = 536870911(0x1fffffff, float:1.0842021E-19)
            r2 = r2 & r1
            r3 = 1073741824(0x40000000, float:2.0)
            int r3 = r3 + r2
            boolean r0 = r0.compareAndSet(r4, r1, r3)
            if (r0 == 0) goto L0
            return
    }

    public java.lang.Throwable o(M1.d0 r1) {
            r0 = this;
            java.util.concurrent.CancellationException r1 = r1.e()
            return r1
    }

    public final java.lang.Object p() {
            r5 = this;
            boolean r0 = r5.v()
        L4:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = M1.C0140f.f2003i
            int r2 = r1.get(r5)
            int r3 = r2 >> 29
            if (r3 == 0) goto L55
            r1 = 2
            if (r3 != r1) goto L4d
            if (r0 == 0) goto L16
            r5.B()
        L16:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r0 = r0.get(r5)
            boolean r1 = r0 instanceof M1.C0147m
            if (r1 != 0) goto L48
            int r1 = r5.f1954f
            boolean r1 = M1.AbstractC0157x.o(r1)
            if (r1 == 0) goto L43
            M1.t r1 = M1.C0153t.f2034e
            v1.i r2 = r5.f2007h
            v1.g r1 = r2.j(r1)
            M1.U r1 = (M1.U) r1
            if (r1 == 0) goto L43
            boolean r2 = r1.b()
            if (r2 == 0) goto L3b
            goto L43
        L3b:
            java.util.concurrent.CancellationException r1 = r1.e()
            r5.b(r0, r1)
            throw r1
        L43:
            java.lang.Object r0 = r5.e(r0)
            return r0
        L48:
            M1.m r0 = (M1.C0147m) r0
            java.lang.Throwable r0 = r0.f2019a
            throw r0
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Already suspended"
            r0.<init>(r1)
            throw r0
        L55:
            r3 = 536870911(0x1fffffff, float:1.0842021E-19)
            r3 = r3 & r2
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            int r4 = r4 + r3
            boolean r1 = r1.compareAndSet(r5, r2, r4)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = M1.C0140f.f2005k
            java.lang.Object r1 = r1.get(r5)
            M1.E r1 = (M1.E) r1
            if (r1 != 0) goto L6f
            r5.s()
        L6f:
            if (r0 == 0) goto L74
            r5.B()
        L74:
            w1.a r0 = w1.a.f7763d
            return r0
    }

    public final void q() {
            r2 = this;
            M1.E r0 = r2.s()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = M1.C0140f.f2004j
            java.lang.Object r1 = r1.get(r2)
            boolean r1 = r1 instanceof M1.i0
            if (r1 != 0) goto L1b
            r0.a()
            M1.h0 r0 = M1.h0.f2011d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = M1.C0140f.f2005k
            r1.set(r2, r0)
        L1b:
            return
    }

    @Override // v1.d
    public final void r(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r3)
            if (r0 != 0) goto L7
            goto Ld
        L7:
            M1.m r3 = new M1.m
            r1 = 0
            r3.<init>(r0, r1)
        Ld:
            int r0 = r2.f1954f
            r1 = 0
            r2.D(r3, r0, r1)
            return
    }

    public final M1.E s() {
            r5 = this;
            M1.t r0 = M1.C0153t.f2034e
            v1.i r1 = r5.f2007h
            v1.g r0 = r1.j(r0)
            M1.U r0 = (M1.U) r0
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            M1.h r2 = new M1.h
            r2.<init>(r5)
            r3 = 2
            r4 = 1
            M1.E r0 = M1.AbstractC0157x.l(r0, r4, r2, r3)
        L19:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = M1.C0140f.f2005k
            boolean r3 = r2.compareAndSet(r5, r1, r0)
            if (r3 == 0) goto L22
            goto L28
        L22:
            java.lang.Object r2 = r2.get(r5)
            if (r2 == 0) goto L19
        L28:
            return r0
    }

    public final void t(kotlin.jvm.functions.Function1 r3) {
            r2 = this;
            boolean r0 = r3 instanceof M1.F
            if (r0 == 0) goto L7
            M1.F r3 = (M1.F) r3
            goto Le
        L7:
            M1.F r0 = new M1.F
            r1 = 1
            r0.<init>(r1, r3)
            r3 = r0
        Le:
            r2.u(r3)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.A()
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            v1.d r1 = r3.f2006g
            java.lang.String r1 = M1.AbstractC0157x.t(r1)
            r0.append(r1)
            java.lang.String r1 = "){"
            r0.append(r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = M1.C0140f.f2004j
            java.lang.Object r1 = r1.get(r3)
            boolean r2 = r1 instanceof M1.i0
            if (r2 == 0) goto L2c
            java.lang.String r1 = "Active"
            goto L35
        L2c:
            boolean r1 = r1 instanceof M1.C0141g
            if (r1 == 0) goto L33
            java.lang.String r1 = "Cancelled"
            goto L35
        L33:
            java.lang.String r1 = "Completed"
        L35:
            r0.append(r1)
            java.lang.String r1 = "}@"
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void u(M1.i0 r10) {
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r7 = r0.get(r9)
            boolean r1 = r7 instanceof M1.C0136b
            if (r1 == 0) goto L18
        La:
            boolean r1 = r0.compareAndSet(r9, r7, r10)
            if (r1 == 0) goto L11
            return
        L11:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto La
            goto L0
        L18:
            boolean r1 = r7 instanceof M1.F
            r2 = 1
            if (r1 == 0) goto L1f
            r1 = r2
            goto L21
        L1f:
            boolean r1 = r7 instanceof R1.s
        L21:
            r3 = 0
            if (r1 != 0) goto Lbc
            boolean r1 = r7 instanceof M1.C0147m
            if (r1 == 0) goto L5e
            r0 = r7
            M1.m r0 = (M1.C0147m) r0
            r0.getClass()
            r1 = 0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = M1.C0147m.f2018b
            boolean r1 = r4.compareAndSet(r0, r1, r2)
            if (r1 == 0) goto L5a
            boolean r1 = r7 instanceof M1.C0141g
            if (r1 == 0) goto L59
            boolean r1 = r7 instanceof M1.C0147m
            if (r1 == 0) goto L40
            goto L41
        L40:
            r0 = r3
        L41:
            if (r0 == 0) goto L45
            java.lang.Throwable r3 = r0.f2019a
        L45:
            boolean r0 = r10 instanceof M1.F
            if (r0 == 0) goto L4f
            M1.F r10 = (M1.F) r10
            r9.i(r10, r3)
            goto L59
        L4f:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            D1.i.c(r10, r0)
            R1.s r10 = (R1.s) r10
            r9.k(r10, r3)
        L59:
            return
        L5a:
            y(r10, r7)
            throw r3
        L5e:
            boolean r1 = r7 instanceof M1.C0146l
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L97
            r1 = r7
            M1.l r1 = (M1.C0146l) r1
            M1.F r4 = r1.f2014b
            if (r4 != 0) goto L93
            boolean r4 = r10 instanceof R1.s
            if (r4 == 0) goto L70
            return
        L70:
            D1.i.c(r10, r2)
            r2 = r10
            M1.F r2 = (M1.F) r2
            java.lang.Throwable r4 = r1.f2017e
            if (r4 == 0) goto L7e
            r9.i(r2, r4)
            return
        L7e:
            r4 = 29
            M1.l r1 = M1.C0146l.a(r1, r2, r3, r4)
        L84:
            boolean r2 = r0.compareAndSet(r9, r7, r1)
            if (r2 == 0) goto L8b
            return
        L8b:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r7) goto L84
            goto L0
        L93:
            y(r10, r7)
            throw r3
        L97:
            boolean r1 = r10 instanceof R1.s
            if (r1 == 0) goto L9c
            return
        L9c:
            D1.i.c(r10, r2)
            r3 = r10
            M1.F r3 = (M1.F) r3
            M1.l r8 = new M1.l
            r4 = 0
            r5 = 0
            r6 = 28
            r1 = r8
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
        Lad:
            boolean r1 = r0.compareAndSet(r9, r7, r8)
            if (r1 == 0) goto Lb4
            return
        Lb4:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto Lad
            goto L0
        Lbc:
            y(r10, r7)
            throw r3
    }

    public final boolean v() {
            r2 = this;
            int r0 = r2.f1954f
            r1 = 2
            if (r0 != r1) goto L18
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            v1.d r1 = r2.f2006g
            D1.i.c(r1, r0)
            R1.g r1 = (R1.g) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.g.f2787k
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            return r0
    }

    @Override // M1.InterfaceC0139e
    public final void w(java.lang.Object r2, kotlin.jvm.functions.Function1 r3) {
            r1 = this;
            int r0 = r1.f1954f
            r1.D(r2, r0, r3)
            return
    }

    @Override // M1.InterfaceC0139e
    public final R1.u x(java.lang.Object r6, kotlin.jvm.functions.Function1 r7) {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r1 = r0.get(r5)
            boolean r2 = r1 instanceof M1.i0
            R1.u r3 = M1.AbstractC0157x.f2036a
            if (r2 == 0) goto L2c
            r2 = r1
            M1.i0 r2 = (M1.i0) r2
            int r4 = r5.f1954f
            java.lang.Object r2 = F(r2, r6, r4, r7)
        L15:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L25
            boolean r6 = r5.v()
            if (r6 != 0) goto L2f
            r5.m()
            goto L2f
        L25:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L15
            goto L0
        L2c:
            boolean r6 = r1 instanceof M1.C0146l
            r3 = 0
        L2f:
            return r3
    }

    @Override // M1.InterfaceC0139e
    public final void z(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.f1954f
            r0.n(r1)
            return
    }
}
