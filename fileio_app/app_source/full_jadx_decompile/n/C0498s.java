package n;
/* renamed from: n.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0498s extends q0.AbstractC0761m implements q0.k0, i0.d, X.c, q0.m0, q0.p0 {

    /* renamed from: J  reason: collision with root package name */
    public static final n.Z f5102J = null;

    /* renamed from: A  reason: collision with root package name */
    public k0.C0392C f5103A;
    public q0.InterfaceC0760l B;

    /* renamed from: C  reason: collision with root package name */
    public q.C0737k f5104C;

    /* renamed from: D  reason: collision with root package name */
    public q.C0732f f5105D;

    /* renamed from: E  reason: collision with root package name */
    public final java.util.LinkedHashMap f5106E;

    /* renamed from: F  reason: collision with root package name */
    public long f5107F;

    /* renamed from: G  reason: collision with root package name */
    public q.C0735i f5108G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f5109H;

    /* renamed from: I  reason: collision with root package name */
    public final n.Z f5110I;

    /* renamed from: s  reason: collision with root package name */
    public q.C0735i f5111s;

    /* renamed from: t  reason: collision with root package name */
    public n.O f5112t;

    /* renamed from: u  reason: collision with root package name */
    public java.lang.String f5113u;

    /* renamed from: v  reason: collision with root package name */
    public x0.f f5114v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5115w;

    /* renamed from: x  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f5116x;

    /* renamed from: y  reason: collision with root package name */
    public final n.C0479A f5117y;

    /* renamed from: z  reason: collision with root package name */
    public final n.E f5118z;

    static {
            n.Z r0 = new n.Z
            r1 = 2
            r0.<init>(r1)
            n.C0498s.f5102J = r0
            return
    }

    public C0498s(q.C0735i r1, n.O r2, boolean r3, java.lang.String r4, x0.f r5, kotlin.jvm.functions.Function0 r6) {
            r0 = this;
            r0.<init>()
            r0.f5111s = r1
            r0.f5112t = r2
            r0.f5113u = r4
            r0.f5114v = r5
            r0.f5115w = r3
            r0.f5116x = r6
            n.A r2 = new n.A
            r2.<init>()
            r0.f5117y = r2
            n.E r2 = new n.E
            r2.<init>(r1)
            r0.f5118z = r2
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f5106E = r1
            r1 = 0
            r0.f5107F = r1
            q.i r1 = r0.f5111s
            r0.f5108G = r1
            if (r1 != 0) goto L34
            n.O r1 = r0.f5112t
            if (r1 == 0) goto L34
            r1 = 1
            goto L35
        L34:
            r1 = 0
        L35:
            r0.f5109H = r1
            n.Z r1 = n.C0498s.f5102J
            r0.f5110I = r1
            return
    }

    public final void A0() {
            r3 = this;
            q0.l r0 = r3.B
            if (r0 == 0) goto L5
            return
        L5:
            n.O r0 = r3.f5112t
            if (r0 == 0) goto L29
            q.i r1 = r3.f5111s
            if (r1 != 0) goto L14
            q.i r1 = new q.i
            r1.<init>()
            r3.f5111s = r1
        L14:
            n.E r1 = r3.f5118z
            q.i r2 = r3.f5111s
            r1.z0(r2)
            q.i r1 = r3.f5111s
            D1.i.b(r1)
            q0.l r0 = r0.a(r1)
            r3.w0(r0)
            r3.B = r0
        L29:
            return
    }

    @Override // q0.m0
    public final void C(x0.i r5) {
            r4 = this;
            x0.f r0 = r4.f5114v
            if (r0 == 0) goto L9
            int r0 = r0.f7794a
            x0.r.d(r5, r0)
        L9:
            java.lang.String r0 = r4.f5113u
            A.K r1 = new A.K
            r2 = 18
            r1.<init>(r2, r4)
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.h.f7800b
            x0.a r3 = new x0.a
            r3.<init>(r0, r1)
            r5.c(r2, r3)
            boolean r0 = r4.f5115w
            if (r0 == 0) goto L28
            n.E r0 = r4.f5118z
            r0.C(r5)
            goto L2f
        L28:
            x0.s r0 = x0.p.f7867i
            r1.m r1 = r1.C0871m.f7018a
            r5.c(r0, r1)
        L2f:
            return
    }

    @Override // X.c
    public final void L(X.s r2) {
            r1 = this;
            boolean r0 = r2.a()
            if (r0 == 0) goto L9
            r1.A0()
        L9:
            boolean r0 = r1.f5115w
            if (r0 == 0) goto L12
            n.E r0 = r1.f5118z
            r0.L(r2)
        L12:
            return
    }

    @Override // q0.k0
    public final void N() {
            r3 = this;
            q.i r0 = r3.f5111s
            if (r0 == 0) goto L10
            q.f r1 = r3.f5105D
            if (r1 == 0) goto L10
            q.g r2 = new q.g
            r2.<init>(r1)
            r0.b(r2)
        L10:
            r0 = 0
            r3.f5105D = r0
            k0.C r0 = r3.f5103A
            if (r0 == 0) goto L1a
            r0.N()
        L1a:
            return
    }

    @Override // q0.m0
    public final boolean R() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // q0.k0
    public final void W(k0.C0401i r9, k0.EnumC0402j r10, long r11) {
            r8 = this;
            r0 = 33
            long r1 = r11 >> r0
            r3 = 32
            long r1 = r1 << r3
            long r4 = r11 << r3
            long r4 = r4 >> r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            long r0 = r1 | r4
            long r2 = r0 >> r3
            int r2 = (int) r2
            float r2 = (float) r2
            long r0 = r0 & r6
            int r0 = (int) r0
            float r0 = (float) r0
            long r0 = Y.d.z(r2, r0)
            r8.f5107F = r0
            r8.A0()
            boolean r0 = r8.f5115w
            r1 = 0
            if (r0 == 0) goto L56
            k0.j r0 = k0.EnumC0402j.f4447e
            if (r10 != r0) goto L56
            int r0 = r9.f4445c
            r2 = 4
            boolean r2 = k0.q.d(r0, r2)
            r3 = 0
            r4 = 3
            if (r2 == 0) goto L43
            M1.w r0 = r8.k0()
            n.g r2 = new n.g
            r2.<init>(r8, r1)
            M1.AbstractC0157x.p(r0, r1, r3, r2, r4)
            goto L56
        L43:
            r2 = 5
            boolean r0 = k0.q.d(r0, r2)
            if (r0 == 0) goto L56
            M1.w r0 = r8.k0()
            n.h r2 = new n.h
            r2.<init>(r8, r1)
            M1.AbstractC0157x.p(r0, r1, r3, r2, r4)
        L56:
            k0.C r0 = r8.f5103A
            if (r0 != 0) goto L6b
            n.i r0 = new n.i
            r0.<init>(r8, r1)
            k0.i r2 = k0.w.f4487a
            k0.C r2 = new k0.C
            r2.<init>(r1, r1, r1, r0)
            r8.w0(r2)
            r8.f5103A = r2
        L6b:
            k0.C r0 = r8.f5103A
            if (r0 == 0) goto L72
            r0.W(r9, r10, r11)
        L72:
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // i0.d
    public final boolean n(android.view.KeyEvent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // S.p
    public final void o0() {
            r1 = this;
            boolean r0 = r1.f5109H
            if (r0 != 0) goto L7
            r1.A0()
        L7:
            boolean r0 = r1.f5115w
            if (r0 == 0) goto L15
            n.A r0 = r1.f5117y
            r1.w0(r0)
            n.E r0 = r1.f5118z
            r1.w0(r0)
        L15:
            return
    }

    @Override // S.p
    public final void p0() {
            r2 = this;
            r2.z0()
            q.i r0 = r2.f5108G
            r1 = 0
            if (r0 != 0) goto La
            r2.f5111s = r1
        La:
            q0.l r0 = r2.B
            if (r0 == 0) goto L11
            r2.x0(r0)
        L11:
            r2.B = r1
            return
    }

    @Override // i0.d
    public final boolean r(android.view.KeyEvent r13) {
            r12 = this;
            r12.A0()
            boolean r0 = r12.f5115w
            java.util.LinkedHashMap r1 = r12.f5106E
            r2 = 3
            r3 = 160(0xa0, float:2.24E-43)
            r4 = 66
            r5 = 23
            r6 = 32
            r7 = 0
            r8 = 1
            r9 = 0
            if (r0 == 0) goto L6b
            int r0 = n.AbstractC0499t.f5120b
            int r0 = i0.c.A(r13)
            r10 = 2
            boolean r0 = Y.h.o(r0, r10)
            if (r0 == 0) goto L6b
            long r10 = i0.c.u(r13)
            long r10 = r10 >> r6
            int r0 = (int) r10
            if (r0 == r5) goto L2f
            if (r0 == r4) goto L2f
            if (r0 == r3) goto L2f
            goto L6b
        L2f:
            int r0 = r13.getKeyCode()
            long r3 = Y.d.u(r0)
            i0.a r0 = new i0.a
            r0.<init>(r3)
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto Lb3
            q.k r0 = new q.k
            long r3 = r12.f5107F
            r0.<init>(r3)
            int r13 = r13.getKeyCode()
            long r3 = Y.d.u(r13)
            i0.a r13 = new i0.a
            r13.<init>(r3)
            r1.put(r13, r0)
            q.i r13 = r12.f5111s
            if (r13 == 0) goto L69
            M1.w r13 = r12.k0()
            n.e r1 = new n.e
            r1.<init>(r12, r0, r9)
            M1.AbstractC0157x.p(r13, r9, r7, r1, r2)
        L69:
            r7 = r8
            goto Lb3
        L6b:
            boolean r0 = r12.f5115w
            if (r0 == 0) goto Lb3
            int r0 = n.AbstractC0499t.f5120b
            int r0 = i0.c.A(r13)
            boolean r0 = Y.h.o(r0, r8)
            if (r0 == 0) goto Lb3
            long r10 = i0.c.u(r13)
            long r10 = r10 >> r6
            int r0 = (int) r10
            if (r0 == r5) goto L88
            if (r0 == r4) goto L88
            if (r0 == r3) goto L88
            goto Lb3
        L88:
            int r13 = r13.getKeyCode()
            long r3 = Y.d.u(r13)
            i0.a r13 = new i0.a
            r13.<init>(r3)
            java.lang.Object r13 = r1.remove(r13)
            q.k r13 = (q.C0737k) r13
            if (r13 == 0) goto Lad
            q.i r0 = r12.f5111s
            if (r0 == 0) goto Lad
            M1.w r0 = r12.k0()
            n.f r1 = new n.f
            r1.<init>(r12, r13, r9)
            M1.AbstractC0157x.p(r0, r9, r7, r1, r2)
        Lad:
            kotlin.jvm.functions.Function0 r13 = r12.f5116x
            r13.invoke()
            goto L69
        Lb3:
            return r7
    }

    @Override // q0.p0
    public final java.lang.Object t() {
            r1 = this;
            n.Z r0 = r1.f5110I
            return r0
    }

    public final void z0() {
            r5 = this;
            q.i r0 = r5.f5111s
            java.util.LinkedHashMap r1 = r5.f5106E
            if (r0 == 0) goto L3d
            q.k r2 = r5.f5104C
            if (r2 == 0) goto L12
            q.j r3 = new q.j
            r3.<init>(r2)
            r0.b(r3)
        L12:
            q.f r2 = r5.f5105D
            if (r2 == 0) goto L1e
            q.g r3 = new q.g
            r3.<init>(r2)
            r0.b(r3)
        L1e:
            java.util.Collection r2 = r1.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3d
            java.lang.Object r3 = r2.next()
            q.k r3 = (q.C0737k) r3
            q.j r4 = new q.j
            r4.<init>(r3)
            r0.b(r4)
            goto L28
        L3d:
            r0 = 0
            r5.f5104C = r0
            r5.f5105D = r0
            r1.clear()
            return
    }
}
