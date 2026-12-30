package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z0 extends G.r {

    /* renamed from: v  reason: collision with root package name */
    public static final P1.G f1628v = null;

    /* renamed from: w  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference f1629w = null;

    /* renamed from: a  reason: collision with root package name */
    public final G.C0095g f1630a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f1631b;

    /* renamed from: c  reason: collision with root package name */
    public M1.U f1632c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Throwable f1633d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.ArrayList f1634e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f1635f;

    /* renamed from: g  reason: collision with root package name */
    public j.C f1636g;

    /* renamed from: h  reason: collision with root package name */
    public final I.d f1637h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.ArrayList f1638i;

    /* renamed from: j  reason: collision with root package name */
    public final java.util.ArrayList f1639j;

    /* renamed from: k  reason: collision with root package name */
    public final java.util.LinkedHashMap f1640k;

    /* renamed from: l  reason: collision with root package name */
    public final java.util.LinkedHashMap f1641l;

    /* renamed from: m  reason: collision with root package name */
    public java.util.ArrayList f1642m;

    /* renamed from: n  reason: collision with root package name */
    public java.util.LinkedHashSet f1643n;

    /* renamed from: o  reason: collision with root package name */
    public M1.C0140f f1644o;

    /* renamed from: p  reason: collision with root package name */
    public A.Z f1645p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f1646q;

    /* renamed from: r  reason: collision with root package name */
    public final P1.G f1647r;

    /* renamed from: s  reason: collision with root package name */
    public final M1.X f1648s;

    /* renamed from: t  reason: collision with root package name */
    public final v1.i f1649t;

    /* renamed from: u  reason: collision with root package name */
    public final G.W f1650u;

    static {
            M.b r0 = M.b.f1944g
            P1.G r1 = new P1.G
            if (r0 != 0) goto L8
            R1.u r0 = Q1.c.f2721b
        L8:
            r1.<init>(r0)
            G.z0.f1628v = r1
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            G.z0.f1629w = r0
            return
    }

    public z0(v1.i r5) {
            r4 = this;
            r4.<init>()
            G.g r0 = new G.g
            A.K r1 = new A.K
            r2 = 6
            r1.<init>(r2, r4)
            r0.<init>(r1)
            r4.f1630a = r0
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r4.f1631b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f1634e = r1
            j.C r1 = new j.C
            r1.<init>()
            r4.f1636g = r1
            I.d r1 = new I.d
            r2 = 16
            G.u[] r2 = new G.C0122u[r2]
            r1.<init>(r2)
            r4.f1637h = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f1638i = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f1639j = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r4.f1640k = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r4.f1641l = r1
            G.t0 r1 = G.EnumC0121t0.f1567f
            P1.G r2 = new P1.G
            r2.<init>(r1)
            r4.f1647r = r2
            M1.t r1 = M1.C0153t.f2034e
            v1.g r1 = r5.j(r1)
            M1.U r1 = (M1.U) r1
            M1.X r2 = new M1.X
            r2.<init>(r1)
            A.h0 r1 = new A.h0
            r3 = 3
            r1.<init>(r3, r4)
            r2.p(r1)
            r4.f1648s = r2
            v1.i r5 = r5.o(r0)
            v1.i r5 = r5.o(r2)
            r4.f1649t = r5
            G.W r5 = new G.W
            r0 = 7
            r5.<init>(r0)
            r4.f1650u = r5
            return
    }

    public static /* synthetic */ void A(G.z0 r0, java.lang.Exception r1, boolean r2, int r3) {
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.z(r1, r3, r2)
            return
    }

    public static final G.C0122u p(G.z0 r5, G.C0122u r6, j.C r7) {
            G.p r0 = r6.f1588t
            boolean r0 = r0.f1499E
            r1 = 0
            if (r0 != 0) goto L86
            boolean r0 = r6.f1589u
            if (r0 != 0) goto L86
            java.util.LinkedHashSet r5 = r5.f1643n
            r0 = 1
            if (r5 == 0) goto L18
            boolean r5 = r5.contains(r6)
            if (r5 != r0) goto L18
            goto L86
        L18:
            A.h0 r5 = new A.h0
            r2 = 4
            r5.<init>(r2, r6)
            A.y r2 = new A.y
            r3 = 7
            r2.<init>(r6, r3, r7)
            Q.i r3 = Q.p.k()
            boolean r4 = r3 instanceof Q.C0177d
            if (r4 == 0) goto L2f
            Q.d r3 = (Q.C0177d) r3
            goto L30
        L2f:
            r3 = r1
        L30:
            if (r3 == 0) goto L7e
            Q.d r5 = r3.B(r5, r2)
            if (r5 == 0) goto L7e
            Q.i r2 = r5.j()     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L65
            boolean r3 = r7.h()     // Catch: java.lang.Throwable -> L63
            if (r3 != r0) goto L65
            A.g0 r3 = new A.g0     // Catch: java.lang.Throwable -> L63
            r4 = 1
            r3.<init>(r7, r4, r6)     // Catch: java.lang.Throwable -> L63
            G.p r7 = r6.f1588t     // Catch: java.lang.Throwable -> L63
            boolean r4 = r7.f1499E     // Catch: java.lang.Throwable -> L63
            if (r4 != 0) goto L5d
            r7.f1499E = r0     // Catch: java.lang.Throwable -> L63
            r0 = 0
            r3.invoke()     // Catch: java.lang.Throwable -> L59
            r7.f1499E = r0     // Catch: java.lang.Throwable -> L63
            goto L65
        L59:
            r6 = move-exception
            r7.f1499E = r0     // Catch: java.lang.Throwable -> L63
            throw r6     // Catch: java.lang.Throwable -> L63
        L5d:
            java.lang.String r6 = "Preparing a composition while composing is not supported"
            G.C0089d.u(r6)     // Catch: java.lang.Throwable -> L63
            throw r1     // Catch: java.lang.Throwable -> L63
        L63:
            r6 = move-exception
            goto L75
        L65:
            boolean r7 = r6.u()     // Catch: java.lang.Throwable -> L63
            Q.i.p(r2)     // Catch: java.lang.Throwable -> L79
            r(r5)
            if (r7 == 0) goto L72
            goto L73
        L72:
            r6 = r1
        L73:
            r1 = r6
            goto L86
        L75:
            Q.i.p(r2)     // Catch: java.lang.Throwable -> L79
            throw r6     // Catch: java.lang.Throwable -> L79
        L79:
            r6 = move-exception
            r(r5)
            throw r6
        L7e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Cannot create a mutable snapshot of an read-only snapshot"
            r5.<init>(r6)
            throw r5
        L86:
            return r1
    }

    public static final boolean q(G.z0 r8) {
            java.lang.Object r0 = r8.f1631b
            monitor-enter(r0)
            j.C r1 = r8.f1636g     // Catch: java.lang.Throwable -> Lb6
            boolean r1 = r1.g()     // Catch: java.lang.Throwable -> Lb6
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1f
            I.d r1 = r8.f1637h     // Catch: java.lang.Throwable -> Lb6
            boolean r1 = r1.l()     // Catch: java.lang.Throwable -> Lb6
            if (r1 != 0) goto L1d
            boolean r8 = r8.u()     // Catch: java.lang.Throwable -> Lb6
            if (r8 == 0) goto L1c
            goto L1d
        L1c:
            r2 = r3
        L1d:
            monitor-exit(r0)
            goto L80
        L1f:
            j.C r1 = r8.f1636g     // Catch: java.lang.Throwable -> Lb6
            I.f r4 = new I.f     // Catch: java.lang.Throwable -> Lb6
            r4.<init>(r1)     // Catch: java.lang.Throwable -> Lb6
            j.C r1 = new j.C     // Catch: java.lang.Throwable -> Lb6
            r1.<init>()     // Catch: java.lang.Throwable -> Lb6
            r8.f1636g = r1     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)
            java.lang.Object r0 = r8.f1631b
            monitor-enter(r0)
            java.util.List r1 = r8.w()     // Catch: java.lang.Throwable -> Lb3
            monitor-exit(r0)
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L59
            r5 = r3
        L3b:
            if (r5 >= r0) goto L5b
            java.lang.Object r6 = r1.get(r5)     // Catch: java.lang.Throwable -> L59
            G.u r6 = (G.C0122u) r6     // Catch: java.lang.Throwable -> L59
            r6.v(r4)     // Catch: java.lang.Throwable -> L59
            P1.G r6 = r8.f1647r     // Catch: java.lang.Throwable -> L59
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L59
            G.t0 r6 = (G.EnumC0121t0) r6     // Catch: java.lang.Throwable -> L59
            G.t0 r7 = G.EnumC0121t0.f1566e     // Catch: java.lang.Throwable -> L59
            int r6 = r6.compareTo(r7)     // Catch: java.lang.Throwable -> L59
            if (r6 <= 0) goto L5b
            int r5 = r5 + 1
            goto L3b
        L59:
            r0 = move-exception
            goto L8f
        L5b:
            java.lang.Object r0 = r8.f1631b     // Catch: java.lang.Throwable -> L59
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L59
            j.C r1 = new j.C     // Catch: java.lang.Throwable -> L8c
            r1.<init>()     // Catch: java.lang.Throwable -> L8c
            r8.f1636g = r1     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            java.lang.Object r0 = r8.f1631b
            monitor-enter(r0)
            M1.e r1 = r8.t()     // Catch: java.lang.Throwable -> L89
            if (r1 != 0) goto L81
            I.d r1 = r8.f1637h     // Catch: java.lang.Throwable -> L89
            boolean r1 = r1.l()     // Catch: java.lang.Throwable -> L89
            if (r1 != 0) goto L7f
            boolean r8 = r8.u()     // Catch: java.lang.Throwable -> L89
            if (r8 == 0) goto L7e
            goto L7f
        L7e:
            r2 = r3
        L7f:
            monitor-exit(r0)
        L80:
            return r2
        L81:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = "called outside of runRecomposeAndApplyChanges"
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L89
            throw r8     // Catch: java.lang.Throwable -> L89
        L89:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        L8c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            throw r1     // Catch: java.lang.Throwable -> L59
        L8f:
            java.lang.Object r1 = r8.f1631b
            monitor-enter(r1)
            j.C r8 = r8.f1636g     // Catch: java.lang.Throwable -> Lb0
            r8.getClass()     // Catch: java.lang.Throwable -> Lb0
            java.util.Iterator r2 = r4.iterator()     // Catch: java.lang.Throwable -> Lb0
        L9b:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r3 == 0) goto Lae
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lb0
            int r4 = r8.d(r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object[] r5 = r8.f4237b     // Catch: java.lang.Throwable -> Lb0
            r5[r4] = r3     // Catch: java.lang.Throwable -> Lb0
            goto L9b
        Lae:
            monitor-exit(r1)
            throw r0
        Lb0:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        Lb3:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        Lb6:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    public static void r(Q.C0177d r2) {
            Q.t r0 = r2.v()     // Catch: java.lang.Throwable -> L14
            boolean r0 = r0 instanceof Q.j     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto Lc
            r2.c()
            return
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L14
            throw r0     // Catch: java.lang.Throwable -> L14
        L14:
            r0 = move-exception
            r2.c()
            throw r0
    }

    public static final void x(java.util.ArrayList r0, G.z0 r1, G.C0122u r2) {
            r0.clear()
            java.lang.Object r0 = r1.f1631b
            monitor-enter(r0)
            java.util.ArrayList r1 = r1.f1639j     // Catch: java.lang.Throwable -> L1f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1f
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1f
            if (r2 != 0) goto L14
            monitor-exit(r0)
            return
        L14:
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L1f
            G.a0 r1 = (G.AbstractC0084a0) r1     // Catch: java.lang.Throwable -> L1f
            r1.getClass()     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            throw r1     // Catch: java.lang.Throwable -> L1f
        L1f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void B(G.C0122u r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1642m
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f1642m = r0
        Lb:
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L14
            r0.add(r3)
        L14:
            java.util.ArrayList r0 = r2.f1634e
            r0.remove(r3)
            r3 = 0
            r2.f1635f = r3
            return
    }

    @Override // G.r
    public final void a(G.C0122u r8, O.o r9) {
            r7 = this;
            G.p r0 = r8.f1588t
            boolean r0 = r0.f1499E
            r1 = 1
            A.h0 r2 = new A.h0     // Catch: java.lang.Exception -> L9d
            r3 = 4
            r2.<init>(r3, r8)     // Catch: java.lang.Exception -> L9d
            A.y r3 = new A.y     // Catch: java.lang.Exception -> L9d
            r4 = 0
            r5 = 7
            r3.<init>(r8, r5, r4)     // Catch: java.lang.Exception -> L9d
            Q.i r5 = Q.p.k()     // Catch: java.lang.Exception -> L9d
            boolean r6 = r5 instanceof Q.C0177d     // Catch: java.lang.Exception -> L9d
            if (r6 == 0) goto L1d
            Q.d r5 = (Q.C0177d) r5     // Catch: java.lang.Exception -> L9d
            goto L1e
        L1d:
            r5 = r4
        L1e:
            if (r5 == 0) goto La9
            Q.d r2 = r5.B(r2, r3)     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto La9
            Q.i r3 = r2.j()     // Catch: java.lang.Throwable -> La4
            r8.i(r9)     // Catch: java.lang.Throwable -> L9f
            Q.i.p(r3)     // Catch: java.lang.Throwable -> La4
            r(r2)     // Catch: java.lang.Exception -> L9d
            if (r0 != 0) goto L3c
            Q.i r9 = Q.p.k()
            r9.m()
        L3c:
            java.lang.Object r9 = r7.f1631b
            monitor-enter(r9)
            P1.G r2 = r7.f1647r     // Catch: java.lang.Throwable -> L61
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L61
            G.t0 r2 = (G.EnumC0121t0) r2     // Catch: java.lang.Throwable -> L61
            G.t0 r3 = G.EnumC0121t0.f1566e     // Catch: java.lang.Throwable -> L61
            int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L61
            if (r2 <= 0) goto L63
            java.util.List r2 = r7.w()     // Catch: java.lang.Throwable -> L61
            boolean r2 = r2.contains(r8)     // Catch: java.lang.Throwable -> L61
            if (r2 != 0) goto L63
            java.util.ArrayList r2 = r7.f1634e     // Catch: java.lang.Throwable -> L61
            r2.add(r8)     // Catch: java.lang.Throwable -> L61
            r7.f1635f = r4     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r8 = move-exception
            goto L9b
        L63:
            monitor-exit(r9)
            java.lang.Object r9 = r7.f1631b     // Catch: java.lang.Exception -> L96
            monitor-enter(r9)     // Catch: java.lang.Exception -> L96
            java.util.ArrayList r2 = r7.f1639j     // Catch: java.lang.Throwable -> L93
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L93
            r4 = 0
            if (r3 > 0) goto L88
            monitor-exit(r9)     // Catch: java.lang.Exception -> L96
            r8.d()     // Catch: java.lang.Exception -> L81
            r8.f()     // Catch: java.lang.Exception -> L81
            if (r0 != 0) goto L80
            Q.i r8 = Q.p.k()
            r8.m()
        L80:
            return
        L81:
            r8 = move-exception
            r9 = 6
            r0 = 0
            A(r7, r8, r0, r9)
            return
        L88:
            java.lang.Object r0 = r2.get(r4)     // Catch: java.lang.Throwable -> L93
            G.a0 r0 = (G.AbstractC0084a0) r0     // Catch: java.lang.Throwable -> L93
            r0.getClass()     // Catch: java.lang.Throwable -> L93
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> L93
        L93:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Exception -> L96
            throw r0     // Catch: java.lang.Exception -> L96
        L96:
            r9 = move-exception
            r7.z(r9, r8, r1)
            return
        L9b:
            monitor-exit(r9)
            throw r8
        L9d:
            r9 = move-exception
            goto Lb1
        L9f:
            r9 = move-exception
            Q.i.p(r3)     // Catch: java.lang.Throwable -> La4
            throw r9     // Catch: java.lang.Throwable -> La4
        La4:
            r9 = move-exception
            r(r2)     // Catch: java.lang.Exception -> L9d
            throw r9     // Catch: java.lang.Exception -> L9d
        La9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L9d
            java.lang.String r0 = "Cannot create a mutable snapshot of an read-only snapshot"
            r9.<init>(r0)     // Catch: java.lang.Exception -> L9d
            throw r9     // Catch: java.lang.Exception -> L9d
        Lb1:
            r7.z(r9, r8, r1)
            return
    }

    @Override // G.r
    public final boolean c() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference r0 = G.z0.f1629w
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // G.r
    public final boolean d() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // G.r
    public final boolean e() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // G.r
    public final int g() {
            r1 = this;
            r0 = 1000(0x3e8, float:1.401E-42)
            return r0
    }

    @Override // G.r
    public final v1.i h() {
            r1 = this;
            v1.i r0 = r1.f1649t
            return r0
    }

    @Override // G.r
    public final void i(G.C0122u r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1631b
            monitor-enter(r0)
            I.d r1 = r2.f1637h     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.h(r3)     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            I.d r1 = r2.f1637h     // Catch: java.lang.Throwable -> L15
            r1.b(r3)     // Catch: java.lang.Throwable -> L15
            M1.e r3 = r2.t()     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r3 = move-exception
            goto L23
        L17:
            r3 = 0
        L18:
            monitor-exit(r0)
            if (r3 == 0) goto L22
            r1.m r0 = r1.C0871m.f7018a
            M1.f r3 = (M1.C0140f) r3
            r3.r(r0)
        L22:
            return
        L23:
            monitor-exit(r0)
            throw r3
    }

    @Override // G.r
    public final void j(java.util.Set r1) {
            r0 = this;
            return
    }

    @Override // G.r
    public final void l(G.C0122u r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1631b
            monitor-enter(r0)
            java.util.LinkedHashSet r1 = r2.f1643n     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            r2.f1643n = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r3 = move-exception
            goto L16
        L11:
            r1.add(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        L16:
            monitor-exit(r0)
            throw r3
    }

    @Override // G.r
    public final void o(G.C0122u r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1631b
            monitor-enter(r0)
            java.util.ArrayList r1 = r2.f1634e     // Catch: java.lang.Throwable -> L17
            r1.remove(r3)     // Catch: java.lang.Throwable -> L17
            r1 = 0
            r2.f1635f = r1     // Catch: java.lang.Throwable -> L17
            I.d r1 = r2.f1637h     // Catch: java.lang.Throwable -> L17
            r1.m(r3)     // Catch: java.lang.Throwable -> L17
            java.util.ArrayList r1 = r2.f1638i     // Catch: java.lang.Throwable -> L17
            r1.remove(r3)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            return
        L17:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void s() {
            r4 = this;
            java.lang.Object r0 = r4.f1631b
            monitor-enter(r0)
            P1.G r1 = r4.f1647r     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L1f
            G.t0 r1 = (G.EnumC0121t0) r1     // Catch: java.lang.Throwable -> L1f
            G.t0 r2 = G.EnumC0121t0.f1569h     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.compareTo(r2)     // Catch: java.lang.Throwable -> L1f
            r2 = 0
            if (r1 < 0) goto L21
            P1.G r1 = r4.f1647r     // Catch: java.lang.Throwable -> L1f
            G.t0 r3 = G.EnumC0121t0.f1566e     // Catch: java.lang.Throwable -> L1f
            r1.getClass()     // Catch: java.lang.Throwable -> L1f
            r1.g(r2, r3)     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r1 = move-exception
            goto L28
        L21:
            monitor-exit(r0)
            M1.X r0 = r4.f1648s
            r0.a(r2)
            return
        L28:
            monitor-exit(r0)
            throw r1
    }

    public final M1.InterfaceC0139e t() {
            r8 = this;
            P1.G r0 = r8.f1647r
            java.lang.Object r1 = r0.getValue()
            G.t0 r1 = (G.EnumC0121t0) r1
            G.t0 r2 = G.EnumC0121t0.f1566e
            int r1 = r1.compareTo(r2)
            java.util.ArrayList r2 = r8.f1639j
            java.util.ArrayList r3 = r8.f1638i
            I.d r4 = r8.f1637h
            r5 = 0
            if (r1 > 0) goto L3e
            java.util.ArrayList r0 = r8.f1634e
            r0.clear()
            s1.t r0 = s1.t.f7169d
            r8.f1635f = r0
            j.C r0 = new j.C
            r0.<init>()
            r8.f1636g = r0
            r4.g()
            r3.clear()
            r2.clear()
            r8.f1642m = r5
            M1.f r0 = r8.f1644o
            if (r0 == 0) goto L39
            r0.C(r5)
        L39:
            r8.f1644o = r5
            r8.f1645p = r5
            return r5
        L3e:
            A.Z r1 = r8.f1645p
            G.t0 r6 = G.EnumC0121t0.f1570i
            G.t0 r7 = G.EnumC0121t0.f1567f
            if (r1 == 0) goto L47
            goto L83
        L47:
            M1.U r1 = r8.f1632c
            if (r1 != 0) goto L5e
            j.C r1 = new j.C
            r1.<init>()
            r8.f1636g = r1
            r4.g()
            boolean r1 = r8.u()
            if (r1 == 0) goto L83
            G.t0 r7 = G.EnumC0121t0.f1568g
            goto L83
        L5e:
            boolean r1 = r4.l()
            if (r1 != 0) goto L82
            j.C r1 = r8.f1636g
            boolean r1 = r1.h()
            if (r1 != 0) goto L82
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L82
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L82
            boolean r1 = r8.u()
            if (r1 == 0) goto L7f
            goto L82
        L7f:
            G.t0 r7 = G.EnumC0121t0.f1569h
            goto L83
        L82:
            r7 = r6
        L83:
            r0.getClass()
            r0.g(r5, r7)
            if (r7 != r6) goto L90
            M1.f r0 = r8.f1644o
            r8.f1644o = r5
            r5 = r0
        L90:
            return r5
    }

    public final boolean u() {
            r1 = this;
            boolean r0 = r1.f1646q
            if (r0 != 0) goto L10
            G.g r0 = r1.f1630a
            G.e r0 = r0.f1458i
            int r0 = r0.get()
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    public final boolean v() {
            r2 = this;
            java.lang.Object r0 = r2.f1631b
            monitor-enter(r0)
            j.C r1 = r2.f1636g     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.h()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            I.d r1 = r2.f1637h     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.l()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            boolean r1 = r2.u()     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1a
            goto L1e
        L1a:
            r1 = 0
            goto L1f
        L1c:
            r1 = move-exception
            goto L21
        L1e:
            r1 = 1
        L1f:
            monitor-exit(r0)
            return r1
        L21:
            monitor-exit(r0)
            throw r1
    }

    public final java.util.List w() {
            r2 = this;
            java.lang.Object r0 = r2.f1635f
            if (r0 != 0) goto L17
            java.util.ArrayList r0 = r2.f1634e
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            s1.t r0 = s1.t.f7169d
            goto L15
        Lf:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r0 = r1
        L15:
            r2.f1635f = r0
        L17:
            return r0
    }

    public final java.util.List y(java.util.List r18, j.C r19) {
            r17 = this;
            r1 = r17
            java.util.HashMap r0 = new java.util.HashMap
            int r2 = r18.size()
            r0.<init>(r2)
            int r2 = r18.size()
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L36
            r5 = r18
            java.lang.Object r6 = r5.get(r4)
            r7 = r6
            G.a0 r7 = (G.AbstractC0084a0) r7
            r8 = 0
            r7.getClass()
            java.lang.Object r7 = r0.get(r8)
            if (r7 != 0) goto L2e
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r0.put(r8, r7)
        L2e:
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            r7.add(r6)
            int r4 = r4 + 1
            goto L11
        L36:
            java.util.Set r2 = r0.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L3e:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L17b
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            G.u r5 = (G.C0122u) r5
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            G.p r6 = r5.f1588t
            boolean r6 = r6.f1499E
            r6 = r6 ^ 1
            G.C0089d.O(r6)
            A.h0 r6 = new A.h0
            r7 = 4
            r6.<init>(r7, r5)
            A.y r7 = new A.y
            r8 = 7
            r9 = r19
            r7.<init>(r5, r8, r9)
            Q.i r8 = Q.p.k()
            boolean r10 = r8 instanceof Q.C0177d
            r11 = 0
            if (r10 == 0) goto L79
            Q.d r8 = (Q.C0177d) r8
            goto L7a
        L79:
            r8 = r11
        L7a:
            if (r8 == 0) goto L173
            Q.d r6 = r8.B(r6, r7)
            if (r6 == 0) goto L173
            Q.i r7 = r6.j()     // Catch: java.lang.Throwable -> L16e
            java.lang.Object r8 = r1.f1631b     // Catch: java.lang.Throwable -> L128
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L128
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ldd
            int r12 = r4.size()     // Catch: java.lang.Throwable -> Ldd
            r10.<init>(r12)     // Catch: java.lang.Throwable -> Ldd
            int r12 = r4.size()     // Catch: java.lang.Throwable -> Ldd
            r13 = r3
        L97:
            if (r13 >= r12) goto Le0
            java.lang.Object r14 = r4.get(r13)     // Catch: java.lang.Throwable -> Ldd
            G.a0 r14 = (G.AbstractC0084a0) r14     // Catch: java.lang.Throwable -> Ldd
            java.util.LinkedHashMap r15 = r1.f1640k     // Catch: java.lang.Throwable -> Ldd
            r14.getClass()     // Catch: java.lang.Throwable -> Ldd
            java.lang.Object r16 = r15.get(r11)     // Catch: java.lang.Throwable -> Ldd
            r11 = r16
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> Ldd
            if (r11 == 0) goto Lcf
            boolean r16 = r11.isEmpty()     // Catch: java.lang.Throwable -> Ldd
            if (r16 != 0) goto Lc7
            java.lang.Object r16 = r11.remove(r3)     // Catch: java.lang.Throwable -> Ldd
            boolean r11 = r11.isEmpty()     // Catch: java.lang.Throwable -> Ldd
            if (r11 == 0) goto Lc3
            r11 = 0
            r15.remove(r11)     // Catch: java.lang.Throwable -> Ldd
            goto Lc4
        Lc3:
            r11 = 0
        Lc4:
            r15 = r16
            goto Ld1
        Lc7:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r2 = "List is empty."
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Ldd
            throw r0     // Catch: java.lang.Throwable -> Ldd
        Lcf:
            r11 = 0
            r15 = r11
        Ld1:
            r1.g r3 = new r1.g     // Catch: java.lang.Throwable -> Ldd
            r3.<init>(r14, r15)     // Catch: java.lang.Throwable -> Ldd
            r10.add(r3)     // Catch: java.lang.Throwable -> Ldd
            int r13 = r13 + 1
            r3 = 0
            goto L97
        Ldd:
            r0 = move-exception
            goto L168
        Le0:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L128
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L128
            r4 = 0
        Le6:
            if (r4 >= r3) goto L15c
            java.lang.Object r8 = r10.get(r4)     // Catch: java.lang.Throwable -> L128
            r1.g r8 = (r1.C0865g) r8     // Catch: java.lang.Throwable -> L128
            java.lang.Object r8 = r8.f7012e     // Catch: java.lang.Throwable -> L128
            if (r8 != 0) goto Lf5
            int r4 = r4 + 1
            goto Le6
        Lf5:
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L128
            r4 = 0
        Lfa:
            if (r4 >= r3) goto L15c
            java.lang.Object r8 = r10.get(r4)     // Catch: java.lang.Throwable -> L128
            r1.g r8 = (r1.C0865g) r8     // Catch: java.lang.Throwable -> L128
            java.lang.Object r8 = r8.f7012e     // Catch: java.lang.Throwable -> L128
            if (r8 == 0) goto L109
            int r4 = r4 + 1
            goto Lfa
        L109:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L128
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L128
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L128
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L128
            r8 = 0
        L117:
            if (r8 >= r4) goto L12d
            java.lang.Object r11 = r10.get(r8)     // Catch: java.lang.Throwable -> L128
            r1.g r11 = (r1.C0865g) r11     // Catch: java.lang.Throwable -> L128
            java.lang.Object r12 = r11.f7012e     // Catch: java.lang.Throwable -> L128
            if (r12 != 0) goto L12a
            java.lang.Object r11 = r11.f7011d     // Catch: java.lang.Throwable -> L128
            G.a0 r11 = (G.AbstractC0084a0) r11     // Catch: java.lang.Throwable -> L128
            goto L12a
        L128:
            r0 = move-exception
            goto L16a
        L12a:
            int r8 = r8 + 1
            goto L117
        L12d:
            java.lang.Object r4 = r1.f1631b     // Catch: java.lang.Throwable -> L128
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L128
            java.util.ArrayList r8 = r1.f1639j     // Catch: java.lang.Throwable -> L159
            s1.r.M(r3, r8)     // Catch: java.lang.Throwable -> L159
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L128
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L128
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L128
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L128
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L128
            r8 = 0
        L144:
            if (r8 >= r4) goto L157
            java.lang.Object r11 = r10.get(r8)     // Catch: java.lang.Throwable -> L128
            r12 = r11
            r1.g r12 = (r1.C0865g) r12     // Catch: java.lang.Throwable -> L128
            java.lang.Object r12 = r12.f7012e     // Catch: java.lang.Throwable -> L128
            if (r12 == 0) goto L154
            r3.add(r11)     // Catch: java.lang.Throwable -> L128
        L154:
            int r8 = r8 + 1
            goto L144
        L157:
            r10 = r3
            goto L15c
        L159:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L128
            throw r0     // Catch: java.lang.Throwable -> L128
        L15c:
            r5.o(r10)     // Catch: java.lang.Throwable -> L128
            Q.i.p(r7)     // Catch: java.lang.Throwable -> L16e
            r(r6)
            r3 = 0
            goto L3e
        L168:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L128
            throw r0     // Catch: java.lang.Throwable -> L128
        L16a:
            Q.i.p(r7)     // Catch: java.lang.Throwable -> L16e
            throw r0     // Catch: java.lang.Throwable -> L16e
        L16e:
            r0 = move-exception
            r(r6)
            throw r0
        L173:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Cannot create a mutable snapshot of an read-only snapshot"
            r0.<init>(r2)
            throw r0
        L17b:
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = s1.l.d0(r0)
            return r0
    }

    public final void z(java.lang.Exception r4, G.C0122u r5, boolean r6) {
            r3 = this;
            r6 = 6
            java.util.concurrent.atomic.AtomicReference r0 = G.z0.f1629w
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            boolean r0 = r4 instanceof G.C0103k
            if (r0 != 0) goto L55
            java.lang.Object r0 = r3.f1631b
            monitor-enter(r0)
            java.lang.String r1 = "Error was captured in composition while live edit was enabled."
            int r2 = G.AbstractC0085b.f1437b     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = "ComposeInternal"
            android.util.Log.e(r2, r1, r4)     // Catch: java.lang.Throwable -> L4c
            java.util.ArrayList r1 = r3.f1638i     // Catch: java.lang.Throwable -> L4c
            r1.clear()     // Catch: java.lang.Throwable -> L4c
            I.d r1 = r3.f1637h     // Catch: java.lang.Throwable -> L4c
            r1.g()     // Catch: java.lang.Throwable -> L4c
            j.C r1 = new j.C     // Catch: java.lang.Throwable -> L4c
            r1.<init>()     // Catch: java.lang.Throwable -> L4c
            r3.f1636g = r1     // Catch: java.lang.Throwable -> L4c
            java.util.ArrayList r1 = r3.f1639j     // Catch: java.lang.Throwable -> L4c
            r1.clear()     // Catch: java.lang.Throwable -> L4c
            java.util.LinkedHashMap r1 = r3.f1640k     // Catch: java.lang.Throwable -> L4c
            r1.clear()     // Catch: java.lang.Throwable -> L4c
            java.util.LinkedHashMap r1 = r3.f1641l     // Catch: java.lang.Throwable -> L4c
            r1.clear()     // Catch: java.lang.Throwable -> L4c
            A.Z r1 = new A.Z     // Catch: java.lang.Throwable -> L4c
            r1.<init>(r6, r4)     // Catch: java.lang.Throwable -> L4c
            r3.f1645p = r1     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L4e
            r3.B(r5)     // Catch: java.lang.Throwable -> L4c
            goto L4e
        L4c:
            r4 = move-exception
            goto L53
        L4e:
            r3.t()     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r0)
            return
        L53:
            monitor-exit(r0)
            throw r4
        L55:
            java.lang.Object r5 = r3.f1631b
            monitor-enter(r5)
            A.Z r0 = r3.f1645p     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L67
            A.Z r0 = new A.Z     // Catch: java.lang.Throwable -> L65
            r0.<init>(r6, r4)     // Catch: java.lang.Throwable -> L65
            r3.f1645p = r0     // Catch: java.lang.Throwable -> L65
            monitor-exit(r5)
            throw r4
        L65:
            r4 = move-exception
            goto L6c
        L67:
            java.lang.Object r4 = r0.f81e     // Catch: java.lang.Throwable -> L65
            java.lang.Exception r4 = (java.lang.Exception) r4     // Catch: java.lang.Throwable -> L65
            throw r4     // Catch: java.lang.Throwable -> L65
        L6c:
            monitor-exit(r5)
            throw r4
    }
}
