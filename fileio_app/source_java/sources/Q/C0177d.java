package Q;
/* renamed from: Q.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0177d extends Q.i {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f2607n = null;

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2608e;

    /* renamed from: f  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2609f;

    /* renamed from: g  reason: collision with root package name */
    public int f2610g;

    /* renamed from: h  reason: collision with root package name */
    public j.C f2611h;

    /* renamed from: i  reason: collision with root package name */
    public java.util.ArrayList f2612i;

    /* renamed from: j  reason: collision with root package name */
    public Q.n f2613j;

    /* renamed from: k  reason: collision with root package name */
    public int[] f2614k;

    /* renamed from: l  reason: collision with root package name */
    public int f2615l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2616m;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            Q.C0177d.f2607n = r0
            return
    }

    public C0177d(int r1, Q.n r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f2608e = r3
            r0.f2609f = r4
            Q.n r1 = Q.n.f2640h
            r0.f2613j = r1
            int[] r1 = Q.C0177d.f2607n
            r0.f2614k = r1
            r1 = 1
            r0.f2615l = r1
            return
    }

    public void A(j.C r1) {
            r0 = this;
            r0.f2611h = r1
            return
    }

    public Q.C0177d B(kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11) {
            r9 = this;
            boolean r0 = r9.f2626c
            r1 = 0
            if (r0 != 0) goto L94
            boolean r0 = r9.f2616m
            if (r0 == 0) goto L14
            int r0 = r9.f2627d
            if (r0 < 0) goto Le
            goto L14
        Le:
            java.lang.String r10 = "Unsupported operation on a disposed or applied snapshot"
            G.C0089d.S(r10)
            throw r1
        L14:
            int r0 = r9.d()
            r9.z(r0)
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r2 = Q.p.f2651d     // Catch: java.lang.Throwable -> L91
            int r1 = r2 + 1
            Q.p.f2651d = r1     // Catch: java.lang.Throwable -> L91
            Q.n r1 = Q.p.f2650c     // Catch: java.lang.Throwable -> L91
            Q.n r1 = r1.e(r2)     // Catch: java.lang.Throwable -> L91
            Q.p.f2650c = r1     // Catch: java.lang.Throwable -> L91
            Q.n r1 = r9.e()     // Catch: java.lang.Throwable -> L91
            Q.n r3 = r1.e(r2)     // Catch: java.lang.Throwable -> L91
            r9.r(r3)     // Catch: java.lang.Throwable -> L91
            Q.e r7 = new Q.e     // Catch: java.lang.Throwable -> L91
            int r3 = r9.d()     // Catch: java.lang.Throwable -> L91
            r8 = 1
            int r3 = r3 + r8
            Q.n r3 = Q.p.e(r1, r3, r2)     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.functions.Function1 r1 = r9.x()     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.functions.Function1 r4 = Q.p.l(r10, r1, r8)     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.functions.Function1 r10 = r9.i()     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.functions.Function1 r5 = Q.p.b(r11, r10)     // Catch: java.lang.Throwable -> L91
            r1 = r7
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r0)
            boolean r10 = r9.f2616m
            if (r10 != 0) goto L90
            boolean r10 = r9.f2626c
            if (r10 != 0) goto L90
            int r10 = r9.d()
            monitor-enter(r0)
            int r11 = Q.p.f2651d     // Catch: java.lang.Throwable -> L8d
            int r1 = r11 + 1
            Q.p.f2651d = r1     // Catch: java.lang.Throwable -> L8d
            r9.q(r11)     // Catch: java.lang.Throwable -> L8d
            Q.n r11 = Q.p.f2650c     // Catch: java.lang.Throwable -> L8d
            int r1 = r9.d()     // Catch: java.lang.Throwable -> L8d
            Q.n r11 = r11.e(r1)     // Catch: java.lang.Throwable -> L8d
            Q.p.f2650c = r11     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r0)
            Q.n r11 = r9.e()
            int r10 = r10 + r8
            int r0 = r9.d()
            Q.n r10 = Q.p.e(r11, r10, r0)
            r9.r(r10)
            goto L90
        L8d:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L90:
            return r7
        L91:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L94:
            java.lang.String r10 = "Cannot use a disposed snapshot"
            G.C0089d.R(r10)
            throw r1
    }

    @Override // Q.i
    public final void b() {
            r2 = this;
            Q.n r0 = Q.p.f2650c
            int r1 = r2.d()
            Q.n r0 = r0.b(r1)
            Q.n r1 = r2.f2613j
            Q.n r0 = r0.a(r1)
            Q.p.f2650c = r0
            return
    }

    @Override // Q.i
    public void c() {
            r2 = this;
            boolean r0 = r2.f2626c
            if (r0 != 0) goto L1c
            r0 = 1
            r2.f2626c = r0
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = r2.f2627d     // Catch: java.lang.Throwable -> L19
            if (r1 < 0) goto L14
            Q.p.u(r1)     // Catch: java.lang.Throwable -> L19
            r1 = -1
            r2.f2627d = r1     // Catch: java.lang.Throwable -> L19
        L14:
            monitor-exit(r0)
            r2.l()
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L1c:
            return
    }

    @Override // Q.i
    public /* bridge */ /* synthetic */ kotlin.jvm.functions.Function1 f() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.x()
            return r0
    }

    @Override // Q.i
    public boolean g() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // Q.i
    public int h() {
            r1 = this;
            int r0 = r1.f2610g
            return r0
    }

    @Override // Q.i
    public kotlin.jvm.functions.Function1 i() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2609f
            return r0
    }

    @Override // Q.i
    public void k() {
            r1 = this;
            int r0 = r1.f2615l
            int r0 = r0 + 1
            r1.f2615l = r0
            return
    }

    @Override // Q.i
    public void l() {
            r15 = this;
            int r0 = r15.f2615l
            r1 = 0
            if (r0 <= 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = r1
        L8:
            r3 = 0
            if (r2 == 0) goto L8c
            int r0 = r0 + (-1)
            r15.f2615l = r0
            if (r0 != 0) goto L8b
            boolean r0 = r15.f2616m
            if (r0 != 0) goto L8b
            j.C r0 = r15.w()
            if (r0 == 0) goto L88
            boolean r2 = r15.f2616m
            if (r2 != 0) goto L82
            r15.A(r3)
            int r2 = r15.d()
            java.lang.Object[] r3 = r0.f4237b
            long[] r0 = r0.f4236a
            int r4 = r0.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L88
            r5 = r1
        L30:
            r6 = r0[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L7d
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L4a:
            if (r10 >= r8) goto L7b
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L77
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            Q.x r11 = (Q.x) r11
            Q.z r11 = r11.b()
        L60:
            if (r11 == 0) goto L77
            int r12 = r11.f2691a
            if (r12 == r2) goto L72
            Q.n r13 = r15.f2613j
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            boolean r12 = s1.l.O(r13, r12)
            if (r12 == 0) goto L74
        L72:
            r11.f2691a = r1
        L74:
            Q.z r11 = r11.f2692b
            goto L60
        L77:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L4a
        L7b:
            if (r8 != r9) goto L88
        L7d:
            if (r5 == r4) goto L88
            int r5 = r5 + 1
            goto L30
        L82:
            java.lang.String r0 = "Unsupported operation on a snapshot that has been applied"
            G.C0089d.S(r0)
            throw r3
        L88:
            r15.a()
        L8b:
            return
        L8c:
            java.lang.String r0 = "no pending nested snapshots"
            G.C0089d.R(r0)
            throw r3
    }

    @Override // Q.i
    public void m() {
            r1 = this;
            boolean r0 = r1.f2616m
            if (r0 != 0) goto Lc
            boolean r0 = r1.f2626c
            if (r0 == 0) goto L9
            goto Lc
        L9:
            r1.u()
        Lc:
            return
    }

    @Override // Q.i
    public void n(Q.x r2) {
            r1 = this;
            j.C r0 = r1.w()
            if (r0 != 0) goto L10
            int r0 = j.G.f4244a
            j.C r0 = new j.C
            r0.<init>()
            r1.A(r0)
        L10:
            r0.a(r2)
            return
    }

    @Override // Q.i
    public final void o() {
            r3 = this;
            int[] r0 = r3.f2614k
            int r0 = r0.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L10
            int[] r2 = r3.f2614k
            r2 = r2[r1]
            Q.p.u(r2)
            int r1 = r1 + 1
            goto L4
        L10:
            int r0 = r3.f2627d
            if (r0 < 0) goto L1a
            Q.p.u(r0)
            r0 = -1
            r3.f2627d = r0
        L1a:
            return
    }

    @Override // Q.i
    public void s(int r1) {
            r0 = this;
            r0.f2610g = r1
            return
    }

    @Override // Q.i
    public Q.i t(kotlin.jvm.functions.Function1 r7) {
            r6 = this;
            boolean r0 = r6.f2626c
            r1 = 0
            if (r0 != 0) goto L83
            boolean r0 = r6.f2616m
            if (r0 == 0) goto L14
            int r0 = r6.f2627d
            if (r0 < 0) goto Le
            goto L14
        Le:
            java.lang.String r7 = "Unsupported operation on a disposed or applied snapshot"
            G.C0089d.S(r7)
            throw r1
        L14:
            int r0 = r6.d()
            int r1 = r6.d()
            r6.z(r1)
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            int r2 = Q.p.f2651d     // Catch: java.lang.Throwable -> L80
            int r3 = r2 + 1
            Q.p.f2651d = r3     // Catch: java.lang.Throwable -> L80
            Q.n r3 = Q.p.f2650c     // Catch: java.lang.Throwable -> L80
            Q.n r3 = r3.e(r2)     // Catch: java.lang.Throwable -> L80
            Q.p.f2650c = r3     // Catch: java.lang.Throwable -> L80
            Q.f r3 = new Q.f     // Catch: java.lang.Throwable -> L80
            Q.n r4 = r6.e()     // Catch: java.lang.Throwable -> L80
            r5 = 1
            int r0 = r0 + r5
            Q.n r0 = Q.p.e(r4, r0, r2)     // Catch: java.lang.Throwable -> L80
            kotlin.jvm.functions.Function1 r4 = r6.x()     // Catch: java.lang.Throwable -> L80
            kotlin.jvm.functions.Function1 r7 = Q.p.l(r7, r4, r5)     // Catch: java.lang.Throwable -> L80
            r3.<init>(r2, r0, r7, r6)     // Catch: java.lang.Throwable -> L80
            monitor-exit(r1)
            boolean r7 = r6.f2616m
            if (r7 != 0) goto L7f
            boolean r7 = r6.f2626c
            if (r7 != 0) goto L7f
            int r7 = r6.d()
            monitor-enter(r1)
            int r0 = Q.p.f2651d     // Catch: java.lang.Throwable -> L7c
            int r2 = r0 + 1
            Q.p.f2651d = r2     // Catch: java.lang.Throwable -> L7c
            r6.q(r0)     // Catch: java.lang.Throwable -> L7c
            Q.n r0 = Q.p.f2650c     // Catch: java.lang.Throwable -> L7c
            int r2 = r6.d()     // Catch: java.lang.Throwable -> L7c
            Q.n r0 = r0.e(r2)     // Catch: java.lang.Throwable -> L7c
            Q.p.f2650c = r0     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r1)
            Q.n r0 = r6.e()
            int r7 = r7 + r5
            int r1 = r6.d()
            Q.n r7 = Q.p.e(r0, r7, r1)
            r6.r(r7)
            goto L7f
        L7c:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
        L7f:
            return r3
        L80:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
        L83:
            java.lang.String r7 = "Cannot use a disposed snapshot"
            G.C0089d.R(r7)
            throw r1
    }

    public final void u() {
            r4 = this;
            int r0 = r4.d()
            r4.z(r0)
            boolean r0 = r4.f2616m
            if (r0 != 0) goto L41
            boolean r0 = r4.f2626c
            if (r0 != 0) goto L41
            int r0 = r4.d()
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            int r2 = Q.p.f2651d     // Catch: java.lang.Throwable -> L3e
            int r3 = r2 + 1
            Q.p.f2651d = r3     // Catch: java.lang.Throwable -> L3e
            r4.q(r2)     // Catch: java.lang.Throwable -> L3e
            Q.n r2 = Q.p.f2650c     // Catch: java.lang.Throwable -> L3e
            int r3 = r4.d()     // Catch: java.lang.Throwable -> L3e
            Q.n r2 = r2.e(r3)     // Catch: java.lang.Throwable -> L3e
            Q.p.f2650c = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r1)
            Q.n r1 = r4.e()
            int r0 = r0 + 1
            int r2 = r4.d()
            Q.n r0 = Q.p.e(r1, r0, r2)
            r4.r(r0)
            goto L41
        L3e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L41:
            return
    }

    public Q.t v() {
            r21 = this;
            r1 = r21
            j.C r0 = r21.w()
            r2 = 0
            if (r0 == 0) goto L24
            java.util.concurrent.atomic.AtomicReference r3 = Q.p.f2656i
            java.lang.Object r4 = r3.get()
            Q.d r4 = (Q.C0177d) r4
            Q.n r5 = Q.p.f2650c
            java.lang.Object r3 = r3.get()
            Q.c r3 = (Q.C0176c) r3
            int r3 = r3.f2625b
            Q.n r3 = r5.b(r3)
            java.util.HashMap r3 = Q.p.c(r4, r1, r3)
            goto L25
        L24:
            r3 = r2
        L25:
            s1.t r4 = s1.t.f7169d
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.p.d(r21)     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L69
            int r6 = r0.f4239d     // Catch: java.lang.Throwable -> L66
            if (r6 != 0) goto L34
            goto L69
        L34:
            java.util.concurrent.atomic.AtomicReference r4 = Q.p.f2656i     // Catch: java.lang.Throwable -> L66
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L66
            Q.c r4 = (Q.C0176c) r4     // Catch: java.lang.Throwable -> L66
            int r6 = Q.p.f2651d     // Catch: java.lang.Throwable -> L66
            Q.n r7 = Q.p.f2650c     // Catch: java.lang.Throwable -> L66
            int r8 = r4.f2625b     // Catch: java.lang.Throwable -> L66
            Q.n r7 = r7.b(r8)     // Catch: java.lang.Throwable -> L66
            Q.t r3 = r1.y(r6, r3, r7)     // Catch: java.lang.Throwable -> L66
            Q.k r6 = Q.k.f2628b     // Catch: java.lang.Throwable -> L66
            boolean r6 = r3.equals(r6)     // Catch: java.lang.Throwable -> L66
            if (r6 != 0) goto L54
            monitor-exit(r5)
            return r3
        L54:
            r21.b()     // Catch: java.lang.Throwable -> L66
            Q.o r3 = Q.o.f2646g     // Catch: java.lang.Throwable -> L66
            Q.p.v(r4, r3)     // Catch: java.lang.Throwable -> L66
            j.C r3 = r4.f2611h     // Catch: java.lang.Throwable -> L66
            r1.A(r2)     // Catch: java.lang.Throwable -> L66
            r4.f2611h = r2     // Catch: java.lang.Throwable -> L66
            java.lang.Object r4 = Q.p.f2654g     // Catch: java.lang.Throwable -> L66
            goto L87
        L66:
            r0 = move-exception
            goto L188
        L69:
            r21.b()     // Catch: java.lang.Throwable -> L66
            java.util.concurrent.atomic.AtomicReference r3 = Q.p.f2656i     // Catch: java.lang.Throwable -> L66
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L66
            Q.c r3 = (Q.C0176c) r3     // Catch: java.lang.Throwable -> L66
            Q.o r6 = Q.o.f2646g     // Catch: java.lang.Throwable -> L66
            Q.p.v(r3, r6)     // Catch: java.lang.Throwable -> L66
            j.C r3 = r3.f2611h     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L86
            boolean r6 = r3.h()     // Catch: java.lang.Throwable -> L66
            if (r6 == 0) goto L86
            java.lang.Object r4 = Q.p.f2654g     // Catch: java.lang.Throwable -> L66
            goto L87
        L86:
            r3 = r2
        L87:
            monitor-exit(r5)
            r5 = 1
            r1.f2616m = r5
            if (r3 == 0) goto Lab
            I.f r6 = new I.f
            r6.<init>(r3)
            boolean r7 = r3.g()
            if (r7 != 0) goto Lab
            int r7 = r4.size()
            r8 = 0
        L9d:
            if (r8 >= r7) goto Lab
            java.lang.Object r9 = r4.get(r8)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r9.invoke(r6, r1)
            int r8 = r8 + 1
            goto L9d
        Lab:
            if (r0 == 0) goto Lcb
            boolean r6 = r0.h()
            if (r6 == 0) goto Lcb
            I.f r6 = new I.f
            r6.<init>(r0)
            int r7 = r4.size()
            r8 = 0
        Lbd:
            if (r8 >= r7) goto Lcb
            java.lang.Object r9 = r4.get(r8)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r9.invoke(r6, r1)
            int r8 = r8 + 1
            goto Lbd
        Lcb:
            java.lang.Object r4 = Q.p.f2649b
            monitor-enter(r4)
            r21.o()     // Catch: java.lang.Throwable -> L114
            Q.p.g()     // Catch: java.lang.Throwable -> L114
            r8 = 255(0xff, double:1.26E-321)
            r10 = 7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r13 = 8
            if (r3 == 0) goto L125
            java.lang.Object[] r14 = r3.f4237b     // Catch: java.lang.Throwable -> L114
            long[] r3 = r3.f4236a     // Catch: java.lang.Throwable -> L114
            int r15 = r3.length     // Catch: java.lang.Throwable -> L114
            int r15 = r15 + (-2)
            if (r15 < 0) goto L125
            r5 = 0
        Lea:
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L114
            r18 = r3
            long r2 = ~r6     // Catch: java.lang.Throwable -> L114
            long r2 = r2 << r10
            long r2 = r2 & r6
            long r2 = r2 & r11
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 == 0) goto L11d
            int r2 = r5 - r15
            int r2 = ~r2     // Catch: java.lang.Throwable -> L114
            int r2 = r2 >>> 31
            int r2 = 8 - r2
            r3 = 0
        Lfe:
            if (r3 >= r2) goto L11b
            long r19 = r6 & r8
            r16 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 >= 0) goto L117
            int r19 = r5 << 3
            int r19 = r19 + r3
            r19 = r14[r19]     // Catch: java.lang.Throwable -> L114
            Q.x r19 = (Q.x) r19     // Catch: java.lang.Throwable -> L114
            Q.p.q(r19)     // Catch: java.lang.Throwable -> L114
            goto L117
        L114:
            r0 = move-exception
            goto L186
        L117:
            long r6 = r6 >> r13
            int r3 = r3 + 1
            goto Lfe
        L11b:
            if (r2 != r13) goto L125
        L11d:
            if (r5 == r15) goto L125
            int r5 = r5 + 1
            r3 = r18
            r2 = 0
            goto Lea
        L125:
            if (r0 == 0) goto L168
            java.lang.Object[] r2 = r0.f4237b     // Catch: java.lang.Throwable -> L114
            long[] r0 = r0.f4236a     // Catch: java.lang.Throwable -> L114
            int r3 = r0.length     // Catch: java.lang.Throwable -> L114
            int r3 = r3 + (-2)
            if (r3 < 0) goto L168
            r5 = 0
        L131:
            r6 = r0[r5]     // Catch: java.lang.Throwable -> L114
            long r14 = ~r6     // Catch: java.lang.Throwable -> L114
            long r14 = r14 << r10
            long r14 = r14 & r6
            long r14 = r14 & r11
            int r14 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r14 == 0) goto L161
            int r14 = r5 - r3
            int r14 = ~r14     // Catch: java.lang.Throwable -> L114
            int r14 = r14 >>> 31
            int r14 = 8 - r14
            r15 = 0
        L143:
            if (r15 >= r14) goto L15c
            long r18 = r6 & r8
            r16 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 >= 0) goto L158
            int r18 = r5 << 3
            int r18 = r18 + r15
            r18 = r2[r18]     // Catch: java.lang.Throwable -> L114
            Q.x r18 = (Q.x) r18     // Catch: java.lang.Throwable -> L114
            Q.p.q(r18)     // Catch: java.lang.Throwable -> L114
        L158:
            long r6 = r6 >> r13
            int r15 = r15 + 1
            goto L143
        L15c:
            r16 = 128(0x80, double:6.3E-322)
            if (r14 != r13) goto L168
            goto L163
        L161:
            r16 = 128(0x80, double:6.3E-322)
        L163:
            if (r5 == r3) goto L168
            int r5 = r5 + 1
            goto L131
        L168:
            java.util.ArrayList r0 = r1.f2612i     // Catch: java.lang.Throwable -> L114
            if (r0 == 0) goto L17f
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L114
            r5 = 0
        L171:
            if (r5 >= r2) goto L17f
            java.lang.Object r3 = r0.get(r5)     // Catch: java.lang.Throwable -> L114
            Q.x r3 = (Q.x) r3     // Catch: java.lang.Throwable -> L114
            Q.p.q(r3)     // Catch: java.lang.Throwable -> L114
            int r5 = r5 + 1
            goto L171
        L17f:
            r0 = 0
            r1.f2612i = r0     // Catch: java.lang.Throwable -> L114
            monitor-exit(r4)
            Q.k r0 = Q.k.f2628b
            return r0
        L186:
            monitor-exit(r4)
            throw r0
        L188:
            monitor-exit(r5)
            throw r0
    }

    public j.C w() {
            r1 = this;
            j.C r0 = r1.f2611h
            return r0
    }

    public kotlin.jvm.functions.Function1 x() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2608e
            return r0
    }

    public final Q.t y(int r23, java.util.HashMap r24, Q.n r25) {
            r22 = this;
            r1 = r22
            r0 = r24
            Q.n r2 = r22.e()
            int r3 = r22.d()
            Q.n r2 = r2.e(r3)
            Q.n r3 = r1.f2613j
            Q.n r2 = r2.d(r3)
            j.C r3 = r22.w()
            D1.i.b(r3)
            java.lang.Object[] r4 = r3.f4237b
            long[] r5 = r3.f4236a
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L13c
            r9 = 0
            r10 = 0
            r11 = 0
        L29:
            r12 = r5[r9]
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L124
            int r14 = r9 - r6
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r8 = 0
        L46:
            if (r8 >= r14) goto L119
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r12 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L103
            int r17 = r9 << 3
            int r17 = r17 + r8
            r17 = r4[r17]
            r15 = r17
            Q.x r15 = (Q.x) r15
            Q.z r7 = r15.b()
            r19 = r4
            r20 = r5
            r4 = r23
            r5 = r25
            Q.z r1 = Q.p.s(r7, r4, r5)
            if (r1 != 0) goto L71
        L6e:
            r21 = r2
            goto L83
        L71:
            int r4 = r22.d()
            Q.z r4 = Q.p.s(r7, r4, r2)
            if (r4 != 0) goto L7c
            goto L6e
        L7c:
            r21 = r2
            int r2 = r4.f2691a
            r5 = 1
            if (r2 != r5) goto L86
        L83:
            r1 = 0
            goto L100
        L86:
            boolean r2 = r1.equals(r4)
            if (r2 != 0) goto L83
            int r2 = r22.d()
            Q.n r5 = r22.e()
            Q.z r2 = Q.p.s(r7, r2, r5)
            if (r2 == 0) goto Lfb
            if (r0 == 0) goto La4
            java.lang.Object r5 = r0.get(r1)
            Q.z r5 = (Q.z) r5
            if (r5 != 0) goto La8
        La4:
            Q.z r5 = r15.c(r4, r1, r2)
        La8:
            if (r5 != 0) goto Lb0
            Q.j r0 = new Q.j
            r0.<init>()
            return r0
        Lb0:
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L83
            boolean r2 = r5.equals(r1)
            if (r2 == 0) goto Lda
            if (r10 != 0) goto Lc3
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        Lc3:
            Q.z r1 = r1.b()
            r1.g r2 = new r1.g
            r2.<init>(r15, r1)
            r10.add(r2)
            if (r11 != 0) goto Ld6
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        Ld6:
            r11.add(r15)
            goto L83
        Lda:
            if (r10 != 0) goto Le1
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        Le1:
            boolean r1 = r5.equals(r4)
            if (r1 != 0) goto Led
            r1.g r1 = new r1.g
            r1.<init>(r15, r5)
            goto Lf7
        Led:
            Q.z r1 = r4.b()
            r1.g r2 = new r1.g
            r2.<init>(r15, r1)
            r1 = r2
        Lf7:
            r10.add(r1)
            goto L83
        Lfb:
            Q.p.r()
            r1 = 0
            throw r1
        L100:
            r2 = 8
            goto L10b
        L103:
            r21 = r2
            r19 = r4
            r20 = r5
            r1 = 0
            r2 = r15
        L10b:
            long r12 = r12 >> r2
            int r8 = r8 + 1
            r1 = r22
            r15 = r2
            r4 = r19
            r5 = r20
            r2 = r21
            goto L46
        L119:
            r21 = r2
            r19 = r4
            r20 = r5
            r2 = r15
            r1 = 0
            if (r14 != r2) goto L140
            goto L12b
        L124:
            r21 = r2
            r19 = r4
            r20 = r5
            r1 = 0
        L12b:
            if (r9 == r6) goto L139
            int r9 = r9 + 1
            r1 = r22
            r4 = r19
            r5 = r20
            r2 = r21
            goto L29
        L139:
            r7 = r10
            r1 = r11
            goto L13e
        L13c:
            r1 = 0
            r7 = r1
        L13e:
            r11 = r1
            r10 = r7
        L140:
            if (r10 == 0) goto L173
            r22.u()
            int r0 = r10.size()
            r1 = 0
        L14a:
            if (r1 >= r0) goto L173
            java.lang.Object r2 = r10.get(r1)
            r1.g r2 = (r1.C0865g) r2
            java.lang.Object r4 = r2.f7011d
            Q.x r4 = (Q.x) r4
            java.lang.Object r2 = r2.f7012e
            Q.z r2 = (Q.z) r2
            int r5 = r22.d()
            r2.f2691a = r5
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.z r6 = r4.b()     // Catch: java.lang.Throwable -> L170
            r2.f2692b = r6     // Catch: java.lang.Throwable -> L170
            r4.a(r2)     // Catch: java.lang.Throwable -> L170
            monitor-exit(r5)
            int r1 = r1 + 1
            goto L14a
        L170:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L173:
            if (r11 == 0) goto L196
            int r0 = r11.size()
            r8 = 0
        L17a:
            if (r8 >= r0) goto L188
            java.lang.Object r1 = r11.get(r8)
            Q.x r1 = (Q.x) r1
            r3.j(r1)
            int r8 = r8 + 1
            goto L17a
        L188:
            r1 = r22
            java.util.ArrayList r0 = r1.f2612i
            if (r0 != 0) goto L18f
            goto L193
        L18f:
            java.util.ArrayList r11 = s1.l.Y(r0, r11)
        L193:
            r1.f2612i = r11
            goto L198
        L196:
            r1 = r22
        L198:
            Q.k r0 = Q.k.f2628b
            return r0
    }

    public final void z(int r3) {
            r2 = this;
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            Q.n r1 = r2.f2613j     // Catch: java.lang.Throwable -> Ld
            Q.n r3 = r1.e(r3)     // Catch: java.lang.Throwable -> Ld
            r2.f2613j = r3     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return
        Ld:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }
}
