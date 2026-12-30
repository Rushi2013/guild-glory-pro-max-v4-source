package t;
/* renamed from: t.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0898F extends S.p implements q0.m0 {

    /* renamed from: q  reason: collision with root package name */
    public J1.c f7197q;

    /* renamed from: r  reason: collision with root package name */
    public s.C0876d f7198r;

    /* renamed from: s  reason: collision with root package name */
    public p.EnumC0631N f7199s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7200t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7201u;

    /* renamed from: v  reason: collision with root package name */
    public x0.g f7202v;

    /* renamed from: w  reason: collision with root package name */
    public final t.C0896D f7203w;

    /* renamed from: x  reason: collision with root package name */
    public t.C0896D f7204x;

    public C0898F(J1.c r1, s.C0876d r2, p.EnumC0631N r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f7197q = r1
            r0.f7198r = r2
            r0.f7199s = r3
            r0.f7200t = r4
            r0.f7201u = r5
            t.D r1 = new t.D
            r2 = 0
            r1.<init>(r0, r2)
            r0.f7203w = r1
            r0.w0()
            return
    }

    @Override // q0.m0
    public final void C(x0.i r8) {
            r7 = this;
            J1.d[] r0 = x0.r.f7886a
            x0.s r0 = x0.p.f7870l
            J1.d[] r1 = x0.r.f7886a
            r2 = 6
            r2 = r1[r2]
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.a(r8, r2)
            t.D r0 = r7.f7203w
            x0.s r2 = x0.p.f7856E
            r8.c(r2, r0)
            p.N r0 = r7.f7199s
            p.N r2 = p.EnumC0631N.f5646d
            r3 = 0
            java.lang.String r4 = "scrollAxisRange"
            if (r0 != r2) goto L30
            x0.g r0 = r7.f7202v
            if (r0 == 0) goto L2c
            x0.s r2 = x0.p.f7874p
            r4 = 11
            r4 = r1[r4]
            r2.a(r8, r0)
            goto L3d
        L2c:
            D1.i.h(r4)
            throw r3
        L30:
            x0.g r0 = r7.f7202v
            if (r0 == 0) goto L78
            x0.s r2 = x0.p.f7873o
            r4 = 10
            r4 = r1[r4]
            r2.a(r8, r0)
        L3d:
            t.D r0 = r7.f7204x
            if (r0 == 0) goto L4b
            x0.s r2 = x0.h.f7804f
            x0.a r4 = new x0.a
            r4.<init>(r3, r0)
            r8.c(r2, r4)
        L4b:
            t.C r0 = new t.C
            r2 = 0
            r0.<init>(r7, r2)
            x0.s r2 = x0.h.f7798A
            x0.a r4 = new x0.a
            r0.x0 r5 = new r0.x0
            r6 = 12
            r5.<init>(r6, r0)
            r4.<init>(r3, r5)
            r8.c(r2, r4)
            s.d r0 = r7.f7198r
            r0.getClass()
            x0.b r0 = new x0.b
            r2 = -1
            r3 = 1
            r0.<init>(r2, r3)
            x0.s r2 = x0.p.f7864f
            r3 = 20
            r1 = r1[r3]
            r2.a(r8, r0)
            return
        L78:
            D1.i.h(r4)
            throw r3
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void w0() {
            r4 = this;
            x0.g r0 = new x0.g
            t.C r1 = new t.C
            r2 = 1
            r1.<init>(r4, r2)
            t.C r2 = new t.C
            r3 = 2
            r2.<init>(r4, r3)
            boolean r3 = r4.f7201u
            r0.<init>(r1, r2, r3)
            r4.f7202v = r0
            boolean r0 = r4.f7200t
            if (r0 == 0) goto L20
            t.D r0 = new t.D
            r1 = 1
            r0.<init>(r4, r1)
            goto L21
        L20:
            r0 = 0
        L21:
            r4.f7204x = r0
            return
    }
}
