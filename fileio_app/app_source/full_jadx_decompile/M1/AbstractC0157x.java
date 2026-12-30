package M1;
/* renamed from: M1.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0157x {

    /* renamed from: a  reason: collision with root package name */
    public static final R1.u f2036a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final R1.u f2037b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final R1.u f2038c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final R1.u f2039d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final R1.u f2040e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final R1.u f2041f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final R1.u f2042g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final R1.u f2043h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final M1.G f2044i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final M1.G f2045j = null;

    static {
            R1.u r0 = new R1.u
            java.lang.String r1 = "RESUME_TOKEN"
            r2 = 0
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2036a = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "REMOVED_TASK"
            r2 = 0
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2037b = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "CLOSED_EMPTY"
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2038c = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "COMPLETING_ALREADY"
            r2 = 0
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2039d = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "COMPLETING_WAITING_CHILDREN"
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2040e = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "COMPLETING_RETRY"
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2041f = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "TOO_LATE_TO_CANCEL"
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2042g = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "SEALED"
            r0.<init>(r1, r2)
            M1.AbstractC0157x.f2043h = r0
            M1.G r0 = new M1.G
            r1 = 0
            r0.<init>(r1)
            M1.AbstractC0157x.f2044i = r0
            M1.G r0 = new M1.G
            r1 = 1
            r0.<init>(r1)
            M1.AbstractC0157x.f2045j = r0
            return
    }

    public static final R1.d a(v1.i r3) {
            R1.d r0 = new R1.d
            M1.t r1 = M1.C0153t.f2034e
            v1.g r1 = r3.j(r1)
            if (r1 == 0) goto Lb
            goto L15
        Lb:
            M1.X r1 = new M1.X
            r2 = 0
            r1.<init>(r2)
            v1.i r3 = r3.o(r1)
        L15:
            r0.<init>(r3)
            return r0
    }

    public static final void b(M1.InterfaceC0156w r2, java.util.concurrent.CancellationException r3) {
            v1.i r0 = r2.n()
            M1.t r1 = M1.C0153t.f2034e
            v1.g r0 = r0.j(r1)
            M1.U r0 = (M1.U) r0
            if (r0 == 0) goto L12
            r0.a(r3)
            return
        L12:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Scope cannot be cancelled because it does not have a job: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final java.lang.Object c(M1.U r1, x1.i r2) {
            r0 = 0
            r1.a(r0)
            java.lang.Object r1 = r1.u(r2)
            w1.a r2 = w1.a.f7763d
            if (r1 != r2) goto Ld
            goto Lf
        Ld:
            r1.m r1 = r1.C0871m.f7018a
        Lf:
            return r1
    }

    public static final java.lang.Object d(kotlin.jvm.functions.Function2 r2, v1.d r3) {
            R1.r r0 = new R1.r
            v1.i r1 = r3.l()
            r0.<init>(r3, r1)
            java.lang.Object r2 = a.AbstractC0220a.L(r0, r0, r2)
            return r2
    }

    public static final java.lang.Object e(long r4, x1.c r6) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1.m r1 = r1.C0871m.f7018a
            if (r0 > 0) goto L9
            return r1
        L9:
            M1.f r0 = new M1.f
            v1.d r6 = Y.h.w(r6)
            r2 = 1
            r0.<init>(r2, r6)
            r0.q()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L36
            v1.i r6 = r0.f2007h
            v1.e r2 = v1.e.f7353d
            v1.g r6 = r6.j(r2)
            boolean r2 = r6 instanceof M1.A
            if (r2 == 0) goto L2e
            M1.A r6 = (M1.A) r6
            goto L2f
        L2e:
            r6 = 0
        L2f:
            if (r6 != 0) goto L33
            M1.A r6 = M1.AbstractC0159z.f2048a
        L33:
            r6.h(r4, r0)
        L36:
            java.lang.Object r4 = r0.p()
            w1.a r5 = w1.a.f7763d
            if (r4 != r5) goto L3f
            return r4
        L3f:
            return r1
    }

    public static final void f(v1.i r1) {
            M1.t r0 = M1.C0153t.f2034e
            v1.g r1 = r1.j(r0)
            M1.U r1 = (M1.U) r1
            if (r1 == 0) goto L16
            boolean r0 = r1.b()
            if (r0 == 0) goto L11
            goto L16
        L11:
            java.util.concurrent.CancellationException r1 = r1.e()
            throw r1
        L16:
            return
    }

    public static final v1.i g(v1.i r4, v1.i r5, boolean r6) {
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            M1.p r0 = M1.C0150p.f2024g
            java.lang.Object r1 = r4.g(r6, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r6 = r5.g(r6, r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r1 != 0) goto L21
            if (r6 != 0) goto L21
            v1.i r4 = r4.o(r5)
            return r4
        L21:
            v1.j r0 = v1.j.f7354d
            M1.p r1 = new M1.p
            r2 = 2
            r3 = 2
            r1.<init>(r2, r3)
            java.lang.Object r4 = r4.g(r0, r1)
            v1.i r4 = (v1.i) r4
            if (r6 == 0) goto L3a
            v1.i r5 = (v1.i) r5
            M1.p r6 = M1.C0150p.f2023f
            java.lang.Object r5 = r5.g(r0, r6)
        L3a:
            v1.i r5 = (v1.i) r5
            v1.i r4 = r4.o(r5)
            return r4
    }

    public static final java.lang.String h(java.lang.Object r0) {
            int r0 = java.lang.System.identityHashCode(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            return r0
    }

    public static final M1.U i(v1.i r3) {
            M1.t r0 = M1.C0153t.f2034e
            v1.g r0 = r3.j(r0)
            M1.U r0 = (M1.U) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Current context doesn't contain Job in it: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final M1.C0140f j(v1.d r6) {
            boolean r0 = r6 instanceof R1.g
            if (r0 != 0) goto Lb
            M1.f r0 = new M1.f
            r1 = 1
            r0.<init>(r1, r6)
            return r0
        Lb:
            r0 = r6
            R1.g r0 = (R1.g) r0
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.g.f2787k
            java.lang.Object r2 = r1.get(r0)
            R1.u r3 = R1.a.f2778d
            r4 = 0
            if (r2 != 0) goto L1e
            r1.set(r0, r3)
            r2 = r4
            goto L2a
        L1e:
            boolean r5 = r2 instanceof M1.C0140f
            if (r5 == 0) goto L60
        L22:
            boolean r5 = r1.compareAndSet(r0, r2, r3)
            if (r5 == 0) goto L59
            M1.f r2 = (M1.C0140f) r2
        L2a:
            if (r2 == 0) goto L52
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r1 = r0.get(r2)
            boolean r3 = r1 instanceof M1.C0146l
            if (r3 == 0) goto L40
            M1.l r1 = (M1.C0146l) r1
            java.lang.Object r1 = r1.f2016d
            if (r1 == 0) goto L40
            r2.m()
            goto L4e
        L40:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = M1.C0140f.f2003i
            r3 = 536870911(0x1fffffff, float:1.0842021E-19)
            r1.set(r2, r3)
            M1.b r1 = M1.C0136b.f1988d
            r0.set(r2, r1)
            r4 = r2
        L4e:
            if (r4 != 0) goto L51
            goto L52
        L51:
            return r4
        L52:
            M1.f r0 = new M1.f
            r1 = 2
            r0.<init>(r1, r6)
            return r0
        L59:
            java.lang.Object r5 = r1.get(r0)
            if (r5 == r2) goto L22
            goto Le
        L60:
            if (r2 == r3) goto Le
            boolean r1 = r2 instanceof java.lang.Throwable
            if (r1 == 0) goto L67
            goto Le
        L67:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inconsistent state "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
    }

    public static final void k(java.lang.Throwable r3, v1.i r4) {
            M1.t r0 = M1.C0153t.f2033d     // Catch: java.lang.Throwable -> Le
            v1.g r0 = r4.j(r0)     // Catch: java.lang.Throwable -> Le
            M1.u r0 = (M1.InterfaceC0154u) r0     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            r0.y(r3, r4)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r0 = move-exception
            goto L14
        L10:
            R1.a.d(r3, r4)
            return
        L14:
            if (r3 != r0) goto L17
            goto L22
        L17:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Exception while trying to handle coroutine exception"
            r1.<init>(r2, r0)
            Y.f.h(r1, r3)
            r3 = r1
        L22:
            R1.a.d(r3, r4)
            return
    }

    public static /* synthetic */ M1.E l(M1.U r2, boolean r3, M1.Y r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r1 = 1
        Lb:
            M1.E r2 = r2.c(r3, r1, r4)
            return r2
    }

    public static final boolean m(M1.InterfaceC0156w r1) {
            v1.i r1 = r1.n()
            M1.t r0 = M1.C0153t.f2034e
            v1.g r1 = r1.j(r0)
            M1.U r1 = (M1.U) r1
            if (r1 == 0) goto L13
            boolean r1 = r1.b()
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public static final boolean n(v1.i r1) {
            M1.t r0 = M1.C0153t.f2034e
            v1.g r1 = r1.j(r0)
            M1.U r1 = (M1.U) r1
            if (r1 == 0) goto Lf
            boolean r1 = r1.b()
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public static final boolean o(int r2) {
            r0 = 1
            if (r2 == r0) goto L8
            r1 = 2
            if (r2 != r1) goto L7
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public static M1.k0 p(M1.InterfaceC0156w r2, v1.a r3, int r4, kotlin.jvm.functions.Function2 r5, int r6) {
            r0 = r6 & 1
            if (r0 == 0) goto L6
            v1.j r3 = v1.j.f7354d
        L6:
            r0 = 2
            r6 = r6 & r0
            r1 = 1
            if (r6 == 0) goto Lc
            r4 = r1
        Lc:
            v1.i r2 = r2.n()
            v1.i r2 = g(r2, r3, r1)
            T1.d r3 = M1.D.f1955a
            if (r2 == r3) goto L24
            v1.e r6 = v1.e.f7353d
            v1.g r6 = r2.j(r6)
            if (r6 != 0) goto L24
            v1.i r2 = r2.o(r3)
        L24:
            if (r4 == 0) goto L37
            if (r4 != r0) goto L2e
            M1.e0 r3 = new M1.e0
            r3.<init>(r2, r5)
            goto L33
        L2e:
            M1.k0 r3 = new M1.k0
            r3.<init>(r2, r1)
        L33:
            r3.g0(r4, r3, r5)
            return r3
        L37:
            r2 = 0
            throw r2
    }

    public static final java.lang.Object q(java.lang.Object r1) {
            boolean r0 = r1 instanceof M1.C0147m
            if (r0 == 0) goto Lc
            M1.m r1 = (M1.C0147m) r1
            java.lang.Throwable r1 = r1.f2019a
            r1.i r1 = Y.d.O(r1)
        Lc:
            return r1
    }

    public static final void r(M1.C0140f r2, v1.d r3, boolean r4) {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.C0140f.f2004j
            java.lang.Object r0 = r0.get(r2)
            java.lang.Throwable r1 = r2.d(r0)
            if (r1 == 0) goto L11
            r1.i r2 = Y.d.O(r1)
            goto L15
        L11:
            java.lang.Object r2 = r2.e(r0)
        L15:
            if (r4 == 0) goto L50
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"
            D1.i.c(r3, r4)
            R1.g r3 = (R1.g) r3
            x1.c r4 = r3.f2789h
            v1.i r0 = r4.l()
            java.lang.Object r3 = r3.f2791j
            java.lang.Object r3 = R1.a.m(r0, r3)
            R1.u r1 = R1.a.f2780f
            if (r3 == r1) goto L33
            M1.q0 r1 = v(r4, r0, r3)
            goto L34
        L33:
            r1 = 0
        L34:
            r4.r(r2)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L3f
            boolean r2 = r1.h0()
            if (r2 == 0) goto L53
        L3f:
            R1.a.g(r0, r3)
            goto L53
        L43:
            r2 = move-exception
            if (r1 == 0) goto L4c
            boolean r4 = r1.h0()
            if (r4 == 0) goto L4f
        L4c:
            R1.a.g(r0, r3)
        L4f:
            throw r2
        L50:
            r3.r(r2)
        L53:
            return
    }

    public static final java.lang.Object s(N1.d r6, kotlin.jvm.functions.Function2 r7) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            v1.e r1 = v1.e.f7353d
            v1.g r2 = r6.j(r1)
            v1.f r2 = (v1.f) r2
            v1.j r3 = v1.j.f7354d
            r4 = 1
            if (r2 != 0) goto L2c
            M1.L r2 = M1.n0.a()
            v1.i r6 = Y.d.g0(r6, r2)
            v1.i r6 = g(r3, r6, r4)
            T1.d r3 = M1.D.f1955a
            if (r6 == r3) goto L4c
            v1.g r1 = r6.j(r1)
            if (r1 != 0) goto L4c
            v1.i r6 = r6.o(r3)
            goto L4c
        L2c:
            boolean r5 = r2 instanceof M1.L
            if (r5 == 0) goto L32
            M1.L r2 = (M1.L) r2
        L32:
            java.lang.ThreadLocal r2 = M1.n0.f2022a
            java.lang.Object r2 = r2.get()
            M1.L r2 = (M1.L) r2
            v1.i r6 = g(r3, r6, r4)
            T1.d r3 = M1.D.f1955a
            if (r6 == r3) goto L4c
            v1.g r1 = r6.j(r1)
            if (r1 != 0) goto L4c
            v1.i r6 = r6.o(r3)
        L4c:
            M1.c r1 = new M1.c
            r1.<init>(r6, r0, r2)
            r1.g0(r4, r1, r7)
            r6 = 0
            M1.L r7 = r1.f1994h
            if (r7 == 0) goto L5e
            int r0 = M1.L.f1968i
            r7.r(r6)
        L5e:
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L9c
            if (r7 == 0) goto L6d
            long r2 = r7.w()     // Catch: java.lang.Throwable -> L6b
            goto L72
        L6b:
            r0 = move-exception
            goto La5
        L6d:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L72:
            java.lang.Object r0 = r1.Q()     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r0 instanceof M1.P     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L7e
            java.util.concurrent.locks.LockSupport.parkNanos(r1, r2)     // Catch: java.lang.Throwable -> L6b
            goto L5e
        L7e:
            if (r7 == 0) goto L85
            int r0 = M1.L.f1968i
            r7.l(r6)
        L85:
            java.lang.Object r6 = r1.Q()
            java.lang.Object r6 = u(r6)
            boolean r7 = r6 instanceof M1.C0147m
            if (r7 == 0) goto L95
            r7 = r6
            M1.m r7 = (M1.C0147m) r7
            goto L96
        L95:
            r7 = 0
        L96:
            if (r7 != 0) goto L99
            return r6
        L99:
            java.lang.Throwable r6 = r7.f2019a
            throw r6
        L9c:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L6b
            r0.<init>()     // Catch: java.lang.Throwable -> L6b
            r1.E(r0)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        La5:
            if (r7 == 0) goto Lac
            int r1 = M1.L.f1968i
            r7.l(r6)
        Lac:
            throw r0
    }

    public static final java.lang.String t(v1.d r3) {
            boolean r0 = r3 instanceof R1.g
            if (r0 == 0) goto L9
            java.lang.String r3 = r3.toString()
            goto L4f
        L9:
            r0 = 64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            r1.append(r3)     // Catch: java.lang.Throwable -> L22
            r1.append(r0)     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = h(r3)     // Catch: java.lang.Throwable -> L22
            r1.append(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L22
            goto L27
        L22:
            r1 = move-exception
            r1.i r1 = Y.d.O(r1)
        L27:
            java.lang.Throwable r2 = r1.AbstractC0868j.a(r1)
            if (r2 != 0) goto L2e
            goto L4c
        L2e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = h(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
        L4c:
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
        L4f:
            return r3
    }

    public static final java.lang.Object u(java.lang.Object r1) {
            boolean r0 = r1 instanceof M1.Q
            if (r0 == 0) goto L8
            r0 = r1
            M1.Q r0 = (M1.Q) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L11
            M1.P r0 = r0.f1974a
            if (r0 != 0) goto L10
            goto L11
        L10:
            r1 = r0
        L11:
            return r1
    }

    public static final M1.q0 v(v1.d r2, v1.i r3, java.lang.Object r4) {
            boolean r0 = r2 instanceof x1.d
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            M1.r0 r0 = M1.r0.f2031d
            v1.g r0 = r3.j(r0)
            if (r0 == 0) goto L28
            x1.d r2 = (x1.d) r2
        L10:
            boolean r0 = r2 instanceof M1.B
            if (r0 == 0) goto L15
            goto L23
        L15:
            x1.d r2 = r2.h()
            if (r2 != 0) goto L1c
            goto L23
        L1c:
            boolean r0 = r2 instanceof M1.q0
            if (r0 == 0) goto L10
            r1 = r2
            M1.q0 r1 = (M1.q0) r1
        L23:
            if (r1 == 0) goto L28
            r1.i0(r3, r4)
        L28:
            return r1
    }

    public static final java.lang.Object w(v1.i r4, kotlin.jvm.functions.Function2 r5, v1.d r6) {
            v1.i r0 = r6.l()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            M1.p r2 = M1.C0150p.f2024g
            java.lang.Object r1 = r4.g(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 0
            if (r1 != 0) goto L1a
            v1.i r4 = r0.o(r4)
            goto L1e
        L1a:
            v1.i r4 = g(r0, r4, r2)
        L1e:
            f(r4)
            if (r4 != r0) goto L2d
            R1.r r0 = new R1.r
            r0.<init>(r6, r4)
            java.lang.Object r4 = a.AbstractC0220a.L(r0, r0, r5)
            goto L8d
        L2d:
            v1.e r1 = v1.e.f7353d
            v1.g r3 = r4.j(r1)
            v1.g r0 = r0.j(r1)
            boolean r0 = D1.i.a(r3, r0)
            if (r0 == 0) goto L57
            M1.q0 r0 = new M1.q0
            r0.<init>(r6, r4)
            r4 = 0
            v1.i r6 = r0.f1983f
            java.lang.Object r4 = R1.a.m(r6, r4)
            java.lang.Object r5 = a.AbstractC0220a.L(r0, r0, r5)     // Catch: java.lang.Throwable -> L52
            R1.a.g(r6, r4)
            r4 = r5
            goto L8d
        L52:
            r5 = move-exception
            R1.a.g(r6, r4)
            throw r5
        L57:
            M1.B r0 = new M1.B
            r0.<init>(r6, r4)
            F1.a.f0(r5, r0, r0)
        L5f:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = M1.B.f1953h
            int r5 = r4.get(r0)
            if (r5 == 0) goto L84
            r4 = 2
            if (r5 != r4) goto L7c
            java.lang.Object r4 = r0.Q()
            java.lang.Object r4 = u(r4)
            boolean r5 = r4 instanceof M1.C0147m
            if (r5 != 0) goto L77
            goto L8d
        L77:
            M1.m r4 = (M1.C0147m) r4
            java.lang.Throwable r4 = r4.f2019a
            throw r4
        L7c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Already suspended"
            r4.<init>(r5)
            throw r4
        L84:
            r5 = 1
            boolean r4 = r4.compareAndSet(r0, r2, r5)
            if (r4 == 0) goto L5f
            w1.a r4 = w1.a.f7763d
        L8d:
            return r4
    }
}
