package p;
/* renamed from: p.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0653k extends S.p implements q0.InterfaceC0769v, q0.InterfaceC0759k {

    /* renamed from: q  reason: collision with root package name */
    public p.EnumC0631N f5785q;

    /* renamed from: r  reason: collision with root package name */
    public final p.C0673u0 f5786r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5787s;

    /* renamed from: t  reason: collision with root package name */
    public p.InterfaceC0639d f5788t;

    /* renamed from: u  reason: collision with root package name */
    public final k0.C0400h f5789u;

    /* renamed from: v  reason: collision with root package name */
    public o0.InterfaceC0564p f5790v;

    /* renamed from: w  reason: collision with root package name */
    public Y.e f5791w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f5792x;

    /* renamed from: y  reason: collision with root package name */
    public long f5793y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f5794z;

    public C0653k(p.EnumC0631N r1, p.C0673u0 r2, boolean r3, p.InterfaceC0639d r4) {
            r0 = this;
            r0.<init>()
            r0.f5785q = r1
            r0.f5786r = r2
            r0.f5787s = r3
            r0.f5788t = r4
            k0.h r1 = new k0.h
            r2 = 1
            r1.<init>(r2)
            r0.f5789u = r1
            r1 = 0
            r0.f5793y = r1
            return
    }

    public static final float w0(p.C0653k r12, p.InterfaceC0639d r13) {
            long r0 = r12.f5793y
            r2 = 0
            boolean r0 = L0.j.a(r0, r2)
            r1 = 0
            if (r0 == 0) goto Ld
            goto Lb3
        Ld:
            k0.h r0 = r12.f5789u
            I.d r0 = r0.f4442a
            int r2 = r0.f1755f
            r3 = 1
            r4 = 0
            if (r2 <= 0) goto L71
            int r2 = r2 - r3
            java.lang.Object[] r0 = r0.f1753d
            r5 = r4
        L1b:
            r6 = r0[r2]
            p.h r6 = (p.C0647h) r6
            u.e r6 = r6.f5763a
            java.lang.Object r6 = r6.invoke()
            Y.e r6 = (Y.e) r6
            if (r6 == 0) goto L6c
            float r7 = r6.c()
            float r8 = r6.b()
            long r7 = Y.d.E(r7, r8)
            long r9 = r12.f5793y
            long r9 = i0.c.I(r9)
            p.N r11 = r12.f5785q
            int r11 = r11.ordinal()
            if (r11 == 0) goto L58
            if (r11 != r3) goto L52
            float r7 = Y.i.d(r7)
            float r8 = Y.i.d(r9)
            int r7 = java.lang.Float.compare(r7, r8)
            goto L64
        L52:
            M1.o r12 = new M1.o
            r12.<init>()
            throw r12
        L58:
            float r7 = Y.i.b(r7)
            float r8 = Y.i.b(r9)
            int r7 = java.lang.Float.compare(r7, r8)
        L64:
            if (r7 > 0) goto L68
            r5 = r6
            goto L6c
        L68:
            if (r5 != 0) goto L72
            r5 = r6
            goto L72
        L6c:
            int r2 = r2 + (-1)
            if (r2 >= 0) goto L1b
            goto L72
        L71:
            r5 = r4
        L72:
            if (r5 != 0) goto L80
            boolean r0 = r12.f5792x
            if (r0 == 0) goto L7c
            Y.e r4 = r12.x0()
        L7c:
            if (r4 != 0) goto L7f
            goto Lb3
        L7f:
            r5 = r4
        L80:
            long r0 = r12.f5793y
            long r0 = i0.c.I(r0)
            p.N r12 = r12.f5785q
            int r12 = r12.ordinal()
            if (r12 == 0) goto La5
            if (r12 != r3) goto L9f
            float r12 = r5.f3099c
            float r2 = r5.f3097a
            float r12 = r12 - r2
            float r0 = Y.i.d(r0)
            float r12 = r13.a(r2, r12, r0)
        L9d:
            r1 = r12
            goto Lb3
        L9f:
            M1.o r12 = new M1.o
            r12.<init>()
            throw r12
        La5:
            float r12 = r5.f3100d
            float r2 = r5.f3098b
            float r12 = r12 - r2
            float r0 = Y.i.b(r0)
            float r12 = r13.a(r2, r12, r0)
            goto L9d
        Lb3:
            return r1
    }

    public final long A0(Y.e r4, long r5) {
            r3 = this;
            long r5 = i0.c.I(r5)
            p.N r0 = r3.f5785q
            int r0 = r0.ordinal()
            r1 = 0
            if (r0 == 0) goto L34
            r2 = 1
            if (r0 != r2) goto L2e
            p.d r0 = r3.f5788t
            if (r0 != 0) goto L1c
            G.z r0 = p.AbstractC0645g.f5758a
            java.lang.Object r0 = q0.AbstractC0754f.i(r3, r0)
            p.d r0 = (p.InterfaceC0639d) r0
        L1c:
            float r2 = r4.f3099c
            float r4 = r4.f3097a
            float r2 = r2 - r4
            float r5 = Y.i.d(r5)
            float r4 = r0.a(r4, r2, r5)
            long r4 = Y.d.z(r4, r1)
            goto L51
        L2e:
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L34:
            p.d r0 = r3.f5788t
            if (r0 != 0) goto L40
            G.z r0 = p.AbstractC0645g.f5758a
            java.lang.Object r0 = q0.AbstractC0754f.i(r3, r0)
            p.d r0 = (p.InterfaceC0639d) r0
        L40:
            float r2 = r4.f3100d
            float r4 = r4.f3098b
            float r2 = r2 - r4
            float r5 = Y.i.b(r5)
            float r4 = r0.a(r4, r2, r5)
            long r4 = Y.d.z(r1, r4)
        L51:
            return r4
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final Y.e x0() {
            r4 = this;
            boolean r0 = r4.f2873p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            q0.Z r0 = q0.AbstractC0754f.s(r4)
            o0.p r2 = r4.f5790v
            if (r2 == 0) goto L1f
            boolean r3 = r2.r()
            if (r3 == 0) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 != 0) goto L19
            goto L1f
        L19:
            r1 = 0
            Y.e r0 = r0.W(r2, r1)
            return r0
        L1f:
            return r1
    }

    public final boolean y0(Y.e r2, long r3) {
            r1 = this;
            long r2 = r1.A0(r2, r3)
            float r4 = Y.c.d(r2)
            float r4 = java.lang.Math.abs(r4)
            r0 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L20
            float r2 = Y.c.e(r2)
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = 0
        L21:
            return r2
    }

    @Override // q0.InterfaceC0769v
    public final void z(long r9) {
            r8 = this;
            long r0 = r8.f5793y
            r8.f5793y = r9
            p.N r2 = r8.f5785q
            int r2 = r2.ordinal()
            r3 = 1
            if (r2 == 0) goto L22
            if (r2 != r3) goto L1c
            r2 = 32
            long r4 = r9 >> r2
            int r4 = (int) r4
            long r5 = r0 >> r2
            int r2 = (int) r5
            int r2 = D1.i.f(r4, r2)
            goto L30
        L1c:
            M1.o r9 = new M1.o
            r9.<init>()
            throw r9
        L22:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r9 & r4
            int r2 = (int) r6
            long r4 = r4 & r0
            int r4 = (int) r4
            int r2 = D1.i.f(r2, r4)
        L30:
            if (r2 < 0) goto L33
            return
        L33:
            Y.e r2 = r8.x0()
            if (r2 == 0) goto L59
            Y.e r4 = r8.f5791w
            if (r4 != 0) goto L3e
            r4 = r2
        L3e:
            boolean r5 = r8.f5794z
            if (r5 != 0) goto L57
            boolean r5 = r8.f5792x
            if (r5 != 0) goto L57
            boolean r0 = r8.y0(r4, r0)
            if (r0 == 0) goto L57
            boolean r9 = r8.y0(r2, r9)
            if (r9 != 0) goto L57
            r8.f5792x = r3
            r8.z0()
        L57:
            r8.f5791w = r2
        L59:
            return
    }

    public final void z0() {
            r5 = this;
            p.d r0 = r5.f5788t
            if (r0 != 0) goto Lc
            G.z r0 = p.AbstractC0645g.f5758a
            java.lang.Object r0 = q0.AbstractC0754f.i(r5, r0)
            p.d r0 = (p.InterfaceC0639d) r0
        Lc:
            boolean r1 = r5.f5794z
            if (r1 != 0) goto L29
            p.Y0 r1 = new p.Y0
            m.i r2 = r0.b()
            r1.<init>(r2)
            M1.w r2 = r5.k0()
            p.j r3 = new p.j
            r4 = 0
            r3.<init>(r5, r1, r0, r4)
            r0 = 1
            r1 = 4
            M1.AbstractC0157x.p(r2, r4, r1, r3, r0)
            return
        L29:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "launchAnimation called when previous animation was running"
            r0.<init>(r1)
            throw r0
    }
}
