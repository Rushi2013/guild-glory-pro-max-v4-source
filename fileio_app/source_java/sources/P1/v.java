package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class v extends Q1.b implements P1.q, P1.InterfaceC0170e, Q1.p {

    /* renamed from: h  reason: collision with root package name */
    public final int f2567h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2568i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2569j;

    /* renamed from: k  reason: collision with root package name */
    public java.lang.Object[] f2570k;

    /* renamed from: l  reason: collision with root package name */
    public long f2571l;

    /* renamed from: m  reason: collision with root package name */
    public long f2572m;

    /* renamed from: n  reason: collision with root package name */
    public int f2573n;

    /* renamed from: o  reason: collision with root package name */
    public int f2574o;

    public v(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f2567h = r1
            r0.f2568i = r2
            r0.f2569j = r3
            return
    }

    public static void k(P1.v r8, P1.InterfaceC0171f r9, v1.d r10) {
            boolean r0 = r10 instanceof P1.u
            if (r0 == 0) goto L13
            r0 = r10
            P1.u r0 = (P1.u) r0
            int r1 = r0.f2566m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2566m = r1
            goto L18
        L13:
            P1.u r0 = new P1.u
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f2564k
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2566m
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            M1.U r8 = r0.f2563j
            P1.x r9 = r0.f2562i
            P1.f r2 = r0.f2561h
            P1.v r5 = r0.f2560g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb5
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            M1.U r8 = r0.f2563j
            P1.x r9 = r0.f2562i
            P1.f r2 = r0.f2561h
            P1.v r5 = r0.f2560g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            P1.x r9 = r0.f2562i
            P1.f r8 = r0.f2561h
            P1.v r2 = r0.f2560g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb5
        L5e:
            Y.d.o0(r10)
            Q1.d r10 = r8.b()
            P1.x r10 = (P1.x) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            v1.i r2 = r0.f7892e     // Catch: java.lang.Throwable -> Lb2
            D1.i.b(r2)     // Catch: java.lang.Throwable -> Lb2
            M1.t r5 = M1.C0153t.f2034e     // Catch: java.lang.Throwable -> Lb2
            v1.g r2 = r2.j(r5)     // Catch: java.lang.Throwable -> Lb2
            M1.U r2 = (M1.U) r2     // Catch: java.lang.Throwable -> Lb2
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.t(r9)     // Catch: java.lang.Throwable -> L38
            R1.u r6 = P1.w.f2575a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.f2560g = r5     // Catch: java.lang.Throwable -> L38
            r0.f2561h = r2     // Catch: java.lang.Throwable -> L38
            r0.f2562i = r9     // Catch: java.lang.Throwable -> L38
            r0.f2563j = r8     // Catch: java.lang.Throwable -> L38
            r0.f2566m = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.g(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            return
        L93:
            if (r8 == 0) goto La1
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.e()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La1:
            r0.f2560g = r5     // Catch: java.lang.Throwable -> L38
            r0.f2561h = r2     // Catch: java.lang.Throwable -> L38
            r0.f2562i = r9     // Catch: java.lang.Throwable -> L38
            r0.f2563j = r8     // Catch: java.lang.Throwable -> L38
            r0.f2566m = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb5:
            r5.e(r9)
            throw r8
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r10, v1.d r11) {
            r9 = this;
            boolean r0 = r9.q(r10)
            if (r0 == 0) goto La
            r1.m r10 = r1.C0871m.f7018a
            goto L7f
        La:
            M1.f r6 = new M1.f
            v1.d r11 = Y.h.w(r11)
            r7 = 1
            r6.<init>(r7, r11)
            r6.q()
            v1.d[] r11 = Q1.c.f2720a
            monitor-enter(r9)
            boolean r0 = r9.r(r10)     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L2d
            r1.m r10 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> L2b
            r6.r(r10)     // Catch: java.lang.Throwable -> L2b
            v1.d[] r10 = r9.n(r11)     // Catch: java.lang.Throwable -> L2b
            r11 = 0
            goto L53
        L2b:
            r10 = move-exception
            goto L80
        L2d:
            P1.t r8 = new P1.t     // Catch: java.lang.Throwable -> L2b
            long r0 = r9.o()     // Catch: java.lang.Throwable -> L2b
            int r2 = r9.f2573n     // Catch: java.lang.Throwable -> L2b
            int r3 = r9.f2574o     // Catch: java.lang.Throwable -> L2b
            int r2 = r2 + r3
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2b
            long r2 = r2 + r0
            r0 = r8
            r1 = r9
            r4 = r10
            r5 = r6
            r0.<init>(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L2b
            r9.m(r8)     // Catch: java.lang.Throwable -> L2b
            int r10 = r9.f2574o     // Catch: java.lang.Throwable -> L2b
            int r10 = r10 + r7
            r9.f2574o = r10     // Catch: java.lang.Throwable -> L2b
            int r10 = r9.f2568i     // Catch: java.lang.Throwable -> L2b
            if (r10 != 0) goto L51
            v1.d[] r11 = r9.n(r11)     // Catch: java.lang.Throwable -> L2b
        L51:
            r10 = r11
            r11 = r8
        L53:
            monitor-exit(r9)
            if (r11 == 0) goto L5f
            M1.F r0 = new M1.F
            r1 = 0
            r0.<init>(r1, r11)
            r6.t(r0)
        L5f:
            int r11 = r10.length
            r0 = 0
        L61:
            if (r0 >= r11) goto L6f
            r1 = r10[r0]
            if (r1 == 0) goto L6c
            r1.m r2 = r1.C0871m.f7018a
            r1.r(r2)
        L6c:
            int r0 = r0 + 1
            goto L61
        L6f:
            java.lang.Object r10 = r6.p()
            w1.a r11 = w1.a.f7763d
            if (r10 != r11) goto L78
            goto L7a
        L78:
            r1.m r10 = r1.C0871m.f7018a
        L7a:
            if (r10 != r11) goto L7d
            goto L7f
        L7d:
            r1.m r10 = r1.C0871m.f7018a
        L7f:
            return r10
        L80:
            monitor-exit(r9)
            throw r10
    }

    @Override // Q1.b
    public final Q1.d c() {
            r3 = this;
            P1.x r0 = new P1.x
            r0.<init>()
            r1 = -1
            r0.f2578a = r1
            return r0
    }

    @Override // Q1.b
    public final Q1.d[] d() {
            r1 = this;
            r0 = 2
            P1.x[] r0 = new P1.x[r0]
            return r0
    }

    public final java.lang.Object g(P1.x r6, P1.u r7) {
            r5 = this;
            M1.f r0 = new M1.f
            v1.d r7 = Y.h.w(r7)
            r1 = 1
            r0.<init>(r1, r7)
            r0.q()
            monitor-enter(r5)
            long r1 = r5.s(r6)     // Catch: java.lang.Throwable -> L2d
            r3 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 >= 0) goto L1b
            r6.f2579b = r0     // Catch: java.lang.Throwable -> L2d
            goto L20
        L1b:
            r1.m r6 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> L2d
            r0.r(r6)     // Catch: java.lang.Throwable -> L2d
        L20:
            monitor-exit(r5)
            java.lang.Object r6 = r0.p()
            w1.a r7 = w1.a.f7763d
            if (r6 != r7) goto L2a
            return r6
        L2a:
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L2d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    @Override // Q1.p
    public final P1.InterfaceC0170e h(v1.i r2, int r3, int r4) {
            r1 = this;
            if (r3 == 0) goto L5
            r0 = -3
            if (r3 != r0) goto La
        L5:
            r0 = 1
            if (r4 != r0) goto La
            r0 = r1
            goto Lf
        La:
            Q1.i r0 = new Q1.i
            r0.<init>(r1, r2, r3, r4)
        Lf:
            return r0
    }

    @Override // P1.InterfaceC0170e
    public final java.lang.Object i(P1.InterfaceC0171f r1, v1.d r2) {
            r0 = this;
            k(r0, r1, r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }

    public final void j() {
            r8 = this;
            int r0 = r8.f2568i
            r1 = 1
            if (r0 != 0) goto La
            int r0 = r8.f2574o
            if (r0 > r1) goto La
            return
        La:
            java.lang.Object[] r0 = r8.f2570k
            D1.i.b(r0)
        Lf:
            int r2 = r8.f2574o
            if (r2 <= 0) goto L3f
            long r2 = r8.o()
            int r4 = r8.f2573n
            int r5 = r8.f2574o
            int r4 = r4 + r5
            long r6 = (long) r4
            long r2 = r2 + r6
            r6 = 1
            long r2 = r2 - r6
            int r2 = (int) r2
            int r3 = r0.length
            int r3 = r3 - r1
            r2 = r2 & r3
            r2 = r0[r2]
            R1.u r3 = P1.w.f2575a
            if (r2 != r3) goto L3f
            int r5 = r5 + (-1)
            r8.f2574o = r5
            long r2 = r8.o()
            int r4 = r8.f2573n
            int r5 = r8.f2574o
            int r4 = r4 + r5
            long r4 = (long) r4
            long r2 = r2 + r4
            r4 = 0
            P1.w.b(r0, r2, r4)
            goto Lf
        L3f:
            return
    }

    public final void l() {
            r10 = this;
            java.lang.Object[] r0 = r10.f2570k
            D1.i.b(r0)
            long r1 = r10.o()
            r3 = 0
            P1.w.b(r0, r1, r3)
            int r0 = r10.f2573n
            int r0 = r0 + (-1)
            r10.f2573n = r0
            long r0 = r10.o()
            r2 = 1
            long r0 = r0 + r2
            long r2 = r10.f2571l
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L22
            r10.f2571l = r0
        L22:
            long r2 = r10.f2572m
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L4d
            int r2 = r10.f2717e
            if (r2 == 0) goto L4b
            Q1.d[] r2 = r10.f2716d
            if (r2 == 0) goto L4b
            int r3 = r2.length
            r4 = 0
        L32:
            if (r4 >= r3) goto L4b
            r5 = r2[r4]
            if (r5 == 0) goto L48
            P1.x r5 = (P1.x) r5
            long r6 = r5.f2578a
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L48
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L48
            r5.f2578a = r0
        L48:
            int r4 = r4 + 1
            goto L32
        L4b:
            r10.f2572m = r0
        L4d:
            return
    }

    public final void m(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f2573n
            int r1 = r6.f2574o
            int r0 = r0 + r1
            java.lang.Object[] r1 = r6.f2570k
            r2 = 2
            if (r1 != 0) goto L11
            r1 = 0
            r3 = 0
            java.lang.Object[] r1 = r6.p(r1, r3, r2)
            goto L1a
        L11:
            int r3 = r1.length
            if (r0 < r3) goto L1a
            int r3 = r1.length
            int r3 = r3 * r2
            java.lang.Object[] r1 = r6.p(r1, r0, r3)
        L1a:
            long r2 = r6.o()
            long r4 = (long) r0
            long r2 = r2 + r4
            P1.w.b(r1, r2, r7)
            return
    }

    public final v1.d[] n(v1.d[] r11) {
            r10 = this;
            int r0 = r11.length
            int r1 = r10.f2717e
            if (r1 == 0) goto L43
            Q1.d[] r1 = r10.f2716d
            if (r1 == 0) goto L43
            int r2 = r1.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L43
            r4 = r1[r3]
            if (r4 == 0) goto L40
            P1.x r4 = (P1.x) r4
            M1.f r5 = r4.f2579b
            if (r5 != 0) goto L18
            goto L40
        L18:
            long r6 = r10.s(r4)
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L40
            int r6 = r11.length
            if (r0 < r6) goto L35
            int r6 = r11.length
            r7 = 2
            int r6 = r6 * r7
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r6)
            java.lang.String r6 = "copyOf(this, newSize)"
            D1.i.d(r11, r6)
        L35:
            r6 = r11
            v1.d[] r6 = (v1.d[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f2579b = r0
            r0 = r7
        L40:
            int r3 = r3 + 1
            goto Lb
        L43:
            v1.d[] r11 = (v1.d[]) r11
            return r11
    }

    public final long o() {
            r4 = this;
            long r0 = r4.f2572m
            long r2 = r4.f2571l
            long r0 = java.lang.Math.min(r0, r2)
            return r0
    }

    public final java.lang.Object[] p(java.lang.Object[] r8, int r9, int r10) {
            r7 = this;
            if (r10 <= 0) goto L20
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r7.f2570k = r10
            if (r8 != 0) goto L9
            return r10
        L9:
            long r0 = r7.o()
            r2 = 0
        Le:
            if (r2 >= r9) goto L1f
            long r3 = (long) r2
            long r3 = r3 + r0
            int r5 = (int) r3
            int r6 = r8.length
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r5 = r8[r5]
            P1.w.b(r10, r3, r5)
            int r2 = r2 + 1
            goto Le
        L1f:
            return r10
        L20:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Buffer size overflow"
            r8.<init>(r9)
            throw r8
    }

    public final boolean q(java.lang.Object r6) {
            r5 = this;
            v1.d[] r0 = Q1.c.f2720a
            monitor-enter(r5)
            boolean r6 = r5.r(r6)     // Catch: java.lang.Throwable -> L10
            r1 = 0
            if (r6 == 0) goto L12
            v1.d[] r0 = r5.n(r0)     // Catch: java.lang.Throwable -> L10
            r6 = 1
            goto L13
        L10:
            r6 = move-exception
            goto L24
        L12:
            r6 = r1
        L13:
            monitor-exit(r5)
            int r2 = r0.length
        L15:
            if (r1 >= r2) goto L23
            r3 = r0[r1]
            if (r3 == 0) goto L20
            r1.m r4 = r1.C0871m.f7018a
            r3.r(r4)
        L20:
            int r1 = r1 + 1
            goto L15
        L23:
            return r6
        L24:
            monitor-exit(r5)
            throw r6
    }

    public final boolean r(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f2717e
            int r1 = r12.f2567h
            r9 = 1
            if (r0 != 0) goto L22
            if (r1 != 0) goto La
            goto L21
        La:
            r12.m(r13)
            int r0 = r12.f2573n
            int r0 = r0 + r9
            r12.f2573n = r0
            if (r0 <= r1) goto L17
            r12.l()
        L17:
            long r0 = r12.o()
            int r2 = r12.f2573n
            long r2 = (long) r2
            long r0 = r0 + r2
            r12.f2572m = r0
        L21:
            return r9
        L22:
            int r0 = r12.f2573n
            int r2 = r12.f2568i
            if (r0 < r2) goto L3f
            long r3 = r12.f2572m
            long r5 = r12.f2571l
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L3f
            int r0 = r12.f2569j
            int r0 = m.AbstractC0457g.c(r0)
            if (r0 == 0) goto L3d
            r3 = 2
            if (r0 == r3) goto L3c
            goto L3f
        L3c:
            return r9
        L3d:
            r0 = 0
            return r0
        L3f:
            r12.m(r13)
            int r0 = r12.f2573n
            int r0 = r0 + r9
            r12.f2573n = r0
            if (r0 <= r2) goto L4c
            r12.l()
        L4c:
            long r2 = r12.o()
            int r0 = r12.f2573n
            long r4 = (long) r0
            long r2 = r2 + r4
            long r4 = r12.f2571l
            long r2 = r2 - r4
            int r0 = (int) r2
            if (r0 <= r1) goto L78
            r0 = 1
            long r1 = r4 + r0
            long r3 = r12.f2572m
            long r5 = r12.o()
            int r0 = r12.f2573n
            long r7 = (long) r0
            long r5 = r5 + r7
            long r7 = r12.o()
            int r0 = r12.f2573n
            long r10 = (long) r0
            long r7 = r7 + r10
            int r0 = r12.f2574o
            long r10 = (long) r0
            long r7 = r7 + r10
            r0 = r12
            r0.u(r1, r3, r5, r7)
        L78:
            return r9
    }

    public final long s(P1.x r7) {
            r6 = this;
            long r0 = r7.f2578a
            long r2 = r6.o()
            int r7 = r6.f2573n
            long r4 = (long) r7
            long r2 = r2 + r4
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto Lf
            return r0
        Lf:
            int r7 = r6.f2568i
            r2 = -1
            if (r7 <= 0) goto L16
            return r2
        L16:
            long r4 = r6.o()
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 <= 0) goto L1f
            return r2
        L1f:
            int r7 = r6.f2574o
            if (r7 != 0) goto L24
            return r2
        L24:
            return r0
    }

    public final java.lang.Object t(P1.x r9) {
            r8 = this;
            v1.d[] r0 = Q1.c.f2720a
            monitor-enter(r8)
            long r1 = r8.s(r9)     // Catch: java.lang.Throwable -> L10
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 >= 0) goto L12
            R1.u r9 = P1.w.f2575a     // Catch: java.lang.Throwable -> L10
            goto L34
        L10:
            r9 = move-exception
            goto L46
        L12:
            long r3 = r9.f2578a     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r0 = r8.f2570k     // Catch: java.lang.Throwable -> L10
            D1.i.b(r0)     // Catch: java.lang.Throwable -> L10
            int r5 = (int) r1     // Catch: java.lang.Throwable -> L10
            int r6 = r0.length     // Catch: java.lang.Throwable -> L10
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r0 = r0[r5]     // Catch: java.lang.Throwable -> L10
            boolean r5 = r0 instanceof P1.t     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L28
            P1.t r0 = (P1.t) r0     // Catch: java.lang.Throwable -> L10
            java.lang.Object r0 = r0.f2558f     // Catch: java.lang.Throwable -> L10
        L28:
            r5 = 1
            long r1 = r1 + r5
            r9.f2578a = r1     // Catch: java.lang.Throwable -> L10
            v1.d[] r9 = r8.v(r3)     // Catch: java.lang.Throwable -> L10
            r7 = r0
            r0 = r9
            r9 = r7
        L34:
            monitor-exit(r8)
            int r1 = r0.length
            r2 = 0
        L37:
            if (r2 >= r1) goto L45
            r3 = r0[r2]
            if (r3 == 0) goto L42
            r1.m r4 = r1.C0871m.f7018a
            r3.r(r4)
        L42:
            int r2 = r2 + 1
            goto L37
        L45:
            return r9
        L46:
            monitor-exit(r8)
            throw r9
    }

    public final void u(long r7, long r9, long r11, long r13) {
            r6 = this;
            long r0 = java.lang.Math.min(r9, r7)
            long r2 = r6.o()
        L8:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L19
            java.lang.Object[] r4 = r6.f2570k
            D1.i.b(r4)
            r5 = 0
            P1.w.b(r4, r2, r5)
            r4 = 1
            long r2 = r2 + r4
            goto L8
        L19:
            r6.f2571l = r7
            r6.f2572m = r9
            long r7 = r11 - r0
            int r7 = (int) r7
            r6.f2573n = r7
            long r13 = r13 - r11
            int r7 = (int) r13
            r6.f2574o = r7
            return
    }

    public final v1.d[] v(long r23) {
            r22 = this;
            r9 = r22
            long r0 = r9.f2572m
            int r0 = (r23 > r0 ? 1 : (r23 == r0 ? 0 : -1))
            v1.d[] r1 = Q1.c.f2720a
            if (r0 <= 0) goto Lb
            return r1
        Lb:
            long r2 = r22.o()
            int r0 = r9.f2573n
            long r4 = (long) r0
            long r4 = r4 + r2
            int r0 = r9.f2568i
            r6 = 1
            if (r0 != 0) goto L1e
            int r8 = r9.f2574o
            if (r8 <= 0) goto L1e
            long r4 = r4 + r6
        L1e:
            int r8 = r9.f2717e
            if (r8 == 0) goto L40
            Q1.d[] r8 = r9.f2716d
            if (r8 == 0) goto L40
            int r11 = r8.length
            r12 = 0
        L28:
            if (r12 >= r11) goto L40
            r13 = r8[r12]
            if (r13 == 0) goto L3d
            P1.x r13 = (P1.x) r13
            long r13 = r13.f2578a
            r15 = 0
            int r15 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r15 < 0) goto L3d
            int r15 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r15 >= 0) goto L3d
            r4 = r13
        L3d:
            int r12 = r12 + 1
            goto L28
        L40:
            long r11 = r9.f2572m
            int r8 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r8 > 0) goto L47
            return r1
        L47:
            long r11 = r22.o()
            int r8 = r9.f2573n
            long r13 = (long) r8
            long r11 = r11 + r13
            int r8 = r9.f2717e
            if (r8 <= 0) goto L5f
            long r13 = r11 - r4
            int r8 = (int) r13
            int r13 = r9.f2574o
            int r8 = r0 - r8
            int r8 = java.lang.Math.min(r13, r8)
            goto L61
        L5f:
            int r8 = r9.f2574o
        L61:
            int r13 = r9.f2574o
            long r13 = (long) r13
            long r13 = r13 + r11
            R1.u r15 = P1.w.f2575a
            if (r8 <= 0) goto Lb0
            v1.d[] r1 = new v1.d[r8]
            java.lang.Object[] r10 = r9.f2570k
            D1.i.b(r10)
            r16 = r4
            r4 = r11
            r6 = r4
            r11 = 0
        L75:
            int r12 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r12 >= 0) goto Lab
            int r12 = (int) r6
            r18 = r13
            int r13 = r10.length
            int r13 = r13 + (-1)
            r12 = r12 & r13
            r12 = r10[r12]
            if (r12 == r15) goto La4
            java.lang.String r13 = "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"
            D1.i.c(r12, r13)
            P1.t r12 = (P1.t) r12
            int r13 = r11 + 1
            M1.f r14 = r12.f2559g
            r1[r11] = r14
            P1.w.b(r10, r6, r15)
            java.lang.Object r11 = r12.f2558f
            P1.w.b(r10, r4, r11)
            r20 = 1
            long r11 = r4 + r20
            if (r13 >= r8) goto La2
            r4 = r11
            r11 = r13
            goto La6
        La2:
            r10 = r1
            goto Lb5
        La4:
            r20 = 1
        La6:
            long r6 = r6 + r20
            r13 = r18
            goto L75
        Lab:
            r18 = r13
            r10 = r1
            r11 = r4
            goto Lb5
        Lb0:
            r16 = r4
            r18 = r13
            goto La2
        Lb5:
            long r1 = r11 - r2
            int r1 = (int) r1
            int r2 = r9.f2717e
            if (r2 != 0) goto Lbe
            r3 = r11
            goto Lc0
        Lbe:
            r3 = r16
        Lc0:
            long r5 = r9.f2571l
            int r2 = r9.f2567h
            int r1 = java.lang.Math.min(r2, r1)
            long r1 = (long) r1
            long r1 = r11 - r1
            long r1 = java.lang.Math.max(r5, r1)
            if (r0 != 0) goto Leb
            int r0 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r0 >= 0) goto Leb
            java.lang.Object[] r0 = r9.f2570k
            D1.i.b(r0)
            int r5 = (int) r1
            int r6 = r0.length
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r0 = r0[r5]
            boolean r0 = D1.i.a(r0, r15)
            if (r0 == 0) goto Leb
            r5 = 1
            long r11 = r11 + r5
            long r1 = r1 + r5
        Leb:
            r5 = r11
            r0 = r22
            r7 = r18
            r0.u(r1, r3, r5, r7)
            r22.j()
            int r0 = r10.length
            if (r0 != 0) goto Lfa
            goto Lfe
        Lfa:
            v1.d[] r10 = r9.n(r10)
        Lfe:
            return r10
    }
}
